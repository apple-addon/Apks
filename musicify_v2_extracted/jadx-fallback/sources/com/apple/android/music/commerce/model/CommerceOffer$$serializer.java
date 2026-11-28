package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/commerce/model/CommerceOffer.$serializer", "Lfk/C;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/commerce/model/CommerceOffer;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/commerce/model/CommerceOffer;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class CommerceOffer$$serializer implements fk.C<com.apple.android.music.commerce.model.CommerceOffer> {
    public static final com.apple.android.music.commerce.model.CommerceOffer$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.commerce.model.CommerceOffer$$serializer r0 = new com.apple.android.music.commerce.model.CommerceOffer$$serializer
            r0.<init>()
            com.apple.android.music.commerce.model.CommerceOffer$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.commerce.model.CommerceOffer"
            r3 = 12
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "title"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "skuId"
            r1.j(r0, r2)
            java.lang.String r0 = "priceForDisplay"
            r1.j(r0, r2)
            java.lang.String r0 = "isFamily"
            r1.j(r0, r2)
            java.lang.String r0 = "isStudent"
            r1.j(r0, r2)
            java.lang.String r0 = "prorationMode"
            r1.j(r0, r2)
            java.lang.String r0 = "localizedIntroOfferPeriod"
            r1.j(r0, r2)
            java.lang.String r0 = "priceForDisplayTemplate"
            r1.j(r0, r2)
            java.lang.String r0 = "id"
            r1.j(r0, r2)
            java.lang.String r0 = "buyParams"
            r1.j(r0, r2)
            java.lang.String r0 = "offerType"
            r1.j(r0, r2)
            java.lang.String r0 = "replacementMode"
            r1.j(r0, r2)
            com.apple.android.music.commerce.model.CommerceOffer$$serializer.descriptor = r1
            return
    }

    private CommerceOffer$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r8 = this;
            fk.o0 r8 = fk.o0.f58340a
            bk.c r0 = p066ck.a.b(r8)
            bk.c r1 = p066ck.a.b(r8)
            bk.c r2 = p066ck.a.b(r8)
            bk.c r3 = p066ck.a.b(r8)
            bk.c r4 = p066ck.a.b(r8)
            bk.c r5 = p066ck.a.b(r8)
            bk.c r8 = p066ck.a.b(r8)
            r6 = 12
            bk.c[] r6 = new p044bk.c[r6]
            r7 = 0
            r6[r7] = r0
            r0 = 1
            r6[r0] = r1
            r0 = 2
            r6[r0] = r2
            fk.h r0 = fk.C4965h.f58317a
            r1 = 3
            r6[r1] = r0
            r1 = 4
            r6[r1] = r0
            fk.J r0 = fk.J.f58272a
            r1 = 5
            r6[r1] = r0
            r1 = 6
            r6[r1] = r3
            r1 = 7
            r6[r1] = r4
            r1 = 8
            r6[r1] = r5
            r1 = 9
            r6[r1] = r8
            r8 = 10
            r6[r8] = r0
            r8 = 11
            r6[r8] = r0
            return r6
    }

    @Override // p044bk.b
    public final com.apple.android.music.commerce.model.CommerceOffer deserialize(ek.c r21) {
            r20 = this;
            r0 = r21
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.commerce.model.CommerceOffer$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            r4 = 0
            r7 = r4
            r8 = r7
            r9 = r8
            r13 = r9
            r14 = r13
            r15 = r14
            r5 = 1
            r6 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r17 = 0
            r18 = 0
        L1d:
            if (r5 == 0) goto Lba
            int r3 = r0.v0(r1)
            switch(r3) {
                case -1: goto Lb6;
                case 0: goto La7;
                case 1: goto L99;
                case 2: goto L8c;
                case 3: goto L84;
                case 4: goto L7c;
                case 5: goto L74;
                case 6: goto L67;
                case 7: goto L5a;
                case 8: goto L4c;
                case 9: goto L3e;
                case 10: goto L35;
                case 11: goto L2c;
                default: goto L26;
            }
        L26:
            bk.k r0 = new bk.k
            r0.<init>(r3)
            throw r0
        L2c:
            r3 = 11
            int r18 = r0.C(r1, r3)
            r6 = r6 | 2048(0x800, float:2.87E-42)
            goto L1d
        L35:
            r3 = 10
            int r17 = r0.C(r1, r3)
            r6 = r6 | 1024(0x400, float:1.435E-42)
            goto L1d
        L3e:
            fk.o0 r3 = fk.o0.f58340a
            r2 = 9
            java.lang.Object r2 = r0.z0(r1, r2, r3, r4)
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            r6 = r6 | 512(0x200, float:7.17E-43)
            goto L1d
        L4c:
            fk.o0 r2 = fk.o0.f58340a
            r3 = 8
            java.lang.Object r2 = r0.z0(r1, r3, r2, r15)
            r15 = r2
            java.lang.String r15 = (java.lang.String) r15
            r6 = r6 | 256(0x100, float:3.59E-43)
            goto L1d
        L5a:
            fk.o0 r2 = fk.o0.f58340a
            r3 = 7
            java.lang.Object r2 = r0.z0(r1, r3, r2, r14)
            r14 = r2
            java.lang.String r14 = (java.lang.String) r14
            r6 = r6 | 128(0x80, float:1.8E-43)
            goto L1d
        L67:
            fk.o0 r2 = fk.o0.f58340a
            r3 = 6
            java.lang.Object r2 = r0.z0(r1, r3, r2, r13)
            r13 = r2
            java.lang.String r13 = (java.lang.String) r13
            r6 = r6 | 64
            goto L1d
        L74:
            r2 = 5
            int r12 = r0.C(r1, r2)
            r6 = r6 | 32
            goto L1d
        L7c:
            r2 = 4
            boolean r11 = r0.K(r1, r2)
            r6 = r6 | 16
            goto L1d
        L84:
            r2 = 3
            boolean r10 = r0.K(r1, r2)
            r6 = r6 | 8
            goto L1d
        L8c:
            fk.o0 r2 = fk.o0.f58340a
            r3 = 2
            java.lang.Object r2 = r0.z0(r1, r3, r2, r9)
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            r6 = r6 | 4
            goto L1d
        L99:
            fk.o0 r2 = fk.o0.f58340a
            r3 = 1
            java.lang.Object r2 = r0.z0(r1, r3, r2, r8)
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            r6 = r6 | 2
            goto L1d
        La7:
            r3 = 1
            fk.o0 r2 = fk.o0.f58340a
            r3 = 0
            java.lang.Object r2 = r0.z0(r1, r3, r2, r7)
            r7 = r2
            java.lang.String r7 = (java.lang.String) r7
            r6 = r6 | 1
            goto L1d
        Lb6:
            r3 = 0
            r5 = r3
            goto L1d
        Lba:
            r0.c(r1)
            com.apple.android.music.commerce.model.CommerceOffer r5 = new com.apple.android.music.commerce.model.CommerceOffer
            r19 = 0
            r16 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r5
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.commerce.model.CommerceOffer$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.commerce.model.CommerceOffer r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.commerce.model.CommerceOffer$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.commerce.model.CommerceOffer.write$Self(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r2 = (com.apple.android.music.commerce.model.CommerceOffer) r2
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
