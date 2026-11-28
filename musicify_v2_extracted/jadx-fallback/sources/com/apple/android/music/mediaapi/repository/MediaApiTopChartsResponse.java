package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B?\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010%\u0012\u0004\b*\u0010\u0003\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "results", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/TopChartsResult;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;)V", "getResults$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MediaApiTopChartsResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.Error[] errors;
    private com.apple.android.music.mediaapi.models.internals.Meta meta;
    private com.apple.android.music.mediaapi.models.internals.TopChartsResult results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse$$serializer r0 = com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.Error> r3 = com.apple.android.music.mediaapi.models.Error.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.mediaapi.models.Error$$serializer r3 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            r0.<init>(r2, r3)
            r2 = 3
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r1 = 2
            r2[r1] = r0
            com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse.$childSerializers = r2
            return
    }

    public MediaApiTopChartsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ MediaApiTopChartsResponse(int r2, com.apple.android.music.mediaapi.models.internals.TopChartsResult r3, com.apple.android.music.mediaapi.models.internals.Meta r4, com.apple.android.music.mediaapi.models.Error[] r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = r2 & 1
            r0 = 0
            if (r6 != 0) goto Lb
            r1.results = r0
            goto Ld
        Lb:
            r1.results = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.meta = r0
            goto L16
        L14:
            r1.meta = r4
        L16:
            r2 = r2 & 4
            if (r2 != 0) goto L1d
            r1.errors = r0
            return
        L1d:
            r1.errors = r5
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ void getErrors$annotations() {
            return
    }

    public static /* synthetic */ void getMeta$annotations() {
            return
    }

    public static /* synthetic */ void getResults$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r1 = r4.results
            if (r1 == 0) goto L15
        Ld:
            com.apple.android.music.mediaapi.models.internals.TopChartsResult$$serializer r1 = com.apple.android.music.mediaapi.models.internals.TopChartsResult$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r2 = r4.results
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r4.meta
            if (r1 == 0) goto L28
        L20:
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r4.meta
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            com.apple.android.music.mediaapi.models.Error[] r1 = r4.errors
            if (r1 == 0) goto L3b
        L33:
            r1 = 2
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.Error[] r4 = r4.errors
            r5.Z(r6, r1, r0, r4)
        L3b:
            return
    }

    public final com.apple.android.music.mediaapi.models.Error[] getErrors() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error[] r0 = r0.errors
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Meta getMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.meta
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.TopChartsResult getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r0 = r0.results
            return r0
    }

    public final void setErrors(com.apple.android.music.mediaapi.models.Error[] r1) {
            r0 = this;
            r0.errors = r1
            return
    }

    public final void setMeta(com.apple.android.music.mediaapi.models.internals.Meta r1) {
            r0 = this;
            r0.meta = r1
            return
    }

    public final void setResults(com.apple.android.music.mediaapi.models.internals.TopChartsResult r1) {
            r0 = this;
            r0.results = r1
            return
    }
}
