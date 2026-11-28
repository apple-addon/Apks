package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Artwork.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Artwork$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.Artwork> {
    public static final com.apple.android.music.mediaapi.models.internals.Artwork$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.Artwork$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.Artwork"
            r3 = 15
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "width"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "height"
            r1.j(r0, r2)
            java.lang.String r0 = "url"
            r1.j(r0, r2)
            java.lang.String r0 = "bgColor"
            r1.j(r0, r2)
            java.lang.String r0 = "textColor1"
            r1.j(r0, r2)
            java.lang.String r0 = "textColor2"
            r1.j(r0, r2)
            java.lang.String r0 = "textColor3"
            r1.j(r0, r2)
            java.lang.String r0 = "textColor4"
            r1.j(r0, r2)
            java.lang.String r0 = "imageTraits"
            r1.j(r0, r2)
            java.lang.String r0 = "textGradient"
            r1.j(r0, r2)
            java.lang.String r0 = "gradient"
            r1.j(r0, r2)
            java.lang.String r0 = "darkFlavor"
            r1.j(r0, r2)
            java.lang.String r0 = "lightFlavor"
            r1.j(r0, r2)
            java.lang.String r0 = "hasP3"
            r1.j(r0, r2)
            java.lang.String r0 = "recommendedCropCodes"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.descriptor = r1
            return
    }

    private Artwork$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r19 = this;
            bk.c[] r0 = com.apple.android.music.mediaapi.models.internals.Artwork.access$get$childSerializers$cp()
            fk.J r1 = fk.J.f58272a
            bk.c r2 = p066ck.a.b(r1)
            bk.c r1 = p066ck.a.b(r1)
            fk.o0 r3 = fk.o0.f58340a
            bk.c r4 = p066ck.a.b(r3)
            bk.c r5 = p066ck.a.b(r3)
            bk.c r6 = p066ck.a.b(r3)
            bk.c r7 = p066ck.a.b(r3)
            bk.c r8 = p066ck.a.b(r3)
            bk.c r3 = p066ck.a.b(r3)
            r9 = 8
            r10 = r0[r9]
            bk.c r10 = p066ck.a.b(r10)
            r11 = 9
            r12 = r0[r11]
            bk.c r12 = p066ck.a.b(r12)
            com.apple.android.music.mediaapi.models.internals.Gradient$$serializer r13 = com.apple.android.music.mediaapi.models.internals.Gradient$$serializer.INSTANCE
            bk.c r13 = p066ck.a.b(r13)
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r14 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
            bk.c r15 = p066ck.a.b(r14)
            bk.c r14 = p066ck.a.b(r14)
            fk.h r16 = fk.C4965h.f58317a
            bk.c r16 = p066ck.a.b(r16)
            r17 = 14
            r0 = r0[r17]
            bk.c r0 = p066ck.a.b(r0)
            r19 = r9
            r9 = 15
            bk.c[] r9 = new p044bk.c[r9]
            r18 = 0
            r9[r18] = r2
            r2 = 1
            r9[r2] = r1
            r1 = 2
            r9[r1] = r4
            r1 = 3
            r9[r1] = r5
            r1 = 4
            r9[r1] = r6
            r1 = 5
            r9[r1] = r7
            r1 = 6
            r9[r1] = r8
            r1 = 7
            r9[r1] = r3
            r9[r19] = r10
            r9[r11] = r12
            r1 = 10
            r9[r1] = r13
            r1 = 11
            r9[r1] = r15
            r1 = 12
            r9[r1] = r14
            r1 = 13
            r9[r1] = r16
            r9[r17] = r0
            return r9
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.Artwork deserialize(ek.c r25) {
            r24 = this;
            r0 = r25
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.models.internals.Artwork.access$get$childSerializers$cp()
            r5 = 0
            r16 = r2
            r2 = r5
            r3 = r2
            r4 = r3
            r6 = r4
            r7 = r6
            r8 = r7
            r10 = r8
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r17 = r15
            r19 = r17
            r9 = 0
            r18 = 1
        L27:
            if (r18 == 0) goto L188
            r20 = r10
            int r10 = r0.v0(r1)
            switch(r10) {
                case -1: goto L16d;
                case 0: goto L135;
                case 1: goto L111;
                case 2: goto Lfb;
                case 3: goto Le3;
                case 4: goto Ld3;
                case 5: goto Lc3;
                case 6: goto Lb4;
                case 7: goto La5;
                case 8: goto L96;
                case 9: goto L87;
                case 10: goto L78;
                case 11: goto L69;
                case 12: goto L5a;
                case 13: goto L4b;
                case 14: goto L38;
                default: goto L32;
            }
        L32:
            bk.k r0 = new bk.k
            r0.<init>(r10)
            throw r0
        L38:
            r10 = 14
            r21 = r11
            r11 = r16[r10]
            java.lang.Object r8 = r0.z0(r1, r10, r11, r8)
            java.lang.String[] r8 = (java.lang.String[]) r8
            r9 = r9 | 16384(0x4000, float:2.2959E-41)
        L46:
            r10 = r20
            r11 = r21
            goto L27
        L4b:
            r21 = r11
            fk.h r10 = fk.C4965h.f58317a
            r11 = 13
            java.lang.Object r2 = r0.z0(r1, r11, r10, r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r9 = r9 | 8192(0x2000, float:1.148E-41)
            goto L46
        L5a:
            r21 = r11
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r10 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
            r11 = 12
            java.lang.Object r3 = r0.z0(r1, r11, r10, r3)
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = (com.apple.android.music.mediaapi.models.internals.Artwork) r3
            r9 = r9 | 4096(0x1000, float:5.74E-42)
            goto L46
        L69:
            r21 = r11
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r10 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
            r11 = 11
            java.lang.Object r4 = r0.z0(r1, r11, r10, r4)
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = (com.apple.android.music.mediaapi.models.internals.Artwork) r4
            r9 = r9 | 2048(0x800, float:2.87E-42)
            goto L46
        L78:
            r21 = r11
            com.apple.android.music.mediaapi.models.internals.Gradient$$serializer r10 = com.apple.android.music.mediaapi.models.internals.Gradient$$serializer.INSTANCE
            r11 = 10
            java.lang.Object r7 = r0.z0(r1, r11, r10, r7)
            com.apple.android.music.mediaapi.models.internals.Gradient r7 = (com.apple.android.music.mediaapi.models.internals.Gradient) r7
            r9 = r9 | 1024(0x400, float:1.435E-42)
            goto L46
        L87:
            r21 = r11
            r10 = 9
            r11 = r16[r10]
            java.lang.Object r6 = r0.z0(r1, r10, r11, r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            r9 = r9 | 512(0x200, float:7.17E-43)
            goto L46
        L96:
            r21 = r11
            r10 = 8
            r11 = r16[r10]
            java.lang.Object r5 = r0.z0(r1, r10, r11, r5)
            java.lang.String[] r5 = (java.lang.String[]) r5
            r9 = r9 | 256(0x100, float:3.59E-43)
            goto L46
        La5:
            r21 = r11
            fk.o0 r10 = fk.o0.f58340a
            r11 = 7
            java.lang.Object r10 = r0.z0(r1, r11, r10, r15)
            r15 = r10
            java.lang.String r15 = (java.lang.String) r15
            r9 = r9 | 128(0x80, float:1.8E-43)
            goto L46
        Lb4:
            r21 = r11
            fk.o0 r10 = fk.o0.f58340a
            r11 = 6
            java.lang.Object r10 = r0.z0(r1, r11, r10, r14)
            r14 = r10
            java.lang.String r14 = (java.lang.String) r14
            r9 = r9 | 64
            goto L46
        Lc3:
            r21 = r11
            fk.o0 r10 = fk.o0.f58340a
            r11 = 5
            java.lang.Object r10 = r0.z0(r1, r11, r10, r13)
            r13 = r10
            java.lang.String r13 = (java.lang.String) r13
            r9 = r9 | 32
            goto L46
        Ld3:
            r21 = r11
            fk.o0 r10 = fk.o0.f58340a
            r11 = 4
            java.lang.Object r10 = r0.z0(r1, r11, r10, r12)
            r12 = r10
            java.lang.String r12 = (java.lang.String) r12
            r9 = r9 | 16
            goto L46
        Le3:
            r21 = r11
            fk.o0 r10 = fk.o0.f58340a
            r11 = 3
            r22 = r2
            r2 = r21
            java.lang.Object r2 = r0.z0(r1, r11, r10, r2)
            r11 = r2
            java.lang.String r11 = (java.lang.String) r11
            r9 = r9 | 8
            r10 = r20
        Lf7:
            r2 = r22
            goto L27
        Lfb:
            r22 = r2
            r2 = r11
            fk.o0 r10 = fk.o0.f58340a
            r11 = 2
            r21 = r2
            r2 = r20
            java.lang.Object r2 = r0.z0(r1, r11, r10, r2)
            r10 = r2
            java.lang.String r10 = (java.lang.String) r10
            r9 = r9 | 4
        L10e:
            r11 = r21
            goto Lf7
        L111:
            r22 = r2
            r21 = r11
            r2 = r20
            fk.J r10 = fk.J.f58272a
            r11 = r18
            r18 = r7
            r7 = r9
            r9 = r19
            r19 = r11
            r11 = 1
            java.lang.Object r9 = r0.z0(r1, r11, r10, r9)
            java.lang.Integer r9 = (java.lang.Integer) r9
            r7 = r7 | 2
            r10 = r9
            r9 = r7
            r7 = r18
            r18 = r19
            r19 = r10
            r10 = r2
            goto L10e
        L135:
            r21 = r18
            r18 = r7
            r7 = r9
            r9 = r19
            r19 = r21
            r22 = r2
            r21 = r11
            r2 = r20
            r11 = 1
            fk.J r10 = fk.J.f58272a
            r11 = r22
            r22 = r8
            r8 = r17
            r17 = r21
            r21 = r11
            r11 = 0
            java.lang.Object r8 = r0.z0(r1, r11, r10, r8)
            java.lang.Integer r8 = (java.lang.Integer) r8
            r7 = r7 | 1
            r10 = r9
            r9 = r7
            r7 = r18
            r18 = r19
            r19 = r10
            r10 = r2
            r11 = r17
            r2 = r21
        L167:
            r17 = r8
            r8 = r22
            goto L27
        L16d:
            r21 = r2
            r18 = r7
            r22 = r8
            r7 = r9
            r8 = r17
            r9 = r19
            r2 = r20
            r17 = r11
            r11 = 0
            r10 = r2
            r2 = r21
            r9 = r7
            r7 = r18
            r18 = r11
            r11 = r17
            goto L167
        L188:
            r21 = r2
            r18 = r7
            r22 = r8
            r7 = r9
            r2 = r10
            r8 = r17
            r9 = r19
            r17 = r11
            r0.c(r1)
            r17 = r6
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = new com.apple.android.music.mediaapi.models.internals.Artwork
            r23 = 0
            r20 = r3
            r19 = r4
            r16 = r5
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Artwork r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.Artwork.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = (com.apple.android.music.mediaapi.models.internals.Artwork) r2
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
