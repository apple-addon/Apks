package com.apple.android.music.playback.drm;

import ai.C8537n;
import ai.C8541r;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmInitializationException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.exceptions.DrmProvisioningParameterException;
import com.apple.android.music.playback.drm.model.DrmRequest;
import com.apple.android.music.playback.drm.session.SVFootHillSessionController;
import com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.PlayerDrmConfigurator;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl;
import com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1365k;
import p134G4.C1505A;
import p149Gj.C1725p;
import p196J4.C2802w1;
import p292Nj.AbstractC4106i0;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002wxB/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&JU\u0010.\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001d2\b\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u00104J!\u00109\u001a\u00020\u00102\u0006\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001dH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0010H\u0002¢\u0006\u0004\b=\u00104J\u000f\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b>\u00104J\u001f\u0010@\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001dH\u0002¢\u0006\u0004\b@\u0010AJK\u0010C\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u00104J\u000f\u0010F\u001a\u00020\u0010H\u0002¢\u0006\u0004\bF\u00104J\u000f\u0010G\u001a\u00020\u0010H\u0002¢\u0006\u0004\bG\u00104J\u0017\u0010I\u001a\u00020\u00102\u0006\u0010H\u001a\u00020$H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00102\u0006\u0010K\u001a\u00020!H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\bN\u00101JK\u0010O\u001a\u00020\u001a2\b\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001d2\b\u0010,\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010TR\u001c\u0010V\u001a\n U*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010X\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010Z\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\bZ\u0010YR\u0014\u0010[\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u0010YR\u0014\u0010\\\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010YR\u0014\u0010]\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b]\u0010YR\u0014\u0010^\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b^\u0010YR\u0014\u0010_\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b_\u0010YR\u0014\u0010`\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b`\u0010YR\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001e\u0010n\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010oR\u0016\u0010q\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006y"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/PlayerDrmManager;", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "Landroid/os/Handler$Callback;", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "leaseManager", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "playbackStoreConfiguration", "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;", "drmSession", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;)V", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;", "listener", "", "addLicenseKeyListener", "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;)V", "removeLicenseKeyListener", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;", "addStatusListener", "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;)V", "removeStatusListener", "Landroid/os/Message;", "msg", "", "handleMessage", "(Landroid/os/Message;)Z", "", "key", "hasNewLicense", "(Ljava/lang/String;)Z", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "obtainNewLicense", "(Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "currentStatus", "()Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "assetId", "licenseServerUrl", "licenseKeyUri", "keyServerProtocol", "keyVersion", "certificateUrl", "licenseKeyDir", "provisionKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "acquireSource", "(Ljava/lang/String;)V", "releaseSource", "release", "()V", "onLeaseAcquired", "", "errorCode", "errorMessage", "onLeaseErrorCondition", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "initializeDrm", "populateAssetUrlsFromStoreConfiguration", "keyFormatVersion", "enqueueCertificateDataRequest", "(Ljava/lang/String;Ljava/lang/String;)V", "previousLicenseKeyData", "enqueueLicenseKeyRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "prepareRequestQueueInternal", "checkDecryptionKeysExpiryInternal", "completeInitializationInternal", EmojiClass.COLUMN_EMOJI_STATUS, "updateDrmStateListeners", "(Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;)V", "licenseKeyData", "updateLicenseKeyListeners", "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "releaseSourceInternal", "isInvalidKeyProvisioningParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "MESSAGE_INITIALIZE", "I", "MESSAGE_INITIALIZATION_COMPLETE", "MESSAGE_PREPARE_REQUEST_QUEUE", "MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK", "MESSAGE_REQUEST_EXECUTOR", "MESSAGE_RELEASE_SOURCE", "REQUEST_QUEUE_CHECK_INTERVAL_MS", "LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS", "Landroid/os/HandlerThread;", "drmHandlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "drmHandler", "Landroid/os/Handler;", "LNj/i0;", "dispatcher", "LNj/i0;", "LNj/G;", "coroutineScope", "LNj/G;", "", "licenseKeyListeners", "Ljava/util/List;", "statusListeners", "drmManagerStatus", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "Lcom/apple/android/music/playback/drm/model/DrmRequest;", "requestQueue", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "CertificateDataRequest", "LicenseKeyRequest", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerDrmManager implements DrmManager, Handler.Callback, PlaybackLeaseManager.Listener {
    private final int LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS;
    private final int MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK;
    private final int MESSAGE_INITIALIZATION_COMPLETE;
    private final int MESSAGE_INITIALIZE;
    private final int MESSAGE_PREPARE_REQUEST_QUEUE;
    private final int MESSAGE_RELEASE_SOURCE;
    private final int MESSAGE_REQUEST_EXECUTOR;
    private final int REQUEST_QUEUE_CHECK_INTERVAL_MS;
    private final String TAG;
    private final InterfaceC4052G coroutineScope;
    private final AbstractC4106i0 dispatcher;
    private final Handler drmHandler;
    private final HandlerThread drmHandlerThread;
    private DrmManager.Status drmManagerStatus;
    private final SVFootHillSessionController drmSession;
    private final PlaybackLeaseManager leaseManager;
    private List<DrmManager.LicenseKeyListener> licenseKeyListeners;
    private final PlaybackStoreConfiguration playbackStoreConfiguration;
    private final MediaPlayerContext playerContext;
    private final ConcurrentLinkedDeque<DrmRequest> requestQueue;
    private List<DrmManager.StatusListener> statusListeners;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;", "Lcom/apple/android/music/playback/drm/model/DrmRequest;", "certificateUrl", "", "keyFormatVersion", "<init>", "(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;)V", "getCertificateUrl", "()Ljava/lang/String;", "getKeyFormatVersion", "run", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class CertificateDataRequest extends DrmRequest {
        private final String certificateUrl;
        private final String keyFormatVersion;
        final /* synthetic */ PlayerDrmManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CertificateDataRequest(PlayerDrmManager playerDrmManager, String certificateUrl, String keyFormatVersion) {
            super("0");
            C19981l.m26525g(certificateUrl, "certificateUrl");
            C19981l.m26525g(keyFormatVersion, "keyFormatVersion");
            this.this$0 = playerDrmManager;
            this.certificateUrl = certificateUrl;
            this.keyFormatVersion = keyFormatVersion;
        }

        public final String getCertificateUrl() {
            return this.certificateUrl;
        }

        public final String getKeyFormatVersion() {
            return this.keyFormatVersion;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.apple.android.music.playback.drm.model.DrmRequest
        public Object run(Continuation<? super Unit> continuation) throws Exception {
            PlayerDrmManager$CertificateDataRequest$run$1 playerDrmManager$CertificateDataRequest$run$1;
            if (continuation instanceof PlayerDrmManager$CertificateDataRequest$run$1) {
                playerDrmManager$CertificateDataRequest$run$1 = (PlayerDrmManager$CertificateDataRequest$run$1) continuation;
                int i10 = playerDrmManager$CertificateDataRequest$run$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    playerDrmManager$CertificateDataRequest$run$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    playerDrmManager$CertificateDataRequest$run$1 = new PlayerDrmManager$CertificateDataRequest$run$1(this, continuation);
                }
            } else {
                playerDrmManager$CertificateDataRequest$run$1 = new PlayerDrmManager$CertificateDataRequest$run$1(this, continuation);
            }
            Object obj = playerDrmManager$CertificateDataRequest$run$1.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = playerDrmManager$CertificateDataRequest$run$1.label;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    String unused = this.this$0.TAG;
                    setRequestStatus(DrmRequest.Status.RUNNING);
                    String unused2 = this.this$0.TAG;
                    SVFootHillSessionController sVFootHillSessionController = this.this$0.drmSession;
                    String str = this.certificateUrl;
                    String str2 = this.keyFormatVersion;
                    playerDrmManager$CertificateDataRequest$run$1.L$0 = this;
                    playerDrmManager$CertificateDataRequest$run$1.label = 1;
                    if (sVFootHillSessionController.provisionCertificate(str, str2, playerDrmManager$CertificateDataRequest$run$1) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (CertificateDataRequest) playerDrmManager$CertificateDataRequest$run$1.L$0;
                    C8541r.m11034b(obj);
                }
                C4054H.m6147f(this.this$0.coroutineScope);
                String unused3 = this.this$0.TAG;
                this.this$0.drmHandler.sendEmptyMessage(this.this$0.MESSAGE_INITIALIZATION_COMPLETE);
                this.setRequestStatus(DrmRequest.Status.COMPLETE);
            } catch (Exception e10) {
                this.setErrorCount(this.getErrorCount() + 1);
                String unused4 = this.this$0.TAG;
                e10.getMessage();
                this.setErrorCause(e10);
                this.setRequestStatus(DrmRequest.Status.ERROR);
                if (e10 instanceof CancellationException) {
                    throw e10;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DrmRequest.Status.values().length];
            try {
                iArr[DrmRequest.Status.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DrmRequest.Status.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DrmRequest.Status.COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DrmRequest.Status.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1", m24904f = "PlayerDrmManager.kt", m24905l = {130}, m24906m = "invokeSuspend")
    public static final class C134571 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C134571(Continuation<? super C134571> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayerDrmManager.this.new C134571(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C134571) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    PlaybackStoreConfiguration playbackStoreConfiguration = PlayerDrmManager.this.playbackStoreConfiguration;
                    this.label = 1;
                    if (playbackStoreConfiguration.awaitConfigurationReady(this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                PlayerDrmManager.this.populateAssetUrlsFromStoreConfiguration();
            } catch (Throwable th2) {
                String unused = PlayerDrmManager.this.TAG;
                th2.toString();
            }
            PlayerDrmManager.this.drmHandler.obtainMessage(PlayerDrmManager.this.MESSAGE_INITIALIZE).sendToTarget();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$2", m24904f = "PlayerDrmManager.kt", m24905l = {C13449BR.friendsSetting}, m24906m = "invokeSuspend")
    public static final class C134582 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ DrmRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C134582(DrmRequest drmRequest, Continuation<? super C134582> continuation) {
            super(2, continuation);
            this.$request = drmRequest;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C134582(this.$request, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C134582) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                DrmRequest drmRequest = this.$request;
                this.label = 1;
                if (drmRequest.run(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerDrmManager(MediaPlayerContext playerContext) {
        this(playerContext, null, null, null, 14, null);
        C19981l.m26525g(playerContext, "playerContext");
    }

    private final void checkDecryptionKeysExpiryInternal() {
        PlayerDrmManager playerDrmManager;
        long jUptimeMillis = SystemClock.uptimeMillis();
        LicenseKeyData licenseKeyDataCheckExpiredDecryptionKeys = this.drmSession.checkExpiredDecryptionKeys();
        if (licenseKeyDataCheckExpiredDecryptionKeys != null) {
            licenseKeyDataCheckExpiredDecryptionKeys.toString();
            playerDrmManager = this;
            playerDrmManager.enqueueLicenseKeyRequest(licenseKeyDataCheckExpiredDecryptionKeys.getServerUrl(), licenseKeyDataCheckExpiredDecryptionKeys.getKeyUri(), licenseKeyDataCheckExpiredDecryptionKeys.getAssetId(), licenseKeyDataCheckExpiredDecryptionKeys.getKeyServerProtocol(), licenseKeyDataCheckExpiredDecryptionKeys.getCertificateUrl(), licenseKeyDataCheckExpiredDecryptionKeys.getKeyFormatVersion(), licenseKeyDataCheckExpiredDecryptionKeys);
        } else {
            playerDrmManager = this;
        }
        playerDrmManager.drmHandler.removeMessages(playerDrmManager.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK);
        playerDrmManager.drmHandler.sendEmptyMessageAtTime(playerDrmManager.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK, jUptimeMillis + ((long) playerDrmManager.LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    private final void completeInitializationInternal() {
        boolean z10;
        if (this.drmSession.hasInitAssetUrls() && this.drmSession.hasValidCertificateData("https://s.mzstatic.com/skdtool_2021_certbundle.bin", "1")) {
            SVFootHillSessionController sVFootHillSessionController = this.drmSession;
            String sharedLicenseKeyUri = sVFootHillSessionController.getSharedLicenseKeyUri();
            if (sharedLicenseKeyUri == null) {
                sharedLicenseKeyUri = "";
            }
            z10 = sVFootHillSessionController.hasValidLocalLicenseKey("0", sharedLicenseKeyUri, null, true);
        }
        Objects.toString(this.drmManagerStatus);
        DrmManager.Status status = (!z10 || this.drmManagerStatus == DrmManager.Status.RELEASED) ? this.drmManagerStatus : DrmManager.Status.READY;
        this.drmManagerStatus = status;
        updateDrmStateListeners(status);
    }

    private final void enqueueCertificateDataRequest(String certificateUrl, String keyFormatVersion) {
        this.requestQueue.add(new CertificateDataRequest(this, certificateUrl, keyFormatVersion));
    }

    private final void enqueueLicenseKeyRequest(String licenseServerUrl, String licenseKeyUri, String assetId, String keyServerProtocol, String certificateUrl, String keyVersion, LicenseKeyData previousLicenseKeyData) {
        this.requestQueue.add(new LicenseKeyRequest(this, licenseServerUrl, licenseKeyUri, assetId, keyServerProtocol, certificateUrl, keyVersion, previousLicenseKeyData));
    }

    public static /* synthetic */ void enqueueLicenseKeyRequest$default(PlayerDrmManager playerDrmManager, String str, String str2, String str3, String str4, String str5, String str6, LicenseKeyData licenseKeyData, int i10, Object obj) {
        playerDrmManager.enqueueLicenseKeyRequest(str, str2, str3, str4, str5, str6, (i10 & 64) != 0 ? null : licenseKeyData);
    }

    private final void initializeDrm() throws DrmInitializationException {
        PlayerDrmManager playerDrmManager;
        this.drmManagerStatus = DrmManager.Status.INITIALIZING;
        String assetCertificateUrl = this.drmSession.getAssetCertificateUrl();
        String radioCertificateUrl = this.drmSession.getRadioCertificateUrl();
        String sharedLicenseKeyServerUrl = this.drmSession.getSharedLicenseKeyServerUrl();
        String sharedLicenseKeyUri = this.drmSession.getSharedLicenseKeyUri();
        if (assetCertificateUrl == null || assetCertificateUrl.length() == 0 || radioCertificateUrl == null || radioCertificateUrl.length() == 0 || sharedLicenseKeyServerUrl == null || sharedLicenseKeyServerUrl.length() == 0 || sharedLicenseKeyUri == null || sharedLicenseKeyUri.length() == 0) {
            throw new DrmInitializationException(C1365k.m2299c(C0087m.m226b("Invalid DRM Authority Urls. assetCertificateUrl url: ", assetCertificateUrl, ", radioCertificateUrl: ", radioCertificateUrl, ", licenseServerUrl: "), sharedLicenseKeyServerUrl, ", sharedLicenseKeyUri: ", sharedLicenseKeyUri), null, 2, null);
        }
        if (!this.drmSession.hasValidCertificateData(assetCertificateUrl, "1")) {
            enqueueCertificateDataRequest(assetCertificateUrl, "1");
        }
        if (!this.drmSession.hasValidCertificateData(radioCertificateUrl, "1")) {
            enqueueCertificateDataRequest(radioCertificateUrl, "1");
        }
        if (this.drmSession.hasValidLocalLicenseKey("0", sharedLicenseKeyUri, null, true)) {
            playerDrmManager = this;
        } else {
            playerDrmManager = this;
            enqueueLicenseKeyRequest$default(playerDrmManager, sharedLicenseKeyServerUrl, sharedLicenseKeyUri, "0", "simplified", assetCertificateUrl, "1", null, 64, null);
        }
        playerDrmManager.drmManagerStatus = DrmManager.Status.INITIALIZED;
        playerDrmManager.drmHandler.obtainMessage(playerDrmManager.MESSAGE_PREPARE_REQUEST_QUEUE).sendToTarget();
        playerDrmManager.drmHandler.obtainMessage(playerDrmManager.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInvalidKeyProvisioningParams(String licenseServerUrl, String licenseKeyUri, String assetId, String keyServerProtocol, String keyVersion, String certificateUrl) {
        return licenseServerUrl == null || licenseServerUrl.length() == 0 || licenseKeyUri == null || licenseKeyUri.length() == 0 || assetId == null || assetId.length() == 0 || keyServerProtocol == null || keyServerProtocol.length() == 0 || keyVersion == null || keyVersion.length() == 0 || certificateUrl == null || certificateUrl.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateAssetUrlsFromStoreConfiguration() {
        this.playbackStoreConfiguration.isEnhancedAudioEnabled();
        this.playbackStoreConfiguration.isHlsConfigurationValid();
        if (!this.playbackStoreConfiguration.isEnhancedAudioEnabled() || !this.playbackStoreConfiguration.isHlsConfigurationValid()) {
            this.drmSession.saveInitAssetUrls("https://s.mzstatic.com/skdtool_2021_certbundle.bin", "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate", "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps", "skd://itunes.apple.com/P000000000/s1/e1");
            return;
        }
        this.drmSession.saveInitAssetUrls(this.playbackStoreConfiguration.getCertificateUrl(), "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate", this.playbackStoreConfiguration.getLicenseServerUrl(), this.playbackStoreConfiguration.getSharedLicenseKeyUri());
    }

    private final void prepareRequestQueueInternal() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Iterator<DrmRequest> it = this.requestQueue.iterator();
        C19981l.m26524f(it, "iterator(...)");
        while (it.hasNext()) {
            DrmRequest next = it.next();
            int i10 = WhenMappings.$EnumSwitchMapping$0[next.getRequestStatus().ordinal()];
            if (i10 == 1) {
                Message message = new Message();
                message.what = this.MESSAGE_REQUEST_EXECUTOR;
                message.obj = next;
                this.drmHandler.sendMessageDelayed(message, next.getRetryDelayMs());
            } else if (i10 == 2) {
                continue;
            } else if (i10 == 3) {
                this.requestQueue.remove(next);
            } else {
                if (i10 != 4) {
                    throw new C8537n();
                }
                this.requestQueue.remove(next);
                if (next.canRetry()) {
                    next.getErrorCount();
                    next.getRetryDelayMs();
                    Objects.toString(next.getErrorCause());
                    this.requestQueue.add(next);
                }
            }
        }
        this.drmHandler.removeMessages(this.MESSAGE_PREPARE_REQUEST_QUEUE);
        this.drmHandler.sendEmptyMessageAtTime(this.MESSAGE_PREPARE_REQUEST_QUEUE, jUptimeMillis + ((long) this.REQUEST_QUEUE_CHECK_INTERVAL_MS));
    }

    private final void releaseSourceInternal(String assetId) {
        Iterator<DrmRequest> it = this.requestQueue.iterator();
        C19981l.m26524f(it, "iterator(...)");
        while (it.hasNext()) {
            DrmRequest next = it.next();
            if (C19981l.m26521c(next.getId(), assetId)) {
                this.requestQueue.remove(next);
            }
        }
        this.drmSession.releaseSource(assetId);
    }

    private final void updateDrmStateListeners(DrmManager.Status status) {
        List<DrmManager.StatusListener> list = this.statusListeners;
        if (list != null) {
            Iterator<DrmManager.StatusListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onDrmStatusChanged(status);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLicenseKeyListeners(LicenseKeyData licenseKeyData) {
        List<DrmManager.LicenseKeyListener> list = this.licenseKeyListeners;
        if (list != null) {
            Iterator<DrmManager.LicenseKeyListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onKeyRefreshed(licenseKeyData);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public synchronized void addLicenseKeyListener(DrmManager.LicenseKeyListener listener) {
        if (this.licenseKeyListeners == null) {
            this.licenseKeyListeners = new ArrayList();
        }
        if (listener == null) {
            return;
        }
        List<DrmManager.LicenseKeyListener> list = this.licenseKeyListeners;
        if (list != null) {
            list.add(listener);
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void addStatusListener(DrmManager.StatusListener listener) {
        if (this.statusListeners == null) {
            this.statusListeners = new ArrayList();
        }
        if (listener == null) {
            return;
        }
        List<DrmManager.StatusListener> list = this.statusListeners;
        if (list != null) {
            list.add(listener);
        }
        listener.onDrmStatusChanged(this.drmManagerStatus);
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    /* JADX INFO: renamed from: currentStatus, reason: from getter */
    public DrmManager.Status getDrmManagerStatus() {
        return this.drmManagerStatus;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        C19981l.m26525g(msg, "msg");
        try {
            int i10 = msg.what;
            if (i10 == this.MESSAGE_INITIALIZE) {
                PlayerDrmConfigurator.configureDrm(this.playerContext.getApplicationContext());
                if (!this.drmSession.hasInitAssetUrls()) {
                    populateAssetUrlsFromStoreConfiguration();
                }
                if (this.playbackStoreConfiguration.isConfigurationReady()) {
                    initializeDrm();
                    return true;
                }
                C4101g.m6221c(this.coroutineScope, null, null, new C134571(null), 3);
                return true;
            }
            if (i10 == this.MESSAGE_INITIALIZATION_COMPLETE) {
                completeInitializationInternal();
                return true;
            }
            if (i10 == this.MESSAGE_PREPARE_REQUEST_QUEUE) {
                prepareRequestQueueInternal();
                return true;
            }
            if (i10 == this.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK) {
                checkDecryptionKeysExpiryInternal();
                return true;
            }
            if (i10 == this.MESSAGE_REQUEST_EXECUTOR) {
                Object obj = msg.obj;
                DrmRequest drmRequest = obj instanceof DrmRequest ? (DrmRequest) obj : null;
                if (drmRequest == null) {
                    return false;
                }
                C4101g.m6221c(this.coroutineScope, null, null, new C134582(drmRequest, null), 3);
                return true;
            }
            if (i10 == this.MESSAGE_RELEASE_SOURCE) {
                Object obj2 = msg.obj;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null) {
                    Objects.toString(obj2);
                    return false;
                }
                releaseSourceInternal(str);
                return true;
            }
            return true;
        } catch (IOException e10) {
            msg.toString();
            e10.toString();
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public boolean hasNewLicense(String key) {
        if (key == null) {
            return false;
        }
        return this.drmSession.hasNewLicense(key);
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public LicenseKeyData obtainNewLicense(String key) {
        if (key == null) {
            return null;
        }
        return this.drmSession.obtainNewLicense(key);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseAcquired() {
        completeInitializationInternal();
        Iterator<DrmRequest> it = this.requestQueue.iterator();
        C19981l.m26524f(it, "iterator(...)");
        while (it.hasNext()) {
            DrmRequest next = it.next();
            Throwable errorCause = next.getErrorCause();
            if (next.getRequestStatus() == DrmRequest.Status.ERROR && (errorCause instanceof DrmLicenseKeyException) && ((DrmLicenseKeyException) errorCause).getErrorCode() == -84) {
                next.setRequestStatus(DrmRequest.Status.NOT_STARTED);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public LicenseKeyData provisionKey(String assetId, String licenseServerUrl, String licenseKeyUri, String keyServerProtocol, String keyVersion, String certificateUrl, String licenseKeyDir) throws DrmCertificateException, DrmLicenseKeyException, DrmProvisioningParameterException, DrmInitializationException {
        if (this.drmManagerStatus == DrmManager.Status.RELEASED) {
            throw new DrmInitializationException("provisionKey() ERROR drmManager has been released! " + this, null, 2, null);
        }
        if (assetId == null) {
            throw new DrmProvisioningParameterException("assetId is null", null, 2, null);
        }
        if (licenseServerUrl == null) {
            throw new DrmProvisioningParameterException("licenseServerUrl is null", null, 2, null);
        }
        if (licenseKeyUri == null) {
            throw new DrmProvisioningParameterException("licenseKeyUri is null", null, 2, null);
        }
        if (keyServerProtocol == null) {
            throw new DrmProvisioningParameterException("keyServerProtocol is null", null, 2, null);
        }
        if (keyVersion == null) {
            throw new DrmProvisioningParameterException("keyVersion is null", null, 2, null);
        }
        if (certificateUrl == null) {
            throw new DrmProvisioningParameterException("certificateUrl is null", null, 2, null);
        }
        if (isInvalidKeyProvisioningParams(licenseServerUrl, licenseKeyUri, assetId, keyServerProtocol, keyVersion, certificateUrl)) {
            StringBuilder sbM226b = C0087m.m226b("Invalid provisioning parameters. licenseServerUrl: ", licenseServerUrl, ", licenseKeyUri: ", licenseKeyUri, ", assetId: ");
            C1505A.m2596c(sbM226b, assetId, ", keyServerProtocol: ", keyServerProtocol, ", keyVersion: ");
            sbM226b.append(keyVersion);
            throw new DrmProvisioningParameterException(sbM226b.toString(), null, 2, null);
        }
        try {
            LicenseKeyData licenseKeyData = (LicenseKeyData) C4101g.m6222d(C18311f.f58862a, new PlayerDrmManager$provisionKey$licenseKeyData$1(C4101g.m6219a(this.coroutineScope, null, null, new PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1(this, assetId, licenseServerUrl, licenseKeyUri, keyServerProtocol, keyVersion, certificateUrl, licenseKeyDir, null), 3), null));
            updateLicenseKeyListeners(licenseKeyData);
            if (this.drmManagerStatus != DrmManager.Status.READY) {
                this.drmHandler.sendEmptyMessage(this.MESSAGE_INITIALIZATION_COMPLETE);
            }
            return licenseKeyData;
        } catch (CancellationException e10) {
            throw new DrmLicenseKeyException(0, C2802w1.m4655d("provisionKey() cancellation exception for assetId: ", assetId, ", licenseKeyUri: ", licenseKeyUri), e10, 1, null);
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void release() {
        this.drmManagerStatus = DrmManager.Status.RELEASED;
        C4054H.m6145d(this.coroutineScope, null);
        this.leaseManager.removeListener(this);
        this.drmSession.release();
        this.drmHandlerThread.quit();
        List<DrmManager.LicenseKeyListener> list = this.licenseKeyListeners;
        if (list != null) {
            list.clear();
        }
        this.licenseKeyListeners = null;
        List<DrmManager.StatusListener> list2 = this.statusListeners;
        if (list2 != null) {
            list2.clear();
        }
        this.statusListeners = null;
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void releaseSource(String assetId) {
        if (assetId == null) {
            return;
        }
        this.drmHandler.obtainMessage(this.MESSAGE_RELEASE_SOURCE, assetId).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void removeLicenseKeyListener(DrmManager.LicenseKeyListener listener) {
        List<DrmManager.LicenseKeyListener> list;
        if (listener == null || (list = this.licenseKeyListeners) == null) {
            return;
        }
        list.remove(listener);
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void removeStatusListener(DrmManager.StatusListener listener) {
        List<DrmManager.StatusListener> list;
        if (listener == null || (list = this.statusListeners) == null) {
            return;
        }
        list.remove(listener);
    }

    public String toString() {
        return "drmManagerStatus: " + this.drmManagerStatus + " , requestQueueSize: " + this.requestQueue.size() + " " + this.requestQueue + " " + this.drmSession;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerDrmManager(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager) {
        this(playerContext, leaseManager, null, null, 12, null);
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerDrmManager(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager, PlaybackStoreConfiguration playbackStoreConfiguration) {
        this(playerContext, leaseManager, playbackStoreConfiguration, null, 8, null);
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
        C19981l.m26525g(playbackStoreConfiguration, "playbackStoreConfiguration");
    }

    public PlayerDrmManager(MediaPlayerContext playerContext, PlaybackLeaseManager leaseManager, PlaybackStoreConfiguration playbackStoreConfiguration, SVFootHillSessionController drmSession) {
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(leaseManager, "leaseManager");
        C19981l.m26525g(playbackStoreConfiguration, "playbackStoreConfiguration");
        C19981l.m26525g(drmSession, "drmSession");
        this.playerContext = playerContext;
        this.leaseManager = leaseManager;
        this.playbackStoreConfiguration = playbackStoreConfiguration;
        this.drmSession = drmSession;
        this.TAG = "PlayerDrmManager";
        this.MESSAGE_INITIALIZE = 1;
        this.MESSAGE_INITIALIZATION_COMPLETE = 2;
        this.MESSAGE_PREPARE_REQUEST_QUEUE = 3;
        this.MESSAGE_DECRYPTION_KEY_EXPIRY_CHECK = 4;
        this.MESSAGE_REQUEST_EXECUTOR = 5;
        this.MESSAGE_RELEASE_SOURCE = 6;
        this.REQUEST_QUEUE_CHECK_INTERVAL_MS = 5000;
        this.LICENSE_KEY_EXPIRY_CHECK_INTERVAL_MS = 10000;
        HandlerThread handlerThread = new HandlerThread("PlayerDrmManagerHandlerThread");
        this.drmHandlerThread = handlerThread;
        C4108j0 c4108j0 = new C4108j0(new ThreadPoolExecutor(1, 2, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(5)));
        this.dispatcher = c4108j0;
        this.coroutineScope = C4054H.m6142a(c4108j0.plus(C1725p.m2943c()).plus(new PlayerDrmManager$special$$inlined$CoroutineExceptionHandler$1(InterfaceC4046D.a.f13735a, this)));
        this.drmManagerStatus = DrmManager.Status.IDLE;
        this.requestQueue = new ConcurrentLinkedDeque<>();
        leaseManager.addListener(this);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.drmHandler = handler;
        handler.sendEmptyMessage(1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/PlayerDrmManager$LicenseKeyRequest;", "Lcom/apple/android/music/playback/drm/model/DrmRequest;", "licenseServerUrl", "", "licenseKeyUri", "assetId", "keyServerProtocol", "certificateUrl", "keyVersion", "previousLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<init>", "(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "getLicenseServerUrl", "()Ljava/lang/String;", "getLicenseKeyUri", "getAssetId", "getKeyServerProtocol", "getCertificateUrl", "getKeyVersion", "getPreviousLicenseKeyData", "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "run", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class LicenseKeyRequest extends DrmRequest {
        private final String assetId;
        private final String certificateUrl;
        private final String keyServerProtocol;
        private final String keyVersion;
        private final String licenseKeyUri;
        private final String licenseServerUrl;
        private final LicenseKeyData previousLicenseKeyData;
        final /* synthetic */ PlayerDrmManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LicenseKeyRequest(PlayerDrmManager playerDrmManager, String licenseServerUrl, String licenseKeyUri, String assetId, String keyServerProtocol, String certificateUrl, String keyVersion, LicenseKeyData licenseKeyData) {
            super(assetId);
            C19981l.m26525g(licenseServerUrl, "licenseServerUrl");
            C19981l.m26525g(licenseKeyUri, "licenseKeyUri");
            C19981l.m26525g(assetId, "assetId");
            C19981l.m26525g(keyServerProtocol, "keyServerProtocol");
            C19981l.m26525g(certificateUrl, "certificateUrl");
            C19981l.m26525g(keyVersion, "keyVersion");
            this.this$0 = playerDrmManager;
            this.licenseServerUrl = licenseServerUrl;
            this.licenseKeyUri = licenseKeyUri;
            this.assetId = assetId;
            this.keyServerProtocol = keyServerProtocol;
            this.certificateUrl = certificateUrl;
            this.keyVersion = keyVersion;
            this.previousLicenseKeyData = licenseKeyData;
        }

        public final String getAssetId() {
            return this.assetId;
        }

        public final String getCertificateUrl() {
            return this.certificateUrl;
        }

        public final String getKeyServerProtocol() {
            return this.keyServerProtocol;
        }

        public final String getKeyVersion() {
            return this.keyVersion;
        }

        public final String getLicenseKeyUri() {
            return this.licenseKeyUri;
        }

        public final String getLicenseServerUrl() {
            return this.licenseServerUrl;
        }

        public final LicenseKeyData getPreviousLicenseKeyData() {
            return this.previousLicenseKeyData;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0018  */
        @Override // com.apple.android.music.playback.drm.model.DrmRequest
        public Object run(Continuation<? super Unit> continuation) throws Exception {
            PlayerDrmManager$LicenseKeyRequest$run$1 playerDrmManager$LicenseKeyRequest$run$1;
            if (continuation instanceof PlayerDrmManager$LicenseKeyRequest$run$1) {
                playerDrmManager$LicenseKeyRequest$run$1 = (PlayerDrmManager$LicenseKeyRequest$run$1) continuation;
                int i10 = playerDrmManager$LicenseKeyRequest$run$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    playerDrmManager$LicenseKeyRequest$run$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    playerDrmManager$LicenseKeyRequest$run$1 = new PlayerDrmManager$LicenseKeyRequest$run$1(this, continuation);
                }
            } else {
                playerDrmManager$LicenseKeyRequest$run$1 = new PlayerDrmManager$LicenseKeyRequest$run$1(this, continuation);
            }
            PlayerDrmManager$LicenseKeyRequest$run$1 playerDrmManager$LicenseKeyRequest$run$2 = playerDrmManager$LicenseKeyRequest$run$1;
            Object objProvisionLicenseKey = playerDrmManager$LicenseKeyRequest$run$2.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = playerDrmManager$LicenseKeyRequest$run$2.label;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(objProvisionLicenseKey);
                    String unused = this.this$0.TAG;
                    setRequestStatus(DrmRequest.Status.RUNNING);
                    if (this.this$0.isInvalidKeyProvisioningParams(this.licenseServerUrl, this.licenseKeyUri, this.assetId, this.keyServerProtocol, this.keyVersion, this.certificateUrl)) {
                        throw new DrmProvisioningParameterException("Invalid license key provisioning parameters: " + this.licenseServerUrl + ", " + this.licenseKeyUri + ", " + this.assetId + ", " + this.keyServerProtocol + " " + this.keyVersion + ", " + this.certificateUrl, null, 2, null);
                    }
                    boolean zM26521c = C19981l.m26521c(this.licenseKeyUri, "skd://itunes.apple.com/P000000000/s1/e1");
                    String unused2 = this.this$0.TAG;
                    SVFootHillSessionController sVFootHillSessionController = this.this$0.drmSession;
                    String str = this.assetId;
                    String str2 = this.licenseServerUrl;
                    String str3 = this.licenseKeyUri;
                    String str4 = this.keyServerProtocol;
                    String str5 = this.keyVersion;
                    String str6 = this.certificateUrl;
                    playerDrmManager$LicenseKeyRequest$run$2.L$0 = this;
                    playerDrmManager$LicenseKeyRequest$run$2.label = 1;
                    objProvisionLicenseKey = sVFootHillSessionController.provisionLicenseKey(str, str2, str3, str4, str5, str6, null, zM26521c, playerDrmManager$LicenseKeyRequest$run$2);
                    if (objProvisionLicenseKey == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (LicenseKeyRequest) playerDrmManager$LicenseKeyRequest$run$2.L$0;
                    C8541r.m11034b(objProvisionLicenseKey);
                }
                C4054H.m6147f(this.this$0.coroutineScope);
                String unused3 = this.this$0.TAG;
                this.this$0.updateLicenseKeyListeners((LicenseKeyData) objProvisionLicenseKey);
                if (this.this$0.drmManagerStatus != DrmManager.Status.READY) {
                    this.this$0.drmHandler.sendEmptyMessage(this.this$0.MESSAGE_INITIALIZATION_COMPLETE);
                }
                this.setRequestStatus(DrmRequest.Status.COMPLETE);
            } catch (Exception e10) {
                String unused4 = this.this$0.TAG;
                e10.toString();
                setErrorCount(getErrorCount() + 1);
                setErrorCause(e10);
                setRequestStatus(DrmRequest.Status.ERROR);
                if (e10 instanceof CancellationException) {
                    throw e10;
                }
            }
            return Unit.f64582a;
        }

        public /* synthetic */ LicenseKeyRequest(PlayerDrmManager playerDrmManager, String str, String str2, String str3, String str4, String str5, String str6, LicenseKeyData licenseKeyData, int i10, C19976g c19976g) {
            this(playerDrmManager, str, str2, str3, str4, str5, str6, (i10 & 64) != 0 ? null : licenseKeyData);
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager
    public void acquireSource(String assetId) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PlayerDrmManager(MediaPlayerContext mediaPlayerContext, PlaybackLeaseManager playbackLeaseManager, PlaybackStoreConfiguration playbackStoreConfiguration, SVFootHillSessionController sVFootHillSessionController, int i10, C19976g c19976g) {
        PlaybackLeaseManager playbackLeaseManagerImpl = (i10 & 2) != 0 ? new PlaybackLeaseManagerImpl(mediaPlayerContext, null, null, 6, null) : playbackLeaseManager;
        this(mediaPlayerContext, playbackLeaseManagerImpl, (i10 & 4) != 0 ? mediaPlayerContext.getPlaybackStoreConfiguration() : playbackStoreConfiguration, (i10 & 8) != 0 ? new SVFootHillSessionControllerImpl(mediaPlayerContext, playbackLeaseManagerImpl, null, null, null, null, 60, null) : sVFootHillSessionController);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseErrorCondition(int errorCode, String errorMessage) {
    }
}
