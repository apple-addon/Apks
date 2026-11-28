package com.apple.android.music.player.mediarouter.cast;

import com.apple.android.music.mediaapi.models.MediaEntity;
import fk.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u0018B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0005¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "<init>", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class CastContainerResource {
    private MediaEntity entity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final p044bk.c<Object>[] $childSerializers = {MediaEntity.INSTANCE.serializer()};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p044bk.c<CastContainerResource> serializer() {
            return CastContainerResource$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CastContainerResource() {
        this((MediaEntity) null, 1, (C5263g) (0 == true ? 1 : 0));
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(CastContainerResource self, ek.b output, p088dk.e serialDesc) {
        p044bk.c<Object>[] cVarArr = $childSerializers;
        if (!output.u0(serialDesc) && self.entity == null) {
            return;
        }
        output.Z(serialDesc, 0, cVarArr[0], self.entity);
    }

    public final MediaEntity getEntity() {
        return this.entity;
    }

    public final void setEntity(MediaEntity mediaEntity) {
        this.entity = mediaEntity;
    }

    public /* synthetic */ CastContainerResource(int i10, MediaEntity mediaEntity, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.entity = null;
        } else {
            this.entity = mediaEntity;
        }
    }

    public CastContainerResource(MediaEntity mediaEntity) {
        this.entity = mediaEntity;
    }

    public /* synthetic */ CastContainerResource(MediaEntity mediaEntity, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : mediaEntity);
    }
}
