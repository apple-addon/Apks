package com.apple.android.music.mediaapi.models.internals;

import ek.b;
import fk.i0;
import fk.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p044bk.c;
import p044bk.h;
import p088dk.e;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 /2\u00020\u0001:\u00020/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B{\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0002\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018R0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR0\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001a\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u001a\u0012\u0004\b%\u0010\u0003\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR0\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\u001a\u0012\u0004\b(\u0010\u0003\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u001a\u0012\u0004\b+\u0010\u0003\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR0\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u001a\u0012\u0004\b.\u0010\u0003\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u001e¨\u00061"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;", "songs", "playlists", Relationship.ALBUMS_RELATIONSHIP_KEY, "musicVideos", "cityCharts", "dailyGlobalTopCharts", "Lfk/k0;", "serializationConstructorMarker", "(I[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;Lek/b;Ldk/e;)V", "write$Self", "[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;", "getSongs", "()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;", "setSongs", "([Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V", "getSongs$annotations", "getPlaylists", "setPlaylists", "getPlaylists$annotations", "getAlbums", "setAlbums", "getAlbums$annotations", "getMusicVideos", "setMusicVideos", "getMusicVideos$annotations", "getCityCharts", "setCityCharts", "getCityCharts$annotations", "getDailyGlobalTopCharts", "setDailyGlobalTopCharts", "getDailyGlobalTopCharts$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class TopChartsResult {
    private static final c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TopChartsEntity[] albums;
    private TopChartsEntity[] cityCharts;
    private TopChartsEntity[] dailyGlobalTopCharts;
    private TopChartsEntity[] musicVideos;
    private TopChartsEntity[] playlists;
    private TopChartsEntity[] songs;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<TopChartsResult> serializer() {
            return TopChartsResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    static {
        H h3 = G.f62970a;
        d dVarB = h3.b(TopChartsEntity.class);
        TopChartsEntity$$serializer topChartsEntity$$serializer = TopChartsEntity$$serializer.INSTANCE;
        $childSerializers = new c[]{new i0(dVarB, topChartsEntity$$serializer), new i0(h3.b(TopChartsEntity.class), topChartsEntity$$serializer), new i0(h3.b(TopChartsEntity.class), topChartsEntity$$serializer), new i0(h3.b(TopChartsEntity.class), topChartsEntity$$serializer), new i0(h3.b(TopChartsEntity.class), topChartsEntity$$serializer), new i0(h3.b(TopChartsEntity.class), topChartsEntity$$serializer)};
    }

    public TopChartsResult() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(TopChartsResult self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.songs != null) {
            output.Z(serialDesc, 0, cVarArr[0], self.songs);
        }
        if (output.u0(serialDesc) || self.playlists != null) {
            output.Z(serialDesc, 1, cVarArr[1], self.playlists);
        }
        if (output.u0(serialDesc) || self.albums != null) {
            output.Z(serialDesc, 2, cVarArr[2], self.albums);
        }
        if (output.u0(serialDesc) || self.musicVideos != null) {
            output.Z(serialDesc, 3, cVarArr[3], self.musicVideos);
        }
        if (output.u0(serialDesc) || self.cityCharts != null) {
            output.Z(serialDesc, 4, cVarArr[4], self.cityCharts);
        }
        if (!output.u0(serialDesc) && self.dailyGlobalTopCharts == null) {
            return;
        }
        output.Z(serialDesc, 5, cVarArr[5], self.dailyGlobalTopCharts);
    }

    public final TopChartsEntity[] getAlbums() {
        return this.albums;
    }

    public final TopChartsEntity[] getCityCharts() {
        return this.cityCharts;
    }

    public final TopChartsEntity[] getDailyGlobalTopCharts() {
        return this.dailyGlobalTopCharts;
    }

    public final TopChartsEntity[] getMusicVideos() {
        return this.musicVideos;
    }

    public final TopChartsEntity[] getPlaylists() {
        return this.playlists;
    }

    public final TopChartsEntity[] getSongs() {
        return this.songs;
    }

    public final void setAlbums(TopChartsEntity[] topChartsEntityArr) {
        this.albums = topChartsEntityArr;
    }

    public final void setCityCharts(TopChartsEntity[] topChartsEntityArr) {
        this.cityCharts = topChartsEntityArr;
    }

    public final void setDailyGlobalTopCharts(TopChartsEntity[] topChartsEntityArr) {
        this.dailyGlobalTopCharts = topChartsEntityArr;
    }

    public final void setMusicVideos(TopChartsEntity[] topChartsEntityArr) {
        this.musicVideos = topChartsEntityArr;
    }

    public final void setPlaylists(TopChartsEntity[] topChartsEntityArr) {
        this.playlists = topChartsEntityArr;
    }

    public final void setSongs(TopChartsEntity[] topChartsEntityArr) {
        this.songs = topChartsEntityArr;
    }

    public /* synthetic */ TopChartsResult(int i10, TopChartsEntity[] topChartsEntityArr, TopChartsEntity[] topChartsEntityArr2, TopChartsEntity[] topChartsEntityArr3, TopChartsEntity[] topChartsEntityArr4, TopChartsEntity[] topChartsEntityArr5, TopChartsEntity[] topChartsEntityArr6, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.songs = null;
        } else {
            this.songs = topChartsEntityArr;
        }
        if ((i10 & 2) == 0) {
            this.playlists = null;
        } else {
            this.playlists = topChartsEntityArr2;
        }
        if ((i10 & 4) == 0) {
            this.albums = null;
        } else {
            this.albums = topChartsEntityArr3;
        }
        if ((i10 & 8) == 0) {
            this.musicVideos = null;
        } else {
            this.musicVideos = topChartsEntityArr4;
        }
        if ((i10 & 16) == 0) {
            this.cityCharts = null;
        } else {
            this.cityCharts = topChartsEntityArr5;
        }
        if ((i10 & 32) == 0) {
            this.dailyGlobalTopCharts = null;
        } else {
            this.dailyGlobalTopCharts = topChartsEntityArr6;
        }
    }

    public static /* synthetic */ void getAlbums$annotations() {
    }

    public static /* synthetic */ void getCityCharts$annotations() {
    }

    public static /* synthetic */ void getDailyGlobalTopCharts$annotations() {
    }

    public static /* synthetic */ void getMusicVideos$annotations() {
    }

    public static /* synthetic */ void getPlaylists$annotations() {
    }

    public static /* synthetic */ void getSongs$annotations() {
    }
}
