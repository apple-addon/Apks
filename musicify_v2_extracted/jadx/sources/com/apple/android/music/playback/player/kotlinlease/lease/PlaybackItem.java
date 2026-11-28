package com.apple.android.music.playback.player.kotlinlease.lease;

import G4.A;
import Ji.e;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C;
import fk.C4962e;
import fk.C4965h;
import fk.k0;
import fk.o0;
import gk.q;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.x;
import p044bk.c;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@q
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0002XWB\u009f\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0019J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010!J\u0010\u0010+\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,Jª\u0001\u0010-\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b/\u0010!J\u0010\u00100\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104J'\u0010=\u001a\u00020:2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0001¢\u0006\u0004\b;\u0010<R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010>\u001a\u0004\b?\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010>\u001a\u0004\b@\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010A\u0012\u0004\bC\u0010D\u001a\u0004\bB\u0010!R\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010A\u0012\u0004\bF\u0010D\u001a\u0004\bE\u0010!R\"\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010A\u0012\u0004\bH\u0010D\u001a\u0004\bG\u0010!R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010I\u0012\u0004\bJ\u0010D\u001a\u0004\b\u000b\u0010%R\"\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010A\u0012\u0004\bL\u0010D\u001a\u0004\bK\u0010!R\"\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010A\u0012\u0004\bN\u0010D\u001a\u0004\bM\u0010!R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010A\u0012\u0004\bP\u0010D\u001a\u0004\bO\u0010!R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010A\u0012\u0004\bR\u0010D\u001a\u0004\bQ\u0010!R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010A\u0012\u0004\bT\u0010D\u001a\u0004\bS\u0010!R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010U\u001a\u0004\bV\u0010,¨\u0006Y"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "", "", "", "audioTraits", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS, "hlsKeyCertUrl", "hlsKeyServerUrl", "hlsPlaylistUrl", "", "isItunesStream", "keyServerProtocolType", "keySeverProtocolType", "mpHlsKeyCertUrl", "mpHlsKeyServerUrl", "mpHlsPlaylistUrl", "", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLfk/k0;)V", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "assetForFlavor", "(Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "component10", "component11", "component12", "()J", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getAudioTraits", "getAssets", "Ljava/lang/String;", "getHlsKeyCertUrl", "getHlsKeyCertUrl$annotations", "()V", "getHlsKeyServerUrl", "getHlsKeyServerUrl$annotations", "getHlsPlaylistUrl", "getHlsPlaylistUrl$annotations", "Ljava/lang/Boolean;", "isItunesStream$annotations", "getKeyServerProtocolType", "getKeyServerProtocolType$annotations", "getKeySeverProtocolType", "getKeySeverProtocolType$annotations", "getMpHlsKeyCertUrl", "getMpHlsKeyCertUrl$annotations", "getMpHlsKeyServerUrl", "getMpHlsKeyServerUrl$annotations", "getMpHlsPlaylistUrl", "getMpHlsPlaylistUrl$annotations", "J", "getSongId", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class PlaybackItem {
    private final List<PlaybackAsset> assets;
    private final List<String> audioTraits;
    private final String hlsKeyCertUrl;
    private final String hlsKeyServerUrl;
    private final String hlsPlaylistUrl;
    private final Boolean isItunesStream;
    private final String keyServerProtocolType;
    private final String keySeverProtocolType;
    private final String mpHlsKeyCertUrl;
    private final String mpHlsKeyServerUrl;
    private final String mpHlsPlaylistUrl;
    private final long songId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {new C4962e(o0.f58340a), new C4962e(PlaybackAsset$$serializer.INSTANCE), null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<PlaybackItem> serializer() {
            return PlaybackItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public /* synthetic */ PlaybackItem(int i10, List list, List list2, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, long j10, k0 k0Var) {
        if (2048 != (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY)) {
            e.h(i10, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, PlaybackItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        int i11 = i10 & 1;
        x xVar = x.f36258a;
        if (i11 == 0) {
            this.audioTraits = xVar;
        } else {
            this.audioTraits = list;
        }
        if ((i10 & 2) == 0) {
            this.assets = xVar;
        } else {
            this.assets = list2;
        }
        if ((i10 & 4) == 0) {
            this.hlsKeyCertUrl = null;
        } else {
            this.hlsKeyCertUrl = str;
        }
        if ((i10 & 8) == 0) {
            this.hlsKeyServerUrl = null;
        } else {
            this.hlsKeyServerUrl = str2;
        }
        if ((i10 & 16) == 0) {
            this.hlsPlaylistUrl = null;
        } else {
            this.hlsPlaylistUrl = str3;
        }
        if ((i10 & 32) == 0) {
            this.isItunesStream = null;
        } else {
            this.isItunesStream = bool;
        }
        if ((i10 & 64) == 0) {
            this.keyServerProtocolType = null;
        } else {
            this.keyServerProtocolType = str4;
        }
        if ((i10 & 128) == 0) {
            this.keySeverProtocolType = null;
        } else {
            this.keySeverProtocolType = str5;
        }
        if ((i10 & 256) == 0) {
            this.mpHlsKeyCertUrl = null;
        } else {
            this.mpHlsKeyCertUrl = str6;
        }
        if ((i10 & 512) == 0) {
            this.mpHlsKeyServerUrl = null;
        } else {
            this.mpHlsKeyServerUrl = str7;
        }
        if ((i10 & 1024) == 0) {
            this.mpHlsPlaylistUrl = null;
        } else {
            this.mpHlsPlaylistUrl = str8;
        }
        this.songId = j10;
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(PlaybackItem self, ek.b output, p088dk.e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        boolean zU0 = output.u0(serialDesc);
        x xVar = x.f36258a;
        if (zU0 || !l.c(self.audioTraits, xVar)) {
            output.Z(serialDesc, 0, cVarArr[0], self.audioTraits);
        }
        if (output.u0(serialDesc) || !l.c(self.assets, xVar)) {
            output.Z(serialDesc, 1, cVarArr[1], self.assets);
        }
        if (output.u0(serialDesc) || self.hlsKeyCertUrl != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.hlsKeyCertUrl);
        }
        if (output.u0(serialDesc) || self.hlsKeyServerUrl != null) {
            output.Z(serialDesc, 3, o0.f58340a, self.hlsKeyServerUrl);
        }
        if (output.u0(serialDesc) || self.hlsPlaylistUrl != null) {
            output.Z(serialDesc, 4, o0.f58340a, self.hlsPlaylistUrl);
        }
        if (output.u0(serialDesc) || self.isItunesStream != null) {
            output.Z(serialDesc, 5, C4965h.f58317a, self.isItunesStream);
        }
        if (output.u0(serialDesc) || self.keyServerProtocolType != null) {
            output.Z(serialDesc, 6, o0.f58340a, self.keyServerProtocolType);
        }
        if (output.u0(serialDesc) || self.keySeverProtocolType != null) {
            output.Z(serialDesc, 7, o0.f58340a, self.keySeverProtocolType);
        }
        if (output.u0(serialDesc) || self.mpHlsKeyCertUrl != null) {
            output.Z(serialDesc, 8, o0.f58340a, self.mpHlsKeyCertUrl);
        }
        if (output.u0(serialDesc) || self.mpHlsKeyServerUrl != null) {
            output.Z(serialDesc, 9, o0.f58340a, self.mpHlsKeyServerUrl);
        }
        if (output.u0(serialDesc) || self.mpHlsPlaylistUrl != null) {
            output.Z(serialDesc, 10, o0.f58340a, self.mpHlsPlaylistUrl);
        }
        output.S(serialDesc, 11, self.songId);
    }

    public final PlaybackAsset assetForFlavor(String flavor) {
        l.g(flavor, "flavor");
        List<PlaybackAsset> list = this.assets;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (l.c(((PlaybackAsset) obj2).getFlavor(), flavor)) {
                obj = obj2;
                break;
            }
        }
        return (PlaybackAsset) obj;
    }

    public final List<String> component1() {
        return this.audioTraits;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMpHlsKeyServerUrl() {
        return this.mpHlsKeyServerUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMpHlsPlaylistUrl() {
        return this.mpHlsPlaylistUrl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getSongId() {
        return this.songId;
    }

    public final List<PlaybackAsset> component2() {
        return this.assets;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHlsKeyCertUrl() {
        return this.hlsKeyCertUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHlsKeyServerUrl() {
        return this.hlsKeyServerUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHlsPlaylistUrl() {
        return this.hlsPlaylistUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsItunesStream() {
        return this.isItunesStream;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getKeyServerProtocolType() {
        return this.keyServerProtocolType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getKeySeverProtocolType() {
        return this.keySeverProtocolType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMpHlsKeyCertUrl() {
        return this.mpHlsKeyCertUrl;
    }

    public final PlaybackItem copy(List<String> audioTraits, List<PlaybackAsset> assets, String hlsKeyCertUrl, String hlsKeyServerUrl, String hlsPlaylistUrl, Boolean isItunesStream, String keyServerProtocolType, String keySeverProtocolType, String mpHlsKeyCertUrl, String mpHlsKeyServerUrl, String mpHlsPlaylistUrl, long songId) {
        return new PlaybackItem(audioTraits, assets, hlsKeyCertUrl, hlsKeyServerUrl, hlsPlaylistUrl, isItunesStream, keyServerProtocolType, keySeverProtocolType, mpHlsKeyCertUrl, mpHlsKeyServerUrl, mpHlsPlaylistUrl, songId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackItem)) {
            return false;
        }
        PlaybackItem playbackItem = (PlaybackItem) other;
        return l.c(this.audioTraits, playbackItem.audioTraits) && l.c(this.assets, playbackItem.assets) && l.c(this.hlsKeyCertUrl, playbackItem.hlsKeyCertUrl) && l.c(this.hlsKeyServerUrl, playbackItem.hlsKeyServerUrl) && l.c(this.hlsPlaylistUrl, playbackItem.hlsPlaylistUrl) && l.c(this.isItunesStream, playbackItem.isItunesStream) && l.c(this.keyServerProtocolType, playbackItem.keyServerProtocolType) && l.c(this.keySeverProtocolType, playbackItem.keySeverProtocolType) && l.c(this.mpHlsKeyCertUrl, playbackItem.mpHlsKeyCertUrl) && l.c(this.mpHlsKeyServerUrl, playbackItem.mpHlsKeyServerUrl) && l.c(this.mpHlsPlaylistUrl, playbackItem.mpHlsPlaylistUrl) && this.songId == playbackItem.songId;
    }

    public final List<PlaybackAsset> getAssets() {
        return this.assets;
    }

    public final List<String> getAudioTraits() {
        return this.audioTraits;
    }

    public final String getHlsKeyCertUrl() {
        return this.hlsKeyCertUrl;
    }

    public final String getHlsKeyServerUrl() {
        return this.hlsKeyServerUrl;
    }

    public final String getHlsPlaylistUrl() {
        return this.hlsPlaylistUrl;
    }

    public final String getKeyServerProtocolType() {
        return this.keyServerProtocolType;
    }

    public final String getKeySeverProtocolType() {
        return this.keySeverProtocolType;
    }

    public final String getMpHlsKeyCertUrl() {
        return this.mpHlsKeyCertUrl;
    }

    public final String getMpHlsKeyServerUrl() {
        return this.mpHlsKeyServerUrl;
    }

    public final String getMpHlsPlaylistUrl() {
        return this.mpHlsPlaylistUrl;
    }

    public final long getSongId() {
        return this.songId;
    }

    public int hashCode() {
        List<String> list = this.audioTraits;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PlaybackAsset> list2 = this.assets;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.hlsKeyCertUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hlsKeyServerUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hlsPlaylistUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isItunesStream;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.keyServerProtocolType;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.keySeverProtocolType;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mpHlsKeyCertUrl;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mpHlsKeyServerUrl;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mpHlsPlaylistUrl;
        return Long.hashCode(this.songId) + ((iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31);
    }

    public final Boolean isItunesStream() {
        return this.isItunesStream;
    }

    public String toString() {
        List<String> list = this.audioTraits;
        List<PlaybackAsset> list2 = this.assets;
        String str = this.hlsKeyCertUrl;
        String str2 = this.hlsKeyServerUrl;
        String str3 = this.hlsPlaylistUrl;
        Boolean bool = this.isItunesStream;
        String str4 = this.keyServerProtocolType;
        String str5 = this.keySeverProtocolType;
        String str6 = this.mpHlsKeyCertUrl;
        String str7 = this.mpHlsKeyServerUrl;
        String str8 = this.mpHlsPlaylistUrl;
        long j10 = this.songId;
        StringBuilder sb2 = new StringBuilder("PlaybackItem(audioTraits=");
        sb2.append(list);
        sb2.append(", assets=");
        sb2.append(list2);
        sb2.append(", hlsKeyCertUrl=");
        A.c(sb2, str, ", hlsKeyServerUrl=", str2, ", hlsPlaylistUrl=");
        sb2.append(str3);
        sb2.append(", isItunesStream=");
        sb2.append(bool);
        sb2.append(", keyServerProtocolType=");
        A.c(sb2, str4, ", keySeverProtocolType=", str5, ", mpHlsKeyCertUrl=");
        A.c(sb2, str6, ", mpHlsKeyServerUrl=", str7, ", mpHlsPlaylistUrl=");
        sb2.append(str8);
        sb2.append(", songId=");
        sb2.append(j10);
        sb2.append(")");
        return sb2.toString();
    }

    public PlaybackItem(List<String> list, List<PlaybackAsset> list2, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, long j10) {
        this.audioTraits = list;
        this.assets = list2;
        this.hlsKeyCertUrl = str;
        this.hlsKeyServerUrl = str2;
        this.hlsPlaylistUrl = str3;
        this.isItunesStream = bool;
        this.keyServerProtocolType = str4;
        this.keySeverProtocolType = str5;
        this.mpHlsKeyCertUrl = str6;
        this.mpHlsKeyServerUrl = str7;
        this.mpHlsPlaylistUrl = str8;
        this.songId = j10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PlaybackItem(List list, List list2, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, long j10, int i10, C5263g c5263g) {
        int i11 = i10 & 1;
        x xVar = x.f36258a;
        this(i11 != 0 ? xVar : list, (i10 & 2) != 0 ? xVar : list2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? null : str8, j10);
    }

    public static /* synthetic */ void getHlsKeyCertUrl$annotations() {
    }

    public static /* synthetic */ void getHlsKeyServerUrl$annotations() {
    }

    public static /* synthetic */ void getHlsPlaylistUrl$annotations() {
    }

    public static /* synthetic */ void getKeyServerProtocolType$annotations() {
    }

    public static /* synthetic */ void getKeySeverProtocolType$annotations() {
    }

    public static /* synthetic */ void getMpHlsKeyCertUrl$annotations() {
    }

    public static /* synthetic */ void getMpHlsKeyServerUrl$annotations() {
    }

    public static /* synthetic */ void getMpHlsPlaylistUrl$annotations() {
    }

    public static /* synthetic */ void isItunesStream$annotations() {
    }
}
