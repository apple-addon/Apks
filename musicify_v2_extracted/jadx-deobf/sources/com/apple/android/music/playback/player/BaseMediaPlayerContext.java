package com.apple.android.music.playback.player;

import android.content.Context;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.view.WindowManager;
import com.apple.android.music.playback.configuration.PlaybackAudioConfigurationImpl;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy;
import com.apple.android.music.playback.configurations.PlaybackAudioConfiguration;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.connectivity.ConnectivityChecker;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p195J3.C2495e;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
abstract class BaseMediaPlayerContext implements MediaPlayerContext, MediaPlaybackPreferences.Listener {
    private static final String ASSET_CACHE_DIRECTORY_NAME = "playback_assets";
    private static final String FOOTHILL_CACHE_DIRECTORY_NAME = "foothill";
    private static final String PLAYBACK_QUEUE_STORAGE_DIRECTORY_NAME = "playback_queue";
    private static final String PLAYER_STORAGE_DIRECTORY_NAME = "player";
    private static final String TAG = "BaseContext";
    final Context applicationContext;
    private MediaPlayerContext.AssetInfoRefreshListener assetInfoRefreshListener;
    private final ConnectivityChecker connectivityChecker;
    private final ConnectivityManager connectivityManager;
    private final Rect displayRect;
    private final Set<MediaPlayerContext.Listener> listeners;
    protected PlaybackAudioConfiguration playbackAudioConfiguration;
    protected PlaybackStoreConfiguration playbackStoreConfiguration;
    private final MediaPlaybackPreferences preferences;
    private boolean shouldSuppressDrc;
    private final WindowManager windowManager;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.BaseMediaPlayerContext$1 */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C134841 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$playback$model$AudioQuality;

