package com.example.biblemod;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.item.component.WrittenBookContent;

/**
 * Builds the pages of the Bible written book. The book opens with a table of
 * contents; each entry is a clickable line that jumps to that book's section.
 * Every section starts on a fresh page with the book name as a heading and a
 * King James-style verse with its reference.
 */
public final class BibleBookBuilder {
    private static final int MAX_PAGE_CHARS = 900;

    private BibleBookBuilder() {
    }

    public static WrittenBookContent build() {
        List<Filterable<Component>> pages = new ArrayList<>();
        pages.add(Filterable.passThrough(titlePage()));
        pages.add(Filterable.passThrough(contentsPage()));

        int sectionIndex = 1;
        for (BibleContent.Book book : BibleContent.allBooks()) {
            pages.add(Filterable.passThrough(sectionPage(sectionIndex, book)));
            sectionIndex++;
        }

        return new WrittenBookContent(
            Filterable.passThrough("The Holy Bible"),
            "Bible Mod",
            0,
            pages,
            true
        );
    }

    private static Component titlePage() {
        MutableComponent page = Component.empty();
        page.append(Component.literal("THE HOLY BIBLE").withStyle(ChatFormatting.DARK_RED, ChatFormatting.BOLD));
        page.append(Component.literal("\n\n"));
        page.append(Component.literal("Authorized (King James) Version").withStyle(ChatFormatting.GRAY));
        page.append(Component.literal("\n\n"));
        page.append(Component.literal("66 Books\n").withStyle(ChatFormatting.DARK_GRAY));
        page.append(Component.literal("39 Old Testament\n27 New Testament\n").withStyle(ChatFormatting.GRAY));
        page.append(Component.literal("\n§8Provided by Bible Mod"));
        return page;
    }

    private static Component contentsPage() {
        MutableComponent page = Component.empty();
        page.append(Component.literal("--- Contents ---").withStyle(ChatFormatting.DARK_RED, ChatFormatting.BOLD));
        page.append(Component.literal("\n"));

        for (BibleContent.Book book : BibleContent.allBooks()) {
            MutableComponent line = Component.literal("\u25AA ")
                .withStyle(ChatFormatting.DARK_GRAY);
            line.append(Component.literal(book.name())
                .withStyle(style -> style
                    .withColor(ChatFormatting.DARK_BLUE)
                    .withClickEvent(new ClickEvent.ChangePage(pageNumberFor(book)))));
            page.append(line);
        }
        return page;
    }

    private static int pageNumberFor(BibleContent.Book book) {
        int index = BibleContent.allBooks().indexOf(book);
        return index + 3; // title page + contents page + the section page itself
    }

    private static Component sectionPage(int sectionNumber, BibleContent.Book book) {
        MutableComponent page = Component.empty();
        page.append(Component.literal("Section " + sectionNumber + ": " + book.name())
            .withStyle(ChatFormatting.DARK_RED, ChatFormatting.BOLD));
        page.append(Component.literal("\n" + book.testament() + "\n\n"));
        page.append(Component.literal("\u201C" + book.verse() + "\u201D")
            .withStyle(ChatFormatting.BLACK, ChatFormatting.ITALIC));
        page.append(Component.literal("\n\n"));
        page.append(Component.literal("- " + book.reference())
            .withStyle(ChatFormatting.DARK_GRAY));
        return page;
    }

    private static boolean fits(String text) {
        return text.length() <= MAX_PAGE_CHARS;
    }
}
