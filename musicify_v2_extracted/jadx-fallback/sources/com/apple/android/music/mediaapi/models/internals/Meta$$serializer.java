package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Meta.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Meta;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Meta$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.Meta> {
    public static final com.apple.android.music.mediaapi.models.internals.Meta$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.Meta$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.Meta"
            r3 = 25
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "editorialCard"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "reason"
            r1.j(r0, r2)
            java.lang.String r0 = "subtitle"
            r1.j(r0, r2)
            java.lang.String r0 = "metrics"
            r1.j(r0, r2)
            java.lang.String r0 = "views"
            r1.j(r0, r2)
            java.lang.String r0 = "inflectionPoints"
            r1.j(r0, r2)
            java.lang.String r0 = "snippets"
            r1.j(r0, r2)
            java.lang.String r0 = "formerIds"
            r1.j(r0, r2)
            java.lang.String r0 = "redeliveryId"
            r1.j(r0, r2)
            java.lang.String r0 = "account"
            r1.j(r0, r2)
            java.lang.String r0 = "contributors"
            r1.j(r0, r2)
            java.lang.String r0 = "results"
            r1.j(r0, r2)
            java.lang.String r0 = "container"
            r1.j(r0, r2)
            java.lang.String r0 = "role"
            r1.j(r0, r2)
            java.lang.String r0 = "associations"
            r1.j(r0, r2)
            java.lang.String r0 = "hasPendingCollaborators"
            r1.j(r0, r2)
            java.lang.String r0 = "latestYear"
            r1.j(r0, r2)
            java.lang.String r0 = "isEndOfYear"
            r1.j(r0, r2)
            java.lang.String r0 = "highlightReel"
            r1.j(r0, r2)
            java.lang.String r0 = "title"
            r1.j(r0, r2)
            java.lang.String r0 = "months"
            r1.j(r0, r2)
            java.lang.String r0 = "comparisonOrder"
            r1.j(r0, r2)
            java.lang.String r0 = "catalogIds"
            r1.j(r0, r2)
            java.lang.String r0 = "containers"
            r1.j(r0, r2)
            java.lang.String r0 = "count"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer.descriptor = r1
            return
    }

    private Meta$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r33 = this;
            bk.c[] r0 = com.apple.android.music.mediaapi.models.internals.Meta.access$get$childSerializers$cp()
            fk.o0 r1 = fk.o0.f58340a
            bk.c r2 = p066ck.a.b(r1)
            com.apple.android.music.mediaapi.models.internals.Reason$$serializer r3 = com.apple.android.music.mediaapi.models.internals.Reason$$serializer.INSTANCE
            bk.c r3 = p066ck.a.b(r3)
            com.apple.android.music.mediaapi.models.internals.Subtitle$$serializer r4 = com.apple.android.music.mediaapi.models.internals.Subtitle$$serializer.INSTANCE
            bk.c r4 = p066ck.a.b(r4)
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r5 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE
            bk.c r5 = p066ck.a.b(r5)
            com.apple.android.music.mediaapi.models.internals.Views$$serializer r6 = com.apple.android.music.mediaapi.models.internals.Views$$serializer.INSTANCE
            bk.c r6 = p066ck.a.b(r6)
            com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer r7 = com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer.INSTANCE
            bk.c r7 = p066ck.a.b(r7)
            r8 = 6
            r9 = r0[r8]
            bk.c r9 = p066ck.a.b(r9)
            r10 = 7
            r11 = r0[r10]
            bk.c r11 = p066ck.a.b(r11)
            bk.c r12 = p066ck.a.b(r1)
            bk.c r13 = p066ck.a.b(r1)
            com.apple.android.music.mediaapi.models.internals.Contributors$$serializer r14 = com.apple.android.music.mediaapi.models.internals.Contributors$$serializer.INSTANCE
            bk.c r14 = p066ck.a.b(r14)
            com.apple.android.music.mediaapi.models.internals.Results$$serializer r15 = com.apple.android.music.mediaapi.models.internals.Results$$serializer.INSTANCE
            bk.c r15 = p066ck.a.b(r15)
            r16 = 12
            r17 = r0[r16]
            bk.c r17 = p066ck.a.b(r17)
            bk.c r18 = p066ck.a.b(r1)
            r19 = 14
            r20 = r0[r19]
            bk.c r20 = p066ck.a.b(r20)
            fk.h r21 = fk.C4965h.f58317a
            bk.c r22 = p066ck.a.b(r21)
            fk.J r23 = fk.J.f58272a
            bk.c r24 = p066ck.a.b(r23)
            bk.c r21 = p066ck.a.b(r21)
            com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer r25 = com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.INSTANCE
            bk.c r25 = p066ck.a.b(r25)
            bk.c r1 = p066ck.a.b(r1)
            r26 = 20
            r27 = r0[r26]
            bk.c r27 = p066ck.a.b(r27)
            r28 = 21
            r29 = r0[r28]
            bk.c r29 = p066ck.a.b(r29)
            r30 = 22
            r0 = r0[r30]
            bk.c r0 = p066ck.a.b(r0)
            com.apple.android.music.mediaapi.models.internals.Containers$$serializer r31 = com.apple.android.music.mediaapi.models.internals.Containers$$serializer.INSTANCE
            bk.c r31 = p066ck.a.b(r31)
            bk.c r23 = p066ck.a.b(r23)
            r33 = r8
            r8 = 25
            bk.c[] r8 = new p044bk.c[r8]
            r32 = 0
            r8[r32] = r2
            r2 = 1
            r8[r2] = r3
            r2 = 2
            r8[r2] = r4
            r2 = 3
            r8[r2] = r5
            r2 = 4
            r8[r2] = r6
            r2 = 5
            r8[r2] = r7
            r8[r33] = r9
            r8[r10] = r11
            r2 = 8
            r8[r2] = r12
            r2 = 9
            r8[r2] = r13
            r2 = 10
            r8[r2] = r14
            r2 = 11
            r8[r2] = r15
            r8[r16] = r17
            r2 = 13
            r8[r2] = r18
            r8[r19] = r20
            r2 = 15
            r8[r2] = r22
            r2 = 16
            r8[r2] = r24
            r2 = 17
            r8[r2] = r21
            r2 = 18
            r8[r2] = r25
            r2 = 19
            r8[r2] = r1
            r8[r26] = r27
            r8[r28] = r29
            r8[r30] = r0
            r0 = 23
            r8[r0] = r31
            r0 = 24
            r8[r0] = r23
            return r8
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.Meta deserialize(ek.c r35) {
            r34 = this;
            r0 = r35
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.models.internals.Meta.access$get$childSerializers$cp()
            r5 = 0
            r16 = r2
            r2 = r5
            r3 = r2
            r6 = r3
            r7 = r6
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
            r26 = r25
            r27 = r26
            r29 = r27
            r4 = 0
            r28 = 1
        L3b:
            if (r28 == 0) goto L2e1
            r30 = r3
            int r3 = r0.v0(r1)
            switch(r3) {
                case -1: goto L2a8;
                case 0: goto L25d;
                case 1: goto L22a;
                case 2: goto L210;
                case 3: goto L1f6;
                case 4: goto L1dc;
                case 5: goto L1c2;
                case 6: goto L1a8;
                case 7: goto L192;
                case 8: goto L17b;
                case 9: goto L164;
                case 10: goto L14d;
                case 11: goto L134;
                case 12: goto L11d;
                case 13: goto L105;
                case 14: goto Lf4;
                case 15: goto Le2;
                case 16: goto Ld1;
                case 17: goto Lc1;
                case 18: goto Lb1;
                case 19: goto La1;
                case 20: goto L91;
                case 21: goto L81;
                case 22: goto L71;
                case 23: goto L61;
                case 24: goto L4c;
                default: goto L46;
            }
        L46:
            bk.k r0 = new bk.k
            r0.<init>(r3)
            throw r0
        L4c:
            fk.J r3 = fk.J.f58272a
            r31 = r2
            r2 = 24
            java.lang.Object r2 = r0.z0(r1, r2, r3, r7)
            r7 = r2
            java.lang.Integer r7 = (java.lang.Integer) r7
            r2 = 16777216(0x1000000, float:2.3509887E-38)
        L5b:
            r4 = r4 | r2
        L5c:
            r3 = r30
        L5e:
            r2 = r31
            goto L3b
        L61:
            r31 = r2
            r2 = 23
            com.apple.android.music.mediaapi.models.internals.Containers$$serializer r3 = com.apple.android.music.mediaapi.models.internals.Containers$$serializer.INSTANCE
            java.lang.Object r2 = r0.z0(r1, r2, r3, r6)
            r6 = r2
            com.apple.android.music.mediaapi.models.internals.Containers r6 = (com.apple.android.music.mediaapi.models.internals.Containers) r6
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto L5b
        L71:
            r31 = r2
            r2 = 22
            r3 = r16[r2]
            java.lang.Object r2 = r0.z0(r1, r2, r3, r5)
            r5 = r2
            java.lang.String[] r5 = (java.lang.String[]) r5
            r2 = 4194304(0x400000, float:5.877472E-39)
            goto L5b
        L81:
            r31 = r2
            r2 = 21
            r3 = r16[r2]
            java.lang.Object r2 = r0.z0(r1, r2, r3, r15)
            r15 = r2
            com.apple.android.music.mediaapi.models.internals.Comparison[] r15 = (com.apple.android.music.mediaapi.models.internals.Comparison[]) r15
            r2 = 2097152(0x200000, float:2.938736E-39)
            goto L5b
        L91:
            r31 = r2
            r2 = 20
            r3 = r16[r2]
            java.lang.Object r2 = r0.z0(r1, r2, r3, r14)
            r14 = r2
            java.lang.Integer[] r14 = (java.lang.Integer[]) r14
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L5b
        La1:
            r31 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 19
            java.lang.Object r2 = r0.z0(r1, r3, r2, r13)
            r13 = r2
            java.lang.String r13 = (java.lang.String) r13
            r2 = 524288(0x80000, float:7.34684E-40)
            goto L5b
        Lb1:
            r31 = r2
            r2 = 18
            com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer r3 = com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.INSTANCE
            java.lang.Object r2 = r0.z0(r1, r2, r3, r12)
            r12 = r2
            com.apple.android.music.mediaapi.models.internals.HighlightReel r12 = (com.apple.android.music.mediaapi.models.internals.HighlightReel) r12
            r2 = 262144(0x40000, float:3.67342E-40)
            goto L5b
        Lc1:
            r31 = r2
            fk.h r2 = fk.C4965h.f58317a
            r3 = 17
            java.lang.Object r2 = r0.z0(r1, r3, r2, r11)
            r11 = r2
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L5b
        Ld1:
            r31 = r2
            fk.J r2 = fk.J.f58272a
            r3 = 16
            java.lang.Object r2 = r0.z0(r1, r3, r2, r10)
            r10 = r2
            java.lang.Integer r10 = (java.lang.Integer) r10
            r2 = 65536(0x10000, float:9.1835E-41)
            goto L5b
        Le2:
            r31 = r2
            fk.h r2 = fk.C4965h.f58317a
            r3 = 15
            java.lang.Object r2 = r0.z0(r1, r3, r2, r9)
            r9 = r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            r2 = 32768(0x8000, float:4.5918E-41)
            goto L5b
        Lf4:
            r31 = r2
            r2 = 14
            r3 = r16[r2]
            java.lang.Object r2 = r0.z0(r1, r2, r3, r8)
            r8 = r2
            java.util.Map r8 = (java.util.Map) r8
            r4 = r4 | 16384(0x4000, float:2.2959E-41)
            goto L5c
        L105:
            r31 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 13
            r32 = r5
            r5 = r31
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            java.lang.String r2 = (java.lang.String) r2
            r4 = r4 | 8192(0x2000, float:1.148E-41)
            r3 = r30
        L119:
            r5 = r32
            goto L3b
        L11d:
            r32 = r5
            r5 = r2
            r2 = 12
            r3 = r16[r2]
            r31 = r5
            r5 = r30
            java.lang.Object r2 = r0.z0(r1, r2, r3, r5)
            r3 = r2
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            r4 = r4 | 4096(0x1000, float:5.74E-42)
        L131:
            r2 = r31
            goto L119
        L134:
            r31 = r2
            r32 = r5
            r5 = r30
            com.apple.android.music.mediaapi.models.internals.Results$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Results$$serializer.INSTANCE
            r3 = 11
            r5 = r29
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r29 = r2
            com.apple.android.music.mediaapi.models.internals.Results r29 = (com.apple.android.music.mediaapi.models.internals.Results) r29
            r4 = r4 | 2048(0x800, float:2.87E-42)
        L14a:
            r3 = r30
            goto L131
        L14d:
            r31 = r2
            r32 = r5
            r5 = r29
            com.apple.android.music.mediaapi.models.internals.Contributors$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Contributors$$serializer.INSTANCE
            r3 = 10
            r5 = r27
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r27 = r2
            com.apple.android.music.mediaapi.models.internals.Contributors r27 = (com.apple.android.music.mediaapi.models.internals.Contributors) r27
            r4 = r4 | 1024(0x400, float:1.435E-42)
            goto L14a
        L164:
            r31 = r2
            r32 = r5
            r5 = r27
            fk.o0 r2 = fk.o0.f58340a
            r3 = 9
            r5 = r26
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r26 = r2
            java.lang.String r26 = (java.lang.String) r26
            r4 = r4 | 512(0x200, float:7.17E-43)
            goto L14a
        L17b:
            r31 = r2
            r32 = r5
            r5 = r26
            fk.o0 r2 = fk.o0.f58340a
            r3 = 8
            r5 = r25
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r25 = r2
            java.lang.String r25 = (java.lang.String) r25
            r4 = r4 | 256(0x100, float:3.59E-43)
            goto L14a
        L192:
            r31 = r2
            r32 = r5
            r5 = r25
            r2 = 7
            r3 = r16[r2]
            r5 = r24
            java.lang.Object r2 = r0.z0(r1, r2, r3, r5)
            r24 = r2
            java.lang.String[] r24 = (java.lang.String[]) r24
            r4 = r4 | 128(0x80, float:1.8E-43)
            goto L14a
        L1a8:
            r31 = r2
            r32 = r5
            r5 = r24
            r2 = 6
            r3 = r16[r2]
            r24 = r4
            r4 = r23
            java.lang.Object r2 = r0.z0(r1, r2, r3, r4)
            r23 = r2
            java.util.List r23 = (java.util.List) r23
            r4 = r24 | 64
        L1bf:
            r24 = r5
            goto L14a
        L1c2:
            r31 = r2
            r32 = r5
            r5 = r24
            r24 = r4
            r4 = r23
            com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer r2 = com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer.INSTANCE
            r3 = 5
            r4 = r22
            java.lang.Object r2 = r0.z0(r1, r3, r2, r4)
            r22 = r2
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r22 = (com.apple.android.music.mediaapi.models.internals.InflectionPoints) r22
            r4 = r24 | 32
            goto L1bf
        L1dc:
            r31 = r2
            r32 = r5
            r5 = r24
            r24 = r4
            r4 = r22
            com.apple.android.music.mediaapi.models.internals.Views$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Views$$serializer.INSTANCE
            r3 = 4
            r4 = r21
            java.lang.Object r2 = r0.z0(r1, r3, r2, r4)
            r21 = r2
            com.apple.android.music.mediaapi.models.internals.Views r21 = (com.apple.android.music.mediaapi.models.internals.Views) r21
            r4 = r24 | 16
            goto L1bf
        L1f6:
            r31 = r2
            r32 = r5
            r5 = r24
            r24 = r4
            r4 = r21
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE
            r3 = 3
            r4 = r20
            java.lang.Object r2 = r0.z0(r1, r3, r2, r4)
            r20 = r2
            com.apple.android.music.mediaapi.models.internals.Metrics r20 = (com.apple.android.music.mediaapi.models.internals.Metrics) r20
            r4 = r24 | 8
            goto L1bf
        L210:
            r31 = r2
            r32 = r5
            r5 = r24
            r24 = r4
            r4 = r20
            com.apple.android.music.mediaapi.models.internals.Subtitle$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Subtitle$$serializer.INSTANCE
            r3 = 2
            r4 = r19
            java.lang.Object r2 = r0.z0(r1, r3, r2, r4)
            r19 = r2
            com.apple.android.music.mediaapi.models.internals.Subtitle r19 = (com.apple.android.music.mediaapi.models.internals.Subtitle) r19
            r4 = r24 | 4
            goto L1bf
        L22a:
            r31 = r2
            r32 = r5
            r5 = r24
            r24 = r4
            r4 = r19
            com.apple.android.music.mediaapi.models.internals.Reason$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Reason$$serializer.INSTANCE
            r3 = r23
            r23 = r9
            r9 = r18
            r18 = r28
            r28 = r14
            r14 = r3
            r3 = 1
            java.lang.Object r2 = r0.z0(r1, r3, r2, r9)
            com.apple.android.music.mediaapi.models.internals.Reason r2 = (com.apple.android.music.mediaapi.models.internals.Reason) r2
            r9 = r24 | 2
            r24 = r5
            r4 = r9
            r9 = r23
            r3 = r30
            r5 = r32
            r23 = r14
            r14 = r28
            r28 = r18
            r18 = r2
            goto L5e
        L25d:
            r3 = r23
            r23 = r9
            r9 = r18
            r18 = r28
            r28 = r14
            r14 = r3
            r31 = r2
            r32 = r5
            r5 = r24
            r3 = 1
            r24 = r4
            r4 = r19
            fk.o0 r2 = fk.o0.f58340a
            r3 = r22
            r22 = r8
            r8 = r17
            r17 = r18
            r18 = r27
            r27 = r13
            r13 = r3
            r3 = 0
            java.lang.Object r2 = r0.z0(r1, r3, r2, r8)
            java.lang.String r2 = (java.lang.String) r2
            r8 = r24 | 1
            r24 = r5
            r4 = r8
            r8 = r22
            r3 = r30
            r5 = r32
            r22 = r13
            r13 = r27
            r27 = r18
            r18 = r9
            r9 = r23
            r23 = r14
            r14 = r28
            r28 = r17
            r17 = r2
            goto L5e
        L2a8:
            r31 = r2
            r32 = r5
            r28 = r14
            r14 = r23
            r5 = r24
            r3 = 0
            r24 = r4
            r23 = r9
            r9 = r18
            r4 = r19
            r18 = r27
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            r8 = r22
            r4 = r24
            r24 = r5
            r22 = r13
            r13 = r27
            r5 = r32
            r27 = r18
            r18 = r9
            r9 = r23
            r23 = r14
            r14 = r28
            r28 = r3
            r3 = r30
            goto L3b
        L2e1:
            r31 = r2
            r30 = r3
            r32 = r5
            r28 = r14
            r14 = r23
            r5 = r24
            r24 = r4
            r23 = r9
            r9 = r18
            r4 = r19
            r18 = r27
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            r0.c(r1)
            r17 = r26
            r26 = r12
            r12 = r21
            r21 = r31
            r31 = r6
            com.apple.android.music.mediaapi.models.internals.Meta r6 = new com.apple.android.music.mediaapi.models.internals.Meta
            r33 = 0
            r16 = r25
            r19 = r29
            r25 = r11
            r29 = r15
            r11 = r20
            r20 = r30
            r30 = r32
            r15 = r5
            r32 = r7
            r7 = r24
            r24 = r10
            r10 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Meta r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.Meta.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r2 = (com.apple.android.music.mediaapi.models.internals.Meta) r2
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
