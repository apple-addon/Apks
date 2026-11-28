package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
abstract class BaseMediaPlayerContext implements com.apple.android.music.playback.player.MediaPlayerContext, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener {
    private static final java.lang.String ASSET_CACHE_DIRECTORY_NAME = "playback_assets";
    private static final java.lang.String FOOTHILL_CACHE_DIRECTORY_NAME = "foothill";
    private static final java.lang.String PLAYBACK_QUEUE_STORAGE_DIRECTORY_NAME = "playback_queue";
    private static final java.lang.String PLAYER_STORAGE_DIRECTORY_NAME = "player";
    private static final java.lang.String TAG = "BaseContext";
    final android.content.Context applicationContext;
    private com.apple.android.music.playback.player.MediaPlayerContext.AssetInfoRefreshListener assetInfoRefreshListener;
    private final com.apple.android.music.playback.connectivity.ConnectivityChecker connectivityChecker;
    private final android.net.ConnectivityManager connectivityManager;
    private final android.graphics.Rect displayRect;
    private final java.util.Set<com.apple.android.music.playback.player.MediaPlayerContext.Listener> listeners;
    protected com.apple.android.music.playback.configurations.PlaybackAudioConfiguration playbackAudioConfiguration;
    protected com.apple.android.music.playback.configurations.PlaybackStoreConfiguration playbackStoreConfiguration;
    private final com.apple.android.music.playback.preferences.MediaPlaybackPreferences preferences;
    private boolean shouldSuppressDrc;
    private final android.view.WindowManager windowManager;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.BaseMediaPlayerContext$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$playback$model$AudioQuality = null;

