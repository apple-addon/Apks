package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0018\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u001f\u0012\u0004\b$\u0010\u001e\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010%\u0012\u0004\b*\u0010\u001e\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "containerResource", "", "deviceId", "<init>", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getEntity$annotations", "()V", "Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "getContainerResource", "()Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "setContainerResource", "(Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;)V", "getContainerResource$annotations", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getDeviceId$annotations", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class CastMediaQueueResource {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final int $stable = 0;
    public static final com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource.Companion Companion = null;
    private com.apple.android.music.player.mediarouter.cast.CastContainerResource containerResource;
    private java.lang.String deviceId;
    private com.apple.android.music.mediaapi.models.MediaEntity entity;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource> serializer() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource$$serializer r0 = com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource$Companion r0 = new com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource.Companion = r0
            r0 = 8
            com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource.$stable = r0
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r0 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r0 = r0.serializer()
            r2 = 3
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            r0 = 2
            r2[r0] = r1
            com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource.$childSerializers = r2
            return
    }

    public CastMediaQueueResource() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ CastMediaQueueResource(int r2, com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.music.player.mediarouter.cast.CastContainerResource r4, java.lang.String r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = r2 & 1
            r0 = 0
            if (r6 != 0) goto Lb
            r1.entity = r0
            goto Ld
        Lb:
            r1.entity = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.containerResource = r0
            goto L16
        L14:
            r1.containerResource = r4
        L16:
            r2 = r2 & 4
            if (r2 != 0) goto L1d
            r1.deviceId = r0
            return
        L1d:
            r1.deviceId = r5
            return
    }

    public CastMediaQueueResource(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.player.mediarouter.cast.CastContainerResource r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.entity = r1
            r0.containerResource = r2
            r0.deviceId = r3
            return
    }

    public /* synthetic */ CastMediaQueueResource(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.player.mediarouter.cast.CastContainerResource r3, java.lang.String r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource.$childSerializers
            return r0
    }

    public static /* synthetic */ void getContainerResource$annotations() {
            return
    }

    public static /* synthetic */ void getDeviceId$annotations() {
            return
    }

    public static /* synthetic */ void getEntity$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.entity
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.entity
            r4.Z(r5, r1, r0, r2)
        L15:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.player.mediarouter.cast.CastContainerResource r0 = r3.containerResource
            if (r0 == 0) goto L28
        L20:
            com.apple.android.music.player.mediarouter.cast.CastContainerResource$$serializer r0 = com.apple.android.music.player.mediarouter.cast.CastContainerResource$$serializer.INSTANCE
            com.apple.android.music.player.mediarouter.cast.CastContainerResource r1 = r3.containerResource
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L28:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r0 = r3.deviceId
            if (r0 == 0) goto L3b
        L33:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.deviceId
            r1 = 2
            r4.Z(r5, r1, r0, r3)
        L3b:
            return
    }

    public final com.apple.android.music.player.mediarouter.cast.CastContainerResource getContainerResource() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastContainerResource r0 = r0.containerResource
            return r0
    }

    public final java.lang.String getDeviceId() {
            r0 = this;
            java.lang.String r0 = r0.deviceId
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getEntity() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.entity
            return r0
    }

    public final void setContainerResource(com.apple.android.music.player.mediarouter.cast.CastContainerResource r1) {
            r0 = this;
            r0.containerResource = r1
            return
    }

    public final void setDeviceId(java.lang.String r1) {
            r0 = this;
            r0.deviceId = r1
            return
    }

    public final void setEntity(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.entity = r1
            return
    }
}
