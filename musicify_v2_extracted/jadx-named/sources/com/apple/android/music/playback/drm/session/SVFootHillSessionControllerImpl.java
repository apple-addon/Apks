package com.apple.android.music.playback.drm.session;

import ai.C8541r;
import com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.drm.cache.DrmCache;
import com.apple.android.music.playback.drm.cache.PlayerDrmCache;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.model.CertificateData;
import com.apple.android.music.playback.drm.network.DrmNetworking;
import com.apple.android.music.playback.drm.network.DrmNetworkingFactory;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl;
import com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0087m;
import p118F9.C1364j;
import p134G4.C1505A;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2495e;
import p196J4.C2802w1;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010!\u001a\u00020\"H\u0016J0\u0010#\u001a\u00020$2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010%\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010'\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0016J\u001e\u0010-\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010.J*\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020\"H\u0016JP\u00104\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00107\u001a\u00020\"H\u0096@¢\u0006\u0002\u00108JH\u00104\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u00109J\n\u0010:\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010;\u001a\u0004\u0018\u00010\u001e2\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010=\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010>\u001a\u00020$2\u0006\u00100\u001a\u00020\u0011H\u0016J\u0010\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020\u0011H\u0016J\b\u0010A\u001a\u00020$H\u0016J\b\u0010B\u001a\u00020\u0011H\u0016J\u0012\u0010C\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020\u0011H\u0002J(\u0010D\u001a\u00020$2\u0006\u00100\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u0010F\u001a\u00020\"H\u0002J,\u0010G\u001a\u0004\u0018\u00010\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020\"H\u0002J\u0012\u0010H\u001a\u0004\u0018\u00010\u001e2\u0006\u00103\u001a\u00020\"H\u0002J\u0010\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u001eH\u0002J\u0018\u0010K\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u0011H\u0002J\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110M2\u0006\u0010@\u001a\u00020\u0011H\u0002J\u0010\u0010N\u001a\u00020$2\u0006\u00100\u001a\u00020\u0011H\u0002J\u0010\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020 H\u0002JX\u0010Q\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\"2\b\u00102\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010SJN\u0010T\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\"H\u0082@¢\u0006\u0002\u00108J\u0018\u0010U\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u001cH\u0002J\u0010\u0010W\u001a\u00020$2\u0006\u0010+\u001a\u00020\u0011H\u0002J\u001a\u0010X\u001a\u00020$2\u0006\u0010J\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010Y\u001a\u00020$2\u0006\u0010J\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;", "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "leaseManager", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "footHillLibraryPtr", "Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;", "drmCache", "Lcom/apple/android/music/playback/drm/cache/DrmCache;", "drmNetworking", "Lcom/apple/android/music/playback/drm/network/DrmNetworking;", "playbackStoreConfiguration", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED", "", "assetCertificateUrl", "radioCertificateUrl", "sharedLicenseKeyServerUrl", "sharedLicenseKeyUri", "certificateUrlToCertificateData", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "assetIdLicenseKeyUriToLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "expiredLicenseKeyHashToNewLicenseKeyData", "", "hasInitAssetUrls", "", "saveInitAssetUrls", "", "licenseServerUrl", "getAssetCertificateUrl", "getRadioCertificateUrl", "getSharedLicenseKeyServerUrl", "getSharedLicenseKeyUri", "hasValidCertificateData", "certificateUrl", "keyVersion", "provisionCertificate", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasValidLocalLicenseKey", "assetId", "keyUri", "licenseKeyDir", "canUseOfflineKey", "provisionLicenseKey", "licenseKeyUri", "keyServerProtocol", "ignoreCache", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkExpiredDecryptionKeys", "obtainNewLicense", "key", "hasNewLicense", "releaseSource", "clear", "assetIdLicenseKeyUri", "release", "toString", "getCertificate", "prepareLeaseOrThrow", "certificate", "hasValidLocalData", "getValidLocalLicenseKeyData", "getSharedLicenseKeyData", "isLicenseScheduledForRefresh", "licenseKeyData", "composeLicenseDataMapKey", "decomposeLicenseDataMapKey", "Lkotlin/Pair;", "clearKeysInMemory", "removeExpiredKeysIfAvailable", "keyHashCode", "prepareLicenseKeyData", "isOfflineKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLicenseKeyDataFromNetwork", "writeCertificateToMemoryAndCache", "certData", "clearCertificateFromMemoryAndCache", "writeLicenseKeyDataToDirectory", "clearLicenseKeyDataFromCache", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SVFootHillSessionControllerImpl implements SVFootHillSessionController {
    private final String TAG;
    private final double TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED;
    private String assetCertificateUrl;
    private final ConcurrentHashMap<String, LicenseKeyData> assetIdLicenseKeyUriToLicenseKeyData;
    private final ConcurrentHashMap<String, CertificateData> certificateUrlToCertificateData;
    private final DrmCache drmCache;
    private final DrmNetworking drmNetworking;
    private final ConcurrentHashMap<Integer, LicenseKeyData> expiredLicenseKeyHashToNewLicenseKeyData;
    private final SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr footHillLibraryPtr;
    private final PlaybackLeaseManager leaseManager;
    private final PlaybackStoreConfiguration playbackStoreConfiguration;
    private final MediaPlayerContext playerContext;
    private String radioCertificateUrl;
    private String sharedLicenseKeyServerUrl;
    private String sharedLicenseKeyUri;

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", m24904f = "SVFootHillSessionControllerImpl.kt", m24905l = {573}, m24906m = "fetchLicenseKeyDataFromNetwork")
    public static final class C134641 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C134641(Continuation<? super C134641> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SVFootHillSessionControllerImpl.this.fetchLicenseKeyDataFromNetwork(null, null, null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$prepareLicenseKeyData$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", m24904f = "SVFootHillSessionControllerImpl.kt", m24905l = {519}, m24906m = "prepareLicenseKeyData")
    public static final class C134651 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C134651(Continuation<? super C134651> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SVFootHillSessionControllerImpl.this.prepareLicenseKeyData(null, null, null, null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionCertificate$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", m24904f = "SVFootHillSessionControllerImpl.kt", m24905l = {99}, m24906m = "provisionCertificate")
    public static final class C134661 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C134661(Continuation<? super C134661> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SVFootHillSessionControllerImpl.this.provisionCertificate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionLicenseKey$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", m24904f = "SVFootHillSessionControllerImpl.kt", m24905l = {C13449BR.friendsSetting, C13449BR.heroImageUrl, C13449BR.hometown}, m24906m = "provisionLicenseKey")
    public static final class C134671 extends AbstractC18775c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C134671(Continuation<? super C134671> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SVFootHillSessionControllerImpl.this.provisionLicenseKey(null, null, null, null, null, null, null, false, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVFootHillSessionControllerImpl(MediaPlayerContext playerContext) {
        this(playerContext, null, null, null, null, null, 62, null);
        C19981l.m26525g(playerContext, "playerContext");
    }

    private final void clearCertificateFromMemoryAndCache(String certificateUrl) {
        this.certificateUrlToCertificateData.remove(certificateUrl);
        if (C19981l.m26521c(certificateUrl, this.assetCertificateUrl)) {
            this.drmCache.clearAssetCertificateData();
        } else if (C19981l.m26521c(certificateUrl, this.radioCertificateUrl)) {
            this.drmCache.clearRadioCertificateData();
        }
    }

    private final void clearKeysInMemory(String assetId) {
        Iterator<Map.Entry<String, LicenseKeyData>> it = this.assetIdLicenseKeyUriToLicenseKeyData.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            LicenseKeyData licenseKeyData = this.assetIdLicenseKeyUriToLicenseKeyData.get(key);
            if (licenseKeyData != null && C1732w.m2973E(key, assetId, false)) {
                removeExpiredKeysIfAvailable(licenseKeyData.getKey().hashCode());
                this.assetIdLicenseKeyUriToLicenseKeyData.remove(key);
            }
        }
    }

    private final void clearLicenseKeyDataFromCache(LicenseKeyData licenseKeyData) {
        if (C19981l.m26521c(licenseKeyData.getKeyUri(), this.sharedLicenseKeyUri)) {
            this.drmCache.clearSharedLicenseKeyData();
        } else {
            this.drmCache.clearContentLicenseKeyData(licenseKeyData.getAssetId());
        }
    }

    private final String composeLicenseDataMapKey(String assetId, String keyUri) {
        return C2495e.m3980a(assetId, "__", keyUri);
    }

    private final Pair<String, String> decomposeLicenseDataMapKey(String assetIdLicenseKeyUri) {
        List listM2870a0 = C1708A.m2870a0(assetIdLicenseKeyUri, new String[]{"__"}, 6);
        if (listM2870a0.size() == 2) {
            return new Pair<>((String) listM2870a0.get(0), (String) listM2870a0.get(1));
        }
        throw new IllegalArgumentException("decomposeLicenseDataMapKey() invalid parameter: ".concat(assetIdLicenseKeyUri));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object fetchLicenseKeyDataFromNetwork(java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r27) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.fetchLicenseKeyDataFromNetwork(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String getCertificate(String certificateUrl) throws DrmCertificateException {
        CertificateData radioCertificateData = this.certificateUrlToCertificateData.get(certificateUrl);
        if (radioCertificateData == null) {
            if (C19981l.m26521c(certificateUrl, this.assetCertificateUrl)) {
                radioCertificateData = this.drmCache.readAssetCertificateData();
                if (radioCertificateData != null) {
                    this.certificateUrlToCertificateData.put(certificateUrl, radioCertificateData);
                }
            } else if (C19981l.m26521c(certificateUrl, this.radioCertificateUrl)) {
                radioCertificateData = this.drmCache.readRadioCertificateData();
                if (radioCertificateData != null) {
                    this.certificateUrlToCertificateData.put(certificateUrl, radioCertificateData);
                }
            } else {
                radioCertificateData = null;
            }
        }
        if (radioCertificateData != null) {
            return radioCertificateData.getCertificate();
        }
        return null;
    }

    private final LicenseKeyData getSharedLicenseKeyData(boolean canUseOfflineKey) throws DrmLicenseKeyException {
        String str = this.sharedLicenseKeyUri;
        if (str != null && str.length() != 0) {
            String strComposeLicenseDataMapKey = composeLicenseDataMapKey("0", str);
            LicenseKeyData sharedLicenseKeyData = this.assetIdLicenseKeyUriToLicenseKeyData.get(strComposeLicenseDataMapKey);
            if (sharedLicenseKeyData == null) {
                sharedLicenseKeyData = this.drmCache.readSharedLicenseKeyData();
            }
            if (sharedLicenseKeyData != null && sharedLicenseKeyData.isOffline() && canUseOfflineKey) {
                if (!this.assetIdLicenseKeyUriToLicenseKeyData.containsKey(strComposeLicenseDataMapKey)) {
                    this.assetIdLicenseKeyUriToLicenseKeyData.put(strComposeLicenseDataMapKey, sharedLicenseKeyData);
                }
                return sharedLicenseKeyData;
            }
            if (sharedLicenseKeyData != null && !sharedLicenseKeyData.requiresRefresh()) {
                this.assetIdLicenseKeyUriToLicenseKeyData.put(strComposeLicenseDataMapKey, sharedLicenseKeyData);
                return sharedLicenseKeyData;
            }
        }
        return null;
    }

    private final LicenseKeyData getValidLocalLicenseKeyData(String assetId, String keyUri, String licenseKeyDir, boolean canUseOfflineKey) throws DrmLicenseKeyException {
        if (C19981l.m26521c(keyUri, this.sharedLicenseKeyUri)) {
            return getSharedLicenseKeyData(canUseOfflineKey);
        }
        String strComposeLicenseDataMapKey = composeLicenseDataMapKey(assetId, keyUri);
        LicenseKeyData contentLicenseKeyData = this.assetIdLicenseKeyUriToLicenseKeyData.get(strComposeLicenseDataMapKey);
        if (contentLicenseKeyData == null) {
            contentLicenseKeyData = canUseOfflineKey ? this.drmCache.readContentLicenseKeyData(assetId, licenseKeyDir) : null;
        }
        if (contentLicenseKeyData != null && !C19981l.m26521c(contentLicenseKeyData.getKeyUri(), keyUri)) {
            contentLicenseKeyData.getKeyUri();
            contentLicenseKeyData.getAssetId();
            return null;
        }
        if (contentLicenseKeyData != null && contentLicenseKeyData.isOffline() && canUseOfflineKey) {
            return contentLicenseKeyData;
        }
        if (contentLicenseKeyData != null && !contentLicenseKeyData.requiresRefresh()) {
            this.assetIdLicenseKeyUriToLicenseKeyData.put(strComposeLicenseDataMapKey, contentLicenseKeyData);
            return contentLicenseKeyData;
        }
        if (contentLicenseKeyData != null) {
            contentLicenseKeyData.requiresRefresh();
        }
        return null;
    }

    private final boolean isLicenseScheduledForRefresh(LicenseKeyData licenseKeyData) {
        return C19981l.m26521c(this.expiredLicenseKeyHashToNewLicenseKeyData.get(Integer.valueOf(licenseKeyData.getKey().hashCode())), LicenseKeyData.INSTANCE.getEMPTY_LICENSE_KEY_DATA());
    }

    private final void prepareLeaseOrThrow(String assetId, String certificate, String licenseKeyUri, boolean hasValidLocalData) {
        this.playerContext.shouldUseLeaseForSubscriptionPlayback();
        if (this.playbackStoreConfiguration.shouldAcquireLeaseFromLicense() || C19981l.m26521c(licenseKeyUri, this.sharedLicenseKeyUri) || !this.playerContext.shouldUseLeaseForSubscriptionPlayback()) {
            return;
        }
        if (!((this.playerContext.getPlaybackStoreConfiguration().hasValidFairplaySubscriptionStatus() && hasValidLocalData) ? false : true)) {
            this.leaseManager.requestLeaseAsync(assetId, null);
            return;
        }
        try {
            if (this.leaseManager.requestLeaseAwait(assetId)) {
            } else {
                throw new DrmLicenseKeyException(-84, "Unable to prepare Lease", null, 4, null);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof NetworkConnectionDeniedException)) {
                throw new DrmLicenseKeyException(-1, C1364j.m2297c("Unable to prepare Lease msg. ", e10.getMessage(), "."), e10);
            }
            throw new DrmLicenseKeyException(-100, C1364j.m2297c("Unable to prepare Lease msg. ", e10.getMessage(), "."), e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object prepareLicenseKeyData(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, Continuation<? super LicenseKeyData> continuation) throws DrmLicenseKeyException {
        C134651 c134651;
        String str9;
        SVFootHillSessionControllerImpl sVFootHillSessionControllerImpl;
        T t9;
        String str10;
        C19964F c19964f;
        C19964F c19964f2;
        if (continuation instanceof C134651) {
            c134651 = (C134651) continuation;
            int i10 = c134651.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c134651.label = i10 - Integer.MIN_VALUE;
            } else {
                c134651 = new C134651(continuation);
            }
        } else {
            c134651 = new C134651(continuation);
        }
        C134651 c134652 = c134651;
        Object obj = c134652.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c134652.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            String strComposeLicenseDataMapKey = C19981l.m26521c(str3, this.sharedLicenseKeyUri) ? composeLicenseDataMapKey("0", str3) : composeLicenseDataMapKey(str, str3);
            C19964F c19964f3 = new C19964F();
            c134652.L$0 = this;
            str9 = str8;
            c134652.L$1 = str9;
            c134652.L$2 = strComposeLicenseDataMapKey;
            c134652.L$3 = c19964f3;
            c134652.L$4 = c19964f3;
            c134652.label = 1;
            Object objFetchLicenseKeyDataFromNetwork = fetchLicenseKeyDataFromNetwork(str, str2, str3, str4, str5, str6, str7, z10, c134652);
            if (objFetchLicenseKeyDataFromNetwork == enumC18475a) {
                return enumC18475a;
            }
            sVFootHillSessionControllerImpl = this;
            t9 = objFetchLicenseKeyDataFromNetwork;
            str10 = strComposeLicenseDataMapKey;
            c19964f = c19964f3;
            c19964f2 = c19964f;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = (C19964F) c134652.L$4;
            c19964f2 = (C19964F) c134652.L$3;
            str10 = (String) c134652.L$2;
            String str11 = (String) c134652.L$1;
            sVFootHillSessionControllerImpl = (SVFootHillSessionControllerImpl) c134652.L$0;
            C8541r.m11034b(obj);
            str9 = str11;
            t9 = obj;
        }
        c19964f.f64587a = t9;
        LicenseKeyData licenseKeyData = sVFootHillSessionControllerImpl.assetIdLicenseKeyUriToLicenseKeyData.get(str10);
        if (licenseKeyData != null) {
            c19964f2.f64587a = ((LicenseKeyData) c19964f2.f64587a).copyWithPreviousLicenseKeyData(licenseKeyData);
            sVFootHillSessionControllerImpl.expiredLicenseKeyHashToNewLicenseKeyData.put(new Integer(licenseKeyData.getKey().hashCode()), (LicenseKeyData) c19964f2.f64587a);
            if (licenseKeyData.isOffline()) {
                sVFootHillSessionControllerImpl.clearLicenseKeyDataFromCache(licenseKeyData);
            }
        }
        if (((LicenseKeyData) c19964f2.f64587a).isOffline()) {
            sVFootHillSessionControllerImpl.writeLicenseKeyDataToDirectory((LicenseKeyData) c19964f2.f64587a, str9);
        } else {
            sVFootHillSessionControllerImpl.assetIdLicenseKeyUriToLicenseKeyData.put(str10, (LicenseKeyData) c19964f2.f64587a);
        }
        T t10 = c19964f2.f64587a;
        Objects.toString(licenseKeyData);
        Objects.toString(t10);
        return c19964f2.f64587a;
    }

    private final void removeExpiredKeysIfAvailable(int keyHashCode) {
        LicenseKeyData licenseKeyData;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Integer numValueOf = Integer.valueOf(keyHashCode);
        while (linkedHashSet.add(numValueOf) && (licenseKeyData = this.expiredLicenseKeyHashToNewLicenseKeyData.get(numValueOf)) != null && !licenseKeyData.equals(LicenseKeyData.INSTANCE.getEMPTY_LICENSE_KEY_DATA())) {
            int iHashCode = licenseKeyData.getKey().hashCode();
            this.expiredLicenseKeyHashToNewLicenseKeyData.remove(numValueOf);
            numValueOf = Integer.valueOf(iHashCode);
        }
    }

    private final void writeCertificateToMemoryAndCache(String certificateUrl, CertificateData certData) throws DrmCertificateException {
        this.certificateUrlToCertificateData.put(certificateUrl, certData);
        if (C19981l.m26521c(certificateUrl, this.assetCertificateUrl)) {
            this.drmCache.writeAssetCertificateData(certData);
        } else if (C19981l.m26521c(certificateUrl, this.radioCertificateUrl)) {
            this.drmCache.writeRadioCertificateData(certData);
        }
    }

    private final void writeLicenseKeyDataToDirectory(LicenseKeyData licenseKeyData, String licenseKeyDir) throws DrmLicenseKeyException {
        if (!C19981l.m26521c(licenseKeyData.getKeyUri(), this.sharedLicenseKeyUri)) {
            this.drmCache.writeContentLicenseKeyData(licenseKeyData, licenseKeyData.getAssetId(), licenseKeyDir);
            return;
        }
        this.drmCache.writeSharedLicenseKeyData(licenseKeyData);
        this.assetIdLicenseKeyUriToLicenseKeyData.put(composeLicenseDataMapKey("0", licenseKeyData.getKeyUri()), licenseKeyData);
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public LicenseKeyData checkExpiredDecryptionKeys() {
        for (Map.Entry<String, LicenseKeyData> entry : this.assetIdLicenseKeyUriToLicenseKeyData.entrySet()) {
            LicenseKeyData value = entry.getValue();
            if (value.getSourceReleasedTimeMillis() > 0 && value.requiresRefresh()) {
                value.getAssetId();
                value.getSourceReleasedTimeMillis();
                clear(entry.getKey());
            } else if (value.getSourceReleasedTimeMillis() > 0 && value.getRenewAfterInSecs() < 0) {
                value.getAssetId();
                value.getSourceReleasedTimeMillis();
                clear(entry.getKey());
            } else if (value.isSourceReleasedTimeAfterHrs(this.TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED)) {
                value.getAssetId();
                clear(entry.getKey());
            } else if (value.requiresRefresh() || value.isUpForDailyUpdate()) {
                if (!this.expiredLicenseKeyHashToNewLicenseKeyData.containsKey(Integer.valueOf(value.getKey().hashCode()))) {
                    value.getAssetId();
                    this.expiredLicenseKeyHashToNewLicenseKeyData.put(Integer.valueOf(value.getKey().hashCode()), LicenseKeyData.INSTANCE.getEMPTY_LICENSE_KEY_DATA());
                    return value;
                }
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void clear(String assetIdLicenseKeyUri) {
        C19981l.m26525g(assetIdLicenseKeyUri, "assetIdLicenseKeyUri");
        String strComponent1 = decomposeLicenseDataMapKey(assetIdLicenseKeyUri).component1();
        this.footHillLibraryPtr.clear(strComponent1);
        clearKeysInMemory(strComponent1);
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public String getAssetCertificateUrl() {
        return this.assetCertificateUrl;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public String getRadioCertificateUrl() {
        return this.radioCertificateUrl;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public String getSharedLicenseKeyServerUrl() {
        return this.sharedLicenseKeyServerUrl;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public String getSharedLicenseKeyUri() {
        return this.sharedLicenseKeyUri;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasInitAssetUrls() {
        String str;
        String str2;
        String str3;
        String str4 = this.assetCertificateUrl;
        return (str4 == null || str4.length() == 0 || (str = this.radioCertificateUrl) == null || str.length() == 0 || (str2 = this.sharedLicenseKeyServerUrl) == null || str2.length() == 0 || (str3 = this.sharedLicenseKeyUri) == null || str3.length() == 0) ? false : true;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasNewLicense(String key) {
        C19981l.m26525g(key, "key");
        return obtainNewLicense(key) != null;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasValidCertificateData(String certificateUrl, String keyVersion) throws DrmCertificateException {
        C19981l.m26525g(certificateUrl, "certificateUrl");
        C19981l.m26525g(keyVersion, "keyVersion");
        String certificate = getCertificate(certificateUrl);
        return (certificate == null || certificate.length() == 0 || !this.footHillLibraryPtr.isCertificateValid(certificate, keyVersion)) ? false : true;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasValidLocalLicenseKey(String assetId, String keyUri, String licenseKeyDir, boolean canUseOfflineKey) throws DrmLicenseKeyException {
        C19981l.m26525g(assetId, "assetId");
        C19981l.m26525g(keyUri, "keyUri");
        LicenseKeyData validLocalLicenseKeyData = getValidLocalLicenseKeyData(assetId, keyUri, licenseKeyDir, canUseOfflineKey);
        return (validLocalLicenseKeyData == null || validLocalLicenseKeyData.getKey().length() <= 0 || validLocalLicenseKeyData.requiresRefresh()) ? false : true;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public LicenseKeyData obtainNewLicense(String key) {
        C19981l.m26525g(key, "key");
        LicenseKeyData licenseKeyData = this.expiredLicenseKeyHashToNewLicenseKeyData.get(Integer.valueOf(key.hashCode()));
        LicenseKeyData licenseKeyDataCopy = null;
        while (licenseKeyData != null && !licenseKeyData.equals(LicenseKeyData.INSTANCE.getEMPTY_LICENSE_KEY_DATA())) {
            licenseKeyDataCopy = licenseKeyData.copy((8191 & 1) != 0 ? licenseKeyData.assetId : null, (8191 & 2) != 0 ? licenseKeyData.serverUrl : null, (8191 & 4) != 0 ? licenseKeyData.keyUri : null, (8191 & 8) != 0 ? licenseKeyData.key : null, (8191 & 16) != 0 ? licenseKeyData.keyServerProtocol : null, (8191 & 32) != 0 ? licenseKeyData.keyFormatVersion : null, (8191 & 64) != 0 ? licenseKeyData.certificateUrl : null, (8191 & 128) != 0 ? licenseKeyData.isOffline : false, (8191 & 256) != 0 ? licenseKeyData.renewAfterInSecs : 0L, (8191 & 512) != 0 ? licenseKeyData.creationTimeInMillis : 0L, (8191 & 1024) != 0 ? licenseKeyData.expiryTimeInMillis : 0L, (8191 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? licenseKeyData.sourceReleasedTimeMillis : 0L, (8191 & 4096) != 0 ? licenseKeyData.previousLicenseKeyData : null);
            licenseKeyData = this.expiredLicenseKeyHashToNewLicenseKeyData.get(Integer.valueOf(licenseKeyData.getKey().hashCode()));
        }
        if (licenseKeyDataCopy == null || licenseKeyDataCopy.requiresRefresh()) {
            return null;
        }
        return licenseKeyDataCopy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public Object provisionCertificate(String str, String str2, Continuation<? super CertificateData> continuation) throws DrmCertificateException {
        C134661 c134661;
        if (continuation instanceof C134661) {
            c134661 = (C134661) continuation;
            int i10 = c134661.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c134661.label = i10 - Integer.MIN_VALUE;
            } else {
                c134661 = new C134661(continuation);
            }
        } else {
            c134661 = new C134661(continuation);
        }
        Object certificateData = c134661.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c134661.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(certificateData);
                String certificate = getCertificate(str);
                if (certificate != null && certificate.length() != 0 && this.footHillLibraryPtr.isCertificateValid(certificate, str2)) {
                    return new CertificateData(certificate);
                }
                clearCertificateFromMemoryAndCache(str);
                DrmNetworking drmNetworking = this.drmNetworking;
                c134661.L$0 = this;
                c134661.L$1 = str;
                c134661.L$2 = str2;
                c134661.label = 1;
                certificateData = drmNetworking.getCertificateData(str, c134661);
                if (certificateData == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c134661.L$2;
                str = (String) c134661.L$1;
                this = (SVFootHillSessionControllerImpl) c134661.L$0;
                C8541r.m11034b(certificateData);
            }
            CertificateData certificateData2 = (CertificateData) certificateData;
            String str3 = this.TAG;
            certificateData2.getCertificate().length();
            if (certificateData2.getCertificate().length() <= 0 || !this.footHillLibraryPtr.isCertificateValid(certificateData2.getCertificate(), str2)) {
                throw new DrmCertificateException(-1, "provisionCertificate() Invalid Certificate", null, 4, null);
            }
            this.writeCertificateToMemoryAndCache(str, certificateData2);
            return certificateData2;
        } catch (Exception e10) {
            if ((e10 instanceof CancellationException) || (e10 instanceof DrmCertificateException)) {
                throw e10;
            }
            String str4 = this.TAG;
            e10.toString();
            throw new DrmCertificateException(-1, "provisionCertificate() Error Provisioning Certificate! " + e10, null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0218 A[Catch: Exception -> 0x020d, TryCatch #3 {Exception -> 0x020d, blocks: (B:94:0x01ee, B:98:0x0207, B:103:0x0218, B:108:0x0229), top: B:150:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0224 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0226  */
    /* JADX WARN: Code duplicated, block: B:107:0x0228  */
    /* JADX WARN: Code duplicated, block: B:113:0x024c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0256  */
    /* JADX WARN: Code duplicated, block: B:119:0x0266 A[Catch: Exception -> 0x01d5, TryCatch #8 {Exception -> 0x01d5, blocks: (B:80:0x01bc, B:91:0x01e2, B:110:0x023e, B:117:0x025a, B:119:0x0266, B:121:0x026f, B:120:0x026b), top: B:159:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x026b A[Catch: Exception -> 0x01d5, TryCatch #8 {Exception -> 0x01d5, blocks: (B:80:0x01bc, B:91:0x01e2, B:110:0x023e, B:117:0x025a, B:119:0x0266, B:121:0x026f, B:120:0x026b), top: B:159:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x028f  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:142:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:144:0x0317  */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x011e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0148  */
    /* JADX WARN: Code duplicated, block: B:51:0x014b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x016b  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x017f A[Catch: Exception -> 0x0176, TryCatch #6 {Exception -> 0x0176, blocks: (B:52:0x015f, B:57:0x016e, B:74:0x0192, B:78:0x0199, B:72:0x018c, B:65:0x017f), top: B:155:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    /* JADX WARN: Code duplicated, block: B:69:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0189  */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0192 A[Catch: Exception -> 0x0176, TryCatch #6 {Exception -> 0x0176, blocks: (B:52:0x015f, B:57:0x016e, B:74:0x0192, B:78:0x0199, B:72:0x018c, B:65:0x017f), top: B:155:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x0198  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ee A[Catch: Exception -> 0x020d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x020d, blocks: (B:94:0x01ee, B:98:0x0207, B:103:0x0218, B:108:0x0229), top: B:150:0x01ec }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r24v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v0, types: [fi.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl] */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public Object provisionLicenseKey(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, Continuation<? super LicenseKeyData> continuation) throws DrmCertificateException, DrmLicenseKeyException {
        C134671 c134671;
        ?? r10;
        ?? r11;
        ?? r12;
        String str8;
        String string;
        boolean z11;
        String str9;
        String str10;
        boolean z12;
        int i10;
        Object objProvisionCertificate;
        String str11;
        boolean z13;
        String str12;
        String str13;
        int i11;
        ?? r13;
        ?? r14;
        String certificate;
        int i12;
        boolean z14;
        boolean z15;
        LicenseKeyData validLocalLicenseKeyData;
        String str14;
        String str15;
        boolean zIsOffline;
        boolean z16;
        String strComposeLicenseDataMapKey;
        boolean z17;
        Object objPrepareLicenseKeyData;
        ?? r24;
        String str16;
        boolean z18;
        ?? r15;
        Object objPrepareLicenseKeyData2;
        boolean z19;
        if (continuation instanceof C134671) {
            c134671 = (C134671) continuation;
            int i13 = c134671.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c134671.label = i13 - Integer.MIN_VALUE;
            } else {
                c134671 = new C134671(continuation);
            }
        } else {
            c134671 = new C134671(continuation);
        }
        Object obj = c134671.result;
        ?? r16 = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r17 = c134671.label;
        ?? r18 = 3;
        ?? r19 = 2;
        ?? r110 = 1;
        try {
            if (r17 == 0) {
                C8541r.m11034b(obj);
                try {
                    this.playerContext.shouldUseLeaseForSubscriptionPlayback();
                    this.playerContext.isSubscriptionEnabled();
                    String str17 = C19981l.m26521c(str3, this.sharedLicenseKeyUri) ? "0" : str;
                    boolean zDeviceHasOfflineSlot = this.playbackStoreConfiguration.deviceHasOfflineSlot();
                    if (!zDeviceHasOfflineSlot) {
                        i10 = 0;
                        c134671.L$0 = this;
                        str9 = str;
                        c134671.L$1 = str9;
                        str10 = str2;
                        c134671.L$2 = str10;
                        c134671.L$3 = str3;
                        c134671.L$4 = str4;
                        c134671.L$5 = str5;
                        c134671.L$6 = str6;
                        c134671.L$7 = str7;
                        c134671.L$8 = str17;
                        z12 = z10;
                        c134671.Z$0 = z12;
                        c134671.Z$1 = zDeviceHasOfflineSlot;
                        c134671.I$0 = i10;
                        c134671.label = 1;
                        objProvisionCertificate = provisionCertificate(str6, str5, c134671);
                        if (objProvisionCertificate == r16) {
                            return r16;
                        }
                        str11 = str17;
                        obj = objProvisionCertificate;
                        r11 = str10;
                        str8 = str5;
                        z13 = zDeviceHasOfflineSlot;
                        str12 = str6;
                        str13 = str7;
                        r110 = this;
                        r12 = str9;
                        r19 = str4;
                        r10 = z12;
                        int i14 = i10;
                        r18 = str3;
                        i11 = i14;
                        certificate = ((CertificateData) obj).getCertificate();
                        i12 = i11;
                        if (r10 != 0) {
                            z14 = false;
                        } else {
                            if (i11 != 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (r110.hasValidLocalLicenseKey(str11, r18, str13, z19)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        }
                        if (z13) {
                            r110.prepareLeaseOrThrow(str11, certificate, r18, z14);
                        } else {
                            r110.prepareLeaseOrThrow(str11, certificate, r18, z14);
                        }
                        if (r10 != 0) {
                            validLocalLicenseKeyData = null;
                        } else {
                            if (i12 != 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            validLocalLicenseKeyData = r110.getValidLocalLicenseKeyData(str11, r18, str13, z15);
                        }
                        if (validLocalLicenseKeyData == null) {
                            String str18 = r110.TAG;
                            if (i12 != 0) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            c134671.L$0 = r110;
                            c134671.L$1 = r12;
                            c134671.L$2 = r11;
                            c134671.L$3 = r18;
                            c134671.L$4 = r19;
                            c134671.L$5 = str8;
                            c134671.L$6 = str12;
                            c134671.L$7 = str11;
                            c134671.L$8 = null;
                            c134671.Z$0 = r10;
                            c134671.label = 2;
                            r15 = r110;
                            objPrepareLicenseKeyData2 = r15.prepareLicenseKeyData(str11, r11, r18, r19, str8, str12, certificate, z18, str13, c134671);
                            if (objPrepareLicenseKeyData2 == r16) {
                                return r16;
                            }
                            obj = objPrepareLicenseKeyData2;
                            boolean z20 = r10 == true ? 1 : 0;
                            r14 = r15;
                            LicenseKeyData licenseKeyData = (LicenseKeyData) obj;
                            String str19 = r14.TAG;
                            return licenseKeyData;
                        }
                        str14 = str11;
                        r16 = r110;
                        r110 = str12;
                        str15 = str13;
                        String str20 = r16.TAG;
                        zIsOffline = validLocalLicenseKeyData.isOffline();
                        z16 = r10 == true ? 1 : 0;
                        if (zIsOffline) {
                            r24 = r18;
                            str16 = str8;
                            r16.footHillLibraryPtr.createLicenseSessionData(certificate, str16, validLocalLicenseKeyData.getKey(), str14, r24);
                            return validLocalLicenseKeyData.copyWithSourceReleaseTime(0L);
                        }
                        if (r16.footHillLibraryPtr.isLicenseSessionDataAvailable(str14, r18, validLocalLicenseKeyData.getKey())) {
                            LicenseKeyData licenseKeyDataCopyWithSourceReleaseTime = validLocalLicenseKeyData.copyWithSourceReleaseTime(0L);
                            if (C19981l.m26521c(r18, r16.sharedLicenseKeyUri)) {
                                strComposeLicenseDataMapKey = r16.composeLicenseDataMapKey("0", r18);
                            } else {
                                strComposeLicenseDataMapKey = r16.composeLicenseDataMapKey(str14, r18);
                            }
                            r16.assetIdLicenseKeyUriToLicenseKeyData.put(strComposeLicenseDataMapKey, licenseKeyDataCopyWithSourceReleaseTime);
                            return licenseKeyDataCopyWithSourceReleaseTime;
                        }
                        if (i12 != 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        c134671.L$0 = r16;
                        c134671.L$1 = r12;
                        c134671.L$2 = r11;
                        c134671.L$3 = r18;
                        c134671.L$4 = r19;
                        c134671.L$5 = str8;
                        c134671.L$6 = r110;
                        c134671.L$7 = str14;
                        c134671.L$8 = null;
                        c134671.Z$0 = z16;
                        c134671.label = 3;
                        objPrepareLicenseKeyData = r16.prepareLicenseKeyData(str14, r11, r18, r19, str8, r110, certificate, z17, str15, c134671);
                        if (objPrepareLicenseKeyData == r16) {
                            return r16;
                        }
                        obj = objPrepareLicenseKeyData;
                        r13 = r16;
                        LicenseKeyData licenseKeyData2 = (LicenseKeyData) obj;
                        String str21 = r13.TAG;
                        return licenseKeyData2;
                    }
                    try {
                        if (C19981l.m26521c(str4, "simplified")) {
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        c134671.L$0 = this;
                        str9 = str;
                        try {
                            c134671.L$1 = str9;
                            str10 = str2;
                            try {
                                c134671.L$2 = str10;
                                c134671.L$3 = str3;
                                c134671.L$4 = str4;
                                c134671.L$5 = str5;
                                c134671.L$6 = str6;
                                c134671.L$7 = str7;
                                c134671.L$8 = str17;
                                z12 = z10;
                                try {
                                    c134671.Z$0 = z12;
                                    c134671.Z$1 = zDeviceHasOfflineSlot;
                                    c134671.I$0 = i10;
                                    c134671.label = 1;
                                    objProvisionCertificate = provisionCertificate(str6, str5, c134671);
                                    if (objProvisionCertificate == r16) {
                                        return r16;
                                    }
                                    str11 = str17;
                                    obj = objProvisionCertificate;
                                    r11 = str10;
                                    str8 = str5;
                                    z13 = zDeviceHasOfflineSlot;
                                    str12 = str6;
                                    str13 = str7;
                                    r110 = this;
                                    r12 = str9;
                                    r19 = str4;
                                    r10 = z12;
                                    int i15 = i10;
                                    r18 = str3;
                                    i11 = i15;
                                    certificate = ((CertificateData) obj).getCertificate();
                                    i12 = i11;
                                    if (r10 != 0) {
                                        z14 = false;
                                    } else {
                                        if (i11 != 0) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        if (r110.hasValidLocalLicenseKey(str11, r18, str13, z19)) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                    }
                                    if (z13) {
                                        r110.prepareLeaseOrThrow(str11, certificate, r18, z14);
                                    } else {
                                        r110.prepareLeaseOrThrow(str11, certificate, r18, z14);
                                    }
                                    if (r10 != 0) {
                                        validLocalLicenseKeyData = null;
                                    } else {
                                        if (i12 != 0) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        validLocalLicenseKeyData = r110.getValidLocalLicenseKeyData(str11, r18, str13, z15);
                                    }
                                    if (validLocalLicenseKeyData == null) {
                                        String str110 = r110.TAG;
                                        if (i12 != 0) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        c134671.L$0 = r110;
                                        c134671.L$1 = r12;
                                        c134671.L$2 = r11;
                                        c134671.L$3 = r18;
                                        c134671.L$4 = r19;
                                        c134671.L$5 = str8;
                                        c134671.L$6 = str12;
                                        c134671.L$7 = str11;
                                        c134671.L$8 = null;
                                        c134671.Z$0 = r10;
                                        c134671.label = 2;
                                        r15 = r110;
                                        objPrepareLicenseKeyData2 = r15.prepareLicenseKeyData(str11, r11, r18, r19, str8, str12, certificate, z18, str13, c134671);
                                        if (objPrepareLicenseKeyData2 == r16) {
                                            return r16;
                                        }
                                        obj = objPrepareLicenseKeyData2;
                                        boolean z21 = r10 == true ? 1 : 0;
                                        r14 = r15;
                                        LicenseKeyData licenseKeyData3 = (LicenseKeyData) obj;
                                        String str111 = r14.TAG;
                                        return licenseKeyData3;
                                    }
                                    str14 = str11;
                                    r16 = r110;
                                    r110 = str12;
                                    str15 = str13;
                                    String str22 = r16.TAG;
                                    zIsOffline = validLocalLicenseKeyData.isOffline();
                                    z16 = r10 == true ? 1 : 0;
                                    if (zIsOffline) {
                                        r24 = r18;
                                        str16 = str8;
                                        r16.footHillLibraryPtr.createLicenseSessionData(certificate, str16, validLocalLicenseKeyData.getKey(), str14, r24);
                                        return validLocalLicenseKeyData.copyWithSourceReleaseTime(0L);
                                    }
                                    if (r16.footHillLibraryPtr.isLicenseSessionDataAvailable(str14, r18, validLocalLicenseKeyData.getKey())) {
                                        LicenseKeyData licenseKeyDataCopyWithSourceReleaseTime2 = validLocalLicenseKeyData.copyWithSourceReleaseTime(0L);
                                        if (C19981l.m26521c(r18, r16.sharedLicenseKeyUri)) {
                                            strComposeLicenseDataMapKey = r16.composeLicenseDataMapKey("0", r18);
                                        } else {
                                            strComposeLicenseDataMapKey = r16.composeLicenseDataMapKey(str14, r18);
                                        }
                                        r16.assetIdLicenseKeyUriToLicenseKeyData.put(strComposeLicenseDataMapKey, licenseKeyDataCopyWithSourceReleaseTime2);
                                        return licenseKeyDataCopyWithSourceReleaseTime2;
                                    }
                                    if (i12 != 0) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    c134671.L$0 = r16;
                                    c134671.L$1 = r12;
                                    c134671.L$2 = r11;
                                    c134671.L$3 = r18;
                                    c134671.L$4 = r19;
                                    c134671.L$5 = str8;
                                    c134671.L$6 = r110;
                                    c134671.L$7 = str14;
                                    c134671.L$8 = null;
                                    c134671.Z$0 = z16;
                                    c134671.label = 3;
                                    objPrepareLicenseKeyData = r16.prepareLicenseKeyData(str14, r11, r18, r19, str8, r110, certificate, z17, str15, c134671);
                                    if (objPrepareLicenseKeyData == r16) {
                                        return r16;
                                    }
                                    obj = objPrepareLicenseKeyData;
                                    r13 = r16;
                                    LicenseKeyData licenseKeyData4 = (LicenseKeyData) obj;
                                    String str23 = r13.TAG;
                                    return licenseKeyData4;
                                } catch (Exception e10) {
                                    e = e10;
                                    r16 = this;
                                    r18 = str3;
                                    r110 = str6;
                                    r12 = str9;
                                    r11 = str10;
                                    r19 = str4;
                                    str8 = str5;
                                    r10 = z12;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                z12 = z10;
                                r16 = this;
                                r18 = str3;
                                r110 = str6;
                                r12 = str9;
                                r11 = str10;
                                r19 = str4;
                                str8 = str5;
                                r10 = z12;
                                if (e instanceof CancellationException) {
                                    throw e;
                                }
                                PlaybackLeaseManager playbackLeaseManager = r16.leaseManager;
                                ?? M226b = C0087m.m226b("provisionLicenseKey() error occurred. assetId: ", r12, ", licenseKeyUri: ", r18, ", licenseServerUrl: ");
                                C1505A.m2596c(M226b, r11, ", keyServerProtocol: ", r19, ", certificateUrl: ");
                                C1505A.m2596c(M226b, r110, ", keyVersion: ", str8, ", ignoreCache: ");
                                M226b.append(r10);
                                M226b.append(", exception: ");
                                M226b.append(e);
                                M226b.append(", LeaseManagerInformation: ");
                                M226b.append(playbackLeaseManager);
                                string = M226b.toString();
                                z11 = e instanceof DrmLicenseKeyException;
                                if (z11) {
                                }
                                if (z11) {
                                    throw e;
                                }
                                throw new DrmLicenseKeyException(-1, C0001b.m5e("Error provisioning license key. ", string), null, 4, null);
                            }
                        } catch (Exception e12) {
                            e = e12;
                            str10 = str2;
                            z12 = z10;
                            r16 = this;
                            r18 = str3;
                            r110 = str6;
                            r12 = str9;
                            r11 = str10;
                            r19 = str4;
                            str8 = str5;
                            r10 = z12;
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            PlaybackLeaseManager playbackLeaseManager2 = r16.leaseManager;
                            ?? M226b2 = C0087m.m226b("provisionLicenseKey() error occurred. assetId: ", r12, ", licenseKeyUri: ", r18, ", licenseServerUrl: ");
                            C1505A.m2596c(M226b2, r11, ", keyServerProtocol: ", r19, ", certificateUrl: ");
                            C1505A.m2596c(M226b2, r110, ", keyVersion: ", str8, ", ignoreCache: ");
                            M226b2.append(r10);
                            M226b2.append(", exception: ");
                            M226b2.append(e);
                            M226b2.append(", LeaseManagerInformation: ");
                            M226b2.append(playbackLeaseManager2);
                            string = M226b2.toString();
                            z11 = e instanceof DrmLicenseKeyException;
                            if (z11) {
                            }
                            if (z11) {
                                throw e;
                            }
                            throw new DrmLicenseKeyException(-1, C0001b.m5e("Error provisioning license key. ", string), null, 4, null);
                        }
                    } catch (Exception e13) {
                        e = e13;
                        r11 = str2;
                        r16 = this;
                        r18 = str3;
                        r19 = str4;
                        str8 = str5;
                        r110 = str6;
                        r12 = str;
                        r10 = z10;
                    }
                } catch (Exception e14) {
                    e = e14;
                    str9 = str;
                }
            } else if (r17 != 1) {
                try {
                    if (r17 == 2) {
                        boolean z22 = c134671.Z$0;
                        SVFootHillSessionControllerImpl sVFootHillSessionControllerImpl = (SVFootHillSessionControllerImpl) c134671.L$0;
                        C8541r.m11034b(obj);
                        r14 = sVFootHillSessionControllerImpl;
                        LicenseKeyData licenseKeyData5 = (LicenseKeyData) obj;
                        String str112 = r14.TAG;
                        return licenseKeyData5;
                    }
                    if (r17 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z23 = c134671.Z$0;
                    SVFootHillSessionControllerImpl sVFootHillSessionControllerImpl2 = (SVFootHillSessionControllerImpl) c134671.L$0;
                    C8541r.m11034b(obj);
                    r13 = sVFootHillSessionControllerImpl2;
                    LicenseKeyData licenseKeyData6 = (LicenseKeyData) obj;
                    String str24 = r13.TAG;
                    return licenseKeyData6;
                } catch (Exception e15) {
                    e = e15;
                    r110 = str3;
                    str8 = str4;
                    r19 = str5;
                    r18 = str6;
                    r11 = r16;
                    r10 = this;
                    r16 = c134671;
                    r12 = r17;
                }
            } else {
                int i16 = c134671.I$0;
                boolean z24 = c134671.Z$1;
                boolean z25 = c134671.Z$0;
                String str25 = (String) c134671.L$8;
                str13 = (String) c134671.L$7;
                str12 = (String) c134671.L$6;
                String str26 = (String) c134671.L$5;
                String str27 = (String) c134671.L$4;
                String str28 = (String) c134671.L$3;
                String str29 = (String) c134671.L$2;
                String str30 = (String) c134671.L$1;
                SVFootHillSessionControllerImpl sVFootHillSessionControllerImpl3 = (SVFootHillSessionControllerImpl) c134671.L$0;
                try {
                    C8541r.m11034b(obj);
                    i11 = i16;
                    r12 = str30;
                    r19 = str27;
                    r11 = str29;
                    r18 = str28;
                    str8 = str26;
                    str11 = str25;
                    z13 = z24;
                    r10 = z25;
                    r110 = sVFootHillSessionControllerImpl3;
                    try {
                        certificate = ((CertificateData) obj).getCertificate();
                        i12 = i11;
                        if (r10 != 0) {
                            z14 = false;
                        } else {
                            if (i11 != 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (r110.hasValidLocalLicenseKey(str11, r18, str13, z19)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        }
                        if (z13 || r10 != 0) {
                            r110.prepareLeaseOrThrow(str11, certificate, r18, z14);
                        }
                        if (r10 != 0) {
                            validLocalLicenseKeyData = null;
                        } else {
                            if (i12 != 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            validLocalLicenseKeyData = r110.getValidLocalLicenseKeyData(str11, r18, str13, z15);
                        }
                        try {
                            if (validLocalLicenseKeyData == null) {
                                String str113 = r110.TAG;
                                if (i12 != 0) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                c134671.L$0 = r110;
                                c134671.L$1 = r12;
                                c134671.L$2 = r11;
                                c134671.L$3 = r18;
                                c134671.L$4 = r19;
                                c134671.L$5 = str8;
                                c134671.L$6 = str12;
                                c134671.L$7 = str11;
                                c134671.L$8 = null;
                                c134671.Z$0 = r10;
                                c134671.label = 2;
                                r15 = r110;
                                objPrepareLicenseKeyData2 = r15.prepareLicenseKeyData(str11, r11, r18, r19, str8, str12, certificate, z18, str13, c134671);
                                if (objPrepareLicenseKeyData2 == r16) {
                                    return r16;
                                }
                                obj = objPrepareLicenseKeyData2;
                                boolean z26 = r10 == true ? 1 : 0;
                                r14 = r15;
                                LicenseKeyData licenseKeyData7 = (LicenseKeyData) obj;
                                String str114 = r14.TAG;
                                return licenseKeyData7;
                            }
                            str14 = str11;
                            r16 = r110;
                            r110 = str12;
                            str15 = str13;
                            String str210 = r16.TAG;
                            zIsOffline = validLocalLicenseKeyData.isOffline();
                            z16 = r10 == true ? 1 : 0;
                            try {
                                if (zIsOffline) {
                                    r24 = r18;
                                    str16 = str8;
                                    try {
                                        r16.footHillLibraryPtr.createLicenseSessionData(certificate, str16, validLocalLicenseKeyData.getKey(), str14, r24);
                                        return validLocalLicenseKeyData.copyWithSourceReleaseTime(0L);
                                    } catch (Exception e16) {
                                        e = e16;
                                        str8 = str16;
                                        r18 = r24;
                                        r10 = z16 ? 1 : 0;
                                        if (e instanceof CancellationException) {
                                            throw e;
                                        }
                                        PlaybackLeaseManager playbackLeaseManager3 = r16.leaseManager;
                                        ?? M226b3 = C0087m.m226b("provisionLicenseKey() error occurred. assetId: ", r12, ", licenseKeyUri: ", r18, ", licenseServerUrl: ");
                                        C1505A.m2596c(M226b3, r11, ", keyServerProtocol: ", r19, ", certificateUrl: ");
                                        C1505A.m2596c(M226b3, r110, ", keyVersion: ", str8, ", ignoreCache: ");
                                        M226b3.append(r10);
                                        M226b3.append(", exception: ");
                                        M226b3.append(e);
                                        M226b3.append(", LeaseManagerInformation: ");
                                        M226b3.append(playbackLeaseManager3);
                                        string = M226b3.toString();
                                        z11 = e instanceof DrmLicenseKeyException;
                                        if (z11) {
                                        }
                                        if (z11) {
                                            throw e;
                                        }
                                        throw new DrmLicenseKeyException(-1, C0001b.m5e("Error provisioning license key. ", string), null, 4, null);
                                    }
                                }
                                if (r16.footHillLibraryPtr.isLicenseSessionDataAvailable(str14, r18, validLocalLicenseKeyData.getKey())) {
                                    LicenseKeyData licenseKeyDataCopyWithSourceReleaseTime3 = validLocalLicenseKeyData.copyWithSourceReleaseTime(0L);
                                    if (C19981l.m26521c(r18, r16.sharedLicenseKeyUri)) {
                                        strComposeLicenseDataMapKey = r16.composeLicenseDataMapKey("0", r18);
                                    } else {
                                        strComposeLicenseDataMapKey = r16.composeLicenseDataMapKey(str14, r18);
                                    }
                                    r16.assetIdLicenseKeyUriToLicenseKeyData.put(strComposeLicenseDataMapKey, licenseKeyDataCopyWithSourceReleaseTime3);
                                    return licenseKeyDataCopyWithSourceReleaseTime3;
                                }
                                if (i12 != 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                c134671.L$0 = r16;
                                c134671.L$1 = r12;
                                c134671.L$2 = r11;
                                c134671.L$3 = r18;
                                c134671.L$4 = r19;
                                c134671.L$5 = str8;
                                c134671.L$6 = r110;
                                c134671.L$7 = str14;
                                c134671.L$8 = null;
                                c134671.Z$0 = z16;
                                c134671.label = 3;
                                objPrepareLicenseKeyData = r16.prepareLicenseKeyData(str14, r11, r18, r19, str8, r110, certificate, z17, str15, c134671);
                                if (objPrepareLicenseKeyData == r16) {
                                    return r16;
                                }
                                obj = objPrepareLicenseKeyData;
                                r13 = r16;
                                LicenseKeyData licenseKeyData8 = (LicenseKeyData) obj;
                                String str211 = r13.TAG;
                                return licenseKeyData8;
                            } catch (Exception e17) {
                                e = e17;
                            }
                        } catch (Exception e18) {
                            e = e18;
                        }
                    } catch (Exception e19) {
                        e = e19;
                        r16 = r110;
                        r12 = r12;
                        r10 = r10;
                        r11 = r11;
                        r18 = r18;
                        r19 = r19;
                        r110 = str12;
                    }
                } catch (Exception e20) {
                    e = e20;
                    r11 = str29;
                    r12 = str30;
                    r18 = str28;
                    r16 = sVFootHillSessionControllerImpl3;
                    str8 = str26;
                    r19 = str27;
                    r10 = z25;
                    r110 = str12;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    PlaybackLeaseManager playbackLeaseManager4 = r16.leaseManager;
                    ?? M226b4 = C0087m.m226b("provisionLicenseKey() error occurred. assetId: ", r12, ", licenseKeyUri: ", r18, ", licenseServerUrl: ");
                    C1505A.m2596c(M226b4, r11, ", keyServerProtocol: ", r19, ", certificateUrl: ");
                    C1505A.m2596c(M226b4, r110, ", keyVersion: ", str8, ", ignoreCache: ");
                    M226b4.append(r10);
                    M226b4.append(", exception: ");
                    M226b4.append(e);
                    M226b4.append(", LeaseManagerInformation: ");
                    M226b4.append(playbackLeaseManager4);
                    string = M226b4.toString();
                    z11 = e instanceof DrmLicenseKeyException;
                    if (z11) {
                    }
                    if (z11) {
                        throw e;
                    }
                    throw new DrmLicenseKeyException(-1, C0001b.m5e("Error provisioning license key. ", string), null, 4, null);
                }
            }
        } catch (Exception e21) {
            e = e21;
            r10 = this;
            r11 = r16;
            r12 = r17;
            r16 = c134671;
        }
        if (e instanceof CancellationException) {
            throw e;
        }
        PlaybackLeaseManager playbackLeaseManager5 = r16.leaseManager;
        ?? M226b5 = C0087m.m226b("provisionLicenseKey() error occurred. assetId: ", r12, ", licenseKeyUri: ", r18, ", licenseServerUrl: ");
        C1505A.m2596c(M226b5, r11, ", keyServerProtocol: ", r19, ", certificateUrl: ");
        C1505A.m2596c(M226b5, r110, ", keyVersion: ", str8, ", ignoreCache: ");
        M226b5.append(r10);
        M226b5.append(", exception: ");
        M226b5.append(e);
        M226b5.append(", LeaseManagerInformation: ");
        M226b5.append(playbackLeaseManager5);
        string = M226b5.toString();
        z11 = e instanceof DrmLicenseKeyException;
        if (z11 || ((DrmLicenseKeyException) e).getErrorCode() != -84) {
            if (z11) {
                throw e;
            }
            throw new DrmLicenseKeyException(-1, C0001b.m5e("Error provisioning license key. ", string), null, 4, null);
        }
        DrmLicenseKeyException drmLicenseKeyException = new DrmLicenseKeyException(-84, C2802w1.m4655d("Could not fetch license key data due to upstream error: ", e.getMessage(), ". Extra error info: ", string), null, 4, null);
        C18088c.m24076c(drmLicenseKeyException);
        throw drmLicenseKeyException;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void release() {
        SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr.destroy();
        this.leaseManager.release();
        this.certificateUrlToCertificateData.clear();
        this.assetIdLicenseKeyUriToLicenseKeyData.clear();
        this.expiredLicenseKeyHashToNewLicenseKeyData.clear();
        this.assetCertificateUrl = null;
        this.radioCertificateUrl = null;
        this.sharedLicenseKeyServerUrl = null;
        this.sharedLicenseKeyUri = null;
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void releaseSource(String assetId) {
        C19981l.m26525g(assetId, "assetId");
        Iterator<Map.Entry<String, LicenseKeyData>> it = this.assetIdLicenseKeyUriToLicenseKeyData.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            String key = it.next().getKey();
            LicenseKeyData licenseKeyData = this.assetIdLicenseKeyUriToLicenseKeyData.get(key);
            if (licenseKeyData != null && C1732w.m2973E(key, assetId, false)) {
                this.assetIdLicenseKeyUriToLicenseKeyData.put(key, licenseKeyData.copyWithSourceReleaseTime(System.currentTimeMillis()));
                z10 = true;
            }
        }
        if (z10) {
            return;
        }
        this.footHillLibraryPtr.clear(assetId);
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void saveInitAssetUrls(String assetCertificateUrl, String radioCertificateUrl, String licenseServerUrl, String sharedLicenseKeyUri) {
        this.assetCertificateUrl = assetCertificateUrl;
        this.radioCertificateUrl = radioCertificateUrl;
        this.sharedLicenseKeyServerUrl = licenseServerUrl;
        this.sharedLicenseKeyUri = sharedLicenseKeyUri;
    }

    public String toString() {
        String str = this.assetCertificateUrl;
        String str2 = this.radioCertificateUrl;
        String str3 = this.sharedLicenseKeyServerUrl;
        String str4 = this.sharedLicenseKeyUri;
        int size = this.certificateUrlToCertificateData.size();
        Set<String> setKeySet = this.certificateUrlToCertificateData.keySet();
        int size2 = this.assetIdLicenseKeyUriToLicenseKeyData.size();
        Set<String> setKeySet2 = this.assetIdLicenseKeyUriToLicenseKeyData.keySet();
        int size3 = this.expiredLicenseKeyHashToNewLicenseKeyData.size();
        Set<Integer> setKeySet3 = this.expiredLicenseKeyHashToNewLicenseKeyData.keySet();
        String currentLeaseInformation = this.leaseManager.getCurrentLeaseInformation();
        boolean zDeviceHasOfflineSlot = this.playbackStoreConfiguration.deviceHasOfflineSlot();
        StringBuilder sbM226b = C0087m.m226b(" assetCertificateUrl: ", str, " radioCertificateUrl: ", str2, "sharedLicenseKeyServerUrl: ");
        C1505A.m2596c(sbM226b, str3, "sharedLicenseKeyUri: ", str4, "certificateUrlToCertificateData.size: ");
        sbM226b.append(size);
        sbM226b.append("certificateUrlToCertificateData.keys: ");
        sbM226b.append(setKeySet);
        sbM226b.append("assetIdLicenseKeyUriToLicenseKeyData.size: ");
        sbM226b.append(size2);
        sbM226b.append("assetIdLicenseKeyUriToLicenseKeyData.keys: ");
        sbM226b.append(setKeySet2);
        sbM226b.append("expiredLicenseKeyHashToNewLicenseKeyData.size: ");
        sbM226b.append(size3);
        sbM226b.append("expiredLicenseKeyHashToNewLicenseKeyData.keys: ");
        sbM226b.append(setKeySet3);
        sbM226b.append(currentLeaseInformation);
        sbM226b.append("offlineSlot: ");
        sbM226b.append(zDeviceHasOfflineSlot);
        return sbM226b.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVFootHillSessionControllerImpl(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager) {
        this(playerContext, leaseManager, null, null, null, null, 60, null);
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVFootHillSessionControllerImpl(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager, SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr footHillLibraryPtr) {
        this(playerContext, leaseManager, footHillLibraryPtr, null, null, null, 56, null);
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
        C19981l.m26525g(footHillLibraryPtr, "footHillLibraryPtr");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVFootHillSessionControllerImpl(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager, SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr footHillLibraryPtr, DrmCache drmCache) {
        this(playerContext, leaseManager, footHillLibraryPtr, drmCache, null, null, 48, null);
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
        C19981l.m26525g(footHillLibraryPtr, "footHillLibraryPtr");
        C19981l.m26525g(drmCache, "drmCache");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVFootHillSessionControllerImpl(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager, SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr footHillLibraryPtr, DrmCache drmCache, DrmNetworking drmNetworking) {
        this(playerContext, leaseManager, footHillLibraryPtr, drmCache, drmNetworking, null, 32, null);
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
        C19981l.m26525g(footHillLibraryPtr, "footHillLibraryPtr");
        C19981l.m26525g(drmCache, "drmCache");
        C19981l.m26525g(drmNetworking, "drmNetworking");
    }

    public SVFootHillSessionControllerImpl(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager, SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr footHillLibraryPtr, DrmCache drmCache, DrmNetworking drmNetworking, PlaybackStoreConfiguration playbackStoreConfiguration) {
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
        C19981l.m26525g(footHillLibraryPtr, "footHillLibraryPtr");
        C19981l.m26525g(drmCache, "drmCache");
        C19981l.m26525g(drmNetworking, "drmNetworking");
        C19981l.m26525g(playbackStoreConfiguration, "playbackStoreConfiguration");
        this.playerContext = playerContext;
        this.leaseManager = leaseManager;
        this.footHillLibraryPtr = footHillLibraryPtr;
        this.drmCache = drmCache;
        this.drmNetworking = drmNetworking;
        this.playbackStoreConfiguration = playbackStoreConfiguration;
        this.TAG = "SVFootHillSessionControllerImpl";
        this.TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED = 0.25d;
        this.certificateUrlToCertificateData = new ConcurrentHashMap<>();
        this.assetIdLicenseKeyUriToLicenseKeyData = new ConcurrentHashMap<>();
        this.expiredLicenseKeyHashToNewLicenseKeyData = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SVFootHillSessionControllerImpl(MediaPlayerContext mediaPlayerContext, PlaybackLeaseManager playbackLeaseManager, SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr sVFootHillSessionCtrlPtr, DrmCache drmCache, DrmNetworking drmNetworking, PlaybackStoreConfiguration playbackStoreConfiguration, int i10, C19976g c19976g) {
        playbackLeaseManager = (i10 & 2) != 0 ? new PlaybackLeaseManagerImpl(mediaPlayerContext, null, null, 6, null) : playbackLeaseManager;
        this(mediaPlayerContext, playbackLeaseManager, (i10 & 4) != 0 ? SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr.instance() : sVFootHillSessionCtrlPtr, (i10 & 8) != 0 ? new PlayerDrmCache(mediaPlayerContext) : drmCache, (i10 & 16) != 0 ? DrmNetworkingFactory.INSTANCE.create(mediaPlayerContext, playbackLeaseManager) : drmNetworking, (i10 & 32) != 0 ? PlaybackStoreConfigurationImpl.INSTANCE.getInstance() : playbackStoreConfiguration);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public Object provisionLicenseKey(String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation<? super LicenseKeyData> continuation) throws DrmCertificateException, DrmLicenseKeyException {
        return provisionLicenseKey(str, str2, str3, str4, str5, str6, str7, false, continuation);
    }
}
