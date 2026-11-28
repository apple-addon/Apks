package com.apple.android.music.storeapi.model.responses.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010!\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\"\u001a\u00020\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J³\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00103\u001a\u00020\u00032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017¨\u00068"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;", "", "isSalableSelected", "", "buyParams", "", "period", "price", "trialPrice", "isFreeTrial", "trialOfferPeriod", "isDiscounted", "displayName", "trialPeriod", "adamId", "salableAdamId", "isStudent", "isSharable", "subscriptionType", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "()Z", "getBuyParams", "()Ljava/lang/String;", "getPeriod", "getPrice", "getTrialPrice", "getTrialOfferPeriod", "getDisplayName", "getTrialPeriod", "getAdamId", "getSalableAdamId", "getSubscriptionType", "getAdamIdValue", "getIsStudent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RenewalOptions {
    private final java.lang.String adamId;
    private final java.lang.String buyParams;
    private final java.lang.String displayName;
    private final boolean isDiscounted;
    private final boolean isFreeTrial;
    private final boolean isSalableSelected;
    private final boolean isSharable;
    private final boolean isStudent;
    private final java.lang.String period;
    private final java.lang.String price;
    private final java.lang.String salableAdamId;
    private final java.lang.String subscriptionType;
    private final java.lang.String trialOfferPeriod;
    private final java.lang.String trialPeriod;
    private final java.lang.String trialPrice;

    public RenewalOptions() {
            r18 = this;
            r16 = 32767(0x7fff, float:4.5916E-41)
            r17 = 0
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
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r0 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public RenewalOptions(boolean r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, java.lang.String r7, boolean r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, boolean r13, boolean r14, java.lang.String r15) {
            r0 = this;
            r0.<init>()
            r0.isSalableSelected = r1
            r0.buyParams = r2
            r0.period = r3
            r0.price = r4
            r0.trialPrice = r5
            r0.isFreeTrial = r6
            r0.trialOfferPeriod = r7
            r0.isDiscounted = r8
            r0.displayName = r9
            r0.trialPeriod = r10
            r0.adamId = r11
            r0.salableAdamId = r12
            r0.isStudent = r13
            r0.isSharable = r14
            r0.subscriptionType = r15
            return
    }

    public /* synthetic */ RenewalOptions(boolean r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, java.lang.String r23, boolean r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, boolean r29, boolean r30, java.lang.String r31, int r32, kotlin.jvm.internal.C5263g r33) {
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            if (r1 == 0) goto L8
            r1 = 0
            goto La
        L8:
            r1 = r17
        La:
            r3 = r0 & 2
            r4 = 0
            if (r3 == 0) goto L11
            r3 = r4
            goto L13
        L11:
            r3 = r18
        L13:
            r5 = r0 & 4
            if (r5 == 0) goto L19
            r5 = r4
            goto L1b
        L19:
            r5 = r19
        L1b:
            r6 = r0 & 8
            if (r6 == 0) goto L21
            r6 = r4
            goto L23
        L21:
            r6 = r20
        L23:
            r7 = r0 & 16
            if (r7 == 0) goto L29
            r7 = r4
            goto L2b
        L29:
            r7 = r21
        L2b:
            r8 = r0 & 32
            if (r8 == 0) goto L31
            r8 = 0
            goto L33
        L31:
            r8 = r22
        L33:
            r9 = r0 & 64
            if (r9 == 0) goto L39
            r9 = r4
            goto L3b
        L39:
            r9 = r23
        L3b:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L41
            r10 = 0
            goto L43
        L41:
            r10 = r24
        L43:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L49
            r11 = r4
            goto L4b
        L49:
            r11 = r25
        L4b:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L51
            r12 = r4
            goto L53
        L51:
            r12 = r26
        L53:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L59
            r13 = r4
            goto L5b
        L59:
            r13 = r27
        L5b:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L61
            r14 = r4
            goto L63
        L61:
            r14 = r28
        L63:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L69
            r15 = 0
            goto L6b
        L69:
            r15 = r29
        L6b:
            r2 = r0 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L71
            r2 = 0
            goto L73
        L71:
            r2 = r30
        L73:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L98
            r32 = r4
        L79:
            r17 = r16
            r18 = r1
            r31 = r2
            r19 = r3
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r15
            goto L9b
        L98:
            r32 = r31
            goto L79
        L9b:
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions copy$default(com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r16, boolean r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, java.lang.String r23, boolean r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, boolean r29, boolean r30, java.lang.String r31, int r32, java.lang.Object r33) {
            r0 = r16
            r1 = r32
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            boolean r2 = r0.isSalableSelected
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            java.lang.String r3 = r0.buyParams
            goto L16
        L14:
            r3 = r18
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            java.lang.String r4 = r0.period
            goto L1f
        L1d:
            r4 = r19
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            java.lang.String r5 = r0.price
            goto L28
        L26:
            r5 = r20
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            java.lang.String r6 = r0.trialPrice
            goto L31
        L2f:
            r6 = r21
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            boolean r7 = r0.isFreeTrial
            goto L3a
        L38:
            r7 = r22
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            java.lang.String r8 = r0.trialOfferPeriod
            goto L43
        L41:
            r8 = r23
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            boolean r9 = r0.isDiscounted
            goto L4c
        L4a:
            r9 = r24
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            java.lang.String r10 = r0.displayName
            goto L55
        L53:
            r10 = r25
        L55:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L5c
            java.lang.String r11 = r0.trialPeriod
            goto L5e
        L5c:
            r11 = r26
        L5e:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L65
            java.lang.String r12 = r0.adamId
            goto L67
        L65:
            r12 = r27
        L67:
            r13 = r1 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6e
            java.lang.String r13 = r0.salableAdamId
            goto L70
        L6e:
            r13 = r28
        L70:
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L77
            boolean r14 = r0.isStudent
            goto L79
        L77:
            r14 = r29
        L79:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L80
            boolean r15 = r0.isSharable
            goto L82
        L80:
            r15 = r30
        L82:
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto La9
            java.lang.String r1 = r0.subscriptionType
            r32 = r1
        L8a:
            r17 = r0
            r18 = r2
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            goto Lac
        La9:
            r32 = r31
            goto L8a
        Lac:
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r0 = r17.copy(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return r0
    }

    public final boolean component1() {
            r0 = this;
            boolean r0 = r0.isSalableSelected
            return r0
    }

    public final java.lang.String component10() {
            r0 = this;
            java.lang.String r0 = r0.trialPeriod
            return r0
    }

    public final java.lang.String component11() {
            r0 = this;
            java.lang.String r0 = r0.adamId
            return r0
    }

    public final java.lang.String component12() {
            r0 = this;
            java.lang.String r0 = r0.salableAdamId
            return r0
    }

    public final boolean component13() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public final boolean component14() {
            r0 = this;
            boolean r0 = r0.isSharable
            return r0
    }

    public final java.lang.String component15() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionType
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.buyParams
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.period
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.price
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.trialPrice
            return r0
    }

    public final boolean component6() {
            r0 = this;
            boolean r0 = r0.isFreeTrial
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.trialOfferPeriod
            return r0
    }

    public final boolean component8() {
            r0 = this;
            boolean r0 = r0.isDiscounted
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions copy(boolean r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, java.lang.String r23, boolean r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, boolean r29, boolean r30, java.lang.String r31) {
            r16 = this;
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r0 = new com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r28
            r13 = r29
            r14 = r30
            r15 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions r5 = (com.apple.android.music.storeapi.model.responses.subscription.RenewalOptions) r5
            boolean r1 = r4.isSalableSelected
            boolean r3 = r5.isSalableSelected
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.buyParams
            java.lang.String r3 = r5.buyParams
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.period
            java.lang.String r3 = r5.period
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r1 = r4.price
            java.lang.String r3 = r5.price
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            java.lang.String r1 = r4.trialPrice
            java.lang.String r3 = r5.trialPrice
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            boolean r1 = r4.isFreeTrial
            boolean r3 = r5.isFreeTrial
            if (r1 == r3) goto L46
            return r2
        L46:
            java.lang.String r1 = r4.trialOfferPeriod
            java.lang.String r3 = r5.trialOfferPeriod
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            boolean r1 = r4.isDiscounted
            boolean r3 = r5.isDiscounted
            if (r1 == r3) goto L58
            return r2
        L58:
            java.lang.String r1 = r4.displayName
            java.lang.String r3 = r5.displayName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L63
            return r2
        L63:
            java.lang.String r1 = r4.trialPeriod
            java.lang.String r3 = r5.trialPeriod
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6e
            return r2
        L6e:
            java.lang.String r1 = r4.adamId
            java.lang.String r3 = r5.adamId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L79
            return r2
        L79:
            java.lang.String r1 = r4.salableAdamId
            java.lang.String r3 = r5.salableAdamId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L84
            return r2
        L84:
            boolean r1 = r4.isStudent
            boolean r3 = r5.isStudent
            if (r1 == r3) goto L8b
            return r2
        L8b:
            boolean r1 = r4.isSharable
            boolean r3 = r5.isSharable
            if (r1 == r3) goto L92
            return r2
        L92:
            java.lang.String r4 = r4.subscriptionType
            java.lang.String r5 = r5.subscriptionType
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L9d
            return r2
        L9d:
            return r0
    }

    public final java.lang.String getAdamId() {
            r0 = this;
            java.lang.String r0 = r0.adamId
            return r0
    }

    public final java.lang.String getAdamIdValue() {
            r1 = this;
            java.lang.String r0 = r1.salableAdamId
            if (r0 != 0) goto L7
            java.lang.String r1 = r1.adamId
            return r1
        L7:
            return r0
    }

    public final java.lang.String getBuyParams() {
            r0 = this;
            java.lang.String r0 = r0.buyParams
            return r0
    }

    public final java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }

    public final boolean getIsStudent() {
            r1 = this;
            boolean r0 = r1.isStudent
            if (r0 != 0) goto L11
            java.lang.String r1 = r1.subscriptionType
            java.lang.String r0 = "Student"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    public final java.lang.String getPeriod() {
            r0 = this;
            java.lang.String r0 = r0.period
            return r0
    }

    public final java.lang.String getPrice() {
            r0 = this;
            java.lang.String r0 = r0.price
            return r0
    }

    public final java.lang.String getSalableAdamId() {
            r0 = this;
            java.lang.String r0 = r0.salableAdamId
            return r0
    }

    public final java.lang.String getSubscriptionType() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionType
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

    public final java.lang.String getTrialPrice() {
            r0 = this;
            java.lang.String r0 = r0.trialPrice
            return r0
    }

    public int hashCode() {
            r4 = this;
            boolean r0 = r4.isSalableSelected
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.buyParams
            r3 = 0
            if (r2 != 0) goto L10
            r2 = r3
            goto L14
        L10:
            int r2 = r2.hashCode()
        L14:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.period
            if (r2 != 0) goto L1c
            r2 = r3
            goto L20
        L1c:
            int r2 = r2.hashCode()
        L20:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.price
            if (r2 != 0) goto L28
            r2 = r3
            goto L2c
        L28:
            int r2 = r2.hashCode()
        L2c:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.trialPrice
            if (r2 != 0) goto L34
            r2 = r3
            goto L38
        L34:
            int r2 = r2.hashCode()
        L38:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.isFreeTrial
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r4.trialOfferPeriod
            if (r2 != 0) goto L46
            r2 = r3
            goto L4a
        L46:
            int r2 = r2.hashCode()
        L4a:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.isDiscounted
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r4.displayName
            if (r2 != 0) goto L58
            r2 = r3
            goto L5c
        L58:
            int r2 = r2.hashCode()
        L5c:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.trialPeriod
            if (r2 != 0) goto L64
            r2 = r3
            goto L68
        L64:
            int r2 = r2.hashCode()
        L68:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.adamId
            if (r2 != 0) goto L70
            r2 = r3
            goto L74
        L70:
            int r2 = r2.hashCode()
        L74:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.salableAdamId
            if (r2 != 0) goto L7c
            r2 = r3
            goto L80
        L7c:
            int r2 = r2.hashCode()
        L80:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.isStudent
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r4.isSharable
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r4 = r4.subscriptionType
            if (r4 != 0) goto L93
            goto L97
        L93:
            int r3 = r4.hashCode()
        L97:
            int r0 = r0 + r3
            return r0
    }

    public final boolean isDiscounted() {
            r0 = this;
            boolean r0 = r0.isDiscounted
            return r0
    }

    public final boolean isFreeTrial() {
            r0 = this;
            boolean r0 = r0.isFreeTrial
            return r0
    }

    public final boolean isSalableSelected() {
            r0 = this;
            boolean r0 = r0.isSalableSelected
            return r0
    }

    public final boolean isSharable() {
            r0 = this;
            boolean r0 = r0.isSharable
            return r0
    }

    public final boolean isStudent() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public java.lang.String toString() {
            r16 = this;
            r0 = r16
            boolean r1 = r0.isSalableSelected
            java.lang.String r2 = r0.buyParams
            java.lang.String r3 = r0.period
            java.lang.String r4 = r0.price
            java.lang.String r5 = r0.trialPrice
            boolean r6 = r0.isFreeTrial
            java.lang.String r7 = r0.trialOfferPeriod
            boolean r8 = r0.isDiscounted
            java.lang.String r9 = r0.displayName
            java.lang.String r10 = r0.trialPeriod
            java.lang.String r11 = r0.adamId
            java.lang.String r12 = r0.salableAdamId
            boolean r13 = r0.isStudent
            boolean r14 = r0.isSharable
            java.lang.String r0 = r0.subscriptionType
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r16 = r0
            java.lang.String r0 = "RenewalOptions(isSalableSelected="
            r15.<init>(r0)
            r15.append(r1)
            java.lang.String r0 = ", buyParams="
            r15.append(r0)
            r15.append(r2)
            java.lang.String r0 = ", period="
            r15.append(r0)
            java.lang.String r0 = ", price="
            java.lang.String r1 = ", trialPrice="
            G4.A.c(r15, r3, r0, r4, r1)
            r15.append(r5)
            java.lang.String r0 = ", isFreeTrial="
            r15.append(r0)
            r15.append(r6)
            java.lang.String r0 = ", trialOfferPeriod="
            r15.append(r0)
            r15.append(r7)
            java.lang.String r0 = ", isDiscounted="
            r15.append(r0)
            r15.append(r8)
            java.lang.String r0 = ", displayName="
            r15.append(r0)
            java.lang.String r0 = ", trialPeriod="
            java.lang.String r1 = ", adamId="
            G4.A.c(r15, r9, r0, r10, r1)
            java.lang.String r0 = ", salableAdamId="
            java.lang.String r1 = ", isStudent="
            G4.A.c(r15, r11, r0, r12, r1)
            r15.append(r13)
            java.lang.String r0 = ", isSharable="
            r15.append(r0)
            r15.append(r14)
            java.lang.String r0 = ", subscriptionType="
            r15.append(r0)
            java.lang.String r0 = ")"
            r1 = r16
            java.lang.String r0 = J3.B.a(r15, r1, r0)
            return r0
    }
}
