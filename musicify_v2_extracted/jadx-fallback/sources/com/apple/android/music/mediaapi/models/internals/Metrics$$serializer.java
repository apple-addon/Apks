package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Metrics.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Metrics;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Metrics$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.Metrics> {
    public static final com.apple.android.music.mediaapi.models.internals.Metrics$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.Metrics$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.Metrics"
            r3 = 27
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "reco_additionalData"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "Platform"
            r1.j(r0, r2)
            java.lang.String r0 = "reco_eligible"
            r1.j(r0, r2)
            java.lang.String r0 = "reco_id"
            r1.j(r0, r2)
            java.lang.String r0 = "reco_algoId"
            r1.j(r0, r2)
            java.lang.String r0 = "reco_timeStamp"
            r1.j(r0, r2)
            java.lang.String r0 = "moduleType"
            r1.j(r0, r2)
            java.lang.String r0 = "dataSetId"
            r1.j(r0, r2)
            java.lang.String r0 = "targetId"
            r1.j(r0, r2)
            java.lang.String r0 = "marketing.marketingItemId"
            r1.j(r0, r2)
            java.lang.String r0 = "marketing.messageId"
            r1.j(r0, r2)
            java.lang.String r0 = "offerDecisionId"
            r1.j(r0, r2)
            java.lang.String r0 = "marketing.notificationId"
            r1.j(r0, r2)
            java.lang.String r0 = "marketing.itemId"
            r1.j(r0, r2)
            java.lang.String r0 = "eligibilityType"
            r1.j(r0, r2)
            java.lang.String r0 = "placementType"
            r1.j(r0, r2)
            java.lang.String r0 = "placement"
            r1.j(r0, r2)
            java.lang.String r0 = "channelPartner"
            r1.j(r0, r2)
            java.lang.String r0 = "idType"
            r1.j(r0, r2)
            java.lang.String r0 = "location.0.id"
            r1.j(r0, r2)
            java.lang.String r0 = "location.0.name"
            r1.j(r0, r2)
            java.lang.String r0 = "offerType"
            r1.j(r0, r2)
            java.lang.String r0 = "location.0.idType"
            r1.j(r0, r2)
            java.lang.String r0 = "name"
            r1.j(r0, r2)
            java.lang.String r0 = "offerTrialPeriod"
            r1.j(r0, r2)
            java.lang.String r0 = "id"
            r1.j(r0, r2)
            java.lang.String r0 = "adamId"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.descriptor = r1
            return
    }

    private Metrics$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r28 = this;
            fk.o0 r0 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r0)
            bk.c r2 = p066ck.a.b(r0)
            bk.c r3 = p066ck.a.b(r0)
            bk.c r4 = p066ck.a.b(r0)
            bk.c r5 = p066ck.a.b(r0)
            fk.S r6 = fk.S.f58280a
            bk.c r6 = p066ck.a.b(r6)
            fk.J r7 = fk.J.f58272a
            bk.c r7 = p066ck.a.b(r7)
            bk.c r8 = p066ck.a.b(r0)
            bk.c r9 = p066ck.a.b(r0)
            bk.c r10 = p066ck.a.b(r0)
            bk.c r11 = p066ck.a.b(r0)
            bk.c r12 = p066ck.a.b(r0)
            bk.c r13 = p066ck.a.b(r0)
            bk.c r14 = p066ck.a.b(r0)
            bk.c r15 = p066ck.a.b(r0)
            bk.c r16 = p066ck.a.b(r0)
            bk.c r17 = p066ck.a.b(r0)
            bk.c r18 = p066ck.a.b(r0)
            bk.c r19 = p066ck.a.b(r0)
            bk.c r20 = p066ck.a.b(r0)
            bk.c r21 = p066ck.a.b(r0)
            bk.c r22 = p066ck.a.b(r0)
            bk.c r23 = p066ck.a.b(r0)
            bk.c r24 = p066ck.a.b(r0)
            bk.c r25 = p066ck.a.b(r0)
            bk.c r26 = p066ck.a.b(r0)
            bk.c r0 = p066ck.a.b(r0)
            r28 = r0
            r0 = 27
            bk.c[] r0 = new p044bk.c[r0]
            r27 = 0
            r0[r27] = r1
            r1 = 1
            r0[r1] = r2
            r1 = 2
            r0[r1] = r3
            r1 = 3
            r0[r1] = r4
            r1 = 4
            r0[r1] = r5
            r1 = 5
            r0[r1] = r6
            r1 = 6
            r0[r1] = r7
            r1 = 7
            r0[r1] = r8
            r1 = 8
            r0[r1] = r9
            r1 = 9
            r0[r1] = r10
            r1 = 10
            r0[r1] = r11
            r1 = 11
            r0[r1] = r12
            r1 = 12
            r0[r1] = r13
            r1 = 13
            r0[r1] = r14
            r1 = 14
            r0[r1] = r15
            r1 = 15
            r0[r1] = r16
            r1 = 16
            r0[r1] = r17
            r1 = 17
            r0[r1] = r18
            r1 = 18
            r0[r1] = r19
            r1 = 19
            r0[r1] = r20
            r1 = 20
            r0[r1] = r21
            r1 = 21
            r0[r1] = r22
            r1 = 22
            r0[r1] = r23
            r1 = 23
            r0[r1] = r24
            r1 = 24
            r0[r1] = r25
            r1 = 25
            r0[r1] = r26
            r1 = 26
            r0[r1] = r28
            return r0
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.Metrics deserialize(ek.c r36) {
            r35 = this;
            r0 = r36
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            r4 = 0
            r3 = r4
            r5 = r3
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = r17
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r25 = r24
            r26 = r25
            r27 = r26
            r28 = r27
            r30 = r28
            r2 = 0
            r29 = 1
        L39:
            if (r29 == 0) goto L32b
            r31 = r2
            int r2 = r0.v0(r1)
            switch(r2) {
                case -1: goto L2f8;
                case 0: goto L2bc;
                case 1: goto L284;
                case 2: goto L266;
                case 3: goto L248;
                case 4: goto L22a;
                case 5: goto L20c;
                case 6: goto L1ed;
                case 7: goto L1d2;
                case 8: goto L1b6;
                case 9: goto L19b;
                case 10: goto L180;
                case 11: goto L165;
                case 12: goto L14a;
                case 13: goto L12c;
                case 14: goto L113;
                case 15: goto L101;
                case 16: goto Lf0;
                case 17: goto Ldf;
                case 18: goto Lce;
                case 19: goto Lbe;
                case 20: goto Lae;
                case 21: goto L9e;
                case 22: goto L8e;
                case 23: goto L7e;
                case 24: goto L6e;
                case 25: goto L5e;
                case 26: goto L4a;
                default: goto L44;
            }
        L44:
            bk.k r0 = new bk.k
            r0.<init>(r2)
            throw r0
        L4a:
            fk.o0 r2 = fk.o0.f58340a
            r32 = r7
            r7 = 26
            java.lang.Object r2 = r0.z0(r1, r7, r2, r3)
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            r2 = 67108864(0x4000000, float:1.5046328E-36)
        L59:
            r2 = r31 | r2
            r7 = r32
            goto L39
        L5e:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 25
            java.lang.Object r2 = r0.z0(r1, r7, r2, r6)
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            r2 = 33554432(0x2000000, float:9.403955E-38)
            goto L59
        L6e:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 24
            java.lang.Object r2 = r0.z0(r1, r7, r2, r5)
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            goto L59
        L7e:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 23
            java.lang.Object r2 = r0.z0(r1, r7, r2, r4)
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto L59
        L8e:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 22
            java.lang.Object r2 = r0.z0(r1, r7, r2, r15)
            r15 = r2
            java.lang.String r15 = (java.lang.String) r15
            r2 = 4194304(0x400000, float:5.877472E-39)
            goto L59
        L9e:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 21
            java.lang.Object r2 = r0.z0(r1, r7, r2, r14)
            r14 = r2
            java.lang.String r14 = (java.lang.String) r14
            r2 = 2097152(0x200000, float:2.938736E-39)
            goto L59
        Lae:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 20
            java.lang.Object r2 = r0.z0(r1, r7, r2, r13)
            r13 = r2
            java.lang.String r13 = (java.lang.String) r13
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L59
        Lbe:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 19
            java.lang.Object r2 = r0.z0(r1, r7, r2, r12)
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            r2 = 524288(0x80000, float:7.34684E-40)
            goto L59
        Lce:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 18
            java.lang.Object r2 = r0.z0(r1, r7, r2, r11)
            r11 = r2
            java.lang.String r11 = (java.lang.String) r11
            r2 = 262144(0x40000, float:3.67342E-40)
            goto L59
        Ldf:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 17
            java.lang.Object r2 = r0.z0(r1, r7, r2, r10)
            r10 = r2
            java.lang.String r10 = (java.lang.String) r10
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L59
        Lf0:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 16
            java.lang.Object r2 = r0.z0(r1, r7, r2, r9)
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            r2 = 65536(0x10000, float:9.1835E-41)
            goto L59
        L101:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 15
            java.lang.Object r2 = r0.z0(r1, r7, r2, r8)
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            r2 = 32768(0x8000, float:4.5918E-41)
            goto L59
        L113:
            r32 = r7
            fk.o0 r2 = fk.o0.f58340a
            r7 = 14
            r33 = r3
            r3 = r32
            java.lang.Object r2 = r0.z0(r1, r7, r2, r3)
            r7 = r2
            java.lang.String r7 = (java.lang.String) r7
            r2 = r31
            r2 = r2 | 16384(0x4000, float:2.2959E-41)
        L128:
            r3 = r33
            goto L39
        L12c:
            r33 = r3
            r3 = r7
            r2 = r31
            fk.o0 r7 = fk.o0.f58340a
            r32 = r3
            r3 = 13
            r31 = r4
            r4 = r30
            java.lang.Object r3 = r0.z0(r1, r3, r7, r4)
            r30 = r3
            java.lang.String r30 = (java.lang.String) r30
            r2 = r2 | 8192(0x2000, float:1.148E-41)
        L145:
            r4 = r31
            r7 = r32
            goto L128
        L14a:
            r33 = r3
            r32 = r7
            r2 = r31
            r31 = r4
            r4 = r30
            fk.o0 r3 = fk.o0.f58340a
            r7 = 12
            r4 = r28
            java.lang.Object r3 = r0.z0(r1, r7, r3, r4)
            r28 = r3
            java.lang.String r28 = (java.lang.String) r28
            r2 = r2 | 4096(0x1000, float:5.74E-42)
            goto L145
        L165:
            r33 = r3
            r32 = r7
            r2 = r31
            r31 = r4
            r4 = r28
            fk.o0 r3 = fk.o0.f58340a
            r7 = 11
            r4 = r27
            java.lang.Object r3 = r0.z0(r1, r7, r3, r4)
            r27 = r3
            java.lang.String r27 = (java.lang.String) r27
            r2 = r2 | 2048(0x800, float:2.87E-42)
            goto L145
        L180:
            r33 = r3
            r32 = r7
            r2 = r31
            r31 = r4
            r4 = r27
            fk.o0 r3 = fk.o0.f58340a
            r7 = 10
            r4 = r26
            java.lang.Object r3 = r0.z0(r1, r7, r3, r4)
            r26 = r3
            java.lang.String r26 = (java.lang.String) r26
            r2 = r2 | 1024(0x400, float:1.435E-42)
            goto L145
        L19b:
            r33 = r3
            r32 = r7
            r2 = r31
            r31 = r4
            r4 = r26
            fk.o0 r3 = fk.o0.f58340a
            r7 = 9
            r4 = r25
            java.lang.Object r3 = r0.z0(r1, r7, r3, r4)
            r25 = r3
            java.lang.String r25 = (java.lang.String) r25
            r2 = r2 | 512(0x200, float:7.17E-43)
            goto L145
        L1b6:
            r33 = r3
            r32 = r7
            r2 = r31
            r31 = r4
            r4 = r25
            fk.o0 r3 = fk.o0.f58340a
            r7 = 8
            r4 = r24
            java.lang.Object r3 = r0.z0(r1, r7, r3, r4)
            r24 = r3
            java.lang.String r24 = (java.lang.String) r24
            r2 = r2 | 256(0x100, float:3.59E-43)
            goto L145
        L1d2:
            r33 = r3
            r32 = r7
            r2 = r31
            r31 = r4
            r4 = r24
            fk.o0 r3 = fk.o0.f58340a
            r7 = 7
            r4 = r23
            java.lang.Object r3 = r0.z0(r1, r7, r3, r4)
            r23 = r3
            java.lang.String r23 = (java.lang.String) r23
            r2 = r2 | 128(0x80, float:1.8E-43)
            goto L145
        L1ed:
            r33 = r3
            r32 = r7
            r2 = r31
            r31 = r4
            r4 = r23
            fk.J r3 = fk.J.f58272a
            r7 = 6
            r23 = r2
            r2 = r22
            java.lang.Object r2 = r0.z0(r1, r7, r3, r2)
            r22 = r2
            java.lang.Integer r22 = (java.lang.Integer) r22
            r2 = r23 | 64
        L208:
            r23 = r4
            goto L145
        L20c:
            r2 = r31
            r31 = r4
            r4 = r23
            r23 = r2
            r33 = r3
            r32 = r7
            r2 = r22
            fk.S r3 = fk.S.f58280a
            r7 = 5
            r2 = r21
            java.lang.Object r2 = r0.z0(r1, r7, r3, r2)
            r21 = r2
            java.lang.Long r21 = (java.lang.Long) r21
            r2 = r23 | 32
            goto L208
        L22a:
            r2 = r31
            r31 = r4
            r4 = r23
            r23 = r2
            r33 = r3
            r32 = r7
            r2 = r21
            fk.o0 r3 = fk.o0.f58340a
            r7 = 4
            r2 = r20
            java.lang.Object r2 = r0.z0(r1, r7, r3, r2)
            r20 = r2
            java.lang.String r20 = (java.lang.String) r20
            r2 = r23 | 16
            goto L208
        L248:
            r2 = r31
            r31 = r4
            r4 = r23
            r23 = r2
            r33 = r3
            r32 = r7
            r2 = r20
            fk.o0 r3 = fk.o0.f58340a
            r7 = 3
            r2 = r19
            java.lang.Object r2 = r0.z0(r1, r7, r3, r2)
            r19 = r2
            java.lang.String r19 = (java.lang.String) r19
            r2 = r23 | 8
            goto L208
        L266:
            r2 = r31
            r31 = r4
            r4 = r23
            r23 = r2
            r33 = r3
            r32 = r7
            r2 = r19
            fk.o0 r3 = fk.o0.f58340a
            r7 = 2
            r2 = r18
            java.lang.Object r2 = r0.z0(r1, r7, r3, r2)
            r18 = r2
            java.lang.String r18 = (java.lang.String) r18
            r2 = r23 | 4
            goto L208
        L284:
            r2 = r31
            r31 = r4
            r4 = r23
            r23 = r2
            r33 = r3
            r32 = r7
            r2 = r18
            fk.o0 r3 = fk.o0.f58340a
            r18 = r27
            r7 = 1
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            java.lang.Object r3 = r0.z0(r1, r7, r3, r8)
            r17 = r3
            java.lang.String r17 = (java.lang.String) r17
            r3 = r23 | 2
            r23 = r4
            r8 = r22
            r4 = r31
            r7 = r32
            r22 = r13
            r13 = r27
            r27 = r18
            r18 = r2
        L2b9:
            r2 = r3
            goto L128
        L2bc:
            r2 = r31
            r31 = r4
            r4 = r23
            r23 = r2
            r33 = r3
            r32 = r7
            r2 = r18
            r18 = r27
            r7 = 1
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            fk.o0 r3 = fk.o0.f58340a
            r7 = r16
            r16 = r2
            r2 = r7
            r7 = 0
            java.lang.Object r2 = r0.z0(r1, r7, r3, r2)
            java.lang.String r2 = (java.lang.String) r2
            r3 = r23 | 1
            r23 = r4
            r8 = r22
            r4 = r31
            r7 = r32
            r22 = r13
            r13 = r27
            r27 = r18
            r18 = r16
            r16 = r2
            goto L2b9
        L2f8:
            r2 = r31
            r31 = r4
            r4 = r23
            r23 = r2
            r33 = r3
            r32 = r7
            r2 = r16
            r16 = r18
            r18 = r27
            r7 = 0
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            r29 = r7
            r8 = r22
            r7 = r32
            r22 = r13
            r13 = r27
            r27 = r18
            r18 = r16
            r16 = r2
            r2 = r23
            r23 = r4
            r4 = r31
            goto L39
        L32b:
            r33 = r3
            r31 = r4
            r32 = r7
            r4 = r23
            r23 = r2
            r2 = r16
            r16 = r18
            r18 = r27
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            r0.c(r1)
            r3 = r32
            r32 = r6
            r6 = r23
            r23 = r9
            r9 = r16
            r16 = r25
            r25 = r11
            r11 = r20
            r20 = r30
            r30 = r31
            r31 = r5
            com.apple.android.music.mediaapi.models.internals.Metrics r5 = new com.apple.android.music.mediaapi.models.internals.Metrics
            r34 = 0
            r7 = r2
            r29 = r15
            r15 = r24
            r17 = r26
            r24 = r10
            r26 = r12
            r10 = r19
            r12 = r21
            r19 = r28
            r21 = r3
            r28 = r14
            r14 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return r5
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Metrics r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.Metrics.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Metrics r2 = (com.apple.android.music.mediaapi.models.internals.Metrics) r2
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
