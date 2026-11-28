package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0017\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;", "results", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/repository/ConcertHubResults;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;", "getResults", "()Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;", "setResults", "(Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;)V", "getResults$annotations", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MediaApiConcertHubResultsResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.Error[] errors;
    private com.apple.android.music.mediaapi.repository.ConcertHubResults results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiConcertHubResultsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse$$serializer r0 = com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.Error> r3 = com.apple.android.music.mediaapi.models.Error.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.mediaapi.models.Error$$serializer r3 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            r0.<init>(r2, r3)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse.$childSerializers = r2
            return
    }

    public MediaApiConcertHubResultsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ MediaApiConcertHubResultsResponse(int r2, com.apple.android.music.mediaapi.repository.ConcertHubResults r3, com.apple.android.music.mediaapi.models.Error[] r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.results = r0
            goto Ld
        Lb:
            r1.results = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.errors = r0
            return
        L14:
            r1.errors = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ void getErrors$annotations() {
            return
    }

    public static /* synthetic */ void getResults$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.repository.ConcertHubResults r1 = r4.results
            if (r1 == 0) goto L15
        Ld:
            com.apple.android.music.mediaapi.repository.ConcertHubResults$$serializer r1 = com.apple.android.music.mediaapi.repository.ConcertHubResults$$serializer.INSTANCE
            com.apple.android.music.mediaapi.repository.ConcertHubResults r2 = r4.results
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.Error[] r1 = r4.errors
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.Error[] r4 = r4.errors
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final com.apple.android.music.mediaapi.models.Error[] getErrors() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error[] r0 = r0.errors
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.ConcertHubResults getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.ConcertHubResults r0 = r0.results
            return r0
    }

    public final void setErrors(com.apple.android.music.mediaapi.models.Error[] r1) {
            r0 = this;
            r0.errors = r1
            return
    }

    public final void setResults(com.apple.android.music.mediaapi.repository.ConcertHubResults r1) {
            r0 = this;
            r0.results = r1
            return
    }
}
