package com.apple.android.music.storeapi.model.responses.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0093\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00063"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;", "", "period", "", "displayName", "salableAdamId", "agreedToPrice", "paidPrice", "trialOfferPeriod", "trialPeriod", "isDiscounted", "", "inGracePeriod", "expirationDate", "expirationTimestamp", "", "expirationDateFormattedInShortMonthDayYear", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;JLjava/lang/String;)V", "getPeriod", "()Ljava/lang/String;", "getDisplayName", "getSalableAdamId", "getAgreedToPrice", "getPaidPrice", "getTrialOfferPeriod", "getTrialPeriod", "()Z", "getInGracePeriod", "getExpirationDate", "getExpirationTimestamp", "()J", "getExpirationDateFormattedInShortMonthDayYear", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Plan {
    private final java.lang.String agreedToPrice;
    private final java.lang.String displayName;
    private final java.lang.String expirationDate;
    private final java.lang.String expirationDateFormattedInShortMonthDayYear;
    private final long expirationTimestamp;
    private final boolean inGracePeriod;
    private final boolean isDiscounted;
    private final java.lang.String paidPrice;
    private final java.lang.String period;
    private final java.lang.String salableAdamId;
    private final java.lang.String trialOfferPeriod;
    private final java.lang.String trialPeriod;

    public Plan() {
            r16 = this;
            r14 = 4095(0xfff, float:5.738E-42)
            r15 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15)
            return
    }

    public Plan(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, boolean r9, java.lang.String r10, long r11, java.lang.String r13) {
            r0 = this;
            r0.<init>()
            r0.period = r1
            r0.displayName = r2
            r0.salableAdamId = r3
            r0.agreedToPrice = r4
            r0.paidPrice = r5
            r0.trialOfferPeriod = r6
            r0.trialPeriod = r7
            r0.isDiscounted = r8
            r0.inGracePeriod = r9
            r0.expirationDate = r10
            r0.expirationTimestamp = r11
            r0.expirationDateFormattedInShortMonthDayYear = r13
            return
    }

    public /* synthetic */ Plan(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21, boolean r22, java.lang.String r23, long r24, java.lang.String r26, int r27, kotlin.jvm.internal.C5263g r28) {
            r13 = this;
            r0 = r27
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L8
            r14 = r2
        L8:
            r1 = r0 & 2
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r15
        Lf:
            r3 = r0 & 4
            if (r3 == 0) goto L15
            r3 = r2
            goto L17
        L15:
            r3 = r16
        L17:
            r4 = r0 & 8
            if (r4 == 0) goto L1d
            r4 = r2
            goto L1f
        L1d:
            r4 = r17
        L1f:
            r5 = r0 & 16
            if (r5 == 0) goto L25
            r5 = r2
            goto L27
        L25:
            r5 = r18
        L27:
            r6 = r0 & 32
            if (r6 == 0) goto L2d
            r6 = r2
            goto L2f
        L2d:
            r6 = r19
        L2f:
            r7 = r0 & 64
            if (r7 == 0) goto L35
            r7 = r2
            goto L37
        L35:
            r7 = r20
        L37:
            r8 = r0 & 128(0x80, float:1.8E-43)
            r9 = 0
            if (r8 == 0) goto L3e
            r8 = r9
            goto L40
        L3e:
            r8 = r21
        L40:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L45
            goto L47
        L45:
            r9 = r22
        L47:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L4d
            r10 = r2
            goto L4f
        L4d:
            r10 = r23
        L4f:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L56
            r11 = 0
            goto L58
        L56:
            r11 = r24
        L58:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L75
            r27 = r2
        L5e:
            r15 = r14
            r16 = r1
            r17 = r3
            r18 = r4
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            r14 = r13
            goto L78
        L75:
            r27 = r26
            goto L5e
        L78:
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r27)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.subscription.Plan copy$default(com.apple.android.music.storeapi.model.responses.subscription.Plan r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20, boolean r21, java.lang.String r22, long r23, java.lang.String r25, int r26, java.lang.Object r27) {
            r0 = r26
            r1 = r0 & 1
            if (r1 == 0) goto L8
            java.lang.String r13 = r12.period
        L8:
            r1 = r0 & 2
            if (r1 == 0) goto Lf
            java.lang.String r1 = r12.displayName
            goto L10
        Lf:
            r1 = r14
        L10:
            r2 = r0 & 4
            if (r2 == 0) goto L17
            java.lang.String r2 = r12.salableAdamId
            goto L18
        L17:
            r2 = r15
        L18:
            r3 = r0 & 8
            if (r3 == 0) goto L1f
            java.lang.String r3 = r12.agreedToPrice
            goto L21
        L1f:
            r3 = r16
        L21:
            r4 = r0 & 16
            if (r4 == 0) goto L28
            java.lang.String r4 = r12.paidPrice
            goto L2a
        L28:
            r4 = r17
        L2a:
            r5 = r0 & 32
            if (r5 == 0) goto L31
            java.lang.String r5 = r12.trialOfferPeriod
            goto L33
        L31:
            r5 = r18
        L33:
            r6 = r0 & 64
            if (r6 == 0) goto L3a
            java.lang.String r6 = r12.trialPeriod
            goto L3c
        L3a:
            r6 = r19
        L3c:
            r7 = r0 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L43
            boolean r7 = r12.isDiscounted
            goto L45
        L43:
            r7 = r20
        L45:
            r8 = r0 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L4c
            boolean r8 = r12.inGracePeriod
            goto L4e
        L4c:
            r8 = r21
        L4e:
            r9 = r0 & 512(0x200, float:7.17E-43)
            if (r9 == 0) goto L55
            java.lang.String r9 = r12.expirationDate
            goto L57
        L55:
            r9 = r22
        L57:
            r10 = r0 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L5e
            long r10 = r12.expirationTimestamp
            goto L60
        L5e:
            r10 = r23
        L60:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L7f
            java.lang.String r0 = r12.expirationDateFormattedInShortMonthDayYear
            r27 = r0
        L68:
            r14 = r12
            r15 = r13
            r16 = r1
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            goto L82
        L7f:
            r27 = r25
            goto L68
        L82:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r12 = r14.copy(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r27)
            return r12
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.period
            return r0
    }

    public final java.lang.String component10() {
            r0 = this;
            java.lang.String r0 = r0.expirationDate
            return r0
    }

    public final long component11() {
            r2 = this;
            long r0 = r2.expirationTimestamp
            return r0
    }

    public final java.lang.String component12() {
            r0 = this;
            java.lang.String r0 = r0.expirationDateFormattedInShortMonthDayYear
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.salableAdamId
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.agreedToPrice
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.paidPrice
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.trialOfferPeriod
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.trialPeriod
            return r0
    }

    public final boolean component8() {
            r0 = this;
            boolean r0 = r0.isDiscounted
            return r0
    }

    public final boolean component9() {
            r0 = this;
            boolean r0 = r0.inGracePeriod
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.Plan copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, boolean r9, java.lang.String r10, long r11, java.lang.String r13) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.Plan r0 = new com.apple.android.music.storeapi.model.responses.subscription.Plan
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.storeapi.model.responses.subscription.Plan
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r8 = (com.apple.android.music.storeapi.model.responses.subscription.Plan) r8
            java.lang.String r1 = r7.period
            java.lang.String r3 = r8.period
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r7.displayName
            java.lang.String r3 = r8.displayName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r7.salableAdamId
            java.lang.String r3 = r8.salableAdamId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r7.agreedToPrice
            java.lang.String r3 = r8.agreedToPrice
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r7.paidPrice
            java.lang.String r3 = r8.paidPrice
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r7.trialOfferPeriod
            java.lang.String r3 = r8.trialOfferPeriod
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r7.trialPeriod
            java.lang.String r3 = r8.trialPeriod
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            boolean r1 = r7.isDiscounted
            boolean r3 = r8.isDiscounted
            if (r1 == r3) goto L60
            return r2
        L60:
            boolean r1 = r7.inGracePeriod
            boolean r3 = r8.inGracePeriod
            if (r1 == r3) goto L67
            return r2
        L67:
            java.lang.String r1 = r7.expirationDate
            java.lang.String r3 = r8.expirationDate
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L72
            return r2
        L72:
            long r3 = r7.expirationTimestamp
            long r5 = r8.expirationTimestamp
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L7b
            return r2
        L7b:
            java.lang.String r7 = r7.expirationDateFormattedInShortMonthDayYear
            java.lang.String r8 = r8.expirationDateFormattedInShortMonthDayYear
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L86
            return r2
        L86:
            return r0
    }

    public final java.lang.String getAgreedToPrice() {
            r0 = this;
            java.lang.String r0 = r0.agreedToPrice
            return r0
    }

    public final java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }

    public final java.lang.String getExpirationDate() {
            r0 = this;
            java.lang.String r0 = r0.expirationDate
            return r0
    }

    public final java.lang.String getExpirationDateFormattedInShortMonthDayYear() {
            r0 = this;
            java.lang.String r0 = r0.expirationDateFormattedInShortMonthDayYear
            return r0
    }

    public final long getExpirationTimestamp() {
            r2 = this;
            long r0 = r2.expirationTimestamp
            return r0
    }

    public final boolean getInGracePeriod() {
            r0 = this;
            boolean r0 = r0.inGracePeriod
            return r0
    }

    public final java.lang.String getPaidPrice() {
            r0 = this;
            java.lang.String r0 = r0.paidPrice
            return r0
    }

    public final java.lang.String getPeriod() {
            r0 = this;
            java.lang.String r0 = r0.period
            return r0
    }

    public final java.lang.String getSalableAdamId() {
            r0 = this;
            java.lang.String r0 = r0.salableAdamId
            return r0
    }

    public final java.lang.String getTrialOfferPeriod() {
            r0 = this;
            java.lang.String r0 = r0.trialOfferPeriod
            return r0
    }

    public final java.lang.String getTrialPeriod() {
            r0 = this;
            java.lang.String r0 = r0.trialPeriod
            return r0
    }

    public int hashCode() {
            r5 = this;
            java.lang.String r0 = r5.period
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            java.lang.String r3 = r5.displayName
            if (r3 != 0) goto L14
            r3 = r1
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.salableAdamId
            if (r3 != 0) goto L20
            r3 = r1
            goto L24
        L20:
            int r3 = r3.hashCode()
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.agreedToPrice
            if (r3 != 0) goto L2c
            r3 = r1
            goto L30
        L2c:
            int r3 = r3.hashCode()
        L30:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.paidPrice
            if (r3 != 0) goto L38
            r3 = r1
            goto L3c
        L38:
            int r3 = r3.hashCode()
        L3c:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.trialOfferPeriod
            if (r3 != 0) goto L44
            r3 = r1
            goto L48
        L44:
            int r3 = r3.hashCode()
        L48:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.trialPeriod
            if (r3 != 0) goto L50
            r3 = r1
            goto L54
        L50:
            int r3 = r3.hashCode()
        L54:
            int r0 = r0 + r3
            int r0 = r0 * r2
            boolean r3 = r5.isDiscounted
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r5.inGracePeriod
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r3 = r5.expirationDate
            if (r3 != 0) goto L68
            r3 = r1
            goto L6c
        L68:
            int r3 = r3.hashCode()
        L6c:
            int r0 = r0 + r3
            int r0 = r0 * r2
            long r3 = r5.expirationTimestamp
            int r0 = F9.h.b(r0, r2, r3)
            java.lang.String r5 = r5.expirationDateFormattedInShortMonthDayYear
            if (r5 != 0) goto L79
            goto L7d
        L79:
            int r1 = r5.hashCode()
        L7d:
            int r0 = r0 + r1
            return r0
    }

    public final boolean isDiscounted() {
            r0 = this;
            boolean r0 = r0.isDiscounted
            return r0
    }

    public java.lang.String toString() {
            r15 = this;
            java.lang.String r0 = r15.period
            java.lang.String r1 = r15.displayName
            java.lang.String r2 = r15.salableAdamId
            java.lang.String r3 = r15.agreedToPrice
            java.lang.String r4 = r15.paidPrice
            java.lang.String r5 = r15.trialOfferPeriod
            java.lang.String r6 = r15.trialPeriod
            boolean r7 = r15.isDiscounted
            boolean r8 = r15.inGracePeriod
            java.lang.String r9 = r15.expirationDate
            long r10 = r15.expirationTimestamp
            java.lang.String r15 = r15.expirationDateFormattedInShortMonthDayYear
            java.lang.String r12 = "Plan(period="
            java.lang.String r13 = ", displayName="
            java.lang.String r14 = ", salableAdamId="
            java.lang.StringBuilder r0 = A6.m.b(r12, r0, r13, r1, r14)
            java.lang.String r1 = ", agreedToPrice="
            java.lang.String r12 = ", paidPrice="
            G4.A.c(r0, r2, r1, r3, r12)
            java.lang.String r1 = ", trialOfferPeriod="
            java.lang.String r2 = ", trialPeriod="
            G4.A.c(r0, r4, r1, r5, r2)
            r0.append(r6)
            java.lang.String r1 = ", isDiscounted="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", inGracePeriod="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", expirationDate="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", expirationTimestamp="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ", expirationDateFormattedInShortMonthDayYear="
            r0.append(r1)
            r0.append(r15)
            java.lang.String r15 = ")"
            r0.append(r15)
            java.lang.String r15 = r0.toString()
            return r15
    }
}
