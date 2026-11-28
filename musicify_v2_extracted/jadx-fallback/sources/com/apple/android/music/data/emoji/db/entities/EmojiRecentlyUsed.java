package com.apple.android.music.data.emoji.db.entities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;", "", "codePoint", "", "firstTimeUsedInMillis", "", "lastTimeUsedInMillis", "<init>", "(Ljava/lang/String;JJ)V", "getCodePoint", "()Ljava/lang/String;", "getFirstTimeUsedInMillis", "()J", "getLastTimeUsedInMillis", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiRecentlyUsed {
    public static final int $stable = 0;
    private final java.lang.String codePoint;
    private final long firstTimeUsedInMillis;
    private final long lastTimeUsedInMillis;

    public EmojiRecentlyUsed(java.lang.String r2, long r3, long r5) {
            r1 = this;
            java.lang.String r0 = "codePoint"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.codePoint = r2
            r1.firstTimeUsedInMillis = r3
            r1.lastTimeUsedInMillis = r5
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed copy$default(com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r0, java.lang.String r1, long r2, long r4, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0.codePoint
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            long r2 = r0.firstTimeUsedInMillis
        Lc:
            r6 = r6 & 4
            if (r6 == 0) goto L12
            long r4 = r0.lastTimeUsedInMillis
        L12:
            r6 = r4
            r4 = r2
            r2 = r0
            r3 = r1
            com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r0 = r2.copy(r3, r4, r6)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.codePoint
            return r0
    }

    public final long component2() {
            r2 = this;
            long r0 = r2.firstTimeUsedInMillis
            return r0
    }

    public final long component3() {
            r2 = this;
            long r0 = r2.lastTimeUsedInMillis
            return r0
    }

    public final com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed copy(java.lang.String r7, long r8, long r10) {
            r6 = this;
            java.lang.String r6 = "codePoint"
            kotlin.jvm.internal.l.g(r7, r6)
            com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r0 = new com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed
            r1 = r7
            r2 = r8
            r4 = r10
            r0.<init>(r1, r2, r4)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r8 = (com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed) r8
            java.lang.String r1 = r7.codePoint
            java.lang.String r3 = r8.codePoint
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.firstTimeUsedInMillis
            long r5 = r8.firstTimeUsedInMillis
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L20
            return r2
        L20:
            long r3 = r7.lastTimeUsedInMillis
            long r7 = r8.lastTimeUsedInMillis
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L29
            return r2
        L29:
            return r0
    }

    public final java.lang.String getCodePoint() {
            r0 = this;
            java.lang.String r0 = r0.codePoint
            return r0
    }

    public final long getFirstTimeUsedInMillis() {
            r2 = this;
            long r0 = r2.firstTimeUsedInMillis
            return r0
    }

    public final long getLastTimeUsedInMillis() {
            r2 = this;
            long r0 = r2.lastTimeUsedInMillis
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.codePoint
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.firstTimeUsedInMillis
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.lastTimeUsedInMillis
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.codePoint
            long r1 = r6.firstTimeUsedInMillis
            long r3 = r6.lastTimeUsedInMillis
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r5 = "EmojiRecentlyUsed(codePoint="
            r6.<init>(r5)
            r6.append(r0)
            java.lang.String r0 = ", firstTimeUsedInMillis="
            r6.append(r0)
            r6.append(r1)
            java.lang.String r0 = ", lastTimeUsedInMillis="
            r6.append(r0)
            r6.append(r3)
            java.lang.String r0 = ")"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            return r6
    }
}
