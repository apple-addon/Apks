package com.apple.android.music.playback.player.drm.fpdi;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.PowerManager;
import android.util.Base64;
import androidx.annotation.Keep;
import androidx.media3.exoplayer.drm.C9223v;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import bi.C10058J;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.EOFException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.UUID;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p112F3.C1255m;
import p115F6.RunnableC1296f;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p149Gj.C1708A;
import p195J3.C2478R0;
import p258M5.RunnableC3635n;
import p360R3.InterfaceC4999v;
import p388Sa.C5767D;
import p434Uf.C6809l0;
import p481X3.RunnableC7637d;
import p803oi.InterfaceC21233l;
import p856rg.C22988b;
import p987z3.C25732k;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\fJ\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\fJ)\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R&\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R(\u00101\u001a\u0004\u0018\u00010\r2\b\u00100\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, m26487d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;", "Landroidx/media3/exoplayer/drm/j;", "Landroid/content/Context;", "context", "", "pssh", "Lkotlin/Function1;", "", "callback", "<init>", "(Landroid/content/Context;[BLoi/l;)V", "releaseDrm", "()V", "Ljava/lang/Exception;", "error", "fail", "(Ljava/lang/Exception;)V", "Lz3/r;", "createFormatWithDRMData", "([B)Lz3/r;", "Lz3/w;", "createFPDIMediaItem", "()Lz3/w;", "generateChallenge", "release", "", "windowIndex", "LR3/v$b;", "mediaPeriodId", "state", "onDrmSessionAcquired", "(ILR3/v$b;I)V", "onDrmSessionManagerError", "(ILR3/v$b;Ljava/lang/Exception;)V", "onDrmSessionReleased", "(ILR3/v$b;)V", "Landroid/content/Context;", "[B", "Loi/l;", "Landroidx/media3/exoplayer/drm/k;", "drmSessionManager", "Landroidx/media3/exoplayer/drm/k;", "Landroidx/media3/exoplayer/drm/f;", "drmSession", "Landroidx/media3/exoplayer/drm/f;", "", "certEvicted", "Z", "value", "lastFailure", "Ljava/lang/Exception;", "getLastFailure", "()Ljava/lang/Exception;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "playbackCertificateManager", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FPDILicenseRequest implements InterfaceC9211j {
    private static final String BLAME_CLASS = "com.apple.android.music.playback.player.drm.fpdi.FpdiFailure";
    private static final String CERT_PARSE_FAILURE = "Failed to parse signed service certificate";
    private static final String DEFAULT_LICENSE_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/fpsRequest";
    private static final UUID DRM_SCHEME_UUID;

    /* JADX INFO: renamed from: ID */
    private static final String f46978ID = "FPDIFullMode";
    private static final int MAX_CAUSE_DEPTH = 10;
    private static final String TITLE = "fpdi";
    private static final String URL = "https://fpdi-fullmode.com";
    private InterfaceC21233l<? super byte[], Unit> callback;
    private boolean certEvicted;
    private final Context context;
    private InterfaceC9207f drmSession;
    private InterfaceC9212k drmSessionManager;
    private Handler handler;
    private HandlerThread handlerThread;
    private volatile Exception lastFailure;
    private PlayerPlaybackCertManager playbackCertificateManager;
    private final byte[] pssh;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "FPDILicenseRequest";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0014\u0010&\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010(\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001c¨\u0006,"}, m26487d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;", "", "<init>", "()V", "", "t", "Ljava/lang/StackTraceElement;", "marker", "(Ljava/lang/Throwable;)Ljava/lang/StackTraceElement;", "LFj/i;", "causes", "(Ljava/lang/Throwable;)LFj/i;", "", "causeChain", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "isTransportFault", "(Ljava/lang/Throwable;)Z", "Landroid/content/Context;", "context", "Ljava/lang/Exception;", "cause", "Lrg/b$a;", "customKeysAndValues", "", "recordNonFatal", "(Landroid/content/Context;Ljava/lang/Exception;Lrg/b$a;)V", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Ljava/util/UUID;", "DRM_SCHEME_UUID", "Ljava/util/UUID;", "ID", "URL", "TITLE", "DEFAULT_LICENSE_URL", "CERT_PARSE_FAILURE", "", "MAX_CAUSE_DEPTH", "I", "BLAME_CLASS", "FpdiException", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Keep
        @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion$FpdiException;", "Ljava/lang/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class FpdiException extends Exception {
            /* JADX WARN: Illegal instructions before constructor call */
            public FpdiException(Throwable cause) {
                C19981l.m26525g(cause, "cause");
                Companion companion = FPDILicenseRequest.INSTANCE;
                super(companion.causeChain(cause));
                List listM2521M = C1471t.m2521M(companion.causes(cause));
                Throwable th2 = (Throwable) C10083v.m14456l0(listM2521M);
                ArrayList arrayList = new ArrayList();
                arrayList.add(companion.marker(th2));
                StackTraceElement[] stackTrace = th2.getStackTrace();
                C19981l.m26524f(stackTrace, "getStackTrace(...)");
                arrayList.addAll(C20236f0.m26722d(stackTrace));
                Iterator it = C10080s.m14402F(C10083v.m14441W(listM2521M)).iterator();
                while (true) {
                    ListIterator<T> listIterator = ((C10058J.a) it).f36779a;
                    if (!listIterator.hasPrevious()) {
                        setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                        return;
                    }
                    Throwable th3 = (Throwable) listIterator.previous();
                    arrayList.add(FPDILicenseRequest.INSTANCE.marker(th3));
                    StackTraceElement[] stackTrace2 = th3.getStackTrace();
                    C19981l.m26524f(stackTrace2, "getStackTrace(...)");
                    arrayList.addAll(C20236f0.m26722d(stackTrace2));
                }
            }
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String causeChain(Throwable th2) {
            return C1471t.m2514F(causes(th2), " <- ", null, 62);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InterfaceC1460i<Throwable> causes(Throwable th2) {
            return C1471t.m2520L(C1467p.m2508x(new C5767D(3), th2), 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Throwable causes$lambda$0(Throwable it) {
            C19981l.m26525g(it, "it");
            return it.getCause();
        }

        private final boolean isTransportFault(Throwable th2) {
            for (Throwable th3 : causes(th2)) {
                if ((th3 instanceof UnknownHostException) || (th3 instanceof SocketException) || (th3 instanceof SocketTimeoutException) || (th3 instanceof SSLException) || (th3 instanceof EOFException)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final StackTraceElement marker(Throwable t9) {
            return new StackTraceElement(FPDILicenseRequest.BLAME_CLASS, t9.getClass().getSimpleName(), "FPDILicenseRequest.kt", 0);
        }

        public static /* synthetic */ void recordNonFatal$default(Companion companion, Context context, Exception exc, C22988b.a aVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                aVar = new C22988b.a();
            }
            companion.recordNonFatal(context, exc, aVar);
        }

        private static final void recordNonFatal$lambda$3(Exception exc) throws FpdiException {
            throw new FpdiException(exc);
        }

        public final String getTAG() {
            return FPDILicenseRequest.TAG;
        }

        public final void recordNonFatal(Context context, Exception cause, C22988b.a customKeysAndValues) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
            C19981l.m26525g(context, "context");
            C19981l.m26525g(cause, "cause");
            C19981l.m26525g(customKeysAndValues, "customKeysAndValues");
            getTAG();
            PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
            boolean z10 = false;
            boolean zIsPowerSaveMode = powerManager != null ? powerManager.isPowerSaveMode() : false;
            boolean zIsDeviceIdleMode = powerManager != null ? powerManager.isDeviceIdleMode() : false;
            boolean zIsDeviceLightIdleMode = (Build.VERSION.SDK_INT < 33 || powerManager == null) ? false : powerManager.isDeviceLightIdleMode();
            String packageName = context.getPackageName();
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                List<ActivityManager.RunningAppProcessInfo> list = runningAppProcesses;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
                        if (runningAppProcessInfo.importance == 100 && C19981l.m26521c(runningAppProcessInfo.processName, packageName)) {
                            z10 = true;
                            break;
                        }
                    }
                }
            }
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            FpdiException fpdiException = new FpdiException(cause);
            customKeysAndValues.m29323a("fpdi_is_foreground", z10);
            customKeysAndValues.m29323a("fpdi_power_save", zIsPowerSaveMode);
            customKeysAndValues.m29323a("fpdi_device_idle", zIsDeviceIdleMode);
            customKeysAndValues.m29323a("fpdi_device_light_idle", zIsDeviceLightIdleMode);
            customKeysAndValues.m29325c("fpdi_cause", cause.getClass().getSimpleName());
            firebaseCrashlytics.recordException(fpdiException, new C22988b(customKeysAndValues));
        }

        private Companion() {
        }
    }

    static {
        UUID WIDEVINE_UUID = C25732k.f88697e;
        C19981l.m26524f(WIDEVINE_UUID, "WIDEVINE_UUID");
        DRM_SCHEME_UUID = WIDEVINE_UUID;
    }

    public FPDILicenseRequest(Context context, byte[] pssh, InterfaceC21233l<? super byte[], Unit> interfaceC21233l) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(pssh, "pssh");
        this.context = context;
        this.pssh = pssh;
        this.callback = interfaceC21233l;
        HandlerThread handlerThread = new HandlerThread("FPDILicenseRequest:Handler", 10);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
        this.handlerThread = handlerThread;
    }

    private final C25744w createFPDIMediaItem() {
        C25744w.g gVar;
        C25744w.c.a aVar = new C25744w.c.a();
        new C25744w.e.a();
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l0 = C6809l0.f23112e;
        C25744w.f.a aVar2 = new C25744w.f.a();
        C25744w.h hVar = C25744w.h.f89030d;
        Uri uri = Uri.parse(URL);
        C25746y.a aVar3 = new C25746y.a();
        aVar3.f89146a = TITLE;
        aVar3.f89143H = 0;
        C25746y c25746y = new C25746y(aVar3);
        C25744w.e.a aVar4 = new C25744w.e.a(C25732k.f88697e);
        aVar4.f88994e = true;
        aVar4.f88993d = true;
        aVar4.f88991b = Uri.parse(DEFAULT_LICENSE_URL);
        C25744w.e.a aVarM32164a = new C25744w.e(aVar4).m32164a();
        C1255m.m2211y(aVarM32164a.f88991b == null || aVarM32164a.f88990a != null);
        if (uri != null) {
            gVar = new C25744w.g(uri, null, aVarM32164a.f88990a != null ? new C25744w.e(aVarM32164a) : null, null, list, null, c6809l0, C16311C.TIME_UNSET);
        } else {
            gVar = null;
        }
        return new C25744w(f46978ID, new C25744w.d(aVar), gVar, new C25744w.f(aVar2), c25746y, hVar);
    }

    private final C25739r createFormatWithDRMData(byte[] pssh) {
        C25737p c25737p = new C25737p((List<C25737p.b>) C0354c.m568l(new C25737p.b(DRM_SCHEME_UUID, MimeTypes.VIDEO_MP4, pssh)));
        C25739r.a aVar = new C25739r.a();
        aVar.f88897r = c25737p;
        return new C25739r(aVar);
    }

    private final void fail(Exception error) {
        this.lastFailure = error;
        Companion.recordNonFatal$default(INSTANCE, this.context, error, null, 4, null);
        InterfaceC21233l<? super byte[], Unit> interfaceC21233l = this.callback;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(null);
        }
        this.callback = null;
        release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateChallenge$lambda$5(FPDILicenseRequest fPDILicenseRequest) {
        InterfaceC9207f interfaceC9207fMo12975b;
        try {
            PlayerPlaybackCertManager playerPlaybackCertManager = new PlayerPlaybackCertManager(fPDILicenseRequest.context);
            fPDILicenseRequest.playbackCertificateManager = playerPlaybackCertManager;
            InterfaceC9212k interfaceC9212k = new FPDIDrmSessionManagerProvider(fPDILicenseRequest.context, playerPlaybackCertManager, new C10979g(fPDILicenseRequest, 2)).get(fPDILicenseRequest.createFPDIMediaItem());
            fPDILicenseRequest.drmSessionManager = interfaceC9212k;
            if (interfaceC9212k != null) {
                interfaceC9212k.mo12977d(fPDILicenseRequest.handler.getLooper(), C2478R0.f8035c);
            }
            InterfaceC9212k interfaceC9212k2 = fPDILicenseRequest.drmSessionManager;
            if (interfaceC9212k2 != null) {
                interfaceC9212k2.prepare();
            }
            InterfaceC9212k interfaceC9212k3 = fPDILicenseRequest.drmSessionManager;
            if (interfaceC9212k3 != null) {
                InterfaceC9211j.a aVar = new InterfaceC9211j.a();
                Handler handler = fPDILicenseRequest.handler;
                handler.getClass();
                InterfaceC9211j.a.C26099a c26099a = new InterfaceC9211j.a.C26099a();
                c26099a.f32420a = handler;
                c26099a.f32421b = fPDILicenseRequest;
                aVar.f32419c.add(c26099a);
                Unit unit = Unit.f64582a;
                interfaceC9207fMo12975b = interfaceC9212k3.mo12975b(aVar, fPDILicenseRequest.createFormatWithDRMData(fPDILicenseRequest.pssh));
            } else {
                interfaceC9207fMo12975b = null;
            }
            fPDILicenseRequest.drmSession = interfaceC9207fMo12975b;
        } catch (Exception e10) {
            fPDILicenseRequest.fail(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generateChallenge$lambda$5$lambda$4$lambda$2(FPDILicenseRequest fPDILicenseRequest, byte[] challenge) {
        C19981l.m26525g(challenge, "challenge");
        InterfaceC21233l<? super byte[], Unit> interfaceC21233l = fPDILicenseRequest.callback;
        if (interfaceC21233l != null) {
            Base64.encodeToString(challenge, 2);
            interfaceC21233l.invoke(challenge);
        }
        fPDILicenseRequest.callback = null;
        fPDILicenseRequest.release();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDrmSessionManagerError$lambda$7(FPDILicenseRequest fPDILicenseRequest) {
        PlayerPlaybackCertManager playerPlaybackCertManager = fPDILicenseRequest.playbackCertificateManager;
        if (playerPlaybackCertManager != null) {
            playerPlaybackCertManager.removeCertFile(PlayerPlaybackCertManager.CertType.Widevine);
        }
        fPDILicenseRequest.releaseDrm();
        fPDILicenseRequest.generateChallenge();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void release$lambda$6(FPDILicenseRequest fPDILicenseRequest) {
        fPDILicenseRequest.releaseDrm();
        HandlerThread handlerThread = fPDILicenseRequest.handlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        fPDILicenseRequest.handlerThread = null;
        fPDILicenseRequest.playbackCertificateManager = null;
    }

    private final void releaseDrm() {
        try {
            InterfaceC9207f interfaceC9207f = this.drmSession;
            if (interfaceC9207f != null) {
                interfaceC9207f.mo12962d(null);
            }
        } catch (Exception e10) {
            FirebaseCrashlytics.getInstance().recordException(e10);
        }
        this.drmSession = null;
        try {
            InterfaceC9212k interfaceC9212k = this.drmSessionManager;
            if (interfaceC9212k != null) {
                interfaceC9212k.release();
            }
        } catch (Exception e11) {
            FirebaseCrashlytics.getInstance().recordException(e11);
        }
        this.drmSessionManager = null;
    }

    public final void generateChallenge() {
        this.handler.post(new RunnableC7637d(this, 1));
    }

    public final Exception getLastFailure() {
        return this.lastFailure;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(int i10, InterfaceC4999v.b bVar) {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public void onDrmSessionAcquired(int windowIndex, InterfaceC4999v.b mediaPeriodId, int state) {
        Objects.toString(mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public void onDrmSessionManagerError(int windowIndex, InterfaceC4999v.b mediaPeriodId, Exception error) {
        String message;
        String message2;
        C19981l.m26525g(error, "error");
        error.getMessage();
        Objects.toString(mediaPeriodId);
        if (this.certEvicted || (((message = error.getMessage()) == null || !C1708A.m2849F(message, CERT_PARSE_FAILURE, false)) && !((error instanceof IllegalArgumentException) && (message2 = error.getMessage()) != null && C1708A.m2849F(message2, "BAD_VALUE", false)))) {
            fail(error);
        } else {
            this.certEvicted = true;
            this.handler.post(new RunnableC1296f(this, 4));
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public void onDrmSessionReleased(int windowIndex, InterfaceC4999v.b mediaPeriodId) {
        Objects.toString(mediaPeriodId);
    }

    public final void release() {
        this.handler.post(new RunnableC3635n(this, 1));
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(int i10, InterfaceC4999v.b bVar, C9223v c9223v) {
    }

    public /* bridge */ /* synthetic */ void onDrmKeysRemoved(int i10, InterfaceC4999v.b bVar) {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public /* bridge */ /* synthetic */ void onDrmKeysRestored(int i10, InterfaceC4999v.b bVar) {
    }
}
