package com.apple.android.music.data.emoji.remote.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;", "", "emojiWebGroupName", "", "emojiWebSubGroupName", "emojiWebEmojiList", "", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;", "isEOF", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getEmojiWebGroupName", "()Ljava/lang/String;", "setEmojiWebGroupName", "(Ljava/lang/String;)V", "getEmojiWebSubGroupName", "setEmojiWebSubGroupName", "getEmojiWebEmojiList", "()Ljava/util/List;", "setEmojiWebEmojiList", "(Ljava/util/List;)V", "()Z", "setEOF", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiWebResult {
    public static final int $stable = 8;
    private java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> emojiWebEmojiList;
    private java.lang.String emojiWebGroupName;
    private java.lang.String emojiWebSubGroupName;
    private boolean isEOF;

    public EmojiWebResult(java.lang.String r2, java.lang.String r3, java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "emojiWebGroupName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "emojiWebSubGroupName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "emojiWebEmojiList"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.emojiWebGroupName = r2
            r1.emojiWebSubGroupName = r3
            r1.emojiWebEmojiList = r4
            r1.isEOF = r5
            return
    }

    public /* synthetic */ EmojiWebResult(java.lang.String r1, java.lang.String r2, java.util.List r3, boolean r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.remote.model.EmojiWebResult copy$default(com.apple.android.music.data.emoji.remote.model.EmojiWebResult r0, java.lang.String r1, java.lang.String r2, java.util.List r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.emojiWebGroupName
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.emojiWebSubGroupName
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r3 = r0.emojiWebEmojiList
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            boolean r4 = r0.isEOF
        L18:
            com.apple.android.music.data.emoji.remote.model.EmojiWebResult r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.emojiWebGroupName
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.emojiWebSubGroupName
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> component3() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r0 = r0.emojiWebEmojiList
            return r0
    }

    public final boolean component4() {
            r0 = this;
            boolean r0 = r0.isEOF
            return r0
    }

    public final com.apple.android.music.data.emoji.remote.model.EmojiWebResult copy(java.lang.String r1, java.lang.String r2, java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r3, boolean r4) {
            r0 = this;
            java.lang.String r0 = "emojiWebGroupName"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "emojiWebSubGroupName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "emojiWebEmojiList"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.data.emoji.remote.model.EmojiWebResult r0 = new com.apple.android.music.data.emoji.remote.model.EmojiWebResult
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.data.emoji.remote.model.EmojiWebResult
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.emoji.remote.model.EmojiWebResult r5 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r5
            java.lang.String r1 = r4.emojiWebGroupName
            java.lang.String r3 = r5.emojiWebGroupName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.emojiWebSubGroupName
            java.lang.String r3 = r5.emojiWebSubGroupName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r1 = r4.emojiWebEmojiList
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r3 = r5.emojiWebEmojiList
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            boolean r4 = r4.isEOF
            boolean r5 = r5.isEOF
            if (r4 == r5) goto L34
            return r2
        L34:
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> getEmojiWebEmojiList() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r0 = r0.emojiWebEmojiList
            return r0
    }

    public final java.lang.String getEmojiWebGroupName() {
            r0 = this;
            java.lang.String r0 = r0.emojiWebGroupName
            return r0
    }

    public final java.lang.String getEmojiWebSubGroupName() {
            r0 = this;
            java.lang.String r0 = r0.emojiWebSubGroupName
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.emojiWebGroupName
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.emojiWebSubGroupName
            int r0 = J3.C.a(r0, r1, r2)
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r2 = r3.emojiWebEmojiList
            int r0 = F9.i.d(r0, r1, r2)
            boolean r3 = r3.isEOF
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final boolean isEOF() {
            r0 = this;
            boolean r0 = r0.isEOF
            return r0
    }

    public final void setEOF(boolean r1) {
            r0 = this;
            r0.isEOF = r1
            return
    }

    public final void setEmojiWebEmojiList(java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojiWebEmojiList = r2
            return
    }

    public final void setEmojiWebGroupName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojiWebGroupName = r2
            return
    }

    public final void setEmojiWebSubGroupName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojiWebSubGroupName = r2
            return
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.emojiWebGroupName
            java.lang.String r1 = r6.emojiWebSubGroupName
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r2 = r6.emojiWebEmojiList
            boolean r6 = r6.isEOF
            java.lang.String r3 = "EmojiWebResult(emojiWebGroupName="
            java.lang.String r4 = ", emojiWebSubGroupName="
            java.lang.String r5 = ", emojiWebEmojiList="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", isEOF="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
