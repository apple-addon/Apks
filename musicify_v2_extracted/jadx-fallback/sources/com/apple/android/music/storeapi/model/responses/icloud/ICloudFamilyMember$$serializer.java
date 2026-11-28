package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember.$serializer", "Lfk/C;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class ICloudFamilyMember$$serializer implements fk.C<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember> {
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer
            r0.<init>()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember"
            r3 = 15
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "ageClassification"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "appleId"
            r1.j(r0, r2)
            java.lang.String r0 = "appleIdForPurchases"
            r1.j(r0, r2)
            java.lang.String r0 = "dsid"
            r1.j(r0, r2)
            java.lang.String r0 = "dsidForPurchases"
            r1.j(r0, r2)
            java.lang.String r0 = "familyId"
            r1.j(r0, r2)
            java.lang.String r0 = "firstName"
            r1.j(r0, r2)
            java.lang.String r0 = "lastName"
            r1.j(r0, r2)
            java.lang.String r0 = "originalInvitationEmail"
            r1.j(r0, r2)
            java.lang.String r0 = "hasParentalPrivileges"
            r1.j(r0, r2)
            java.lang.String r0 = "hasAskToBuyEnabled"
            r1.j(r0, r2)
            java.lang.String r0 = "hasShareMyLocationEnabled"
            r1.j(r0, r2)
            java.lang.String r0 = "hasSharePurchasesEnabled"
            r1.j(r0, r2)
            java.lang.String r0 = "age"
            r1.j(r0, r2)
            java.lang.String r0 = "shareMyLocationEnabledFamilyMembers"
            r1.j(r0, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer.descriptor = r1
            return
    }

    private ICloudFamilyMember$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r11 = this;
            bk.c[] r11 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.access$get$childSerializers$cp()
            r0 = 0
            r1 = r11[r0]
            bk.c r1 = p066ck.a.b(r1)
            fk.o0 r2 = fk.o0.f58340a
            bk.c r3 = p066ck.a.b(r2)
            bk.c r4 = p066ck.a.b(r2)
            bk.c r5 = p066ck.a.b(r2)
            bk.c r6 = p066ck.a.b(r2)
            bk.c r7 = p066ck.a.b(r2)
            bk.c r8 = p066ck.a.b(r2)
            bk.c r2 = p066ck.a.b(r2)
            r9 = 14
            r11 = r11[r9]
            bk.c r11 = p066ck.a.b(r11)
            r10 = 15
            bk.c[] r10 = new p044bk.c[r10]
            r10[r0] = r1
            r0 = 1
            r10[r0] = r3
            r0 = 2
            r10[r0] = r4
            fk.S r0 = fk.S.f58280a
            r1 = 3
            r10[r1] = r0
            r0 = 4
            r10[r0] = r5
            r0 = 5
            r10[r0] = r6
            r0 = 6
            r10[r0] = r7
            r0 = 7
            r10[r0] = r8
            r0 = 8
            r10[r0] = r2
            fk.h r0 = fk.C4965h.f58317a
            r1 = 9
            r10[r1] = r0
            r1 = 10
            r10[r1] = r0
            r1 = 11
            r10[r1] = r0
            r1 = 12
            r10[r1] = r0
            fk.J r0 = fk.J.f58272a
            r1 = 13
            r10[r1] = r0
            r10[r9] = r11
            return r10
    }

    @Override // p044bk.b
    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember deserialize(ek.c r28) {
            r27 = this;
            r0 = r28
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.access$get$childSerializers$cp()
            r5 = 0
            r6 = 0
            r8 = r5
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r15 = r12
            r13 = r6
            r27 = 0
            r4 = 0
            r16 = 1
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r6 = r15
            r7 = r6
        L2c:
            if (r16 == 0) goto L114
            int r3 = r0.v0(r1)
            switch(r3) {
                case -1: goto L10e;
                case 0: goto Lfc;
                case 1: goto Lec;
                case 2: goto Ldc;
                case 3: goto Ld1;
                case 4: goto Lc1;
                case 5: goto Lb2;
                case 6: goto La3;
                case 7: goto L94;
                case 8: goto L84;
                case 9: goto L79;
                case 10: goto L6e;
                case 11: goto L63;
                case 12: goto L58;
                case 13: goto L4d;
                case 14: goto L3b;
                default: goto L35;
            }
        L35:
            bk.k r0 = new bk.k
            r0.<init>(r3)
            throw r0
        L3b:
            r3 = 14
            r17 = r2
            r2 = r17[r3]
            java.lang.Object r2 = r0.z0(r1, r3, r2, r9)
            r9 = r2
            java.util.List r9 = (java.util.List) r9
            r4 = r4 | 16384(0x4000, float:2.2959E-41)
        L4a:
            r2 = r17
            goto L2c
        L4d:
            r17 = r2
            r2 = 13
            int r24 = r0.C(r1, r2)
            r4 = r4 | 8192(0x2000, float:1.148E-41)
            goto L4a
        L58:
            r17 = r2
            r2 = 12
            boolean r23 = r0.K(r1, r2)
            r4 = r4 | 4096(0x1000, float:5.74E-42)
            goto L4a
        L63:
            r17 = r2
            r2 = 11
            boolean r22 = r0.K(r1, r2)
            r4 = r4 | 2048(0x800, float:2.87E-42)
            goto L4a
        L6e:
            r17 = r2
            r2 = 10
            boolean r21 = r0.K(r1, r2)
            r4 = r4 | 1024(0x400, float:1.435E-42)
            goto L4a
        L79:
            r17 = r2
            r2 = 9
            boolean r20 = r0.K(r1, r2)
            r4 = r4 | 512(0x200, float:7.17E-43)
            goto L4a
        L84:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 8
            java.lang.Object r2 = r0.z0(r1, r3, r2, r8)
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            r4 = r4 | 256(0x100, float:3.59E-43)
            goto L4a
        L94:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 7
            java.lang.Object r2 = r0.z0(r1, r3, r2, r7)
            r7 = r2
            java.lang.String r7 = (java.lang.String) r7
            r4 = r4 | 128(0x80, float:1.8E-43)
            goto L4a
        La3:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 6
            java.lang.Object r2 = r0.z0(r1, r3, r2, r6)
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            r4 = r4 | 64
            goto L4a
        Lb2:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 5
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            r4 = r4 | 32
            goto L4a
        Lc1:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 4
            java.lang.Object r2 = r0.z0(r1, r3, r2, r15)
            r15 = r2
            java.lang.String r15 = (java.lang.String) r15
            r4 = r4 | 16
            goto L4a
        Ld1:
            r17 = r2
            r2 = 3
            long r13 = r0.C0(r1, r2)
            r4 = r4 | 8
            goto L4a
        Ldc:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 2
            java.lang.Object r2 = r0.z0(r1, r3, r2, r12)
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            r4 = r4 | 4
            goto L4a
        Lec:
            r17 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 1
            java.lang.Object r2 = r0.z0(r1, r3, r2, r11)
            r11 = r2
            java.lang.String r11 = (java.lang.String) r11
            r4 = r4 | 2
            goto L4a
        Lfc:
            r17 = r2
            r3 = 1
            r2 = r17[r27]
            r3 = r27
            java.lang.Object r2 = r0.z0(r1, r3, r2, r10)
            r10 = r2
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r10 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType) r10
            r4 = r4 | 1
            goto L4a
        L10e:
            r3 = r27
            r16 = r27
            goto L2c
        L114:
            r0.c(r1)
            r19 = r8
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r8 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember
            r26 = 0
            r16 = r5
            r17 = r6
            r18 = r7
            r25 = r9
            r9 = r4
            r8.<init>(r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return r8
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.write$Self$StoreApi_musicRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r2 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember) r2
            r0.serialize(r1, r2)
            return
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
            r0 = this;
            bk.c<?>[] r0 = fk.C4960c0.f58308a
            return r0
    }
}
