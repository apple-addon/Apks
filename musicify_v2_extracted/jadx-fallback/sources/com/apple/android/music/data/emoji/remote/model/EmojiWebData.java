package com.apple.android.music.data.emoji.remote.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;", "", "codePoint", "", "status", "Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;", "name", "isVariation", "", "emojiVariations", "", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)V", "getCodePoint", "()Ljava/lang/String;", "getStatus", "()Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;", "getName", "()Z", "getEmojiVariations", "()Ljava/util/List;", "isValid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiWebData {
    public static final int $stable = 8;
    private final java.lang.String codePoint;
    private final java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> emojiVariations;
    private final boolean isVariation;
    private final java.lang.String name;
    private final com.apple.android.music.data.emoji.remote.model.EmojiStatus status;

    public EmojiWebData(java.lang.String r2, com.apple.android.music.data.emoji.remote.model.EmojiStatus r3, java.lang.String r4, boolean r5, java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r6) {
            r1 = this;
            java.lang.String r0 = "codePoint"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "status"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "emojiVariations"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.codePoint = r2
            r1.status = r3
            r1.name = r4
            r1.isVariation = r5
            r1.emojiVariations = r6
            return
    }

    public /* synthetic */ EmojiWebData(java.lang.String r7, com.apple.android.music.data.emoji.remote.model.EmojiStatus r8, java.lang.String r9, boolean r10, java.util.List r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r12 = r12 & 16
            if (r12 == 0) goto L9
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
        L9:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.remote.model.EmojiWebData copy$default(com.apple.android.music.data.emoji.remote.model.EmojiWebData r0, java.lang.String r1, com.apple.android.music.data.emoji.remote.model.EmojiStatus r2, java.lang.String r3, boolean r4, java.util.List r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0.codePoint
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r2 = r0.status
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.lang.String r3 = r0.name
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            boolean r4 = r0.isVariation
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r5 = r0.emojiVariations
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.data.emoji.remote.model.EmojiWebData r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.codePoint
            return r0
    }

    public final com.apple.android.music.data.emoji.remote.model.EmojiStatus component2() {
            r0 = this;
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = r0.status
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final boolean component4() {
            r0 = this;
            boolean r0 = r0.isVariation
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> component5() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r0 = r0.emojiVariations
            return r0
    }

    public final com.apple.android.music.data.emoji.remote.model.EmojiWebData copy(java.lang.String r7, com.apple.android.music.data.emoji.remote.model.EmojiStatus r8, java.lang.String r9, boolean r10, java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r11) {
            r6 = this;
            java.lang.String r6 = "codePoint"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "status"
            kotlin.jvm.internal.l.g(r8, r6)
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r9, r6)
            java.lang.String r6 = "emojiVariations"
            kotlin.jvm.internal.l.g(r11, r6)
            com.apple.android.music.data.emoji.remote.model.EmojiWebData r0 = new com.apple.android.music.data.emoji.remote.model.EmojiWebData
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.data.emoji.remote.model.EmojiWebData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.emoji.remote.model.EmojiWebData r5 = (com.apple.android.music.data.emoji.remote.model.EmojiWebData) r5
            java.lang.String r1 = r4.codePoint
            java.lang.String r3 = r5.codePoint
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r1 = r4.status
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r3 = r5.status
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            boolean r1 = r4.isVariation
            boolean r3 = r5.isVariation
            if (r1 == r3) goto L30
            return r2
        L30:
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r4 = r4.emojiVariations
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r5 = r5.emojiVariations
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3b
            return r2
        L3b:
            return r0
    }

    public final java.lang.String getCodePoint() {
            r0 = this;
            java.lang.String r0 = r0.codePoint
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> getEmojiVariations() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r0 = r0.emojiVariations
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final com.apple.android.music.data.emoji.remote.model.EmojiStatus getStatus() {
            r0 = this;
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = r0.status
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.codePoint
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r2 = r3.status
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = r3.name
            int r0 = J3.C.a(r2, r1, r0)
            boolean r2 = r3.isVariation
            int r0 = F9.j.b(r0, r1, r2)
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r3 = r3.emojiVariations
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final boolean isValid() {
            r2 = this;
            java.lang.String r0 = r2.codePoint
            int r0 = r0.length()
            if (r0 <= 0) goto L1e
            java.lang.String r0 = r2.name
            int r0 = r0.length()
            if (r0 <= 0) goto L1e
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r2 = r2.status
            com.apple.android.music.data.emoji.util.EmojiFileParser r0 = com.apple.android.music.data.emoji.util.EmojiFileParser.INSTANCE
            java.lang.String r1 = "fully-qualified"
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = r0.getEmojiStatusValue(r1)
            if (r2 != r0) goto L1e
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public final boolean isVariation() {
            r0 = this;
            boolean r0 = r0.isVariation
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.codePoint
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r1 = r6.status
            java.lang.String r2 = r6.name
            boolean r3 = r6.isVariation
            java.util.List<com.apple.android.music.data.emoji.remote.model.EmojiWebData> r6 = r6.emojiVariations
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "EmojiWebData(codePoint="
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", status="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = ", name="
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ", isVariation="
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ", emojiVariations="
            r4.append(r0)
            r4.append(r6)
            java.lang.String r6 = ")"
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            return r6
    }
}
