package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u0000 \\2\u00020\u0001:\u0002]\\Bµ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018B«\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0013\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0017\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0010\u0010)\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b,\u0010*J\u0010\u0010-\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b-\u0010*J\u0010\u0010.\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J¾\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010 J\u0010\u00105\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b5\u0010/J\u001a\u00108\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109J'\u0010B\u001a\u00020?2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0001¢\u0006\u0004\b@\u0010AR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010E\u001a\u0004\bF\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010E\u001a\u0004\bG\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010H\u001a\u0004\bI\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010E\u001a\u0004\bJ\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010E\u001a\u0004\bK\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010E\u001a\u0004\bL\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010E\u001a\u0004\bM\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bN\u0010 R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010O\u001a\u0004\bP\u0010*\"\u0004\bQ\u0010RR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010O\u001a\u0004\bS\u0010*\"\u0004\bT\u0010RR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0011\u0010O\u001a\u0004\bU\u0010*R\"\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010O\u001a\u0004\bV\u0010*\"\u0004\bW\u0010RR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010X\u001a\u0004\bY\u0010/R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010Z\u001a\u0004\b[\u00101¨\u0006^"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "Ljava/io/Serializable;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "ageClassification", "", "appleId", "appleIdForPurchases", "", "dsid", "dsidForPurchases", "familyId", "firstName", "lastName", "originalInvitationEmail", "", "hasParentalPrivileges", "hasAskToBuyEnabled", "hasShareMyLocationEnabled", "hasSharePurchasesEnabled", "", "age", "", "shareMyLocationEnabledFamilyMembers", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;Lfk/k0;)V", "component1", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "component2", "()Ljava/lang/String;", "component3", "component4", "()J", "component5", "component6", "component7", "component8", "component9", "component10", "()Z", "component11", "component12", "component13", "component14", "()I", "component15", "()Ljava/util/List;", "copy", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "getAgeClassification", "Ljava/lang/String;", "getAppleId", "getAppleIdForPurchases", "J", "getDsid", "getDsidForPurchases", "getFamilyId", "getFirstName", "getLastName", "getOriginalInvitationEmail", "Z", "getHasParentalPrivileges", "setHasParentalPrivileges", "(Z)V", "getHasAskToBuyEnabled", "setHasAskToBuyEnabled", "getHasShareMyLocationEnabled", "getHasSharePurchasesEnabled", "setHasSharePurchasesEnabled", "I", "getAge", "Ljava/util/List;", "getShareMyLocationEnabledFamilyMembers", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ICloudFamilyMember implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.Companion Companion = null;
    private final int age;
    private final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType ageClassification;
    private final java.lang.String appleId;
    private final java.lang.String appleIdForPurchases;
    private final long dsid;
    private final java.lang.String dsidForPurchases;
    private final java.lang.String familyId;
    private final java.lang.String firstName;
    private boolean hasAskToBuyEnabled;
    private boolean hasParentalPrivileges;
    private final boolean hasShareMyLocationEnabled;
    private boolean hasSharePurchasesEnabled;
    private final java.lang.String lastName;
    private final java.lang.String originalInvitationEmail;
    private final java.util.List<java.lang.Long> shareMyLocationEnabledFamilyMembers;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember> serializer() {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.Companion = r0
            java.lang.String r0 = "com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType"
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] r2 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.values()
            fk.y r0 = L0.a.k(r0, r2)
            fk.e r2 = new fk.e
            fk.S r3 = fk.S.f58280a
            r2.<init>(r3)
            r3 = 15
            bk.c[] r3 = new p044bk.c[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r1
            r0 = 2
            r3[r0] = r1
            r0 = 3
            r3[r0] = r1
            r0 = 4
            r3[r0] = r1
            r0 = 5
            r3[r0] = r1
            r0 = 6
            r3[r0] = r1
            r0 = 7
            r3[r0] = r1
            r0 = 8
            r3[r0] = r1
            r0 = 9
            r3[r0] = r1
            r0 = 10
            r3[r0] = r1
            r0 = 11
            r3[r0] = r1
            r0 = 12
            r3[r0] = r1
            r0 = 13
            r3[r0] = r1
            r0 = 14
            r3[r0] = r2
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.$childSerializers = r3
            return
    }

    public ICloudFamilyMember() {
            r19 = this;
            r17 = 32767(0x7fff, float:4.5916E-41)
            r18 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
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
            r16 = 0
            r0 = r19
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    public /* synthetic */ ICloudFamilyMember(int r3, com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r4, java.lang.String r5, java.lang.String r6, long r7, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14, boolean r15, boolean r16, boolean r17, int r18, java.util.List r19, fk.k0 r20) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.ageClassification = r1
            goto Ld
        Lb:
            r2.ageClassification = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.appleId = r1
            goto L16
        L14:
            r2.appleId = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.appleIdForPurchases = r1
            goto L1f
        L1d:
            r2.appleIdForPurchases = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L28
            r4 = 0
            r2.dsid = r4
            goto L2a
        L28:
            r2.dsid = r7
        L2a:
            r4 = r3 & 16
            if (r4 != 0) goto L31
            r2.dsidForPurchases = r1
            goto L33
        L31:
            r2.dsidForPurchases = r9
        L33:
            r4 = r3 & 32
            if (r4 != 0) goto L3a
            r2.familyId = r1
            goto L3c
        L3a:
            r2.familyId = r10
        L3c:
            r4 = r3 & 64
            if (r4 != 0) goto L43
            r2.firstName = r1
            goto L45
        L43:
            r2.firstName = r11
        L45:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4c
            r2.lastName = r1
            goto L4e
        L4c:
            r2.lastName = r12
        L4e:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L55
            r2.originalInvitationEmail = r1
            goto L57
        L55:
            r2.originalInvitationEmail = r13
        L57:
            r4 = r3 & 512(0x200, float:7.17E-43)
            r5 = 0
            if (r4 != 0) goto L5f
            r2.hasParentalPrivileges = r5
            goto L61
        L5f:
            r2.hasParentalPrivileges = r14
        L61:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L68
            r2.hasAskToBuyEnabled = r5
            goto L6a
        L68:
            r2.hasAskToBuyEnabled = r15
        L6a:
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L71
            r2.hasShareMyLocationEnabled = r5
            goto L75
        L71:
            r4 = r16
            r2.hasShareMyLocationEnabled = r4
        L75:
            r4 = r3 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L7c
            r2.hasSharePurchasesEnabled = r5
            goto L80
        L7c:
            r4 = r17
            r2.hasSharePurchasesEnabled = r4
        L80:
            r4 = r3 & 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L87
            r2.age = r5
            goto L8b
        L87:
            r4 = r18
            r2.age = r4
        L8b:
            r3 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L92
            r2.shareMyLocationEnabledFamilyMembers = r1
            return
        L92:
            r3 = r19
            r2.shareMyLocationEnabledFamilyMembers = r3
            return
    }

    public ICloudFamilyMember(com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1, java.lang.String r2, java.lang.String r3, long r4, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, boolean r11, boolean r12, boolean r13, boolean r14, int r15, java.util.List<java.lang.Long> r16) {
            r0 = this;
            r0.<init>()
            r0.ageClassification = r1
            r0.appleId = r2
            r0.appleIdForPurchases = r3
            r0.dsid = r4
            r0.dsidForPurchases = r6
            r0.familyId = r7
            r0.firstName = r8
            r0.lastName = r9
            r0.originalInvitationEmail = r10
            r0.hasParentalPrivileges = r11
            r0.hasAskToBuyEnabled = r12
            r0.hasShareMyLocationEnabled = r13
            r0.hasSharePurchasesEnabled = r14
            r0.age = r15
            r1 = r16
            r0.shareMyLocationEnabledFamilyMembers = r1
            return
    }

    public /* synthetic */ ICloudFamilyMember(com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r17, java.lang.String r18, java.lang.String r19, long r20, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27, boolean r28, boolean r29, boolean r30, int r31, java.util.List r32, int r33, kotlin.jvm.internal.C5263g r34) {
            r16 = this;
            r0 = r33
            r1 = r0 & 1
            if (r1 == 0) goto L8
            r1 = 0
            goto La
        L8:
            r1 = r17
        La:
            r3 = r0 & 2
            if (r3 == 0) goto L10
            r3 = 0
            goto L12
        L10:
            r3 = r18
        L12:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            r4 = 0
            goto L1a
        L18:
            r4 = r19
        L1a:
            r5 = r0 & 8
            if (r5 == 0) goto L21
            r5 = 0
            goto L23
        L21:
            r5 = r20
        L23:
            r7 = r0 & 16
            if (r7 == 0) goto L29
            r7 = 0
            goto L2b
        L29:
            r7 = r22
        L2b:
            r8 = r0 & 32
            if (r8 == 0) goto L31
            r8 = 0
            goto L33
        L31:
            r8 = r23
        L33:
            r9 = r0 & 64
            if (r9 == 0) goto L39
            r9 = 0
            goto L3b
        L39:
            r9 = r24
        L3b:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L41
            r10 = 0
            goto L43
        L41:
            r10 = r25
        L43:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L49
            r11 = 0
            goto L4b
        L49:
            r11 = r26
        L4b:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L51
            r12 = 0
            goto L53
        L51:
            r12 = r27
        L53:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L59
            r14 = 0
            goto L5b
        L59:
            r14 = r28
        L5b:
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L61
            r15 = 0
            goto L63
        L61:
            r15 = r29
        L63:
            r2 = r0 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L69
            r2 = 0
            goto L6b
        L69:
            r2 = r30
        L6b:
            r13 = r0 & 8192(0x2000, float:1.148E-41)
            if (r13 == 0) goto L71
            r13 = 0
            goto L73
        L71:
            r13 = r31
        L73:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L98
            r33 = 0
        L79:
            r17 = r16
            r18 = r1
            r31 = r2
            r19 = r3
            r20 = r4
            r21 = r5
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r32 = r13
            r29 = r14
            r30 = r15
            goto L9b
        L98:
            r33 = r32
            goto L79
        L9b:
            r17.<init>(r18, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember copy$default(com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r16, com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r17, java.lang.String r18, java.lang.String r19, long r20, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27, boolean r28, boolean r29, boolean r30, int r31, java.util.List r32, int r33, java.lang.Object r34) {
            r0 = r16
            r1 = r33
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r2 = r0.ageClassification
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            java.lang.String r3 = r0.appleId
            goto L16
        L14:
            r3 = r18
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            java.lang.String r4 = r0.appleIdForPurchases
            goto L1f
        L1d:
            r4 = r19
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            long r5 = r0.dsid
            goto L28
        L26:
            r5 = r20
        L28:
            r7 = r1 & 16
            if (r7 == 0) goto L2f
            java.lang.String r7 = r0.dsidForPurchases
            goto L31
        L2f:
            r7 = r22
        L31:
            r8 = r1 & 32
            if (r8 == 0) goto L38
            java.lang.String r8 = r0.familyId
            goto L3a
        L38:
            r8 = r23
        L3a:
            r9 = r1 & 64
            if (r9 == 0) goto L41
            java.lang.String r9 = r0.firstName
            goto L43
        L41:
            r9 = r24
        L43:
            r10 = r1 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L4a
            java.lang.String r10 = r0.lastName
            goto L4c
        L4a:
            r10 = r25
        L4c:
            r11 = r1 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L53
            java.lang.String r11 = r0.originalInvitationEmail
            goto L55
        L53:
            r11 = r26
        L55:
            r12 = r1 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L5c
            boolean r12 = r0.hasParentalPrivileges
            goto L5e
        L5c:
            r12 = r27
        L5e:
            r13 = r1 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L65
            boolean r13 = r0.hasAskToBuyEnabled
            goto L67
        L65:
            r13 = r28
        L67:
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L6e
            boolean r14 = r0.hasShareMyLocationEnabled
            goto L70
        L6e:
            r14 = r29
        L70:
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L77
            boolean r15 = r0.hasSharePurchasesEnabled
            goto L79
        L77:
            r15 = r30
        L79:
            r17 = r2
            r2 = r1 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L82
            int r2 = r0.age
            goto L84
        L82:
            r2 = r31
        L84:
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto Lab
            java.util.List<java.lang.Long> r1 = r0.shareMyLocationEnabledFamilyMembers
            r33 = r1
        L8c:
            r18 = r17
            r17 = r0
            r32 = r2
            r19 = r3
            r20 = r4
            r21 = r5
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            goto Lae
        Lab:
            r33 = r32
            goto L8c
        Lae:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r0 = r17.copy(r18, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r5, ek.b r6, p088dk.e r7) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.$childSerializers
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1 = r5.ageClassification
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r2 = r0[r1]
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r3 = r5.ageClassification
            r6.Z(r7, r1, r2, r3)
        L15:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r1 = r5.appleId
            if (r1 == 0) goto L28
        L20:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.appleId
            r3 = 1
            r6.Z(r7, r3, r1, r2)
        L28:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r1 = r5.appleIdForPurchases
            if (r1 == 0) goto L3b
        L33:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.appleIdForPurchases
            r3 = 2
            r6.Z(r7, r3, r1, r2)
        L3b:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L42
            goto L4a
        L42:
            long r1 = r5.dsid
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L50
        L4a:
            long r1 = r5.dsid
            r3 = 3
            r6.S(r7, r3, r1)
        L50:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L57
            goto L5b
        L57:
            java.lang.String r1 = r5.dsidForPurchases
            if (r1 == 0) goto L63
        L5b:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.dsidForPurchases
            r3 = 4
            r6.Z(r7, r3, r1, r2)
        L63:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L6a
            goto L6e
        L6a:
            java.lang.String r1 = r5.familyId
            if (r1 == 0) goto L76
        L6e:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.familyId
            r3 = 5
            r6.Z(r7, r3, r1, r2)
        L76:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L7d
            goto L81
        L7d:
            java.lang.String r1 = r5.firstName
            if (r1 == 0) goto L89
        L81:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.firstName
            r3 = 6
            r6.Z(r7, r3, r1, r2)
        L89:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L90
            goto L94
        L90:
            java.lang.String r1 = r5.lastName
            if (r1 == 0) goto L9c
        L94:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.lastName
            r3 = 7
            r6.Z(r7, r3, r1, r2)
        L9c:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto La3
            goto La7
        La3:
            java.lang.String r1 = r5.originalInvitationEmail
            if (r1 == 0) goto Lb0
        La7:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.originalInvitationEmail
            r3 = 8
            r6.Z(r7, r3, r1, r2)
        Lb0:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto Lb7
            goto Lbb
        Lb7:
            boolean r1 = r5.hasParentalPrivileges
            if (r1 == 0) goto Lc2
        Lbb:
            boolean r1 = r5.hasParentalPrivileges
            r2 = 9
            r6.y(r7, r2, r1)
        Lc2:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto Lc9
            goto Lcd
        Lc9:
            boolean r1 = r5.hasAskToBuyEnabled
            if (r1 == 0) goto Ld4
        Lcd:
            boolean r1 = r5.hasAskToBuyEnabled
            r2 = 10
            r6.y(r7, r2, r1)
        Ld4:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto Ldb
            goto Ldf
        Ldb:
            boolean r1 = r5.hasShareMyLocationEnabled
            if (r1 == 0) goto Le6
        Ldf:
            boolean r1 = r5.hasShareMyLocationEnabled
            r2 = 11
            r6.y(r7, r2, r1)
        Le6:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto Led
            goto Lf1
        Led:
            boolean r1 = r5.hasSharePurchasesEnabled
            if (r1 == 0) goto Lf8
        Lf1:
            boolean r1 = r5.hasSharePurchasesEnabled
            r2 = 12
            r6.y(r7, r2, r1)
        Lf8:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto Lff
            goto L103
        Lff:
            int r1 = r5.age
            if (r1 == 0) goto L10a
        L103:
            int r1 = r5.age
            r2 = 13
            r6.Y(r2, r1, r7)
        L10a:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L111
            goto L115
        L111:
            java.util.List<java.lang.Long> r1 = r5.shareMyLocationEnabledFamilyMembers
            if (r1 == 0) goto L11e
        L115:
            r1 = 14
            r0 = r0[r1]
            java.util.List<java.lang.Long> r5 = r5.shareMyLocationEnabledFamilyMembers
            r6.Z(r7, r1, r0, r5)
        L11e:
            return
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = r0.ageClassification
            return r0
    }

    public final boolean component10() {
            r0 = this;
            boolean r0 = r0.hasParentalPrivileges
            return r0
    }

    public final boolean component11() {
            r0 = this;
            boolean r0 = r0.hasAskToBuyEnabled
            return r0
    }

    public final boolean component12() {
            r0 = this;
            boolean r0 = r0.hasShareMyLocationEnabled
            return r0
    }

    public final boolean component13() {
            r0 = this;
            boolean r0 = r0.hasSharePurchasesEnabled
            return r0
    }

    public final int component14() {
            r0 = this;
            int r0 = r0.age
            return r0
    }

    public final java.util.List<java.lang.Long> component15() {
            r0 = this;
            java.util.List<java.lang.Long> r0 = r0.shareMyLocationEnabledFamilyMembers
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.appleId
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.appleIdForPurchases
            return r0
    }

    public final long component4() {
            r2 = this;
            long r0 = r2.dsid
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.dsidForPurchases
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.familyId
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.firstName
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.lastName
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.originalInvitationEmail
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember copy(com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r18, java.lang.String r19, java.lang.String r20, long r21, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, boolean r28, boolean r29, boolean r30, boolean r31, int r32, java.util.List<java.lang.Long> r33) {
            r17 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r27
            r11 = r28
            r12 = r29
            r13 = r30
            r14 = r31
            r15 = r32
            r16 = r33
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r8 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember) r8
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1 = r7.ageClassification
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r3 = r8.ageClassification
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.String r1 = r7.appleId
            java.lang.String r3 = r8.appleId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r7.appleIdForPurchases
            java.lang.String r3 = r8.appleIdForPurchases
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            long r3 = r7.dsid
            long r5 = r8.dsid
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L32
            return r2
        L32:
            java.lang.String r1 = r7.dsidForPurchases
            java.lang.String r3 = r8.dsidForPurchases
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3d
            return r2
        L3d:
            java.lang.String r1 = r7.familyId
            java.lang.String r3 = r8.familyId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L48
            return r2
        L48:
            java.lang.String r1 = r7.firstName
            java.lang.String r3 = r8.firstName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L53
            return r2
        L53:
            java.lang.String r1 = r7.lastName
            java.lang.String r3 = r8.lastName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L5e
            return r2
        L5e:
            java.lang.String r1 = r7.originalInvitationEmail
            java.lang.String r3 = r8.originalInvitationEmail
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L69
            return r2
        L69:
            boolean r1 = r7.hasParentalPrivileges
            boolean r3 = r8.hasParentalPrivileges
            if (r1 == r3) goto L70
            return r2
        L70:
            boolean r1 = r7.hasAskToBuyEnabled
            boolean r3 = r8.hasAskToBuyEnabled
            if (r1 == r3) goto L77
            return r2
        L77:
            boolean r1 = r7.hasShareMyLocationEnabled
            boolean r3 = r8.hasShareMyLocationEnabled
            if (r1 == r3) goto L7e
            return r2
        L7e:
            boolean r1 = r7.hasSharePurchasesEnabled
            boolean r3 = r8.hasSharePurchasesEnabled
            if (r1 == r3) goto L85
            return r2
        L85:
            int r1 = r7.age
            int r3 = r8.age
            if (r1 == r3) goto L8c
            return r2
        L8c:
            java.util.List<java.lang.Long> r7 = r7.shareMyLocationEnabledFamilyMembers
            java.util.List<java.lang.Long> r8 = r8.shareMyLocationEnabledFamilyMembers
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L97
            return r2
        L97:
            return r0
    }

    public final int getAge() {
            r0 = this;
            int r0 = r0.age
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType getAgeClassification() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = r0.ageClassification
            return r0
    }

    public final java.lang.String getAppleId() {
            r0 = this;
            java.lang.String r0 = r0.appleId
            return r0
    }

    public final java.lang.String getAppleIdForPurchases() {
            r0 = this;
            java.lang.String r0 = r0.appleIdForPurchases
            return r0
    }

    public final long getDsid() {
            r2 = this;
            long r0 = r2.dsid
            return r0
    }

    public final java.lang.String getDsidForPurchases() {
            r0 = this;
            java.lang.String r0 = r0.dsidForPurchases
            return r0
    }

    public final java.lang.String getFamilyId() {
            r0 = this;
            java.lang.String r0 = r0.familyId
            return r0
    }

    public final java.lang.String getFirstName() {
            r0 = this;
            java.lang.String r0 = r0.firstName
            return r0
    }

    public final boolean getHasAskToBuyEnabled() {
            r0 = this;
            boolean r0 = r0.hasAskToBuyEnabled
            return r0
    }

    public final boolean getHasParentalPrivileges() {
            r0 = this;
            boolean r0 = r0.hasParentalPrivileges
            return r0
    }

    public final boolean getHasShareMyLocationEnabled() {
            r0 = this;
            boolean r0 = r0.hasShareMyLocationEnabled
            return r0
    }

    public final boolean getHasSharePurchasesEnabled() {
            r0 = this;
            boolean r0 = r0.hasSharePurchasesEnabled
            return r0
    }

    public final java.lang.String getLastName() {
            r0 = this;
            java.lang.String r0 = r0.lastName
            return r0
    }

    public final java.lang.String getOriginalInvitationEmail() {
            r0 = this;
            java.lang.String r0 = r0.originalInvitationEmail
            return r0
    }

    public final java.util.List<java.lang.Long> getShareMyLocationEnabledFamilyMembers() {
            r0 = this;
            java.util.List<java.lang.Long> r0 = r0.shareMyLocationEnabledFamilyMembers
            return r0
    }

    public int hashCode() {
            r5 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = r5.ageClassification
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            java.lang.String r3 = r5.appleId
            if (r3 != 0) goto L14
            r3 = r1
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.appleIdForPurchases
            if (r3 != 0) goto L20
            r3 = r1
            goto L24
        L20:
            int r3 = r3.hashCode()
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r2
            long r3 = r5.dsid
            int r0 = F9.h.b(r0, r2, r3)
            java.lang.String r3 = r5.dsidForPurchases
            if (r3 != 0) goto L32
            r3 = r1
            goto L36
        L32:
            int r3 = r3.hashCode()
        L36:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.familyId
            if (r3 != 0) goto L3e
            r3 = r1
            goto L42
        L3e:
            int r3 = r3.hashCode()
        L42:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.firstName
            if (r3 != 0) goto L4a
            r3 = r1
            goto L4e
        L4a:
            int r3 = r3.hashCode()
        L4e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.lastName
            if (r3 != 0) goto L56
            r3 = r1
            goto L5a
        L56:
            int r3 = r3.hashCode()
        L5a:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r5.originalInvitationEmail
            if (r3 != 0) goto L62
            r3 = r1
            goto L66
        L62:
            int r3 = r3.hashCode()
        L66:
            int r0 = r0 + r3
            int r0 = r0 * r2
            boolean r3 = r5.hasParentalPrivileges
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r5.hasAskToBuyEnabled
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r5.hasShareMyLocationEnabled
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r5.hasSharePurchasesEnabled
            int r0 = F9.j.b(r0, r2, r3)
            int r3 = r5.age
            int r0 = I.W.a(r3, r0, r2)
            java.util.List<java.lang.Long> r5 = r5.shareMyLocationEnabledFamilyMembers
            if (r5 != 0) goto L8b
            goto L8f
        L8b:
            int r1 = r5.hashCode()
        L8f:
            int r0 = r0 + r1
            return r0
    }

    public final void setHasAskToBuyEnabled(boolean r1) {
            r0 = this;
            r0.hasAskToBuyEnabled = r1
            return
    }

    public final void setHasParentalPrivileges(boolean r1) {
            r0 = this;
            r0.hasParentalPrivileges = r1
            return
    }

    public final void setHasSharePurchasesEnabled(boolean r1) {
            r0 = this;
            r0.hasSharePurchasesEnabled = r1
            return
    }

    public java.lang.String toString() {
            r17 = this;
            r0 = r17
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1 = r0.ageClassification
            java.lang.String r2 = r0.appleId
            java.lang.String r3 = r0.appleIdForPurchases
            long r4 = r0.dsid
            java.lang.String r6 = r0.dsidForPurchases
            java.lang.String r7 = r0.familyId
            java.lang.String r8 = r0.firstName
            java.lang.String r9 = r0.lastName
            java.lang.String r10 = r0.originalInvitationEmail
            boolean r11 = r0.hasParentalPrivileges
            boolean r12 = r0.hasAskToBuyEnabled
            boolean r13 = r0.hasShareMyLocationEnabled
            boolean r14 = r0.hasSharePurchasesEnabled
            int r15 = r0.age
            java.util.List<java.lang.Long> r0 = r0.shareMyLocationEnabledFamilyMembers
            r17 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r16 = r15
            java.lang.String r15 = "ICloudFamilyMember(ageClassification="
            r0.<init>(r15)
            r0.append(r1)
            java.lang.String r1 = ", appleId="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", appleIdForPurchases="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", dsid="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", dsidForPurchases="
            java.lang.String r2 = ", familyId="
            G4.A.c(r0, r1, r6, r2, r7)
            java.lang.String r1 = ", firstName="
            java.lang.String r2 = ", lastName="
            G4.A.c(r0, r1, r8, r2, r9)
            java.lang.String r1 = ", originalInvitationEmail="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ", hasParentalPrivileges="
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = ", hasAskToBuyEnabled="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = ", hasShareMyLocationEnabled="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = ", hasSharePurchasesEnabled="
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = ", age="
            r0.append(r1)
            r1 = r16
            r0.append(r1)
            java.lang.String r1 = ", shareMyLocationEnabledFamilyMembers="
            r0.append(r1)
            r1 = r17
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
