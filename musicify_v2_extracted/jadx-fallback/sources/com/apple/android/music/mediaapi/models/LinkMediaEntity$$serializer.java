package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/LinkMediaEntity.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/LinkMediaEntity;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/LinkMediaEntity;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/LinkMediaEntity;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class LinkMediaEntity$$serializer implements fk.C<com.apple.android.music.mediaapi.models.LinkMediaEntity> {
    public static final com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer r0 = new com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.LinkMediaEntity"
            r3 = 14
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
            java.lang.String r0 = "link"
            r2 = 0
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer.descriptor = r1
            return
    }

    private LinkMediaEntity$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r14 = this;
            fk.o0 r14 = fk.o0.f58340a
            bk.c r0 = p066ck.a.b(r14)
            bk.c r1 = p066ck.a.b(r14)
            bk.c r2 = p066ck.a.b(r14)
            bk.c r3 = p066ck.a.b(r14)
            com.apple.android.music.mediaapi.models.internals.Attributes$$serializer r4 = com.apple.android.music.mediaapi.models.internals.Attributes$$serializer.INSTANCE
            bk.c r4 = p066ck.a.b(r4)
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r5 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE
            bk.c r6 = p066ck.a.b(r5)
            bk.c r5 = p066ck.a.b(r5)
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r7 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            bk.c r7 = p066ck.a.b(r7)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer r8 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.INSTANCE
            bk.c r8 = p066ck.a.b(r8)
            fk.h r9 = fk.C4965h.f58317a
            bk.c r10 = p066ck.a.b(r9)
            bk.c r9 = p066ck.a.b(r9)
            bk.c r14 = p066ck.a.b(r14)
            fk.J r11 = fk.J.f58272a
            bk.c r11 = p066ck.a.b(r11)
            r12 = 14
            bk.c[] r12 = new p044bk.c[r12]
            r13 = 0
            r12[r13] = r0
            r0 = 1
            r12[r0] = r1
            r0 = 2
            r12[r0] = r2
            r0 = 3
            r12[r0] = r3
            r0 = 4
            r12[r0] = r4
            r0 = 5
            r12[r0] = r6
            r0 = 6
            r12[r0] = r5
            r0 = 7
            r12[r0] = r7
            r0 = 8
            r12[r0] = r8
            r0 = 9
            r12[r0] = r10
            r0 = 10
            r12[r0] = r9
            r0 = 11
            r12[r0] = r14
            r14 = 12
            r12[r14] = r11
            com.apple.android.music.mediaapi.models.Link$$serializer r14 = com.apple.android.music.mediaapi.models.Link$$serializer.INSTANCE
            r0 = 13
            r12[r0] = r14
            return r12
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.LinkMediaEntity deserialize(ek.c r23) {
            r22 = this;
            r0 = r23
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            r4 = 0
            r2 = r4
            r3 = r2
            r5 = r3
            r6 = r5
            r8 = r6
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r17 = r15
            r7 = 0
            r16 = 1
        L1f:
            if (r16 == 0) goto L13f
            r18 = r8
            int r8 = r0.v0(r1)
            switch(r8) {
                case -1: goto L127;
                case 0: goto L10a;
                case 1: goto Lf4;
                case 2: goto Ldc;
                case 3: goto Lcc;
                case 4: goto Lbc;
                case 5: goto Lad;
                case 6: goto L9e;
                case 7: goto L8f;
                case 8: goto L7f;
                case 9: goto L70;
                case 10: goto L61;
                case 11: goto L52;
                case 12: goto L43;
                case 13: goto L30;
                default: goto L2a;
            }
        L2a:
            bk.k r0 = new bk.k
            r0.<init>(r8)
            throw r0
        L30:
            com.apple.android.music.mediaapi.models.Link$$serializer r8 = com.apple.android.music.mediaapi.models.Link$$serializer.INSTANCE
            r19 = r9
            r9 = 13
            java.lang.Object r2 = r0.i0(r1, r9, r8, r2)
            com.apple.android.music.mediaapi.models.Link r2 = (com.apple.android.music.mediaapi.models.Link) r2
            r7 = r7 | 8192(0x2000, float:1.148E-41)
        L3e:
            r8 = r18
            r9 = r19
            goto L1f
        L43:
            r19 = r9
            fk.J r8 = fk.J.f58272a
            r9 = 12
            java.lang.Object r3 = r0.z0(r1, r9, r8, r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r7 = r7 | 4096(0x1000, float:5.74E-42)
            goto L3e
        L52:
            r19 = r9
            fk.o0 r8 = fk.o0.f58340a
            r9 = 11
            java.lang.Object r6 = r0.z0(r1, r9, r8, r6)
            java.lang.String r6 = (java.lang.String) r6
            r7 = r7 | 2048(0x800, float:2.87E-42)
            goto L3e
        L61:
            r19 = r9
            fk.h r8 = fk.C4965h.f58317a
            r9 = 10
            java.lang.Object r5 = r0.z0(r1, r9, r8, r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r7 = r7 | 1024(0x400, float:1.435E-42)
            goto L3e
        L70:
            r19 = r9
            fk.h r8 = fk.C4965h.f58317a
            r9 = 9
            java.lang.Object r4 = r0.z0(r1, r9, r8, r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r7 = r7 | 512(0x200, float:7.17E-43)
            goto L3e
        L7f:
            r19 = r9
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer r8 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.INSTANCE
            r9 = 8
            java.lang.Object r8 = r0.z0(r1, r9, r8, r15)
            r15 = r8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r15 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r15
            r7 = r7 | 256(0x100, float:3.59E-43)
            goto L3e
        L8f:
            r19 = r9
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r8 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            r9 = 7
            java.lang.Object r8 = r0.z0(r1, r9, r8, r14)
            r14 = r8
            com.apple.android.music.mediaapi.models.internals.Meta r14 = (com.apple.android.music.mediaapi.models.internals.Meta) r14
            r7 = r7 | 128(0x80, float:1.8E-43)
            goto L3e
        L9e:
            r19 = r9
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r8 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE
            r9 = 6
            java.lang.Object r8 = r0.z0(r1, r9, r8, r13)
            r13 = r8
            java.util.Map r13 = (java.util.Map) r13
            r7 = r7 | 64
            goto L3e
        Lad:
            r19 = r9
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r8 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE
            r9 = 5
            java.lang.Object r8 = r0.z0(r1, r9, r8, r12)
            r12 = r8
            java.util.Map r12 = (java.util.Map) r12
            r7 = r7 | 32
            goto L3e
        Lbc:
            r19 = r9
            com.apple.android.music.mediaapi.models.internals.Attributes$$serializer r8 = com.apple.android.music.mediaapi.models.internals.Attributes$$serializer.INSTANCE
            r9 = 4
            java.lang.Object r8 = r0.z0(r1, r9, r8, r11)
            r11 = r8
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = (com.apple.android.music.mediaapi.models.internals.Attributes) r11
            r7 = r7 | 16
            goto L3e
        Lcc:
            r19 = r9
            fk.o0 r8 = fk.o0.f58340a
            r9 = 3
            java.lang.Object r8 = r0.z0(r1, r9, r8, r10)
            r10 = r8
            java.lang.String r10 = (java.lang.String) r10
            r7 = r7 | 8
            goto L3e
        Ldc:
            r19 = r9
            fk.o0 r8 = fk.o0.f58340a
            r9 = 2
            r20 = r2
            r2 = r19
            java.lang.Object r2 = r0.z0(r1, r9, r8, r2)
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            r7 = r7 | 4
            r8 = r18
        Lf0:
            r2 = r20
            goto L1f
        Lf4:
            r20 = r2
            r2 = r9
            fk.o0 r8 = fk.o0.f58340a
            r19 = r2
            r2 = r18
            r9 = 1
            java.lang.Object r2 = r0.z0(r1, r9, r8, r2)
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            r7 = r7 | 2
        L107:
            r9 = r19
            goto Lf0
        L10a:
            r20 = r2
            r19 = r9
            r2 = r18
            r9 = 1
            fk.o0 r8 = fk.o0.f58340a
            r18 = r6
            r6 = r7
            r7 = r17
            r9 = 0
            java.lang.Object r7 = r0.z0(r1, r9, r8, r7)
            r17 = r7
            java.lang.String r17 = (java.lang.String) r17
            r7 = r6 | 1
            r8 = r2
            r6 = r18
            goto L107
        L127:
            r20 = r2
            r19 = r9
            r2 = r18
            r9 = 0
            r18 = r6
            r6 = r7
            r7 = r17
            r8 = r2
            r16 = r9
            r9 = r19
            r2 = r20
            r7 = r6
            r6 = r18
            goto L1f
        L13f:
            r20 = r2
            r18 = r6
            r6 = r7
            r2 = r8
            r19 = r9
            r7 = r17
            r0.c(r1)
            r17 = r5
            com.apple.android.music.mediaapi.models.LinkMediaEntity r5 = new com.apple.android.music.mediaapi.models.LinkMediaEntity
            r21 = 0
            r16 = r4
            r19 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r5
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.LinkMediaEntity r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.LinkMediaEntity r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.LinkMediaEntity$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.LinkMediaEntity.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.LinkMediaEntity r2 = (com.apple.android.music.mediaapi.models.LinkMediaEntity) r2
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
