package com.apple.android.music;

import H.C1151a;
import J4.C1480w1;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C2925x;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.figarometrics.events.EnterEvent;
import com.apple.android.music.figarometrics.events.ExitEvent;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.fragment.AbstractC3918m;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.storeapi.stores.StoreExtensionsKt;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import com.apple.android.music.utils.C4147f;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4171r0;
import com.apple.android.music.utils.C4172s;
import com.apple.android.music.utils.RunnableC4183x0;
import com.apple.mediaservices.amsfacade.MetricsClientId;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;
import p202ja.C5141t0;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AMApplicationObserver extends BroadcastReceiver implements androidx.lifecycle.A, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f37857h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.N f37859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f37863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ah.a f37864g = new Ah.a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends N8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f37865a = new a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // N8.b, N8.q
        public final String getRefApp() {
            kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
            f10.f62969a = "";
            return (String) f10.f62969a;
        }

        @Override // N8.b, N8.q
        public final String getRefUrl() {
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37866a;

        static {
            int[] iArr = new int[AbstractC2922u.a.values().length];
            try {
                iArr[AbstractC2922u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC2922u.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC2922u.a.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC2922u.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC2922u.a.ON_DESTROY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f37866a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$initiateLoggedInState$1", f = "AMApplicationObserver.kt", l = {BR.warningMessage}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37867a;

        public c() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f37867a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f37867a = 1;
                aVar2.getClass();
                if (Qb.a.d(aVar2, true, this, 2) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$initiateLoggedInState$2", f = "AMApplicationObserver.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public d() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            C5143u0.f60961a.getClass();
            if (((Boolean) C5143u0.j().d(C5143u0.f60965e, Boolean.TRUE)).booleanValue()) {
                new RunnableC4183x0().run();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            boolean z10 = AMApplicationObserver.f37857h;
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            if (firebaseCrashlytics != null) {
                firebaseCrashlytics.recordException(th2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$onAppCreatedOrForegrounded$2", f = "AMApplicationObserver.kt", l = {BR.isCollaborative, BR.isDarkBackground}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37868a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<T> f37870a = new a<>();

            @Override // Dh.e
            public final void accept(Object obj) {
                p434v6.b contextEvent = (p434v6.b) obj;
                kotlin.jvm.internal.l.g(contextEvent, "contextEvent");
                SVMediaError sVMediaError = contextEvent.f77400a;
                byte[] bArr = contextEvent.f77401b;
                boolean z10 = AMApplicationObserver.f37857h;
                Objects.toString(sVMediaError);
                if (sVMediaError.code() != SVMediaError.a.NoError || bArr.length == 0) {
                    return;
                }
                int i10 = com.apple.android.music.medialibrary.b.f45411a;
                synchronized (com.apple.android.music.medialibrary.b.class) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    Context contextA = AppleMusicApplication.a.a();
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = contextA.openFileOutput("context.tmp", 0);
                        try {
                            fileOutputStreamOpenFileOutput.write(Base64.encode(bArr, 0));
                            Unit unit = Unit.f62964a;
                            fileOutputStreamOpenFileOutput.close();
                            if (!new File(contextA.getFilesDir(), "context.tmp").renameTo(new File(contextA.getFilesDir(), "context"))) {
                                throw new IOException("Failed to rename temp file to context");
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                Bd.c.g(fileOutputStreamOpenFileOutput, th2);
                                throw th3;
                            }
                        }
                    } catch (Exception unused) {
                        contextA.deleteFile("context.tmp");
                    }
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Dh.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b<T> f37871a = new b<>();

            @Override // Dh.e
            public final void accept(Object obj) {
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                F9.o.e();
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$onAppCreatedOrForegrounded$2$foregroundCount$1", f = "AMApplicationObserver.kt", l = {}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Integer>, Object> {
            public c() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Integer> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                C5107c.f60731a.getClass();
                return new Integer(((Number) C5107c.f().d(C5107c.f60741f, 0)).intValue());
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AMApplicationObserver.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0077  */
        /* JADX WARN: Code duplicated, block: B:24:0x0079  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:45:0x0107  */
        /* JADX WARN: Code duplicated, block: B:51:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
        
            if (r6 == r0) goto L17;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:45:0x0107, please report this as an issue */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.AMApplicationObserver.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AMApplicationObserver$onReceive$1", f = "AMApplicationObserver.kt", l = {658}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37872a;

        public g() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f37872a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                MediaApiRepositoryHolder.Companion companion = MediaApiRepositoryHolder.INSTANCE;
                this.f37872a = 1;
                if (companion.clear(this) == aVar) {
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

    public AMApplicationObserver(Context context, androidx.lifecycle.N n10) {
        this.f37858a = context;
        this.f37859b = n10;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX WARN: Code duplicated, block: B:65:0x01de  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object a(AMApplicationObserver aMApplicationObserver, p150gi.c cVar) throws Throwable {
        C3255c c3255c;
        boolean z10;
        Context context;
        boolean zE;
        Xj.b bVar;
        androidx.lifecycle.N n10;
        AMApplicationObserver aMApplicationObserver2;
        p243lb.b bVarE;
        aMApplicationObserver.getClass();
        if (cVar instanceof C3255c) {
            c3255c = (C3255c) cVar;
            int i10 = c3255c.f38399e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3255c.f38399e = i10 - Integer.MIN_VALUE;
            } else {
                c3255c = new C3255c(aMApplicationObserver, cVar);
            }
        } else {
            c3255c = new C3255c(aMApplicationObserver, cVar);
        }
        Object objD = c3255c.f38397c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3255c.f38399e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    aMApplicationObserver = c3255c.f38396b;
                    aMApplicationObserver2 = c3255c.f38395a;
                    p020ai.r.b(objD);
                } else if (i11 == 2) {
                    aMApplicationObserver = c3255c.f38395a;
                    p020ai.r.b(objD);
                    p263mc.O o10 = p263mc.O.f65263a;
                    Context context2 = aMApplicationObserver.f37858a;
                    o10.getClass();
                    p263mc.O.p(context2);
                    if (C1151a.b() == null) {
                        R6.b.f("AMApplicationObserver", "Initiate App: Bag Config is null - refetching the bag", false);
                        bVarE = D1.v.e();
                        c3255c.f38395a = aMApplicationObserver;
                        c3255c.f38396b = null;
                        c3255c.f38399e = 3;
                        if (p243lb.b.b(bVarE, null, c3255c, 3) == aVar) {
                            return aVar;
                        }
                    }
                    c3255c.f38395a = aMApplicationObserver;
                    c3255c.f38396b = null;
                    c3255c.f38399e = 4;
                    if (aMApplicationObserver.f(c3255c) == aVar) {
                        return aVar;
                    }
                } else if (i11 == 3) {
                    aMApplicationObserver = c3255c.f38395a;
                    p020ai.r.b(objD);
                    c3255c.f38395a = aMApplicationObserver;
                    c3255c.f38396b = null;
                    c3255c.f38399e = 4;
                    if (aMApplicationObserver.f(c3255c) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aMApplicationObserver = c3255c.f38395a;
                    p020ai.r.b(objD);
                }
                z10 = aMApplicationObserver.f37861d;
                context = aMApplicationObserver.f37858a;
                if (z10) {
                    if (FirebaseCrashlytics.getInstance().isCrashlyticsCollectionEnabled()) {
                        C1699g.c(Nj.H.a(Nj.Y.f13596a), null, null, new C3588f(aMApplicationObserver, null), 3);
                    }
                    zE = Gj.w.E(D1.v.e().k(), AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId(), false);
                    if (aMApplicationObserver.f37862e == 0) {
                        C5107c.j(true);
                    } else if ((zE || context.getResources().getBoolean(R.bool.show_whatsnew_china)) && context.getResources().getBoolean(R.bool.version_whats_new_show)) {
                        C5107c.j(false);
                    } else {
                        C5107c.j(true);
                    }
                    new C4147f(context).a();
                    p202ja.J.f60481a.getClass();
                    p202ja.J.g().h(p202ja.J.f60486f, Boolean.TRUE);
                    Qb.a.f15781a.getClass();
                    if (Qb.a.j()) {
                        FirebaseMessaging.getInstance().getToken().f(new J4.S(new M0.s(aMApplicationObserver, 3), 5));
                    }
                    p202ja.T.f(AppPermissionsTypeAdapter.CHROMECAST_APP, null);
                    p202ja.T.f60556a.getClass();
                    String TAG = p202ja.T.f60557b;
                    kotlin.jvm.internal.l.f(TAG, "TAG");
                    Xj.c cVar2 = Nj.Y.f13596a;
                    bVar = Xj.b.f26480b;
                    com.apple.android.music.utils.H.a(TAG, bVar, new p202ja.N("key_music_user_token", null, null));
                    long millis = TimeUnit.MINUTES.toMillis(2L) + System.currentTimeMillis();
                    long millis2 = TimeUnit.DAYS.toMillis(10L) + System.currentTimeMillis();
                    String.format("showInAppReviewDialog() upgrade, next review date debug: %s , release: %s", Arrays.copyOf(new Object[]{Bj.a.c(millis), Bj.a.c(millis2)}, 2));
                    C5107c.f60736c0 = Long.valueOf(millis2);
                    C5107c.f60731a.getClass();
                    C5107c.f().h(C5107c.f60721Q, Long.valueOf(millis2));
                    C4172s c4172sA = C4172s.f51405c.a();
                    C4172s.a auditSource = C4172s.a.ON_APP_UPGRADE;
                    kotlin.jvm.internal.l.g(auditSource, "auditSource");
                    c4172sA.f(auditSource, -1L, true);
                    n10 = aMApplicationObserver.f37859b;
                    if (n10 != null) {
                        C1699g.c(E.a.g(n10), bVar.plus(new C3603h(Nj.D.a.f13561a)), null, new C3606i(2, null), 2);
                    }
                }
                if (A.b.g()) {
                    aMApplicationObserver.c();
                }
                p144gc.d.d().getClass();
                boolean zH = p144gc.d.h(context);
                C5143u0.f60984z = Boolean.valueOf(zH);
                C5143u0.f60961a.getClass();
                C5143u0.j().h(C5143u0.f60974o, Boolean.valueOf(zH));
                MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                kotlin.jvm.internal.l.f(mediaPlaybackPreferences, "getInstance(...)");
                mediaPlaybackPreferences.setCellularDataSaverEnabled(zH);
                mediaPlaybackPreferences.setDebugIsBuild(false);
                aMApplicationObserver.f37860c = true;
                return Unit.f62964a;
            }
            p020ai.r.b(objD);
            c3255c.f38395a = aMApplicationObserver;
            c3255c.f38396b = aMApplicationObserver;
            c3255c.f38399e = 1;
            objD = aMApplicationObserver.d(c3255c);
            if (objD == aVar) {
                return aVar;
            }
            aMApplicationObserver2 = aMApplicationObserver;
            aMApplicationObserver.f37861d = ((Boolean) objD).booleanValue();
            if (aMApplicationObserver2.f37861d) {
                MediaApiRepositoryHolder.Companion companion = MediaApiRepositoryHolder.INSTANCE;
                c3255c.f38395a = aMApplicationObserver2;
                c3255c.f38396b = null;
                c3255c.f38399e = 2;
                if (companion.clear(c3255c) == aVar) {
                    return aVar;
                }
                aMApplicationObserver = aMApplicationObserver2;
                p263mc.O o11 = p263mc.O.f65263a;
                Context context3 = aMApplicationObserver.f37858a;
                o11.getClass();
                p263mc.O.p(context3);
            } else {
                aMApplicationObserver = aMApplicationObserver2;
            }
            if (C1151a.b() == null) {
                R6.b.f("AMApplicationObserver", "Initiate App: Bag Config is null - refetching the bag", false);
                bVarE = D1.v.e();
                c3255c.f38395a = aMApplicationObserver;
                c3255c.f38396b = null;
                c3255c.f38399e = 3;
                if (p243lb.b.b(bVarE, null, c3255c, 3) == aVar) {
                    return aVar;
                }
            }
        } catch (Exception unused) {
            Nj.K.c(Log.e("AMApplicationObserver", "Failed to get the bag."));
        }
        c3255c.f38395a = aMApplicationObserver;
        c3255c.f38396b = null;
        c3255c.f38399e = 4;
        if (aMApplicationObserver.f(c3255c) == aVar) {
            return aVar;
        }
        z10 = aMApplicationObserver.f37861d;
        context = aMApplicationObserver.f37858a;
        if (z10) {
            if (FirebaseCrashlytics.getInstance().isCrashlyticsCollectionEnabled()) {
                C1699g.c(Nj.H.a(Nj.Y.f13596a), null, null, new C3588f(aMApplicationObserver, null), 3);
            }
            zE = Gj.w.E(D1.v.e().k(), AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId(), false);
            if (aMApplicationObserver.f37862e == 0) {
                C5107c.j(true);
            } else if (zE) {
                C5107c.j(false);
            } else {
                C5107c.j(false);
            }
            new C4147f(context).a();
            p202ja.J.f60481a.getClass();
            p202ja.J.g().h(p202ja.J.f60486f, Boolean.TRUE);
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                FirebaseMessaging.getInstance().getToken().f(new J4.S(new M0.s(aMApplicationObserver, 3), 5));
            }
            p202ja.T.f(AppPermissionsTypeAdapter.CHROMECAST_APP, null);
            p202ja.T.f60556a.getClass();
            String TAG2 = p202ja.T.f60557b;
            kotlin.jvm.internal.l.f(TAG2, "TAG");
            Xj.c cVar3 = Nj.Y.f13596a;
            bVar = Xj.b.f26480b;
            com.apple.android.music.utils.H.a(TAG2, bVar, new p202ja.N("key_music_user_token", null, null));
            long millis3 = TimeUnit.MINUTES.toMillis(2L) + System.currentTimeMillis();
            long millis4 = TimeUnit.DAYS.toMillis(10L) + System.currentTimeMillis();
            String.format("showInAppReviewDialog() upgrade, next review date debug: %s , release: %s", Arrays.copyOf(new Object[]{Bj.a.c(millis3), Bj.a.c(millis4)}, 2));
            C5107c.f60736c0 = Long.valueOf(millis4);
            C5107c.f60731a.getClass();
            C5107c.f().h(C5107c.f60721Q, Long.valueOf(millis4));
            C4172s c4172sA2 = C4172s.f51405c.a();
            C4172s.a auditSource2 = C4172s.a.ON_APP_UPGRADE;
            kotlin.jvm.internal.l.g(auditSource2, "auditSource");
            c4172sA2.f(auditSource2, -1L, true);
            n10 = aMApplicationObserver.f37859b;
            if (n10 != null) {
                C1699g.c(E.a.g(n10), bVar.plus(new C3603h(Nj.D.a.f13561a)), null, new C3606i(2, null), 2);
            }
        }
        if (A.b.g()) {
            aMApplicationObserver.c();
        }
        p144gc.d.d().getClass();
        boolean zH2 = p144gc.d.h(context);
        C5143u0.f60984z = Boolean.valueOf(zH2);
        C5143u0.f60961a.getClass();
        C5143u0.j().h(C5143u0.f60974o, Boolean.valueOf(zH2));
        MediaPlaybackPreferences mediaPlaybackPreferences2 = MediaPlaybackPreferences.getInstance();
        kotlin.jvm.internal.l.f(mediaPlaybackPreferences2, "getInstance(...)");
        mediaPlaybackPreferences2.setCellularDataSaverEnabled(zH2);
        mediaPlaybackPreferences2.setDebugIsBuild(false);
        aMApplicationObserver.f37860c = true;
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(p150gi.c cVar) throws Throwable {
        C3249a c3249a;
        AMApplicationObserver aMApplicationObserver;
        StringBuilder sb2;
        Context context = this.f37858a;
        if (cVar instanceof C3249a) {
            c3249a = (C3249a) cVar;
            int i10 = c3249a.f38280e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3249a.f38280e = i10 - Integer.MIN_VALUE;
            } else {
                c3249a = new C3249a(this, cVar);
            }
        } else {
            c3249a = new C3249a(this, cVar);
        }
        Object obj = c3249a.f38278c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3249a.f38280e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (R6.b.f16945b != null) {
                return Unit.f62964a;
            }
            StringBuilder sb3 = new StringBuilder();
            Oc.c.h();
            String str = Build.BRAND;
            String str2 = Build.MANUFACTURER;
            if (str == null) {
                kotlin.jvm.internal.l.d(str2);
                str = str2;
            }
            sb3.append(str);
            sb3.append(" / ");
            sb3.append(Oc.c.h().c());
            sb3.append(" – Android ");
            sb3.append(Build.VERSION.RELEASE);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                sb3.append(" – Apple Music Version " + packageInfo.versionName + " / " + packageInfo.getLongVersionCode());
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
            }
            Xj.c cVar2 = Nj.Y.f13596a;
            Xj.b bVar = Xj.b.f26480b;
            C3252b c3252b = new C3252b(2, null);
            c3249a.f38276a = this;
            c3249a.f38277b = sb3;
            c3249a.f38280e = 1;
            Object objF = C1699g.f(bVar, c3252b, c3249a);
            if (objF == aVar) {
                return aVar;
            }
            aMApplicationObserver = this;
            sb2 = sb3;
            obj = objF;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb2 = c3249a.f38277b;
            aMApplicationObserver = c3249a.f38276a;
            p020ai.r.b(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String string = sb2.toString();
        if (R6.b.f16945b == null) {
            R6.b.f16945b = new W6.a();
        }
        R6.b.f16946c = string;
        R6.b.f16947d = zBooleanValue;
        S6.a aVar2 = new S6.a(aMApplicationObserver.f37858a);
        W6.a aVar3 = R6.b.f16945b;
        if (aVar3 != null) {
            Oh.f fVar = Wh.a.f25062c;
            ((Xh.a) aVar3.f24791a).l(fVar).i(fVar).d(aVar2);
        }
        R6.b.f("AMApplicationObserver", "onCreate: AMLog initialization", false);
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    public final void c() {
        Context context = this.f37858a;
        p202ja.U.b(context);
        if (this.f37861d) {
            C4153i.A(context, p202ja.U.c());
            Xj.c cVar = Nj.Y.f13596a;
            com.apple.android.music.utils.H.a("AMApplicationObserver", Uj.q.f22955a, new c(2, null));
            p202ja.T0.l(p202ja.T0.i());
        } else {
            Qb.a.f15781a.getClass();
            if (!Qb.a.h()) {
                C4153i.A(context, p202ja.U.c());
                Xj.c cVar2 = Nj.Y.f13596a;
                com.apple.android.music.utils.H.a("AMApplicationObserver", Uj.q.f22955a, new c(2, null));
                p202ja.T0.l(p202ja.T0.i());
            }
        }
        p419ua.c.f76507d.b();
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        if (!mediaPlaybackPreferences.isEqualizerSupportChecked()) {
            AtomicInteger atomicInteger = p419ua.a.f76503d;
            if (new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL").resolveActivity(((Context) Oc.c.h().a().f2301a).getPackageManager()) == null) {
                p080dc.c.c(new p419ua.b(C1480w1.d("No Equalizer support for ", Build.MANUFACTURER, " Model: ", Build.MODEL)));
            }
            mediaPlaybackPreferences.setEqualizerSupportChecked(true);
        }
        PushNotificationsHandler.checkNotificationsSettingsInSync();
        Xj.c cVar3 = Nj.Y.f13596a;
        com.apple.android.music.utils.H.a("AMApplicationObserver", Xj.b.f26480b, new d(2, null));
        com.apple.android.music.download.controller.a.q(p398t8.e.f76164b.a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(p150gi.c cVar) throws Throwable {
        C3571d c3571d;
        AMApplicationObserver aMApplicationObserver;
        PackageInfo packageInfo;
        Context context = this.f37858a;
        if (cVar instanceof C3571d) {
            c3571d = (C3571d) cVar;
            int i10 = c3571d.f42975e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3571d.f42975e = i10 - Integer.MIN_VALUE;
            } else {
                c3571d = new C3571d(this, cVar);
            }
        } else {
            c3571d = new C3571d(this, cVar);
        }
        Object obj = c3571d.f42973c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3571d.f42975e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                Xj.c cVar2 = Nj.Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                C3585e c3585e = new C3585e(2, null);
                c3571d.f42971a = this;
                c3571d.f42972b = packageInfo2;
                c3571d.f42975e = 1;
                Object objF = C1699g.f(bVar, c3585e, c3571d);
                if (objF == aVar) {
                    return aVar;
                }
                aMApplicationObserver = this;
                packageInfo = packageInfo2;
                obj = objF;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                packageInfo = c3571d.f42972b;
                aMApplicationObserver = c3571d.f42971a;
                p020ai.r.b(obj);
            }
            long jLongValue = ((Number) obj).longValue();
            long longVersionCode = packageInfo.getLongVersionCode();
            R6.b.f("AMApplicationObserver", "IsVersionUpgrade:, currentVersion: " + jLongValue + ", incomingVersion: " + longVersionCode, false);
            aMApplicationObserver.f37862e = jLongValue;
            C5107c.f60731a.getClass();
            C5107c.f().h(C5107c.f60745h, Long.valueOf(jLongValue));
            C5107c.f().h(C5107c.f60747i, Long.valueOf(longVersionCode));
            if (longVersionCode <= jLongValue) {
                p202ja.J.f60481a.getClass();
                p202ja.J.g().h(p202ja.J.f60489i, Boolean.FALSE);
                return Boolean.FALSE;
            }
            if (jLongValue > 0) {
                p202ja.J.f60481a.getClass();
                p202ja.J.g().h(p202ja.J.f60489i, Boolean.TRUE);
            }
            return Boolean.TRUE;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void e() {
        if (this.f37860c && !p202ja.h1.b()) {
            a aVar = a.f37865a;
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            N8.j.c().d(new EnterEvent(aVar, null, EnterEvent.EnterType.taskSwitch));
        }
        Context context = (Context) Oc.c.h().a().f2301a;
        androidx.lifecycle.H aVar2 = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new p427v.a() : new p427v.b(context);
        androidx.lifecycle.N n10 = androidx.lifecycle.N.f31455h;
        aVar2.observe(n10, new AMApplicationObserver$sam$androidx_lifecycle_Observer$0(new Bc.a(2)));
        MetricsClientId.INSTANCE.refresh(E.a.g(n10));
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(Nj.H.a(Uj.q.f22955a.plus(new e(Nj.D.a.f13561a))), null, null, new f(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        if (r6.b(r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(p150gi.c r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.C3609j
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.j r0 = (com.apple.android.music.C3609j) r0
            int r1 = r0.f43591d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43591d = r1
            goto L18
        L13:
            com.apple.android.music.j r0 = new com.apple.android.music.j
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f43589b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f43591d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r7)
            goto L70
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            com.apple.android.music.AMApplicationObserver r6 = r0.f43588a
            p020ai.r.b(r7)
            goto L53
        L39:
            p020ai.r.b(r7)
            p201j9.a.C0720a.a()
            Xj.c r7 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            com.apple.android.music.k r2 = new com.apple.android.music.k
            r2.<init>(r4, r3)
            r0.f43588a = r6
            r0.f43591d = r5
            java.lang.Object r7 = Nj.C1699g.f(r7, r2, r0)
            if (r7 != r1) goto L53
            goto L6f
        L53:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L73
            com.google.firebase.crashlytics.FirebaseCrashlytics r7 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r7.setCrashlyticsCollectionEnabled(r5)
            com.apple.android.mediaservices.javanative.common.AndroidMediaServices.SVMediaServices.init()
            r0.f43588a = r3
            r0.f43591d = r4
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L73:
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r7 = 0
            r6.setCrashlyticsCollectionEnabled(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.AMApplicationObserver.f(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C c10, AbstractC2922u.a aVar) {
        androidx.lifecycle.D d10;
        AbstractC2922u.b bVarA = aVar.a();
        aVar.name();
        Objects.toString(bVarA);
        int i10 = b.f37866a[aVar.ordinal()];
        if (i10 == 1) {
            e();
            return;
        }
        if (i10 == 2) {
            P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.APP_BACKGROUND, null));
            Pair<Long, Long> pairA = C4171r0.a("Background");
            Object obj = pairA.first;
            Object obj2 = pairA.second;
            Objects.toString(obj);
            Objects.toString(obj2);
            f37857h = true;
            p358r8.a.f74842a.getClass();
            InterfaceC1721r0 interfaceC1721r0 = p358r8.a.f74843b;
            if (interfaceC1721r0 != null) {
                interfaceC1721r0.a(null);
            }
            p263mc.O.f65263a.getClass();
            p263mc.O.l();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.c().f37889x.d();
            Nj.J0 j10 = Xa.h.f26126c;
            if (j10 != null) {
                j10.a(null);
            }
            Hh.f fVar = Xa.h.f26128e;
            if (fVar != null) {
                Eh.b.a(fVar);
            }
            this.f37864g.d();
            while (true) {
                LinkedList linkedList = AbstractC3918m.f46806Y;
                if (linkedList.isEmpty()) {
                    break;
                } else {
                    ((SurfaceTexture) linkedList.remove()).release();
                }
            }
            while (true) {
                LinkedList linkedList2 = PlayerMainFragment.f46633k0;
                if (linkedList2.isEmpty()) {
                    break;
                } else {
                    ((SurfaceTexture) linkedList2.remove()).release();
                }
            }
            if (!p202ja.h1.b()) {
                a aVar2 = a.f37865a;
                if (com.apple.android.music.metrics.b.p(aVar2).getF48986g0()) {
                    N8.j.c().d(new ExitEvent(aVar2, ExitEvent.ExitType.taskSwitch, null));
                }
            }
            AtomicReference<Boolean> atomicReference = p202ja.h1.f60832g;
            Boolean bool = Boolean.FALSE;
            atomicReference.set(bool);
            p202ja.h1.c().h(p202ja.h1.f60830e, bool);
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            N8.j jVarC = N8.j.c();
            jVarC.getClass();
            if (!N8.m.f13294h && !N8.m.f13293g) {
                N8.j.f13274n = true;
                jVarC.f13277a.submit(jVarC.f13282f);
            }
            N8.j jVarC2 = N8.j.c();
            jVarC2.getClass();
            jVarC2.f13277a.schedule(jVarC2.f13283g, 1000L, TimeUnit.MILLISECONDS);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    AbstractC2922u.b bVarA2 = aVar.a();
                    aVar.name();
                    Objects.toString(bVarA2);
                    return;
                }
                androidx.lifecycle.N n10 = this.f37859b;
                if (n10 != null && (d10 = n10.f31461f) != null) {
                    d10.d(this);
                }
                GoogleBillingUIInterface.INSTANCE.getInstance().endConnection();
                this.f37864g.dispose();
                this.f37859b = null;
                return;
            }
            return;
        }
        Pair<Long, Long> pairA2 = C4171r0.a("Foreground");
        Object obj3 = pairA2.first;
        Object obj4 = pairA2.second;
        Objects.toString(obj3);
        Objects.toString(obj4);
        if (f37857h) {
            e();
            f37857h = false;
        } else {
            com.apple.android.music.metrics.f.f().f45424q.set(true);
            MetricsClientId metricsClientId = MetricsClientId.INSTANCE;
            if (metricsClientId.getCachedId() == null) {
                metricsClientId.refresh(E.a.g(androidx.lifecycle.N.f31455h));
            }
            if (this.f37861d) {
                StoreExtensionsKt.removeCookieByName(D1.v.e().e(), "itfe");
                C5107c c5107c = C5107c.f60731a;
                p202ja.B b10 = p202ja.B.f60375a;
                Boolean bool2 = Boolean.FALSE;
                p202ja.B.f60374B = bool2;
                p202ja.B.b().h(p202ja.B.f60377c, bool2);
                p202ja.B.b().h(p202ja.B.f60376b, bool2);
                p202ja.B.b().h(p202ja.B.f60379e, bool2);
                p202ja.B.b().h(p202ja.B.f60384j, bool2);
                p202ja.B.b().h(p202ja.B.f60398z, bool2);
                p202ja.B.b().h(p202ja.B.f60373A, bool2);
                p202ja.B.b().h(p202ja.B.f60394u, "Production");
                p202ja.B.b().h(p202ja.B.w, bool2);
                p202ja.B.b().h(p202ja.B.f60396x, bool2);
                p202ja.B.b().h(p202ja.B.f60391r, bool2);
                p202ja.B.b().h(p202ja.B.f60383i, bool2);
                p202ja.B.b().h(p202ja.B.f60385k, bool2);
                p202ja.B.b().h(p202ja.B.l, bool2);
                p202ja.B.b().h(p202ja.B.f60388o, "5");
                p202ja.B.b().h(p202ja.B.f60390q, bool2);
                p202ja.B.b().h(p202ja.B.f60389p, bool2);
                p202ja.B.b().h(p202ja.B.f60387n, bool2);
                p202ja.B.b().h(p202ja.B.f60397y, bool2);
                p202ja.B.b().h(p202ja.B.f60378d, null);
                p202ja.B.b().h(p202ja.B.f60392s, p202ja.B.f60393t);
                p202ja.B.b().h(p202ja.B.f60386m, "");
                p202ja.a1.f60659a.getClass();
                p202ja.a1.j().h(p202ja.a1.l, bool2);
                C5107c.f60731a.getClass();
                C5107c.f().h(C5107c.f60718N, bool2);
                p202ja.Y.f60604a.getClass();
                p202ja.E0 e0J = p202ja.Y.j();
                Boolean bool3 = Boolean.TRUE;
                e0J.h(p202ja.Y.f60607d, bool3);
                p202ja.M0.f60526a.getClass();
                p202ja.M0.c().h(p202ja.M0.f60527b, bool2);
                C5141t0 c5141t0 = C5141t0.f60939a;
                C5141t0.a().h(C5141t0.f60942d, bool3);
                p202ja.Y.j().h(p202ja.Y.f60609f, bool2);
                MediaPlaybackPreferences.getInstance().clearDebugPreferences();
            } else {
                p202ja.B b11 = p202ja.B.f60375a;
                if (((Boolean) p202ja.B.b().d(p202ja.B.f60385k, Boolean.FALSE)).booleanValue()) {
                    StoreExtensionsKt.removeCookieByName(D1.v.e().e(), "itfe");
                    C5107c c5107c2 = C5107c.f60731a;
                    p202ja.B b12 = p202ja.B.f60375a;
                    Boolean bool4 = Boolean.FALSE;
                    p202ja.B.f60374B = bool4;
                    p202ja.B.b().h(p202ja.B.f60377c, bool4);
                    p202ja.B.b().h(p202ja.B.f60376b, bool4);
                    p202ja.B.b().h(p202ja.B.f60379e, bool4);
                    p202ja.B.b().h(p202ja.B.f60384j, bool4);
                    p202ja.B.b().h(p202ja.B.f60398z, bool4);
                    p202ja.B.b().h(p202ja.B.f60373A, bool4);
                    p202ja.B.b().h(p202ja.B.f60394u, "Production");
                    p202ja.B.b().h(p202ja.B.w, bool4);
                    p202ja.B.b().h(p202ja.B.f60396x, bool4);
                    p202ja.B.b().h(p202ja.B.f60391r, bool4);
                    p202ja.B.b().h(p202ja.B.f60383i, bool4);
                    p202ja.B.b().h(p202ja.B.f60385k, bool4);
                    p202ja.B.b().h(p202ja.B.l, bool4);
                    p202ja.B.b().h(p202ja.B.f60388o, "5");
                    p202ja.B.b().h(p202ja.B.f60390q, bool4);
                    p202ja.B.b().h(p202ja.B.f60389p, bool4);
                    p202ja.B.b().h(p202ja.B.f60387n, bool4);
                    p202ja.B.b().h(p202ja.B.f60397y, bool4);
                    p202ja.B.b().h(p202ja.B.f60378d, null);
                    p202ja.B.b().h(p202ja.B.f60392s, p202ja.B.f60393t);
                    p202ja.B.b().h(p202ja.B.f60386m, "");
                    p202ja.a1.f60659a.getClass();
                    p202ja.a1.j().h(p202ja.a1.l, bool4);
                    C5107c.f60731a.getClass();
                    C5107c.f().h(C5107c.f60718N, bool4);
                    p202ja.Y.f60604a.getClass();
                    p202ja.E0 e0J2 = p202ja.Y.j();
                    Boolean bool5 = Boolean.TRUE;
                    e0J2.h(p202ja.Y.f60607d, bool5);
                    p202ja.M0.f60526a.getClass();
                    p202ja.M0.c().h(p202ja.M0.f60527b, bool4);
                    C5141t0 c5141t1 = C5141t0.f60939a;
                    C5141t0.a().h(C5141t0.f60942d, bool5);
                    p202ja.Y.j().h(p202ja.Y.f60609f, bool4);
                    MediaPlaybackPreferences.getInstance().clearDebugPreferences();
                }
            }
        }
        p358r8.a aVar3 = p358r8.a.f74842a;
        Context context = this.f37858a;
        aVar3.getClass();
        kotlin.jvm.internal.l.g(context, "context");
        InterfaceC1721r0 interfaceC1721r1 = p358r8.a.f74843b;
        if (interfaceC1721r1 != null) {
            interfaceC1721r1.a(null);
        }
        Xj.c cVar = Nj.Y.f13596a;
        p358r8.a.f74843b = C1699g.c(Nj.H.a(Xj.b.f26480b.plus(new p358r8.f(Nj.D.a.f13561a))), null, null, new p358r8.g(context, null), 3);
        P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.APP_FOREGROUND, null));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.l.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.l.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.l.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.l.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.l.g(activity, "activity");
        kotlin.jvm.internal.l.g(outState, "outState");
        if (activity instanceof TopNavigationActivity) {
            this.f37863f = Locale.getDefault().toLanguageTag();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.l.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.l.g(activity, "activity");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(intent, "intent");
        if (!kotlin.jvm.internal.l.c(intent.getAction(), "android.intent.action.LOCALE_CHANGED") || (str = this.f37863f) == null || str.equals(Locale.getDefault().toLanguageTag())) {
            return;
        }
        Locale.getDefault().toLanguageTag();
        p352r2.f fVarA = p352r2.f.f74668b;
        if (Build.VERSION.SDK_INT >= 33) {
            Object systemService = context.getSystemService("locale");
            if (systemService != null) {
                fVarA = new p352r2.f(new p352r2.h(p215k2.g.a(systemService)));
            }
        } else {
            fVarA = p352r2.f.a(Resources.getSystem().getConfiguration().getLocales().toLanguageTags());
        }
        Locale locale = fVarA.f74669a.f74671a.get(0);
        if (locale != null) {
            locale.toLanguageTag();
        }
        this.f37863f = null;
        D1.v.e().d().reset();
        androidx.lifecycle.N n10 = this.f37859b;
        if (n10 != null) {
            C2925x c2925xG = E.a.g(n10);
            Xj.c cVar = Nj.Y.f13596a;
            C1699g.c(c2925xG, Xj.b.f26480b, null, new g(2, null), 2);
        }
        p263mc.O.f65263a.getClass();
        p263mc.O.p(context);
    }
}
