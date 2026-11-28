package com.apple.android.music.mediaapi.models;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import ek.b;
import fk.i0;
import fk.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import p044bk.c;
import p044bk.h;
import p088dk.e;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R-\u0010\b\u001a\u000f\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u0016\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019R'\u0010\t\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlay;", "", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "tracks", Relationship.STATION_RELATIONSHIP_KEY, "Lfk/k0;", "serializationConstructorMarker", "(I[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/AutoPlay;Lek/b;Ldk/e;)V", "write$Self", "Lbk/e;", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getTracks", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getTracks$annotations", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getStation", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getStation$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class AutoPlay {
    private static final c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MediaEntity station;
    private final MediaEntity[] tracks;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlay;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<AutoPlay> serializer() {
            return AutoPlay$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    static {
        d dVarB = G.f62970a.b(MediaEntity.class);
        MediaEntity.Companion companion = MediaEntity.INSTANCE;
        $childSerializers = new c[]{new i0(dVarB, companion.serializer()), companion.serializer()};
    }

    public AutoPlay() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(AutoPlay self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.tracks != null) {
            output.Z(serialDesc, 0, cVarArr[0], self.tracks);
        }
        if (!output.u0(serialDesc) && self.station == null) {
            return;
        }
        output.Z(serialDesc, 1, cVarArr[1], self.station);
    }

    public final MediaEntity getStation() {
        return this.station;
    }

    public final MediaEntity[] getTracks() {
        return this.tracks;
    }

    public /* synthetic */ AutoPlay(int i10, MediaEntity[] mediaEntityArr, MediaEntity mediaEntity, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.tracks = null;
        } else {
            this.tracks = mediaEntityArr;
        }
        if ((i10 & 2) == 0) {
            this.station = null;
        } else {
            this.station = mediaEntity;
        }
    }

    public static /* synthetic */ void getStation$annotations() {
    }

    public static /* synthetic */ void getTracks$annotations() {
    }
}
