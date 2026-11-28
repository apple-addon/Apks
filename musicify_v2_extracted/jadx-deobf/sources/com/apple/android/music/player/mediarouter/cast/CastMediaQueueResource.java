package com.apple.android.music.player.mediarouter.cast;

import com.apple.android.music.mediaapi.models.MediaEntity;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0018\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u001f\u0012\u0004\b$\u0010\u001e\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010%\u0012\u0004\b*\u0010\u001e\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "containerResource", "", "deviceId", "<init>", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getEntity$annotations", "()V", "Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "getContainerResource", "()Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "setContainerResource", "(Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;)V", "getContainerResource$annotations", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "getDeviceId$annotations", "Companion", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class CastMediaQueueResource {
    private CastContainerResource containerResource;
    private String deviceId;
    private MediaEntity entity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC10091c<Object>[] $childSerializers = {MediaEntity.INSTANCE.serializer(), null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/player/mediarouter/cast/CastMediaQueueResource;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<CastMediaQueueResource> serializer() {
            return CastMediaQueueResource$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public CastMediaQueueResource() {
        this((MediaEntity) null, (CastContainerResource) null, (String) null, 7, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(CastMediaQueueResource self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.entity != null) {
            output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.entity);
        }
        if (output.mo24452u0(serialDesc) || self.containerResource != null) {
            output.mo3434Z(serialDesc, 1, CastContainerResource$$serializer.INSTANCE, self.containerResource);
        }
        if (!output.mo24452u0(serialDesc) && self.deviceId == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.deviceId);
    }

    public final CastContainerResource getContainerResource() {
        return this.containerResource;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final MediaEntity getEntity() {
        return this.entity;
    }

    public final void setContainerResource(CastContainerResource castContainerResource) {
        this.containerResource = castContainerResource;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }

    public final void setEntity(MediaEntity mediaEntity) {
        this.entity = mediaEntity;
    }

    public /* synthetic */ CastMediaQueueResource(int i10, MediaEntity mediaEntity, CastContainerResource castContainerResource, String str, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.entity = null;
        } else {
            this.entity = mediaEntity;
        }
        if ((i10 & 2) == 0) {
            this.containerResource = null;
        } else {
            this.containerResource = castContainerResource;
        }
        if ((i10 & 4) == 0) {
            this.deviceId = null;
        } else {
            this.deviceId = str;
        }
    }

    public CastMediaQueueResource(MediaEntity mediaEntity, CastContainerResource castContainerResource, String str) {
        this.entity = mediaEntity;
        this.containerResource = castContainerResource;
        this.deviceId = str;
    }

    public /* synthetic */ CastMediaQueueResource(MediaEntity mediaEntity, CastContainerResource castContainerResource, String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : mediaEntity, (i10 & 2) != 0 ? null : castContainerResource, (i10 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ void getContainerResource$annotations() {
    }

    public static /* synthetic */ void getDeviceId$annotations() {
    }

    public static /* synthetic */ void getEntity$annotations() {
    }
}
