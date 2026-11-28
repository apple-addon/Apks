package J4;

import C3.C1005x;
import F.AbstractC1097e;
import F.C1093a;
import J3.C1330c;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Pair;
import com.apple.android.music.player.MediaPlaybackService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: J4.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC1423k3 extends androidx.lifecycle.F {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f8673k = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f8676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1442o2 f8677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1434n f8678f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaPlaybackService.a f8680h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8681j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8674b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f8675c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1093a f8679g = new C1093a();

    /* JADX INFO: renamed from: J4.k3$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }

        public final Zf.q<Boolean> a(C1452q2 c1452q2) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 31 || i10 >= 33) {
                return Zf.m.j1(Boolean.TRUE);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                AbstractServiceC1423k3 abstractServiceC1423k3 = AbstractServiceC1423k3.this;
                int i11 = AbstractServiceC1423k3.f8673k;
                return !abstractServiceC1423k3.c().f8890x ? AbstractServiceC1423k3.this.g(c1452q2, true) : Zf.m.j1(Boolean.TRUE);
            }
            D9.l lVar = new D9.l(this, c1452q2);
            Handler handler = AbstractServiceC1423k3.this.f8675c;
            Objects.requireNonNull(handler);
            Zf.w wVar = new Zf.w();
            wVar.f28438h = new Zf.w.a(lVar);
            handler.post(wVar);
            return wVar;
        }
    }

    /* JADX INFO: renamed from: J4.k3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends InterfaceC1458s.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final WeakReference<AbstractServiceC1423k3> f8683f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Handler f8684g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Set<InterfaceC1449q> f8685h;

        public b(AbstractServiceC1423k3 abstractServiceC1423k3) {
            attachInterface(this, "androidx.media3.session.IMediaSessionService");
            this.f8683f = new WeakReference<>(abstractServiceC1423k3);
            this.f8684g = new Handler(abstractServiceC1423k3.getApplicationContext().getMainLooper());
            this.f8685h = Collections.synchronizedSet(new HashSet());
        }

        @Override // J4.InterfaceC1458s
        public final void R1(final InterfaceC1449q interfaceC1449q, Bundle bundle) {
            if (interfaceC1449q == null || bundle == null) {
                com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
                return;
            }
            try {
                final C1424l c1424lA = C1424l.a(bundle);
                AbstractServiceC1423k3 abstractServiceC1423k3 = this.f8683f.get();
                if (abstractServiceC1423k3 == null) {
                    com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
                    return;
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                if (callingPid == 0) {
                    callingPid = c1424lA.f8695d;
                }
                String str = c1424lA.f8694c;
                if (com.apple.android.music.library3.librarypin.o.e(callingUid, abstractServiceC1423k3, str) == 0) {
                    final K4.B.b bVar = new K4.B.b(str, callingPid, callingUid);
                    final boolean zB = K4.B.a(abstractServiceC1423k3.getApplicationContext()).b(bVar);
                    this.f8685h.add(interfaceC1449q);
                    try {
                        this.f8684g.post(new Runnable() { // from class: J4.l3
                            @Override // java.lang.Runnable
                            public final void run() {
                                K4.B.b bVar2 = bVar;
                                C1424l c1424l = c1424lA;
                                boolean z10 = zB;
                                AbstractServiceC1423k3.b bVar3 = this.f8710a;
                                Set<InterfaceC1449q> set = bVar3.f8685h;
                                InterfaceC1449q interfaceC1449q2 = interfaceC1449q;
                                set.remove(interfaceC1449q2);
                                try {
                                    try {
                                        AbstractServiceC1423k3 abstractServiceC1423k4 = bVar3.f8683f.get();
                                        if (abstractServiceC1423k4 == null) {
                                            com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                                            return;
                                        }
                                        int i10 = c1424l.f8692a;
                                        int i11 = c1424l.f8693b;
                                        C1452q2.e eVar = new C1452q2.e(bVar2, i10, i11, z10, new i4.a(interfaceC1449q2, i11), c1424l.f8696e);
                                        A1.b bVarF = abstractServiceC1423k4.f(eVar);
                                        if (bVarF == null) {
                                            com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                                            return;
                                        } else {
                                            abstractServiceC1423k4.a(bVarF);
                                            bVarF.f8937a.f8083g.s(interfaceC1449q2, eVar);
                                            return;
                                        }
                                    } catch (Exception e10) {
                                        C1005x.h("Failed to add a session to session service", e10);
                                        com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                                    throw th2;
                                }
                                com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                                throw th2;
                            }
                        });
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
                C1005x.g("Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
            } catch (RuntimeException e10) {
                C1005x.h("Ignoring malformed Bundle for ConnectionRequest", e10);
                com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
            }
        }
    }

    public static C1452q2.e b(Intent intent) {
        ComponentName component = intent.getComponent();
        String packageName = component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService";
        Bundle bundleD = F9.g.d("androidx.media3.session.hint.controller_info_type", "android.intent.action.MEDIA_BUTTON");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            bundleD.putBundle("androidx.media3.session.hint.intent_extras", extras);
        }
        Uri data = intent.getData();
        if (data != null) {
            v4 v4Var = G2.f8071E;
            List<String> pathSegments = data.getPathSegments();
            bundleD.putString("androidx.media3.session.hint.session_id", (Objects.equals(data.getScheme(), "androidx") && Objects.equals(data.getAuthority(), "media3.session") && !pathSegments.isEmpty()) ? pathSegments.get(0) : "");
        }
        return new C1452q2.e(new K4.B.b(packageName, -1, -1), 1010001300, 9, false, null, bundleD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(C1452q2 c1452q2) {
        C1452q2 c1452q3;
        boolean z10 = true;
        F3.m.m("session is already released", !c1452q2.f8937a.p());
        synchronized (this.f8674b) {
            c1452q3 = (C1452q2) this.f8679g.get(c1452q2.f8937a.f8085i);
            if (c1452q3 != null && c1452q3 != c1452q2) {
                z10 = false;
            }
            F3.m.m("Session ID should be unique", z10);
            this.f8679g.put(c1452q2.f8937a.f8085i, c1452q2);
        }
        if (c1452q3 == null) {
            C3.d0.S(this.f8675c, new RunnableC1466t2(this, 1, c1452q2));
        }
    }

    public final C1442o2 c() {
        if (this.f8677e == null) {
            F3.m.u(getBaseContext(), "Accessing service context before onCreate()");
            C1444p.a aVar = new C1444p.a(getApplicationContext());
            F3.m.y(!aVar.f8918d);
            C1444p c1444p = new C1444p(aVar);
            aVar.f8918d = true;
            if (this.f8678f == null) {
                this.f8678f = new C1434n(this);
            }
            this.f8677e = new C1442o2(this, c1444p, this.f8678f);
        }
        return this.f8677e;
    }

    public final ArrayList d() {
        ArrayList arrayList;
        synchronized (this.f8674b) {
            arrayList = new ArrayList(this.f8679g.values());
        }
        return arrayList;
    }

    public final boolean e(C1452q2 c1452q2) {
        boolean zContainsKey;
        synchronized (this.f8674b) {
            zContainsKey = this.f8679g.containsKey(c1452q2.f8937a.f8085i);
        }
        return zContainsKey;
    }

    public abstract A1.b f(C1452q2.e eVar);

    public final Zf.a.C0322a g(final C1452q2 c1452q2, boolean z10) {
        final boolean zD = c().d(z10);
        final C1442o2 c1442o2C = c();
        c1442o2C.getClass();
        return Zf.m.h1(Zf.m.k1(T1.c.a(new T1.c.InterfaceC0208c() { // from class: J4.g2
            @Override // T1.c.InterfaceC0208c
            public final Object g(final T1.c.a aVar) {
                final Uf.E<C1394f> eO0;
                final C1442o2 c1442o2 = c1442o2C;
                AbstractServiceC1423k3 abstractServiceC1423k3 = c1442o2.f8880a;
                final C1452q2 c1452q3 = c1452q2;
                if (!abstractServiceC1423k3.e(c1452q3) || !c1442o2.e(c1452q3)) {
                    int i10 = C3.d0.f1720a;
                    abstractServiceC1423k3.stopForeground(1);
                    if (c1442o2.l != null) {
                        c1442o2.f8882c.cancel(1001);
                        c1442o2.f8889k++;
                        c1442o2.l = null;
                    }
                    aVar.a(null);
                    return "notificationRemoved";
                }
                int i11 = c1442o2.f8889k + 1;
                c1442o2.f8889k = i11;
                B bC = c1442o2.c(c1452q3);
                bC.getClass();
                bC.r0();
                B.b bVar = bC.f7996c;
                if (bVar.k()) {
                    eO0 = bVar.o0();
                } else {
                    Uf.E.b bVar2 = Uf.E.f22670b;
                    eO0 = Uf.l0.f22820e;
                }
                final C1417j2 c1417j2 = new C1417j2(c1442o2, i11, c1452q3);
                Handler handler = new Handler(c1452q3.c().getApplicationLooper());
                final boolean z11 = zD;
                C3.d0.S(handler, new Runnable() { // from class: J4.k2
                    @Override // java.lang.Runnable
                    public final void run() {
                        final C1452q2 c1452q4 = c1452q3;
                        Uf.E e10 = eO0;
                        C1417j2 c1417j3 = c1417j2;
                        final boolean z12 = z11;
                        final T1.c.a aVar2 = aVar;
                        final C1442o2 c1442o3 = c1442o2;
                        try {
                            final C1382c2 c1382c2A = ((C1444p) c1442o3.f8888j).a(c1452q4, e10, c1442o3.f8881b, c1417j3);
                            c1442o3.f8884e.execute(new Runnable() { // from class: J4.l2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1452q2 c1452q5 = c1452q4;
                                    C1382c2 c1382c2 = c1382c2A;
                                    boolean z13 = z12;
                                    T1.c.a aVar3 = aVar2;
                                    try {
                                        c1442o3.f(c1452q5, c1382c2, z13);
                                        aVar3.a(null);
                                    } catch (IllegalStateException e11) {
                                        aVar3.c(e11);
                                    }
                                }
                            });
                        } catch (RuntimeException e11) {
                            aVar2.c(e11);
                        }
                    }
                });
                return "notificationUpdated";
            }
        }), new C1330c(2), getMainExecutor()), new C2.d(this), getMainExecutor());
    }

    public final void h(C1452q2 c1452q2) {
        synchronized (this.f8674b) {
            F3.m.m("session not found", this.f8679g.containsKey(c1452q2.f8937a.f8085i));
            this.f8679g.remove(c1452q2.f8937a.f8085i);
        }
        C3.d0.S(this.f8675c, new RunnableC1478w(this, 2, c1452q2));
    }

    @SuppressLint({"InlinedApi"})
    public final void i() {
        int i10 = 2;
        try {
            try {
                Pair pairA = c().a(this);
                int iIntValue = ((Integer) pairA.first).intValue();
                Notification notification = (Notification) pairA.second;
                int i11 = C3.d0.f1720a;
                try {
                    startForeground(iIntValue, notification, 2);
                    c().b();
                    stopForeground(1);
                    stopSelf();
                } catch (RuntimeException e10) {
                    C1005x.d("The service must be declared with a foregroundServiceType that includes mediaPlayback");
                    throw e10;
                }
            } catch (IllegalStateException e11) {
                if (Build.VERSION.SDK_INT < 31 || !C1387d2.a(e11)) {
                    throw e11;
                }
                this.f8675c.post(new Gf.A(this, i10));
                stopSelf();
            }
        } catch (Throwable th2) {
            stopSelf();
            throw th2;
        }
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public IBinder onBind(Intent intent) {
        A1.b bVarF;
        ServiceC1438n3 serviceC1438n3;
        int i10 = C3.d0.f1720a;
        super.onBind(intent);
        String action = intent.getAction();
        if (action == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            b bVar = this.f8676d;
            bVar.getClass();
            return bVar;
        }
        if (!action.equals("android.media.browse.MediaBrowserService") || (bVarF = f(new C1452q2.e(new K4.B.b("android.media.session.MediaController", -1, -1), 0, 0, false, null, Bundle.EMPTY))) == null) {
            return null;
        }
        a(bVarF);
        G2 g10 = bVarF.f8937a;
        synchronized (g10.f8077a) {
            try {
                if (g10.f8098x == null) {
                    g10.f8098x = g10.c(g10.f8084h.l.f10471a.f10481c);
                }
                serviceC1438n3 = g10.f8098x;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return serviceC1438n3.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f8676d = new b(this);
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C1442o2 c1442o2 = this.f8677e;
        if (c1442o2 != null) {
            c1442o2.b();
        }
        b bVar = this.f8676d;
        if (bVar != null) {
            bVar.f8683f.clear();
            bVar.f8684g.removeCallbacksAndMessages(null);
            Set<InterfaceC1449q> set = bVar.f8685h;
            Iterator<InterfaceC1449q> it = set.iterator();
            while (it.hasNext()) {
                com.apple.android.music.library3.librarypin.o.h(it.next());
            }
            set.clear();
            this.f8676d = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:72:0x0116  */
    @Override // android.app.Service
    @SuppressLint({"InlinedApi"})
    public int onStartCommand(final Intent intent, int i10, int i11) {
        C1452q2 c1452q2F;
        final C1452q2 c1452q2;
        Bundle extras;
        Object obj;
        final String str;
        Object obj2;
        Bundle bundle;
        final Bundle bundle2;
        final C1442o2 c1442o2C;
        final B bC;
        boolean zEquals;
        super.onStartCommand(intent, i10, i11);
        if (intent != null) {
            if (this.f8678f == null) {
                this.f8678f = new C1434n(this);
            }
            C1434n c1434n = this.f8678f;
            Uri data = intent.getData();
            c1434n.getClass();
            if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction())) {
                if (data == null) {
                    c1452q2F = null;
                    break;
                }
                synchronized (this.f8674b) {
                    try {
                        Iterator it = ((C1093a.e) this.f8679g.values()).iterator();
                        while (true) {
                            AbstractC1097e abstractC1097e = (AbstractC1097e) it;
                            if (!abstractC1097e.hasNext()) {
                                c1452q2F = null;
                                break;
                            }
                            c1452q2F = (C1452q2) abstractC1097e.next();
                            if (Objects.equals(c1452q2F.b().f8078b, data)) {
                                break;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c1452q2F != null) {
                    c1452q2 = c1452q2F;
                    if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                        final G2 g2B = c1452q2.b();
                        g2B.l.post(new Runnable() { // from class: J4.j3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i12 = AbstractServiceC1423k3.f8673k;
                                G2 g10 = g2B;
                                C1452q2.e eVarI = g10.i();
                                Intent intent2 = intent;
                                if (eVarI == null) {
                                    eVarI = AbstractServiceC1423k3.b(intent2);
                                }
                                if (g10.v(eVarI, intent2)) {
                                    return;
                                }
                                C1005x.b("Ignored unrecognized media button intent.");
                            }
                        });
                    } else {
                        extras = intent.getExtras();
                        if (extras != null) {
                            obj = extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            Bundle extras2 = intent.getExtras();
                            obj2 = extras2 != null ? extras2.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
                            if (obj2 instanceof Bundle) {
                                bundle = (Bundle) obj2;
                            } else {
                                bundle = Bundle.EMPTY;
                            }
                            bundle2 = bundle;
                            c1442o2C = c();
                            bC = c1442o2C.c(c1452q2);
                            if (bC != null) {
                                C3.d0.S(new Handler(c1452q2.c().getApplicationLooper()), new Runnable(c1452q2, str, bundle2, bC) { // from class: J4.f2

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ String f8569b;

                                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                                    public final /* synthetic */ Bundle f8570c;

                                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ B f8571d;

                                    {
                                        this.f8569b = str;
                                        this.f8570c = bundle2;
                                        this.f8571d = bC;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final C1442o2 c1442o2 = this.f8568a;
                                        final B b10 = this.f8571d;
                                        final String str2 = this.f8569b;
                                        final Bundle bundle3 = this.f8570c;
                                        c1442o2.f8884e.execute(new Runnable(c1442o2, b10, str2, bundle3) { // from class: J4.i2

                                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                                            public final /* synthetic */ B f8622a;

                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                            public final /* synthetic */ String f8623b;

                                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                                            public final /* synthetic */ Bundle f8624c;

                                            {
                                                this.f8622a = b10;
                                                this.f8623b = str2;
                                                this.f8624c = bundle3;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str3;
                                                r4 next;
                                                B b11 = this.f8622a;
                                                b11.r0();
                                                B.b bVar = b11.f7996c;
                                                Uf.z0<r4> it2 = (!bVar.k() ? s4.f9000b : bVar.l0()).f9002a.iterator();
                                                while (true) {
                                                    boolean zHasNext = it2.hasNext();
                                                    str3 = this.f8623b;
                                                    if (!zHasNext) {
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it2.next();
                                                    if (next.f8989a == 0 && next.f8990b.equals(str3)) {
                                                        break;
                                                    }
                                                }
                                                if (next != null || C1394f.n(str3)) {
                                                    Bundle bundle4 = this.f8624c;
                                                    Zf.q<v4> qVarQ0 = b11.q0(new r4(str3, bundle4), bundle4);
                                                    qVarQ0.o(new Zf.m.a(qVarQ0, new C1437n2(str3)), Zf.h.INSTANCE);
                                                }
                                            }
                                        });
                                    }
                                });
                            }
                        } else if (!this.f8681j) {
                            i();
                            return 1;
                        }
                    }
                    if (!this.f8681j && intent.hasExtra("androidx.media3.session.intent.uid")) {
                        zEquals = Objects.equals(c().f8886g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                        this.f8681j = zEquals;
                        if (!zEquals) {
                            C1005x.g("Terminating service that was started by a stale start intent");
                            i();
                        }
                    }
                } else {
                    c1452q2F = f(b(intent));
                    if (c1452q2F != null) {
                        a(c1452q2F);
                        c1452q2 = c1452q2F;
                        if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                            final G2 g2B2 = c1452q2.b();
                            g2B2.l.post(new Runnable() { // from class: J4.j3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i12 = AbstractServiceC1423k3.f8673k;
                                    G2 g10 = g2B2;
                                    C1452q2.e eVarI = g10.i();
                                    Intent intent2 = intent;
                                    if (eVarI == null) {
                                        eVarI = AbstractServiceC1423k3.b(intent2);
                                    }
                                    if (g10.v(eVarI, intent2)) {
                                        return;
                                    }
                                    C1005x.b("Ignored unrecognized media button intent.");
                                }
                            });
                        } else {
                            extras = intent.getExtras();
                            if (extras != null) {
                                obj = extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION");
                            } else {
                                obj = null;
                            }
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                Bundle extras3 = intent.getExtras();
                                if (extras3 != null) {
                                }
                                if (obj2 instanceof Bundle) {
                                    bundle = (Bundle) obj2;
                                } else {
                                    bundle = Bundle.EMPTY;
                                }
                                bundle2 = bundle;
                                c1442o2C = c();
                                bC = c1442o2C.c(c1452q2);
                                if (bC != null) {
                                    C3.d0.S(new Handler(c1452q2.c().getApplicationLooper()), new Runnable(c1452q2, str, bundle2, bC) { // from class: J4.f2

                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                        public final /* synthetic */ String f8569b;

                                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                                        public final /* synthetic */ Bundle f8570c;

                                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                                        public final /* synthetic */ B f8571d;

                                        {
                                            this.f8569b = str;
                                            this.f8570c = bundle2;
                                            this.f8571d = bC;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final C1442o2 c1442o2 = this.f8568a;
                                            final B b10 = this.f8571d;
                                            final String str2 = this.f8569b;
                                            final Bundle bundle3 = this.f8570c;
                                            c1442o2.f8884e.execute(new Runnable(c1442o2, b10, str2, bundle3) { // from class: J4.i2

                                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                                public final /* synthetic */ B f8622a;

                                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                public final /* synthetic */ String f8623b;

                                                /* JADX INFO: renamed from: c, reason: collision with root package name */
                                                public final /* synthetic */ Bundle f8624c;

                                                {
                                                    this.f8622a = b10;
                                                    this.f8623b = str2;
                                                    this.f8624c = bundle3;
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String str3;
                                                    r4 next;
                                                    B b11 = this.f8622a;
                                                    b11.r0();
                                                    B.b bVar = b11.f7996c;
                                                    Uf.z0<r4> it2 = (!bVar.k() ? s4.f9000b : bVar.l0()).f9002a.iterator();
                                                    while (true) {
                                                        boolean zHasNext = it2.hasNext();
                                                        str3 = this.f8623b;
                                                        if (!zHasNext) {
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it2.next();
                                                        if (next.f8989a == 0 && next.f8990b.equals(str3)) {
                                                            break;
                                                        }
                                                    }
                                                    if (next != null || C1394f.n(str3)) {
                                                        Bundle bundle4 = this.f8624c;
                                                        Zf.q<v4> qVarQ0 = b11.q0(new r4(str3, bundle4), bundle4);
                                                        qVarQ0.o(new Zf.m.a(qVarQ0, new C1437n2(str3)), Zf.h.INSTANCE);
                                                    }
                                                }
                                            });
                                        }
                                    });
                                }
                            } else if (!this.f8681j) {
                                i();
                                return 1;
                            }
                        }
                        if (!this.f8681j) {
                            zEquals = Objects.equals(c().f8886g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                            this.f8681j = zEquals;
                            if (!zEquals) {
                                C1005x.g("Terminating service that was started by a stale start intent");
                                i();
                            }
                        }
                    } else if (!this.f8681j) {
                        i();
                        return 1;
                    }
                }
            } else if (!this.f8681j) {
                zEquals = Objects.equals(c().f8886g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                this.f8681j = zEquals;
                if (!zEquals) {
                    C1005x.g("Terminating service that was started by a stale start intent");
                    i();
                }
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (c().f8890x) {
            ArrayList arrayListD = d();
            for (int i10 = 0; i10 < arrayListD.size(); i10++) {
                if (((C1452q2) arrayListD.get(i10)).c().isPlaying()) {
                    return;
                }
            }
        }
        c().b();
        ArrayList arrayListD2 = d();
        for (int i11 = 0; i11 < arrayListD2.size(); i11++) {
            ((C1452q2) arrayListD2.get(i11)).c().setPlayWhenReady(false);
        }
        stopSelf();
    }
}
