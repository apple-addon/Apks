package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/QueryContext.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContext;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContext;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class QueryContext$$serializer implements fk.C<com.apple.android.music.mediaapi.models.QueryContext> {
    public static final com.apple.android.music.mediaapi.models.QueryContext$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.QueryContext$$serializer r0 = new com.apple.android.music.mediaapi.models.QueryContext$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.QueryContext$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.QueryContext"
            r3 = 20
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "id"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "type"
            r1.j(r0, r2)
            java.lang.String r0 = "href"
            r1.j(r0, r2)
            java.lang.String r0 = "next"
            r1.j(r0, r2)
            java.lang.String r0 = "attributes"
            r1.j(r0, r2)
            java.lang.String r0 = "relationships"
            r1.j(r0, r2)
            java.lang.String r0 = "views"
            r1.j(r0, r2)
            java.lang.String r0 = "meta"
            r1.j(r0, r2)
            java.lang.String r0 = "libraryAttributes"
            r1.j(r0, r2)
            java.lang.String r0 = "continuousPlayback"
            r1.j(r0, r2)
            java.lang.String r0 = "isFromLibrary"
            r1.j(r0, r2)
            java.lang.String r0 = "searchPrefix"
            r1.j(r0, r2)
            java.lang.String r0 = "associatedMonth"
            r1.j(r0, r2)
            java.lang.String r0 = "answer"
            r1.j(r0, r2)
            java.lang.String r0 = "text"
            r1.j(r0, r2)
            java.lang.String r0 = "citations"
            r1.j(r0, r2)
            java.lang.String r0 = "links"
            r1.j(r0, r2)
            java.lang.String r0 = "disclaimer"
            r1.j(r0, r2)
            java.lang.String r0 = "dataSetId"
            r1.j(r0, r2)
            java.lang.String r0 = "searchTerm"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.QueryContext$$serializer.descriptor = r1
            return
    }

    private QueryContext$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r23 = this;
            bk.c[] r0 = com.apple.android.music.mediaapi.models.QueryContext.access$get$childSerializers$cp()
            fk.o0 r1 = fk.o0.f58340a
            bk.c r2 = p066ck.a.b(r1)
            bk.c r3 = p066ck.a.b(r1)
            bk.c r4 = p066ck.a.b(r1)
            bk.c r5 = p066ck.a.b(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes$$serializer r6 = com.apple.android.music.mediaapi.models.internals.Attributes$$serializer.INSTANCE
            bk.c r6 = p066ck.a.b(r6)
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r7 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE
            bk.c r8 = p066ck.a.b(r7)
            bk.c r7 = p066ck.a.b(r7)
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r9 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            bk.c r9 = p066ck.a.b(r9)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer r10 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.INSTANCE
            bk.c r10 = p066ck.a.b(r10)
            fk.h r11 = fk.C4965h.f58317a
            bk.c r12 = p066ck.a.b(r11)
            bk.c r11 = p066ck.a.b(r11)
            bk.c r13 = p066ck.a.b(r1)
            fk.J r14 = fk.J.f58272a
            bk.c r14 = p066ck.a.b(r14)
            bk.c r15 = p066ck.a.b(r1)
            bk.c r16 = p066ck.a.b(r1)
            r17 = 15
            r18 = r0[r17]
            bk.c r18 = p066ck.a.b(r18)
            r19 = 16
            r0 = r0[r19]
            bk.c r0 = p066ck.a.b(r0)
            bk.c r20 = p066ck.a.b(r1)
            bk.c r21 = p066ck.a.b(r1)
            bk.c r1 = p066ck.a.b(r1)
            r23 = r0
            r0 = 20
            bk.c[] r0 = new p044bk.c[r0]
            r22 = 0
            r0[r22] = r2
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
            r0[r2] = r7
            r2 = 7
            r0[r2] = r9
            r2 = 8
            r0[r2] = r10
            r2 = 9
            r0[r2] = r12
            r2 = 10
            r0[r2] = r11
            r2 = 11
            r0[r2] = r13
            r2 = 12
            r0[r2] = r14
            r2 = 13
            r0[r2] = r15
            r2 = 14
            r0[r2] = r16
            r0[r17] = r18
            r0[r19] = r23
            r2 = 17
            r0[r2] = r20
            r2 = 18
            r0[r2] = r21
            r2 = 19
            r0[r2] = r1
            return r0
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.QueryContext deserialize(ek.c r30) {
            r29 = this;
            r0 = r30
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.QueryContext$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.models.QueryContext.access$get$childSerializers$cp()
            r5 = 0
            r16 = r2
            r2 = r5
            r3 = r2
            r4 = r3
            r6 = r4
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r15 = r13
            r17 = r15
            r18 = r17
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r24 = r22
            r14 = 0
            r23 = 1
        L31:
            if (r23 == 0) goto L237
            r25 = r15
            int r15 = r0.v0(r1)
            switch(r15) {
                case -1: goto L209;
                case 0: goto L1bc;
                case 1: goto L197;
                case 2: goto L181;
                case 3: goto L16b;
                case 4: goto L155;
                case 5: goto L13f;
                case 6: goto L127;
                case 7: goto L111;
                case 8: goto Lf8;
                case 9: goto Le7;
                case 10: goto Ld6;
                case 11: goto Lc6;
                case 12: goto Lb7;
                case 13: goto La8;
                case 14: goto L98;
                case 15: goto L87;
                case 16: goto L77;
                case 17: goto L67;
                case 18: goto L57;
                case 19: goto L42;
                default: goto L3c;
            }
        L3c:
            bk.k r0 = new bk.k
            r0.<init>(r15)
            throw r0
        L42:
            fk.o0 r15 = fk.o0.f58340a
            r26 = r5
            r5 = 19
            java.lang.Object r5 = r0.z0(r1, r5, r15, r13)
            r13 = r5
            java.lang.String r13 = (java.lang.String) r13
            r5 = 524288(0x80000, float:7.34684E-40)
        L51:
            r14 = r14 | r5
        L52:
            r15 = r25
        L54:
            r5 = r26
            goto L31
        L57:
            r26 = r5
            fk.o0 r5 = fk.o0.f58340a
            r15 = 18
            java.lang.Object r5 = r0.z0(r1, r15, r5, r12)
            r12 = r5
            java.lang.String r12 = (java.lang.String) r12
            r5 = 262144(0x40000, float:3.67342E-40)
            goto L51
        L67:
            r26 = r5
            fk.o0 r5 = fk.o0.f58340a
            r15 = 17
            java.lang.Object r5 = r0.z0(r1, r15, r5, r11)
            r11 = r5
            java.lang.String r11 = (java.lang.String) r11
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L51
        L77:
            r26 = r5
            r5 = 16
            r15 = r16[r5]
            java.lang.Object r5 = r0.z0(r1, r5, r15, r10)
            r10 = r5
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r10 = (com.apple.android.music.mediaapi.models.internals.QueryContextLink[]) r10
            r5 = 65536(0x10000, float:9.1835E-41)
            goto L51
        L87:
            r26 = r5
            r5 = 15
            r15 = r16[r5]
            java.lang.Object r5 = r0.z0(r1, r5, r15, r9)
            r9 = r5
            com.apple.android.music.mediaapi.models.internals.Citation[] r9 = (com.apple.android.music.mediaapi.models.internals.Citation[]) r9
            r5 = 32768(0x8000, float:4.5918E-41)
            goto L51
        L98:
            r26 = r5
            fk.o0 r5 = fk.o0.f58340a
            r15 = 14
            java.lang.Object r5 = r0.z0(r1, r15, r5, r8)
            r8 = r5
            java.lang.String r8 = (java.lang.String) r8
            r14 = r14 | 16384(0x4000, float:2.2959E-41)
            goto L52
        La8:
            r26 = r5
            fk.o0 r5 = fk.o0.f58340a
            r15 = 13
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            java.lang.String r2 = (java.lang.String) r2
            r14 = r14 | 8192(0x2000, float:1.148E-41)
            goto L52
        Lb7:
            r26 = r5
            fk.J r5 = fk.J.f58272a
            r15 = 12
            java.lang.Object r3 = r0.z0(r1, r15, r5, r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r14 = r14 | 4096(0x1000, float:5.74E-42)
            goto L52
        Lc6:
            r26 = r5
            fk.o0 r5 = fk.o0.f58340a
            r15 = 11
            java.lang.Object r4 = r0.z0(r1, r15, r5, r4)
            java.lang.String r4 = (java.lang.String) r4
            r14 = r14 | 2048(0x800, float:2.87E-42)
            goto L52
        Ld6:
            r26 = r5
            fk.h r5 = fk.C4965h.f58317a
            r15 = 10
            java.lang.Object r5 = r0.z0(r1, r15, r5, r7)
            r7 = r5
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r14 = r14 | 1024(0x400, float:1.435E-42)
            goto L52
        Le7:
            r26 = r5
            fk.h r5 = fk.C4965h.f58317a
            r15 = 9
            java.lang.Object r5 = r0.z0(r1, r15, r5, r6)
            r6 = r5
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r14 = r14 | 512(0x200, float:7.17E-43)
            goto L52
        Lf8:
            r26 = r5
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer r5 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.INSTANCE
            r15 = 8
            r27 = r2
            r2 = r26
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            r5 = r2
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r5
            r14 = r14 | 256(0x100, float:3.59E-43)
            r15 = r25
        L10d:
            r2 = r27
            goto L31
        L111:
            r27 = r2
            r2 = r5
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r5 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            r15 = 7
            r26 = r2
            r2 = r25
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            r15 = r2
            com.apple.android.music.mediaapi.models.internals.Meta r15 = (com.apple.android.music.mediaapi.models.internals.Meta) r15
            r14 = r14 | 128(0x80, float:1.8E-43)
        L124:
            r5 = r26
            goto L10d
        L127:
            r27 = r2
            r26 = r5
            r2 = r25
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r5 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE
            r15 = 6
            r2 = r24
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            r24 = r2
            java.util.Map r24 = (java.util.Map) r24
            r14 = r14 | 64
        L13c:
            r15 = r25
            goto L124
        L13f:
            r27 = r2
            r26 = r5
            r2 = r24
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r5 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE
            r15 = 5
            r2 = r22
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            r22 = r2
            java.util.Map r22 = (java.util.Map) r22
            r14 = r14 | 32
            goto L13c
        L155:
            r27 = r2
            r26 = r5
            r2 = r22
            com.apple.android.music.mediaapi.models.internals.Attributes$$serializer r5 = com.apple.android.music.mediaapi.models.internals.Attributes$$serializer.INSTANCE
            r15 = 4
            r2 = r21
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            r21 = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r21 = (com.apple.android.music.mediaapi.models.internals.Attributes) r21
            r14 = r14 | 16
            goto L13c
        L16b:
            r27 = r2
            r26 = r5
            r2 = r21
            fk.o0 r5 = fk.o0.f58340a
            r15 = 3
            r2 = r20
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            r20 = r2
            java.lang.String r20 = (java.lang.String) r20
            r14 = r14 | 8
            goto L13c
        L181:
            r27 = r2
            r26 = r5
            r2 = r20
            fk.o0 r5 = fk.o0.f58340a
            r15 = 2
            r2 = r19
            java.lang.Object r2 = r0.z0(r1, r15, r5, r2)
            r19 = r2
            java.lang.String r19 = (java.lang.String) r19
            r14 = r14 | 4
            goto L13c
        L197:
            r27 = r2
            r26 = r5
            r2 = r19
            fk.o0 r5 = fk.o0.f58340a
            r15 = r23
            r23 = r9
            r9 = r18
            r18 = r15
            r15 = 1
            java.lang.Object r5 = r0.z0(r1, r15, r5, r9)
            java.lang.String r5 = (java.lang.String) r5
            r14 = r14 | 2
            r9 = r23
            r15 = r25
            r2 = r27
            r23 = r18
            r18 = r5
            goto L54
        L1bc:
            r15 = r23
            r23 = r9
            r9 = r18
            r18 = r15
            r27 = r2
            r26 = r5
            r2 = r19
            r15 = 1
            fk.o0 r5 = fk.o0.f58340a
            r15 = r22
            r22 = r8
            r8 = r17
            r17 = r16
            r16 = r26
            r26 = r12
            r12 = r21
            r21 = r27
            r27 = r13
            r13 = r15
            r15 = 0
            java.lang.Object r5 = r0.z0(r1, r15, r5, r8)
            java.lang.String r5 = (java.lang.String) r5
            r14 = r14 | 1
            r8 = r17
            r17 = r5
            r5 = r16
            r16 = r8
            r8 = r18
            r18 = r9
            r9 = r23
            r23 = r8
            r2 = r21
            r8 = r22
            r15 = r25
            r21 = r12
            r22 = r13
            r12 = r26
        L205:
            r13 = r27
            goto L31
        L209:
            r23 = r9
            r26 = r12
            r27 = r13
            r9 = r18
            r12 = r21
            r13 = r22
            r15 = 0
            r21 = r2
            r22 = r8
            r8 = r17
            r2 = r19
            r17 = r16
            r16 = r5
            r16 = r17
            r2 = r21
            r9 = r23
            r17 = r8
            r21 = r12
            r23 = r15
            r8 = r22
            r15 = r25
            r12 = r26
            r22 = r13
            goto L205
        L237:
            r16 = r5
            r23 = r9
            r26 = r12
            r27 = r13
            r25 = r15
            r9 = r18
            r12 = r21
            r13 = r22
            r21 = r2
            r22 = r8
            r8 = r17
            r2 = r19
            r0.c(r1)
            r17 = r6
            com.apple.android.music.mediaapi.models.QueryContext r6 = new com.apple.android.music.mediaapi.models.QueryContext
            r28 = 0
            r19 = r4
            r18 = r7
            r7 = r14
            r14 = r24
            r24 = r10
            r25 = r11
            r11 = r20
            r10 = r2
            r20 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.QueryContext r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.QueryContext$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.QueryContext r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.QueryContext$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.QueryContext.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.QueryContext r2 = (com.apple.android.music.mediaapi.models.QueryContext) r2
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