        static {
            int[] iArr = new int[AudioQuality.values().length];
            $SwitchMap$com$apple$android$music$playback$model$AudioQuality = iArr;
            try {
                iArr[AudioQuality.HIGH_QUALITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$apple$android$music$playback$model$AudioQuality[AudioQuality.LOSSLESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$apple$android$music$playback$model$AudioQuality[AudioQuality.HIGH_RES_LOSSLESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public BaseMediaPlayerContext(ConnectivityChecker connectivityChecker) {
        this.connectivityChecker = connectivityChecker;
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        this.applicationContext = context;
        this.connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.windowManager = (WindowManager) context.getSystemService("window");
        this.displayRect = new Rect();
        this.listeners = new CopyOnWriteArraySet();
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        this.preferences = mediaPlaybackPreferences;
        mediaPlaybackPreferences.setConnectivityChecker(connectivityChecker);
        this.playbackStoreConfiguration = PlaybackStoreConfigurationImpl.with(mediaPlaybackPreferences);
        this.playbackAudioConfiguration = new PlaybackAudioConfigurationImpl();
        mediaPlaybackPreferences.addListener(this);
    }

    private static boolean deleteFile(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            int length = fileArrListFiles.length;
            for (int i10 = 0; i10 < length && deleteFile(fileArrListFiles[i10]); i10++) {
            }
        }
        return file.delete();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void addListener(MediaPlayerContext.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canMakeNetworkRequestWithCurrentConditions() {
        boolean zIsConnectedToInternet = this.connectivityChecker.isConnectedToInternet();
        boolean zIsMobileConnected = this.connectivityChecker.isMobileConnected();
        if (isConnectedToWifi() || !zIsMobileConnected || this.preferences.isCellularDataEnabled()) {
            return zIsConnectedToInternet;
        }
        return false;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canPlayItemWithCurrentRestrictions(PlayerMediaItem playerMediaItem) {
        boolean zIsExplicitContent = playerMediaItem.isExplicitContent();
        if (playerMediaItem instanceof PlayerRadioMediaItem) {
            zIsExplicitContent = playerMediaItem.isExplicitContent() || ((PlayerRadioMediaItem) playerMediaItem).isExplicitStation();
        }
        if (zIsExplicitContent && !this.preferences.isExplicitContentAllowed()) {
            return false;
        }
        int explicitContentRating = playerMediaItem.getExplicitContentRating();
        int type = playerMediaItem.getType();
        if (type != 2) {
            if (type == 3) {
                return explicitContentRating <= this.preferences.getMovieMaxRatingAllowed();
            }
            if (type == 4) {
                return explicitContentRating <= this.preferences.getTvShowMaxRatingAllowed();
            }
            if (type != 6) {
                return !playerMediaItem.isExplicitContent() || this.preferences.isExplicitContentAllowed();
            }
        }
        return this.playbackStoreConfiguration.areMusicVideosAllowed();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canPlayVideoFlavorType(String str) {
        if (MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_480P.equals(str) || MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO.equals(str)) {
            return true;
        }
        if (!MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_720P.equals(str) && !MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_HD_MUSIC_VIDEO.equals(str)) {
            return false;
        }
        this.windowManager.getDefaultDisplay().getRectSize(this.displayRect);
        int iWidth = this.displayRect.width();
        int iHeight = this.displayRect.height();
        if (iWidth > iHeight) {
            return iWidth >= 1280 && iHeight >= 720;
        }
        return iHeight >= 1280 && iWidth >= 720;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canWriteToPlaybackCache() {
        return this.preferences.isPlaybackCacheWritable();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void clearData() {
        File assetCacheDirectory = getAssetCacheDirectory();
        if (assetCacheDirectory != null) {
            deleteFile(assetCacheDirectory);
        }
        File playbackQueueStorageDirectory = getPlaybackQueueStorageDirectory();
        if (playbackQueueStorageDirectory != null) {
            deleteFile(playbackQueueStorageDirectory);
        }
        this.applicationContext.deleteDatabase(getPlaybackQueueDatabaseName());
        this.preferences.clear();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getAcceptLanguage() {
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        String country = locale.getCountry();
        return country.isEmpty() ? language : C2495e.m3980a(language, "-", country);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public long getAgeVerificationExpirationDate() {
        return -1L;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public Context getApplicationContext() {
        return this.applicationContext;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public File getAssetCacheDirectory() {
        File file = new File(getCacheRootDirectory(), "playback_assets");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public long getAssetCacheSize() {
        return this.preferences.getAssetCacheSize();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public MediaPlayerContext.AssetInfoRefreshListener getAssetInfoRefreshListener() {
        return this.assetInfoRefreshListener;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public AudioQuality getAudioQualitySetting() {
        if (!canMakeNetworkRequestWithCurrentConditions()) {
            return this.preferences.getWifiAudioQuality();
        }
        if (this.connectivityChecker.isWifiConnected()) {
            return this.preferences.getWifiAudioQuality();
        }
        return this.connectivityChecker.isMobileConnected() ? this.preferences.getCellularAudioQuality() : AudioQuality.HIGH_QUALITY;
    }

    public abstract File getCacheRootDirectory();

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public ConnectivityChecker getConnectivityChecker() {
        return this.connectivityChecker;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getCrossFadeDuration() {
        return this.preferences.getCrossFadeDuration();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getCrossFadeState() {
        return this.preferences.getCrossFadeState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public DolbyAtmosState getDolbyAtmosState() {
        return this.preferences.getDolbyAtmosState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public String getFairPlaySubscriptionInformation() {
        return null;
    }

    public abstract File getFileRootDirectory();

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public File getFootHillCacheDirectory() {
        File file = new File(getCacheRootDirectory(), FOOTHILL_CACHE_DIRECTORY_NAME);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public Set<String> getForceSelectedTrackVariants() {
        return this.preferences.getForcedTrackSelectionVariants();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getHlsVariant(boolean z10) {
        String strName = getAudioQualitySetting().name();
        DolbyAtmosState dolbyAtmosStateValueOf = DolbyAtmosState.valueOf(this.preferences.getDolbyAtmosState().name());
        boolean zIsDolbyAtmosAvailable = AudioDeviceCapabilities.isDolbyAtmosAvailable();
        dolbyAtmosStateValueOf.name();
        if (!z10 && (dolbyAtmosStateValueOf == DolbyAtmosState.ALWAYS_ON || (dolbyAtmosStateValueOf == DolbyAtmosState.AUTOMATIC && zIsDolbyAtmosAvailable))) {
            return 4;
        }
        if (AudioQuality.HIGH_QUALITY.name().equals(strName)) {
            return 1;
        }
        if (AudioQuality.LOSSLESS.name().equals(strName)) {
            return 2;
        }
        return AudioQuality.HIGH_RES_LOSSLESS.name().equals(strName) ? 3 : 0;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public PlaybackAudioConfiguration getPlaybackAudioConfiguration() {
        return this.playbackAudioConfiguration;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public File getPlaybackQueueStorageDirectory() {
        File file = new File(getCacheRootDirectory(), PLAYBACK_QUEUE_STORAGE_DIRECTORY_NAME);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public PlaybackStoreConfiguration getPlaybackStoreConfiguration() {
        return this.playbackStoreConfiguration;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public PlaybackStoreConfigurationProxy getPlaybackStoreConfigurationProxy() {
        return PlaybackStoreConfigurationProxy.INSTANCE.with(this);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public File getPlayerStorageDirectory() {
        File file = new File(this.applicationContext.getCacheDir(), PLAYER_STORAGE_DIRECTORY_NAME);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getPreferredVariant(boolean z10) {
        AudioQuality audioQualitySetting = getAudioQualitySetting();
        DolbyAtmosState dolbyAtmosState = this.preferences.getDolbyAtmosState();
        boolean zIsDolbyAtmosAvailable = AudioDeviceCapabilities.isDolbyAtmosAvailable();
        boolean z11 = AudioDeviceCapabilities.m19268b(MimeTypes.AUDIO_AC3, null) && AudioDeviceCapabilities.m19268b(MimeTypes.AUDIO_E_AC3, null);
        Objects.toString(audioQualitySetting);
        Objects.toString(dolbyAtmosState);
        if (z10) {
            DolbyAtmosState dolbyAtmosState2 = DolbyAtmosState.OFF;
            boolean z12 = dolbyAtmosState != dolbyAtmosState2 && zIsDolbyAtmosAvailable;
            boolean z13 = dolbyAtmosState != dolbyAtmosState2 && z11;
            if (z12) {
                return 4;
            }
            if (z13) {
                return 5;
            }
        }
        int i10 = C134841.$SwitchMap$com$apple$android$music$playback$model$AudioQuality[audioQualitySetting.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                return 0;
            }
        }
        return i11;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean getShouldSuppressDrc() {
        return this.shouldSuppressDrc;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isAssetCacheEnabled() {
        return this.preferences.getAssetCacheSize() > 0;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isAtmosEnabled() {
        return isEnhancedAudioEnabled() && (DolbyAtmosState.ALWAYS_ON == getDolbyAtmosState());
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isBitStreamSwitchingEnabled() {
        return this.preferences.isBitStreamSwitchingEnabled();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isConnectedToWifi() {
        return this.connectivityChecker.isWifiConnected();
    }

    public boolean isEnhancedAudioEnabled() {
        return this.playbackStoreConfiguration.isEnhancedAudioEnabled();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isExplicitContentAllowed() {
        return this.preferences.isExplicitContentAllowed();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isForceTrackSelectionEnabled() {
        return this.preferences.isForceTrackSelectionEnabled();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isHighBitrateAtmosEnabled() throws IOException {
        String strM26778c = C4446c.m6770h().m26778c();
        Locale locale = Locale.ROOT;
        String lowerCase = strM26778c.toLowerCase(locale);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        String lowerCase2 = "GM".toLowerCase(locale);
        C19981l.m26524f(lowerCase2, "toLowerCase(...)");
        return !C1708A.m2849F(lowerCase, lowerCase2, false);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isHlsStreamingEnabled() {
        return isLosslessEnabled() || isAtmosEnabled() || shouldStreamHlsAlways();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isHostReachable(String str) throws Throwable {
        IOException e10;
        HttpsURLConnection httpsURLConnection;
        ?? r10 = 0;
        try {
            try {
                httpsURLConnection = (HttpsURLConnection) new URL(str.replaceFirst("^http:", "https:")).openConnection();
                try {
                    httpsURLConnection.setInstanceFollowRedirects(false);
                    httpsURLConnection.setConnectTimeout(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    httpsURLConnection.setReadTimeout(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    httpsURLConnection.setUseCaches(false);
                    httpsURLConnection.getInputStream();
                    boolean z10 = httpsURLConnection.getResponseCode() == 200;
                    httpsURLConnection.disconnect();
                    return z10;
                } catch (IOException e11) {
                    e10 = e11;
                    e10.toString();
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                r10 = str;
                if (r10 != 0) {
                    r10.disconnect();
                }
                throw th;
            }
        } catch (IOException e12) {
            e10 = e12;
            httpsURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            if (r10 != 0) {
                r10.disconnect();
            }
            throw th;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isLosslessEnabled() {
        return isEnhancedAudioEnabled() && this.preferences.isLosslessEnabled();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isSubscriptionEnabled() {
        return this.preferences.getSubscriptionStatus() != 0;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isVolumeNormalizationEnabled() {
        return this.preferences.isVolumeNormalizationEnabled();
    }

    public void onAssetCacheSizeChanged() {
        Iterator<MediaPlayerContext.Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onAssetCacheSizeChanged();
        }
    }

    public void onAudioQualityChanged() {
        Iterator<MediaPlayerContext.Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onAudioQualityChanged();
        }
    }

    public void onContentRestrictionPreferencesChanged() {
        Iterator<MediaPlayerContext.Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onContentRestrictionsChanged();
        }
    }

    public void onVolumeNormalizationChanged() {
        Iterator<MediaPlayerContext.Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onVolumeNormalizationChanged();
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean pingAppleCaptivePortal() {
        try {
            return Runtime.getRuntime().exec("/system/bin/ping -c 1 captive.apple.com").waitFor() == 0;
        } catch (Exception e10) {
            e10.toString();
            return false;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void removeListener(MediaPlayerContext.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setAssetInfoRefreshListener(MediaPlayerContext.AssetInfoRefreshListener assetInfoRefreshListener) {
        this.assetInfoRefreshListener = assetInfoRefreshListener;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setBitStreamSwitching(boolean z10) {
        this.preferences.setBitStreamSwitching(z10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setShouldSuppressDrc(boolean z10) {
        this.shouldSuppressDrc = z10;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setUseDefaultBandwidthMeter(boolean z10) {
        this.preferences.setUseDefaultBandwidthMeter(z10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean shouldPlayHighQualityAssetOnCellular() {
        return this.preferences.isHighQualityOnCellularEnabled();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean shouldStreamHlsAlways() {
        return this.preferences.shouldAlwaysPlayHLS();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean shouldUseLeaseForSubscriptionPlayback() {
        return this.preferences.getSubscriptionStatus() == 1;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean useDefaultBandwidthMeter() {
        return this.preferences.useDefaultBandwidthMeter();
    }
}
