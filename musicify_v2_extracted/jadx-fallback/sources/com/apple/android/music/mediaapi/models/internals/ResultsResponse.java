package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B7\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ResultsResponse;", "", "<init>", "()V", "", "seen0", "", "", "", "badgingMap", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/ResultsResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Map;", "getBadgingMap", "()Ljava/util/Map;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ResultsResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.ResultsResponse.Companion Companion = null;
    private final java.util.Map<java.lang.String, java.lang.String[]> badgingMap;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ResultsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/ResultsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.ResultsResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.ResultsResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ResultsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.ResultsResponse$Companion r0 = new com.apple.android.music.mediaapi.models.internals.ResultsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.ResultsResponse.Companion = r0
            fk.L r0 = new fk.L
            fk.o0 r1 = fk.o0.f58340a
            fk.i0 r2 = new fk.i0
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            vi.d r3 = r3.b(r4)
            r2.<init>(r3, r1)
            r0.<init>(r1, r2)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.mediaapi.models.internals.ResultsResponse.$childSerializers = r1
            return
    }

    public ResultsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ResultsResponse(int r1, java.util.Map r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.badgingMap = r1
            return
        Lb:
            r0.badgingMap = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.ResultsResponse.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.ResultsResponse r2, ek.b r3, p088dk.e r4) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.ResultsResponse.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.util.Map<java.lang.String, java.lang.String[]> r1 = r2.badgingMap
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.util.Map<java.lang.String, java.lang.String[]> r2 = r2.badgingMap
            r3.Z(r4, r1, r0, r2)
        L15:
            return
    }

    public final java.util.Map<java.lang.String, java.lang.String[]> getBadgingMap() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String[]> r0 = r0.badgingMap
            return r0
    }
}
