package com.apple.android.music.playback.configuration;

import Aa.h;
import D1.v;
import F.C1093a;
import F9.j;
import H.C1151a;
import J3.F;
import Nj.C1699g;
import Nj.C1709l;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.Y;
import S8.f;
import android.content.Context;
import com.apple.android.music.library3.W;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.AccountFlags;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p042bi.x;
import p042bi.y;
import p080dc.c;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p243lb.b;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 O2\u00020\u0001:\u0002OPB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\f\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062 \u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u0010J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u0017J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010\u0017J\u000f\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010\u0010J\u000f\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010\u0010J\u000f\u0010,\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010\u0010J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010\u0010J\u0010\u00101\u001a\u00020\nH\u0096@¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020!2\u0006\u00103\u001a\u00020!H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010<\u001a\u0004\bA\u0010>\"\u0004\bB\u0010@R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010<\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R\"\u0010E\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010<\u001a\u0004\bF\u0010>\"\u0004\bG\u0010@R\u001c\u0010I\u001a\n H*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010<R\u0014\u0010J\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "mediaPlaybackPreferences", "<init>", "(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)V", "", "certificateUrl", "licenseServerUrl", "Lkotlin/Function3;", "", "callback", "populateHlsAssetUrls", "(Ljava/lang/String;Ljava/lang/String;Loi/q;)V", "", "isEnhancedAudioEnabled", "()Z", "Lkotlin/Function1;", "refreshAccountFlags", "(Loi/l;)V", "getAutoplayAccountFlag", "enabled", "updateAutoPlayAccountFlags", "(Z)V", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "mediaItem", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfo", "Ljava/io/IOException;", "shouldAssetRequestCompletionContinue", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;", "isFHPersistentKeySupported", "hasValidFairplaySubscriptionStatus", "", "fairplaySubscriptionStatus", "()I", "deviceHasOfflineSlot", "isThirdPartyAccountValid", "isMUTValid", "setThirdPartyMUTValidity", "isSubscriptionValid", "setThirdPartySubscriptionValidity", "isHlsConfigurationValid", "areMusicVideosAllowed", "isAutomotive", "cellularDataEnabled", "setCellularDataEnabled", "isConfigurationReady", "shouldAcquireLeaseFromLicense", "awaitConfigurationReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaItemType", "contentTypeFromMediaItemType", "(I)I", "", "Ldc/b;", "getBagDownloadConstraints", "()Ljava/util/Map;", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "userStoreFront", "Ljava/lang/String;", "getUserStoreFront", "()Ljava/lang/String;", "setUserStoreFront", "(Ljava/lang/String;)V", "getCertificateUrl", "setCertificateUrl", "getLicenseServerUrl", "setLicenseServerUrl", "sharedLicenseKeyUri", "getSharedLicenseKeyUri", "setSharedLicenseKeyUri", "kotlin.jvm.PlatformType", "TAG", "DEFAULT_AUTOPLAY_FLAG", "Z", "LNj/G;", "coroutineScope", "LNj/G;", "Companion", "MobileNetworkConstraint", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackStoreConfigurationImpl implements PlaybackStoreConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static PlaybackStoreConfiguration playbackStoreConfiguration;
    private final boolean DEFAULT_AUTOPLAY_FLAG;
    private final String TAG;
    private String certificateUrl;
    private G coroutineScope;
    private String licenseServerUrl;
    private final MediaPlaybackPreferences mediaPlaybackPreferences;
    private String sharedLicenseKeyUri;
    private String userStoreFront;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;", "", "<init>", "()V", "playbackStoreConfiguration", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "getInstance", "with", "mediaPlaybackPreferences", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final PlaybackStoreConfiguration getInstance() {
            PlaybackStoreConfiguration playbackStoreConfiguration = PlaybackStoreConfigurationImpl.playbackStoreConfiguration;
            return playbackStoreConfiguration == null ? with(null) : playbackStoreConfiguration;
        }

        public final PlaybackStoreConfiguration with(MediaPlaybackPreferences mediaPlaybackPreferences) {
            if (PlaybackStoreConfigurationImpl.playbackStoreConfiguration == null) {
                synchronized (this) {
                    try {
                        if (PlaybackStoreConfigurationImpl.playbackStoreConfiguration == null) {
                            if (mediaPlaybackPreferences == null) {
                                mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                                l.f(mediaPlaybackPreferences, "getInstance(...)");
                            }
                            PlaybackStoreConfigurationImpl.playbackStoreConfiguration = new PlaybackStoreConfigurationImpl(mediaPlaybackPreferences, null);
                        }
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            PlaybackStoreConfiguration playbackStoreConfiguration = PlaybackStoreConfigurationImpl.playbackStoreConfiguration;
            if (playbackStoreConfiguration != null) {
                return playbackStoreConfiguration;
            }
            throw new IllegalStateException("Playback Store Configuration is unexpectedly null");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;", "", "kinds", "", "", "enabled", "", "sizeLimits", "", "<init>", "(Ljava/util/List;ZLjava/util/Map;)V", "getKinds", "()Ljava/util/List;", "getEnabled", "()Z", "getSizeLimits", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MobileNetworkConstraint {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean enabled;
        private final List<String> kinds;

        @SerializedName("size-limits")
        private final Map<String, Object> sizeLimits;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b\u0018\u00010\u0005¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint$Companion;", "", "<init>", "()V", "fromList", "", "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;", "rawList", "", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final List<MobileNetworkConstraint> fromList(List<? extends Map<String, ? extends Object>> rawList) {
                if (rawList == null) {
                    return x.f36258a;
                }
                Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(rawList), (Class<Object>) MobileNetworkConstraint[].class);
                l.f(objFromJson, "fromJson(...)");
                return n.m0((Object[]) objFromJson);
            }

            private Companion() {
            }
        }

        public MobileNetworkConstraint() {
            this(null, false, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MobileNetworkConstraint copy$default(MobileNetworkConstraint mobileNetworkConstraint, List list, boolean z10, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = mobileNetworkConstraint.kinds;
            }
            if ((i10 & 2) != 0) {
                z10 = mobileNetworkConstraint.enabled;
            }
            if ((i10 & 4) != 0) {
                map = mobileNetworkConstraint.sizeLimits;
            }
            return mobileNetworkConstraint.copy(list, z10, map);
        }

        public final List<String> component1() {
            return this.kinds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final Map<String, Object> component3() {
            return this.sizeLimits;
        }

        public final MobileNetworkConstraint copy(List<String> kinds, boolean enabled, Map<String, ? extends Object> sizeLimits) {
            l.g(kinds, "kinds");
            l.g(sizeLimits, "sizeLimits");
            return new MobileNetworkConstraint(kinds, enabled, sizeLimits);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileNetworkConstraint)) {
                return false;
            }
            MobileNetworkConstraint mobileNetworkConstraint = (MobileNetworkConstraint) other;
            return l.c(this.kinds, mobileNetworkConstraint.kinds) && this.enabled == mobileNetworkConstraint.enabled && l.c(this.sizeLimits, mobileNetworkConstraint.sizeLimits);
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final List<String> getKinds() {
            return this.kinds;
        }

        public final Map<String, Object> getSizeLimits() {
            return this.sizeLimits;
        }

        public int hashCode() {
            return this.sizeLimits.hashCode() + j.b(this.kinds.hashCode() * 31, 31, this.enabled);
        }

        public String toString() {
            return "MobileNetworkConstraint(kinds=" + this.kinds + ", enabled=" + this.enabled + ", sizeLimits=" + this.sizeLimits + ")";
        }

        public MobileNetworkConstraint(List<String> kinds, boolean z10, Map<String, ? extends Object> sizeLimits) {
            l.g(kinds, "kinds");
            l.g(sizeLimits, "sizeLimits");
            this.kinds = kinds;
            this.enabled = z10;
            this.sizeLimits = sizeLimits;
        }

        public /* synthetic */ MobileNetworkConstraint(List list, boolean z10, Map map, int i10, C5263g c5263g) {
            this((i10 & 1) != 0 ? x.f36258a : list, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? y.f36259a : map);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$refreshAccountFlags$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$refreshAccountFlags$1", f = "PlaybackStoreConfigurationImpl.kt", l = {125}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ p308oi.l<Boolean, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(p308oi.l<? super Boolean, Unit> lVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaybackStoreConfigurationImpl.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    b bVarE = v.e();
                    HashMap map = new HashMap();
                    this.label = 1;
                    if (UpdateAccountFlagRequestKt.updateAccountFlags(bVarE, map, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                String unused = PlaybackStoreConfigurationImpl.this.TAG;
                this.$callback.invoke(Boolean.TRUE);
            } catch (Exception e10) {
                String unused2 = PlaybackStoreConfigurationImpl.this.TAG;
                e10.printStackTrace();
                Unit unit = Unit.f62964a;
                this.$callback.invoke(Boolean.FALSE);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1", f = "PlaybackStoreConfigurationImpl.kt", l = {BR.heroOverlayDesc}, m = "invokeSuspend")
    public static final class C38451 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, Boolean> $updatedAccountFlags;
        int label;
        final /* synthetic */ PlaybackStoreConfigurationImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38451(HashMap<String, Boolean> map, PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, Continuation<? super C38451> continuation) {
            super(2, continuation);
            this.$updatedAccountFlags = map;
            this.this$0 = playbackStoreConfigurationImpl;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C38451(this.$updatedAccountFlags, this.this$0, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38451) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    b bVarE = v.e();
                    HashMap<String, Boolean> map = this.$updatedAccountFlags;
                    this.label = 1;
                    if (UpdateAccountFlagRequestKt.updateAccountFlags(bVarE, map, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                String unused = this.this$0.TAG;
            } catch (Exception e10) {
                String unused2 = this.this$0.TAG;
                e10.toString();
            }
            return Unit.f62964a;
        }
    }

    public /* synthetic */ PlaybackStoreConfigurationImpl(MediaPlaybackPreferences mediaPlaybackPreferences, C5263g c5263g) {
        this(mediaPlaybackPreferences);
    }

    private final int contentTypeFromMediaItemType(int mediaItemType) {
        if (mediaItemType == 0) {
            return 0;
        }
        if (mediaItemType == 1) {
            return 1;
        }
        if (mediaItemType == 3) {
            return 30;
        }
        if (mediaItemType == 4) {
            return 27;
        }
        if (mediaItemType == 5) {
            return 42;
        }
        if (mediaItemType != 6) {
            return mediaItemType != 7 ? 0 : 31;
        }
        return 14;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Map<Integer, p080dc.b> getBagDownloadConstraints() {
        int i10;
        C1093a c1093a = new C1093a();
        BagConfig bagConfigB = C1151a.b();
        for (MobileNetworkConstraint mobileNetworkConstraint : MobileNetworkConstraint.INSTANCE.fromList(bagConfigB != null ? bagConfigB.getMobileNetworkConstraints() : null)) {
            try {
                Iterator<String> it = mobileNetworkConstraint.getKinds().iterator();
                while (it.hasNext()) {
                    String lowerCase = it.next().toLowerCase(Locale.ROOT);
                    l.f(lowerCase, "toLowerCase(...)");
                    switch (lowerCase.hashCode()) {
                        case -279376464:
                            if (lowerCase.equals("tv-episode")) {
                                i10 = 27;
                            } else {
                                i10 = 0;
                            }
                            break;
                        case 3536149:
                            if (lowerCase.equals(Relationship.SONG_RELATIONSHIP_KEY)) {
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            break;
                        case 160245459:
                            if (lowerCase.equals("music-video")) {
                                i10 = 2;
                            } else {
                                i10 = 0;
                            }
                            break;
                        case 1687829913:
                            if (lowerCase.equals("feature-movie")) {
                                i10 = 30;
                            } else {
                                i10 = 0;
                            }
                            break;
                        default:
                            i10 = 0;
                            break;
                    }
                    if (i10 != 0) {
                        mobileNetworkConstraint.getEnabled();
                        p080dc.b bVar = new p080dc.b();
                        bVar.f56729a = new LinkedHashMap();
                        for (Map.Entry<String, Object> entry : mobileNetworkConstraint.getSizeLimits().entrySet()) {
                            String networkName = entry.getKey();
                            Object value = entry.getValue();
                            l.e(value, "null cannot be cast to non-null type kotlin.Number");
                            long jLongValue = ((Number) value).longValue();
                            if ((i10 == 27 || i10 == 30) && jLongValue == 1) {
                                jLongValue = 150000000;
                            }
                            l.g(networkName, "networkName");
                            bVar.f56729a.put(networkName, Long.valueOf(jLongValue));
                        }
                        c1093a.put(Integer.valueOf(i10), bVar);
                    }
                }
            } catch (Exception e10) {
                e10.toString();
                c.c(e10);
            }
        }
        return c1093a;
    }

    public static final PlaybackStoreConfiguration getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateHlsAssetUrls$lambda$0(PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, q qVar, BagConfig bagConfig) {
        l.g(bagConfig, "bagConfig");
        playbackStoreConfigurationImpl.setCertificateUrl(bagConfig.getFpsCertUrl());
        playbackStoreConfigurationImpl.setLicenseServerUrl(bagConfig.getHlsServerUrl());
        playbackStoreConfigurationImpl.setSharedLicenseKeyUri(bagConfig.getHlsPrefetchKeyUrl());
        if (qVar != null) {
            qVar.invoke(playbackStoreConfigurationImpl.getCertificateUrl(), playbackStoreConfigurationImpl.getLicenseServerUrl(), playbackStoreConfigurationImpl.getSharedLicenseKeyUri());
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateHlsAssetUrls$lambda$1(PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, Throwable cause, G scope) {
        l.g(cause, "cause");
        l.g(scope, "scope");
        String str = playbackStoreConfigurationImpl.TAG;
        cause.getMessage();
        Objects.toString(new Throwable().fillInStackTrace());
        return Unit.f62964a;
    }

    public static final PlaybackStoreConfiguration with(MediaPlaybackPreferences mediaPlaybackPreferences) {
        return INSTANCE.with(mediaPlaybackPreferences);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean areMusicVideosAllowed() {
        return this.mediaPlaybackPreferences.areMusicVideosAllowed();
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public Object awaitConfigurationReady(Continuation<? super Unit> continuation) throws Throwable {
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        ConfigurationStore.awaitBagConfigWithTimeout$default(v.e().d(), H.a(c1709l.f13641e), new p308oi.l<BagConfig, Unit>() { // from class: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$1
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(BagConfig bagConfig) {
                invoke2(bagConfig);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BagConfig it) {
                l.g(it, "it");
                if (c1709l.isActive()) {
                    c1709l.resumeWith(Unit.f62964a);
                }
            }
        }, new p<Throwable, G, Unit>() { // from class: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2
            @Override // p308oi.p
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2, G g10) {
                invoke2(th2, g10);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable ex, G g10) {
                l.g(ex, "ex");
                l.g(g10, "<unused var>");
                if (c1709l.isActive()) {
                    c1709l.resumeWith(r.a(ex));
                }
            }
        }, 0L, 8, null);
        Object objR = c1709l.r();
        return objR == a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean deviceHasOfflineSlot() {
        try {
            ArrayList<f> arrayListA = v.e().h().f64311b.a();
            long jB = F.b();
            for (f fVar : arrayListA) {
                long j10 = fVar.f19184a;
                int i10 = fVar.f19185b;
                boolean z10 = i10 == 2 || i10 == 3;
                if (jB == j10 && z10) {
                    return true;
                }
            }
            return false;
        } catch (R8.b e10) {
            e10.getMessage();
            return false;
        }
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public int fairplaySubscriptionStatus() throws IOException {
        String strA;
        long jB = F.b();
        try {
            ArrayList arrayListA = v.e().h().f64311b.a();
            arrayListA.size();
            int size = arrayListA.size();
            int i10 = -1;
            for (int i11 = 0; i11 < size; i11++) {
                f fVar = (f) arrayListA.get(i11);
                long j10 = fVar.f19184a;
                if (j10 == jB) {
                    Long lValueOf = Long.valueOf(j10);
                    int i12 = fVar.f19185b;
                    Integer numValueOf = Integer.valueOf(i12);
                    if (i12 == 0) {
                        strA = "kFPSubscriptionInitialState";
                    } else if (i12 == 1) {
                        strA = "kFPSubscriptionCanStreamContent";
                    } else if (i12 == 2) {
                        strA = "kFPSubscriptionCanPlayContent";
                    } else if (i12 == 3) {
                        strA = "kFPSubscriptionCanStreamAndPlayContent";
                    } else if (i12 == 4) {
                        strA = "kFPSubscriptionCanPlayContentButExpired";
                    } else if (i12 == 8) {
                        strA = "kFPSubscriptionHasBeenCleaned";
                    } else {
                        strA = i12 == 9 ? "kFPSubscriptionHasBeenRemoved" : F9.c.a(i12, "Unknown Subscription State: ");
                    }
                    String.format("getSubscriptionStatus() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s ", Arrays.copyOf(new Object[]{lValueOf, numValueOf, strA}, 3));
                    i10 = i12;
                }
            }
            return i10;
        } catch (R8.b e10) {
            e10.toString();
            throw new IOException("Error getting subscription status. " + e10);
        }
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean getAutoplayAccountFlag() {
        Account accountActiveAccount = v.e().a().activeAccount();
        if (accountActiveAccount == null) {
            return false;
        }
        return !accountActiveAccount.flags().hasFlag(AccountFlags.FlagAutoPlay) ? this.DEFAULT_AUTOPLAY_FLAG : accountActiveAccount.flags().getFlag(AccountFlags.FlagAutoPlay, this.DEFAULT_AUTOPLAY_FLAG);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public String getCertificateUrl() {
        return this.certificateUrl;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public String getLicenseServerUrl() {
        return this.licenseServerUrl;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public String getSharedLicenseKeyUri() {
        return this.sharedLicenseKeyUri;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public String getUserStoreFront() {
        return this.userStoreFront;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean hasValidFairplaySubscriptionStatus() throws IOException {
        int iFairplaySubscriptionStatus = fairplaySubscriptionStatus();
        return (iFairplaySubscriptionStatus == 0 || iFairplaySubscriptionStatus == 4) ? false : true;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isAutomotive() {
        return Oc.c.h().m();
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isConfigurationReady() {
        return C1151a.b() != null;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isEnhancedAudioEnabled() {
        BagConfig bagConfigB = C1151a.b();
        return bagConfigB != null ? bagConfigB.isEnhancedAudioEnabled() : this.mediaPlaybackPreferences.isEnhancedAudioEnabled();
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isFHPersistentKeySupported() {
        return true;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isHlsConfigurationValid() {
        if (getCertificateUrl().length() > 0 && getLicenseServerUrl().length() > 0) {
            return true;
        }
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB != null) {
            setCertificateUrl(bagConfigB.getFpsCertUrl());
            setLicenseServerUrl(bagConfigB.getHlsServerUrl());
            setSharedLicenseKeyUri(bagConfigB.getHlsPrefetchKeyUrl());
        }
        return getCertificateUrl().length() > 0 && getLicenseServerUrl().length() > 0;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isThirdPartyAccountValid() {
        return true;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void populateHlsAssetUrls(String certificateUrl, String licenseServerUrl, q<? super String, ? super String, ? super String, Unit> callback) {
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null) {
            ConfigurationStore configurationStoreD = v.e().d();
            Xj.c cVar = Y.f13596a;
            ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreD, H.a(Xj.b.f26480b), new h(this, 7, callback), new com.apple.android.music.browse.i(this, 1), 0L, 8, null);
        } else {
            setCertificateUrl(bagConfigB.getFpsCertUrl());
            setLicenseServerUrl(bagConfigB.getHlsServerUrl());
            setSharedLicenseKeyUri(bagConfigB.getHlsPrefetchKeyUrl());
            if (callback != null) {
                callback.invoke(getCertificateUrl(), getLicenseServerUrl(), getSharedLicenseKeyUri());
            }
        }
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void refreshAccountFlags(p308oi.l<? super Boolean, Unit> callback) {
        l.g(callback, "callback");
        PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1 playbackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1 = new PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1(D.a.f13561a, this, callback);
        G g10 = this.coroutineScope;
        Xj.c cVar = Y.f13596a;
        C1699g.c(g10, playbackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1.plus(Xj.b.f26480b), null, new AnonymousClass1(callback, null), 2);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setCellularDataEnabled(boolean cellularDataEnabled) {
        this.mediaPlaybackPreferences.setPlaybackUseCellular(cellularDataEnabled);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setCertificateUrl(String str) {
        l.g(str, "<set-?>");
        this.certificateUrl = str;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setLicenseServerUrl(String str) {
        l.g(str, "<set-?>");
        this.licenseServerUrl = str;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setSharedLicenseKeyUri(String str) {
        l.g(str, "<set-?>");
        this.sharedLicenseKeyUri = str;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setUserStoreFront(String str) {
        this.userStoreFront = str;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean shouldAcquireLeaseFromLicense() {
        return false;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public IOException shouldAssetRequestCompletionContinue(PlayerMediaItem mediaItem, MediaAssetInfo assetInfo) {
        p080dc.b bVar;
        l.g(mediaItem, "mediaItem");
        String strD = ((p262mb.b) Oc.c.h().f()).d((Context) Oc.c.h().a().f2301a);
        Map<Integer, p080dc.b> bagDownloadConstraints = getBagDownloadConstraints();
        int iContentTypeFromMediaItemType = contentTypeFromMediaItemType(mediaItem.getType());
        long jLongValue = (!bagDownloadConstraints.containsKey(Integer.valueOf(iContentTypeFromMediaItemType)) || (bVar = bagDownloadConstraints.get(Integer.valueOf(iContentTypeFromMediaItemType))) == null) ? Long.MAX_VALUE : ((Number) bVar.f56729a.getOrDefault(strD, 0L)).longValue();
        if (!(((jLongValue > 0L ? 1 : (jLongValue == 0L ? 0 : -1)) > 0) && (((assetInfo != null ? assetInfo.getFileSize() : jLongValue) > jLongValue ? 1 : ((assetInfo != null ? assetInfo.getFileSize() : jLongValue) == jLongValue ? 0 : -1)) > 0))) {
            return null;
        }
        MediaPlayerException mediaPlayerException = new MediaPlayerException(8, null);
        mediaPlayerException.setCanSuppressSequential(false);
        return mediaPlayerException;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void updateAutoPlayAccountFlags(boolean enabled) {
        HashMap map = new HashMap();
        map.put(AccountFlags.FlagAutoPlay, Boolean.valueOf(enabled));
        PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$$inlined$CoroutineExceptionHandler$1 playbackStoreConfigurationImpl$updateAutoPlayAccountFlags$$inlined$CoroutineExceptionHandler$1 = new PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$$inlined$CoroutineExceptionHandler$1(D.a.f13561a, this);
        G g10 = this.coroutineScope;
        Xj.c cVar = Y.f13596a;
        C1699g.c(g10, Xj.b.f26480b.plus(playbackStoreConfigurationImpl$updateAutoPlayAccountFlags$$inlined$CoroutineExceptionHandler$1), null, new C38451(map, this, null), 2);
    }

    private PlaybackStoreConfigurationImpl(MediaPlaybackPreferences mediaPlaybackPreferences) {
        this.mediaPlaybackPreferences = mediaPlaybackPreferences;
        this.certificateUrl = "";
        this.licenseServerUrl = "";
        this.sharedLicenseKeyUri = "";
        this.TAG = "PlaybackStoreConfigurationImpl";
        this.DEFAULT_AUTOPLAY_FLAG = true;
        Xj.c cVar = Y.f13596a;
        this.coroutineScope = H.a(Xj.b.f26480b);
        PlaybackStoreConfiguration.DefaultImpls.populateHlsAssetUrls$default(this, null, null, null, 7, null);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setThirdPartyMUTValidity(boolean isMUTValid) {
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setThirdPartySubscriptionValidity(boolean isSubscriptionValid) {
    }
}
