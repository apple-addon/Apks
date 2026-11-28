package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u0018B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0005¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "<init>", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class CastContainerResource {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final int $stable = 0;
    public static final com.apple.android.music.player.mediarouter.cast.CastContainerResource.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.MediaEntity entity;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.player.mediarouter.cast.CastContainerResource> serializer() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastContainerResource$$serializer r0 = com.apple.android.music.player.mediarouter.cast.CastContainerResource$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.player.mediarouter.cast.CastContainerResource$Companion r0 = new com.apple.android.music.player.mediarouter.cast.CastContainerResource$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.player.mediarouter.cast.CastContainerResource.Companion = r0
            r0 = 8
            com.apple.android.music.player.mediarouter.cast.CastContainerResource.$stable = r0
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r0 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r0 = r0.serializer()
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.player.mediarouter.cast.CastContainerResource.$childSerializers = r1
            return
    }

    public CastContainerResource() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public /* synthetic */ CastContainerResource(int r1, com.apple.android.music.mediaapi.models.MediaEntity r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.entity = r1
            return
        Lb:
            r0.entity = r2
            return
    }

    public CastContainerResource(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.<init>()
            r0.entity = r1
            return
    }

    public /* synthetic */ CastContainerResource(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.player.mediarouter.cast.CastContainerResource.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.player.mediarouter.cast.CastContainerResource r2, ek.b r3, p088dk.e r4) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.player.mediarouter.cast.CastContainerResource.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.entity
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.entity
            r3.Z(r4, r1, r0, r2)
        L15:
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getEntity() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.entity
            return r0
    }

    public final void setEntity(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.entity = r1
            return
    }
}
