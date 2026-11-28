package com.apple.android.music.data.emoji.db.entities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010#\u001a\u00020\u0005J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eHÆ\u0003Ji\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eHÆ\u0001J\u0013\u0010.\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00063"}, d2 = {"Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "", "id", "", "codePoint", "", "emojiGroupId", "emojiSubGroupId", "status", "name", "hasVariation", "", "variationOf", "variationList", "", "<init>", "(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;ZJLjava/util/List;)V", "getId", "()J", "getCodePoint", "()Ljava/lang/String;", "getEmojiGroupId", "setEmojiGroupId", "(J)V", "getEmojiSubGroupId", "setEmojiSubGroupId", "getStatus", "getName", "getHasVariation", "()Z", "getVariationOf", "getVariationList", "()Ljava/util/List;", "setVariationList", "(Ljava/util/List;)V", "getEmojiInUnicode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Emoji {
    public static final int $stable = 8;
    private final java.lang.String codePoint;
    private long emojiGroupId;
    private long emojiSubGroupId;
    private final boolean hasVariation;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final long f42995id;
    private final java.lang.String name;
    private final java.lang.String status;
    private java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> variationList;
    private final long variationOf;

    public Emoji(long r18, java.lang.String r20, long r21, long r23, java.lang.String r25, java.lang.String r26, boolean r27, long r28) {
            r17 = this;
            java.lang.String r0 = "codePoint"
            r4 = r20
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "status"
            r9 = r25
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "name"
            r10 = r26
            kotlin.jvm.internal.l.g(r10, r0)
            r15 = 256(0x100, float:3.59E-43)
            r16 = 0
            r14 = 0
            r1 = r17
            r2 = r18
            r5 = r21
            r7 = r23
            r11 = r27
            r12 = r28
            r1.<init>(r2, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16)
            return
    }

    public Emoji(long r2, java.lang.String r4, long r5, long r7, java.lang.String r9, java.lang.String r10, boolean r11, long r12, java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r14) {
            r1 = this;
            java.lang.String r0 = "codePoint"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "status"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "variationList"
            kotlin.jvm.internal.l.g(r14, r0)
            r1.<init>()
            r1.f42995id = r2
            r1.codePoint = r4
            r1.emojiGroupId = r5
            r1.emojiSubGroupId = r7
            r1.status = r9
            r1.name = r10
            r1.hasVariation = r11
            r1.variationOf = r12
            r1.variationList = r14
            return
    }

    public /* synthetic */ Emoji(long r16, java.lang.String r18, long r19, long r21, java.lang.String r23, java.lang.String r24, boolean r25, long r26, java.util.List r28, int r29, kotlin.jvm.internal.C5263g r30) {
            r15 = this;
            r0 = r29
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1b
            bi.x r0 = p042bi.x.f36258a
            r14 = r0
        L9:
            r1 = r15
            r2 = r16
            r4 = r18
            r5 = r19
            r7 = r21
            r9 = r23
            r10 = r24
            r11 = r25
            r12 = r26
            goto L1e
        L1b:
            r14 = r28
            goto L9
        L1e:
            r1.<init>(r2, r4, r5, r7, r9, r10, r11, r12, r14)
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.entities.Emoji copy$default(com.apple.android.music.data.emoji.db.entities.Emoji r13, long r14, java.lang.String r16, long r17, long r19, java.lang.String r21, java.lang.String r22, boolean r23, long r24, java.util.List r26, int r27, java.lang.Object r28) {
            r0 = r27
            r1 = r0 & 1
            if (r1 == 0) goto L9
            long r1 = r13.f42995id
            goto La
        L9:
            r1 = r14
        La:
            r3 = r0 & 2
            if (r3 == 0) goto L11
            java.lang.String r3 = r13.codePoint
            goto L13
        L11:
            r3 = r16
        L13:
            r4 = r0 & 4
            if (r4 == 0) goto L1a
            long r4 = r13.emojiGroupId
            goto L1c
        L1a:
            r4 = r17
        L1c:
            r6 = r0 & 8
            if (r6 == 0) goto L23
            long r6 = r13.emojiSubGroupId
            goto L25
        L23:
            r6 = r19
        L25:
            r8 = r0 & 16
            if (r8 == 0) goto L2c
            java.lang.String r8 = r13.status
            goto L2e
        L2c:
            r8 = r21
        L2e:
            r9 = r0 & 32
            if (r9 == 0) goto L35
            java.lang.String r9 = r13.name
            goto L37
        L35:
            r9 = r22
        L37:
            r10 = r0 & 64
            if (r10 == 0) goto L3e
            boolean r10 = r13.hasVariation
            goto L40
        L3e:
            r10 = r23
        L40:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L47
            long r11 = r13.variationOf
            goto L49
        L47:
            r11 = r24
        L49:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L62
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r13.variationList
            r27 = r0
        L51:
            r14 = r13
            r15 = r1
            r17 = r3
            r18 = r4
            r20 = r6
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            goto L65
        L62:
            r27 = r26
            goto L51
        L65:
            com.apple.android.music.data.emoji.db.entities.Emoji r13 = r14.copy(r15, r17, r18, r20, r22, r23, r24, r25, r27)
            return r13
    }

    public final long component1() {
            r2 = this;
            long r0 = r2.f42995id
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.codePoint
            return r0
    }

    public final long component3() {
            r2 = this;
            long r0 = r2.emojiGroupId
            return r0
    }

    public final long component4() {
            r2 = this;
            long r0 = r2.emojiSubGroupId
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final boolean component7() {
            r0 = this;
            boolean r0 = r0.hasVariation
            return r0
    }

    public final long component8() {
            r2 = this;
            long r0 = r2.variationOf
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> component9() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r0.variationList
            return r0
    }

    public final com.apple.android.music.data.emoji.db.entities.Emoji copy(long r15, java.lang.String r17, long r18, long r20, java.lang.String r22, java.lang.String r23, boolean r24, long r25, java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r27) {
            r14 = this;
            java.lang.String r14 = "codePoint"
            r3 = r17
            kotlin.jvm.internal.l.g(r3, r14)
            java.lang.String r14 = "status"
            r8 = r22
            kotlin.jvm.internal.l.g(r8, r14)
            java.lang.String r14 = "name"
            r9 = r23
            kotlin.jvm.internal.l.g(r9, r14)
            java.lang.String r14 = "variationList"
            r13 = r27
            kotlin.jvm.internal.l.g(r13, r14)
            com.apple.android.music.data.emoji.db.entities.Emoji r0 = new com.apple.android.music.data.emoji.db.entities.Emoji
            r1 = r15
            r4 = r18
            r6 = r20
            r10 = r24
            r11 = r25
            r0.<init>(r1, r3, r4, r6, r8, r9, r10, r11, r13)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.data.emoji.db.entities.Emoji
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.emoji.db.entities.Emoji r8 = (com.apple.android.music.data.emoji.db.entities.Emoji) r8
            long r3 = r7.f42995id
            long r5 = r8.f42995id
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L15
            return r2
        L15:
            java.lang.String r1 = r7.codePoint
            java.lang.String r3 = r8.codePoint
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L20
            return r2
        L20:
            long r3 = r7.emojiGroupId
            long r5 = r8.emojiGroupId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L29
            return r2
        L29:
            long r3 = r7.emojiSubGroupId
            long r5 = r8.emojiSubGroupId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L32
            return r2
        L32:
            java.lang.String r1 = r7.status
            java.lang.String r3 = r8.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3d
            return r2
        L3d:
            java.lang.String r1 = r7.name
            java.lang.String r3 = r8.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L48
            return r2
        L48:
            boolean r1 = r7.hasVariation
            boolean r3 = r8.hasVariation
            if (r1 == r3) goto L4f
            return r2
        L4f:
            long r3 = r7.variationOf
            long r5 = r8.variationOf
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L58
            return r2
        L58:
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r7 = r7.variationList
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r8 = r8.variationList
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L63
            return r2
        L63:
            return r0
    }

    public final java.lang.String getCodePoint() {
            r0 = this;
            java.lang.String r0 = r0.codePoint
            return r0
    }

    public final long getEmojiGroupId() {
            r2 = this;
            long r0 = r2.emojiGroupId
            return r0
    }

    public final java.lang.String getEmojiInUnicode() {
            r1 = this;
            com.apple.android.music.data.emoji.util.EmojiHelper r0 = com.apple.android.music.data.emoji.util.EmojiHelper.INSTANCE
            java.lang.String r1 = r1.codePoint
            java.lang.String r1 = r0.getEmojiInUnicode(r1)
            return r1
    }

    public final long getEmojiSubGroupId() {
            r2 = this;
            long r0 = r2.emojiSubGroupId
            return r0
    }

    public final boolean getHasVariation() {
            r0 = this;
            boolean r0 = r0.hasVariation
            return r0
    }

    public final long getId() {
            r2 = this;
            long r0 = r2.f42995id
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String getStatus() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> getVariationList() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r0.variationList
            return r0
    }

    public final long getVariationOf() {
            r2 = this;
            long r0 = r2.variationOf
            return r0
    }

    public int hashCode() {
            r4 = this;
            long r0 = r4.f42995id
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.codePoint
            int r0 = J3.C.a(r0, r1, r2)
            long r2 = r4.emojiGroupId
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.emojiSubGroupId
            int r0 = F9.h.b(r0, r1, r2)
            java.lang.String r2 = r4.status
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.name
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r4.hasVariation
            int r0 = F9.j.b(r0, r1, r2)
            long r2 = r4.variationOf
            int r0 = F9.h.b(r0, r1, r2)
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r4 = r4.variationList
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final void setEmojiGroupId(long r1) {
            r0 = this;
            r0.emojiGroupId = r1
            return
    }

    public final void setEmojiSubGroupId(long r1) {
            r0 = this;
            r0.emojiSubGroupId = r1
            return
    }

    public final void setVariationList(java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.variationList = r2
            return
    }

    public java.lang.String toString() {
            r14 = this;
            long r0 = r14.f42995id
            java.lang.String r2 = r14.codePoint
            long r3 = r14.emojiGroupId
            long r5 = r14.emojiSubGroupId
            java.lang.String r7 = r14.status
            java.lang.String r8 = r14.name
            boolean r9 = r14.hasVariation
            long r10 = r14.variationOf
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r14 = r14.variationList
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Emoji(id="
            r12.<init>(r13)
            r12.append(r0)
            java.lang.String r0 = ", codePoint="
            r12.append(r0)
            r12.append(r2)
            java.lang.String r0 = ", emojiGroupId="
            java.lang.String r1 = ", emojiSubGroupId="
            J3.B.c(r12, r0, r3, r1)
            r12.append(r5)
            java.lang.String r0 = ", status="
            r12.append(r0)
            r12.append(r7)
            java.lang.String r0 = ", name="
            r12.append(r0)
            r12.append(r8)
            java.lang.String r0 = ", hasVariation="
            r12.append(r0)
            r12.append(r9)
            java.lang.String r0 = ", variationOf="
            java.lang.String r1 = ", variationList="
            J3.B.c(r12, r0, r10, r1)
            java.lang.String r0 = ")"
            java.lang.String r14 = G4.I.b(r12, r14, r0)
            return r14
    }
}
