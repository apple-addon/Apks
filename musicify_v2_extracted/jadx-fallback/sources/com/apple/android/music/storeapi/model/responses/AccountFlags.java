package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019JÚ\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u000fHÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\n\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u000b\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\f\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\r\u0010\u0019R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0010\u0010\u0019R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b%\u0010\u0019R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b&\u0010\u0019R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b'\u0010\u0019R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0014\u0010\u0019R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b(\u0010\u0019¨\u0006A"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", "", "personalization", "", "underThirteen", "identityLastVerified", "", "verifiedExpirationDate", "retailDemo", "autoPlay", "isDisabledAccount", "isRestrictedAccount", "isManagedAccount", "isInRestrictedRegion", "accountFlagsVersion", "", "isInBadCredit", "hasAgreedToTerms", "hasAgreedToAppClipTerms", "hasWatchHardwareOffer", "isInFamily", "hasSubscriptionFamilySharingEnabled", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getPersonalization", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnderThirteen", "getIdentityLastVerified", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVerifiedExpirationDate", "getRetailDemo", "getAutoPlay", "getAccountFlagsVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasAgreedToTerms", "getHasAgreedToAppClipTerms", "getHasWatchHardwareOffer", "getHasSubscriptionFamilySharingEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", "equals", "other", "hashCode", "toString", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountFlags {
    private final java.lang.Integer accountFlagsVersion;
    private final java.lang.Boolean autoPlay;
    private final java.lang.Boolean hasAgreedToAppClipTerms;
    private final java.lang.Boolean hasAgreedToTerms;
    private final java.lang.Boolean hasSubscriptionFamilySharingEnabled;
    private final java.lang.Boolean hasWatchHardwareOffer;
    private final java.lang.Long identityLastVerified;
    private final java.lang.Boolean isDisabledAccount;
    private final java.lang.Boolean isInBadCredit;
    private final java.lang.Boolean isInFamily;
    private final java.lang.Boolean isInRestrictedRegion;
    private final java.lang.Boolean isManagedAccount;
    private final java.lang.Boolean isRestrictedAccount;
    private final java.lang.Boolean personalization;
    private final java.lang.Boolean retailDemo;
    private final java.lang.Boolean underThirteen;
    private final java.lang.Long verifiedExpirationDate;

    public AccountFlags(java.lang.Boolean r1, java.lang.Boolean r2, java.lang.Long r3, java.lang.Long r4, java.lang.Boolean r5, java.lang.Boolean r6, java.lang.Boolean r7, java.lang.Boolean r8, java.lang.Boolean r9, java.lang.Boolean r10, java.lang.Integer r11, java.lang.Boolean r12, java.lang.Boolean r13, java.lang.Boolean r14, java.lang.Boolean r15, java.lang.Boolean r16, java.lang.Boolean r17) {
            r0 = this;
            r0.<init>()
            r0.personalization = r1
            r0.underThirteen = r2
            r0.identityLastVerified = r3
            r0.verifiedExpirationDate = r4
            r0.retailDemo = r5
            r0.autoPlay = r6
            r0.isDisabledAccount = r7
            r0.isRestrictedAccount = r8
            r0.isManagedAccount = r9
            r0.isInRestrictedRegion = r10
            r0.accountFlagsVersion = r11
            r0.isInBadCredit = r12
            r0.hasAgreedToTerms = r13
            r0.hasAgreedToAppClipTerms = r14
            r0.hasWatchHardwareOffer = r15
            r1 = r16
            r0.isInFamily = r1
            r1 = r17
            r0.hasSubscriptionFamilySharingEnabled = r1
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.AccountFlags copy$default(com.apple.android.music.storeapi.model.responses.AccountFlags r17, java.lang.Boolean r18, java.lang.Boolean r19, java.lang.Long r20, java.lang.Long r21, java.lang.Boolean r22, java.lang.Boolean r23, java.lang.Boolean r24, java.lang.Boolean r25, java.lang.Boolean r26, java.lang.Boolean r27, java.lang.Integer r28, java.lang.Boolean r29, java.lang.Boolean r30, java.lang.Boolean r31, java.lang.Boolean r32, java.lang.Boolean r33, java.lang.Boolean r34, int r35, java.lang.Object r36) {
            r0 = r17
            r1 = r35
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            java.lang.Boolean r2 = r0.personalization
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            java.lang.Boolean r3 = r0.underThirteen
            goto L16
        L14:
            r3 = r19
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            java.lang.Long r4 = r0.identityLastVerified
            goto L1f
        L1d:
            r4 = r20
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            java.lang.Long r5 = r0.verifiedExpirationDate
            goto L28
        L26:
            r5 = r21
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            java.lang.Boolean r6 = r0.retailDemo
            goto L31
        L2f:
            r6 = r22
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            java.lang.Boolean r7 = r0.autoPlay
            goto L3a
        L38:
            r7 = r23
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            java.lang.Boolean r8 = r0.isDisabledAccount
            goto L43
        L41:
            r8 = r24
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            java.lang.Boolean r9 = r0.isRestrictedAccount
            goto L4c
        L4a:
            r9 = r25
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            java.lang.Boolean r10 = r0.isManagedAccount
            goto L55
        L53:
            r10 = r26
        L55:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L5c
            java.lang.Boolean r11 = r0.isInRestrictedRegion
            goto L5e
        L5c:
            r11 = r27
        L5e:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L65
            java.lang.Integer r12 = r0.accountFlagsVersion
            goto L67
        L65:
            r12 = r28
        L67:
            r13 = r1 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6e
            java.lang.Boolean r13 = r0.isInBadCredit
            goto L70
        L6e:
            r13 = r29
        L70:
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L77
            java.lang.Boolean r14 = r0.hasAgreedToTerms
            goto L79
        L77:
            r14 = r30
        L79:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L80
            java.lang.Boolean r15 = r0.hasAgreedToAppClipTerms
            goto L82
        L80:
            r15 = r31
        L82:
            r18 = r2
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L8b
            java.lang.Boolean r2 = r0.hasWatchHardwareOffer
            goto L8d
        L8b:
            r2 = r32
        L8d:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            if (r16 == 0) goto L97
            java.lang.Boolean r1 = r0.isInFamily
            goto L99
        L97:
            r1 = r33
        L99:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r35 & r16
            if (r16 == 0) goto Lc8
            r19 = r1
            java.lang.Boolean r1 = r0.hasSubscriptionFamilySharingEnabled
            r34 = r19
            r35 = r1
            r33 = r2
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
            r19 = r18
            r18 = r0
            goto Lec
        Lc8:
            r35 = r34
            r34 = r1
            r19 = r18
            r18 = r0
            r33 = r2
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
        Lec:
            com.apple.android.music.storeapi.model.responses.AccountFlags r0 = r18.copy(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            return r0
    }

    public final java.lang.Boolean component1() {
            r0 = this;
            java.lang.Boolean r0 = r0.personalization
            return r0
    }

    public final java.lang.Boolean component10() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInRestrictedRegion
            return r0
    }

    public final java.lang.Integer component11() {
            r0 = this;
            java.lang.Integer r0 = r0.accountFlagsVersion
            return r0
    }

    public final java.lang.Boolean component12() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInBadCredit
            return r0
    }

    public final java.lang.Boolean component13() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasAgreedToTerms
            return r0
    }

    public final java.lang.Boolean component14() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasAgreedToAppClipTerms
            return r0
    }

    public final java.lang.Boolean component15() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasWatchHardwareOffer
            return r0
    }

    public final java.lang.Boolean component16() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInFamily
            return r0
    }

    public final java.lang.Boolean component17() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasSubscriptionFamilySharingEnabled
            return r0
    }

    public final java.lang.Boolean component2() {
            r0 = this;
            java.lang.Boolean r0 = r0.underThirteen
            return r0
    }

    public final java.lang.Long component3() {
            r0 = this;
            java.lang.Long r0 = r0.identityLastVerified
            return r0
    }

    public final java.lang.Long component4() {
            r0 = this;
            java.lang.Long r0 = r0.verifiedExpirationDate
            return r0
    }

    public final java.lang.Boolean component5() {
            r0 = this;
            java.lang.Boolean r0 = r0.retailDemo
            return r0
    }

    public final java.lang.Boolean component6() {
            r0 = this;
            java.lang.Boolean r0 = r0.autoPlay
            return r0
    }

    public final java.lang.Boolean component7() {
            r0 = this;
            java.lang.Boolean r0 = r0.isDisabledAccount
            return r0
    }

    public final java.lang.Boolean component8() {
            r0 = this;
            java.lang.Boolean r0 = r0.isRestrictedAccount
            return r0
    }

    public final java.lang.Boolean component9() {
            r0 = this;
            java.lang.Boolean r0 = r0.isManagedAccount
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AccountFlags copy(java.lang.Boolean r19, java.lang.Boolean r20, java.lang.Long r21, java.lang.Long r22, java.lang.Boolean r23, java.lang.Boolean r24, java.lang.Boolean r25, java.lang.Boolean r26, java.lang.Boolean r27, java.lang.Boolean r28, java.lang.Integer r29, java.lang.Boolean r30, java.lang.Boolean r31, java.lang.Boolean r32, java.lang.Boolean r33, java.lang.Boolean r34, java.lang.Boolean r35) {
            r18 = this;
            com.apple.android.music.storeapi.model.responses.AccountFlags r0 = new com.apple.android.music.storeapi.model.responses.AccountFlags
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r28
            r11 = r29
            r12 = r30
            r13 = r31
            r14 = r32
            r15 = r33
            r16 = r34
            r17 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.AccountFlags
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.AccountFlags r5 = (com.apple.android.music.storeapi.model.responses.AccountFlags) r5
            java.lang.Boolean r1 = r4.personalization
            java.lang.Boolean r3 = r5.personalization
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Boolean r1 = r4.underThirteen
            java.lang.Boolean r3 = r5.underThirteen
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Long r1 = r4.identityLastVerified
            java.lang.Long r3 = r5.identityLastVerified
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Long r1 = r4.verifiedExpirationDate
            java.lang.Long r3 = r5.verifiedExpirationDate
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Boolean r1 = r4.retailDemo
            java.lang.Boolean r3 = r5.retailDemo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Boolean r1 = r4.autoPlay
            java.lang.Boolean r3 = r5.autoPlay
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.Boolean r1 = r4.isDisabledAccount
            java.lang.Boolean r3 = r5.isDisabledAccount
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.Boolean r1 = r4.isRestrictedAccount
            java.lang.Boolean r3 = r5.isRestrictedAccount
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.Boolean r1 = r4.isManagedAccount
            java.lang.Boolean r3 = r5.isManagedAccount
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.Boolean r1 = r4.isInRestrictedRegion
            java.lang.Boolean r3 = r5.isInRestrictedRegion
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            java.lang.Integer r1 = r4.accountFlagsVersion
            java.lang.Integer r3 = r5.accountFlagsVersion
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            java.lang.Boolean r1 = r4.isInBadCredit
            java.lang.Boolean r3 = r5.isInBadCredit
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            java.lang.Boolean r1 = r4.hasAgreedToTerms
            java.lang.Boolean r3 = r5.hasAgreedToTerms
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L9b
            return r2
        L9b:
            java.lang.Boolean r1 = r4.hasAgreedToAppClipTerms
            java.lang.Boolean r3 = r5.hasAgreedToAppClipTerms
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto La6
            return r2
        La6:
            java.lang.Boolean r1 = r4.hasWatchHardwareOffer
            java.lang.Boolean r3 = r5.hasWatchHardwareOffer
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Lb1
            return r2
        Lb1:
            java.lang.Boolean r1 = r4.isInFamily
            java.lang.Boolean r3 = r5.isInFamily
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Lbc
            return r2
        Lbc:
            java.lang.Boolean r4 = r4.hasSubscriptionFamilySharingEnabled
            java.lang.Boolean r5 = r5.hasSubscriptionFamilySharingEnabled
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto Lc7
            return r2
        Lc7:
            return r0
    }

    public final java.lang.Integer getAccountFlagsVersion() {
            r0 = this;
            java.lang.Integer r0 = r0.accountFlagsVersion
            return r0
    }

    public final java.lang.Boolean getAutoPlay() {
            r0 = this;
            java.lang.Boolean r0 = r0.autoPlay
            return r0
    }

    public final java.lang.Boolean getHasAgreedToAppClipTerms() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasAgreedToAppClipTerms
            return r0
    }

    public final java.lang.Boolean getHasAgreedToTerms() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasAgreedToTerms
            return r0
    }

    public final java.lang.Boolean getHasSubscriptionFamilySharingEnabled() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasSubscriptionFamilySharingEnabled
            return r0
    }

    public final java.lang.Boolean getHasWatchHardwareOffer() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasWatchHardwareOffer
            return r0
    }

    public final java.lang.Long getIdentityLastVerified() {
            r0 = this;
            java.lang.Long r0 = r0.identityLastVerified
            return r0
    }

    public final java.lang.Boolean getPersonalization() {
            r0 = this;
            java.lang.Boolean r0 = r0.personalization
            return r0
    }

    public final java.lang.Boolean getRetailDemo() {
            r0 = this;
            java.lang.Boolean r0 = r0.retailDemo
            return r0
    }

    public final java.lang.Boolean getUnderThirteen() {
            r0 = this;
            java.lang.Boolean r0 = r0.underThirteen
            return r0
    }

    public final java.lang.Long getVerifiedExpirationDate() {
            r0 = this;
            java.lang.Long r0 = r0.verifiedExpirationDate
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.Boolean r0 = r3.personalization
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.underThirteen
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Long r2 = r3.identityLastVerified
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Long r2 = r3.verifiedExpirationDate
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.retailDemo
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.autoPlay
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isDisabledAccount
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isRestrictedAccount
            if (r2 != 0) goto L61
            r2 = r1
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isManagedAccount
            if (r2 != 0) goto L6e
            r2 = r1
            goto L72
        L6e:
            int r2 = r2.hashCode()
        L72:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isInRestrictedRegion
            if (r2 != 0) goto L7b
            r2 = r1
            goto L7f
        L7b:
            int r2 = r2.hashCode()
        L7f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.accountFlagsVersion
            if (r2 != 0) goto L88
            r2 = r1
            goto L8c
        L88:
            int r2 = r2.hashCode()
        L8c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isInBadCredit
            if (r2 != 0) goto L95
            r2 = r1
            goto L99
        L95:
            int r2 = r2.hashCode()
        L99:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.hasAgreedToTerms
            if (r2 != 0) goto La2
            r2 = r1
            goto La6
        La2:
            int r2 = r2.hashCode()
        La6:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.hasAgreedToAppClipTerms
            if (r2 != 0) goto Laf
            r2 = r1
            goto Lb3
        Laf:
            int r2 = r2.hashCode()
        Lb3:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.hasWatchHardwareOffer
            if (r2 != 0) goto Lbc
            r2 = r1
            goto Lc0
        Lbc:
            int r2 = r2.hashCode()
        Lc0:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isInFamily
            if (r2 != 0) goto Lc9
            r2 = r1
            goto Lcd
        Lc9:
            int r2 = r2.hashCode()
        Lcd:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r3 = r3.hasSubscriptionFamilySharingEnabled
            if (r3 != 0) goto Ld5
            goto Ld9
        Ld5:
            int r1 = r3.hashCode()
        Ld9:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.Boolean isDisabledAccount() {
            r0 = this;
            java.lang.Boolean r0 = r0.isDisabledAccount
            return r0
    }

    public final java.lang.Boolean isInBadCredit() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInBadCredit
            return r0
    }

    public final java.lang.Boolean isInFamily() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInFamily
            return r0
    }

    public final java.lang.Boolean isInRestrictedRegion() {
            r0 = this;
            java.lang.Boolean r0 = r0.isInRestrictedRegion
            return r0
    }

    public final java.lang.Boolean isManagedAccount() {
            r0 = this;
            java.lang.Boolean r0 = r0.isManagedAccount
            return r0
    }

    public final java.lang.Boolean isRestrictedAccount() {
            r0 = this;
            java.lang.Boolean r0 = r0.isRestrictedAccount
            return r0
    }

    public java.lang.String toString() {
            r18 = this;
            r0 = r18
            java.lang.Boolean r1 = r0.personalization
            java.lang.Boolean r2 = r0.underThirteen
            java.lang.Long r3 = r0.identityLastVerified
            java.lang.Long r4 = r0.verifiedExpirationDate
            java.lang.Boolean r5 = r0.retailDemo
            java.lang.Boolean r6 = r0.autoPlay
            java.lang.Boolean r7 = r0.isDisabledAccount
            java.lang.Boolean r8 = r0.isRestrictedAccount
            java.lang.Boolean r9 = r0.isManagedAccount
            java.lang.Boolean r10 = r0.isInRestrictedRegion
            java.lang.Integer r11 = r0.accountFlagsVersion
            java.lang.Boolean r12 = r0.isInBadCredit
            java.lang.Boolean r13 = r0.hasAgreedToTerms
            java.lang.Boolean r14 = r0.hasAgreedToAppClipTerms
            java.lang.Boolean r15 = r0.hasWatchHardwareOffer
            r16 = r15
            java.lang.Boolean r15 = r0.isInFamily
            java.lang.Boolean r0 = r0.hasSubscriptionFamilySharingEnabled
            r18 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r17 = r15
            java.lang.String r15 = "AccountFlags(personalization="
            r0.<init>(r15)
            r0.append(r1)
            java.lang.String r1 = ", underThirteen="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", identityLastVerified="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", verifiedExpirationDate="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", retailDemo="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", autoPlay="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", isDisabledAccount="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", isRestrictedAccount="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", isManagedAccount="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", isInRestrictedRegion="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ", accountFlagsVersion="
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = ", isInBadCredit="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = ", hasAgreedToTerms="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = ", hasAgreedToAppClipTerms="
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = ", hasWatchHardwareOffer="
            r0.append(r1)
            r1 = r16
            r0.append(r1)
            java.lang.String r1 = ", isInFamily="
            r0.append(r1)
            r1 = r17
            r0.append(r1)
            java.lang.String r1 = ", hasSubscriptionFamilySharingEnabled="
            r0.append(r1)
            r1 = r18
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
