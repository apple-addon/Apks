package com.apple.android.music.data.emoji.db.entities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "", "id", "", "emojiGroupId", "", "name", "", "emojis", "", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "<init>", "(IJLjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getEmojiGroupId", "()J", "setEmojiGroupId", "(J)V", "getName", "()Ljava/lang/String;", "getEmojis", "()Ljava/util/List;", "setEmojis", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiSubGroup {
    public static final int $stable = 8;
    private long emojiGroupId;
    private java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> emojis;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f42997id;
    private final java.lang.String name;

    public EmojiSubGroup(int r10, long r11, java.lang.String r13) {
            r9 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r13, r0)
            r7 = 8
            r8 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r13
            r1.<init>(r2, r3, r5, r6, r7, r8)
            return
    }

    public EmojiSubGroup(int r2, long r3, java.lang.String r5, java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r6) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "emojis"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f42997id = r2
            r1.emojiGroupId = r3
            r1.name = r5
            r1.emojis = r6
            return
    }

    public /* synthetic */ EmojiSubGroup(int r7, long r8, java.lang.String r10, java.util.List r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r12 = r12 & 8
            if (r12 == 0) goto L6
            bi.x r11 = p042bi.x.f36258a
        L6:
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.entities.EmojiSubGroup copy$default(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r0, int r1, long r2, java.lang.String r4, java.util.List r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            int r1 = r0.f42997id
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            long r2 = r0.emojiGroupId
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.lang.String r4 = r0.name
        L12:
            r6 = r6 & 8
            if (r6 == 0) goto L18
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r5 = r0.emojis
        L18:
            r6 = r4
            r7 = r5
            r4 = r2
            r2 = r0
            r3 = r1
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r0 = r2.copy(r3, r4, r6, r7)
            return r0
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.f42997id
            return r0
    }

    public final long component2() {
            r2 = this;
            long r0 = r2.emojiGroupId
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> component4() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r0.emojis
            return r0
    }

    public final com.apple.android.music.data.emoji.db.entities.EmojiSubGroup copy(int r7, long r8, java.lang.String r10, java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r11) {
            r6 = this;
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r10, r6)
            java.lang.String r6 = "emojis"
            kotlin.jvm.internal.l.g(r11, r6)
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r0 = new com.apple.android.music.data.emoji.db.entities.EmojiSubGroup
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.data.emoji.db.entities.EmojiSubGroup
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r8 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r8
            int r1 = r7.f42997id
            int r3 = r8.f42997id
            if (r1 == r3) goto L13
            return r2
        L13:
            long r3 = r7.emojiGroupId
            long r5 = r8.emojiGroupId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L1c
            return r2
        L1c:
            java.lang.String r1 = r7.name
            java.lang.String r3 = r8.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L27
            return r2
        L27:
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r7 = r7.emojis
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r8 = r8.emojis
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L32
            return r2
        L32:
            return r0
    }

    public final long getEmojiGroupId() {
            r2 = this;
            long r0 = r2.emojiGroupId
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> getEmojis() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r0.emojis
            return r0
    }

    public final int getId() {
            r0 = this;
            int r0 = r0.f42997id
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public int hashCode() {
            r4 = this;
            int r0 = r4.f42997id
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.emojiGroupId
            int r0 = F9.h.b(r0, r1, r2)
            java.lang.String r2 = r4.name
            int r0 = J3.C.a(r0, r1, r2)
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r4 = r4.emojis
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final void setEmojiGroupId(long r1) {
            r0 = this;
            r0.emojiGroupId = r1
            return
    }

    public final void setEmojis(java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojis = r2
            return
    }

    public java.lang.String toString() {
            r6 = this;
            int r0 = r6.f42997id
            long r1 = r6.emojiGroupId
            java.lang.String r3 = r6.name
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r6 = r6.emojis
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "EmojiSubGroup(id="
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", emojiGroupId="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = ", name="
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ", emojis="
            r4.append(r0)
            r4.append(r6)
            java.lang.String r6 = ")"
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            return r6
    }
}
