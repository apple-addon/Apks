package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Offer.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Offer;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Offer$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.Offer> {
    public static final com.apple.android.music.mediaapi.models.internals.Offer$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.Offer$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.Offer$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Offer$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.Offer"
            r3 = 23
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "id"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "buyParams"
            r1.j(r0, r2)
            java.lang.String r0 = "type"
            r1.j(r0, r2)
            java.lang.String r0 = "title"
            r1.j(r0, r2)
            java.lang.String r0 = "kind"
            r1.j(r0, r2)
            java.lang.String r0 = "price"
            r1.j(r0, r2)
            java.lang.String r0 = "priceFormatted"
            r1.j(r0, r2)
            java.lang.String r0 = "callToActionLabel"
            r1.j(r0, r2)
            java.lang.String r0 = "url"
            r1.j(r0, r2)
            java.lang.String r0 = "period"
            r1.j(r0, r2)
            java.lang.String r0 = "isFamily"
            r1.j(r0, r2)
            java.lang.String r0 = "isStudent"
            r1.j(r0, r2)
            java.lang.String r0 = "serviceTypes"
            r1.j(r0, r2)
            java.lang.String r0 = "durationInMilliseconds"
            r1.j(r0, r2)
            java.lang.String r0 = "productCode"
            r1.j(r0, r2)
            java.lang.String r0 = "metrics"
            r1.j(r0, r2)
            java.lang.String r0 = "isYearly"
            r1.j(r0, r2)
            java.lang.String r0 = "introOfferPrice"
            r1.j(r0, r2)
            java.lang.String r0 = "priceForDisplay"
            r1.j(r0, r2)
            java.lang.String r0 = "freeTrialPeriod"
            r1.j(r0, r2)
            java.lang.String r0 = "introOfferPriceForDisplay"
            r1.j(r0, r2)
            java.lang.String r0 = "introOfferPeriod"
            r1.j(r0, r2)
            java.lang.String r0 = "renewalPeriod"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.Offer$$serializer.descriptor = r1
            return
    }

    private Offer$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r25 = this;
            bk.c[] r0 = com.apple.android.music.mediaapi.models.internals.Offer.access$get$childSerializers$cp()
            fk.o0 r1 = fk.o0.f58340a
            bk.c r2 = p066ck.a.b(r1)
            bk.c r3 = p066ck.a.b(r1)
            bk.c r4 = p066ck.a.b(r1)
            bk.c r5 = p066ck.a.b(r1)
            bk.c r6 = p066ck.a.b(r1)
            fk.B r7 = fk.B.f58260a
            bk.c r8 = p066ck.a.b(r7)
            bk.c r9 = p066ck.a.b(r1)
            bk.c r10 = p066ck.a.b(r1)
            bk.c r11 = p066ck.a.b(r1)
            bk.c r12 = p066ck.a.b(r1)
            fk.h r13 = fk.C4965h.f58317a
            bk.c r14 = p066ck.a.b(r13)
            bk.c r15 = p066ck.a.b(r13)
            r16 = 12
            r0 = r0[r16]
            bk.c r0 = p066ck.a.b(r0)
            fk.S r17 = fk.S.f58280a
            bk.c r17 = p066ck.a.b(r17)
            bk.c r18 = p066ck.a.b(r1)
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r19 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE
            bk.c r19 = p066ck.a.b(r19)
            bk.c r13 = p066ck.a.b(r13)
            bk.c r7 = p066ck.a.b(r7)
            bk.c r20 = p066ck.a.b(r1)
            bk.c r21 = p066ck.a.b(r1)
            bk.c r22 = p066ck.a.b(r1)
            bk.c r23 = p066ck.a.b(r1)
            bk.c r1 = p066ck.a.b(r1)
            r25 = r0
            r0 = 23
            bk.c[] r0 = new p044bk.c[r0]
            r24 = 0
            r0[r24] = r2
            r2 = 1
            r0[r2] = r3
            r2 = 2
            r0[r2] = r4
            r2 = 3
            r0[r2] = r5
            r2 = 4
            r0[r2] = r6
            r2 = 5
            r0[r2] = r8
            r2 = 6
            r0[r2] = r9
            r2 = 7
            r0[r2] = r10
            r2 = 8
            r0[r2] = r11
            r2 = 9
            r0[r2] = r12
            r2 = 10
            r0[r2] = r14
            r2 = 11
            r0[r2] = r15
            r0[r16] = r25
            r2 = 13
            r0[r2] = r17
            r2 = 14
            r0[r2] = r18
            r2 = 15
            r0[r2] = r19
            r2 = 16
            r0[r2] = r13
            r2 = 17
            r0[r2] = r7
            r2 = 18
            r0[r2] = r20
            r2 = 19
            r0[r2] = r21
            r2 = 20
            r0[r2] = r22
            r2 = 21
            r0[r2] = r23
            r2 = 22
            r0[r2] = r1
            return r0
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.Offer deserialize(ek.c r33) {
            r32 = this;
            r0 = r33
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.internals.Offer$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.models.internals.Offer.access$get$childSerializers$cp()
            r5 = 0
            r16 = r2
            r2 = r5
            r3 = r2
            r4 = r3
            r7 = r4
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r17 = r15
            r18 = r17
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r25 = r24
            r27 = r25
            r6 = 0
            r26 = 1
        L37:
            if (r26 == 0) goto L28a
            r28 = r7
            int r7 = r0.v0(r1)
            switch(r7) {
                case -1: goto L24f;
                case 0: goto L20f;
                case 1: goto L1e5;
                case 2: goto L1ce;
                case 3: goto L1b7;
                case 4: goto L1a1;
                case 5: goto L18b;
                case 6: goto L175;
                case 7: goto L15f;
                case 8: goto L148;
                case 9: goto L12f;
                case 10: goto L118;
                case 11: goto Lff;
                case 12: goto Lef;
                case 13: goto Ldf;
                case 14: goto Lce;
                case 15: goto Lbd;
                case 16: goto Lad;
                case 17: goto L9d;
                case 18: goto L8d;
                case 19: goto L7d;
                case 20: goto L6d;
                case 21: goto L5d;
                case 22: goto L48;
                default: goto L42;
            }
        L42:
            bk.k r0 = new bk.k
            r0.<init>(r7)
            throw r0
        L48:
            fk.o0 r7 = fk.o0.f58340a
            r29 = r4
            r4 = 22
            java.lang.Object r4 = r0.z0(r1, r4, r7, r5)
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            r4 = 4194304(0x400000, float:5.877472E-39)
        L57:
            r6 = r6 | r4
        L58:
            r7 = r28
        L5a:
            r4 = r29
            goto L37
        L5d:
            r29 = r4
            fk.o0 r4 = fk.o0.f58340a
            r7 = 21
            java.lang.Object r4 = r0.z0(r1, r7, r4, r15)
            r15 = r4
            java.lang.String r15 = (java.lang.String) r15
            r4 = 2097152(0x200000, float:2.938736E-39)
            goto L57
        L6d:
            r29 = r4
            fk.o0 r4 = fk.o0.f58340a
            r7 = 20
            java.lang.Object r4 = r0.z0(r1, r7, r4, r14)
            r14 = r4
            java.lang.String r14 = (java.lang.String) r14
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L57
        L7d:
            r29 = r4
            fk.o0 r4 = fk.o0.f58340a
            r7 = 19
            java.lang.Object r4 = r0.z0(r1, r7, r4, r13)
            r13 = r4
            java.lang.String r13 = (java.lang.String) r13
            r4 = 524288(0x80000, float:7.34684E-40)
            goto L57
        L8d:
            r29 = r4
            fk.o0 r4 = fk.o0.f58340a
            r7 = 18
            java.lang.Object r4 = r0.z0(r1, r7, r4, r12)
            r12 = r4
            java.lang.String r12 = (java.lang.String) r12
            r4 = 262144(0x40000, float:3.67342E-40)
            goto L57
        L9d:
            r29 = r4
            fk.B r4 = fk.B.f58260a
            r7 = 17
            java.lang.Object r4 = r0.z0(r1, r7, r4, r11)
            r11 = r4
            java.lang.Float r11 = (java.lang.Float) r11
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L57
        Lad:
            r29 = r4
            fk.h r4 = fk.C4965h.f58317a
            r7 = 16
            java.lang.Object r4 = r0.z0(r1, r7, r4, r10)
            r10 = r4
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            r4 = 65536(0x10000, float:9.1835E-41)
            goto L57
        Lbd:
            r29 = r4
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r4 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE
            r7 = 15
            java.lang.Object r4 = r0.z0(r1, r7, r4, r9)
            r9 = r4
            com.apple.android.music.mediaapi.models.internals.Metrics r9 = (com.apple.android.music.mediaapi.models.internals.Metrics) r9
            r4 = 32768(0x8000, float:4.5918E-41)
            goto L57
        Lce:
            r29 = r4
            fk.o0 r4 = fk.o0.f58340a
            r7 = 14
            java.lang.Object r4 = r0.z0(r1, r7, r4, r8)
            r8 = r4
            java.lang.String r8 = (java.lang.String) r8
            r6 = r6 | 16384(0x4000, float:2.2959E-41)
            goto L58
        Ldf:
            r29 = r4
            fk.S r4 = fk.S.f58280a
            r7 = 13
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            java.lang.Long r2 = (java.lang.Long) r2
            r6 = r6 | 8192(0x2000, float:1.148E-41)
            goto L58
        Lef:
            r29 = r4
            r4 = 12
            r7 = r16[r4]
            java.lang.Object r3 = r0.z0(r1, r4, r7, r3)
            java.lang.String[] r3 = (java.lang.String[]) r3
            r6 = r6 | 4096(0x1000, float:5.74E-42)
            goto L58
        Lff:
            r29 = r4
            fk.h r4 = fk.C4965h.f58317a
            r7 = 11
            r30 = r2
            r2 = r29
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r4 = r2
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r6 = r6 | 2048(0x800, float:2.87E-42)
            r7 = r28
        L114:
            r2 = r30
            goto L37
        L118:
            r30 = r2
            r2 = r4
            fk.h r4 = fk.C4965h.f58317a
            r7 = 10
            r29 = r2
            r2 = r28
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r7 = r2
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r6 = r6 | 1024(0x400, float:1.435E-42)
        L12c:
            r4 = r29
            goto L114
        L12f:
            r30 = r2
            r29 = r4
            r2 = r28
            fk.o0 r4 = fk.o0.f58340a
            r7 = 9
            r2 = r27
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r27 = r2
            java.lang.String r27 = (java.lang.String) r27
            r6 = r6 | 512(0x200, float:7.17E-43)
        L145:
            r7 = r28
            goto L12c
        L148:
            r30 = r2
            r29 = r4
            r2 = r27
            fk.o0 r4 = fk.o0.f58340a
            r7 = 8
            r2 = r25
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r25 = r2
            java.lang.String r25 = (java.lang.String) r25
            r6 = r6 | 256(0x100, float:3.59E-43)
            goto L145
        L15f:
            r30 = r2
            r29 = r4
            r2 = r25
            fk.o0 r4 = fk.o0.f58340a
            r7 = 7
            r2 = r24
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r24 = r2
            java.lang.String r24 = (java.lang.String) r24
            r6 = r6 | 128(0x80, float:1.8E-43)
            goto L145
        L175:
            r30 = r2
            r29 = r4
            r2 = r24
            fk.o0 r4 = fk.o0.f58340a
            r7 = 6
            r2 = r23
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r23 = r2
            java.lang.String r23 = (java.lang.String) r23
            r6 = r6 | 64
            goto L145
        L18b:
            r30 = r2
            r29 = r4
            r2 = r23
            fk.B r4 = fk.B.f58260a
            r7 = 5
            r2 = r22
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r22 = r2
            java.lang.Float r22 = (java.lang.Float) r22
            r6 = r6 | 32
            goto L145
        L1a1:
            r30 = r2
            r29 = r4
            r2 = r22
            fk.o0 r4 = fk.o0.f58340a
            r7 = 4
            r2 = r21
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r21 = r2
            java.lang.String r21 = (java.lang.String) r21
            r6 = r6 | 16
            goto L145
        L1b7:
            r30 = r2
            r29 = r4
            r2 = r21
            fk.o0 r4 = fk.o0.f58340a
            r7 = 3
            r2 = r20
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r20 = r2
            java.lang.String r20 = (java.lang.String) r20
            r6 = r6 | 8
            goto L145
        L1ce:
            r30 = r2
            r29 = r4
            r2 = r20
            fk.o0 r4 = fk.o0.f58340a
            r7 = 2
            r2 = r19
            java.lang.Object r2 = r0.z0(r1, r7, r4, r2)
            r19 = r2
            java.lang.String r19 = (java.lang.String) r19
            r6 = r6 | 4
            goto L145
        L1e5:
            r30 = r2
            r29 = r4
            r2 = r19
            fk.o0 r4 = fk.o0.f58340a
            r7 = r23
            r23 = r9
            r9 = r18
            r18 = r28
            r28 = r14
            r14 = r7
            r7 = 1
            java.lang.Object r4 = r0.z0(r1, r7, r4, r9)
            java.lang.String r4 = (java.lang.String) r4
            r6 = r6 | 2
            r7 = r18
            r9 = r23
            r2 = r30
            r18 = r4
            r23 = r14
            r14 = r28
            goto L5a
        L20f:
            r7 = r23
            r23 = r9
            r9 = r18
            r18 = r28
            r28 = r14
            r14 = r7
            r30 = r2
            r29 = r4
            r2 = r19
            r7 = 1
            fk.o0 r4 = fk.o0.f58340a
            r7 = r22
            r22 = r8
            r8 = r17
            r17 = r27
            r27 = r13
            r13 = r7
            r7 = 0
            java.lang.Object r4 = r0.z0(r1, r7, r4, r8)
            java.lang.String r4 = (java.lang.String) r4
            r6 = r6 | 1
            r7 = r18
            r8 = r22
            r2 = r30
            r18 = r9
            r22 = r13
            r9 = r23
            r13 = r27
            r23 = r14
            r27 = r17
            r14 = r28
            r17 = r4
            goto L5a
        L24f:
            r7 = r22
            r22 = r8
            r8 = r17
            r17 = r27
            r27 = r13
            r13 = r7
            r7 = r23
            r23 = r9
            r9 = r18
            r18 = r28
            r28 = r14
            r14 = r7
            r30 = r2
            r29 = r4
            r2 = r19
            r7 = 0
            r4 = r17
            r17 = r8
            r8 = r22
            r22 = r13
            r13 = r27
            r27 = r4
            r26 = r7
            r7 = r18
            r4 = r29
            r2 = r30
            r18 = r9
            r9 = r23
            r23 = r14
            r14 = r28
            goto L37
        L28a:
            r28 = r22
            r22 = r8
            r8 = r17
            r17 = r27
            r27 = r13
            r13 = r28
            r30 = r2
            r29 = r4
            r28 = r14
            r2 = r19
            r14 = r23
            r23 = r9
            r9 = r18
            r18 = r7
            r0.c(r1)
            r7 = r6
            com.apple.android.music.mediaapi.models.internals.Offer r6 = new com.apple.android.music.mediaapi.models.internals.Offer
            r31 = 0
            r26 = r12
            r12 = r21
            r16 = r25
            r19 = r29
            r21 = r30
            r30 = r5
            r25 = r11
            r29 = r15
            r11 = r20
            r15 = r24
            r20 = r3
            r24 = r10
            r10 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Offer r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Offer$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Offer r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Offer$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.Offer.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Offer r2 = (com.apple.android.music.mediaapi.models.internals.Offer) r2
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
