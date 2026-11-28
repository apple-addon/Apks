package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/SearchResultsResponse.SearchSectionResultResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class SearchResultsResponse$SearchSectionResultResponse$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse> {
    public static final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse"
            r3 = 6
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "href"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "next"
            r1.j(r0, r2)
            java.lang.String r0 = "name"
            r1.j(r0, r2)
            java.lang.String r0 = "groupId"
            r1.j(r0, r2)
            java.lang.String r0 = "data"
            r1.j(r0, r2)
            java.lang.String r0 = "idsToIndex"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.descriptor = r1
            return
    }

    private SearchResultsResponse$SearchSectionResultResponse$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r9 = this;
            bk.c[] r9 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.access$get$childSerializers$cp()
            fk.o0 r0 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r0)
            bk.c r2 = p066ck.a.b(r0)
            bk.c r3 = p066ck.a.b(r0)
            bk.c r0 = p066ck.a.b(r0)
            r4 = 4
            r5 = r9[r4]
            bk.c r5 = p066ck.a.b(r5)
            r6 = 5
            r9 = r9[r6]
            bk.c r9 = p066ck.a.b(r9)
            r7 = 6
            bk.c[] r7 = new p044bk.c[r7]
            r8 = 0
            r7[r8] = r1
            r1 = 1
            r7[r1] = r2
            r1 = 2
            r7[r1] = r3
            r1 = 3
            r7[r1] = r0
            r7[r4] = r5
            r7[r6] = r9
            return r7
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse deserialize(ek.c r14) {
            r13 = this;
            java.lang.String r13 = "decoder"
            kotlin.jvm.internal.l.g(r14, r13)
            dk.e r13 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.descriptor
            ek.a r14 = r14.e(r13)
            bk.c[] r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.access$get$childSerializers$cp()
            r1 = 1
            r2 = 0
            r3 = 0
            r5 = r2
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r3 = r1
        L1a:
            if (r3 == 0) goto L77
            int r4 = r14.v0(r13)
            switch(r4) {
                case -1: goto L75;
                case 0: goto L69;
                case 1: goto L5d;
                case 2: goto L50;
                case 3: goto L43;
                case 4: goto L36;
                case 5: goto L29;
                default: goto L23;
            }
        L23:
            bk.k r13 = new bk.k
            r13.<init>(r4)
            throw r13
        L29:
            r4 = 5
            r12 = r0[r4]
            java.lang.Object r4 = r14.z0(r13, r4, r12, r11)
            r11 = r4
            java.util.Map r11 = (java.util.Map) r11
            r5 = r5 | 32
            goto L1a
        L36:
            r4 = 4
            r12 = r0[r4]
            java.lang.Object r4 = r14.z0(r13, r4, r12, r10)
            r10 = r4
            java.util.List r10 = (java.util.List) r10
            r5 = r5 | 16
            goto L1a
        L43:
            fk.o0 r4 = fk.o0.f58340a
            r12 = 3
            java.lang.Object r4 = r14.z0(r13, r12, r4, r9)
            r9 = r4
            java.lang.String r9 = (java.lang.String) r9
            r5 = r5 | 8
            goto L1a
        L50:
            fk.o0 r4 = fk.o0.f58340a
            r12 = 2
            java.lang.Object r4 = r14.z0(r13, r12, r4, r8)
            r8 = r4
            java.lang.String r8 = (java.lang.String) r8
            r5 = r5 | 4
            goto L1a
        L5d:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r14.z0(r13, r1, r4, r7)
            r7 = r4
            java.lang.String r7 = (java.lang.String) r7
            r5 = r5 | 2
            goto L1a
        L69:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r14.z0(r13, r2, r4, r6)
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            r5 = r5 | 1
            goto L1a
        L75:
            r3 = r2
            goto L1a
        L77:
            r14.c(r13)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r4 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
            r12 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r2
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
