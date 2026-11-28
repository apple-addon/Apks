package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "results", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;)V", "Lcom/apple/android/music/mediaapi/models/Error;", "getError", "()Lcom/apple/android/music/mediaapi/models/Error;", "setError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MediaApiSearchHintsResponse {
    public static final com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.Error error;
    private com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse$$serializer r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse.Companion = r0
            return
    }

    public MediaApiSearchHintsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ MediaApiSearchHintsResponse(int r2, com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r3, com.apple.android.music.mediaapi.models.Error r4, fk.k0 r5) {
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
            r1.error = r0
            return
        L14:
            r1.error = r4
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r0 = r3.results
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r1 = r3.results
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            com.apple.android.music.mediaapi.models.Error r0 = r3.error
            if (r0 == 0) goto L26
        L1e:
            com.apple.android.music.mediaapi.models.Error$$serializer r0 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.Error r3 = r3.error
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final com.apple.android.music.mediaapi.models.Error getError() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error r0 = r0.error
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r0 = r0.results
            return r0
    }

    public final void setError(com.apple.android.music.mediaapi.models.Error r1) {
            r0 = this;
            r0.error = r1
            return
    }

    public final void setResults(com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r1) {
            r0 = this;
            r0.results = r1
            return
    }
}
