package com.apple.android.music.player.mediarouter.cast;

import N4.l;
import N4.m;
import N4.q;
import Nj.C;
import Nj.C1709l;
import Nj.G;
import Nj.H;
import Nj.S;
import Nj.Y;
import Pj.t;
import Qj.C1824b0;
import Qj.C1850z;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.m0;
import Qj.z0;
import Ve.E;
import Ve.F;
import Ve.InterfaceC2601d;
import Ve.InterfaceC2603f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.library3.W;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.internal.cast.C4377d0;
import com.google.android.gms.internal.cast.X;
import com.google.android.gms.internal.cast.Z;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.InterfaceC2824d;
import p038be.C3115d;
import p038be.C3116e;
import p038be.C3128q;
import p038be.Q;
import p042bi.v;
import p060ce.AbstractC3213m;
import p060ce.C3202b;
import p060ce.C3205e;
import p060ce.C3210j;
import p060ce.InterfaceC3211k;
import p082de.C4929h;
import p283ne.C5538m;
import p308oi.p;
import p308oi.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0006]^_`a\\B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bH\u0082@¢\u0006\u0004\b \u0010\nJ\u0015\u0010\"\u001a\u00020!*\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020!0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR\u0018\u0010F\u001a\u00060ER\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0013\u0010Q\u001a\u0004\u0018\u00010N8F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0011\u0010T\u001a\u00020A8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020A0\u000b8F¢\u0006\u0006\u001a\u0004\bU\u0010\u000fR\u0011\u0010Y\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020!0\u000b8F¢\u0006\u0006\u001a\u0004\bZ\u0010\u000f¨\u0006b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager;", "", "Landroid/content/Context;", "context", "LNj/C;", "mainDispatcher", "<init>", "(Landroid/content/Context;LNj/C;)V", "Lce/b;", "getCastContext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "", "LN4/m$g;", "getActiveRoutesFlow", "()LQj/g;", "", "id", "", "selectRoute", "(Ljava/lang/String;)V", "", "reason", "unselectRoute", "(I)V", "release", "()V", "retryCount", "", "delayMillis", "createCastContextWithRetry", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCastContext", "Lca/b;", "toMediaRouteState", "(LN4/m$g;)Lca/b;", "deviceType", "", "isSupported", "(I)Z", "LN4/m;", "mediaRouter", "observeConnectedRoute", "(LN4/m;)V", "Landroid/content/Context;", "LNj/C;", "LNj/G;", "coroutineScope", "LNj/G;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "mediaRouterCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "remoteMediaClientCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "LN4/l;", "mediaRouteSelector", "LN4/l;", "LN4/m;", "castContext", "Lce/b;", "LZj/a;", "castContextMutex", "LZj/a;", "LQj/j0;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "connectionState", "LQj/j0;", "selectedRouteState", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "sessionManagerListener", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "transferCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "Lbe/e$c;", "castListener", "Lbe/e$c;", "Lce/e;", "getCurrentCastSession", "()Lce/e;", "currentCastSession", "getSessionState", "()Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "sessionState", "getSessionStateFlow", "sessionStateFlow", "getRouteState", "()Lca/b;", "routeState", "getRouteStateFlow", "routeStateFlow", "Companion", "SessionListener", "TransferCallback", "CastListener", "MediaRouterCallback", "RemoteMediaClientCallback", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastManager {

    @SuppressLint({"StaticFieldLeak"})
    private static CastManager instance;
    private volatile C3202b castContext;
    private final Zj.a castContextMutex;
    private final C3116e.c castListener;
    private final j0<CastSessionState> connectionState;
    private final Context context;
    private final G coroutineScope;
    private final C mainDispatcher;
    private final l mediaRouteSelector;
    private final m mediaRouter;
    private final MediaRouterCallback mediaRouterCallback;
    private final RemoteMediaClientCallback remoteMediaClientCallback;
    private final j0<p056ca.b> selectedRouteState;
    private final SessionListener sessionManagerListener;
    private final TransferCallback transferCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "CastManager";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;", "Lbe/e$c;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V", "", "activeInputState", "", "activeInputStateString", "(I)Ljava/lang/String;", "", "onActiveInputStateChanged", "(I)V", AMSException.ErrorStatusCode, "onApplicationDisconnected", "Lbe/d;", "applicationMetadata", "onApplicationMetadataChanged", "(Lbe/d;)V", "onApplicationStatusChanged", "()V", "onDeviceNameChanged", "standbyState", "onStandbyStateChanged", "onVolumeChanged", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class CastListener extends C3116e.c {
        public CastListener() {
        }

        private final String activeInputStateString(int activeInputState) {
            if (activeInputState != 0) {
                return activeInputState != 1 ? "UNKNOWN" : "YES";
            }
            return "NO";
        }

        @Override // p038be.C3116e.c
        public void onActiveInputStateChanged(int activeInputState) {
            String unused = CastManager.TAG;
            activeInputStateString(activeInputState);
        }

        @Override // p038be.C3116e.c
        public void onApplicationDisconnected(int statusCode) {
            String unused = CastManager.TAG;
            if (statusCode >= -999 && statusCode <= 999) {
                if (statusCode == 0 || statusCode == 7 || statusCode == 14 || statusCode == 15) {
                    return;
                }
                p227ke.d.a(statusCode);
                return;
            }
            if (statusCode >= 2000 && statusCode <= 2049) {
                if (statusCode != 2015) {
                    switch (statusCode) {
                        case 2000:
                        case 2001:
                        case 2002:
                        case 2003:
                        case 2004:
                        case 2005:
                        case 2006:
                        case 2007:
                            break;
                        default:
                            Locale locale = Locale.ROOT;
                            new StringBuilder("Common cast status code ").append(statusCode);
                            break;
                    }
                }
                return;
            }
            if (statusCode >= 2050 && statusCode <= 2059) {
                Locale locale2 = Locale.ROOT;
                new StringBuilder("Cast controller status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2100 && statusCode <= 2109) {
                Locale locale3 = Locale.ROOT;
                new StringBuilder("Media control channel status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2150 && statusCode <= 2169) {
                Locale locale4 = Locale.ROOT;
                new StringBuilder("Cast session status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2200 && statusCode <= 2219) {
                Locale locale5 = Locale.ROOT;
                new StringBuilder("Cast remote display status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2250 && statusCode <= 2299) {
                Locale locale6 = Locale.ROOT;
                new StringBuilder("Cast socket status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2300 && statusCode <= 2309) {
                Locale locale7 = Locale.ROOT;
                new StringBuilder("Cast service status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2310 && statusCode <= 2319) {
                Locale locale8 = Locale.ROOT;
                new StringBuilder("Endpoint switch status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2350 && statusCode <= 2359) {
                Locale locale9 = Locale.ROOT;
                new StringBuilder("Cast multizone device status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2400 && statusCode <= 2419) {
                Locale locale10 = Locale.ROOT;
                new StringBuilder("Cast relay casting status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2450 && statusCode <= 2469) {
                Locale locale11 = Locale.ROOT;
                new StringBuilder("Cast nearby casting status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2420 && statusCode <= 2439) {
                Locale locale12 = Locale.ROOT;
                new StringBuilder("Remote connection status code ").append(statusCode);
                return;
            }
            if (statusCode >= 2470 && statusCode <= 2479) {
                Locale locale13 = Locale.ROOT;
                new StringBuilder("Cast application status code ").append(statusCode);
            } else if (statusCode < 2490 || statusCode > 2499) {
                Locale locale14 = Locale.ROOT;
                new StringBuilder("Unknown cast status code ").append(statusCode);
            } else {
                Locale locale15 = Locale.ROOT;
                new StringBuilder("Cast media loading status code ").append(statusCode);
            }
        }

        @Override // p038be.C3116e.c
        public void onApplicationMetadataChanged(C3115d applicationMetadata) {
            String unused = CastManager.TAG;
            Objects.toString(applicationMetadata);
        }

        @Override // p038be.C3116e.c
        public void onApplicationStatusChanged() {
            String unused = CastManager.TAG;
            C3205e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                C5538m.d("Must be called from the main thread.");
                Q q2 = currentCastSession.f37264i;
                if (q2 == null || !q2.j()) {
                    return;
                }
                q2.i();
            }
        }

        @Override // p038be.C3116e.c
        public void onDeviceNameChanged() {
            String unused = CastManager.TAG;
            C3205e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                currentCastSession.j();
            }
        }

        @Override // p038be.C3116e.c
        public void onStandbyStateChanged(int standbyState) {
            String unused = CastManager.TAG;
            C3205e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                currentCastSession.j();
            }
        }

        @Override // p038be.C3116e.c
        public void onVolumeChanged() {
            String unused = CastManager.TAG;
            C3205e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                currentCastSession.l();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u00020\t8\u0002@\u0002X\u0083.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "instance", "Lcom/apple/android/music/player/mediarouter/cast/CastManager;", "getInstance", "context", "Landroid/content/Context;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final CastManager getInstance(Context context) {
            kotlin.jvm.internal.l.g(context, "context");
            if (CastManager.instance == null) {
                synchronized (kotlin.jvm.internal.G.f62970a.b(CastManager.class)) {
                    try {
                        if (CastManager.instance == null) {
                            Context applicationContext = context.getApplicationContext();
                            kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
                            CastManager.instance = new CastManager(applicationContext, null, 2, null);
                        }
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            CastManager castManager = CastManager.instance;
            if (castManager != null) {
                return castManager;
            }
            kotlin.jvm.internal.l.m("instance");
            throw null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0010J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0014\u0010\u000fJ'\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ!\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "LN4/m$a;", "<init>", "()V", "", "reason", "", "unselectReasonString", "(I)Ljava/lang/String;", "LN4/m;", "router", "LN4/m$g;", "route", "", "onRouteSelected", "(LN4/m;LN4/m$g;)V", "(LN4/m;LN4/m$g;I)V", "selectedRoute", "requestedRoute", "(LN4/m;LN4/m$g;ILN4/m$g;)V", "onRouteUnselected", "onRouteAdded", "onRouteRemoved", "onRouteChanged", "onRouteVolumeChanged", "onRoutePresentationDisplayChanged", "LN4/m$f;", "provider", "onProviderAdded", "(LN4/m;LN4/m$f;)V", "onProviderRemoved", "onProviderChanged", "LN4/q;", "params", "onRouterParamsChanged", "(LN4/m;LN4/q;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MediaRouterCallback extends m.a {
        public static final int $stable = 0;

        private final String unselectReasonString(int reason) {
            if (reason == 1) {
                return "DISCONNECTED";
            }
            if (reason != 2) {
                return reason != 3 ? "UNKNOWN" : "ROUTE_CHANGED";
            }
            return "STOPPED";
        }

        @Override // N4.m.a
        public void onProviderAdded(m router, m.f provider) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(provider, "provider");
            String unused = CastManager.TAG;
            provider.toString();
        }

        @Override // N4.m.a
        public void onProviderChanged(m router, m.f provider) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(provider, "provider");
            String unused = CastManager.TAG;
            provider.toString();
        }

        @Override // N4.m.a
        public void onProviderRemoved(m router, m.f provider) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(provider, "provider");
            String unused = CastManager.TAG;
            provider.toString();
        }

        @Override // N4.m.a
        public void onRouteAdded(m router, m.g route) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // N4.m.a
        public void onRouteChanged(m router, m.g route) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // N4.m.a
        public void onRoutePresentationDisplayChanged(m router, m.g route) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // N4.m.a
        public void onRouteRemoved(m router, m.g route) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // N4.m.a
        @InterfaceC2824d
        public void onRouteSelected(m router, m.g route) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // N4.m.a
        @InterfaceC2824d
        public void onRouteUnselected(m router, m.g route) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // N4.m.a
        public void onRouteVolumeChanged(m router, m.g route) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // N4.m.a
        @SuppressLint({"RestrictedApi"})
        public void onRouterParamsChanged(m router, q params) {
            kotlin.jvm.internal.l.g(router, "router");
            String unused = CastManager.TAG;
            Objects.toString(params);
        }

        @Override // N4.m.a
        public void onRouteSelected(m router, m.g route, int reason) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            unselectReasonString(reason);
            route.toString();
        }

        @Override // N4.m.a
        public void onRouteUnselected(m router, m.g route, int reason) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(route, "route");
            String unused = CastManager.TAG;
            unselectReasonString(reason);
            route.toString();
        }

        @Override // N4.m.a
        public void onRouteSelected(m router, m.g selectedRoute, int reason, m.g requestedRoute) {
            kotlin.jvm.internal.l.g(router, "router");
            kotlin.jvm.internal.l.g(selectedRoute, "selectedRoute");
            kotlin.jvm.internal.l.g(requestedRoute, "requestedRoute");
            String unused = CastManager.TAG;
            unselectReasonString(reason);
            selectedRoute.toString();
            requestedRoute.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "Lde/h$a;", "<init>", "()V", "", "onAdBreakStatusUpdated", "Lcom/google/android/gms/cast/MediaError;", "mediaError", "onMediaError", "(Lcom/google/android/gms/cast/MediaError;)V", "onMetadataUpdated", "onPreloadStatusUpdated", "onQueueStatusUpdated", "onSendingRemoteMediaRequest", "onStatusUpdated", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RemoteMediaClientCallback extends C4929h.a {
        public static final int $stable = 0;

        @Override // p082de.C4929h.a
        public void onAdBreakStatusUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // p082de.C4929h.a
        public void onMediaError(MediaError mediaError) {
            kotlin.jvm.internal.l.g(mediaError, "mediaError");
            String unused = CastManager.TAG;
        }

        @Override // p082de.C4929h.a
        public void onMetadataUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // p082de.C4929h.a
        public void onPreloadStatusUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // p082de.C4929h.a
        public void onQueueStatusUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // p082de.C4929h.a
        public void onSendingRemoteMediaRequest() {
            String unused = CastManager.TAG;
        }

        @Override // p082de.C4929h.a
        public void onStatusUpdated() {
            String unused = CastManager.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "Lce/k;", "Lce/e;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V", "", "reason", "", "reasonString", "(Ljava/lang/Integer;)Ljava/lang/String;", "session", "error", "", "onSessionEnded", "(Lce/e;I)V", "onSessionEnding", "(Lce/e;)V", "onSessionResumeFailed", "", "wasSuspended", "onSessionResumed", "(Lce/e;Z)V", "sesionId", "onSessionResuming", "(Lce/e;Ljava/lang/String;)V", "onSessionStartFailed", "sessionId", "onSessionStarted", "onSessionStarting", "onSessionSuspended", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class SessionListener implements InterfaceC3211k<C3205e> {
        public SessionListener() {
        }

        private final String reasonString(Integer reason) {
            if (reason != null && reason.intValue() == 0) {
                return "UNKNOWN_REASON";
            }
            if (reason != null && reason.intValue() == 1) {
                return "CAST_INTERNAL_ERROR";
            }
            if (reason != null && reason.intValue() == 2) {
                return "CASTING_STOPPED";
            }
            if (reason != null && reason.intValue() == 3) {
                return "RECEIVER_APP_NOT_RUNNING";
            }
            if (reason != null && reason.intValue() == 4) {
                return "SESSION_START_FAILED";
            }
            if (reason != null && reason.intValue() == 5) {
                return "SESSION_RESUME_FAILED";
            }
            if (reason != null && reason.intValue() == 6) {
                return "CAST_SOCKET_ERROR";
            }
            if (reason != null && reason.intValue() == 7) {
                return "CAST_TIMEOUT";
            }
            if (reason != null && reason.intValue() == 8) {
                return "NETWORK_ERROR";
            }
            if (reason != null && reason.intValue() == 9) {
                return "CASTING_ROUTE_CHANGED";
            }
            if (reason != null && reason.intValue() == 10) {
                return "APPLICATION_LAUNCH_ERROR";
            }
            if (reason != null && reason.intValue() == 11) {
                return "CAST_CANCELLED";
            }
            return null;
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionEnded(C3205e session, int error) {
            kotlin.jvm.internal.l.g(session, "session");
            C3202b c3202b = CastManager.this.castContext;
            if (reasonString(c3202b != null ? Integer.valueOf(c3202b.a(error)) : null) == null) {
                String.valueOf(error);
            }
            String unused = CastManager.TAG;
            session.m(CastManager.this.castListener);
            C4929h c4929hK = session.k();
            if (c4929hK != null) {
                RemoteMediaClientCallback remoteMediaClientCallback = CastManager.this.remoteMediaClientCallback;
                C5538m.d("Must be called from the main thread.");
                if (remoteMediaClientCallback != null) {
                    c4929hK.f56840j.remove(remoteMediaClientCallback);
                }
            }
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionEnding(C3205e session) {
            kotlin.jvm.internal.l.g(session, "session");
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(new CastSessionState.Disconnecting(session));
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionResumeFailed(C3205e session, int error) {
            kotlin.jvm.internal.l.g(session, "session");
            C3202b c3202b = CastManager.this.castContext;
            if (reasonString(c3202b != null ? Integer.valueOf(c3202b.a(error)) : null) == null) {
                String.valueOf(error);
            }
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionResumed(C3205e session, boolean wasSuspended) {
            kotlin.jvm.internal.l.g(session, "session");
            String unused = CastManager.TAG;
            C4929h c4929hK = session.k();
            if (c4929hK != null) {
                c4929hK.t(CastManager.this.remoteMediaClientCallback);
            }
            CastManager.this.connectionState.setValue(new CastSessionState.Connected(session));
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionResuming(C3205e session, String sesionId) {
            kotlin.jvm.internal.l.g(session, "session");
            kotlin.jvm.internal.l.g(sesionId, "sesionId");
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(new CastSessionState.Connecting(session));
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionStartFailed(C3205e session, int error) {
            kotlin.jvm.internal.l.g(session, "session");
            C3202b c3202b = CastManager.this.castContext;
            if (reasonString(c3202b != null ? Integer.valueOf(c3202b.a(error)) : null) == null) {
                String.valueOf(error);
            }
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionStarted(C3205e session, String sessionId) {
            kotlin.jvm.internal.l.g(session, "session");
            kotlin.jvm.internal.l.g(sessionId, "sessionId");
            String unused = CastManager.TAG;
            C3116e.c cVar = CastManager.this.castListener;
            C5538m.d("Must be called from the main thread.");
            if (cVar != null) {
                session.f37259d.add(cVar);
            }
            C4929h c4929hK = session.k();
            if (c4929hK != null) {
                c4929hK.t(CastManager.this.remoteMediaClientCallback);
            }
            CastManager.this.connectionState.setValue(new CastSessionState.Connected(session));
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionStarting(C3205e session) {
            kotlin.jvm.internal.l.g(session, "session");
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(new CastSessionState.Connecting(session));
        }

        @Override // p060ce.InterfaceC3211k
        public void onSessionSuspended(C3205e session, int reason) {
            kotlin.jvm.internal.l.g(session, "session");
            String unused = CastManager.TAG;
            reasonString(Integer.valueOf(reason));
            C4929h c4929hK = session.k();
            if (c4929hK != null) {
                RemoteMediaClientCallback remoteMediaClientCallback = CastManager.this.remoteMediaClientCallback;
                C5538m.d("Must be called from the main thread.");
                if (remoteMediaClientCallback != null) {
                    c4929hK.f56840j.remove(remoteMediaClientCallback);
                }
            }
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "Lce/m;", "<init>", "()V", "", "transferFailedReason", "", "failedString", "(I)Ljava/lang/String;", "transferType", "typeString", "", "onTransferFailed", "(II)V", "Lbe/q;", "sessionState", "onTransferred", "(ILbe/q;)V", "onTransferring", "(I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TransferCallback extends AbstractC3213m {
        public static final int $stable = 0;

        private final String failedString(int transferFailedReason) {
            if (transferFailedReason != 100) {
                return transferFailedReason != 101 ? "UNKNOWN" : "TIMEOUT";
            }
            return "STORE_SESSION_STATE";
        }

        private final String typeString(int transferType) {
            return transferType == 1 ? "REMOTE_TO_LOCAL" : "UNKNOWN";
        }

        @Override // p060ce.AbstractC3213m
        public void onTransferFailed(int transferType, int transferFailedReason) {
            String unused = CastManager.TAG;
            typeString(transferType);
            failedString(transferFailedReason);
        }

        @Override // p060ce.AbstractC3213m
        public void onTransferred(int transferType, C3128q sessionState) {
            kotlin.jvm.internal.l.g(sessionState, "sessionState");
            String unused = CastManager.TAG;
            typeString(transferType);
        }

        @Override // p060ce.AbstractC3213m
        public void onTransferring(int transferType) {
            String unused = CastManager.TAG;
            typeString(transferType);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lce/b;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2", f = "CastManager.kt", l = {BR.isAddMusicMode, BR.isAddMusicMode}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p<InterfaceC1833h<? super C3202b>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = CastManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super C3202b> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r1.emit(r5, r4) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r5)
                goto L41
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                java.lang.Object r1 = r4.L$0
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r5)
                goto L35
            L20:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                r1 = r5
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                com.apple.android.music.player.mediarouter.cast.CastManager r5 = com.apple.android.music.player.mediarouter.cast.CastManager.this
                r4.L$0 = r1
                r4.label = r3
                java.lang.Object r5 = com.apple.android.music.player.mediarouter.cast.CastManager.access$createCastContext(r5, r4)
                if (r5 != r0) goto L35
                goto L40
            L35:
                r3 = 0
                r4.L$0 = r3
                r4.label = r2
                java.lang.Object r4 = r1.emit(r5, r4)
                if (r4 != r0) goto L41
            L40:
                return r0
            L41:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"LQj/h;", "Lce/b;", "", "cause", "", "attempt", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3", f = "CastManager.kt", l = {BR.isButtonEnabled}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends p150gi.i implements r<InterfaceC1833h<? super C3202b>, Throwable, Long, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ int $retryCount;
        /* synthetic */ long J$0;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(long j10, int i10, Continuation<? super AnonymousClass3> continuation) {
            super(4, continuation);
            this.$delayMillis = j10;
            this.$retryCount = i10;
        }

        public final Object invoke(InterfaceC1833h<? super C3202b> interfaceC1833h, Throwable th2, long j10, Continuation<? super Boolean> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$delayMillis, this.$retryCount, continuation);
            anonymousClass3.L$0 = th2;
            anonymousClass3.J$0 = j10;
            return anonymousClass3.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            long j10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                long j11 = this.J$0;
                String unused = CastManager.TAG;
                long j12 = this.$delayMillis;
                this.J$0 = j11;
                this.label = 1;
                if (S.b(j12, this) == aVar) {
                    return aVar;
                }
                j10 = j11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.J$0;
                p020ai.r.b(obj);
            }
            return Boolean.valueOf(j10 < ((long) this.$retryCount));
        }

        @Override // p308oi.r
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1833h<? super C3202b> interfaceC1833h, Throwable th2, Long l, Continuation<? super Boolean> continuation) {
            return invoke(interfaceC1833h, th2, l.longValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LQj/h;", "Lce/b;", "", "cause", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4", f = "CastManager.kt", l = {BR.isDarkBackground}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends p150gi.i implements p308oi.q<InterfaceC1833h<? super C3202b>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super C3202b> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = interfaceC1833h;
            anonymousClass4.L$1 = th2;
            return anonymousClass4.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.L$0;
                Throwable th2 = (Throwable) this.L$1;
                String unused = CastManager.TAG;
                FirebaseCrashlytics.getInstance().recordException(new Exception("Error creating cast context", th2));
                this.L$0 = null;
                this.label = 1;
                if (interfaceC1833h.emit(null, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LPj/t;", "", "LN4/m$g;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1", f = "CastManager.kt", l = {BR.heroOverlayDesc, BR.hiddenOnSocialProfile}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p<t<? super List<? extends m.g>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List<m.g> invokeSuspend$getRoutes(CastManager castManager) {
            castManager.mediaRouter.getClass();
            ArrayList arrayListF = m.f();
            kotlin.jvm.internal.l.f(arrayListF, "getRoutes(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListF) {
                m.g gVar = (m.g) obj;
                gVar.getClass();
                m.b();
                m.g gVar2 = m.c().w;
                if (gVar2 == null) {
                    throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                }
                if (gVar2 != gVar && gVar.f12857g && gVar.h(castManager.mediaRouteSelector) && castManager.isSupported(gVar.f12863n)) {
                    arrayList.add(obj);
                }
            }
            return v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$invokeSuspend$getRoutes$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t9, T t10) {
                    return o.g(((m.g) t9).f12854d, ((m.g) t10).f12854d);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(CastManager castManager, CastManager$getActiveRoutesFlow$1$callback$1 castManager$getActiveRoutesFlow$1$callback$1) {
            castManager.mediaRouter.j(castManager$getActiveRoutesFlow$1$callback$1);
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CastManager.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p308oi.p
        public final Object invoke(t<? super List<? extends m.g>> tVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
        
            if (Pj.r.a(r3, r4, r6) == r0) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L6a
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                java.lang.Object r1 = r6.L$1
                com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1 r1 = (com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1) r1
                java.lang.Object r3 = r6.L$0
                Pj.t r3 = (Pj.t) r3
                p020ai.r.b(r7)
                goto L55
            L24:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Pj.t r7 = (Pj.t) r7
                com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1
                com.apple.android.music.player.mediarouter.cast.CastManager r4 = com.apple.android.music.player.mediarouter.cast.CastManager.this
                r1.<init>()
                com.apple.android.music.player.mediarouter.cast.CastManager r4 = com.apple.android.music.player.mediarouter.cast.CastManager.this
                N4.m r4 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouter$p(r4)
                com.apple.android.music.player.mediarouter.cast.CastManager r5 = com.apple.android.music.player.mediarouter.cast.CastManager.this
                N4.l r5 = com.apple.android.music.player.mediarouter.cast.CastManager.access$getMediaRouteSelector$p(r5)
                r4.a(r5, r1, r3)
                com.apple.android.music.player.mediarouter.cast.CastManager r4 = com.apple.android.music.player.mediarouter.cast.CastManager.this
                java.util.List r4 = invokeSuspend$getRoutes(r4)
                r6.L$0 = r7
                r6.L$1 = r1
                r6.label = r3
                java.lang.Object r3 = r7.I(r4, r6)
                if (r3 != r0) goto L54
                goto L69
            L54:
                r3 = r7
            L55:
                com.apple.android.music.player.mediarouter.cast.CastManager r7 = com.apple.android.music.player.mediarouter.cast.CastManager.this
                com.apple.android.music.player.mediarouter.cast.b r4 = new com.apple.android.music.player.mediarouter.cast.b
                r4.<init>()
                r7 = 0
                r6.L$0 = r7
                r6.L$1 = r7
                r6.label = r2
                java.lang.Object r6 = Pj.r.a(r3, r4, r6)
                if (r6 != r0) goto L6a
            L69:
                return r0
            L6a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.mediarouter.cast.CastManager.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$getCastContext$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager", f = "CastManager.kt", l = {549, 121}, m = "getCastContext")
    public static final class C39471 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C39471(Continuation<? super C39471> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CastManager.this.getCastContext(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lca/b;", "it", "", "<anonymous>", "(Lca/b;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2", f = "CastManager.kt", l = {}, m = "invokeSuspend")
    public static final class C39482 extends p150gi.i implements p<p056ca.b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C39482(Continuation<? super C39482> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C39482 c39482 = CastManager.this.new C39482(continuation);
            c39482.L$0 = obj;
            return c39482;
        }

        @Override // p308oi.p
        public final Object invoke(p056ca.b bVar, Continuation<? super Unit> continuation) {
            return ((C39482) create(bVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            CastManager.this.selectedRouteState.setValue((p056ca.b) this.L$0);
            return Unit.f62964a;
        }
    }

    private CastManager(Context context, C c10) {
        l lVar;
        this.context = context;
        this.mainDispatcher = c10;
        this.coroutineScope = H.a(ei.e.a.C0675a.c(Gj.p.c(), c10));
        MediaRouterCallback mediaRouterCallback = new MediaRouterCallback();
        this.mediaRouterCallback = mediaRouterCallback;
        this.remoteMediaClientCallback = new RemoteMediaClientCallback();
        List<String> listL = Bd.c.l("android.media.intent.category.REMOTE_PLAYBACK");
        ArrayList<String> arrayList = null;
        if (!listL.isEmpty()) {
            for (String str : listL) {
                if (str == null) {
                    throw new IllegalArgumentException("category must not be null");
                }
                arrayList = arrayList == null ? new ArrayList<>() : arrayList;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList == null) {
            lVar = l.f12822c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            lVar = new l(bundle, arrayList);
        }
        kotlin.jvm.internal.l.f(lVar, "build(...)");
        this.mediaRouteSelector = lVar;
        m mVarD = m.d(context);
        mVarD.a(lVar, mediaRouterCallback, 4);
        observeConnectedRoute(mVarD);
        this.mediaRouter = mVarD;
        this.castContextMutex = Zj.d.a();
        this.connectionState = z0.a(CastSessionState.Disconnected.INSTANCE);
        this.selectedRouteState = z0.a(toMediaRouteState(m.g()));
        this.sessionManagerListener = new SessionListener();
        this.transferCallback = new TransferCallback();
        this.castListener = new CastListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createCastContext(Continuation<? super C3202b> continuation) throws Throwable {
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        final ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        try {
            F fD = C3202b.d(this.context, scheduledExecutorServiceNewSingleThreadScheduledExecutor);
            final p308oi.l<C3202b, Unit> lVar = new p308oi.l<C3202b, Unit>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$1
                @Override // p308oi.l
                public /* bridge */ /* synthetic */ Unit invoke(C3202b c3202b) {
                    invoke2(c3202b);
                    return Unit.f62964a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(C3202b c3202b) {
                    String unused = CastManager.TAG;
                    c3202b.c().a(this.this$0.sessionManagerListener, C3205e.class);
                    CastManager.TransferCallback transferCallback = this.this$0.transferCallback;
                    C5538m.d("Must be called from the main thread.");
                    C5538m.h(transferCallback);
                    Z z10 = c3202b.f37231h;
                    C4377d0 c4377d0 = z10.f53041i;
                    if (c4377d0 != null) {
                        c4377d0.a(transferCallback);
                        X x10 = new X(c4377d0);
                        z10.f53038f.getClass();
                        m.b();
                        m.c().f12722f = x10;
                    }
                    if (c1709l.isActive()) {
                        c1709l.E(c3202b, new p308oi.q<Throwable, C3202b, p108ei.e, Unit>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$1.1
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable th2, C3202b c3202b2, p108ei.e eVar) {
                                kotlin.jvm.internal.l.g(th2, "<unused var>");
                                kotlin.jvm.internal.l.g(eVar, "<unused var>");
                            }

                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2, C3202b c3202b2, p108ei.e eVar) {
                                invoke2(th2, c3202b2, eVar);
                                return Unit.f62964a;
                            }
                        });
                    }
                }
            };
            Ve.g gVar = new Ve.g(lVar) { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$sam$com_google_android_gms_tasks_OnSuccessListener$0
                private final /* synthetic */ p308oi.l function;

                {
                    kotlin.jvm.internal.l.g(lVar, "function");
                    this.function = lVar;
                }

                @Override // Ve.g
                public final /* synthetic */ void onSuccess(Object obj) {
                    this.function.invoke(obj);
                }
            };
            E e10 = Ve.m.f24188a;
            fD.g(e10, gVar);
            fD.a(e10, new InterfaceC2601d() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$2
                @Override // Ve.InterfaceC2601d
                public final void onCanceled() {
                    String unused = CastManager.TAG;
                    if (c1709l.isActive()) {
                        c1709l.resumeWith(p020ai.r.a(new IllegalStateException("Canceled")));
                    }
                }
            });
            fD.d(new InterfaceC2603f() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$3
                @Override // Ve.InterfaceC2603f
                public final void onFailure(Exception e11) {
                    kotlin.jvm.internal.l.g(e11, "e");
                    String unused = CastManager.TAG;
                    if (c1709l.isActive()) {
                        c1709l.resumeWith(p020ai.r.a(e11));
                    }
                }
            });
            c1709l.u(new p308oi.l<Throwable, Unit>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$4
                @Override // p308oi.l
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    invoke2(th2);
                    return Unit.f62964a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
                }
            });
        } catch (IllegalStateException e11) {
            String unused = TAG;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
            if (c1709l.isActive()) {
                c1709l.resumeWith(p020ai.r.a(e11));
            }
        }
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createCastContextWithRetry(int i10, long j10, Continuation<? super C3202b> continuation) {
        return Q0.x(new C1850z(new Qj.C(new m0(new AnonymousClass2(null)), new AnonymousClass3(j10, i10, null)), new AnonymousClass4(null)), continuation);
    }

    public static /* synthetic */ Object createCastContextWithRetry$default(CastManager castManager, int i10, long j10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 3;
        }
        if ((i11 & 2) != 0) {
            j10 = 1000;
        }
        return castManager.createCastContextWithRetry(i10, j10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSupported(int deviceType) {
        return true;
    }

    private final void observeConnectedRoute(final m mediaRouter) {
        final E7.l lVar = new E7.l(new Qj.r(Q0.h(new CastManager$observeConnectedRoute$routeChangedFlow$1(mediaRouter, this, null)), null));
        Q0.B(new C1824b0(new InterfaceC1832g<p056ca.b>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1

            /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: MusicApp */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements InterfaceC1833h {
                final /* synthetic */ m $mediaRouter$inlined;
                final /* synthetic */ InterfaceC1833h $this_unsafeFlow;
                final /* synthetic */ CastManager this$0;

                /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1$2", f = "CastManager.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends p150gi.c {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC1833h interfaceC1833h, CastManager castManager, m mVar) {
                    this.$this_unsafeFlow = interfaceC1833h;
                    this.this$0 = castManager;
                    this.$mediaRouter$inlined = mVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i10 = anonymousClass1.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i10 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = anonymousClass1.label;
                    if (i11 == 0) {
                        p020ai.r.b(obj2);
                        InterfaceC1833h interfaceC1833h = this.$this_unsafeFlow;
                        CastManager castManager = this.this$0;
                        this.$mediaRouter$inlined.getClass();
                        p056ca.b mediaRouteState = castManager.toMediaRouteState(m.g());
                        anonymousClass1.label = 1;
                        if (interfaceC1833h.emit(mediaRouteState, anonymousClass1) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            @Override // Qj.InterfaceC1832g
            public Object collect(InterfaceC1833h<? super p056ca.b> interfaceC1833h, Continuation continuation) {
                Object objCollect = lVar.collect(new AnonymousClass2(interfaceC1833h, this, mediaRouter), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }, new C39482(null)), this.coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p056ca.b toMediaRouteState(m.g gVar) {
        if (gVar == null) {
            return ca.b.c.f36643a;
        }
        m.b();
        m.g gVar2 = m.c().w;
        if (gVar2 == null) {
            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
        }
        if (gVar2 != gVar) {
            m.b();
            if (m.c().f12738x != gVar) {
                int i10 = gVar.f12859i;
                if (i10 != 1) {
                    return i10 != 2 ? ca.b.c.f36643a : new ca.b.a(gVar);
                }
                return new p056ca.b.C0447b(gVar);
            }
        }
        return ca.b.c.f36643a;
    }

    public static /* synthetic */ void unselectRoute$default(CastManager castManager, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        castManager.unselectRoute(i10);
    }

    public final InterfaceC1832g<List<m.g>> getActiveRoutesFlow() {
        return Q0.z(Q0.h(new AnonymousClass1(null)), this.mainDispatcher);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:33:0x0085, B:35:0x0089, B:37:0x0093, B:39:0x009b, B:43:0x00a7), top: B:49:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:33:0x0085, B:35:0x0089, B:37:0x0093, B:39:0x009b, B:43:0x00a7), top: B:49:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getCastContext(Continuation<? super C3202b> continuation) throws Throwable {
        C39471 c39471;
        CastManager castManager;
        Zj.a aVar;
        Zj.a aVar2;
        Throwable th2;
        CastManager castManager2;
        CastManager castManager3;
        C3202b c3202b;
        C3205e c3205eC;
        if (continuation instanceof C39471) {
            c39471 = (C39471) continuation;
            int i10 = c39471.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c39471.label = i10 - Integer.MIN_VALUE;
            } else {
                c39471 = new C39471(continuation);
            }
        } else {
            c39471 = new C39471(continuation);
        }
        C39471 c39472 = c39471;
        Object objCreateCastContextWithRetry$default = c39472.result;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c39472.label;
        try {
            if (i11 == 0) {
                p020ai.r.b(objCreateCastContextWithRetry$default);
                if (this.castContext == null) {
                    Zj.a aVar4 = this.castContextMutex;
                    c39472.L$0 = this;
                    c39472.L$1 = aVar4;
                    c39472.label = 1;
                    if (aVar4.a(c39472) != aVar3) {
                        castManager = this;
                        aVar = aVar4;
                    }
                    return aVar3;
                }
                return this.castContext;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                castManager3 = (CastManager) c39472.L$2;
                aVar2 = (Zj.a) c39472.L$1;
                castManager2 = (CastManager) c39472.L$0;
                try {
                    p020ai.r.b(objCreateCastContextWithRetry$default);
                    c3202b = (C3202b) objCreateCastContextWithRetry$default;
                    if (c3202b != null) {
                        c3205eC = c3202b.c().c();
                        if (c3205eC != null) {
                            castManager2.sessionManagerListener.onSessionResumed(c3205eC, false);
                        }
                    } else {
                        c3202b = null;
                    }
                    castManager3.castContext = c3202b;
                    this = castManager2;
                    Unit unit = Unit.f62964a;
                    aVar2.b(null);
                    return this.castContext;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar2.b(null);
                    throw th2;
                }
            }
            aVar = (Zj.a) c39472.L$1;
            castManager = (CastManager) c39472.L$0;
            p020ai.r.b(objCreateCastContextWithRetry$default);
            if (castManager.castContext == null) {
                c39472.L$0 = castManager;
                c39472.L$1 = aVar;
                c39472.L$2 = castManager;
                c39472.label = 2;
                objCreateCastContextWithRetry$default = createCastContextWithRetry$default(castManager, 0, 0L, c39472, 3, null);
                if (objCreateCastContextWithRetry$default != aVar3) {
                    castManager2 = castManager;
                    aVar2 = aVar;
                    castManager3 = castManager2;
                    c3202b = (C3202b) objCreateCastContextWithRetry$default;
                    if (c3202b != null) {
                        c3205eC = c3202b.c().c();
                        if (c3205eC != null) {
                            castManager2.sessionManagerListener.onSessionResumed(c3205eC, false);
                        }
                    } else {
                        c3202b = null;
                    }
                    castManager3.castContext = c3202b;
                    this = castManager2;
                }
                return aVar3;
            }
            CastManager castManager4 = castManager;
            aVar2 = aVar;
            this = castManager4;
            Unit unit2 = Unit.f62964a;
            aVar2.b(null);
            return this.castContext;
        } catch (Throwable th4) {
            aVar2 = aVar;
            th2 = th4;
            aVar2.b(null);
            throw th2;
        }
    }

    public final C3205e getCurrentCastSession() {
        C3210j c3210jC;
        C3202b c3202b = this.castContext;
        if (c3202b == null || (c3210jC = c3202b.c()) == null) {
            return null;
        }
        return c3210jC.c();
    }

    public final p056ca.b getRouteState() {
        return this.selectedRouteState.getValue();
    }

    public final InterfaceC1832g<p056ca.b> getRouteStateFlow() {
        return Q0.f(this.selectedRouteState);
    }

    public final CastSessionState getSessionState() {
        return this.connectionState.getValue();
    }

    public final InterfaceC1832g<CastSessionState> getSessionStateFlow() {
        return Q0.f(this.connectionState);
    }

    public final void release() {
        C3210j c3210jC;
        C3202b c3202b = this.castContext;
        if (c3202b != null && (c3210jC = c3202b.c()) != null) {
            c3210jC.e(this.sessionManagerListener, C3205e.class);
        }
        C3202b c3202b2 = this.castContext;
        if (c3202b2 != null) {
            c3202b2.f(this.transferCallback);
        }
        unselectRoute$default(this, 0, 1, null);
        this.mediaRouter.j(this.mediaRouterCallback);
        this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        H.d(this.coroutineScope, null);
    }

    public final void selectRoute(String id2) {
        Object next;
        kotlin.jvm.internal.l.g(id2, "id");
        this.mediaRouter.getClass();
        ArrayList arrayListF = m.f();
        kotlin.jvm.internal.l.f(arrayListF, "getRoutes(...)");
        Iterator it = arrayListF.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.l.c(((m.g) next).f12853c, id2));
        m.g gVar = (m.g) next;
        if (gVar != null) {
            this.mediaRouter.getClass();
            gVar.l(true);
        }
    }

    public final void unselectRoute() {
        unselectRoute$default(this, 0, 1, null);
    }

    public final void unselectRoute(int reason) {
        this.mediaRouter.getClass();
        m.m(reason);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CastManager(Context context, C c10, int i10, C5263g c5263g) {
        if ((i10 & 2) != 0) {
            Xj.c cVar = Y.f13596a;
            c10 = Uj.q.f22955a.z0();
        }
        this(context, c10);
    }
}
