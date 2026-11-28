package com.apple.android.music.player;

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
import kotlin.jvm.internal.C19981l;
import p047C3.InterfaceC0524g;
import p112F3.C1252j;
import p112F3.C1255m;
import p149Gj.C1725p;
import p196J4.AbstractServiceC2541A1;
import p196J4.C2572G2;
import p196J4.C2692e;
import p196J4.C2767q2;
import p196J4.C2823z4;
import p196J4.RunnableC2730k1;
import p216K3.RunnableC3164L;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p347Qb.C4777a;
import p428U9.C6675d;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.C7865j;
import p496Xj.ExecutorC7857b;
import p507Y9.C7955f;
import p582ce.C10309b;
import p582ce.C10312e;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p843r2.C22902c;
import p987z3.InterfaceC25705F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/player/MediaPlaybackService;", "LJ4/A1;", "Landroid/os/Handler$Callback;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaPlaybackService extends AbstractServiceC2541A1 implements Handler.Callback {

    /* JADX INFO: renamed from: U */
    public static final /* synthetic */ int f47336U = 0;

    /* JADX INFO: renamed from: L */
    public C13654e0 f47338L;

    /* JADX INFO: renamed from: M */
    public C13622Q f47339M;

    /* JADX INFO: renamed from: Q */
    public C13834m0 f47340Q;

    /* JADX INFO: renamed from: T */
    public final C6877d f47341T;

    /* JADX INFO: renamed from: x */
    public Handler f47343x;

    /* JADX INFO: renamed from: y */
    public volatile AbstractServiceC2541A1.b f47344y;

    /* JADX INFO: renamed from: l */
    public final HandlerThread f47342l = new HandlerThread("MediaPlaybackService:Handler", 10);

    /* JADX INFO: renamed from: H */
    public final AtomicBoolean f47337H = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.apple.android.music.player.MediaPlaybackService$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class C13610a {
        public C13610a() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.MediaPlaybackService$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13611b extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            int i10 = MediaPlaybackService.f47336U;
        }
    }

    public MediaPlaybackService() {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        ExecutorC7857b.f26834b.getClass();
        this.f47341T = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C7865j.f26848b.mo6127v0(1, "MediaPlaybackService")).plus(new C13611b(InterfaceC4046D.a.f13735a)));
    }

    @Override // p196J4.AbstractServiceC2541A1, p196J4.AbstractServiceC2732k3
    /* JADX INFO: renamed from: f */
    public final AbstractServiceC2541A1.b mo4056f(C2767q2.e eVar) {
        return this.f47344y;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        String action;
        InterfaceC25705F interfaceC25705FM4590c;
        InterfaceC25705F interfaceC25705FM4590c2;
        AbstractServiceC2541A1.b bVar;
        InterfaceC25705F interfaceC25705FM4590c3;
        AbstractServiceC2541A1.b bVar2;
        InterfaceC25705F interfaceC25705FM4590c4;
        AbstractServiceC2541A1.b bVar3;
        InterfaceC25705F interfaceC25705FM4590c5;
        InterfaceC25705F interfaceC25705FM4590c6;
        C19981l.m26525g(msg, "msg");
        int i10 = msg.what;
        if (i10 != 1) {
            if (i10 != 4) {
                return false;
            }
            Object obj = msg.obj;
            C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.playback.controller.MediaPlayerController");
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
                        AbstractServiceC2541A1.b bVar4 = this.f47344y;
                        if (bVar4 != null && (interfaceC25705FM4590c2 = bVar4.m4590c()) != null) {
                            interfaceC25705FM4590c2.stop();
                        }
                        AbstractServiceC2541A1.b bVar5 = this.f47344y;
                        if (bVar5 != null && (interfaceC25705FM4590c = bVar5.m4590c()) != null) {
                            interfaceC25705FM4590c.mo4118l();
                        }
                        MediaPlayerContextFactory.createPlayerContext().clearData();
                        Handler handler = this.f47343x;
                        if (handler == null) {
                            C19981l.m26531m("serviceHandler");
                            throw null;
                        }
                        MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(handler);
                        C19981l.m26524f(mediaPlayerControllerCreateLocalController, "createLocalController(...)");
                        AbstractServiceC2541A1.b bVar6 = this.f47344y;
                        if (bVar6 != null) {
                            bVar6.m4592e(Bundle.EMPTY);
                        }
                        C13834m0 c13834m0 = this.f47340Q;
                        if (c13834m0 != null) {
                            C4101g.m6221c(c13834m0.f48285z, null, null, new C13633W(this, mediaPlayerControllerCreateLocalController, null), 3);
                            return true;
                        }
                        C19981l.m26531m("mediaSessionManager");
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
                            C13834m0 c13834m1 = this.f47340Q;
                            if (c13834m1 == null) {
                                C19981l.m26531m("mediaSessionManager");
                                throw null;
                            }
                            C7955f c7955f = c13834m1.f48268i;
                            if (c7955f != null) {
                                C13622Q c13622q = this.f47339M;
                                if (c13622q == null) {
                                    C19981l.m26531m("mediaPlaybackManager");
                                    throw null;
                                }
                                c7955f.removeListener(c13622q);
                            }
                            C13834m0 c13834m2 = this.f47340Q;
                            if (c13834m2 != null) {
                                C4101g.m6221c(c13834m2.f48285z, null, null, new C13874o0(string2, string, string3, string4, string5, c13834m2, string6, null), 3);
                                return true;
                            }
                            C19981l.m26531m("mediaSessionManager");
                            throw null;
                        }
                    }
                    break;
                case -724451086:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_RESET_CONTROLLER")) {
                        C13834m0 c13834m3 = this.f47340Q;
                        if (c13834m3 != null) {
                            C4101g.m6221c(c13834m3.f48285z, null, null, new C13631V(this, null), 3);
                            return true;
                        }
                        C19981l.m26531m("mediaSessionManager");
                        throw null;
                    }
                    break;
                case -244405541:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_REWIND_30") && (bVar = this.f47344y) != null && (interfaceC25705FM4590c3 = bVar.m4590c()) != null) {
                        long currentPosition = interfaceC25705FM4590c3.getCurrentPosition() - ((long) 30000);
                        if (0 >= currentPosition) {
                            currentPosition = 0;
                        }
                        interfaceC25705FM4590c3.seekTo(currentPosition);
                        return true;
                    }
                    break;
                case 422690120:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_STOP") && (bVar2 = this.f47344y) != null && (interfaceC25705FM4590c4 = bVar2.m4590c()) != null) {
                        interfaceC25705FM4590c4.stop();
                        return true;
                    }
                    break;
                case 1181998324:
                    if (action.equals("com.apple.android.music.playback.service.ACTION_FAST_FORWARD_30") && (bVar3 = this.f47344y) != null && (interfaceC25705FM4590c5 = bVar3.m4590c()) != null) {
                        interfaceC25705FM4590c5.seekTo(interfaceC25705FM4590c5.getCurrentPosition() + ((long) 30000));
                        return true;
                    }
                    break;
                case 1845489332:
                    if (action.equals("KILL_SERVICE")) {
                        AbstractServiceC2541A1.b bVar7 = this.f47344y;
                        if (bVar7 != null && (interfaceC25705FM4590c6 = bVar7.m4590c()) != null) {
                            interfaceC25705FM4590c6.stop();
                        }
                        new Handler(Looper.getMainLooper()).post(new RunnableC2730k1(this, 1));
                        return true;
                    }
                    break;
            }
        }
        return true;
    }

    @Override // p196J4.AbstractServiceC2541A1
    /* JADX INFO: renamed from: j */
    public final AbstractServiceC2541A1.b mo4056f(C2767q2.e eVar) {
        return this.f47344y;
    }

    @Override // p196J4.AbstractServiceC2732k3, androidx.lifecycle.ServiceC9136F, android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f47342l.start();
        this.f47343x = new Handler(this.f47342l.getLooper(), this);
        Handler handler = this.f47343x;
        if (handler == null) {
            C19981l.m26531m("serviceHandler");
            throw null;
        }
        this.f47340Q = new C13834m0(this, handler);
        C13834m0 c13834m0 = this.f47340Q;
        if (c13834m0 == null) {
            C19981l.m26531m("mediaSessionManager");
            throw null;
        }
        this.f47338L = new C13654e0(c13834m0);
        C13834m0 c13834m1 = this.f47340Q;
        if (c13834m1 == null) {
            C19981l.m26531m("mediaSessionManager");
            throw null;
        }
        Handler handler2 = this.f47343x;
        if (handler2 == null) {
            C19981l.m26531m("serviceHandler");
            throw null;
        }
        this.f47339M = new C13622Q(c13834m1, handler2);
        C13622Q c13622q = this.f47339M;
        if (c13622q == null) {
            C19981l.m26531m("mediaPlaybackManager");
            throw null;
        }
        C13654e0 c13654e0 = this.f47338L;
        if (c13654e0 == null) {
            C19981l.m26531m("mediaSessionCallbacks");
            throw null;
        }
        AbstractServiceC2541A1.b.a aVar = new AbstractServiceC2541A1.b.a(this, c13622q, c13654e0);
        aVar.f9047c = AppPermissionsTypeAdapter.VOICE_SEARCH_APP;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("com.apple.android.music.intent.showfullplayer", true);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        C19981l.m26524f(activity, "getActivity(...)");
        if (Build.VERSION.SDK_INT >= 31) {
            C1255m.m2200n(activity.isActivity());
        }
        aVar.f9049e = activity;
        C1255m.m2211y(!aVar.f8080n);
        aVar.f8080n = true;
        Object obj = C2767q2.f9042b;
        int iIntValue = C2572G2.f8163F.get().intValue();
        InterfaceC0524g interfaceC0524g = aVar.f9052h;
        if (interfaceC0524g == null) {
            C1252j.a aVar2 = new C1252j.a(aVar.f9045a);
            aVar2.f3760b = iIntValue;
            aVar2.f3761c = true;
            aVar.f9052h = new C1252j(aVar2);
        } else {
            aVar.f9052h = new C2823z4(interfaceC0524g, iIntValue);
        }
        aVar.f9052h = new C2692e(aVar.f9052h);
        AbstractServiceC2541A1.b bVar = new AbstractServiceC2541A1.b(aVar.f9045a, aVar.f9047c, aVar.f9046b, aVar.f9049e, aVar.f9054j, aVar.f9055k, aVar.f9056l, aVar.f9048d, aVar.f9050f, aVar.f9051g, aVar.f9052h, aVar.f9053i, aVar.f9057m);
        Boolean bool = Boolean.TRUE;
        bVar.m4592e(C22902c.m29230a(new Pair("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", bool), new Pair("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", bool)));
        this.f47344y = bVar;
        C13610a c13610a = new C13610a();
        synchronized (this.f8773b) {
            this.f8779h = c13610a;
        }
        C13834m0 c13834m2 = this.f47340Q;
        if (c13834m2 == null) {
            C19981l.m26531m("mediaSessionManager");
            throw null;
        }
        c13834m2.f48261b = this.f47344y;
        C13622Q c13622q2 = this.f47339M;
        if (c13622q2 == null) {
            C19981l.m26531m("mediaPlaybackManager");
            throw null;
        }
        C13834m0 c13834m3 = c13622q2.f47372a;
        c13834m3.f48267h.addListener(c13622q2);
        c13834m3.f48272m.add(c13622q2);
        Handler handler3 = this.f47343x;
        if (handler3 == null) {
            C19981l.m26531m("serviceHandler");
            throw null;
        }
        C13834m0 c13834m4 = this.f47340Q;
        if (c13834m4 == null) {
            C19981l.m26531m("mediaSessionManager");
            throw null;
        }
        handler3.obtainMessage(4, c13834m4.f48267h).sendToTarget();
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            C6675d.m9037b();
        }
    }

    @Override // p196J4.AbstractServiceC2732k3, androidx.lifecycle.ServiceC9136F, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (this.f47337H.compareAndSet(false, true)) {
            C4054H.m6145d(this.f47341T, null);
            AbstractServiceC2541A1.b bVar = this.f47344y;
            if (bVar != null) {
                try {
                    synchronized (C2767q2.f9042b) {
                        C2767q2.f9043c.remove(bVar.f9044a.f8176i);
                    }
                    bVar.f9044a.m4234y();
                } catch (Exception unused) {
                }
            }
            this.f47344y = null;
            C13834m0 c13834m0 = this.f47340Q;
            if (c13834m0 != null) {
                C13635X.m17273a().m17275c(null);
                Iterator it = ((ArrayList) c13834m0.f48269j.f12643b).iterator();
                while (it.hasNext()) {
                    ((AbstractC13594F0) it.next()).getClass();
                }
                C10309b c10309b = c13834m0.f48264e;
                if (c10309b != null) {
                    C13834m0.b bVar2 = c13834m0.f48265f;
                    if (bVar2 != null) {
                        c10309b.m14784f(bVar2);
                    }
                    C13834m0.a aVar = c13834m0.f48266g;
                    if (aVar != null) {
                        c10309b.m14783c().m14806e(aVar, C10312e.class);
                    }
                }
                c13834m0.f48267h.removeListener(c13834m0.f48270k);
                c13834m0.f48267h.stop();
                c13834m0.f48267h.release();
                c13834m0.f48273n.m317d();
                C4054H.m6145d(c13834m0.f48283x, null);
                C4054H.m6145d(c13834m0.f48285z, null);
            }
            C13622Q c13622q = this.f47339M;
            if (c13622q != null) {
                C4054H.m6145d(c13622q.f47380i, null);
                C4054H.m6145d(c13622q.f47379h, null);
                C13834m0 c13834m1 = c13622q.f47372a;
                c13834m1.f48267h.setTimedTextOutputHandler(null, null);
                c13834m1.f48267h.removeListener(c13622q);
                c13834m1.f48272m.remove(c13622q);
            }
            C13654e0 c13654e0 = this.f47338L;
            if (c13654e0 != null) {
                C4054H.m6145d(c13654e0.f47647c, null);
            }
            this.f47342l.quitSafely();
        }
    }

    @Override // p196J4.AbstractServiceC2732k3, android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        Objects.toString(intent);
        Handler handler = this.f47343x;
        if (handler != null) {
            handler.obtainMessage(1, intent).sendToTarget();
            return 1;
        }
        C19981l.m26531m("serviceHandler");
        throw null;
    }

    @Override // p196J4.AbstractServiceC2732k3, android.app.Service
    public final void onTaskRemoved(Intent intent) {
        Objects.toString(intent);
        C13834m0 c13834m0 = this.f47340Q;
        if (c13834m0 == null) {
            C19981l.m26531m("mediaSessionManager");
            throw null;
        }
        if (c13834m0.f48267h instanceof CastMediaPlayerController) {
            return;
        }
        Handler handler = this.f47343x;
        if (handler != null) {
            handler.post(new RunnableC3164L(this, 2));
        } else {
            C19981l.m26531m("serviceHandler");
            throw null;
        }
    }
}
