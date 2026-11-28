package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R-\u0010\b\u001a\u000f\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u0016\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019R'\u0010\t\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlay;", "", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "tracks", "station", "Lfk/k0;", "serializationConstructorMarker", "(I[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/AutoPlay;Lek/b;Ldk/e;)V", "write$Self", "Lbk/e;", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getTracks", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getTracks$annotations", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getStation", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getStation$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AutoPlay {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.AutoPlay.Companion Companion = null;
    private final com.apple.android.music.mediaapi.models.MediaEntity station;
    private final com.apple.android.music.mediaapi.models.MediaEntity[] tracks;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlay;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.AutoPlay> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.AutoPlay$$serializer r0 = com.apple.android.music.mediaapi.models.AutoPlay$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.AutoPlay$Companion r0 = new com.apple.android.music.mediaapi.models.AutoPlay$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.AutoPlay.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r2 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r2 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r3 = r2.serializer()
            r0.<init>(r1, r3)
            bk.c r1 = r2.serializer()
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.AutoPlay.$childSerializers = r2
            return
    }

    public AutoPlay() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AutoPlay(int r2, com.apple.android.music.mediaapi.models.MediaEntity[] r3, com.apple.android.music.mediaapi.models.MediaEntity r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.tracks = r0
            goto Ld
        Lb:
            r1.tracks = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.station = r0
            return
        L14:
            r1.station = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.AutoPlay.$childSerializers
            return r0
    }

    public static /* synthetic */ void getStation$annotations() {
            return
    }

    public static /* synthetic */ void getTracks$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.AutoPlay r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.AutoPlay.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.tracks
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r2 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r4.tracks
            r5.Z(r6, r1, r2, r3)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.station
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.station
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getStation() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.station
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity[] getTracks() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.tracks
            return r0
    }
}
