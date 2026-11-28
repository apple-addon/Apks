package com.apple.android.music.player.mediarouter.cast;

import ai.C8541r;
import ai.InterfaceC8527d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import be.C10007q;
import be.C9969Q;
import be.C9984d;
import be.C9986e;
import bi.C10083v;
import ca.AbstractC10166b;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.internal.cast.BinderC16690Z;
import com.google.android.gms.internal.cast.C16674X;
import com.google.android.gms.internal.cast.C16726d0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import de.C18127h;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import ke.C19923d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p035Bd.C0354c;
import p095E7.C1015l;
import p149Gj.C1725p;
import p190Ij.C2430b;
import p278N4.C3831l;
import p278N4.C3832m;
import p278N4.C3836q;
import p292Nj.AbstractC4044C;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p334Pj.InterfaceC4694t;
import p355Qj.C4826C;
import p355Qj.C4855b0;
import p355Qj.C4877m0;
import p355Qj.C4886r;
import p355Qj.C4902z;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p436Uj.C6890q;
import p452Ve.C7190F;
import p452Ve.C7203m;
import p452Ve.ExecutorC7189E;
import p452Ve.InterfaceC7194d;
import p452Ve.InterfaceC7196f;
import p452Ve.InterfaceC7197g;
import p496Xj.C7858c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p582ce.AbstractC10320m;
import p582ce.C10309b;
import p582ce.C10312e;
import p582ce.C10317j;
import p582ce.InterfaceC10318k;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0006]^_`a\\B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bH\u0082@¢\u0006\u0004\b \u0010\nJ\u0015\u0010\"\u001a\u00020!*\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020!0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR\u0018\u0010F\u001a\u00060ER\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0013\u0010Q\u001a\u0004\u0018\u00010N8F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0011\u0010T\u001a\u00020A8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020A0\u000b8F¢\u0006\u0006\u001a\u0004\bU\u0010\u000fR\u0011\u0010Y\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020!0\u000b8F¢\u0006\u0006\u001a\u0004\bZ\u0010\u000f¨\u0006b"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager;", "", "Landroid/content/Context;", "context", "LNj/C;", "mainDispatcher", "<init>", "(Landroid/content/Context;LNj/C;)V", "Lce/b;", "getCastContext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "", "LN4/m$g;", "getActiveRoutesFlow", "()LQj/g;", "", "id", "", "selectRoute", "(Ljava/lang/String;)V", "", "reason", "unselectRoute", "(I)V", "release", "()V", "retryCount", "", "delayMillis", "createCastContextWithRetry", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCastContext", "Lca/b;", "toMediaRouteState", "(LN4/m$g;)Lca/b;", "deviceType", "", "isSupported", "(I)Z", "LN4/m;", "mediaRouter", "observeConnectedRoute", "(LN4/m;)V", "Landroid/content/Context;", "LNj/C;", "LNj/G;", "coroutineScope", "LNj/G;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "mediaRouterCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "remoteMediaClientCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "LN4/l;", "mediaRouteSelector", "LN4/l;", "LN4/m;", "castContext", "Lce/b;", "LZj/a;", "castContextMutex", "LZj/a;", "LQj/j0;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "connectionState", "LQj/j0;", "selectedRouteState", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "sessionManagerListener", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "transferCallback", "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "Lbe/e$c;", "castListener", "Lbe/e$c;", "Lce/e;", "getCurrentCastSession", "()Lce/e;", "currentCastSession", "getSessionState", "()Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "sessionState", "getSessionStateFlow", "sessionStateFlow", "getRouteState", "()Lca/b;", "routeState", "getRouteStateFlow", "routeStateFlow", "Companion", "SessionListener", "TransferCallback", "CastListener", "MediaRouterCallback", "RemoteMediaClientCallback", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CastManager {

    @SuppressLint({"StaticFieldLeak"})
    private static CastManager instance;
    private volatile C10309b castContext;
    private final InterfaceC8346a castContextMutex;
    private final C9986e.c castListener;
    private final InterfaceC4871j0<CastSessionState> connectionState;
    private final Context context;
    private final InterfaceC4052G coroutineScope;
    private final AbstractC4044C mainDispatcher;
    private final C3831l mediaRouteSelector;
    private final C3832m mediaRouter;
    private final MediaRouterCallback mediaRouterCallback;
    private final RemoteMediaClientCallback remoteMediaClientCallback;
    private final InterfaceC4871j0<AbstractC10166b> selectedRouteState;
    private final SessionListener sessionManagerListener;
    private final TransferCallback transferCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "CastManager";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;", "Lbe/e$c;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V", "", "activeInputState", "", "activeInputStateString", "(I)Ljava/lang/String;", "", "onActiveInputStateChanged", "(I)V", AMSException.ErrorStatusCode, "onApplicationDisconnected", "Lbe/d;", "applicationMetadata", "onApplicationMetadataChanged", "(Lbe/d;)V", "onApplicationStatusChanged", "()V", "onDeviceNameChanged", "standbyState", "onStandbyStateChanged", "onVolumeChanged", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class CastListener extends C9986e.c {
        public CastListener() {
        }

        private final String activeInputStateString(int activeInputState) {
            if (activeInputState != 0) {
                return activeInputState != 1 ? "UNKNOWN" : "YES";
            }
            return "NO";
        }

        @Override // be.C9986e.c
        public void onActiveInputStateChanged(int activeInputState) {
            String unused = CastManager.TAG;
            activeInputStateString(activeInputState);
        }

        @Override // be.C9986e.c
        public void onApplicationDisconnected(int statusCode) {
            String unused = CastManager.TAG;
            if (statusCode >= -999 && statusCode <= 999) {
                if (statusCode == 0 || statusCode == 7 || statusCode == 14 || statusCode == 15) {
                    return;
                }
                C19923d.m26400a(statusCode);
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

        @Override // be.C9986e.c
        public void onApplicationMetadataChanged(C9984d applicationMetadata) {
            String unused = CastManager.TAG;
            Objects.toString(applicationMetadata);
        }

        @Override // be.C9986e.c
        public void onApplicationStatusChanged() {
            String unused = CastManager.TAG;
            C10312e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                C20856m.m27423d("Must be called from the main thread.");
                C9969Q c9969q = currentCastSession.f37845i;
                if (c9969q == null || !c9969q.m14223j()) {
                    return;
                }
                c9969q.m14222i();
            }
        }

        @Override // be.C9986e.c
        public void onDeviceNameChanged() {
            String unused = CastManager.TAG;
            C10312e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                currentCastSession.m14792j();
            }
        }

        @Override // be.C9986e.c
        public void onStandbyStateChanged(int standbyState) {
            String unused = CastManager.TAG;
            C10312e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                currentCastSession.m14792j();
            }
        }

        @Override // be.C9986e.c
        public void onVolumeChanged() {
            String unused = CastManager.TAG;
            C10312e currentCastSession = CastManager.this.getCurrentCastSession();
            if (currentCastSession != null) {
                currentCastSession.m14794l();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u00020\t8\u0002@\u0002X\u0083.¢\u0006\u0002\n\u0000¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "instance", "Lcom/apple/android/music/player/mediarouter/cast/CastManager;", "getInstance", "context", "Landroid/content/Context;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CastManager getInstance(Context context) {
            C19981l.m26525g(context, "context");
            if (CastManager.instance == null) {
                synchronized (C19965G.f64588a.mo26494b(CastManager.class)) {
                    try {
                        if (CastManager.instance == null) {
                            Context applicationContext = context.getApplicationContext();
                            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                            CastManager.instance = new CastManager(applicationContext, null, 2, null);
                        }
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            CastManager castManager = CastManager.instance;
            if (castManager != null) {
                return castManager;
            }
            C19981l.m26531m("instance");
            throw null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0010J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0014\u0010\u000fJ'\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ!\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;", "LN4/m$a;", "<init>", "()V", "", "reason", "", "unselectReasonString", "(I)Ljava/lang/String;", "LN4/m;", "router", "LN4/m$g;", "route", "", "onRouteSelected", "(LN4/m;LN4/m$g;)V", "(LN4/m;LN4/m$g;I)V", "selectedRoute", "requestedRoute", "(LN4/m;LN4/m$g;ILN4/m$g;)V", "onRouteUnselected", "onRouteAdded", "onRouteRemoved", "onRouteChanged", "onRouteVolumeChanged", "onRoutePresentationDisplayChanged", "LN4/m$f;", "provider", "onProviderAdded", "(LN4/m;LN4/m$f;)V", "onProviderRemoved", "onProviderChanged", "LN4/q;", "params", "onRouterParamsChanged", "(LN4/m;LN4/q;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class MediaRouterCallback extends C3832m.a {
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

        @Override // p278N4.C3832m.a
        public void onProviderAdded(C3832m router, C3832m.f provider) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(provider, "provider");
            String unused = CastManager.TAG;
            provider.toString();
        }

        @Override // p278N4.C3832m.a
        public void onProviderChanged(C3832m router, C3832m.f provider) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(provider, "provider");
            String unused = CastManager.TAG;
            provider.toString();
        }

        @Override // p278N4.C3832m.a
        public void onProviderRemoved(C3832m router, C3832m.f provider) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(provider, "provider");
            String unused = CastManager.TAG;
            provider.toString();
        }

        @Override // p278N4.C3832m.a
        public void onRouteAdded(C3832m router, C3832m.g route) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // p278N4.C3832m.a
        public void onRouteChanged(C3832m router, C3832m.g route) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // p278N4.C3832m.a
        public void onRoutePresentationDisplayChanged(C3832m router, C3832m.g route) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // p278N4.C3832m.a
        public void onRouteRemoved(C3832m router, C3832m.g route) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // p278N4.C3832m.a
        @InterfaceC8527d
        public void onRouteSelected(C3832m router, C3832m.g route) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // p278N4.C3832m.a
        @InterfaceC8527d
        public void onRouteUnselected(C3832m router, C3832m.g route) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // p278N4.C3832m.a
        public void onRouteVolumeChanged(C3832m router, C3832m.g route) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            route.toString();
        }

        @Override // p278N4.C3832m.a
        @SuppressLint({"RestrictedApi"})
        public void onRouterParamsChanged(C3832m router, C3836q params) {
            C19981l.m26525g(router, "router");
            String unused = CastManager.TAG;
            Objects.toString(params);
        }

        @Override // p278N4.C3832m.a
        public void onRouteSelected(C3832m router, C3832m.g route, int reason) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            unselectReasonString(reason);
            route.toString();
        }

        @Override // p278N4.C3832m.a
        public void onRouteUnselected(C3832m router, C3832m.g route, int reason) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(route, "route");
            String unused = CastManager.TAG;
            unselectReasonString(reason);
            route.toString();
        }

        @Override // p278N4.C3832m.a
        public void onRouteSelected(C3832m router, C3832m.g selectedRoute, int reason, C3832m.g requestedRoute) {
            C19981l.m26525g(router, "router");
            C19981l.m26525g(selectedRoute, "selectedRoute");
            C19981l.m26525g(requestedRoute, "requestedRoute");
            String unused = CastManager.TAG;
            unselectReasonString(reason);
            selectedRoute.toString();
            requestedRoute.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;", "Lde/h$a;", "<init>", "()V", "", "onAdBreakStatusUpdated", "Lcom/google/android/gms/cast/MediaError;", "mediaError", "onMediaError", "(Lcom/google/android/gms/cast/MediaError;)V", "onMetadataUpdated", "onPreloadStatusUpdated", "onQueueStatusUpdated", "onSendingRemoteMediaRequest", "onStatusUpdated", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class RemoteMediaClientCallback extends C18127h.a {
        public static final int $stable = 0;

        @Override // de.C18127h.a
        public void onAdBreakStatusUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // de.C18127h.a
        public void onMediaError(MediaError mediaError) {
            C19981l.m26525g(mediaError, "mediaError");
            String unused = CastManager.TAG;
        }

        @Override // de.C18127h.a
        public void onMetadataUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // de.C18127h.a
        public void onPreloadStatusUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // de.C18127h.a
        public void onQueueStatusUpdated() {
            String unused = CastManager.TAG;
        }

        @Override // de.C18127h.a
        public void onSendingRemoteMediaRequest() {
            String unused = CastManager.TAG;
        }

        @Override // de.C18127h.a
        public void onStatusUpdated() {
            String unused = CastManager.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;", "Lce/k;", "Lce/e;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V", "", "reason", "", "reasonString", "(Ljava/lang/Integer;)Ljava/lang/String;", "session", "error", "", "onSessionEnded", "(Lce/e;I)V", "onSessionEnding", "(Lce/e;)V", "onSessionResumeFailed", "", "wasSuspended", "onSessionResumed", "(Lce/e;Z)V", "sesionId", "onSessionResuming", "(Lce/e;Ljava/lang/String;)V", "onSessionStartFailed", "sessionId", "onSessionStarted", "onSessionStarting", "onSessionSuspended", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class SessionListener implements InterfaceC10318k<C10312e> {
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

        @Override // p582ce.InterfaceC10318k
        public void onSessionEnded(C10312e session, int error) {
            C19981l.m26525g(session, "session");
            C10309b c10309b = CastManager.this.castContext;
            if (reasonString(c10309b != null ? Integer.valueOf(c10309b.m14781a(error)) : null) == null) {
                String.valueOf(error);
            }
            String unused = CastManager.TAG;
            session.m14795m(CastManager.this.castListener);
            C18127h c18127hM14793k = session.m14793k();
            if (c18127hM14793k != null) {
                RemoteMediaClientCallback remoteMediaClientCallback = CastManager.this.remoteMediaClientCallback;
                C20856m.m27423d("Must be called from the main thread.");
                if (remoteMediaClientCallback != null) {
                    c18127hM14793k.f58348j.remove(remoteMediaClientCallback);
                }
            }
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionEnding(C10312e session) {
            C19981l.m26525g(session, "session");
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(new CastSessionState.Disconnecting(session));
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionResumeFailed(C10312e session, int error) {
            C19981l.m26525g(session, "session");
            C10309b c10309b = CastManager.this.castContext;
            if (reasonString(c10309b != null ? Integer.valueOf(c10309b.m14781a(error)) : null) == null) {
                String.valueOf(error);
            }
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionResumed(C10312e session, boolean wasSuspended) {
            C19981l.m26525g(session, "session");
            String unused = CastManager.TAG;
            C18127h c18127hM14793k = session.m14793k();
            if (c18127hM14793k != null) {
                c18127hM14793k.m24145t(CastManager.this.remoteMediaClientCallback);
            }
            CastManager.this.connectionState.setValue(new CastSessionState.Connected(session));
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionResuming(C10312e session, String sesionId) {
            C19981l.m26525g(session, "session");
            C19981l.m26525g(sesionId, "sesionId");
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(new CastSessionState.Connecting(session));
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionStartFailed(C10312e session, int error) {
            C19981l.m26525g(session, "session");
            C10309b c10309b = CastManager.this.castContext;
            if (reasonString(c10309b != null ? Integer.valueOf(c10309b.m14781a(error)) : null) == null) {
                String.valueOf(error);
            }
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionStarted(C10312e session, String sessionId) {
            C19981l.m26525g(session, "session");
            C19981l.m26525g(sessionId, "sessionId");
            String unused = CastManager.TAG;
            C9986e.c cVar = CastManager.this.castListener;
            C20856m.m27423d("Must be called from the main thread.");
            if (cVar != null) {
                session.f37840d.add(cVar);
            }
            C18127h c18127hM14793k = session.m14793k();
            if (c18127hM14793k != null) {
                c18127hM14793k.m24145t(CastManager.this.remoteMediaClientCallback);
            }
            CastManager.this.connectionState.setValue(new CastSessionState.Connected(session));
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionStarting(C10312e session) {
            C19981l.m26525g(session, "session");
            String unused = CastManager.TAG;
            CastManager.this.connectionState.setValue(new CastSessionState.Connecting(session));
        }

        @Override // p582ce.InterfaceC10318k
        public void onSessionSuspended(C10312e session, int reason) {
            C19981l.m26525g(session, "session");
            String unused = CastManager.TAG;
            reasonString(Integer.valueOf(reason));
            C18127h c18127hM14793k = session.m14793k();
            if (c18127hM14793k != null) {
                RemoteMediaClientCallback remoteMediaClientCallback = CastManager.this.remoteMediaClientCallback;
                C20856m.m27423d("Must be called from the main thread.");
                if (remoteMediaClientCallback != null) {
                    c18127hM14793k.f58348j.remove(remoteMediaClientCallback);
                }
            }
            CastManager.this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;", "Lce/m;", "<init>", "()V", "", "transferFailedReason", "", "failedString", "(I)Ljava/lang/String;", "transferType", "typeString", "", "onTransferFailed", "(II)V", "Lbe/q;", "sessionState", "onTransferred", "(ILbe/q;)V", "onTransferring", "(I)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class TransferCallback extends AbstractC10320m {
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

        @Override // p582ce.AbstractC10320m
        public void onTransferFailed(int transferType, int transferFailedReason) {
            String unused = CastManager.TAG;
            typeString(transferType);
            failedString(transferFailedReason);
        }

        @Override // p582ce.AbstractC10320m
        public void onTransferred(int transferType, C10007q sessionState) {
            C19981l.m26525g(sessionState, "sessionState");
            String unused = CastManager.TAG;
            typeString(transferType);
        }

        @Override // p582ce.AbstractC10320m
        public void onTransferring(int transferType) {
            String unused = CastManager.TAG;
            typeString(transferType);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lce/b;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$2", m24904f = "CastManager.kt", m24905l = {C13449BR.isAddMusicMode, C13449BR.isAddMusicMode}, m24906m = "invokeSuspend")
    public static final class C138422 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super C10309b>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C138422(Continuation<? super C138422> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C138422 c138422 = CastManager.this.new C138422(continuation);
            c138422.L$0 = obj;
            return c138422;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super C10309b> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C138422) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r1.emit(r5, r4) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4866h interfaceC4866h;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = (InterfaceC4866h) this.L$0;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.L$0;
            CastManager castManager = CastManager.this;
            this.L$0 = interfaceC4866h;
            this.label = 1;
            obj = castManager.createCastContext(this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            this.L$0 = null;
            this.label = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m26487d2 = {"LQj/h;", "Lce/b;", "", "cause", "", "attempt", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;J)Z"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3", m24904f = "CastManager.kt", m24905l = {C13449BR.isButtonEnabled}, m24906m = "invokeSuspend")
    public static final class C138433 extends AbstractC18781i implements InterfaceC21239r<InterfaceC4866h<? super C10309b>, Throwable, Long, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ int $retryCount;
        /* synthetic */ long J$0;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138433(long j10, int i10, Continuation<? super C138433> continuation) {
            super(4, continuation);
            this.$delayMillis = j10;
            this.$retryCount = i10;
        }

        public final Object invoke(InterfaceC4866h<? super C10309b> interfaceC4866h, Throwable th2, long j10, Continuation<? super Boolean> continuation) {
            C138433 c138433 = new C138433(this.$delayMillis, this.$retryCount, continuation);
            c138433.L$0 = th2;
            c138433.J$0 = j10;
            return c138433.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            long j10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                long j11 = this.J$0;
                String unused = CastManager.TAG;
                long j12 = this.$delayMillis;
                this.J$0 = j11;
                this.label = 1;
                if (C4075S.m6178b(j12, this) == enumC18475a) {
                    return enumC18475a;
                }
                j10 = j11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.J$0;
                C8541r.m11034b(obj);
            }
            return Boolean.valueOf(j10 < ((long) this.$retryCount));
        }

        @Override // p803oi.InterfaceC21239r
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC4866h<? super C10309b> interfaceC4866h, Throwable th2, Long l, Continuation<? super Boolean> continuation) {
            return invoke(interfaceC4866h, th2, l.longValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m26487d2 = {"LQj/h;", "Lce/b;", "", "cause", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$4", m24904f = "CastManager.kt", m24905l = {C13449BR.isDarkBackground}, m24906m = "invokeSuspend")
    public static final class C138444 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super C10309b>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C138444(Continuation<? super C138444> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super C10309b> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C138444 c138444 = new C138444(continuation);
            c138444.L$0 = interfaceC4866h;
            c138444.L$1 = th2;
            return c138444.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.L$0;
                Throwable th2 = (Throwable) this.L$1;
                String unused = CastManager.TAG;
                FirebaseCrashlytics.getInstance().recordException(new Exception("Error creating cast context", th2));
                this.L$0 = null;
                this.label = 1;
                if (interfaceC4866h.emit(null, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m26487d2 = {"LPj/t;", "", "LN4/m$g;", "", "<anonymous>", "(LPj/t;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1", m24904f = "CastManager.kt", m24905l = {C13449BR.heroOverlayDesc, C13449BR.hiddenOnSocialProfile}, m24906m = "invokeSuspend")
    public static final class C138451 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super List<? extends C3832m.g>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C138451(Continuation<? super C138451> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List<C3832m.g> invokeSuspend$getRoutes(CastManager castManager) {
            castManager.mediaRouter.getClass();
            ArrayList arrayListM5882f = C3832m.m5882f();
            C19981l.m26524f(arrayListM5882f, "getRoutes(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListM5882f) {
                C3832m.g gVar = (C3832m.g) obj;
                gVar.getClass();
                C3832m.m5878b();
                C3832m.g gVar2 = C3832m.m5879c().f12893w;
                if (gVar2 == null) {
                    throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                }
                if (gVar2 != gVar && gVar.f13016g && gVar.m5905h(castManager.mediaRouteSelector) && castManager.isSupported(gVar.f13023n)) {
                    arrayList.add(obj);
                }
            }
            return C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$invokeSuspend$getRoutes$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t9, T t10) {
                    return C13017o.m16732g(((C3832m.g) t9).f13013d, ((C3832m.g) t10).f13013d);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(CastManager castManager, CastManager$getActiveRoutesFlow$1$callback$1 castManager$getActiveRoutesFlow$1$callback$1) {
            castManager.mediaRouter.m5890j(castManager$getActiveRoutesFlow$1$callback$1);
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C138451 c138451 = CastManager.this.new C138451(continuation);
            c138451.L$0 = obj;
            return c138451;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4694t<? super List<? extends C3832m.g>> interfaceC4694t, Continuation<? super Unit> continuation) {
            return ((C138451) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
        
            if (p334Pj.C4692r.m6982a(r3, r4, r6) == r0) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4694t interfaceC4694t;
            final CastManager$getActiveRoutesFlow$1$callback$1 castManager$getActiveRoutesFlow$1$callback$1;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    CastManager$getActiveRoutesFlow$1$callback$1 castManager$getActiveRoutesFlow$1$callback$2 = (CastManager$getActiveRoutesFlow$1$callback$1) this.L$1;
                    interfaceC4694t = (InterfaceC4694t) this.L$0;
                    C8541r.m11034b(obj);
                    castManager$getActiveRoutesFlow$1$callback$1 = castManager$getActiveRoutesFlow$1$callback$2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            final InterfaceC4694t interfaceC4694t2 = (InterfaceC4694t) this.L$0;
            final CastManager castManager = CastManager.this;
            C3832m.a aVar = new C3832m.a() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1$callback$1
                @Override // p278N4.C3832m.a
                public void onRouteAdded(C3832m router, C3832m.g route) {
                    C19981l.m26525g(router, "router");
                    C19981l.m26525g(route, "route");
                    C2430b.m3835i(interfaceC4694t2, CastManager.C138451.invokeSuspend$getRoutes(castManager));
                }

                @Override // p278N4.C3832m.a
                public void onRouteChanged(C3832m router, C3832m.g route) {
                    C19981l.m26525g(router, "router");
                    C19981l.m26525g(route, "route");
                    C2430b.m3835i(interfaceC4694t2, CastManager.C138451.invokeSuspend$getRoutes(castManager));
                }

                @Override // p278N4.C3832m.a
                public void onRouteRemoved(C3832m router, C3832m.g route) {
                    C19981l.m26525g(router, "router");
                    C19981l.m26525g(route, "route");
                    C2430b.m3835i(interfaceC4694t2, CastManager.C138451.invokeSuspend$getRoutes(castManager));
                }
            };
            CastManager.this.mediaRouter.m5889a(CastManager.this.mediaRouteSelector, aVar, 1);
            List<C3832m.g> listInvokeSuspend$getRoutes = invokeSuspend$getRoutes(CastManager.this);
            this.L$0 = interfaceC4694t2;
            this.L$1 = aVar;
            this.label = 1;
            if (interfaceC4694t2.mo6942I(listInvokeSuspend$getRoutes, this) != enumC18475a) {
                interfaceC4694t = interfaceC4694t2;
                castManager$getActiveRoutesFlow$1$callback$1 = aVar;
            }
            return enumC18475a;
            final CastManager castManager2 = CastManager.this;
            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.android.music.player.mediarouter.cast.b
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return CastManager.C138451.invokeSuspend$lambda$2(castManager2, castManager$getActiveRoutesFlow$1$callback$1);
                }
            };
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$getCastContext$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager", m24904f = "CastManager.kt", m24905l = {549, 121}, m24906m = "getCastContext")
    public static final class C138471 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C138471(Continuation<? super C138471> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CastManager.this.getCastContext(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Lca/b;", "it", "", "<anonymous>", "(Lca/b;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$2", m24904f = "CastManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C138492 extends AbstractC18781i implements InterfaceC21237p<AbstractC10166b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C138492(Continuation<? super C138492> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C138492 c138492 = CastManager.this.new C138492(continuation);
            c138492.L$0 = obj;
            return c138492;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC10166b abstractC10166b, Continuation<? super Unit> continuation) {
            return ((C138492) create(abstractC10166b, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastManager.this.selectedRouteState.setValue((AbstractC10166b) this.L$0);
            return Unit.f64582a;
        }
    }

    private CastManager(Context context, AbstractC4044C abstractC4044C) {
        C3831l c3831l;
        this.context = context;
        this.mainDispatcher = abstractC4044C;
        this.coroutineScope = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), abstractC4044C));
        MediaRouterCallback mediaRouterCallback = new MediaRouterCallback();
        this.mediaRouterCallback = mediaRouterCallback;
        this.remoteMediaClientCallback = new RemoteMediaClientCallback();
        List<String> listM568l = C0354c.m568l("android.media.intent.category.REMOTE_PLAYBACK");
        ArrayList<String> arrayList = null;
        if (!listM568l.isEmpty()) {
            for (String str : listM568l) {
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
            c3831l = C3831l.f12980c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            c3831l = new C3831l(bundle, arrayList);
        }
        C19981l.m26524f(c3831l, "build(...)");
        this.mediaRouteSelector = c3831l;
        C3832m c3832mM5880d = C3832m.m5880d(context);
        c3832mM5880d.m5889a(c3831l, mediaRouterCallback, 4);
        observeConnectedRoute(c3832mM5880d);
        this.mediaRouter = c3832mM5880d;
        this.castContextMutex = C8349d.m10877a();
        this.connectionState = C4903z0.m7132a(CastSessionState.Disconnected.INSTANCE);
        this.selectedRouteState = C4903z0.m7132a(toMediaRouteState(C3832m.m5883g()));
        this.sessionManagerListener = new SessionListener();
        this.transferCallback = new TransferCallback();
        this.castListener = new CastListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createCastContext(Continuation<? super C10309b> continuation) throws Throwable {
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        final ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        try {
            C7190F c7190fM14778d = C10309b.m14778d(this.context, scheduledExecutorServiceNewSingleThreadScheduledExecutor);
            final InterfaceC21233l<C10309b, Unit> interfaceC21233l = new InterfaceC21233l<C10309b, Unit>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$1
                @Override // p803oi.InterfaceC21233l
                public /* bridge */ /* synthetic */ Unit invoke(C10309b c10309b) {
                    invoke2(c10309b);
                    return Unit.f64582a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(C10309b c10309b) {
                    String unused = CastManager.TAG;
                    c10309b.m14783c().m14802a(this.this$0.sessionManagerListener, C10312e.class);
                    CastManager.TransferCallback transferCallback = this.this$0.transferCallback;
                    C20856m.m27423d("Must be called from the main thread.");
                    C20856m.m27427h(transferCallback);
                    BinderC16690Z binderC16690Z = c10309b.f37810h;
                    C16726d0 c16726d0 = binderC16690Z.f54477i;
                    if (c16726d0 != null) {
                        c16726d0.m20515a(transferCallback);
                        C16674X c16674x = new C16674X(c16726d0);
                        binderC16690Z.f54474f.getClass();
                        C3832m.m5878b();
                        C3832m.m5879c().f12876f = c16674x;
                    }
                    if (c4111l.isActive()) {
                        c4111l.mo6226E(c10309b, new InterfaceC21238q<Throwable, C10309b, InterfaceC18310e, Unit>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$1.1
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable th2, C10309b c10309b2, InterfaceC18310e interfaceC18310e) {
                                C19981l.m26525g(th2, "<unused var>");
                                C19981l.m26525g(interfaceC18310e, "<unused var>");
                            }

                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2, C10309b c10309b2, InterfaceC18310e interfaceC18310e) {
                                invoke2(th2, c10309b2, interfaceC18310e);
                                return Unit.f64582a;
                            }
                        });
                    }
                }
            };
            InterfaceC7197g interfaceC7197g = new InterfaceC7197g(interfaceC21233l) { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$sam$com_google_android_gms_tasks_OnSuccessListener$0
                private final /* synthetic */ InterfaceC21233l function;

                {
                    C19981l.m26525g(interfaceC21233l, "function");
                    this.function = interfaceC21233l;
                }

                @Override // p452Ve.InterfaceC7197g
                public final /* synthetic */ void onSuccess(Object obj) {
                    this.function.invoke(obj);
                }
            };
            ExecutorC7189E executorC7189E = C7203m.f24507a;
            c7190fM14778d.mo9667g(executorC7189E, interfaceC7197g);
            c7190fM14778d.mo9661a(executorC7189E, new InterfaceC7194d() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$2
                @Override // p452Ve.InterfaceC7194d
                public final void onCanceled() {
                    String unused = CastManager.TAG;
                    if (c4111l.isActive()) {
                        c4111l.resumeWith(C8541r.m11033a(new IllegalStateException("Canceled")));
                    }
                }
            });
            c7190fM14778d.mo9664d(new InterfaceC7196f() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$3
                @Override // p452Ve.InterfaceC7196f
                public final void onFailure(Exception e10) {
                    C19981l.m26525g(e10, "e");
                    String unused = CastManager.TAG;
                    if (c4111l.isActive()) {
                        c4111l.resumeWith(C8541r.m11033a(e10));
                    }
                }
            });
            c4111l.m6247u(new InterfaceC21233l<Throwable, Unit>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$createCastContext$2$4
                @Override // p803oi.InterfaceC21233l
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    invoke2(th2);
                    return Unit.f64582a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
                }
            });
        } catch (IllegalStateException e10) {
            String unused = TAG;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
            if (c4111l.isActive()) {
                c4111l.resumeWith(C8541r.m11033a(e10));
            }
        }
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createCastContextWithRetry(int i10, long j10, Continuation<? super C10309b> continuation) {
        return C12947Q0.m16694x(new C4902z(new C4826C(new C4877m0(new C138422(null)), new C138433(j10, i10, null)), new C138444(null)), continuation);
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

    private final void observeConnectedRoute(final C3832m mediaRouter) {
        final C1015l c1015l = new C1015l(new C4886r(C12947Q0.m16678h(new CastManager$observeConnectedRoute$routeChangedFlow$1(mediaRouter, this, null)), null));
        C12947Q0.m16664B(new C4855b0(new InterfaceC4864g<AbstractC10166b>() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1

            /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1$2 */
            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class C138482<T> implements InterfaceC4866h {
                final /* synthetic */ C3832m $mediaRouter$inlined;
                final /* synthetic */ InterfaceC4866h $this_unsafeFlow;
                final /* synthetic */ CastManager this$0;

                /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$$inlined$map$1$2", m24904f = "CastManager.kt", m24905l = {50}, m24906m = "emit")
                public static final class AnonymousClass1 extends AbstractC18775c {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C138482.this.emit(null, this);
                    }
                }

                public C138482(InterfaceC4866h interfaceC4866h, CastManager castManager, C3832m c3832m) {
                    this.$this_unsafeFlow = interfaceC4866h;
                    this.this$0 = castManager;
                    this.$mediaRouter$inlined = c3832m;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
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
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = anonymousClass1.label;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        InterfaceC4866h interfaceC4866h = this.$this_unsafeFlow;
                        CastManager castManager = this.this$0;
                        this.$mediaRouter$inlined.getClass();
                        AbstractC10166b mediaRouteState = castManager.toMediaRouteState(C3832m.m5883g());
                        anonymousClass1.label = 1;
                        if (interfaceC4866h.emit(mediaRouteState, anonymousClass1) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            @Override // p355Qj.InterfaceC4864g
            public Object collect(InterfaceC4866h<? super AbstractC10166b> interfaceC4866h, Continuation continuation) {
                Object objCollect = c1015l.collect(new C138482(interfaceC4866h, this, mediaRouter), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }, new C138492(null)), this.coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC10166b toMediaRouteState(C3832m.g gVar) {
        if (gVar == null) {
            return AbstractC10166b.c.f37214a;
        }
        C3832m.m5878b();
        C3832m.g gVar2 = C3832m.m5879c().f12893w;
        if (gVar2 == null) {
            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
        }
        if (gVar2 != gVar) {
            C3832m.m5878b();
            if (C3832m.m5879c().f12894x != gVar) {
                int i10 = gVar.f13018i;
                if (i10 != 1) {
                    return i10 != 2 ? AbstractC10166b.c.f37214a : new AbstractC10166b.a(gVar);
                }
                return new AbstractC10166b.b(gVar);
            }
        }
        return AbstractC10166b.c.f37214a;
    }

    public static /* synthetic */ void unselectRoute$default(CastManager castManager, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        castManager.unselectRoute(i10);
    }

    public final InterfaceC4864g<List<C3832m.g>> getActiveRoutesFlow() {
        return C12947Q0.m16696z(C12947Q0.m16678h(new C138451(null)), this.mainDispatcher);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:33:0x0085, B:35:0x0089, B:37:0x0093, B:39:0x009b, B:43:0x00a7), top: B:49:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:33:0x0085, B:35:0x0089, B:37:0x0093, B:39:0x009b, B:43:0x00a7), top: B:49:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getCastContext(Continuation<? super C10309b> continuation) throws Throwable {
        C138471 c138471;
        CastManager castManager;
        InterfaceC8346a interfaceC8346a;
        InterfaceC8346a interfaceC8346a2;
        Throwable th2;
        CastManager castManager2;
        CastManager castManager3;
        C10309b c10309b;
        C10312e c10312eM14804c;
        if (continuation instanceof C138471) {
            c138471 = (C138471) continuation;
            int i10 = c138471.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c138471.label = i10 - Integer.MIN_VALUE;
            } else {
                c138471 = new C138471(continuation);
            }
        } else {
            c138471 = new C138471(continuation);
        }
        C138471 c138472 = c138471;
        Object objCreateCastContextWithRetry$default = c138472.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c138472.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objCreateCastContextWithRetry$default);
                if (this.castContext == null) {
                    InterfaceC8346a interfaceC8346a3 = this.castContextMutex;
                    c138472.L$0 = this;
                    c138472.L$1 = interfaceC8346a3;
                    c138472.label = 1;
                    if (interfaceC8346a3.mo10873a(c138472) != enumC18475a) {
                        castManager = this;
                        interfaceC8346a = interfaceC8346a3;
                    }
                    return enumC18475a;
                }
                return this.castContext;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                castManager3 = (CastManager) c138472.L$2;
                interfaceC8346a2 = (InterfaceC8346a) c138472.L$1;
                castManager2 = (CastManager) c138472.L$0;
                try {
                    C8541r.m11034b(objCreateCastContextWithRetry$default);
                    c10309b = (C10309b) objCreateCastContextWithRetry$default;
                    if (c10309b != null) {
                        c10312eM14804c = c10309b.m14783c().m14804c();
                        if (c10312eM14804c != null) {
                            castManager2.sessionManagerListener.onSessionResumed(c10312eM14804c, false);
                        }
                    } else {
                        c10309b = null;
                    }
                    castManager3.castContext = c10309b;
                    this = castManager2;
                    Unit unit = Unit.f64582a;
                    interfaceC8346a2.mo10874b(null);
                    return this.castContext;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a2.mo10874b(null);
                    throw th2;
                }
            }
            interfaceC8346a = (InterfaceC8346a) c138472.L$1;
            castManager = (CastManager) c138472.L$0;
            C8541r.m11034b(objCreateCastContextWithRetry$default);
            if (castManager.castContext == null) {
                c138472.L$0 = castManager;
                c138472.L$1 = interfaceC8346a;
                c138472.L$2 = castManager;
                c138472.label = 2;
                objCreateCastContextWithRetry$default = createCastContextWithRetry$default(castManager, 0, 0L, c138472, 3, null);
                if (objCreateCastContextWithRetry$default != enumC18475a) {
                    castManager2 = castManager;
                    interfaceC8346a2 = interfaceC8346a;
                    castManager3 = castManager2;
                    c10309b = (C10309b) objCreateCastContextWithRetry$default;
                    if (c10309b != null) {
                        c10312eM14804c = c10309b.m14783c().m14804c();
                        if (c10312eM14804c != null) {
                            castManager2.sessionManagerListener.onSessionResumed(c10312eM14804c, false);
                        }
                    } else {
                        c10309b = null;
                    }
                    castManager3.castContext = c10309b;
                    this = castManager2;
                }
                return enumC18475a;
            }
            CastManager castManager4 = castManager;
            interfaceC8346a2 = interfaceC8346a;
            this = castManager4;
            Unit unit2 = Unit.f64582a;
            interfaceC8346a2.mo10874b(null);
            return this.castContext;
        } catch (Throwable th4) {
            interfaceC8346a2 = interfaceC8346a;
            th2 = th4;
            interfaceC8346a2.mo10874b(null);
            throw th2;
        }
    }

    public final C10312e getCurrentCastSession() {
        C10317j c10317jM14783c;
        C10309b c10309b = this.castContext;
        if (c10309b == null || (c10317jM14783c = c10309b.m14783c()) == null) {
            return null;
        }
        return c10317jM14783c.m14804c();
    }

    public final AbstractC10166b getRouteState() {
        return this.selectedRouteState.getValue();
    }

    public final InterfaceC4864g<AbstractC10166b> getRouteStateFlow() {
        return C12947Q0.m16676f(this.selectedRouteState);
    }

    public final CastSessionState getSessionState() {
        return this.connectionState.getValue();
    }

    public final InterfaceC4864g<CastSessionState> getSessionStateFlow() {
        return C12947Q0.m16676f(this.connectionState);
    }

    public final void release() {
        C10317j c10317jM14783c;
        C10309b c10309b = this.castContext;
        if (c10309b != null && (c10317jM14783c = c10309b.m14783c()) != null) {
            c10317jM14783c.m14806e(this.sessionManagerListener, C10312e.class);
        }
        C10309b c10309b2 = this.castContext;
        if (c10309b2 != null) {
            c10309b2.m14784f(this.transferCallback);
        }
        unselectRoute$default(this, 0, 1, null);
        this.mediaRouter.m5890j(this.mediaRouterCallback);
        this.connectionState.setValue(CastSessionState.Disconnected.INSTANCE);
        C4054H.m6145d(this.coroutineScope, null);
    }

    public final void selectRoute(String id2) {
        Object next;
        C19981l.m26525g(id2, "id");
        this.mediaRouter.getClass();
        ArrayList arrayListM5882f = C3832m.m5882f();
        C19981l.m26524f(arrayListM5882f, "getRoutes(...)");
        Iterator it = arrayListM5882f.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C19981l.m26521c(((C3832m.g) next).f13012c, id2));
        C3832m.g gVar = (C3832m.g) next;
        if (gVar != null) {
            this.mediaRouter.getClass();
            gVar.m5909l(true);
        }
    }

    public final void unselectRoute() {
        unselectRoute$default(this, 0, 1, null);
    }

    public final void unselectRoute(int reason) {
        this.mediaRouter.getClass();
        C3832m.m5888m(reason);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CastManager(Context context, AbstractC4044C abstractC4044C, int i10, C19976g c19976g) {
        if ((i10 & 2) != 0) {
            C7858c c7858c = C4087Y.f13770a;
            abstractC4044C = C6890q.f23247a.mo6852z0();
        }
        this(context, abstractC4044C);
    }
}
