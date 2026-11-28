package com.apple.android.music.player;

import C3.InterfaceC0989g;
import J4.A1;
import J4.C1389e;
import J4.C1452q2;
import J4.G2;
import J4.RunnableC1421k1;
import J4.z4;
import Nj.C1699g;
import Uj.C2505d;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import p060ce.C3202b;
import p060ce.C3205e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/player/MediaPlaybackService;", "LJ4/A1;", "Landroid/os/Handler$Callback;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaPlaybackService extends A1 implements Handler.Callback {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f46069U = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C3891e0 f46071L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Q f46072M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public C3946m0 f46073Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C2505d f46074T;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Handler f46075x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile A1.b f46076y;
    public final HandlerThread l = new HandlerThread("MediaPlaybackService:Handler", 10);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final AtomicBoolean f46070H = new AtomicBoolean(false);

    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            int i10 = MediaPlaybackService.f46069U;
        }
    }

    public MediaPlaybackService() {
        Nj.L0 l0C = Gj.p.c();
        Xj.c cVar = Nj.Y.f13596a;
        Xj.b.f26480b.getClass();
        this.f46074T = Nj.H.a(ei.e.a.C0675a.c(l0C, Xj.j.f26494b.v0(1, "MediaPlaybackService")).plus(new b(Nj.D.a.f13561a)));
    }

    @Override // J4.A1, J4.AbstractServiceC1423k3
    public final A1.b f(C1452q2.e eVar) {
        return this.f46076y;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        String action;
        p509z3.F fC;
        p509z3.F fC2;
        A1.b bVar;
        p509z3.F fC3;
        A1.b bVar2;
        p509z3.F fC4;
        A1.b bVar3;
        p509z3.F fC5;
        p509z3.F fC6;
        kotlin.jvm.internal.l.g(msg, "msg");
        int i10 = msg.what;
        if (i10 != 1) {
            if (i10 != 4) {
                return false;
            }
            Object obj = msg.obj;
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type com.apple.android.music.playback.controller.MediaPlayerController");
            ((MediaPlayerController) obj).restoreState(false, true);
            return true;
        }
        Object obj2 = msg.obj;
        Intent intent = obj2 instanceof Intent ? (Intent) obj2 : null;
        if (intent != null) {
            intent.getAction();
        }
        if (intent != null && (action = intent.getAction()) != null) {
            switch (action.hashCode()) {
                case -2021946032:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_LOGOUT")) {
                        A1.b bVar4 = this.f46076y;
                        if (bVar4 != null && (fC2 = bVar4.c()) != null) {
                            fC2.stop();
                        }
                        A1.b bVar5 = this.f46076y;
                        if (bVar5 != null && (fC = bVar5.c()) != null) {
                            fC.l();
                        }
                        MediaPlayerContextFactory.createPlayerContext().clearData();
                        Handler handler = this.f46075x;
                        if (handler == null) {
                            kotlin.jvm.internal.l.m("serviceHandler");
                            throw null;
                        }
                        MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(handler);
                        kotlin.jvm.internal.l.f(mediaPlayerControllerCreateLocalController, "createLocalController(...)");
                        A1.b bVar6 = this.f46076y;
                        if (bVar6 != null) {
                            bVar6.e(Bundle.EMPTY);
                        }
                        C3946m0 c3946m0 = this.f46073Q;
                        if (c3946m0 != null) {
                            C1699g.c(c3946m0.f47008z, null, null, new W(this, mediaPlayerControllerCreateLocalController, null), 3);
                            return true;
                        }
                        kotlin.jvm.internal.l.m("mediaSessionManager");
                        throw null;
                    }
                    break;
                case -1090538518:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE")) {
                        Bundle bundleExtra = intent.getBundleExtra("com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE_EXTRA_INFO_BUNDLE");
                        if (bundleExtra == null) {
                            bundleExtra = Bundle.EMPTY;
                        }
                        String string = bundleExtra.getString("PUBLIC_KEY_DATA");
                        String string2 = bundleExtra.getString("HANDLE");
                        if (string2 != null && string != null) {
                            String string3 = bundleExtra.getString("SOCIAL_PROFILE_ID");
                            String string4 = bundleExtra.getString("SOCIAL_PROFILE_NAME");
                            String string5 = bundleExtra.getString("ROUTE_TYPE");
                            String string6 = bundleExtra.getString("ENTRY_URL");
                            bundleExtra.getString("HOST_DISPLAY_NAME");
                            C3946m0 c3946m1 = this.f46073Q;
                            if (c3946m1 == null) {
                                kotlin.jvm.internal.l.m("mediaSessionManager");
                                throw null;
                            }
                            Y9.f fVar = c3946m1.f46993i;
                            if (fVar != null) {
                                Q q2 = this.f46072M;
                                if (q2 == null) {
                                    kotlin.jvm.internal.l.m("mediaPlaybackManager");
                                    throw null;
                                }
                                fVar.removeListener(q2);
                            }
                            C3946m0 c3946m2 = this.f46073Q;
                            if (c3946m2 != null) {
                                C1699g.c(c3946m2.f47008z, null, null, new C3958o0(string2, string, string3, string4, string5, c3946m2, string6, null), 3);
                                return true;
                            }
                            kotlin.jvm.internal.l.m("mediaSessionManager");
                            throw null;
                        }
                    }
                    break;
                case -724451086:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_RESET_CONTROLLER")) {
                        C3946m0 c3946m3 = this.f46073Q;
                        if (c3946m3 != null) {
                            C1699g.c(c3946m3.f47008z, null, null, new V(this, null), 3);
                            return true;
                        }
                        kotlin.jvm.internal.l.m("mediaSessionManager");
                        throw null;
                    }
                    break;
                case -244405541:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_REWIND_30") && (bVar = this.f46076y) != null && (fC3 = bVar.c()) != null) {
                        long currentPosition = fC3.getCurrentPosition() - ((long) 30000);
                        if (0 >= currentPosition) {
                            currentPosition = 0;
                        }
                        fC3.seekTo(currentPosition);
                        return true;
                    }
                    break;
                case 422690120:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_STOP") && (bVar2 = this.f46076y) != null && (fC4 = bVar2.c()) != null) {
                        fC4.stop();
                        return true;
                    }
                    break;
                case 1181998324:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_FAST_FORWARD_30") && (bVar3 = this.f46076y) != null && (fC5 = bVar3.c()) != null) {
                        fC5.seekTo(fC5.getCurrentPosition() + ((long) 30000));
                        return true;
                    }
                    break;
                case 1845489332:
                    if (action.equals("KILL_SERVICE")) {
                        A1.b bVar7 = this.f46076y;
                        if (bVar7 != null && (fC6 = bVar7.c()) != null) {
                            fC6.stop();
                        }
                        new Handler(Looper.getMainLooper()).post(new RunnableC1421k1(this, 1));
                        return true;
                    }
                    break;
            }
        }
        return true;
    }

    @Override // J4.A1
    /* JADX INFO: renamed from: j */
    public final A1.b f(C1452q2.e eVar) {
        return this.f46076y;
    }

    @Override // J4.AbstractServiceC1423k3, androidx.lifecycle.F, android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.l.start();
        this.f46075x = new Handler(this.l.getLooper(), this);
        Handler handler = this.f46075x;
        if (handler == null) {
            kotlin.jvm.internal.l.m("serviceHandler");
            throw null;
        }
        this.f46073Q = new C3946m0(this, handler);
        C3946m0 c3946m0 = this.f46073Q;
        if (c3946m0 == null) {
            kotlin.jvm.internal.l.m("mediaSessionManager");
            throw null;
        }
        this.f46071L = new C3891e0(c3946m0);
        C3946m0 c3946m1 = this.f46073Q;
        if (c3946m1 == null) {
            kotlin.jvm.internal.l.m("mediaSessionManager");
            throw null;
        }
        Handler handler2 = this.f46075x;
        if (handler2 == null) {
            kotlin.jvm.internal.l.m("serviceHandler");
            throw null;
        }
        this.f46072M = new Q(c3946m1, handler2);
        Q q2 = this.f46072M;
        if (q2 == null) {
            kotlin.jvm.internal.l.m("mediaPlaybackManager");
            throw null;
        }
        C3891e0 c3891e0 = this.f46071L;
        if (c3891e0 == null) {
            kotlin.jvm.internal.l.m("mediaSessionCallbacks");
            throw null;
        }
        A1.b.a aVar = new A1.b.a(this, q2, c3891e0);
        aVar.f8940c = AppPermissionsTypeAdapter.VOICE_SEARCH_APP;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("com.apple.android.music.intent.showfullplayer", true);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        kotlin.jvm.internal.l.f(activity, "getActivity(...)");
        if (Build.VERSION.SDK_INT >= 31) {
            F3.m.n(activity.isActivity());
        }
        aVar.f8942e = activity;
        F3.m.y(!aVar.f7989n);
        aVar.f7989n = true;
        Object obj = C1452q2.f8935b;
        int iIntValue = G2.f8072F.get().intValue();
        InterfaceC0989g interfaceC0989g = aVar.f8945h;
        if (interfaceC0989g == null) {
            F3.j.a aVar2 = new F3.j.a(aVar.f8938a);
            aVar2.f3749b = iIntValue;
            aVar2.f3750c = true;
            aVar.f8945h = new F3.j(aVar2);
        } else {
            aVar.f8945h = new z4(interfaceC0989g, iIntValue);
        }
        aVar.f8945h = new C1389e(aVar.f8945h);
        A1.b bVar = new A1.b(aVar.f8938a, aVar.f8940c, aVar.f8939b, aVar.f8942e, aVar.f8947j, aVar.f8948k, aVar.l, aVar.f8941d, aVar.f8943f, aVar.f8944g, aVar.f8945h, aVar.f8946i, aVar.f8949m);
        Boolean bool = Boolean.TRUE;
        bVar.e(p352r2.c.a(new Pair("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", bool), new Pair("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", bool)));
        this.f46076y = bVar;
        a aVar3 = new a();
        synchronized (this.f8674b) {
            this.f8680h = aVar3;
        }
        C3946m0 c3946m2 = this.f46073Q;
        if (c3946m2 == null) {
            kotlin.jvm.internal.l.m("mediaSessionManager");
            throw null;
        }
        c3946m2.f46986b = this.f46076y;
        Q q10 = this.f46072M;
        if (q10 == null) {
            kotlin.jvm.internal.l.m("mediaPlaybackManager");
            throw null;
        }
        C3946m0 c3946m3 = q10.f46104a;
        c3946m3.f46992h.addListener(q10);
        c3946m3.f46996m.add(q10);
        Handler handler3 = this.f46075x;
        if (handler3 == null) {
            kotlin.jvm.internal.l.m("serviceHandler");
            throw null;
        }
        C3946m0 c3946m4 = this.f46073Q;
        if (c3946m4 == null) {
            kotlin.jvm.internal.l.m("mediaSessionManager");
            throw null;
        }
        handler3.obtainMessage(4, c3946m4.f46992h).sendToTarget();
        Qb.a.f15781a.getClass();
        if (Qb.a.h()) {
            U9.d.b();
        }
    }

    @Override // J4.AbstractServiceC1423k3, androidx.lifecycle.F, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (this.f46070H.compareAndSet(false, true)) {
            Nj.H.d(this.f46074T, null);
            A1.b bVar = this.f46076y;
            if (bVar != null) {
                try {
                    synchronized (C1452q2.f8935b) {
                        C1452q2.f8936c.remove(bVar.f8937a.f8085i);
                    }
                    bVar.f8937a.y();
                } catch (Exception unused) {
                }
            }
            this.f46076y = null;
            C3946m0 c3946m0 = this.f46073Q;
            if (c3946m0 != null) {
                X.a().c(null);
                Iterator it = ((ArrayList) c3946m0.f46994j.f12490b).iterator();
                while (it.hasNext()) {
                    ((F0) it.next()).getClass();
                }
                C3202b c3202b = c3946m0.f46989e;
                if (c3202b != null) {
                    C3946m0.b bVar2 = c3946m0.f46990f;
                    if (bVar2 != null) {
                        c3202b.f(bVar2);
                    }
                    C3946m0.a aVar = c3946m0.f46991g;
                    if (aVar != null) {
                        c3202b.c().e(aVar, C3205e.class);
                    }
                }
                c3946m0.f46992h.removeListener(c3946m0.f46995k);
                c3946m0.f46992h.stop();
                c3946m0.f46992h.release();
                c3946m0.f46997n.d();
                Nj.H.d(c3946m0.f47006x, null);
                Nj.H.d(c3946m0.f47008z, null);
            }
            Q q2 = this.f46072M;
            if (q2 != null) {
                Nj.H.d(q2.f46112i, null);
                Nj.H.d(q2.f46111h, null);
                C3946m0 c3946m1 = q2.f46104a;
                c3946m1.f46992h.setTimedTextOutputHandler(null, null);
                c3946m1.f46992h.removeListener(q2);
                c3946m1.f46996m.remove(q2);
            }
            C3891e0 c3891e0 = this.f46071L;
            if (c3891e0 != null) {
                Nj.H.d(c3891e0.f46376c, null);
            }
            this.l.quitSafely();
        }
    }

    @Override // J4.AbstractServiceC1423k3, android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        Objects.toString(intent);
        Handler handler = this.f46075x;
        if (handler != null) {
            handler.obtainMessage(1, intent).sendToTarget();
            return 1;
        }
        kotlin.jvm.internal.l.m("serviceHandler");
        throw null;
    }

    @Override // J4.AbstractServiceC1423k3, android.app.Service
    public final void onTaskRemoved(Intent intent) {
        Objects.toString(intent);
        C3946m0 c3946m0 = this.f46073Q;
        if (c3946m0 == null) {
            kotlin.jvm.internal.l.m("mediaSessionManager");
            throw null;
        }
        if (c3946m0.f46992h instanceof CastMediaPlayerController) {
            return;
        }
        Handler handler = this.f46075x;
        if (handler != null) {
            handler.post(new K3.L(this, 2));
        } else {
            kotlin.jvm.internal.l.m("serviceHandler");
            throw null;
        }
    }
}
