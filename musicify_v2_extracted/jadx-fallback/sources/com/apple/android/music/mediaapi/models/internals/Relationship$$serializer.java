package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Relationship.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Relationship$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.Relationship> {
    public static final com.apple.android.music.mediaapi.models.internals.Relationship$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.Relationship$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.Relationship$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Relationship$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.Relationship"
            r3 = 10
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "href"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "next"
            r1.j(r0, r2)
            java.lang.String r0 = "title"
            r1.j(r0, r2)
            java.lang.String r0 = "shortTitle"
            r1.j(r0, r2)
            java.lang.String r0 = "subtitle"
            r1.j(r0, r2)
            java.lang.String r0 = "data"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.Relationship$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0 r3 = new com.apple.android.music.mediaapi.models.internals.Relationship$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0
            java.lang.String r4 = "entities"
            java.lang.String[] r0 = new java.lang.String[]{r0, r4}
            r3.<init>(r0)
            r1.k(r3)
            java.lang.String r0 = "idsToIndex"
            r1.j(r0, r2)
            java.lang.String r0 = "page"
            r1.j(r0, r2)
            java.lang.String r0 = "meta"
            r1.j(r0, r2)
            java.lang.String r0 = "attributes"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.Relationship$$serializer.descriptor = r1
            return
    }

    private Relationship$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r13 = this;
            bk.c[] r13 = com.apple.android.music.mediaapi.models.internals.Relationship.access$get$childSerializers$cp()
            fk.o0 r0 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r0)
            bk.c r2 = p066ck.a.b(r0)
            bk.c r3 = p066ck.a.b(r0)
            bk.c r4 = p066ck.a.b(r0)
            bk.c r0 = p066ck.a.b(r0)
            r5 = 5
            r6 = r13[r5]
            bk.c r6 = p066ck.a.b(r6)
            r7 = 6
            r13 = r13[r7]
            bk.c r13 = p066ck.a.b(r13)
            com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer r8 = com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer.INSTANCE
            bk.c r8 = p066ck.a.b(r8)
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r9 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            bk.c r9 = p066ck.a.b(r9)
            com.apple.android.music.mediaapi.models.internals.Attributes$$serializer r10 = com.apple.android.music.mediaapi.models.internals.Attributes$$serializer.INSTANCE
            bk.c r10 = p066ck.a.b(r10)
            r11 = 10
            bk.c[] r11 = new p044bk.c[r11]
            r12 = 0
            r11[r12] = r1
            r1 = 1
            r11[r1] = r2
            r1 = 2
            r11[r1] = r3
            r1 = 3
            r11[r1] = r4
            r1 = 4
            r11[r1] = r0
            r11[r5] = r6
            r11[r7] = r13
            r13 = 7
            r11[r13] = r8
            r13 = 8
            r11[r13] = r9
            r13 = 9
            r11[r13] = r10
            return r11
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.Relationship deserialize(ek.c r20) {
            r19 = this;
            r0 = r20
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.internals.Relationship$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.models.internals.Relationship.access$get$childSerializers$cp()
            r5 = 0
            r6 = r5
            r8 = r6
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r4 = 0
            r7 = 1
        L1d:
            if (r7 == 0) goto Lcc
            int r3 = r0.v0(r1)
            switch(r3) {
                case -1: goto Lc8;
                case 0: goto Lb7;
                case 1: goto La8;
                case 2: goto L99;
                case 3: goto L8a;
                case 4: goto L7b;
                case 5: goto L6c;
                case 6: goto L5d;
                case 7: goto L4e;
                case 8: goto L3e;
                case 9: goto L2c;
                default: goto L26;
            }
        L26:
            bk.k r0 = new bk.k
            r0.<init>(r3)
            throw r0
        L2c:
            com.apple.android.music.mediaapi.models.internals.Attributes$$serializer r3 = com.apple.android.music.mediaapi.models.internals.Attributes$$serializer.INSTANCE
            r16 = r2
            r2 = 9
            java.lang.Object r2 = r0.z0(r1, r2, r3, r6)
            r6 = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = (com.apple.android.music.mediaapi.models.internals.Attributes) r6
            r4 = r4 | 512(0x200, float:7.17E-43)
        L3b:
            r2 = r16
            goto L1d
        L3e:
            r16 = r2
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            r3 = 8
            java.lang.Object r2 = r0.z0(r1, r3, r2, r5)
            r5 = r2
            com.apple.android.music.mediaapi.models.internals.Meta r5 = (com.apple.android.music.mediaapi.models.internals.Meta) r5
            r4 = r4 | 256(0x100, float:3.59E-43)
            goto L3b
        L4e:
            r16 = r2
            com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer r2 = com.apple.android.music.mediaapi.repository.MediaApiPage$$serializer.INSTANCE
            r3 = 7
            java.lang.Object r2 = r0.z0(r1, r3, r2, r15)
            r15 = r2
            com.apple.android.music.mediaapi.repository.MediaApiPage r15 = (com.apple.android.music.mediaapi.repository.MediaApiPage) r15
            r4 = r4 | 128(0x80, float:1.8E-43)
            goto L3b
        L5d:
            r16 = r2
            r2 = 6
            r3 = r16[r2]
            java.lang.Object r2 = r0.z0(r1, r2, r3, r14)
            r14 = r2
            java.util.Map r14 = (java.util.Map) r14
            r4 = r4 | 64
            goto L3b
        L6c:
            r16 = r2
            r2 = 5
            r3 = r16[r2]
            java.lang.Object r2 = r0.z0(r1, r2, r3, r13)
            r13 = r2
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r13
            r4 = r4 | 32
            goto L3b
        L7b:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 4
            java.lang.Object r2 = r0.z0(r1, r3, r2, r12)
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            r4 = r4 | 16
            goto L3b
        L8a:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 3
            java.lang.Object r2 = r0.z0(r1, r3, r2, r11)
            r11 = r2
            java.lang.String r11 = (java.lang.String) r11
            r4 = r4 | 8
            goto L3b
        L99:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 2
            java.lang.Object r2 = r0.z0(r1, r3, r2, r10)
            r10 = r2
            java.lang.String r10 = (java.lang.String) r10
            r4 = r4 | 4
            goto L3b
        La8:
            r16 = r2
            fk.o0 r2 = fk.o0.f58340a
            r3 = 1
            java.lang.Object r2 = r0.z0(r1, r3, r2, r9)
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            r4 = r4 | 2
            goto L3b
        Lb7:
            r16 = r2
            r3 = 1
            fk.o0 r2 = fk.o0.f58340a
            r3 = 0
            java.lang.Object r2 = r0.z0(r1, r3, r2, r8)
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            r4 = r4 | 1
            goto L3b
        Lc8:
            r3 = 0
            r7 = r3
            goto L1d
        Lcc:
            r0.c(r1)
            r17 = r6
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = new com.apple.android.music.mediaapi.models.internals.Relationship
            r18 = 0
            r7 = r4
            r16 = r5
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Relationship$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Relationship r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Relationship$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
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
