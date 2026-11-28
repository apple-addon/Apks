package com.apple.android.music.data.emoji.providermodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "emojiGroups", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiSubGroups", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiItems", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getEmojiGroups", "()Ljava/util/List;", "setEmojiGroups", "(Ljava/util/List;)V", "getEmojiSubGroups", "setEmojiSubGroups", "getEmojiItems", "setEmojiItems", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiResult {
    public static final int $stable = 8;
    private java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> emojiGroups;
    private java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> emojiItems;
    private java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> emojiSubGroups;

    public EmojiResult() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public EmojiResult(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r2, java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r3, java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r4) {
            r1 = this;
            java.lang.String r0 = "emojiGroups"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "emojiSubGroups"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "emojiItems"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.emojiGroups = r2
            r1.emojiSubGroups = r3
            r1.emojiItems = r4
            return
    }

    public /* synthetic */ EmojiResult(java.util.List r2, java.util.List r3, java.util.List r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            bi.x r0 = p042bi.x.f36258a
            if (r6 == 0) goto L7
            r2 = r0
        L7:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            r3 = r0
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            r4 = r0
        L11:
            r1.<init>(r2, r3, r4)
            return
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> getEmojiGroups() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r0 = r0.emojiGroups
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> getEmojiItems() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r0.emojiItems
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> getEmojiSubGroups() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r0 = r0.emojiSubGroups
            return r0
    }

    public final void setEmojiGroups(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojiGroups = r2
            return
    }

    public final void setEmojiItems(java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojiItems = r2
            return
    }

    public final void setEmojiSubGroups(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojiSubGroups = r2
            return
    }
}
