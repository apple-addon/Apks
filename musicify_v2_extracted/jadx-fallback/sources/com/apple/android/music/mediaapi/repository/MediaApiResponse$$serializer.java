package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/repository/MediaApiResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class MediaApiResponse$$serializer implements fk.C<com.apple.android.music.mediaapi.repository.MediaApiResponse> {
    public static final com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.repository.MediaApiResponse"
            r3 = 13
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "queryCmdStatus"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "sources"
            r1.j(r0, r2)
            java.lang.String r0 = "mergeStrategy"
            r1.j(r0, r2)
            java.lang.String r0 = "meta"
            r1.j(r0, r2)
            java.lang.String r0 = "data"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0 r3 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0
            java.lang.String r4 = "topTracks"
            java.lang.String r5 = "suggested"
            java.lang.String[] r0 = new java.lang.String[]{r0, r4, r5}
            r3.<init>(r0)
            r1.k(r3)
            java.lang.String r0 = "next"
            r1.j(r0, r2)
            java.lang.String r0 = "idsToIndex"
            r1.j(r0, r2)
            java.lang.String r0 = "errors"
            r1.j(r0, r2)
            java.lang.String r0 = "expiration"
            r1.j(r0, r2)
            java.lang.String r0 = "httpStatusCode"
            r1.j(r0, r2)
            java.lang.String r0 = "fromCache"
            r1.j(r0, r2)
            java.lang.String r0 = "results"
            r1.j(r0, r2)
            java.lang.String r0 = "attributes"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer.descriptor = r1
            return
    }

    private MediaApiResponse$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r19 = this;
            bk.c[] r0 = com.apple.android.music.mediaapi.repository.MediaApiResponse.access$get$childSerializers$cp()
            fk.J r1 = fk.J.f58272a
            bk.c r2 = p066ck.a.b(r1)
            r3 = 1
            r4 = r0[r3]
            bk.c r4 = p066ck.a.b(r4)
            r5 = 2
            r6 = r0[r5]
            bk.c r6 = p066ck.a.b(r6)
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r7 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            bk.c r7 = p066ck.a.b(r7)
            r8 = 4
            r9 = r0[r8]
            bk.c r9 = p066ck.a.b(r9)
            fk.o0 r10 = fk.o0.f58340a
            bk.c r10 = p066ck.a.b(r10)
            r11 = 6
            r12 = r0[r11]
            bk.c r12 = p066ck.a.b(r12)
            r13 = 7
            r0 = r0[r13]
            bk.c r0 = p066ck.a.b(r0)
            fk.S r14 = fk.S.f58280a
            bk.c r14 = p066ck.a.b(r14)
            bk.c r1 = p066ck.a.b(r1)
            fk.h r15 = fk.C4965h.f58317a
            bk.c r15 = p066ck.a.b(r15)
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer r16 = com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer.INSTANCE
            bk.c r16 = p066ck.a.b(r16)
            com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer r17 = com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer.INSTANCE
            bk.c r17 = p066ck.a.b(r17)
            r19 = r3
            r3 = 13
            bk.c[] r3 = new p044bk.c[r3]
            r18 = 0
            r3[r18] = r2
            r3[r19] = r4
            r3[r5] = r6
            r2 = 3
            r3[r2] = r7
            r3[r8] = r9
            r2 = 5
            r3[r2] = r10
            r3[r11] = r12
            r3[r13] = r0
            r0 = 8
            r3[r0] = r14
            r0 = 9
            r3[r0] = r1
            r0 = 10
            r3[r0] = r15
            r0 = 11
            r3[r0] = r16
            r0 = 12
            r3[r0] = r17
            return r3
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.repository.MediaApiResponse deserialize(ek.c r23) {
            r22 = this;
            r0 = r23
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            bk.c[] r2 = com.apple.android.music.mediaapi.repository.MediaApiResponse.access$get$childSerializers$cp()
            r5 = 0
            r17 = r2
            r3 = r5
            r4 = r3
            r6 = r4
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r23 = 1
            r2 = 0
            r16 = 1
        L25:
            if (r16 == 0) goto L123
            r18 = r8
            int r8 = r0.v0(r1)
            switch(r8) {
                case -1: goto L114;
                case 0: goto Lf8;
                case 1: goto Le1;
                case 2: goto Ld1;
                case 3: goto Lc1;
                case 4: goto Lb2;
                case 5: goto La3;
                case 6: goto L94;
                case 7: goto L85;
                case 8: goto L76;
                case 9: goto L67;
                case 10: goto L58;
                case 11: goto L49;
                case 12: goto L36;
                default: goto L30;
            }
        L30:
            bk.k r0 = new bk.k
            r0.<init>(r8)
            throw r0
        L36:
            com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer r8 = com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer.INSTANCE
            r19 = r9
            r9 = 12
            java.lang.Object r3 = r0.z0(r1, r9, r8, r3)
            com.apple.android.music.mediaapi.models.internals.RoomAttributes r3 = (com.apple.android.music.mediaapi.models.internals.RoomAttributes) r3
            r2 = r2 | 4096(0x1000, float:5.74E-42)
        L44:
            r8 = r18
            r9 = r19
            goto L25
        L49:
            r19 = r9
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer r8 = com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer.INSTANCE
            r9 = 11
            java.lang.Object r4 = r0.z0(r1, r9, r8, r4)
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults r4 = (com.apple.android.music.mediaapi.models.internals.ShareAssetResults) r4
            r2 = r2 | 2048(0x800, float:2.87E-42)
            goto L44
        L58:
            r19 = r9
            fk.h r8 = fk.C4965h.f58317a
            r9 = 10
            java.lang.Object r7 = r0.z0(r1, r9, r8, r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r2 = r2 | 1024(0x400, float:1.435E-42)
            goto L44
        L67:
            r19 = r9
            fk.J r8 = fk.J.f58272a
            r9 = 9
            java.lang.Object r6 = r0.z0(r1, r9, r8, r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            r2 = r2 | 512(0x200, float:7.17E-43)
            goto L44
        L76:
            r19 = r9
            fk.S r8 = fk.S.f58280a
            r9 = 8
            java.lang.Object r5 = r0.z0(r1, r9, r8, r5)
            java.lang.Long r5 = (java.lang.Long) r5
            r2 = r2 | 256(0x100, float:3.59E-43)
            goto L44
        L85:
            r19 = r9
            r8 = 7
            r9 = r17[r8]
            java.lang.Object r8 = r0.z0(r1, r8, r9, r15)
            r15 = r8
            com.apple.android.music.mediaapi.models.Error[] r15 = (com.apple.android.music.mediaapi.models.Error[]) r15
            r2 = r2 | 128(0x80, float:1.8E-43)
            goto L44
        L94:
            r19 = r9
            r8 = 6
            r9 = r17[r8]
            java.lang.Object r8 = r0.z0(r1, r8, r9, r14)
            r14 = r8
            java.util.Map r14 = (java.util.Map) r14
            r2 = r2 | 64
            goto L44
        La3:
            r19 = r9
            fk.o0 r8 = fk.o0.f58340a
            r9 = 5
            java.lang.Object r8 = r0.z0(r1, r9, r8, r13)
            r13 = r8
            java.lang.String r13 = (java.lang.String) r13
            r2 = r2 | 32
            goto L44
        Lb2:
            r19 = r9
            r8 = 4
            r9 = r17[r8]
            java.lang.Object r8 = r0.z0(r1, r8, r9, r12)
            r12 = r8
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r12
            r2 = r2 | 16
            goto L44
        Lc1:
            r19 = r9
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r8 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            r9 = 3
            java.lang.Object r8 = r0.z0(r1, r9, r8, r11)
            r11 = r8
            com.apple.android.music.mediaapi.models.internals.Meta r11 = (com.apple.android.music.mediaapi.models.internals.Meta) r11
            r2 = r2 | 8
            goto L44
        Ld1:
            r19 = r9
            r8 = 2
            r9 = r17[r8]
            java.lang.Object r8 = r0.z0(r1, r8, r9, r10)
            r10 = r8
            java.util.Set r10 = (java.util.Set) r10
            r2 = r2 | 4
            goto L44
        Le1:
            r19 = r9
            r8 = r17[r23]
            r19 = r2
            r2 = r9
            r9 = r23
            java.lang.Object r2 = r0.z0(r1, r9, r8, r2)
            java.util.Set r2 = (java.util.Set) r2
            r8 = r19 | 2
            r9 = r2
            r2 = r8
            r8 = r18
            goto L25
        Lf8:
            r19 = r2
            r2 = r9
            r9 = r23
            fk.J r8 = fk.J.f58272a
            r9 = r18
            r18 = r2
            r2 = r9
            r9 = 0
            java.lang.Object r2 = r0.z0(r1, r9, r8, r2)
            r8 = r2
            java.lang.Integer r8 = (java.lang.Integer) r8
            r2 = r19 | 1
            r9 = r18
        L110:
            r23 = 1
            goto L25
        L114:
            r19 = r2
            r2 = r18
            r18 = r9
            r9 = 0
            r8 = r2
            r16 = r9
            r9 = r18
            r2 = r19
            goto L110
        L123:
            r19 = r2
            r2 = r8
            r18 = r9
            r0.c(r1)
            r17 = r6
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r21 = 0
            r20 = r3
            r16 = r5
            r18 = r7
            r7 = r19
            r19 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r6
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.repository.MediaApiResponse.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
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
