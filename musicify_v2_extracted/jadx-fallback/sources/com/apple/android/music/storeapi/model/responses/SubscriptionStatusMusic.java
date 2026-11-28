package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00015B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J²\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0005\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0007\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\b\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\n\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u000b\u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\f\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u000f\u0010\u0017R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001f¨\u00066"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "", "status", "", "reason", "isAutoRenewEnabled", "", "isInFreeTrial", "isFamilySubscription", "hasOfflineSlots", "isPurchaser", "isAdmin", "isNotEligibleForFreeTrial", "expirationDate", "source", "isUnlinked", "subscriptionPartner", "isCipFunded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)V", "getStatus", "()Ljava/lang/String;", "getReason", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasOfflineSlots", "getExpirationDate", "getSource", "getSubscriptionPartner$annotations", "()V", "getSubscriptionPartner", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "equals", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionStatusMusic {
    public static final com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic.Companion Companion = null;
    private final java.lang.String expirationDate;
    private final java.lang.Boolean hasOfflineSlots;
    private final java.lang.Boolean isAdmin;
    private final java.lang.Boolean isAutoRenewEnabled;
    private final boolean isCipFunded;
    private final java.lang.Boolean isFamilySubscription;
    private final java.lang.Boolean isInFreeTrial;
    private final java.lang.Boolean isNotEligibleForFreeTrial;
    private final java.lang.Boolean isPurchaser;
    private final java.lang.Boolean isUnlinked;
    private final java.lang.String reason;
    private final java.lang.String source;
    private final java.lang.String status;

    @com.google.gson.annotations.SerializedName("partner")
    private final java.lang.String subscriptionPartner;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic$Companion;", "", "<init>", "()V", "getDisabledSubscription", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic getDisabledSubscription() {
                r17 = this;
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic
                r15 = 16382(0x3ffe, float:2.2956E-41)
                r16 = 0
                java.lang.String r1 = "Disabled"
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
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic$Companion r0 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic.Companion = r0
            return
    }

    public SubscriptionStatusMusic(java.lang.String r2, java.lang.String r3, java.lang.Boolean r4, java.lang.Boolean r5, java.lang.Boolean r6, java.lang.Boolean r7, java.lang.Boolean r8, java.lang.Boolean r9, java.lang.Boolean r10, java.lang.String r11, java.lang.String r12, java.lang.Boolean r13, java.lang.String r14, boolean r15) {
            r1 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.status = r2
            r1.reason = r3
            r1.isAutoRenewEnabled = r4
            r1.isInFreeTrial = r5
            r1.isFamilySubscription = r6
            r1.hasOfflineSlots = r7
            r1.isPurchaser = r8
            r1.isAdmin = r9
            r1.isNotEligibleForFreeTrial = r10
            r1.expirationDate = r11
            r1.source = r12
            r1.isUnlinked = r13
            r1.subscriptionPartner = r14
            r1.isCipFunded = r15
            return
    }

    public /* synthetic */ SubscriptionStatusMusic(java.lang.String r15, java.lang.String r16, java.lang.Boolean r17, java.lang.Boolean r18, java.lang.Boolean r19, java.lang.Boolean r20, java.lang.Boolean r21, java.lang.Boolean r22, java.lang.Boolean r23, java.lang.String r24, java.lang.String r25, java.lang.Boolean r26, java.lang.String r27, boolean r28, int r29, kotlin.jvm.internal.C5263g r30) {
            r14 = this;
            r0 = r29
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto Lb
        L9:
            r1 = r16
        Lb:
            r3 = r0 & 4
            if (r3 == 0) goto L11
            r3 = r2
            goto L13
        L11:
            r3 = r17
        L13:
            r4 = r0 & 8
            if (r4 == 0) goto L19
            r4 = r2
            goto L1b
        L19:
            r4 = r18
        L1b:
            r5 = r0 & 16
            if (r5 == 0) goto L21
            r5 = r2
            goto L23
        L21:
            r5 = r19
        L23:
            r6 = r0 & 32
            if (r6 == 0) goto L29
            r6 = r2
            goto L2b
        L29:
            r6 = r20
        L2b:
            r7 = r0 & 64
            if (r7 == 0) goto L31
            r7 = r2
            goto L33
        L31:
            r7 = r21
        L33:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L39
            r8 = r2
            goto L3b
        L39:
            r8 = r22
        L3b:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L41
            r9 = r2
            goto L43
        L41:
            r9 = r23
        L43:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L49
            r10 = r2
            goto L4b
        L49:
            r10 = r24
        L4b:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L51
            r11 = r2
            goto L53
        L51:
            r11 = r25
        L53:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L59
            r12 = r2
            goto L5b
        L59:
            r12 = r26
        L5b:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto L60
            goto L62
        L60:
            r2 = r27
        L62:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L86
            r0 = 0
            r30 = r0
        L69:
            r16 = r14
            r17 = r15
            r18 = r1
            r29 = r2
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
            goto L89
        L86:
            r30 = r28
            goto L69
        L89:
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic copy$default(com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r14, java.lang.String r15, java.lang.String r16, java.lang.Boolean r17, java.lang.Boolean r18, java.lang.Boolean r19, java.lang.Boolean r20, java.lang.Boolean r21, java.lang.Boolean r22, java.lang.Boolean r23, java.lang.String r24, java.lang.String r25, java.lang.Boolean r26, java.lang.String r27, boolean r28, int r29, java.lang.Object r30) {
            r0 = r29
            r1 = r0 & 1
            if (r1 == 0) goto L9
            java.lang.String r1 = r14.status
            goto La
        L9:
            r1 = r15
        La:
            r2 = r0 & 2
            if (r2 == 0) goto L11
            java.lang.String r2 = r14.reason
            goto L13
        L11:
            r2 = r16
        L13:
            r3 = r0 & 4
            if (r3 == 0) goto L1a
            java.lang.Boolean r3 = r14.isAutoRenewEnabled
            goto L1c
        L1a:
            r3 = r17
        L1c:
            r4 = r0 & 8
            if (r4 == 0) goto L23
            java.lang.Boolean r4 = r14.isInFreeTrial
            goto L25
        L23:
            r4 = r18
        L25:
            r5 = r0 & 16
            if (r5 == 0) goto L2c
            java.lang.Boolean r5 = r14.isFamilySubscription
            goto L2e
        L2c:
            r5 = r19
        L2e:
            r6 = r0 & 32
            if (r6 == 0) goto L35
            java.lang.Boolean r6 = r14.hasOfflineSlots
            goto L37
        L35:
            r6 = r20
        L37:
            r7 = r0 & 64
            if (r7 == 0) goto L3e
            java.lang.Boolean r7 = r14.isPurchaser
            goto L40
        L3e:
            r7 = r21
        L40:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L47
            java.lang.Boolean r8 = r14.isAdmin
            goto L49
        L47:
            r8 = r22
        L49:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L50
            java.lang.Boolean r9 = r14.isNotEligibleForFreeTrial
            goto L52
        L50:
            r9 = r23
        L52:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L59
            java.lang.String r10 = r14.expirationDate
            goto L5b
        L59:
            r10 = r24
        L5b:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L62
            java.lang.String r11 = r14.source
            goto L64
        L62:
            r11 = r25
        L64:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L6b
            java.lang.Boolean r12 = r14.isUnlinked
            goto L6d
        L6b:
            r12 = r26
        L6d:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto L74
            java.lang.String r13 = r14.subscriptionPartner
            goto L76
        L74:
            r13 = r27
        L76:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L9a
            boolean r0 = r14.isCipFunded
            r29 = r0
        L7e:
            r15 = r14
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
            r26 = r11
            r27 = r12
            r28 = r13
            goto L9d
        L9a:
            r29 = r28
            goto L7e
        L9d:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r14 = r15.copy(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            return r14
    }

    public static /* synthetic */ void getSubscriptionPartner$annotations() {
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final java.lang.String component10() {
            r0 = this;
            java.lang.String r0 = r0.expirationDate
            return r0
    }

    public final java.lang.String component11() {
            r0 = this;
            java.lang.String r0 = r0.source
            return r0
    }

    public final java.lang.Boolean component12() {
            r0 = this;
            java.lang.Boolean r0 = r0.isUnlinked
            return r0
    }

    public final java.lang.String component13() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionPartner
            return r0
    }

    public final boolean component14() {
            r0 = this;
            boolean r0 = r0.isCipFunded
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.reason
            return r0
    }

    public final java.lang.Boolean component3() {
            r0 = this;
            java.lang.Boolean r0 = r0.isAutoRenewEnabled
            return r0
    }

    public final java.lang.Boolean component4() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInFreeTrial
            return r0
    }

    public final java.lang.Boolean component5() {
            r0 = this;
            java.lang.Boolean r0 = r0.isFamilySubscription
            return r0
    }

    public final java.lang.Boolean component6() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasOfflineSlots
            return r0
    }

    public final java.lang.Boolean component7() {
            r0 = this;
            java.lang.Boolean r0 = r0.isPurchaser
            return r0
    }

    public final java.lang.Boolean component8() {
            r0 = this;
            java.lang.Boolean r0 = r0.isAdmin
            return r0
    }

    public final java.lang.Boolean component9() {
            r0 = this;
            java.lang.Boolean r0 = r0.isNotEligibleForFreeTrial
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic copy(java.lang.String r17, java.lang.String r18, java.lang.Boolean r19, java.lang.Boolean r20, java.lang.Boolean r21, java.lang.Boolean r22, java.lang.Boolean r23, java.lang.Boolean r24, java.lang.Boolean r25, java.lang.String r26, java.lang.String r27, java.lang.Boolean r28, java.lang.String r29, boolean r30) {
            r16 = this;
            java.lang.String r0 = "status"
            r2 = r17
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r13 = r28
            r14 = r29
            r15 = r30
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r5 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic) r5
            java.lang.String r1 = r4.status
            java.lang.String r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.reason
            java.lang.String r3 = r5.reason
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Boolean r1 = r4.isAutoRenewEnabled
            java.lang.Boolean r3 = r5.isAutoRenewEnabled
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Boolean r1 = r4.isInFreeTrial
            java.lang.Boolean r3 = r5.isInFreeTrial
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Boolean r1 = r4.isFamilySubscription
            java.lang.Boolean r3 = r5.isFamilySubscription
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Boolean r1 = r4.hasOfflineSlots
            java.lang.Boolean r3 = r5.hasOfflineSlots
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.Boolean r1 = r4.isPurchaser
            java.lang.Boolean r3 = r5.isPurchaser
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.Boolean r1 = r4.isAdmin
            java.lang.Boolean r3 = r5.isAdmin
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.Boolean r1 = r4.isNotEligibleForFreeTrial
            java.lang.Boolean r3 = r5.isNotEligibleForFreeTrial
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.String r1 = r4.expirationDate
            java.lang.String r3 = r5.expirationDate
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            java.lang.String r1 = r4.source
            java.lang.String r3 = r5.source
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            java.lang.Boolean r1 = r4.isUnlinked
            java.lang.Boolean r3 = r5.isUnlinked
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            java.lang.String r1 = r4.subscriptionPartner
            java.lang.String r3 = r5.subscriptionPartner
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L9b
            return r2
        L9b:
            boolean r4 = r4.isCipFunded
            boolean r5 = r5.isCipFunded
            if (r4 == r5) goto La2
            return r2
        La2:
            return r0
    }

    public final java.lang.String getExpirationDate() {
            r0 = this;
            java.lang.String r0 = r0.expirationDate
            return r0
    }

    public final java.lang.Boolean getHasOfflineSlots() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasOfflineSlots
            return r0
    }

    public final java.lang.String getReason() {
            r0 = this;
            java.lang.String r0 = r0.reason
            return r0
    }

    public final java.lang.String getSource() {
            r0 = this;
            java.lang.String r0 = r0.source
            return r0
    }

    public final java.lang.String getStatus() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final java.lang.String getSubscriptionPartner() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionPartner
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.status
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r3.reason
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isAutoRenewEnabled
            if (r1 != 0) goto L1c
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isInFreeTrial
            if (r1 != 0) goto L29
            r1 = r2
            goto L2d
        L29:
            int r1 = r1.hashCode()
        L2d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isFamilySubscription
            if (r1 != 0) goto L36
            r1 = r2
            goto L3a
        L36:
            int r1 = r1.hashCode()
        L3a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.hasOfflineSlots
            if (r1 != 0) goto L43
            r1 = r2
            goto L47
        L43:
            int r1 = r1.hashCode()
        L47:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isPurchaser
            if (r1 != 0) goto L50
            r1 = r2
            goto L54
        L50:
            int r1 = r1.hashCode()
        L54:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isAdmin
            if (r1 != 0) goto L5d
            r1 = r2
            goto L61
        L5d:
            int r1 = r1.hashCode()
        L61:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isNotEligibleForFreeTrial
            if (r1 != 0) goto L6a
            r1 = r2
            goto L6e
        L6a:
            int r1 = r1.hashCode()
        L6e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.expirationDate
            if (r1 != 0) goto L77
            r1 = r2
            goto L7b
        L77:
            int r1 = r1.hashCode()
        L7b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.source
            if (r1 != 0) goto L84
            r1 = r2
            goto L88
        L84:
            int r1 = r1.hashCode()
        L88:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isUnlinked
            if (r1 != 0) goto L91
            r1 = r2
            goto L95
        L91:
            int r1 = r1.hashCode()
        L95:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.subscriptionPartner
            if (r1 != 0) goto L9d
            goto La1
        L9d:
            int r2 = r1.hashCode()
        La1:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r3 = r3.isCipFunded
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.Boolean isAdmin() {
            r0 = this;
            java.lang.Boolean r0 = r0.isAdmin
            return r0
    }

    public final java.lang.Boolean isAutoRenewEnabled() {
            r0 = this;
            java.lang.Boolean r0 = r0.isAutoRenewEnabled
            return r0
    }

    public final boolean isCipFunded() {
            r0 = this;
            boolean r0 = r0.isCipFunded
            return r0
    }

    public final java.lang.Boolean isFamilySubscription() {
            r0 = this;
            java.lang.Boolean r0 = r0.isFamilySubscription
            return r0
    }

    public final java.lang.Boolean isInFreeTrial() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInFreeTrial
            return r0
    }

    public final java.lang.Boolean isNotEligibleForFreeTrial() {
            r0 = this;
            java.lang.Boolean r0 = r0.isNotEligibleForFreeTrial
            return r0
    }

    public final java.lang.Boolean isPurchaser() {
            r0 = this;
            java.lang.Boolean r0 = r0.isPurchaser
            return r0
    }

    public final java.lang.Boolean isUnlinked() {
            r0 = this;
            java.lang.Boolean r0 = r0.isUnlinked
            return r0
    }

    public java.lang.String toString() {
            r16 = this;
            r0 = r16
            java.lang.String r1 = r0.status
            java.lang.String r2 = r0.reason
            java.lang.Boolean r3 = r0.isAutoRenewEnabled
            java.lang.Boolean r4 = r0.isInFreeTrial
            java.lang.Boolean r5 = r0.isFamilySubscription
            java.lang.Boolean r6 = r0.hasOfflineSlots
            java.lang.Boolean r7 = r0.isPurchaser
            java.lang.Boolean r8 = r0.isAdmin
            java.lang.Boolean r9 = r0.isNotEligibleForFreeTrial
            java.lang.String r10 = r0.expirationDate
            java.lang.String r11 = r0.source
            java.lang.Boolean r12 = r0.isUnlinked
            java.lang.String r13 = r0.subscriptionPartner
            boolean r0 = r0.isCipFunded
            java.lang.String r14 = "SubscriptionStatusMusic(status="
            java.lang.String r15 = ", reason="
            r16 = r0
            java.lang.String r0 = ", isAutoRenewEnabled="
            java.lang.StringBuilder r0 = A6.m.b(r14, r1, r15, r2, r0)
            r0.append(r3)
            java.lang.String r1 = ", isInFreeTrial="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", isFamilySubscription="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", hasOfflineSlots="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", isPurchaser="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", isAdmin="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", isNotEligibleForFreeTrial="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", expirationDate="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ", source="
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = ", isUnlinked="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = ", subscriptionPartner="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = ", isCipFunded="
            r0.append(r1)
            r1 = r16
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
