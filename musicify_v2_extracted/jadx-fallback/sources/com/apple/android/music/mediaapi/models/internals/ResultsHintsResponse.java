package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/mediaapi/models/Search2Hint;", "suggestions", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getSuggestions", "()Ljava/util/List;", "setSuggestions", "(Ljava/util/List;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ResultsHintsResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse.Companion Companion = null;
    private java.util.List<com.apple.android.music.mediaapi.models.Search2Hint> suggestions;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse$Companion r0 = new com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.Search2Hint$$serializer r1 = com.apple.android.music.mediaapi.models.Search2Hint$$serializer.INSTANCE
            r0.<init>(r1)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse.$childSerializers = r1
            return
    }

    public ResultsHintsResponse() {
            r1 = this;
            r1.<init>()
            bi.x r0 = p042bi.x.f36258a
            r1.suggestions = r0
            return
    }

    public /* synthetic */ ResultsHintsResponse(int r1, java.util.List r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lc
            bi.x r1 = p042bi.x.f36258a
            r0.suggestions = r1
            return
        Lc:
            r0.suggestions = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto L13
        L9:
            java.util.List<com.apple.android.music.mediaapi.models.Search2Hint> r1 = r3.suggestions
            bi.x r2 = p042bi.x.f36258a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L1b
        L13:
            r1 = 0
            r0 = r0[r1]
            java.util.List<com.apple.android.music.mediaapi.models.Search2Hint> r3 = r3.suggestions
            r4.v(r5, r1, r0, r3)
        L1b:
            return
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.Search2Hint> getSuggestions() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.Search2Hint> r0 = r0.suggestions
            return r0
    }

    public final void setSuggestions(java.util.List<com.apple.android.music.mediaapi.models.Search2Hint> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.suggestions = r2
            return
    }
}
