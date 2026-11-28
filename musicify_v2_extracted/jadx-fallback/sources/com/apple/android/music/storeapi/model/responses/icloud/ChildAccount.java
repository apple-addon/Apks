package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b&\b\u0007\u0018\u0000 F2\u00020\u0001:\u0002GFB\u0007¢\u0006\u0004\b\u0002\u0010\u0003BÁ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\"2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0007\u0010,\u0012\u0004\b-\u0010\u0003R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\b\u0010,\u0012\u0004\b.\u0010\u0003R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\t\u0010,\u0012\u0004\b/\u0010\u0003R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010,\u0012\u0004\b0\u0010\u0003R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000b\u0010,\u0012\u0004\b1\u0010\u0003R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\f\u0010,\u0012\u0004\b2\u0010\u0003R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\r\u0010,\u0012\u0004\b3\u0010\u0003R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010,\u0012\u0004\b4\u0010\u0003R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000f\u0010,\u0012\u0004\b5\u0010\u0003R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0010\u0010,\u0012\u0004\b6\u0010\u0003R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0011\u0010,\u0012\u0004\b7\u0010\u0003R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0012\u0010,\u0012\u0004\b8\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u00109\u0012\u0004\b:\u0010\u0003R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0015\u00109\u0012\u0004\b;\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0016\u0010,\u0012\u0004\b<\u0010\u0003R(\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010=\u0012\u0004\bB\u0010\u0003\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010=\u0012\u0004\bD\u0010\u0003\u001a\u0004\b\u0019\u0010?\"\u0004\bC\u0010AR\u0011\u0010E\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bE\u0010?¨\u0006H"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "appleId", "password", "firstName", "lastName", "birthday", "securityQuestionSelector1", "securityAnswerField1", "securityQuestionSelector2", "securityAnswerField2", "securityQuestionSelector3", "securityAnswerField3", "tosVersion", "", "iTunesTosVersion", "parentalConsentTermsVersion", "securityToken", "", "shareMyLocationEnabledDefault", "isAskToBuy", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lek/b;Ldk/e;)V", "write$Self", "setiTunesTosVersion", "(Ljava/lang/Long;)V", "getiTunesTosVersion", "()Ljava/lang/Long;", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getAppleId$annotations", "getPassword$annotations", "getFirstName$annotations", "getLastName$annotations", "getBirthday$annotations", "getSecurityQuestionSelector1$annotations", "getSecurityAnswerField1$annotations", "getSecurityQuestionSelector2$annotations", "getSecurityAnswerField2$annotations", "getSecurityQuestionSelector3$annotations", "getSecurityAnswerField3$annotations", "getTosVersion$annotations", "Ljava/lang/Long;", "getITunesTosVersion$annotations", "getParentalConsentTermsVersion$annotations", "getSecurityToken$annotations", "Z", "getShareMyLocationEnabledDefault", "()Z", "setShareMyLocationEnabledDefault", "(Z)V", "getShareMyLocationEnabledDefault$annotations", "setAskToBuy", "isAskToBuy$annotations", "isUnder13", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ChildAccount implements java.io.Serializable {
    public static final com.apple.android.music.storeapi.model.responses.icloud.ChildAccount.Companion Companion = null;
    public java.lang.String appleId;
    public java.lang.String birthday;
    public java.lang.String firstName;
    private java.lang.Long iTunesTosVersion;
    private boolean isAskToBuy;
    public java.lang.String lastName;
    public java.lang.Long parentalConsentTermsVersion;
    public java.lang.String password;
    public java.lang.String securityAnswerField1;
    public java.lang.String securityAnswerField2;
    public java.lang.String securityAnswerField3;
    public java.lang.String securityQuestionSelector1;
    public java.lang.String securityQuestionSelector2;
    public java.lang.String securityQuestionSelector3;
    public java.lang.String securityToken;
    private boolean shareMyLocationEnabledDefault;
    public java.lang.String tosVersion;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.storeapi.model.responses.icloud.ChildAccount> serializer() {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount$$serializer r0 = com.apple.android.music.storeapi.model.responses.icloud.ChildAccount$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ChildAccount$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount.Companion = r0
            return
    }

    public ChildAccount() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ChildAccount(int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Long r16, java.lang.Long r17, java.lang.String r18, boolean r19, boolean r20, fk.k0 r21) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.appleId = r1
            goto Ld
        Lb:
            r2.appleId = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.password = r1
            goto L16
        L14:
            r2.password = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.firstName = r1
            goto L1f
        L1d:
            r2.firstName = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.lastName = r1
            goto L28
        L26:
            r2.lastName = r7
        L28:
            r4 = r3 & 16
            if (r4 != 0) goto L2f
            r2.birthday = r1
            goto L31
        L2f:
            r2.birthday = r8
        L31:
            r4 = r3 & 32
            if (r4 != 0) goto L38
            r2.securityQuestionSelector1 = r1
            goto L3a
        L38:
            r2.securityQuestionSelector1 = r9
        L3a:
            r4 = r3 & 64
            if (r4 != 0) goto L41
            r2.securityAnswerField1 = r1
            goto L43
        L41:
            r2.securityAnswerField1 = r10
        L43:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4a
            r2.securityQuestionSelector2 = r1
            goto L4c
        L4a:
            r2.securityQuestionSelector2 = r11
        L4c:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L53
            r2.securityAnswerField2 = r1
            goto L55
        L53:
            r2.securityAnswerField2 = r12
        L55:
            r4 = r3 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5c
            r2.securityQuestionSelector3 = r1
            goto L5e
        L5c:
            r2.securityQuestionSelector3 = r13
        L5e:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L65
            r2.securityAnswerField3 = r1
            goto L67
        L65:
            r2.securityAnswerField3 = r14
        L67:
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L6e
            r2.tosVersion = r1
            goto L70
        L6e:
            r2.tosVersion = r15
        L70:
            r4 = r3 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L77
            r2.iTunesTosVersion = r1
            goto L7b
        L77:
            r4 = r16
            r2.iTunesTosVersion = r4
        L7b:
            r4 = r3 & 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L82
            r2.parentalConsentTermsVersion = r1
            goto L86
        L82:
            r4 = r17
            r2.parentalConsentTermsVersion = r4
        L86:
            r4 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto L8d
            r2.securityToken = r1
            goto L91
        L8d:
            r4 = r18
            r2.securityToken = r4
        L91:
            r4 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r3
            r5 = 0
            if (r4 != 0) goto L9b
            r2.shareMyLocationEnabledDefault = r5
            goto L9f
        L9b:
            r4 = r19
            r2.shareMyLocationEnabledDefault = r4
        L9f:
            r4 = 65536(0x10000, float:9.1835E-41)
            r3 = r3 & r4
            if (r3 != 0) goto La7
            r2.isAskToBuy = r5
            return
        La7:
            r3 = r20
            r2.isAskToBuy = r3
            return
    }

    public static /* synthetic */ void getAppleId$annotations() {
            return
    }

    public static /* synthetic */ void getBirthday$annotations() {
            return
    }

    public static /* synthetic */ void getFirstName$annotations() {
            return
    }

    private static /* synthetic */ void getITunesTosVersion$annotations() {
            return
    }

    public static /* synthetic */ void getLastName$annotations() {
            return
    }

    public static /* synthetic */ void getParentalConsentTermsVersion$annotations() {
            return
    }

    public static /* synthetic */ void getPassword$annotations() {
            return
    }

    public static /* synthetic */ void getSecurityAnswerField1$annotations() {
            return
    }

    public static /* synthetic */ void getSecurityAnswerField2$annotations() {
            return
    }

    public static /* synthetic */ void getSecurityAnswerField3$annotations() {
            return
    }

    public static /* synthetic */ void getSecurityQuestionSelector1$annotations() {
            return
    }

    public static /* synthetic */ void getSecurityQuestionSelector2$annotations() {
            return
    }

    public static /* synthetic */ void getSecurityQuestionSelector3$annotations() {
            return
    }

    public static /* synthetic */ void getSecurityToken$annotations() {
            return
    }

    public static /* synthetic */ void getShareMyLocationEnabledDefault$annotations() {
            return
    }

    public static /* synthetic */ void getTosVersion$annotations() {
            return
    }

    public static /* synthetic */ void isAskToBuy$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.appleId
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.appleId
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.password
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.password
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.firstName
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.firstName
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.lastName
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.lastName
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            java.lang.String r0 = r3.birthday
            if (r0 == 0) goto L5f
        L57:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.birthday
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L5f:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L66
            goto L6a
        L66:
            java.lang.String r0 = r3.securityQuestionSelector1
            if (r0 == 0) goto L72
        L6a:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.securityQuestionSelector1
            r2 = 5
            r4.Z(r5, r2, r0, r1)
        L72:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L79
            goto L7d
        L79:
            java.lang.String r0 = r3.securityAnswerField1
            if (r0 == 0) goto L85
        L7d:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.securityAnswerField1
            r2 = 6
            r4.Z(r5, r2, r0, r1)
        L85:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L8c
            goto L90
        L8c:
            java.lang.String r0 = r3.securityQuestionSelector2
            if (r0 == 0) goto L98
        L90:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.securityQuestionSelector2
            r2 = 7
            r4.Z(r5, r2, r0, r1)
        L98:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L9f
            goto La3
        L9f:
            java.lang.String r0 = r3.securityAnswerField2
            if (r0 == 0) goto Lac
        La3:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.securityAnswerField2
            r2 = 8
            r4.Z(r5, r2, r0, r1)
        Lac:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lb3
            goto Lb7
        Lb3:
            java.lang.String r0 = r3.securityQuestionSelector3
            if (r0 == 0) goto Lc0
        Lb7:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.securityQuestionSelector3
            r2 = 9
            r4.Z(r5, r2, r0, r1)
        Lc0:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lc7
            goto Lcb
        Lc7:
            java.lang.String r0 = r3.securityAnswerField3
            if (r0 == 0) goto Ld4
        Lcb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.securityAnswerField3
            r2 = 10
            r4.Z(r5, r2, r0, r1)
        Ld4:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Ldb
            goto Ldf
        Ldb:
            java.lang.String r0 = r3.tosVersion
            if (r0 == 0) goto Le8
        Ldf:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.tosVersion
            r2 = 11
            r4.Z(r5, r2, r0, r1)
        Le8:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lef
            goto Lf3
        Lef:
            java.lang.Long r0 = r3.iTunesTosVersion
            if (r0 == 0) goto Lfc
        Lf3:
            fk.S r0 = fk.S.f58280a
            java.lang.Long r1 = r3.iTunesTosVersion
            r2 = 12
            r4.Z(r5, r2, r0, r1)
        Lfc:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L103
            goto L107
        L103:
            java.lang.Long r0 = r3.parentalConsentTermsVersion
            if (r0 == 0) goto L110
        L107:
            fk.S r0 = fk.S.f58280a
            java.lang.Long r1 = r3.parentalConsentTermsVersion
            r2 = 13
            r4.Z(r5, r2, r0, r1)
        L110:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L117
            goto L11b
        L117:
            java.lang.String r0 = r3.securityToken
            if (r0 == 0) goto L124
        L11b:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.securityToken
            r2 = 14
            r4.Z(r5, r2, r0, r1)
        L124:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L12b
            goto L12f
        L12b:
            boolean r0 = r3.shareMyLocationEnabledDefault
            if (r0 == 0) goto L136
        L12f:
            boolean r0 = r3.shareMyLocationEnabledDefault
            r1 = 15
            r4.y(r5, r1, r0)
        L136:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L13d
            goto L141
        L13d:
            boolean r0 = r3.isAskToBuy
            if (r0 == 0) goto L148
        L141:
            boolean r3 = r3.isAskToBuy
            r0 = 16
            r4.y(r5, r0, r3)
        L148:
            return
    }

    public final boolean getShareMyLocationEnabledDefault() {
            r0 = this;
            boolean r0 = r0.shareMyLocationEnabledDefault
            return r0
    }

    public final java.lang.Long getiTunesTosVersion() {
            r0 = this;
            java.lang.Long r0 = r0.iTunesTosVersion
            return r0
    }

    public final boolean isAskToBuy() {
            r0 = this;
            boolean r0 = r0.isAskToBuy
            return r0
    }

    public final boolean isUnder13() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final void setAskToBuy(boolean r1) {
            r0 = this;
            r0.isAskToBuy = r1
            return
    }

    public final void setShareMyLocationEnabledDefault(boolean r1) {
            r0 = this;
            r0.shareMyLocationEnabledDefault = r1
            return
    }

    public final void setiTunesTosVersion(java.lang.Long r1) {
            r0 = this;
            r0.iTunesTosVersion = r1
            return
    }

    public java.lang.String toString() {
            r20 = this;
            r0 = r20
            java.lang.String r1 = r0.appleId
            java.lang.String r2 = r0.password
            java.lang.String r3 = r0.firstName
            java.lang.String r4 = r0.lastName
            java.lang.String r5 = r0.birthday
            java.lang.String r6 = r0.securityQuestionSelector1
            java.lang.String r7 = r0.securityAnswerField1
            java.lang.String r8 = r0.securityQuestionSelector2
            java.lang.String r9 = r0.securityAnswerField2
            java.lang.String r10 = r0.securityQuestionSelector3
            java.lang.String r11 = r0.securityAnswerField3
            java.lang.String r12 = r0.tosVersion
            java.lang.Long r13 = r0.iTunesTosVersion
            java.lang.Long r14 = r0.parentalConsentTermsVersion
            java.lang.String r15 = r0.securityToken
            r16 = r15
            boolean r15 = r0.shareMyLocationEnabledDefault
            r17 = r15
            boolean r15 = r0.isAskToBuy
            boolean r0 = r0.isUnder13()
            r20 = r0
            java.lang.String r0 = "ChildAccount(appleId="
            r18 = r15
            java.lang.String r15 = ", password="
            r19 = r14
            java.lang.String r14 = ", firstName="
            java.lang.StringBuilder r0 = A6.m.b(r0, r1, r15, r2, r14)
            java.lang.String r1 = ", lastName="
            java.lang.String r2 = ", birthday="
            G4.A.c(r0, r3, r1, r4, r2)
            java.lang.String r1 = ", securityQuestionSelector1="
            java.lang.String r2 = ", securityAnswerField1="
            G4.A.c(r0, r5, r1, r6, r2)
            java.lang.String r1 = ", securityQuestionSelector2="
            java.lang.String r2 = ", securityAnswerField2="
            G4.A.c(r0, r7, r1, r8, r2)
            java.lang.String r1 = ", securityQuestionSelector3="
            java.lang.String r2 = ", securityAnswerField3="
            G4.A.c(r0, r9, r1, r10, r2)
            java.lang.String r1 = ", tosVersion="
            java.lang.String r2 = ", iTunesTosVersion="
            G4.A.c(r0, r11, r1, r12, r2)
            r0.append(r13)
            java.lang.String r1 = ", parentalConsentTermsVersion="
            r0.append(r1)
            r1 = r19
            r0.append(r1)
            java.lang.String r1 = ", securityToken="
            r0.append(r1)
            r1 = r16
            r0.append(r1)
            java.lang.String r1 = ", shareMyLocationEnabledDefault="
            r0.append(r1)
            r1 = r17
            r0.append(r1)
            java.lang.String r1 = ", isAskToBuy="
            r0.append(r1)
            r1 = r18
            r0.append(r1)
            java.lang.String r1 = ", isUnder13="
            r0.append(r1)
            r1 = r20
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
