package com.apple.android.music.playback.player.mediasource;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.OperationCanceledException;
import android.util.Base64;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.foothill.sinfs.MiniSinfsController;
import com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata;
import com.apple.android.music.playback.model.DownloadedMediaAssetNotFoundException;
import com.apple.android.music.playback.model.DownloadedMediaAssetReadPermissionException;
import com.apple.android.music.playback.model.DownloadedSinfExtractionException;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackData;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.util.PlaybackUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p067D1.C0767v;
import p118F9.C1357c;
import p195J3.C2454F;
import p292Nj.C4101g;
import p365R8.C5043b;
import p386S8.C5757f;
import p603dc.C18088c;
import p603dc.C18092g;
import p625ei.C18311f;
import p778n9.C20770d;
import p794o9.EnumC21144g;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAssetRequest extends Handler implements Runnable {
    private static final String APPLE_CAPTIVE_URL = "https://www.apple.com";
    protected static final int MESSAGE_POST_REQUEST_ASSETINFO_COMPLETE = 3;
    protected static final int MESSAGE_POST_REQUEST_ASSETINFO_ERROR = 4;
    private static final int MESSAGE_REQUEST_COMPLETE = 1;
    private static final int MESSAGE_REQUEST_ERROR = 2;
    private static final String TAG = "BaseAssetRequest";
    private final AssetRequestCallback callback;
    private final AssetFlavorSelector flavorSelector;
    final PlaybackLeaseManager leaseManager;
    private final InterfaceC24474a mediaApi;
    final PlayerMediaItem mediaItem;
    final MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    public static class RequestAssetUnhandledException extends Exception {
        public RequestAssetUnhandledException(Exception exc) {
            super(exc);
        }
    }

    public BaseAssetRequest(PlayerMediaItem playerMediaItem, MediaPlayerContext mediaPlayerContext, PlaybackLeaseManager playbackLeaseManager, AssetFlavorSelector assetFlavorSelector, Looper looper, AssetRequestCallback assetRequestCallback) {
        super(looper);
        this.mediaItem = playerMediaItem;
        this.playerContext = mediaPlayerContext;
        this.leaseManager = playbackLeaseManager;
        this.flavorSelector = assetFlavorSelector;
        this.callback = assetRequestCallback;
        this.mediaApi = MediaApiRepositoryHolder.getMediaApiWithHTTPCache();
    }

    private MediaAssetInfo assetInfoFromCachedData(long j10, String str, int i10) {
        MediaAssetInfo hlsAssetInfo = Objects.equals(str, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) ? MediaAssetCacheManager.getHlsAssetInfo(j10) : MediaAssetCacheManager.getAssetInfo(j10, i10, str);
        String.format("assetInfoFromCachedData() for title: %s, playbackStoreId: %d, returned mediaAssetInfo: %s", this.mediaItem.getTitle(), Long.valueOf(j10), hlsAssetInfo);
        return hlsAssetInfo;
    }

    private MediaAssetInfo createMediaAssetInfoWithCrabsConfiguration(long j10, String str, String str2, FastPlaybackData fastPlaybackData) {
        Objects.toString(fastPlaybackData);
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(j10, j10, str2, 3, 3, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF);
        mediaAssetInfo.setDownloadUrl(str);
        mediaAssetInfo.setMiniSinf(Base64.decode(fastPlaybackData.getMiniSinf(), 0));
        return mediaAssetInfo;
    }

    private MediaAssetInfo createMediaAssetInfoWithHlsConfiguration(long j10, String str, PlaybackStoreConfiguration playbackStoreConfiguration) {
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(j10, j10, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, 3, 7, MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH);
        mediaAssetInfo.setDownloadUrl(str);
        mediaAssetInfo.setKeyServerProtocolType("simplified");
        mediaAssetInfo.setKeyServerUrl(playbackStoreConfiguration.getLicenseServerUrl());
        mediaAssetInfo.setKeyCertUrl(playbackStoreConfiguration.getCertificateUrl());
        mediaAssetInfo.setFileExtension(".m3u8");
        return mediaAssetInfo;
    }

    private void fetchMiniSinfs(String str, Map<AssetTokenFlavor, String> map) {
        Map<String, String> miniSinfsByAdamId;
        Objects.toString(map);
        MiniSinfsMetadata miniSinfConfigBlocking = MiniSinfsController.getMiniSinfConfigBlocking();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<AssetTokenFlavor, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey().name());
        }
        if (arrayList.isEmpty() || (miniSinfsByAdamId = MiniSinfsController.getMiniSinfsBlocking(List.of(str), arrayList, miniSinfConfigBlocking).getMiniSinfsByAdamId(str)) == null) {
            return;
        }
        for (Map.Entry<String, String> entry : miniSinfsByAdamId.entrySet()) {
            FastPlaybackCache.INSTANCE.addMiniSinf(str, entry.getKey(), entry.getValue());
        }
    }

    private Map<AssetTokenFlavor, String> requestExtendedAssetUrls(PlayerMediaItem mediaItem) {
        MediaEntity[] data;
        Objects.toString(mediaItem);
        if (this.mediaApi != null) {
            System.currentTimeMillis();
            InterfaceC24474a mediaApi = this.mediaApi;
            C19981l.m26525g(mediaApi, "mediaApi");
            C19981l.m26525g(mediaItem, "mediaItem");
            C19981l.m26521c(Looper.getMainLooper().getThread(), Thread.currentThread());
            MediaApiResponse mediaApiResponse = (MediaApiResponse) C4101g.m6222d(C18311f.f58862a, new C18092g(mediaApi, mediaItem, null));
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && data.length != 0) {
                boolean z10 = false;
                MediaEntity mediaEntity = data[0];
                String id2 = mediaEntity.getId();
                Attributes attributes = mediaEntity.getAttributes();
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes != null && libraryAttributes.getIsDownloaded()) {
                    z10 = true;
                }
                Integer endPointType = libraryAttributes instanceof ItemLibraryAttributes ? ((ItemLibraryAttributes) libraryAttributes).getEndPointType() : null;
                int iIntValue = endPointType != null ? endPointType.intValue() : 3;
                if (id2 != null && !z10 && iIntValue == 3) {
                    Map<AssetTokenFlavor, String> extendedAssetUrls = attributes != null ? attributes.getExtendedAssetUrls() : null;
                    if (extendedAssetUrls != null && !extendedAssetUrls.isEmpty()) {
                        for (Map.Entry<AssetTokenFlavor, String> entry : extendedAssetUrls.entrySet()) {
                            FastPlaybackCache.INSTANCE.addAssetUrl(id2, entry.getKey().name(), entry.getValue());
                        }
                        mediaItem.getPlaybackStoreId();
                        System.currentTimeMillis();
                        return extendedAssetUrls;
                    }
                }
            }
        }
        return null;
    }

    public MediaAssetInfo assetInfoFromCache(long j10, String[] strArr, int i10) {
        String title = this.mediaItem.getTitle();
        String string = Arrays.toString(strArr);
        StringBuilder sb2 = new StringBuilder("assetInfoFromCache() title: ");
        sb2.append(title);
        sb2.append(", playbackStoreId: ");
        sb2.append(j10);
        sb2.append(", protectionType: ");
        sb2.append(i10);
        sb2.append(", sortedPreferredFlavors: ");
        sb2.append(string);
        for (String str : strArr) {
            MediaAssetInfo mediaAssetInfoAssetInfoFromCachedData = assetInfoFromCachedData(j10, str, i10);
            if (mediaAssetInfoAssetInfoFromCachedData != null) {
                String title2 = this.mediaItem.getTitle();
                StringBuilder sb3 = new StringBuilder("assetInfoFromCache() Asset found in cache for title: ");
                sb3.append(title2);
                sb3.append(", playbackStoreId: ");
                sb3.append(j10);
                sb3.append(", protectionType: ");
                sb3.append(i10);
                sb3.append(", foundFlavor: ");
                sb3.append(str);
                return mediaAssetInfoAssetInfoFromCachedData;
            }
        }
        String title3 = this.mediaItem.getTitle();
        StringBuilder sb4 = new StringBuilder("assetInfoFromCache() No asset found in cache for title: ");
        sb4.append(title3);
        sb4.append(", playbackStoreId: ");
        sb4.append(j10);
        return null;
    }

    public MediaAssetInfo assetInfoFromDownload(PlayerMediaItem playerMediaItem, int i10, int i11) throws IOException {
        return assetInfoFromDownload(playerMediaItem, i10, i11, false);
    }

    public MediaAssetInfo assetInfoFromFastPlaybackData(long j10, String str, PlaybackStoreConfiguration playbackStoreConfiguration) {
        FastPlaybackData fastPlaybackData = FastPlaybackCache.INSTANCE.getFastPlaybackData(Long.toString(j10), str);
        String assetUrl = fastPlaybackData.getAssetUrl();
        fastPlaybackData.getMiniSinf();
        if (assetUrl.isEmpty()) {
            return null;
        }
        boolean zEquals = str.equals(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS);
        boolean zIsHlsConfigurationValid = playbackStoreConfiguration.isHlsConfigurationValid();
        if (zEquals && zIsHlsConfigurationValid) {
            return createMediaAssetInfoWithHlsConfiguration(j10, assetUrl, playbackStoreConfiguration);
        }
        if (fastPlaybackData.isValid()) {
            return createMediaAssetInfoWithCrabsConfiguration(j10, assetUrl, str, fastPlaybackData);
        }
        fastPlaybackData.toString();
        return null;
    }

    public MediaAssetInfo assetInfoFromMediaApi(long j10, String[] strArr, PlaybackStoreConfiguration playbackStoreConfiguration) {
        Map<AssetTokenFlavor, String> mapRequestExtendedAssetUrls = requestExtendedAssetUrls(this.mediaItem);
        if (mapRequestExtendedAssetUrls == null) {
            return null;
        }
        boolean z10 = false;
        for (String str : strArr) {
            if (!Objects.equals(str, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) && !z10) {
                fetchMiniSinfs(this.mediaItem.getPlaybackStoreId(), mapRequestExtendedAssetUrls);
                z10 = true;
            }
            MediaAssetInfo mediaAssetInfoAssetInfoFromFastPlaybackData = assetInfoFromFastPlaybackData(j10, str, playbackStoreConfiguration);
            if (mediaAssetInfoAssetInfoFromFastPlaybackData != null) {
                mediaAssetInfoAssetInfoFromFastPlaybackData.toString();
                return mediaAssetInfoAssetInfoFromFastPlaybackData;
            }
        }
        return null;
    }

    public void checkCaptivePortal() throws NetworkConnectionDeniedException {
        if (!this.playerContext.pingAppleCaptivePortal() && !this.playerContext.isHostReachable(APPLE_CAPTIVE_URL)) {
            throw new NetworkConnectionDeniedException("Checking captive portal, Host is unreachable with current settings ");
        }
    }

    public void fetchAudioAnalysisIfAvailable(PlayerMediaItem playerMediaItem) {
        Thread.currentThread().getName();
        if (C20770d.f67450d == null) {
            C20770d.f67450d = new C20770d();
        }
        C20770d c20770d = C20770d.f67450d;
        C19981l.m26522d(c20770d);
        c20770d.m27366d(Collections.singletonList(playerMediaItem.getSubscriptionStoreId()), EnumC21144g.PLAYBACK);
    }

    public long getPlaybackStoreId(PlayerMediaItem playerMediaItem) throws IOException {
        try {
            return Long.parseLong(playerMediaItem.getPlaybackStoreId());
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }

    public String[] getPreferredFlavors() {
        return this.flavorSelector.preferredFlavorsForMediaItem(this.mediaItem);
    }

    public int getSubscriptionStatusForCurrentUser() throws IOException {
        String strM2282a;
        long jM3864b = C2454F.m3864b();
        try {
            ArrayList arrayListM16346a = C0767v.m1394e().m26796h().f65953b.m16346a();
            arrayListM16346a.size();
            int i10 = -1;
            for (int i11 = 0; i11 < arrayListM16346a.size(); i11++) {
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
                    String.format("getSubscriptionStatus() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s ", lValueOf, numValueOf, strM2282a);
                    i10 = i12;
                }
            }
            return i10;
        } catch (C5043b e10) {
            e10.toString();
            throw new IOException("Error getting subscription status. " + e10);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            this.callback.onAssetRequestComplete(this.mediaItem, (MediaAssetInfo) message.obj);
            return;
        }
        if (i10 == 2) {
            this.callback.onAssetRequestError(this.mediaItem, (IOException) message.obj);
        } else if (i10 == 3) {
            this.callback.onPostAssetRequestComplete(this.mediaItem, (MediaAssetInfo) message.obj);
        } else {
            if (i10 != 4) {
                return;
            }
            this.callback.onPostAssetRequestError(this.mediaItem, (Exception) message.obj);
        }
    }

    public boolean isCellularDataSaverEnabled() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        if (this.playerContext.isConnectedToWifi() || !mediaPlaybackPreferences.isCellularDataSaverEnabled()) {
            return mediaPlaybackPreferences.isDebugBuild() && mediaPlaybackPreferences.isForceCellularDataSaverEnabled();
        }
        return true;
    }

    public void postRequestAsset(MediaAssetInfo mediaAssetInfo) {
        obtainMessage(3, mediaAssetInfo).sendToTarget();
    }

    public abstract MediaAssetInfo requestAsset() throws IOException;

    public void requestLease() throws IOException {
        requestLease(true);
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        System.currentTimeMillis();
        MediaAssetInfo mediaAssetInfoRequestAsset = null;
        try {
            mediaAssetInfoRequestAsset = requestAsset();
            obtainMessage(1, mediaAssetInfoRequestAsset).sendToTarget();
            System.currentTimeMillis();
        } catch (OperationCanceledException unused) {
        } catch (IOException e10) {
            obtainMessage(2, e10).sendToTarget();
        } catch (Exception e11) {
            C18088c.m24076c(new RequestAssetUnhandledException(e11));
            throw e11;
        }
        if (mediaAssetInfoRequestAsset != null) {
            postRequestAsset(mediaAssetInfoRequestAsset);
        }
        System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    public boolean shouldWaitForLease(boolean z10, boolean z11) {
        String strM2282a;
        long jM3864b = C2454F.m3864b();
        try {
            ArrayList arrayListM16346a = C0767v.m1394e().m26796h().f65953b.m16346a();
            arrayListM16346a.size();
            boolean z12 = true;
            for (int i10 = 0; i10 < arrayListM16346a.size(); i10++) {
                C5757f c5757f = (C5757f) arrayListM16346a.get(i10);
                long j10 = c5757f.f19431a;
                if (j10 == jM3864b) {
                    Long lValueOf = Long.valueOf(j10);
                    int i11 = c5757f.f19432b;
                    Integer numValueOf = Integer.valueOf(i11);
                    if (i11 == 0) {
                        strM2282a = "kFPSubscriptionInitialState";
                    } else if (i11 == 1) {
                        strM2282a = "kFPSubscriptionCanStreamContent";
                    } else if (i11 == 2) {
                        strM2282a = "kFPSubscriptionCanPlayContent";
                    } else if (i11 == 3) {
                        strM2282a = "kFPSubscriptionCanStreamAndPlayContent";
                    } else if (i11 == 4) {
                        strM2282a = "kFPSubscriptionCanPlayContentButExpired";
                    } else if (i11 == 8) {
                        strM2282a = "kFPSubscriptionHasBeenCleaned";
                    } else {
                        strM2282a = i11 == 9 ? "kFPSubscriptionHasBeenRemoved" : C1357c.m2282a(i11, "Unknown Subscription State: ");
                    }
                    String.format("shouldWaitForLease() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s", lValueOf, numValueOf, strM2282a);
                    if (i11 == 0) {
                        z12 = true;
                    } else if (i11 != 1) {
                        if (i11 == 2) {
                            if (!z10 && !z11) {
                                z12 = true;
                            }
                        } else if (i11 == 3) {
                        }
                        z12 = false;
                    } else if (!this.leaseManager.isCurrentLeaseExpired() || z11) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                }
            }
            return z12;
        } catch (C5043b e10) {
            e10.toString();
            return true;
        }
    }

    public void throwIfAgeVerificationNeeded() throws ErrorConditionException {
        long ageVerificationExpirationDate = this.playerContext.getAgeVerificationExpirationDate();
        if (this.mediaItem.isExplicitContent() && 0 <= ageVerificationExpirationDate && ageVerificationExpirationDate < System.currentTimeMillis()) {
            throw new ErrorConditionException("PLAYBACK_ERRORCODE_AGE_VERIFICATION_REQUIRED", 3770);
        }
    }

    public MediaAssetInfo assetInfoFromDownload(PlayerMediaItem playerMediaItem, int i10, int i11, boolean z10) throws IOException {
        String str;
        String.format("assetInfoFromDownload() title: %s, playbackStoreId: %s, endpointType: %d, protectionType: %d, isRetry: %b", playerMediaItem.getTitle(), playerMediaItem.getPlaybackStoreId(), Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10));
        String downloadMediaAssetUrl = playerMediaItem.getDownloadMediaAssetUrl();
        if (downloadMediaAssetUrl == null || downloadMediaAssetUrl.isEmpty()) {
            String title = playerMediaItem.getTitle();
            String playbackStoreId = playerMediaItem.getPlaybackStoreId();
            StringBuilder sb2 = new StringBuilder("assetInfoFromDownload() downloadMediaAssetUrl is null or empty for title: ");
            sb2.append(title);
            sb2.append(", playbackStoreId: ");
            sb2.append(playbackStoreId);
            sb2.append(",  ");
            return null;
        }
        Uri uri = Uri.parse(downloadMediaAssetUrl);
        if (!PlaybackUtil.isFileUri(uri)) {
            C0087m.m226b("assetInfoFromDownload() invalid scheme for title: ", playerMediaItem.getTitle(), ", playbackStoreId: ", playerMediaItem.getPlaybackStoreId(), ",  assetUrl: ").append(downloadMediaAssetUrl);
            return null;
        }
        String path = uri.getPath();
        if (path == null) {
            String.format("assetInfoFromDownload() assetUriPath is null for title: %s, playbackStoreId: %s,  assetUri: %s", playerMediaItem.getTitle(), playerMediaItem.getPlaybackStoreId(), uri);
            C18088c.m24076c(new DownloadedMediaAssetNotFoundException(playerMediaItem, 3));
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            C0087m.m226b("assetInfoFromDownload() file does not exists for title: ", playerMediaItem.getTitle(), ", playbackStoreId: ", playerMediaItem.getPlaybackStoreId(), ",  assetUriPath: ").append(path);
            C18088c.m24076c(new DownloadedMediaAssetNotFoundException(playerMediaItem, 3));
            return null;
        }
        if (!file.canRead()) {
            uri.getPath();
            C18088c.m24076c(new DownloadedMediaAssetReadPermissionException(playerMediaItem, 3));
            return null;
        }
        int downloadMediaAssetType = playerMediaItem.getDownloadMediaAssetType();
        long playbackStoreId2 = getPlaybackStoreId(playerMediaItem);
        if (downloadMediaAssetType == 2) {
            str = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS;
        } else {
            str = playerMediaItem.getType() == 1 ? MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE : MediaAssetFlavorType.FLAVOR_TYPE_VIDEO_720P;
        }
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(playbackStoreId2, playbackStoreId2, str, i10, downloadMediaAssetType == 2 ? 7 : i11, MediaAssetInfo.MediaAssetInfoType.DOWNLOADED);
        mediaAssetInfo.setDownloadUrl(Uri.fromFile(file).toString());
        mediaAssetInfo.setFileSize(file.length());
        if (downloadMediaAssetType == 1) {
            try {
                new SinfExtractor(file).extractSinfs(mediaAssetInfo);
            } catch (Exception e10) {
                if (!z10) {
                    return assetInfoFromDownload(playerMediaItem, i10, i11, true);
                }
                C18088c.m24076c(new DownloadedSinfExtractionException(playerMediaItem, e10.getMessage()));
                return null;
            }
        } else if (downloadMediaAssetType == 2) {
            mediaAssetInfo.setKeyCertUrl("https://s.mzstatic.com/skdtool_2021_certbundle.bin");
            mediaAssetInfo.setKeyServerUrl("https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps");
            mediaAssetInfo.setKeyServerProtocolType("simplified");
        }
        mediaAssetInfo.toString();
        return mediaAssetInfo;
    }

    public void requestLease(boolean z10) throws IOException {
        if (this.playerContext.shouldUseLeaseForSubscriptionPlayback()) {
            if (!this.leaseManager.shouldForceLeaseAcquisition() && getSubscriptionStatusForCurrentUser() != 0) {
                this.leaseManager.requestLeaseAsync(this.mediaItem.getPlaybackStoreId(), null);
                return;
            }
            if (!z10) {
                this.leaseManager.requestLeaseAsync(this.mediaItem.getPlaybackStoreId(), null);
                return;
            }
            try {
                this.leaseManager.requestLeaseAwait(this.mediaItem.getPlaybackStoreId());
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }
}