        static {
                com.apple.android.music.playback.model.AudioQuality[] r0 = com.apple.android.music.playback.model.AudioQuality.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.player.BaseMediaPlayerContext.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$model$AudioQuality = r0
                com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.playback.player.BaseMediaPlayerContext.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$model$AudioQuality     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.playback.player.BaseMediaPlayerContext.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$model$AudioQuality     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    public BaseMediaPlayerContext(com.apple.android.music.playback.connectivity.ConnectivityChecker r3) {
            r2 = this;
            r2.<init>()
            r2.connectivityChecker = r3
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            r2.applicationContext = r0
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r0.getSystemService(r1)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            r2.connectivityManager = r1
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            r2.windowManager = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.displayRect = r0
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r2.listeners = r0
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r2.preferences = r0
            r0.setConnectivityChecker(r3)
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r3 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.with(r0)
            r2.playbackStoreConfiguration = r3
            com.apple.android.music.playback.configuration.PlaybackAudioConfigurationImpl r3 = new com.apple.android.music.playback.configuration.PlaybackAudioConfigurationImpl
            r3.<init>()
            r2.playbackAudioConfiguration = r3
            r0.addListener(r2)
            return
    }

    private static boolean deleteFile(java.io.File r4) {
            boolean r0 = r4.isDirectory()
            if (r0 == 0) goto L1c
            java.io.File[] r0 = r4.listFiles()
            if (r0 == 0) goto L1c
            int r1 = r0.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L1c
            r3 = r0[r2]
            boolean r3 = deleteFile(r3)
            if (r3 != 0) goto L19
            goto L1c
        L19:
            int r2 = r2 + 1
            goto Le
        L1c:
            boolean r4 = r4.delete()
            return r4
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void addListener(com.apple.android.music.playback.player.MediaPlayerContext.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayerContext$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canMakeNetworkRequestWithCurrentConditions() {
            r3 = this;
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = r3.connectivityChecker
            boolean r0 = r0.isConnectedToInternet()
            com.apple.android.music.playback.connectivity.ConnectivityChecker r1 = r3.connectivityChecker
            boolean r1 = r1.isMobileConnected()
            boolean r2 = r3.isConnectedToWifi()
            if (r2 != 0) goto L1e
            if (r1 == 0) goto L1e
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = r3.preferences
            boolean r3 = r3.isCellularDataEnabled()
            if (r3 != 0) goto L1e
            r3 = 0
            return r3
        L1e:
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canPlayItemWithCurrentRestrictions(com.apple.android.music.playback.model.PlayerMediaItem r6) {
            r5 = this;
            boolean r0 = r6.isExplicitContent()
            boolean r1 = r6 instanceof com.apple.android.music.playback.model.PlayerRadioMediaItem
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1d
            boolean r0 = r6.isExplicitContent()
            if (r0 != 0) goto L1c
            r0 = r6
            com.apple.android.music.playback.model.PlayerRadioMediaItem r0 = (com.apple.android.music.playback.model.PlayerRadioMediaItem) r0
            boolean r0 = r0.isExplicitStation()
            if (r0 == 0) goto L1a
            goto L1c
        L1a:
            r0 = r3
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto L28
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r5.preferences
            boolean r0 = r0.isExplicitContentAllowed()
            if (r0 != 0) goto L28
            return r3
        L28:
            int r0 = r6.getExplicitContentRating()
            int r1 = r6.getType()
            r4 = 2
            if (r1 == r4) goto L61
            r4 = 3
            if (r1 == r4) goto L57
            r4 = 4
            if (r1 == r4) goto L4d
            r0 = 6
            if (r1 == r0) goto L61
            boolean r6 = r6.isExplicitContent()
            if (r6 == 0) goto L4c
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = r5.preferences
            boolean r5 = r5.isExplicitContentAllowed()
            if (r5 == 0) goto L4b
            goto L4c
        L4b:
            return r3
        L4c:
            return r2
        L4d:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = r5.preferences
            int r5 = r5.getTvShowMaxRatingAllowed()
            if (r0 > r5) goto L56
            return r2
        L56:
            return r3
        L57:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = r5.preferences
            int r5 = r5.getMovieMaxRatingAllowed()
            if (r0 > r5) goto L60
            return r2
        L60:
            return r3
        L61:
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r5 = r5.playbackStoreConfiguration
            boolean r5 = r5.areMusicVideosAllowed()
            return r5
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canPlayVideoFlavorType(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "480p"
            boolean r0 = r0.equals(r5)
            r1 = 1
            if (r0 != 0) goto L4e
            java.lang.String r0 = "sdmv"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L12
            goto L4e
        L12:
            java.lang.String r0 = "720p"
            boolean r0 = r0.equals(r5)
            r2 = 0
            if (r0 != 0) goto L25
            java.lang.String r0 = "hdmv"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L24
            goto L25
        L24:
            return r2
        L25:
            android.view.WindowManager r5 = r4.windowManager
            android.view.Display r5 = r5.getDefaultDisplay()
            android.graphics.Rect r0 = r4.displayRect
            r5.getRectSize(r0)
            android.graphics.Rect r5 = r4.displayRect
            int r5 = r5.width()
            android.graphics.Rect r4 = r4.displayRect
            int r4 = r4.height()
            r0 = 720(0x2d0, float:1.009E-42)
            r3 = 1280(0x500, float:1.794E-42)
            if (r5 <= r4) goto L48
            if (r5 < r3) goto L47
            if (r4 < r0) goto L47
            return r1
        L47:
            return r2
        L48:
            if (r4 < r3) goto L4d
            if (r5 < r0) goto L4d
            return r1
        L4d:
            return r2
        L4e:
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean canWriteToPlaybackCache() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.isPlaybackCacheWritable()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void clearData() {
            r2 = this;
            java.io.File r0 = r2.getAssetCacheDirectory()
            if (r0 == 0) goto L9
            deleteFile(r0)
        L9:
            java.io.File r0 = r2.getPlaybackQueueStorageDirectory()
            if (r0 == 0) goto L12
            deleteFile(r0)
        L12:
            android.content.Context r0 = r2.applicationContext
            java.lang.String r1 = r2.getPlaybackQueueDatabaseName()
            r0.deleteDatabase(r1)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = r2.preferences
            r2.clear()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getAcceptLanguage() {
            r2 = this;
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r0 = r2.getLanguage()
            java.lang.String r2 = r2.getCountry()
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L13
            return r0
        L13:
            java.lang.String r1 = "-"
            java.lang.String r2 = J3.C1334e.a(r0, r1, r2)
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public long getAgeVerificationExpirationDate() {
            r2 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public android.content.Context getApplicationContext() {
            r0 = this;
            android.content.Context r0 = r0.applicationContext
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.io.File getAssetCacheDirectory() {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.io.File r2 = r2.getCacheRootDirectory()
            java.lang.String r1 = "playback_assets"
            r0.<init>(r2, r1)
            boolean r2 = r0.exists()
            if (r2 != 0) goto L1a
            boolean r2 = r0.mkdirs()
            if (r2 == 0) goto L18
            goto L1a
        L18:
            r2 = 0
            return r2
        L1a:
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public long getAssetCacheSize() {
            r2 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = r2.preferences
            long r0 = r2.getAssetCacheSize()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public com.apple.android.music.playback.player.MediaPlayerContext.AssetInfoRefreshListener getAssetInfoRefreshListener() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext$AssetInfoRefreshListener r0 = r0.assetInfoRefreshListener
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public com.apple.android.music.playback.model.AudioQuality getAudioQualitySetting() {
            r1 = this;
            boolean r0 = r1.canMakeNetworkRequestWithCurrentConditions()
            if (r0 != 0) goto Ld
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = r1.preferences
            com.apple.android.music.playback.model.AudioQuality r1 = r1.getWifiAudioQuality()
            return r1
        Ld:
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = r1.connectivityChecker
            boolean r0 = r0.isWifiConnected()
            if (r0 == 0) goto L1c
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = r1.preferences
            com.apple.android.music.playback.model.AudioQuality r1 = r1.getWifiAudioQuality()
            return r1
        L1c:
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = r1.connectivityChecker
            boolean r0 = r0.isMobileConnected()
            if (r0 == 0) goto L2b
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = r1.preferences
            com.apple.android.music.playback.model.AudioQuality r1 = r1.getCellularAudioQuality()
            return r1
        L2b:
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            return r1
    }

    public abstract java.io.File getCacheRootDirectory();

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public com.apple.android.music.playback.connectivity.ConnectivityChecker getConnectivityChecker() {
            r0 = this;
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = r0.connectivityChecker
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getCrossFadeDuration() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            int r0 = r0.getCrossFadeDuration()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getCrossFadeState() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            int r0 = r0.getCrossFadeState()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public com.apple.android.music.playback.model.DolbyAtmosState getDolbyAtmosState() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            com.apple.android.music.playback.model.DolbyAtmosState r0 = r0.getDolbyAtmosState()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.lang.String getFairPlaySubscriptionInformation() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract java.io.File getFileRootDirectory();

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.io.File getFootHillCacheDirectory() {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.io.File r2 = r2.getCacheRootDirectory()
            java.lang.String r1 = "foothill"
            r0.<init>(r2, r1)
            boolean r2 = r0.exists()
            if (r2 != 0) goto L1a
            boolean r2 = r0.mkdirs()
            if (r2 == 0) goto L18
            goto L1a
        L18:
            r2 = 0
            return r2
        L1a:
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.util.Set<java.lang.String> getForceSelectedTrackVariants() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            java.util.Set r0 = r0.getForcedTrackSelectionVariants()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getHlsVariant(boolean r3) {
            r2 = this;
            com.apple.android.music.playback.model.AudioQuality r0 = r2.getAudioQualitySetting()
            java.lang.String r0 = r0.name()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = r2.preferences
            com.apple.android.music.playback.model.DolbyAtmosState r2 = r2.getDolbyAtmosState()
            java.lang.String r2 = r2.name()
            com.apple.android.music.playback.model.DolbyAtmosState r2 = com.apple.android.music.playback.model.DolbyAtmosState.valueOf(r2)
            boolean r1 = com.apple.android.music.util.AudioDeviceCapabilities.isDolbyAtmosAvailable()
            r2.name()
            if (r3 != 0) goto L2b
            com.apple.android.music.playback.model.DolbyAtmosState r3 = com.apple.android.music.playback.model.DolbyAtmosState.ALWAYS_ON
            if (r2 == r3) goto L29
            com.apple.android.music.playback.model.DolbyAtmosState r3 = com.apple.android.music.playback.model.DolbyAtmosState.AUTOMATIC
            if (r2 != r3) goto L2b
            if (r1 == 0) goto L2b
        L29:
            r2 = 4
            goto L56
        L2b:
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            java.lang.String r2 = r2.name()
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L39
            r2 = 1
            goto L56
        L39:
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            java.lang.String r2 = r2.name()
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L47
            r2 = 2
            goto L56
        L47:
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            java.lang.String r2 = r2.name()
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L55
            r2 = 3
            goto L56
        L55:
            r2 = 0
        L56:
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public com.apple.android.music.playback.configurations.PlaybackAudioConfiguration getPlaybackAudioConfiguration() {
            r0 = this;
            com.apple.android.music.playback.configurations.PlaybackAudioConfiguration r0 = r0.playbackAudioConfiguration
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.io.File getPlaybackQueueStorageDirectory() {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.io.File r2 = r2.getCacheRootDirectory()
            java.lang.String r1 = "playback_queue"
            r0.<init>(r2, r1)
            boolean r2 = r0.exists()
            if (r2 != 0) goto L1a
            boolean r2 = r0.mkdirs()
            if (r2 == 0) goto L18
            goto L1a
        L18:
            r2 = 0
            return r2
        L1a:
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public com.apple.android.music.playback.configurations.PlaybackStoreConfiguration getPlaybackStoreConfiguration() {
            r0 = this;
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.playbackStoreConfiguration
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfigurationProxy() {
            r1 = this;
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy$Companion r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy.Companion
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r1 = r0.with(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public java.io.File getPlayerStorageDirectory() {
            r2 = this;
            java.io.File r0 = new java.io.File
            android.content.Context r2 = r2.applicationContext
            java.io.File r2 = r2.getCacheDir()
            java.lang.String r1 = "player"
            r0.<init>(r2, r1)
            boolean r2 = r0.exists()
            if (r2 != 0) goto L1c
            boolean r2 = r0.mkdirs()
            if (r2 == 0) goto L1a
            goto L1c
        L1a:
            r2 = 0
            return r2
        L1c:
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public int getPreferredVariant(boolean r7) {
            r6 = this;
            com.apple.android.music.playback.model.AudioQuality r0 = r6.getAudioQualitySetting()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r6 = r6.preferences
            com.apple.android.music.playback.model.DolbyAtmosState r6 = r6.getDolbyAtmosState()
            boolean r1 = com.apple.android.music.util.AudioDeviceCapabilities.isDolbyAtmosAvailable()
            java.lang.String r2 = "audio/eac3"
            r3 = 0
            boolean r2 = com.apple.android.music.util.AudioDeviceCapabilities.b(r2, r3)
            java.lang.String r4 = "audio/ac3"
            boolean r3 = com.apple.android.music.util.AudioDeviceCapabilities.b(r4, r3)
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L23
            if (r2 == 0) goto L23
            r2 = r5
            goto L24
        L23:
            r2 = r4
        L24:
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r6)
            if (r7 == 0) goto L44
            com.apple.android.music.playback.model.DolbyAtmosState r7 = com.apple.android.music.playback.model.DolbyAtmosState.OFF
            if (r6 == r7) goto L34
            if (r1 == 0) goto L34
            r1 = r5
            goto L35
        L34:
            r1 = r4
        L35:
            if (r6 == r7) goto L3b
            if (r2 == 0) goto L3b
            r6 = r5
            goto L3c
        L3b:
            r6 = r4
        L3c:
            if (r1 == 0) goto L40
            r6 = 4
            return r6
        L40:
            if (r6 == 0) goto L44
            r6 = 5
            return r6
        L44:
            int[] r6 = com.apple.android.music.playback.player.BaseMediaPlayerContext.AnonymousClass1.$SwitchMap$com$apple$android$music$playback$model$AudioQuality
            int r7 = r0.ordinal()
            r6 = r6[r7]
            if (r6 == r5) goto L56
            r7 = 2
            if (r6 == r7) goto L55
            r7 = 3
            if (r6 == r7) goto L55
            return r4
        L55:
            return r7
        L56:
            return r5
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean getShouldSuppressDrc() {
            r0 = this;
            boolean r0 = r0.shouldSuppressDrc
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isAssetCacheEnabled() {
            r4 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r4 = r4.preferences
            long r0 = r4.getAssetCacheSize()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Le
            r4 = 1
            return r4
        Le:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isAtmosEnabled() {
            r4 = this;
            com.apple.android.music.playback.model.DolbyAtmosState r0 = com.apple.android.music.playback.model.DolbyAtmosState.ALWAYS_ON
            com.apple.android.music.playback.model.DolbyAtmosState r1 = r4.getDolbyAtmosState()
            r2 = 0
            r3 = 1
            if (r0 != r1) goto Lc
            r0 = r3
            goto Ld
        Lc:
            r0 = r2
        Ld:
            boolean r4 = r4.isEnhancedAudioEnabled()
            if (r4 == 0) goto L16
            if (r0 == 0) goto L16
            return r3
        L16:
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isBitStreamSwitchingEnabled() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.isBitStreamSwitchingEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isConnectedToWifi() {
            r0 = this;
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = r0.connectivityChecker
            boolean r0 = r0.isWifiConnected()
            return r0
    }

    public boolean isEnhancedAudioEnabled() {
            r0 = this;
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.playbackStoreConfiguration
            boolean r0 = r0.isEnhancedAudioEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isExplicitContentAllowed() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.isExplicitContentAllowed()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isForceTrackSelectionEnabled() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.isForceTrackSelectionEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isHighBitrateAtmosEnabled() {
            r3 = this;
            lb.a r3 = Oc.c.h()
            java.lang.String r3 = r3.c()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r0)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            java.lang.String r2 = "GM"
            java.lang.String r0 = r2.toLowerCase(r0)
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            boolean r3 = Gj.A.F(r3, r0, r1)
            r3 = r3 ^ 1
            return r3
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isHlsStreamingEnabled() {
            r1 = this;
            boolean r0 = r1.isLosslessEnabled()
            if (r0 != 0) goto L15
            boolean r0 = r1.isAtmosEnabled()
            if (r0 != 0) goto L15
            boolean r1 = r1.shouldStreamHlsAlways()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isHostReachable(java.lang.String r6) {
            r5 = this;
            r5 = 0
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3a
            java.lang.String r2 = "^http:"
            java.lang.String r3 = "https:"
            java.lang.String r6 = r6.replaceFirst(r2, r3)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3a
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3a
            java.net.URLConnection r6 = r1.openConnection()     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3a
            javax.net.ssl.HttpsURLConnection r6 = (javax.net.ssl.HttpsURLConnection) r6     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3a
            r6.setInstanceFollowRedirects(r5)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r0 = 1000(0x3e8, float:1.401E-42)
            r6.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r6.setReadTimeout(r0)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r6.setUseCaches(r5)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r6.getInputStream()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            int r0 = r6.getResponseCode()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L2f
            r5 = 1
        L2f:
            r6.disconnect()
            return r5
        L33:
            r5 = move-exception
            r0 = r6
            goto L47
        L36:
            r0 = move-exception
            goto L3e
        L38:
            r5 = move-exception
            goto L47
        L3a:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L3e:
            r0.toString()     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L46
            r6.disconnect()
        L46:
            return r5
        L47:
            if (r0 == 0) goto L4c
            r0.disconnect()
        L4c:
            throw r5
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isLosslessEnabled() {
            r1 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r1.preferences
            boolean r0 = r0.isLosslessEnabled()
            boolean r1 = r1.isEnhancedAudioEnabled()
            if (r1 == 0) goto L10
            if (r0 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isSubscriptionEnabled() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            int r0 = r0.getSubscriptionStatus()
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean isVolumeNormalizationEnabled() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.isVolumeNormalizationEnabled()
            return r0
    }

    public void onAssetCacheSizeChanged() {
            r1 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayerContext$Listener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            com.apple.android.music.playback.player.MediaPlayerContext$Listener r0 = (com.apple.android.music.playback.player.MediaPlayerContext.Listener) r0
            r0.onAssetCacheSizeChanged()
            goto L6
        L16:
            return
    }

    public void onAudioQualityChanged() {
            r1 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayerContext$Listener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            com.apple.android.music.playback.player.MediaPlayerContext$Listener r0 = (com.apple.android.music.playback.player.MediaPlayerContext.Listener) r0
            r0.onAudioQualityChanged()
            goto L6
        L16:
            return
    }

    public void onContentRestrictionPreferencesChanged() {
            r1 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayerContext$Listener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            com.apple.android.music.playback.player.MediaPlayerContext$Listener r0 = (com.apple.android.music.playback.player.MediaPlayerContext.Listener) r0
            r0.onContentRestrictionsChanged()
            goto L6
        L16:
            return
    }

    public void onVolumeNormalizationChanged() {
            r1 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayerContext$Listener> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            com.apple.android.music.playback.player.MediaPlayerContext$Listener r0 = (com.apple.android.music.playback.player.MediaPlayerContext.Listener) r0
            r0.onVolumeNormalizationChanged()
            goto L6
        L16:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean pingAppleCaptivePortal() {
            r2 = this;
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            r0 = 0
            java.lang.String r1 = "/system/bin/ping -c 1 captive.apple.com"
            java.lang.Process r2 = r2.exec(r1)     // Catch: java.lang.Exception -> L13
            int r2 = r2.waitFor()     // Catch: java.lang.Exception -> L13
            if (r2 != 0) goto L12
            r0 = 1
        L12:
            return r0
        L13:
            r2 = move-exception
            r2.toString()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void removeListener(com.apple.android.music.playback.player.MediaPlayerContext.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayerContext$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setAssetInfoRefreshListener(com.apple.android.music.playback.player.MediaPlayerContext.AssetInfoRefreshListener r1) {
            r0 = this;
            r0.assetInfoRefreshListener = r1
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setBitStreamSwitching(boolean r1) {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            r0.setBitStreamSwitching(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setShouldSuppressDrc(boolean r1) {
            r0 = this;
            r0.shouldSuppressDrc = r1
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public void setUseDefaultBandwidthMeter(boolean r1) {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            r0.setUseDefaultBandwidthMeter(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean shouldPlayHighQualityAssetOnCellular() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.isHighQualityOnCellularEnabled()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean shouldStreamHlsAlways() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.shouldAlwaysPlayHLS()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean shouldUseLeaseForSubscriptionPlayback() {
            r1 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = r1.preferences
            int r1 = r1.getSubscriptionStatus()
            r0 = 1
            if (r1 != r0) goto La
            return r0
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext
    public boolean useDefaultBandwidthMeter() {
            r0 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r0.preferences
            boolean r0 = r0.useDefaultBandwidthMeter()
            return r0
    }
}
