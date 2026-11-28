package com.apple.android.music.playback.configuration;

import ai.C8541r;
import android.content.Context;
import bi.C10075n;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.browse.C10645i;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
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
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p010Aa.C0102h;
import p067D1.C0767v;
import p108F.C1199a;
import p118F9.C1357c;
import p118F9.C1364j;
import p150H.C1787a;
import p195J3.C2454F;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p365R8.C5043b;
import p386S8.C5757f;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p603dc.C18087b;
import p603dc.C18088c;
import p766mb.C20602b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 O2\u00020\u0001:\u0002OPB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\f\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062 \u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u0010J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u0017J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010\u0017J\u000f\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010\u0010J\u000f\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010\u0010J\u000f\u0010,\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010\u0010J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010\u0010J\u0010\u00101\u001a\u00020\nH\u0096@¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020!2\u0006\u00103\u001a\u00020!H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010<\u001a\u0004\bA\u0010>\"\u0004\bB\u0010@R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010<\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R\"\u0010E\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010<\u001a\u0004\bF\u0010>\"\u0004\bG\u0010@R\u001c\u0010I\u001a\n H*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010<R\u0014\u0010J\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, m26487d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "mediaPlaybackPreferences", "<init>", "(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)V", "", "certificateUrl", "licenseServerUrl", "Lkotlin/Function3;", "", "callback", "populateHlsAssetUrls", "(Ljava/lang/String;Ljava/lang/String;Loi/q;)V", "", "isEnhancedAudioEnabled", "()Z", "Lkotlin/Function1;", "refreshAccountFlags", "(Loi/l;)V", "getAutoplayAccountFlag", "enabled", "updateAutoPlayAccountFlags", "(Z)V", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "mediaItem", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfo", "Ljava/io/IOException;", "shouldAssetRequestCompletionContinue", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;", "isFHPersistentKeySupported", "hasValidFairplaySubscriptionStatus", "", "fairplaySubscriptionStatus", "()I", "deviceHasOfflineSlot", "isThirdPartyAccountValid", "isMUTValid", "setThirdPartyMUTValidity", "isSubscriptionValid", "setThirdPartySubscriptionValidity", "isHlsConfigurationValid", "areMusicVideosAllowed", "isAutomotive", "cellularDataEnabled", "setCellularDataEnabled", "isConfigurationReady", "shouldAcquireLeaseFromLicense", "awaitConfigurationReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaItemType", "contentTypeFromMediaItemType", "(I)I", "", "Ldc/b;", "getBagDownloadConstraints", "()Ljava/util/Map;", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "userStoreFront", "Ljava/lang/String;", "getUserStoreFront", "()Ljava/lang/String;", "setUserStoreFront", "(Ljava/lang/String;)V", "getCertificateUrl", "setCertificateUrl", "getLicenseServerUrl", "setLicenseServerUrl", "sharedLicenseKeyUri", "getSharedLicenseKeyUri", "setSharedLicenseKeyUri", "kotlin.jvm.PlatformType", "TAG", "DEFAULT_AUTOPLAY_FLAG", "Z", "LNj/G;", "coroutineScope", "LNj/G;", "Companion", "MobileNetworkConstraint", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaybackStoreConfigurationImpl implements PlaybackStoreConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static PlaybackStoreConfiguration playbackStoreConfiguration;
    private final boolean DEFAULT_AUTOPLAY_FLAG;
    private final String TAG;
    private String certificateUrl;
    private InterfaceC4052G coroutineScope;
    private String licenseServerUrl;
    private final MediaPlaybackPreferences mediaPlaybackPreferences;
    private String sharedLicenseKeyUri;
    private String userStoreFront;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;", "", "<init>", "()V", "playbackStoreConfiguration", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "getInstance", "with", "mediaPlaybackPreferences", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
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
                                C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
                            }
                            PlaybackStoreConfigurationImpl.playbackStoreConfiguration = new PlaybackStoreConfigurationImpl(mediaPlaybackPreferences, null);
                        }
                        Unit unit = Unit.f64582a;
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
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;", "", "kinds", "", "", "enabled", "", "sizeLimits", "", "<init>", "(Ljava/util/List;ZLjava/util/Map;)V", "getKinds", "()Ljava/util/List;", "getEnabled", "()Z", "getSizeLimits", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class MobileNetworkConstraint {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean enabled;
        private final List<String> kinds;

        @SerializedName("size-limits")
        private final Map<String, Object> sizeLimits;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b\u0018\u00010\u0005¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint$Companion;", "", "<init>", "()V", "fromList", "", "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;", "rawList", "", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final List<MobileNetworkConstraint> fromList(List<? extends Map<String, ? extends Object>> rawList) {
                if (rawList == null) {
                    return C10085x.f36819a;
                }
                Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(rawList), (Class<Object>) MobileNetworkConstraint[].class);
                C19981l.m26524f(objFromJson, "fromJson(...)");
                return C10075n.m14379m0((Object[]) objFromJson);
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
            C19981l.m26525g(kinds, "kinds");
            C19981l.m26525g(sizeLimits, "sizeLimits");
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
            return C19981l.m26521c(this.kinds, mobileNetworkConstraint.kinds) && this.enabled == mobileNetworkConstraint.enabled && C19981l.m26521c(this.sizeLimits, mobileNetworkConstraint.sizeLimits);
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
            return this.sizeLimits.hashCode() + C1364j.m2296b(this.kinds.hashCode() * 31, 31, this.enabled);
        }

        public String toString() {
            return "MobileNetworkConstraint(kinds=" + this.kinds + ", enabled=" + this.enabled + ", sizeLimits=" + this.sizeLimits + ")";
        }

        public MobileNetworkConstraint(List<String> kinds, boolean z10, Map<String, ? extends Object> sizeLimits) {
            C19981l.m26525g(kinds, "kinds");
            C19981l.m26525g(sizeLimits, "sizeLimits");
            this.kinds = kinds;
            this.enabled = z10;
            this.sizeLimits = sizeLimits;
        }

        public /* synthetic */ MobileNetworkConstraint(List list, boolean z10, Map map, int i10, C19976g c19976g) {
            this((i10 & 1) != 0 ? C10085x.f36819a : list, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? C10086y.f36820a : map);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$refreshAccountFlags$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$refreshAccountFlags$1", m24904f = "PlaybackStoreConfigurationImpl.kt", m24905l = {125}, m24906m = "invokeSuspend")
    public static final class C134531 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21233l<Boolean, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C134531(InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, Continuation<? super C134531> continuation) {
            super(2, continuation);
            this.$callback = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaybackStoreConfigurationImpl.this.new C134531(this.$callback, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C134531) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C20307b c20307bM1394e = C0767v.m1394e();
                    HashMap map = new HashMap();
                    this.label = 1;
                    if (UpdateAccountFlagRequestKt.updateAccountFlags(c20307bM1394e, map, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                String unused = PlaybackStoreConfigurationImpl.this.TAG;
                this.$callback.invoke(Boolean.TRUE);
            } catch (Exception e10) {
                String unused2 = PlaybackStoreConfigurationImpl.this.TAG;
                e10.printStackTrace();
                Unit unit = Unit.f64582a;
                this.$callback.invoke(Boolean.FALSE);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1", m24904f = "PlaybackStoreConfigurationImpl.kt", m24905l = {C13449BR.heroOverlayDesc}, m24906m = "invokeSuspend")
    public static final class C134551 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, Boolean> $updatedAccountFlags;
        int label;
        final /* synthetic */ PlaybackStoreConfigurationImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C134551(HashMap<String, Boolean> map, PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, Continuation<? super C134551> continuation) {
            super(2, continuation);
            this.$updatedAccountFlags = map;
            this.this$0 = playbackStoreConfigurationImpl;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C134551(this.$updatedAccountFlags, this.this$0, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C134551) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C20307b c20307bM1394e = C0767v.m1394e();
                    HashMap<String, Boolean> map = this.$updatedAccountFlags;
                    this.label = 1;
                    if (UpdateAccountFlagRequestKt.updateAccountFlags(c20307bM1394e, map, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                String unused = this.this$0.TAG;
            } catch (Exception e10) {
                String unused2 = this.this$0.TAG;
                e10.toString();
            }
            return Unit.f64582a;
        }
    }

    public /* synthetic */ PlaybackStoreConfigurationImpl(MediaPlaybackPreferences mediaPlaybackPreferences, C19976g c19976g) {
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
    private final Map<Integer, C18087b> getBagDownloadConstraints() {
        int i10;
        C1199a c1199a = new C1199a();
        BagConfig bagConfigM3016b = C1787a.m3016b();
        for (MobileNetworkConstraint mobileNetworkConstraint : MobileNetworkConstraint.INSTANCE.fromList(bagConfigM3016b != null ? bagConfigM3016b.getMobileNetworkConstraints() : null)) {
            try {
                Iterator<String> it = mobileNetworkConstraint.getKinds().iterator();
                while (it.hasNext()) {
                    String lowerCase = it.next().toLowerCase(Locale.ROOT);
                    C19981l.m26524f(lowerCase, "toLowerCase(...)");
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
                        C18087b c18087b = new C18087b();
                        c18087b.f58235a = new LinkedHashMap();
                        for (Map.Entry<String, Object> entry : mobileNetworkConstraint.getSizeLimits().entrySet()) {
                            String networkName = entry.getKey();
                            Object value = entry.getValue();
                            C19981l.m26523e(value, "null cannot be cast to non-null type kotlin.Number");
                            long jLongValue = ((Number) value).longValue();
                            if ((i10 == 27 || i10 == 30) && jLongValue == 1) {
                                jLongValue = 150000000;
                            }
                            C19981l.m26525g(networkName, "networkName");
                            c18087b.f58235a.put(networkName, Long.valueOf(jLongValue));
                        }
                        c1199a.put(Integer.valueOf(i10), c18087b);
                    }
                }
            } catch (Exception e10) {
                e10.toString();
                C18088c.m24076c(e10);
            }
        }
        return c1199a;
    }

    public static final PlaybackStoreConfiguration getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateHlsAssetUrls$lambda$0(PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, InterfaceC21238q interfaceC21238q, BagConfig bagConfig) {
        C19981l.m26525g(bagConfig, "bagConfig");
        playbackStoreConfigurationImpl.setCertificateUrl(bagConfig.getFpsCertUrl());
        playbackStoreConfigurationImpl.setLicenseServerUrl(bagConfig.getHlsServerUrl());
        playbackStoreConfigurationImpl.setSharedLicenseKeyUri(bagConfig.getHlsPrefetchKeyUrl());
        if (interfaceC21238q != null) {
            interfaceC21238q.invoke(playbackStoreConfigurationImpl.getCertificateUrl(), playbackStoreConfigurationImpl.getLicenseServerUrl(), playbackStoreConfigurationImpl.getSharedLicenseKeyUri());
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateHlsAssetUrls$lambda$1(PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, Throwable cause, InterfaceC4052G scope) {
        C19981l.m26525g(cause, "cause");
        C19981l.m26525g(scope, "scope");
        String str = playbackStoreConfigurationImpl.TAG;
        cause.getMessage();
        Objects.toString(new Throwable().fillInStackTrace());
        return Unit.f64582a;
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
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        ConfigurationStore.awaitBagConfigWithTimeout$default(C0767v.m1394e().m26792d(), C4054H.m6142a(c4111l.f13815e), new InterfaceC21233l<BagConfig, Unit>() { // from class: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$1
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(BagConfig bagConfig) {
                invoke2(bagConfig);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BagConfig it) {
                C19981l.m26525g(it, "it");
                if (c4111l.isActive()) {
                    c4111l.resumeWith(Unit.f64582a);
                }
            }
        }, new InterfaceC21237p<Throwable, InterfaceC4052G, Unit>() { // from class: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2
            @Override // p803oi.InterfaceC21237p
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2, InterfaceC4052G interfaceC4052G) {
                invoke2(th2, interfaceC4052G);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable ex, InterfaceC4052G interfaceC4052G) {
                C19981l.m26525g(ex, "ex");
                C19981l.m26525g(interfaceC4052G, "<unused var>");
                if (c4111l.isActive()) {
                    c4111l.resumeWith(C8541r.m11033a(ex));
                }
            }
        }, 0L, 8, null);
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean deviceHasOfflineSlot() {
        try {
            ArrayList<C5757f> arrayListM16346a = C0767v.m1394e().m26796h().f65953b.m16346a();
            long jM3864b = C2454F.m3864b();
            for (C5757f c5757f : arrayListM16346a) {
                long j10 = c5757f.f19431a;
                int i10 = c5757f.f19432b;
                boolean z10 = i10 == 2 || i10 == 3;
                if (jM3864b == j10 && z10) {
                    return true;
                }
            }
            return false;
        } catch (C5043b e10) {
            e10.getMessage();
            return false;
        }
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public int fairplaySubscriptionStatus() throws IOException {
        String strM2282a;
        long jM3864b = C2454F.m3864b();
        try {
            ArrayList arrayListM16346a = C0767v.m1394e().m26796h().f65953b.m16346a();
            arrayListM16346a.size();
            int size = arrayListM16346a.size();
            int i10 = -1;
            for (int i11 = 0; i11 < size; i11++) {
                C5757f c5757f = (C5757f) arrayListM16346a.get(i11);
                long j10 = c5757f.f19431a;
                if (j10 == jM3864b) {
                    Long lValueOf = Long.valueOf(j10);
                    int i12 = c5757f.f19432b;
                    Integer numValueOf = Integer.valueOf(i12);
                    if (i12 == 0) {
                        strM2282a = "kFPSubscriptionInitialState";
                    } else if (i12 == 1) {
                        strM2282a = "kFPSubscriptionCanStreamContent";
                    } else if (i12 == 2) {
                        strM2282a = "kFPSubscriptionCanPlayContent";
                    } else if (i12 == 3) {
                        strM2282a = "kFPSubscriptionCanStreamAndPlayContent";
                    } else if (i12 == 4) {
                        strM2282a = "kFPSubscriptionCanPlayContentButExpired";
                    } else if (i12 == 8) {
                        strM2282a = "kFPSubscriptionHasBeenCleaned";
                    } else {
                        strM2282a = i12 == 9 ? "kFPSubscriptionHasBeenRemoved" : C1357c.m2282a(i12, "Unknown Subscription State: ");
                    }
                    String.format("getSubscriptionStatus() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s ", Arrays.copyOf(new Object[]{lValueOf, numValueOf, strM2282a}, 3));
                    i10 = i12;
                }
            }
            return i10;
        } catch (C5043b e10) {
            e10.toString();
            throw new IOException("Error getting subscription status. " + e10);
        }
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean getAutoplayAccountFlag() {
        Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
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
        return C4446c.m6770h().m26787m();
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isConfigurationReady() {
        return C1787a.m3016b() != null;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isEnhancedAudioEnabled() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return bagConfigM3016b != null ? bagConfigM3016b.isEnhancedAudioEnabled() : this.mediaPlaybackPreferences.isEnhancedAudioEnabled();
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
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null) {
            setCertificateUrl(bagConfigM3016b.getFpsCertUrl());
            setLicenseServerUrl(bagConfigM3016b.getHlsServerUrl());
            setSharedLicenseKeyUri(bagConfigM3016b.getHlsPrefetchKeyUrl());
        }
        return getCertificateUrl().length() > 0 && getLicenseServerUrl().length() > 0;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public boolean isThirdPartyAccountValid() {
        return true;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void populateHlsAssetUrls(String certificateUrl, String licenseServerUrl, InterfaceC21238q<? super String, ? super String, ? super String, Unit> callback) {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null) {
            ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
            C7858c c7858c = C4087Y.f13770a;
            ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreM26792d, C4054H.m6142a(ExecutorC7857b.f26834b), new C0102h(this, 7, callback), new C10645i(this, 1), 0L, 8, null);
        } else {
            setCertificateUrl(bagConfigM3016b.getFpsCertUrl());
            setLicenseServerUrl(bagConfigM3016b.getHlsServerUrl());
            setSharedLicenseKeyUri(bagConfigM3016b.getHlsPrefetchKeyUrl());
            if (callback != null) {
                callback.invoke(getCertificateUrl(), getLicenseServerUrl(), getSharedLicenseKeyUri());
            }
        }
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void refreshAccountFlags(InterfaceC21233l<? super Boolean, Unit> callback) {
        C19981l.m26525g(callback, "callback");
        C13452xbba8a8e6 c13452xbba8a8e6 = new C13452xbba8a8e6(InterfaceC4046D.a.f13735a, this, callback);
        InterfaceC4052G interfaceC4052G = this.coroutineScope;
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(interfaceC4052G, c13452xbba8a8e6.plus(ExecutorC7857b.f26834b), null, new C134531(callback, null), 2);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setCellularDataEnabled(boolean cellularDataEnabled) {
        this.mediaPlaybackPreferences.setPlaybackUseCellular(cellularDataEnabled);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setCertificateUrl(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.certificateUrl = str;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setLicenseServerUrl(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.licenseServerUrl = str;
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setSharedLicenseKeyUri(String str) {
        C19981l.m26525g(str, "<set-?>");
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
        C18087b c18087b;
        C19981l.m26525g(mediaItem, "mediaItem");
        String strMo27162d = ((C20602b) C4446c.m6770h().m26781f()).mo27162d((Context) C4446c.m6770h().m26776a().f2300a);
        Map<Integer, C18087b> bagDownloadConstraints = getBagDownloadConstraints();
        int iContentTypeFromMediaItemType = contentTypeFromMediaItemType(mediaItem.getType());
        long jLongValue = (!bagDownloadConstraints.containsKey(Integer.valueOf(iContentTypeFromMediaItemType)) || (c18087b = bagDownloadConstraints.get(Integer.valueOf(iContentTypeFromMediaItemType))) == null) ? Long.MAX_VALUE : ((Number) c18087b.f58235a.getOrDefault(strMo27162d, 0L)).longValue();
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
        C13454xedc9268d c13454xedc9268d = new C13454xedc9268d(InterfaceC4046D.a.f13735a, this);
        InterfaceC4052G interfaceC4052G = this.coroutineScope;
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b.plus(c13454xedc9268d), null, new C134551(map, this, null), 2);
    }

    private PlaybackStoreConfigurationImpl(MediaPlaybackPreferences mediaPlaybackPreferences) {
        this.mediaPlaybackPreferences = mediaPlaybackPreferences;
        this.certificateUrl = "";
        this.licenseServerUrl = "";
        this.sharedLicenseKeyUri = "";
        this.TAG = "PlaybackStoreConfigurationImpl";
        this.DEFAULT_AUTOPLAY_FLAG = true;
        C7858c c7858c = C4087Y.f13770a;
        this.coroutineScope = C4054H.m6142a(ExecutorC7857b.f26834b);
        PlaybackStoreConfiguration.DefaultImpls.populateHlsAssetUrls$default(this, null, null, null, 7, null);
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setThirdPartyMUTValidity(boolean isMUTValid) {
    }

    @Override // com.apple.android.music.playback.configurations.PlaybackStoreConfiguration
    public void setThirdPartySubscriptionValidity(boolean isSubscriptionValid) {
    }
}
