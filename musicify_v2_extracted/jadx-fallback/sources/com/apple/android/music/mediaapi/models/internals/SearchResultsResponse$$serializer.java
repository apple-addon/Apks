package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/SearchResultsResponse.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class SearchResultsResponse$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.SearchResultsResponse> {
    public static final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.SearchResultsResponse"
            r3 = 26
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "queryContext"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "top"
            r1.j(r0, r2)
            java.lang.String r0 = "artist"
            r1.j(r0, r2)
            java.lang.String r0 = "album"
            r1.j(r0, r2)
            java.lang.String r0 = "song"
            r1.j(r0, r2)
            java.lang.String r0 = "playlist"
            r1.j(r0, r2)
            java.lang.String r0 = "radio_show"
            r1.j(r0, r2)
            java.lang.String r0 = "radio_episode"
            r1.j(r0, r2)
            java.lang.String r0 = "station"
            r1.j(r0, r2)
            java.lang.String r0 = "music_video"
            r1.j(r0, r2)
            java.lang.String r0 = "category"
            r1.j(r0, r2)
            java.lang.String r0 = "curator"
            r1.j(r0, r2)
            java.lang.String r0 = "video_extra"
            r1.j(r0, r2)
            java.lang.String r0 = "record_label"
            r1.j(r0, r2)
            java.lang.String r0 = "profile"
            r1.j(r0, r2)
            java.lang.String r0 = "shared_playlist"
            r1.j(r0, r2)
            java.lang.String r0 = "shared_top"
            r1.j(r0, r2)
            java.lang.String r0 = "composer"
            r1.j(r0, r2)
            java.lang.String r0 = "genre"
            r1.j(r0, r2)
            java.lang.String r0 = "episode"
            r1.j(r0, r2)
            java.lang.String r0 = "seasons"
            r1.j(r0, r2)
            java.lang.String r0 = "tv_movies"
            r1.j(r0, r2)
            java.lang.String r0 = "library-playlists"
            r1.j(r0, r2)
            java.lang.String r0 = "library-albums"
            r1.j(r0, r2)
            java.lang.String r0 = "library-songs"
            r1.j(r0, r2)
            java.lang.String r0 = "library-artists"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer.descriptor = r1
            return
    }

    private SearchResultsResponse$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r27 = this;
            com.apple.android.music.mediaapi.models.QueryContext$$serializer r0 = com.apple.android.music.mediaapi.models.QueryContext$$serializer.INSTANCE
            bk.c r0 = p066ck.a.b(r0)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r1 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            bk.c r2 = p066ck.a.b(r1)
            bk.c r3 = p066ck.a.b(r1)
            bk.c r4 = p066ck.a.b(r1)
            bk.c r5 = p066ck.a.b(r1)
            bk.c r6 = p066ck.a.b(r1)
            bk.c r7 = p066ck.a.b(r1)
            bk.c r8 = p066ck.a.b(r1)
            bk.c r9 = p066ck.a.b(r1)
            bk.c r10 = p066ck.a.b(r1)
            bk.c r11 = p066ck.a.b(r1)
            bk.c r12 = p066ck.a.b(r1)
            bk.c r13 = p066ck.a.b(r1)
            bk.c r14 = p066ck.a.b(r1)
            bk.c r15 = p066ck.a.b(r1)
            bk.c r16 = p066ck.a.b(r1)
            bk.c r17 = p066ck.a.b(r1)
            bk.c r18 = p066ck.a.b(r1)
            bk.c r19 = p066ck.a.b(r1)
            bk.c r20 = p066ck.a.b(r1)
            bk.c r21 = p066ck.a.b(r1)
            bk.c r22 = p066ck.a.b(r1)
            bk.c r23 = p066ck.a.b(r1)
            bk.c r24 = p066ck.a.b(r1)
            bk.c r25 = p066ck.a.b(r1)
            bk.c r1 = p066ck.a.b(r1)
            r27 = r0
            r0 = 26
            bk.c[] r0 = new p044bk.c[r0]
            r26 = 0
            r0[r26] = r27
            r26 = 1
            r0[r26] = r2
            r2 = 2
            r0[r2] = r3
            r2 = 3
            r0[r2] = r4
            r2 = 4
            r0[r2] = r5
            r2 = 5
            r0[r2] = r6
            r2 = 6
            r0[r2] = r7
            r2 = 7
            r0[r2] = r8
            r2 = 8
            r0[r2] = r9
            r2 = 9
            r0[r2] = r10
            r2 = 10
            r0[r2] = r11
            r2 = 11
            r0[r2] = r12
            r2 = 12
            r0[r2] = r13
            r2 = 13
            r0[r2] = r14
            r2 = 14
            r0[r2] = r15
            r2 = 15
            r0[r2] = r16
            r2 = 16
            r0[r2] = r17
            r2 = 17
            r0[r2] = r18
            r2 = 18
            r0[r2] = r19
            r2 = 19
            r0[r2] = r20
            r2 = 20
            r0[r2] = r21
            r2 = 21
            r0[r2] = r22
            r2 = 22
            r0[r2] = r23
            r2 = 23
            r0[r2] = r24
            r2 = 24
            r0[r2] = r25
            r2 = 25
            r0[r2] = r1
            return r0
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse deserialize(ek.c r35) {
            r34 = this;
            r0 = r35
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            r4 = 0
            r2 = r4
            r5 = r2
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
            r29 = r27
            r3 = 0
            r28 = 1
        L37:
            r30 = r2
            if (r28 == 0) goto L2eb
            int r2 = r0.v0(r1)
            switch(r2) {
                case -1: goto L2ac;
                case 0: goto L26d;
                case 1: goto L239;
                case 2: goto L21f;
                case 3: goto L205;
                case 4: goto L1eb;
                case 5: goto L1d1;
                case 6: goto L1b6;
                case 7: goto L1a0;
                case 8: goto L189;
                case 9: goto L172;
                case 10: goto L15b;
                case 11: goto L144;
                case 12: goto L12b;
                case 13: goto L113;
                case 14: goto L100;
                case 15: goto Lee;
                case 16: goto Ldd;
                case 17: goto Lcc;
                case 18: goto Lbc;
                case 19: goto Lac;
                case 20: goto L9c;
                case 21: goto L8c;
                case 22: goto L7c;
                case 23: goto L6c;
                case 24: goto L5c;
                case 25: goto L48;
                default: goto L42;
            }
        L42:
            bk.k r0 = new bk.k
            r0.<init>(r2)
            throw r0
        L48:
            r2 = 25
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r3 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            java.lang.Object r2 = r0.z0(r1, r2, r3, r6)
            r6 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r6 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r6
            r2 = 33554432(0x2000000, float:9.403955E-38)
        L57:
            r3 = r31 | r2
        L59:
            r2 = r30
            goto L37
        L5c:
            r31 = r3
            r2 = 24
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r3 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            java.lang.Object r2 = r0.z0(r1, r2, r3, r5)
            r5 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r5
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            goto L57
        L6c:
            r31 = r3
            r2 = 23
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r3 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            java.lang.Object r2 = r0.z0(r1, r2, r3, r4)
            r4 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r4 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r4
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto L57
        L7c:
            r31 = r3
            r2 = 22
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r3 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            java.lang.Object r2 = r0.z0(r1, r2, r3, r15)
            r15 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r15 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r15
            r2 = 4194304(0x400000, float:5.877472E-39)
            goto L57
        L8c:
            r31 = r3
            r2 = 21
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r3 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            java.lang.Object r2 = r0.z0(r1, r2, r3, r14)
            r14 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r14 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r14
            r2 = 2097152(0x200000, float:2.938736E-39)
            goto L57
        L9c:
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r3 = 20
            java.lang.Object r2 = r0.z0(r1, r3, r2, r13)
            r13 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r13 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r13
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L57
        Lac:
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r3 = 19
            java.lang.Object r2 = r0.z0(r1, r3, r2, r12)
            r12 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r12 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r12
            r2 = 524288(0x80000, float:7.34684E-40)
            goto L57
        Lbc:
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r3 = 18
            java.lang.Object r2 = r0.z0(r1, r3, r2, r11)
            r11 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r11 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r11
            r2 = 262144(0x40000, float:3.67342E-40)
            goto L57
        Lcc:
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r3 = 17
            java.lang.Object r2 = r0.z0(r1, r3, r2, r10)
            r10 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r10 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r10
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L57
        Ldd:
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r3 = 16
            java.lang.Object r2 = r0.z0(r1, r3, r2, r9)
            r9 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
            r2 = 65536(0x10000, float:9.1835E-41)
            goto L57
        Lee:
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r3 = 15
            java.lang.Object r2 = r0.z0(r1, r3, r2, r8)
            r8 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r8 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r8
            r2 = 32768(0x8000, float:4.5918E-41)
            goto L57
        L100:
            r31 = r3
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r3 = 14
            java.lang.Object r2 = r0.z0(r1, r3, r2, r7)
            r7 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r7
            r3 = r31
            r3 = r3 | 16384(0x4000, float:2.2959E-41)
            goto L59
        L113:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r31 = r4
            r4 = 13
            r32 = r5
            r5 = r30
            java.lang.Object r2 = r0.z0(r1, r4, r2, r5)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r2
            r3 = r3 | 8192(0x2000, float:1.148E-41)
        L125:
            r4 = r31
        L127:
            r5 = r32
            goto L37
        L12b:
            r31 = r4
            r32 = r5
            r5 = r30
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 12
            r5 = r29
            java.lang.Object r2 = r0.z0(r1, r4, r2, r5)
            r29 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r29 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r29
            r3 = r3 | 4096(0x1000, float:5.74E-42)
        L141:
            r2 = r30
            goto L125
        L144:
            r31 = r4
            r32 = r5
            r5 = r29
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 11
            r5 = r27
            java.lang.Object r2 = r0.z0(r1, r4, r2, r5)
            r27 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r27 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r27
            r3 = r3 | 2048(0x800, float:2.87E-42)
            goto L141
        L15b:
            r31 = r4
            r32 = r5
            r5 = r27
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 10
            r5 = r26
            java.lang.Object r2 = r0.z0(r1, r4, r2, r5)
            r26 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r26 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r26
            r3 = r3 | 1024(0x400, float:1.435E-42)
            goto L141
        L172:
            r31 = r4
            r32 = r5
            r5 = r26
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 9
            r5 = r25
            java.lang.Object r2 = r0.z0(r1, r4, r2, r5)
            r25 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r25 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r25
            r3 = r3 | 512(0x200, float:7.17E-43)
            goto L141
        L189:
            r31 = r4
            r32 = r5
            r5 = r25
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 8
            r5 = r24
            java.lang.Object r2 = r0.z0(r1, r4, r2, r5)
            r24 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r24 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r24
            r3 = r3 | 256(0x100, float:3.59E-43)
            goto L141
        L1a0:
            r31 = r4
            r32 = r5
            r5 = r24
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 7
            r5 = r23
            java.lang.Object r2 = r0.z0(r1, r4, r2, r5)
            r23 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r23 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r23
            r3 = r3 | 128(0x80, float:1.8E-43)
            goto L141
        L1b6:
            r31 = r4
            r32 = r5
            r5 = r23
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 6
            r23 = r3
            r3 = r22
            java.lang.Object r2 = r0.z0(r1, r4, r2, r3)
            r22 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r22 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r22
            r3 = r23 | 64
        L1cd:
            r23 = r5
            goto L141
        L1d1:
            r31 = r4
            r32 = r5
            r5 = r23
            r23 = r3
            r3 = r22
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 5
            r3 = r21
            java.lang.Object r2 = r0.z0(r1, r4, r2, r3)
            r21 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r21 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r21
            r3 = r23 | 32
            goto L1cd
        L1eb:
            r31 = r4
            r32 = r5
            r5 = r23
            r23 = r3
            r3 = r21
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 4
            r3 = r20
            java.lang.Object r2 = r0.z0(r1, r4, r2, r3)
            r20 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r20 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r20
            r3 = r23 | 16
            goto L1cd
        L205:
            r31 = r4
            r32 = r5
            r5 = r23
            r23 = r3
            r3 = r20
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 3
            r3 = r19
            java.lang.Object r2 = r0.z0(r1, r4, r2, r3)
            r19 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r19 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r19
            r3 = r23 | 8
            goto L1cd
        L21f:
            r31 = r4
            r32 = r5
            r5 = r23
            r23 = r3
            r3 = r19
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r4 = 2
            r3 = r18
            java.lang.Object r2 = r0.z0(r1, r4, r2, r3)
            r18 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r18 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r18
            r3 = r23 | 4
            goto L1cd
        L239:
            r31 = r4
            r32 = r5
            r5 = r23
            r23 = r3
            r3 = r18
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r2 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            r18 = r27
            r4 = 1
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            java.lang.Object r2 = r0.z0(r1, r4, r2, r8)
            r17 = r2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r17 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r17
            r2 = r23 | 2
            r23 = r5
            r8 = r22
            r4 = r31
            r5 = r32
        L262:
            r22 = r13
            r13 = r27
            r27 = r18
            r18 = r3
            r3 = r2
            goto L59
        L26d:
            r31 = r4
            r32 = r5
            r5 = r23
            r4 = 1
            r23 = r3
            r3 = r18
            r18 = r27
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            com.apple.android.music.mediaapi.models.QueryContext$$serializer r2 = com.apple.android.music.mediaapi.models.QueryContext$$serializer.INSTANCE
            r17 = r26
            r4 = 0
            r26 = r12
            r12 = r21
            r21 = r7
            r7 = r16
            java.lang.Object r2 = r0.z0(r1, r4, r2, r7)
            r16 = r2
            com.apple.android.music.mediaapi.models.QueryContext r16 = (com.apple.android.music.mediaapi.models.QueryContext) r16
            r2 = r23 | 1
            r23 = r5
            r7 = r21
            r4 = r31
            r5 = r32
            r21 = r12
            r12 = r26
            r26 = r17
            r17 = r8
            r8 = r22
            goto L262
        L2ac:
            r31 = r4
            r32 = r5
            r5 = r23
            r4 = 0
            r23 = r3
            r3 = r18
            r18 = r27
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            r17 = r26
            r26 = r12
            r12 = r21
            r21 = r7
            r7 = r16
            r28 = r4
            r7 = r21
            r2 = r30
            r4 = r31
            r21 = r12
            r12 = r26
            r26 = r17
            r17 = r8
            r8 = r22
            r22 = r13
            r13 = r27
            r27 = r18
            r18 = r3
            r3 = r23
            r23 = r5
            goto L127
        L2eb:
            r31 = r4
            r32 = r5
            r5 = r23
            r23 = r3
            r3 = r18
            r18 = r27
            r27 = r13
            r13 = r22
            r22 = r8
            r8 = r17
            r17 = r26
            r26 = r12
            r12 = r21
            r21 = r7
            r7 = r16
            r0.c(r1)
            r28 = r14
            r14 = r5
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse
            r33 = 0
            r16 = r24
            r24 = r10
            r10 = r19
            r19 = r29
            r29 = r15
            r15 = r16
            r16 = r25
            r25 = r11
            r11 = r20
            r20 = r30
            r30 = r31
            r31 = r32
            r32 = r6
            r6 = r23
            r23 = r9
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r5
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.write$Self(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r2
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
