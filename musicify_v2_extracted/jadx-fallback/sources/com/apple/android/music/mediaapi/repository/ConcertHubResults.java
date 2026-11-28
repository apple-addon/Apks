package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u0018\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\u001e\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;", "", "<init>", "()V", "", "seen0", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "containers", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Map;", "getContainers", "()Ljava/util/Map;", "setContainers", "(Ljava/util/Map;)V", "getContainers$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ConcertHubResults {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.repository.ConcertHubResults.Companion Companion = null;
    private java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> containers;
    private com.apple.android.music.mediaapi.models.internals.Meta meta;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/ConcertHubResults$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/ConcertHubResults;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.repository.ConcertHubResults> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.ConcertHubResults$$serializer r0 = com.apple.android.music.mediaapi.repository.ConcertHubResults$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.ConcertHubResults$Companion r0 = new com.apple.android.music.mediaapi.repository.ConcertHubResults$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.ConcertHubResults.Companion = r0
            fk.L r0 = new fk.L
            fk.o0 r2 = fk.o0.f58340a
            com.apple.android.music.mediaapi.models.internals.Relationship$$serializer r3 = com.apple.android.music.mediaapi.models.internals.Relationship$$serializer.INSTANCE
            r0.<init>(r2, r3)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            com.apple.android.music.mediaapi.repository.ConcertHubResults.$childSerializers = r2
            return
    }

    public ConcertHubResults() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ConcertHubResults(int r2, java.util.Map r3, com.apple.android.music.mediaapi.models.internals.Meta r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.containers = r0
            goto Ld
        Lb:
            r1.containers = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.meta = r0
            return
        L14:
            r1.meta = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.ConcertHubResults.$childSerializers
            return r0
    }

    public static /* synthetic */ void getContainers$annotations() {
            return
    }

    public static /* synthetic */ void getMeta$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.ConcertHubResults r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.ConcertHubResults.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> r1 = r3.containers
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> r2 = r3.containers
            r4.Z(r5, r1, r0, r2)
        L15:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r3.meta
            if (r0 == 0) goto L28
        L20:
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.meta
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L28:
            return
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> getContainers() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> r0 = r0.containers
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Meta getMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.meta
            return r0
    }

    public final void setContainers(java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> r1) {
            r0 = this;
            r0.containers = r1
            return
    }

    public final void setMeta(com.apple.android.music.mediaapi.models.internals.Meta r1) {
            r0 = this;
            r0.meta = r1
            return
    }
}
