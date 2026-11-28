package p196J4;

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
import androidx.lifecycle.ServiceC9136F;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.player.MediaPlaybackService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p046C2.C0478d;
import p047C3.C0519d0;
import p047C3.C0550x;
import p075D9.C0835l;
import p108F.AbstractC1207e;
import p108F.C1199a;
import p112F3.C1255m;
import p118F9.C1361g;
import p145Gf.RunnableC1672A;
import p195J3.C2491c;
import p217K4.C3203B;
import p399T1.C6265c;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6837z0;
import p434Uf.C6809l0;
import p533Zf.AbstractRunnableC8281a;
import p533Zf.C8293m;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;
import p533Zf.RunnableFutureC8303w;

/* JADX INFO: renamed from: J4.k3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC2732k3 extends ServiceC9136F {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f8772k = 0;

    /* JADX INFO: renamed from: d */
    public b f8775d;

    /* JADX INFO: renamed from: e */
    public C2755o2 f8776e;

    /* JADX INFO: renamed from: f */
    public C2746n f8777f;

    /* JADX INFO: renamed from: h */
    public MediaPlaybackService.C13610a f8779h;

    /* JADX INFO: renamed from: j */
    public boolean f8780j;

    /* JADX INFO: renamed from: b */
    public final Object f8773b = new Object();

    /* JADX INFO: renamed from: c */
    public final Handler f8774c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g */
    public final C1199a f8778g = new C1199a();

    /* JADX INFO: renamed from: J4.k3$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceFutureC8297q<Boolean> m4483a(C2767q2 c2767q2) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 31 || i10 >= 33) {
                return C8293m.m10849j1(Boolean.TRUE);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                AbstractServiceC2732k3 abstractServiceC2732k3 = AbstractServiceC2732k3.this;
                int i11 = AbstractServiceC2732k3.f8772k;
                return !abstractServiceC2732k3.m4477c().f8997x ? AbstractServiceC2732k3.this.m4480g(c2767q2, true) : C8293m.m10849j1(Boolean.TRUE);
            }
            C0835l c0835l = new C0835l(this, c2767q2);
            Handler handler = AbstractServiceC2732k3.this.f8774c;
            Objects.requireNonNull(handler);
            RunnableFutureC8303w runnableFutureC8303w = new RunnableFutureC8303w();
            runnableFutureC8303w.f28845h = new RunnableFutureC8303w.a(c0835l);
            handler.post(runnableFutureC8303w);
            return runnableFutureC8303w;
        }
    }

    /* JADX INFO: renamed from: J4.k3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends InterfaceC2776s.a {

        /* JADX INFO: renamed from: f */
        public final WeakReference<AbstractServiceC2732k3> f8782f;

        /* JADX INFO: renamed from: g */
        public final Handler f8783g;

        /* JADX INFO: renamed from: h */
        public final Set<InterfaceC2764q> f8784h;

        public b(AbstractServiceC2732k3 abstractServiceC2732k3) {
            attachInterface(this, "androidx.media3.session.IMediaSessionService");
            this.f8782f = new WeakReference<>(abstractServiceC2732k3);
            this.f8783g = new Handler(abstractServiceC2732k3.getApplicationContext().getMainLooper());
            this.f8784h = Collections.synchronizedSet(new HashSet());
        }

        @Override // p196J4.InterfaceC2776s
        /* JADX INFO: renamed from: R1 */
        public final void mo4484R1(final InterfaceC2764q interfaceC2764q, Bundle bundle) {
            if (interfaceC2764q == null || bundle == null) {
                C13017o.m16733h(interfaceC2764q);
                return;
            }
            try {
                final C2734l c2734lM4492a = C2734l.m4492a(bundle);
                AbstractServiceC2732k3 abstractServiceC2732k3 = this.f8782f.get();
                if (abstractServiceC2732k3 == null) {
                    C13017o.m16733h(interfaceC2764q);
                    return;
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                if (callingPid == 0) {
                    callingPid = c2734lM4492a.f8795d;
                }
                String str = c2734lM4492a.f8794c;
                if (C13017o.m16730e(callingUid, abstractServiceC2732k3, str) == 0) {
                    final C3203B.b bVar = new C3203B.b(str, callingPid, callingUid);
                    final boolean zM5052b = C3203B.m5051a(abstractServiceC2732k3.getApplicationContext()).m5052b(bVar);
                    this.f8784h.add(interfaceC2764q);
                    try {
                        this.f8783g.post(new Runnable() { // from class: J4.l3
                            @Override // java.lang.Runnable
                            public final void run() {
                                C3203B.b bVar2 = bVar;
                                C2734l c2734l = c2734lM4492a;
                                boolean z10 = zM5052b;
                                AbstractServiceC2732k3.b bVar3 = this.f8810a;
                                Set<InterfaceC2764q> set = bVar3.f8784h;
                                InterfaceC2764q interfaceC2764q2 = interfaceC2764q;
                                set.remove(interfaceC2764q2);
                                try {
                                    try {
                                        AbstractServiceC2732k3 abstractServiceC2732k4 = bVar3.f8782f.get();
                                        if (abstractServiceC2732k4 == null) {
                                            C13017o.m16733h(interfaceC2764q2);
                                            return;
                                        }
                                        int i10 = c2734l.f8792a;
                                        int i11 = c2734l.f8793b;
                                        C2767q2.e eVar = new C2767q2.e(bVar2, i10, i11, z10, new BinderC2721i4.a(interfaceC2764q2, i11), c2734l.f8796e);
                                        AbstractServiceC2541A1.b bVarMo4056f = abstractServiceC2732k4.mo4056f(eVar);
                                        if (bVarMo4056f == null) {
                                            C13017o.m16733h(interfaceC2764q2);
                                            return;
                                        } else {
                                            abstractServiceC2732k4.m4476a(bVarMo4056f);
                                            bVarMo4056f.f9044a.f8174g.m4443s(interfaceC2764q2, eVar);
                                            return;
                                        }
                                    } catch (Exception e10) {
                                        C0550x.m1063h("Failed to add a session to session service", e10);
                                        C13017o.m16733h(interfaceC2764q2);
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    C13017o.m16733h(interfaceC2764q2);
                                    throw th2;
                                }
                                C13017o.m16733h(interfaceC2764q2);
                                throw th2;
                            }
                        });
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
                C0550x.m1062g("Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                C13017o.m16733h(interfaceC2764q);
            } catch (RuntimeException e10) {
                C0550x.m1063h("Ignoring malformed Bundle for ConnectionRequest", e10);
                C13017o.m16733h(interfaceC2764q);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C2767q2.e m4475b(Intent intent) {
        ComponentName component = intent.getComponent();
        String packageName = component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService";
        Bundle bundleM2291d = C1361g.m2291d("androidx.media3.session.hint.controller_info_type", "android.intent.action.MEDIA_BUTTON");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            bundleM2291d.putBundle("androidx.media3.session.hint.intent_extras", extras);
        }
        Uri data = intent.getData();
        if (data != null) {
            C2799v4 c2799v4 = C2572G2.f8162E;
            List<String> pathSegments = data.getPathSegments();
            bundleM2291d.putString("androidx.media3.session.hint.session_id", (Objects.equals(data.getScheme(), "androidx") && Objects.equals(data.getAuthority(), "media3.session") && !pathSegments.isEmpty()) ? pathSegments.get(0) : "");
        }
        return new C2767q2.e(new C3203B.b(packageName, -1, -1), 1010001300, 9, false, null, bundleM2291d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m4476a(C2767q2 c2767q2) {
        C2767q2 c2767q3;
        boolean z10 = true;
        C1255m.m2199m("session is already released", !c2767q2.f9044a.m4226p());
        synchronized (this.f8773b) {
            c2767q3 = (C2767q2) this.f8778g.get(c2767q2.f9044a.f8176i);
            if (c2767q3 != null && c2767q3 != c2767q2) {
                z10 = false;
            }
            C1255m.m2199m("Session ID should be unique", z10);
            this.f8778g.put(c2767q2.f9044a.f8176i, c2767q2);
        }
        if (c2767q3 == null) {
            C0519d0.m974S(this.f8774c, new RunnableC2785t2(this, 1, c2767q2));
        }
    }

    /* JADX INFO: renamed from: c */
    public final C2755o2 m4477c() {
        if (this.f8776e == null) {
            C1255m.m2207u(getBaseContext(), "Accessing service context before onCreate()");
            C2758p.a aVar = new C2758p.a(getApplicationContext());
            C1255m.m2211y(!aVar.f9025d);
            C2758p c2758p = new C2758p(aVar);
            aVar.f9025d = true;
            if (this.f8777f == null) {
                this.f8777f = new C2746n(this);
            }
            this.f8776e = new C2755o2(this, c2758p, this.f8777f);
        }
        return this.f8776e;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m4478d() {
        ArrayList arrayList;
        synchronized (this.f8773b) {
            arrayList = new ArrayList(this.f8778g.values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4479e(C2767q2 c2767q2) {
        boolean zContainsKey;
        synchronized (this.f8773b) {
            zContainsKey = this.f8778g.containsKey(c2767q2.f9044a.f8176i);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractServiceC2541A1.b mo4056f(C2767q2.e eVar);

    /* JADX INFO: renamed from: g */
    public final AbstractRunnableC8281a.a m4480g(final C2767q2 c2767q2, boolean z10) {
        final boolean zM4557d = m4477c().m4557d(z10);
        final C2755o2 c2755o2M4477c = m4477c();
        c2755o2M4477c.getClass();
        return C8293m.m10847h1(C8293m.m10850k1(C6265c.m8604a(new C6265c.c() { // from class: J4.g2
            @Override // p399T1.C6265c.c
            /* JADX INFO: renamed from: g */
            public final Object mo833g(final C6265c.a aVar) {
                final AbstractC6765E<C2698f> abstractC6765EMo4192o0;
                final C2755o2 c2755o2 = c2755o2M4477c;
                AbstractServiceC2732k3 abstractServiceC2732k3 = c2755o2.f8986a;
                final C2767q2 c2767q3 = c2767q2;
                if (!abstractServiceC2732k3.m4479e(c2767q3) || !c2755o2.m4558e(c2767q3)) {
                    int i10 = C0519d0.f1713a;
                    abstractServiceC2732k3.stopForeground(1);
                    if (c2755o2.f8996l != null) {
                        c2755o2.f8988c.cancel(1001);
                        c2755o2.f8995k++;
                        c2755o2.f8996l = null;
                    }
                    aVar.m8605a(null);
                    return "notificationRemoved";
                }
                int i11 = c2755o2.f8995k + 1;
                c2755o2.f8995k = i11;
                C2544B c2544bM4556c = c2755o2.m4556c(c2767q3);
                c2544bM4556c.getClass();
                c2544bM4556c.m4130r0();
                C2544B.b bVar = c2544bM4556c.f8087c;
                if (bVar.mo4184k()) {
                    abstractC6765EMo4192o0 = bVar.mo4192o0();
                } else {
                    AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                    abstractC6765EMo4192o0 = C6809l0.f23112e;
                }
                final C2725j2 c2725j2 = new C2725j2(c2755o2, i11, c2767q3);
                Handler handler = new Handler(c2767q3.m4590c().getApplicationLooper());
                final boolean z11 = zM4557d;
                C0519d0.m974S(handler, new Runnable() { // from class: J4.k2
                    @Override // java.lang.Runnable
                    public final void run() {
                        final C2767q2 c2767q4 = c2767q3;
                        AbstractC6765E abstractC6765E = abstractC6765EMo4192o0;
                        C2725j2 c2725j3 = c2725j2;
                        final boolean z12 = z11;
                        final C6265c.a aVar2 = aVar;
                        final C2755o2 c2755o3 = c2755o2;
                        try {
                            final C2683c2 c2683c2M4563a = ((C2758p) c2755o3.f8994j).m4563a(c2767q4, abstractC6765E, c2755o3.f8987b, c2725j3);
                            c2755o3.f8990e.execute(new Runnable() { // from class: J4.l2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2767q2 c2767q5 = c2767q4;
                                    C2683c2 c2683c2 = c2683c2M4563a;
                                    boolean z13 = z12;
                                    C6265c.a aVar3 = aVar2;
                                    try {
                                        c2755o3.m4559f(c2767q5, c2683c2, z13);
                                        aVar3.m8605a(null);
                                    } catch (IllegalStateException e10) {
                                        aVar3.m8607c(e10);
                                    }
                                }
                            });
                        } catch (RuntimeException e10) {
                            aVar2.m8607c(e10);
                        }
                    }
                });
                return "notificationUpdated";
            }
        }), new C2491c(2), getMainExecutor()), new C0478d(this), getMainExecutor());
    }

    /* JADX INFO: renamed from: h */
    public final void m4481h(C2767q2 c2767q2) {
        synchronized (this.f8773b) {
            C1255m.m2199m("session not found", this.f8778g.containsKey(c2767q2.f9044a.f8176i));
            this.f8778g.remove(c2767q2.f9044a.f8176i);
        }
        C0519d0.m974S(this.f8774c, new RunnableC2800w(this, 2, c2767q2));
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: i */
    public final void m4482i() {
        int i10 = 2;
        try {
            try {
                Pair pairM4554a = m4477c().m4554a(this);
                int iIntValue = ((Integer) pairM4554a.first).intValue();
                Notification notification = (Notification) pairM4554a.second;
                int i11 = C0519d0.f1713a;
                try {
                    startForeground(iIntValue, notification, 2);
                    m4477c().m4555b();
                    stopForeground(1);
                    stopSelf();
                } catch (RuntimeException e10) {
                    C0550x.m1059d("The service must be declared with a foregroundServiceType that includes mediaPlayback");
                    throw e10;
                }
            } catch (IllegalStateException e11) {
                if (Build.VERSION.SDK_INT < 31 || !C2689d2.m4321a(e11)) {
                    throw e11;
                }
                this.f8774c.post(new RunnableC1672A(this, i10));
                stopSelf();
            }
        } catch (Throwable th2) {
            stopSelf();
            throw th2;
        }
    }

    @Override // androidx.lifecycle.ServiceC9136F, android.app.Service
    public IBinder onBind(Intent intent) {
        AbstractServiceC2541A1.b bVarMo4056f;
        ServiceC2750n3 serviceC2750n3;
        int i10 = C0519d0.f1713a;
        super.onBind(intent);
        String action = intent.getAction();
        if (action == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            b bVar = this.f8775d;
            bVar.getClass();
            return bVar;
        }
        if (!action.equals("android.media.browse.MediaBrowserService") || (bVarMo4056f = mo4056f(new C2767q2.e(new C3203B.b("android.media.session.MediaController", -1, -1), 0, 0, false, null, Bundle.EMPTY))) == null) {
            return null;
        }
        m4476a(bVarMo4056f);
        C2572G2 c2572g2 = bVarMo4056f.f9044a;
        synchronized (c2572g2.f8168a) {
            try {
                if (c2572g2.f8191x == null) {
                    c2572g2.f8191x = c2572g2.mo4214c(c2572g2.f8175h.f8488l.f10591a.f10601c);
                }
                serviceC2750n3 = c2572g2.f8191x;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return serviceC2750n3.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    @Override // androidx.lifecycle.ServiceC9136F, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f8775d = new b(this);
    }

    @Override // androidx.lifecycle.ServiceC9136F, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C2755o2 c2755o2 = this.f8776e;
        if (c2755o2 != null) {
            c2755o2.m4555b();
        }
        b bVar = this.f8775d;
        if (bVar != null) {
            bVar.f8782f.clear();
            bVar.f8783g.removeCallbacksAndMessages(null);
            Set<InterfaceC2764q> set = bVar.f8784h;
            Iterator<InterfaceC2764q> it = set.iterator();
            while (it.hasNext()) {
                C13017o.m16733h(it.next());
            }
            set.clear();
            this.f8775d = null;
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
        C2767q2 c2767q2Mo4056f;
        final C2767q2 c2767q2;
        Bundle extras;
        Object obj;
        final String str;
        Object obj2;
        Bundle bundle;
        final Bundle bundle2;
        final C2755o2 c2755o2M4477c;
        final C2544B c2544bM4556c;
        boolean zEquals;
        super.onStartCommand(intent, i10, i11);
        if (intent != null) {
            if (this.f8777f == null) {
                this.f8777f = new C2746n(this);
            }
            C2746n c2746n = this.f8777f;
            Uri data = intent.getData();
            c2746n.getClass();
            if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction())) {
                if (data == null) {
                    c2767q2Mo4056f = null;
                    break;
                }
                synchronized (this.f8773b) {
                    try {
                        Iterator it = ((C1199a.e) this.f8778g.values()).iterator();
                        while (true) {
                            AbstractC1207e abstractC1207e = (AbstractC1207e) it;
                            if (!abstractC1207e.hasNext()) {
                                c2767q2Mo4056f = null;
                                break;
                            }
                            c2767q2Mo4056f = (C2767q2) abstractC1207e.next();
                            if (Objects.equals(c2767q2Mo4056f.mo4060b().f8169b, data)) {
                                break;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c2767q2Mo4056f != null) {
                    c2767q2 = c2767q2Mo4056f;
                    if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                        final C2572G2 c2572g2Mo4060b = c2767q2.mo4060b();
                        c2572g2Mo4060b.f8179l.post(new Runnable() { // from class: J4.j3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i12 = AbstractServiceC2732k3.f8772k;
                                C2572G2 c2572g2 = c2572g2Mo4060b;
                                C2767q2.e eVarM4219i = c2572g2.m4219i();
                                Intent intent2 = intent;
                                if (eVarM4219i == null) {
                                    eVarM4219i = AbstractServiceC2732k3.m4475b(intent2);
                                }
                                if (c2572g2.m4231v(eVarM4219i, intent2)) {
                                    return;
                                }
                                C0550x.m1057b("Ignored unrecognized media button intent.");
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
                            c2755o2M4477c = m4477c();
                            c2544bM4556c = c2755o2M4477c.m4556c(c2767q2);
                            if (c2544bM4556c != null) {
                                C0519d0.m974S(new Handler(c2767q2.m4590c().getApplicationLooper()), new Runnable(c2767q2, str, bundle2, c2544bM4556c) { // from class: J4.f2

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ String f8667b;

                                    /* JADX INFO: renamed from: c */
                                    public final /* synthetic */ Bundle f8668c;

                                    /* JADX INFO: renamed from: d */
                                    public final /* synthetic */ C2544B f8669d;

                                    {
                                        this.f8667b = str;
                                        this.f8668c = bundle2;
                                        this.f8669d = c2544bM4556c;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final C2755o2 c2755o2 = this.f8666a;
                                        final C2544B c2544b = this.f8669d;
                                        final String str2 = this.f8667b;
                                        final Bundle bundle3 = this.f8668c;
                                        c2755o2.f8990e.execute(new Runnable(c2755o2, c2544b, str2, bundle3) { // from class: J4.i2

                                            /* JADX INFO: renamed from: a */
                                            public final /* synthetic */ C2544B f8720a;

                                            /* JADX INFO: renamed from: b */
                                            public final /* synthetic */ String f8721b;

                                            /* JADX INFO: renamed from: c */
                                            public final /* synthetic */ Bundle f8722c;

                                            {
                                                this.f8720a = c2544b;
                                                this.f8721b = str2;
                                                this.f8722c = bundle3;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str3;
                                                C2775r4 next;
                                                C2544B c2544b2 = this.f8720a;
                                                c2544b2.m4130r0();
                                                C2544B.b bVar = c2544b2.f8087c;
                                                AbstractC6837z0<C2775r4> it2 = (!bVar.mo4184k() ? C2781s4.f9108b : bVar.mo4054l0()).f9110a.iterator();
                                                while (true) {
                                                    boolean zHasNext = it2.hasNext();
                                                    str3 = this.f8721b;
                                                    if (!zHasNext) {
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it2.next();
                                                    if (next.f9097a == 0 && next.f9098b.equals(str3)) {
                                                        break;
                                                    }
                                                }
                                                if (next != null || C2698f.m4366n(str3)) {
                                                    Bundle bundle4 = this.f8722c;
                                                    InterfaceFutureC8297q<C2799v4> interfaceFutureC8297qM4128q0 = c2544b2.m4128q0(new C2775r4(str3, bundle4), bundle4);
                                                    interfaceFutureC8297qM4128q0.mo8594o(new C8293m.a(interfaceFutureC8297qM4128q0, new C2749n2(str3)), EnumC8288h.INSTANCE);
                                                }
                                            }
                                        });
                                    }
                                });
                            }
                        } else if (!this.f8780j) {
                            m4482i();
                            return 1;
                        }
                    }
                    if (!this.f8780j && intent.hasExtra("androidx.media3.session.intent.uid")) {
                        zEquals = Objects.equals(m4477c().f8992g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                        this.f8780j = zEquals;
                        if (!zEquals) {
                            C0550x.m1062g("Terminating service that was started by a stale start intent");
                            m4482i();
                        }
                    }
                } else {
                    c2767q2Mo4056f = mo4056f(m4475b(intent));
                    if (c2767q2Mo4056f != null) {
                        m4476a(c2767q2Mo4056f);
                        c2767q2 = c2767q2Mo4056f;
                        if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                            final C2572G2 c2572g2Mo4060b2 = c2767q2.mo4060b();
                            c2572g2Mo4060b2.f8179l.post(new Runnable() { // from class: J4.j3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i12 = AbstractServiceC2732k3.f8772k;
                                    C2572G2 c2572g2 = c2572g2Mo4060b2;
                                    C2767q2.e eVarM4219i = c2572g2.m4219i();
                                    Intent intent2 = intent;
                                    if (eVarM4219i == null) {
                                        eVarM4219i = AbstractServiceC2732k3.m4475b(intent2);
                                    }
                                    if (c2572g2.m4231v(eVarM4219i, intent2)) {
                                        return;
                                    }
                                    C0550x.m1057b("Ignored unrecognized media button intent.");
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
                                c2755o2M4477c = m4477c();
                                c2544bM4556c = c2755o2M4477c.m4556c(c2767q2);
                                if (c2544bM4556c != null) {
                                    C0519d0.m974S(new Handler(c2767q2.m4590c().getApplicationLooper()), new Runnable(c2767q2, str, bundle2, c2544bM4556c) { // from class: J4.f2

                                        /* JADX INFO: renamed from: b */
                                        public final /* synthetic */ String f8667b;

                                        /* JADX INFO: renamed from: c */
                                        public final /* synthetic */ Bundle f8668c;

                                        /* JADX INFO: renamed from: d */
                                        public final /* synthetic */ C2544B f8669d;

                                        {
                                            this.f8667b = str;
                                            this.f8668c = bundle2;
                                            this.f8669d = c2544bM4556c;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final C2755o2 c2755o2 = this.f8666a;
                                            final C2544B c2544b = this.f8669d;
                                            final String str2 = this.f8667b;
                                            final Bundle bundle3 = this.f8668c;
                                            c2755o2.f8990e.execute(new Runnable(c2755o2, c2544b, str2, bundle3) { // from class: J4.i2

                                                /* JADX INFO: renamed from: a */
                                                public final /* synthetic */ C2544B f8720a;

                                                /* JADX INFO: renamed from: b */
                                                public final /* synthetic */ String f8721b;

                                                /* JADX INFO: renamed from: c */
                                                public final /* synthetic */ Bundle f8722c;

                                                {
                                                    this.f8720a = c2544b;
                                                    this.f8721b = str2;
                                                    this.f8722c = bundle3;
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String str3;
                                                    C2775r4 next;
                                                    C2544B c2544b2 = this.f8720a;
                                                    c2544b2.m4130r0();
                                                    C2544B.b bVar = c2544b2.f8087c;
                                                    AbstractC6837z0<C2775r4> it2 = (!bVar.mo4184k() ? C2781s4.f9108b : bVar.mo4054l0()).f9110a.iterator();
                                                    while (true) {
                                                        boolean zHasNext = it2.hasNext();
                                                        str3 = this.f8721b;
                                                        if (!zHasNext) {
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it2.next();
                                                        if (next.f9097a == 0 && next.f9098b.equals(str3)) {
                                                            break;
                                                        }
                                                    }
                                                    if (next != null || C2698f.m4366n(str3)) {
                                                        Bundle bundle4 = this.f8722c;
                                                        InterfaceFutureC8297q<C2799v4> interfaceFutureC8297qM4128q0 = c2544b2.m4128q0(new C2775r4(str3, bundle4), bundle4);
                                                        interfaceFutureC8297qM4128q0.mo8594o(new C8293m.a(interfaceFutureC8297qM4128q0, new C2749n2(str3)), EnumC8288h.INSTANCE);
                                                    }
                                                }
                                            });
                                        }
                                    });
                                }
                            } else if (!this.f8780j) {
                                m4482i();
                                return 1;
                            }
                        }
                        if (!this.f8780j) {
                            zEquals = Objects.equals(m4477c().f8992g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                            this.f8780j = zEquals;
                            if (!zEquals) {
                                C0550x.m1062g("Terminating service that was started by a stale start intent");
                                m4482i();
                            }
                        }
                    } else if (!this.f8780j) {
                        m4482i();
                        return 1;
                    }
                }
            } else if (!this.f8780j) {
                zEquals = Objects.equals(m4477c().f8992g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                this.f8780j = zEquals;
                if (!zEquals) {
                    C0550x.m1062g("Terminating service that was started by a stale start intent");
                    m4482i();
                }
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (m4477c().f8997x) {
            ArrayList arrayListM4478d = m4478d();
            for (int i10 = 0; i10 < arrayListM4478d.size(); i10++) {
                if (((C2767q2) arrayListM4478d.get(i10)).m4590c().isPlaying()) {
                    return;
                }
            }
        }
        m4477c().m4555b();
        ArrayList arrayListM4478d2 = m4478d();
        for (int i11 = 0; i11 < arrayListM4478d2.size(); i11++) {
            ((C2767q2) arrayListM4478d2.get(i11)).m4590c().setPlayWhenReady(false);
        }
        stopSelf();
    }
}
