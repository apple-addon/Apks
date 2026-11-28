package com.apple.android.music.playback.player.drm.fpdi;

import Bd.c;
import F3.m;
import Fj.i;
import Fj.p;
import Fj.t;
import Gj.A;
import J3.R0;
import M5.n;
import R3.InterfaceC1871v;
import Sa.D;
import Uf.l0;
import X3.RunnableC2710d;
import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.PowerManager;
import android.util.Base64;
import androidx.annotation.Keep;
import androidx.media3.exoplayer.drm.f;
import androidx.media3.exoplayer.drm.j;
import androidx.media3.exoplayer.drm.k;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager;
import com.google.android.exoplayer2.C;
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
import kotlin.jvm.internal.C5263g;
import p042bi.J;
import p042bi.s;
import p042bi.v;
import p242la.C5335f0;
import p308oi.l;
import p366rg.b;
import p509z3.C7048k;
import p509z3.C7053p;
import p509z3.C7059w;
import p509z3.r;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\fJ\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\fJ)\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R&\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R(\u00101\u001a\u0004\u0018\u00010\r2\b\u00100\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;", "Landroidx/media3/exoplayer/drm/j;", "Landroid/content/Context;", "context", "", "pssh", "Lkotlin/Function1;", "", "callback", "<init>", "(Landroid/content/Context;[BLoi/l;)V", "releaseDrm", "()V", "Ljava/lang/Exception;", "error", "fail", "(Ljava/lang/Exception;)V", "Lz3/r;", "createFormatWithDRMData", "([B)Lz3/r;", "Lz3/w;", "createFPDIMediaItem", "()Lz3/w;", "generateChallenge", "release", "", "windowIndex", "LR3/v$b;", "mediaPeriodId", "state", "onDrmSessionAcquired", "(ILR3/v$b;I)V", "onDrmSessionManagerError", "(ILR3/v$b;Ljava/lang/Exception;)V", "onDrmSessionReleased", "(ILR3/v$b;)V", "Landroid/content/Context;", "[B", "Loi/l;", "Landroidx/media3/exoplayer/drm/k;", "drmSessionManager", "Landroidx/media3/exoplayer/drm/k;", "Landroidx/media3/exoplayer/drm/f;", "drmSession", "Landroidx/media3/exoplayer/drm/f;", "", "certEvicted", "Z", "value", "lastFailure", "Ljava/lang/Exception;", "getLastFailure", "()Ljava/lang/Exception;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "playbackCertificateManager", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FPDILicenseRequest implements j {
    private static final String BLAME_CLASS = "com.apple.android.music.playback.player.drm.fpdi.FpdiFailure";
    private static final String CERT_PARSE_FAILURE = "Failed to parse signed service certificate";
    private static final String DEFAULT_LICENSE_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/fpsRequest";
    private static final UUID DRM_SCHEME_UUID;
    private static final String ID = "FPDIFullMode";
    private static final int MAX_CAUSE_DEPTH = 10;
    private static final String TITLE = "fpdi";
    private static final String URL = "https://fpdi-fullmode.com";
    private l<? super byte[], Unit> callback;
    private boolean certEvicted;
    private final Context context;
    private f drmSession;
    private k drmSessionManager;
    private Handler handler;
    private HandlerThread handlerThread;
    private volatile Exception lastFailure;
    private PlayerPlaybackCertManager playbackCertificateManager;
    private final byte[] pssh;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "FPDILicenseRequest";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0014\u0010&\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010(\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001c¨\u0006,"}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;", "", "<init>", "()V", "", "t", "Ljava/lang/StackTraceElement;", "marker", "(Ljava/lang/Throwable;)Ljava/lang/StackTraceElement;", "LFj/i;", "causes", "(Ljava/lang/Throwable;)LFj/i;", "", "causeChain", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "isTransportFault", "(Ljava/lang/Throwable;)Z", "Landroid/content/Context;", "context", "Ljava/lang/Exception;", "cause", "Lrg/b$a;", "customKeysAndValues", "", "recordNonFatal", "(Landroid/content/Context;Ljava/lang/Exception;Lrg/b$a;)V", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Ljava/util/UUID;", "DRM_SCHEME_UUID", "Ljava/util/UUID;", "ID", "URL", "TITLE", "DEFAULT_LICENSE_URL", "CERT_PARSE_FAILURE", "", "MAX_CAUSE_DEPTH", "I", "BLAME_CLASS", "FpdiException", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Keep
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion$FpdiException;", "Ljava/lang/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class FpdiException extends Exception {
            /* JADX WARN: Illegal instructions before constructor call */
            public FpdiException(Throwable cause) {
                kotlin.jvm.internal.l.g(cause, "cause");
                Companion companion = FPDILicenseRequest.INSTANCE;
                super(companion.causeChain(cause));
                List listM = t.M(companion.causes(cause));
                Throwable th2 = (Throwable) v.l0(listM);
                ArrayList arrayList = new ArrayList();
                arrayList.add(companion.marker(th2));
                StackTraceElement[] stackTrace = th2.getStackTrace();
                kotlin.jvm.internal.l.f(stackTrace, "getStackTrace(...)");
                arrayList.addAll(C5335f0.d(stackTrace));
                Iterator it = s.F(v.W(listM)).iterator();
                while (true) {
                    ListIterator<T> listIterator = ((J.a) it).f36218a;
                    if (!listIterator.hasPrevious()) {
                        setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                        return;
                    }
                    Throwable th3 = (Throwable) listIterator.previous();
                    arrayList.add(FPDILicenseRequest.INSTANCE.marker(th3));
                    StackTraceElement[] stackTrace2 = th3.getStackTrace();
                    kotlin.jvm.internal.l.f(stackTrace2, "getStackTrace(...)");
                    arrayList.addAll(C5335f0.d(stackTrace2));
                }
            }
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String causeChain(Throwable th2) {
            return t.F(causes(th2), " <- ", null, 62);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final i<Throwable> causes(Throwable th2) {
            return t.L(p.x(new D(3), th2), 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Throwable causes$lambda$0(Throwable it) {
            kotlin.jvm.internal.l.g(it, "it");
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

        public static /* synthetic */ void recordNonFatal$default(Companion companion, Context context, Exception exc, b.a aVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                aVar = new b.a();
            }
            companion.recordNonFatal(context, exc, aVar);
        }

        private static final void recordNonFatal$lambda$3(Exception exc) throws FpdiException {
            throw new FpdiException(exc);
        }

        public final String getTAG() {
            return FPDILicenseRequest.TAG;
        }

        public final void recordNonFatal(Context context, Exception cause, b.a customKeysAndValues) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
            kotlin.jvm.internal.l.g(context, "context");
            kotlin.jvm.internal.l.g(cause, "cause");
            kotlin.jvm.internal.l.g(customKeysAndValues, "customKeysAndValues");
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
                        if (runningAppProcessInfo.importance == 100 && kotlin.jvm.internal.l.c(runningAppProcessInfo.processName, packageName)) {
                            z10 = true;
                            break;
                        }
                    }
                }
            }
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            FpdiException fpdiException = new FpdiException(cause);
            customKeysAndValues.a("fpdi_is_foreground", z10);
            customKeysAndValues.a("fpdi_power_save", zIsPowerSaveMode);
            customKeysAndValues.a("fpdi_device_idle", zIsDeviceIdleMode);
            customKeysAndValues.a("fpdi_device_light_idle", zIsDeviceLightIdleMode);
            customKeysAndValues.c("fpdi_cause", cause.getClass().getSimpleName());
            firebaseCrashlytics.recordException(fpdiException, new b(customKeysAndValues));
        }

        private Companion() {
        }
    }

    static {
        UUID WIDEVINE_UUID = C7048k.f86768e;
        kotlin.jvm.internal.l.f(WIDEVINE_UUID, "WIDEVINE_UUID");
        DRM_SCHEME_UUID = WIDEVINE_UUID;
    }

    public FPDILicenseRequest(Context context, byte[] pssh, l<? super byte[], Unit> lVar) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(pssh, "pssh");
        this.context = context;
        this.pssh = pssh;
        this.callback = lVar;
        HandlerThread handlerThread = new HandlerThread("FPDILicenseRequest:Handler", 10);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
        this.handlerThread = handlerThread;
    }

    private final C7059w createFPDIMediaItem() {
        C7059w.g gVar;
        C7059w.c.a aVar = new C7059w.c.a();
        new C7059w.e.a();
        List list = Collections.EMPTY_LIST;
        l0 l0Var = l0.f22820e;
        C7059w.f.a aVar2 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        Uri uri = Uri.parse(URL);
        y.a aVar3 = new y.a();
        aVar3.f87203a = TITLE;
        aVar3.f87200H = 0;
        y yVar = new y(aVar3);
        C7059w.e.a aVar4 = new C7059w.e.a(C7048k.f86768e);
        aVar4.f87055e = true;
        aVar4.f87054d = true;
        aVar4.f87052b = Uri.parse(DEFAULT_LICENSE_URL);
        C7059w.e.a aVarA = new C7059w.e(aVar4).a();
        m.y(aVarA.f87052b == null || aVarA.f87051a != null);
        if (uri != null) {
            gVar = new C7059w.g(uri, null, aVarA.f87051a != null ? new C7059w.e(aVarA) : null, null, list, null, l0Var, C.TIME_UNSET);
        } else {
            gVar = null;
        }
        return new C7059w(ID, new C7059w.d(aVar), gVar, new C7059w.f(aVar2), yVar, hVar);
    }

    private final r createFormatWithDRMData(byte[] pssh) {
        C7053p c7053p = new C7053p((List<C7053p.b>) c.l(new C7053p.b(DRM_SCHEME_UUID, MimeTypes.VIDEO_MP4, pssh)));
        r.a aVar = new r.a();
        aVar.f86963r = c7053p;
        return new r(aVar);
    }

    private final void fail(Exception error) {
        this.lastFailure = error;
        Companion.recordNonFatal$default(INSTANCE, this.context, error, null, 4, null);
        l<? super byte[], Unit> lVar = this.callback;
        if (lVar != null) {
            lVar.invoke(null);
        }
        this.callback = null;
        release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateChallenge$lambda$5(FPDILicenseRequest fPDILicenseRequest) {
        f fVarB;
        try {
            PlayerPlaybackCertManager playerPlaybackCertManager = new PlayerPlaybackCertManager(fPDILicenseRequest.context);
            fPDILicenseRequest.playbackCertificateManager = playerPlaybackCertManager;
            k kVar = new FPDIDrmSessionManagerProvider(fPDILicenseRequest.context, playerPlaybackCertManager, new C3282g(fPDILicenseRequest, 2)).get(fPDILicenseRequest.createFPDIMediaItem());
            fPDILicenseRequest.drmSessionManager = kVar;
            if (kVar != null) {
                kVar.d(fPDILicenseRequest.handler.getLooper(), R0.f7944c);
            }
            k kVar2 = fPDILicenseRequest.drmSessionManager;
            if (kVar2 != null) {
                kVar2.prepare();
            }
            k kVar3 = fPDILicenseRequest.drmSessionManager;
            if (kVar3 != null) {
                j.a aVar = new j.a();
                Handler handler = fPDILicenseRequest.handler;
                handler.getClass();
                j.a.C0376a c0376a = new j.a.C0376a();
                c0376a.f31944a = handler;
                c0376a.f31945b = fPDILicenseRequest;
                aVar.f31943c.add(c0376a);
                Unit unit = Unit.f62964a;
                fVarB = kVar3.b(aVar, fPDILicenseRequest.createFormatWithDRMData(fPDILicenseRequest.pssh));
            } else {
                fVarB = null;
            }
            fPDILicenseRequest.drmSession = fVarB;
        } catch (Exception e10) {
            fPDILicenseRequest.fail(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generateChallenge$lambda$5$lambda$4$lambda$2(FPDILicenseRequest fPDILicenseRequest, byte[] challenge) {
        kotlin.jvm.internal.l.g(challenge, "challenge");
        l<? super byte[], Unit> lVar = fPDILicenseRequest.callback;
        if (lVar != null) {
            Base64.encodeToString(challenge, 2);
            lVar.invoke(challenge);
        }
        fPDILicenseRequest.callback = null;
        fPDILicenseRequest.release();
        return Unit.f62964a;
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
            f fVar = this.drmSession;
            if (fVar != null) {
                fVar.d(null);
            }
        } catch (Exception e10) {
            FirebaseCrashlytics.getInstance().recordException(e10);
        }
        this.drmSession = null;
        try {
            k kVar = this.drmSessionManager;
            if (kVar != null) {
                kVar.release();
            }
        } catch (Exception e11) {
            FirebaseCrashlytics.getInstance().recordException(e11);
        }
        this.drmSessionManager = null;
    }

    public final void generateChallenge() {
        this.handler.post(new RunnableC2710d(this, 1));
    }

    public final Exception getLastFailure() {
        return this.lastFailure;
    }

    @Override // androidx.media3.exoplayer.drm.j
    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(int i10, InterfaceC1871v.b bVar) {
    }

    @Override // androidx.media3.exoplayer.drm.j
    public void onDrmSessionAcquired(int windowIndex, InterfaceC1871v.b mediaPeriodId, int state) {
        Objects.toString(mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.drm.j
    public void onDrmSessionManagerError(int windowIndex, InterfaceC1871v.b mediaPeriodId, Exception error) {
        String message;
        String message2;
        kotlin.jvm.internal.l.g(error, "error");
        error.getMessage();
        Objects.toString(mediaPeriodId);
        if (this.certEvicted || (((message = error.getMessage()) == null || !A.F(message, CERT_PARSE_FAILURE, false)) && !((error instanceof IllegalArgumentException) && (message2 = error.getMessage()) != null && A.F(message2, "BAD_VALUE", false)))) {
            fail(error);
        } else {
            this.certEvicted = true;
            this.handler.post(new F6.f(this, 4));
        }
    }

    @Override // androidx.media3.exoplayer.drm.j
    public void onDrmSessionReleased(int windowIndex, InterfaceC1871v.b mediaPeriodId) {
        Objects.toString(mediaPeriodId);
    }

    public final void release() {
        this.handler.post(new n(this, 1));
    }

    @Override // androidx.media3.exoplayer.drm.j
    public /* bridge */ /* synthetic */ void onDrmKeysLoaded(int i10, InterfaceC1871v.b bVar, androidx.media3.exoplayer.drm.v vVar) {
    }

    public /* bridge */ /* synthetic */ void onDrmKeysRemoved(int i10, InterfaceC1871v.b bVar) {
    }

    @Override // androidx.media3.exoplayer.drm.j
    public /* bridge */ /* synthetic */ void onDrmKeysRestored(int i10, InterfaceC1871v.b bVar) {
    }
}
