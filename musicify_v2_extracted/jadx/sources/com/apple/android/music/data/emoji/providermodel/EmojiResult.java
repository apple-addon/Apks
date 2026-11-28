package com.apple.android.music.data.emoji.providermodel;

import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "emojiGroups", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiSubGroups", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiItems", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getEmojiGroups", "()Ljava/util/List;", "setEmojiGroups", "(Ljava/util/List;)V", "getEmojiSubGroups", "setEmojiSubGroups", "getEmojiItems", "setEmojiItems", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiResult {
    public static final int $stable = 8;
    private List<EmojiGroup> emojiGroups;
    private List<Emoji> emojiItems;
    private List<EmojiSubGroup> emojiSubGroups;

    public EmojiResult() {
        this(null, null, null, 7, null);
    }

    public final List<EmojiGroup> getEmojiGroups() {
        return this.emojiGroups;
    }

    public final List<Emoji> getEmojiItems() {
        return this.emojiItems;
    }

    public final List<EmojiSubGroup> getEmojiSubGroups() {
        return this.emojiSubGroups;
    }

    public final void setEmojiGroups(List<EmojiGroup> list) {
        l.g(list, "<set-?>");
        this.emojiGroups = list;
    }

    public final void setEmojiItems(List<Emoji> list) {
        l.g(list, "<set-?>");
        this.emojiItems = list;
    }

    public final void setEmojiSubGroups(List<EmojiSubGroup> list) {
        l.g(list, "<set-?>");
        this.emojiSubGroups = list;
    }

    public EmojiResult(List<EmojiGroup> emojiGroups, List<EmojiSubGroup> emojiSubGroups, List<Emoji> emojiItems) {
        l.g(emojiGroups, "emojiGroups");
        l.g(emojiSubGroups, "emojiSubGroups");
        l.g(emojiItems, "emojiItems");
        this.emojiGroups = emojiGroups;
        this.emojiSubGroups = emojiSubGroups;
        this.emojiItems = emojiItems;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EmojiResult(List list, List list2, List list3, int i10, C5263g c5263g) {
        int i11 = i10 & 1;
        x xVar = x.f36258a;
        this(i11 != 0 ? xVar : list, (i10 & 2) != 0 ? xVar : list2, (i10 & 4) != 0 ? xVar : list3);
    }
}
