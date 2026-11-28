package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/LibraryAttributes.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class LibraryAttributes$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.LibraryAttributes> {
    public static final com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.LibraryAttributes"
            r3 = 15
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "persistentId"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "cloudId"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "universalCloudId"
            r1.j(r0, r2)
            java.lang.String r0 = "inMyLibrary"
            r1.j(r0, r2)
            java.lang.String r0 = "isDownloaded"
            r1.j(r0, r2)
            java.lang.String r0 = "fileSize"
            r1.j(r0, r2)
            java.lang.String r0 = "likeState"
            r1.j(r0, r2)
            java.lang.String r0 = "pinAction"
            r1.j(r0, r2)
            java.lang.String r0 = "fetchableArtworkToken"
            r1.j(r0, r2)
            java.lang.String r0 = "allArtworkTokens"
            r1.j(r0, r2)
            java.lang.String r0 = "artworkVariants"
            r1.j(r0, r2)
            java.lang.String r0 = "isPublic"
            r1.j(r0, r2)
            java.lang.String r0 = "isSubscribed"
            r1.j(r0, r2)
            java.lang.String r0 = "actionButtonState"
            r1.j(r0, r2)
            java.lang.String r0 = "relevanceScore"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.descriptor = r1
            return
    }

    private LibraryAttributes$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r8 = this;
            bk.c[] r8 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes.access$get$childSerializers$cp()
            fk.o0 r0 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r0)
            bk.c r2 = p066ck.a.b(r0)
            bk.c r0 = p066ck.a.b(r0)
            r3 = 9
            r8 = r8[r3]
            com.apple.android.music.model.ArtworkVariantsInfo$$serializer r4 = com.apple.android.music.model.ArtworkVariantsInfo$$serializer.INSTANCE
            bk.c r4 = p066ck.a.b(r4)
            r5 = 15
            bk.c[] r5 = new p044bk.c[r5]
            fk.S r6 = fk.S.f58280a
            r7 = 0
            r5[r7] = r6
            r7 = 1
            r5[r7] = r1
            r1 = 2
            r5[r1] = r2
            fk.h r1 = fk.C4965h.f58317a
            r2 = 3
            r5[r2] = r1
            r2 = 4
            r5[r2] = r1
            r2 = 5
            r5[r2] = r6
            fk.J r2 = fk.J.f58272a
            r6 = 6
            r5[r6] = r2
            r6 = 7
            r5[r6] = r2
            r6 = 8
            r5[r6] = r0
            r5[r3] = r8
            r8 = 10
            r5[r8] = r4
            r8 = 11
            r5[r8] = r1
            r8 = 12
            r5[r8] = r1
            r8 = 13
            r5[r8] = r2
            fk.t r8 = fk.C4976t.f58353a
            r0 = 14
            r5[r0] = r8
            return r5
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.LibraryAttributes deserialize(ek.c r32) {
            r31 = this;
            r0 = r32
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes.access$get$childSerializers$cp()
            r3 = 1
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r11 = r4
            r16 = r11
            r17 = r16
            r20 = r17
            r21 = r20
            r25 = r21
            r26 = r25
            r27 = r26
            r14 = r5
            r15 = r14
            r12 = r6
            r18 = r12
            r28 = r8
            r8 = r3
            r6 = r15
            r7 = r6
        L31:
            if (r8 == 0) goto Lda
            int r9 = r0.v0(r1)
            switch(r9) {
                case -1: goto Ld7;
                case 0: goto Lcf;
                case 1: goto Lc2;
                case 2: goto Lb4;
                case 3: goto Lab;
                case 4: goto La3;
                case 5: goto L9b;
                case 6: goto L93;
                case 7: goto L8b;
                case 8: goto L7e;
                case 9: goto L71;
                case 10: goto L64;
                case 11: goto L5b;
                case 12: goto L52;
                case 13: goto L49;
                case 14: goto L40;
                default: goto L3a;
            }
        L3a:
            bk.k r0 = new bk.k
            r0.<init>(r9)
            throw r0
        L40:
            r9 = 14
            double r28 = r0.Q(r1, r9)
            r11 = r11 | 16384(0x4000, float:2.2959E-41)
            goto L31
        L49:
            r9 = 13
            int r27 = r0.C(r1, r9)
            r11 = r11 | 8192(0x2000, float:1.148E-41)
            goto L31
        L52:
            r9 = 12
            boolean r26 = r0.K(r1, r9)
            r11 = r11 | 4096(0x1000, float:5.74E-42)
            goto L31
        L5b:
            r9 = 11
            boolean r25 = r0.K(r1, r9)
            r11 = r11 | 2048(0x800, float:2.87E-42)
            goto L31
        L64:
            com.apple.android.music.model.ArtworkVariantsInfo$$serializer r9 = com.apple.android.music.model.ArtworkVariantsInfo$$serializer.INSTANCE
            r10 = 10
            java.lang.Object r7 = r0.z0(r1, r10, r9, r7)
            com.apple.android.music.model.ArtworkVariantsInfo r7 = (com.apple.android.music.model.ArtworkVariantsInfo) r7
            r11 = r11 | 1024(0x400, float:1.435E-42)
            goto L31
        L71:
            r9 = 9
            r10 = r2[r9]
            java.lang.Object r6 = r0.i0(r1, r9, r10, r6)
            java.util.Map r6 = (java.util.Map) r6
            r11 = r11 | 512(0x200, float:7.17E-43)
            goto L31
        L7e:
            fk.o0 r9 = fk.o0.f58340a
            r10 = 8
            java.lang.Object r5 = r0.z0(r1, r10, r9, r5)
            java.lang.String r5 = (java.lang.String) r5
            r11 = r11 | 256(0x100, float:3.59E-43)
            goto L31
        L8b:
            r9 = 7
            int r21 = r0.C(r1, r9)
            r11 = r11 | 128(0x80, float:1.8E-43)
            goto L31
        L93:
            r9 = 6
            int r20 = r0.C(r1, r9)
            r11 = r11 | 64
            goto L31
        L9b:
            r9 = 5
            long r18 = r0.C0(r1, r9)
            r11 = r11 | 32
            goto L31
        La3:
            r9 = 4
            boolean r17 = r0.K(r1, r9)
            r11 = r11 | 16
            goto L31
        Lab:
            r9 = 3
            boolean r16 = r0.K(r1, r9)
            r11 = r11 | 8
            goto L31
        Lb4:
            fk.o0 r9 = fk.o0.f58340a
            r10 = 2
            java.lang.Object r9 = r0.z0(r1, r10, r9, r15)
            r15 = r9
            java.lang.String r15 = (java.lang.String) r15
            r11 = r11 | 4
            goto L31
        Lc2:
            fk.o0 r9 = fk.o0.f58340a
            java.lang.Object r9 = r0.z0(r1, r3, r9, r14)
            r14 = r9
            java.lang.String r14 = (java.lang.String) r14
            r11 = r11 | 2
            goto L31
        Lcf:
            long r12 = r0.C0(r1, r4)
            r11 = r11 | 1
            goto L31
        Ld7:
            r8 = r4
            goto L31
        Lda:
            r0.c(r1)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = new com.apple.android.music.mediaapi.models.internals.LibraryAttributes
            r30 = 0
            r22 = r5
            r23 = r6
            r24 = r7
            r10.<init>(r11, r12, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r30)
            return r10
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes.write$Self(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r2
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
