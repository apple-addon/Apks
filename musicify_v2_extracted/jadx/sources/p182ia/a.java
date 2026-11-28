package p182ia;

import C3.d0;
import F3.j;
import J4.B;
import J4.C1389e;
import J4.C1483x;
import J4.D;
import J4.RunnableC1478w;
import J4.r4;
import J4.v4;
import J4.w4;
import Zf.q;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.search.fragments.viewpager.RunnableC4068g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f59741a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f59742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<InterfaceC0705a> f59743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet<b> f59744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile D f59745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile C1483x f59746f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC0705a f59747a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        default C1483x getMediaBrowser() {
            a.f59741a.getClass();
            return a.f59746f;
        }
    }

    static {
        Set<InterfaceC0705a> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        l.f(setNewSetFromMap, "newSetFromMap(...)");
        f59743c = setNewSetFromMap;
        f59744d = new HashSet<>();
    }

    public static final void a(InterfaceC0705a listener) {
        l.g(listener, "listener");
        f59743c.add(listener);
    }

    public static final void b() {
        int i10 = 1;
        int i11 = 0;
        C1483x c1483x = f59746f;
        boolean z10 = c1483x != null && c1483x.f7996c.k();
        if (f59742b || z10) {
            if (z10) {
                f59742b = false;
                f59741a.getClass();
                d();
                return;
            }
            return;
        }
        f59742b = true;
        a aVar = f59741a;
        aVar.getClass();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        w4 w4Var = new w4(AppleMusicApplication.a.a(), new ComponentName(AppleMusicApplication.a.a(), (Class<?>) MediaPlaybackService.class));
        Bundle bundle = Bundle.EMPTY;
        int i12 = d0.f1720a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Looper looper = looperMyLooper;
        D d10 = new D(looper);
        d0.S(new Handler(looper), new RunnableC1478w(d10, i11, new C1483x(contextA, w4Var, bundle, aVar, looper, d10, w4Var.f9097a.B() ? new C1389e(new j(new j.a(contextA))) : null)));
        f59745e = d10;
        D d11 = f59745e;
        if (d11 != null) {
            d11.o(new RunnableC4068g(d11, i10), AppleMusicApplication.a.a().getMainExecutor());
        }
    }

    public static void c(InterfaceC0705a interfaceC0705a) {
        b bVar = new b();
        bVar.f59747a = interfaceC0705a;
        f59744d.add(bVar);
        b();
    }

    public static void d() {
        C1483x c1483x = f59746f;
        if (c1483x != null) {
            c1483x.Y(C3890e.f46359a);
            Iterator<InterfaceC0705a> it = f59743c.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onBrowserConnected(c1483x);
                } catch (Exception unused) {
                }
            }
            HashSet<b> hashSet = f59744d;
            if (hashSet.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(hashSet);
            hashSet.clear();
            Iterator it2 = arrayList.iterator();
            l.f(it2, "iterator(...)");
            while (it2.hasNext()) {
                b bVar = (b) it2.next();
                try {
                    InterfaceC0705a interfaceC0705a = bVar.f59747a;
                    if (interfaceC0705a != null) {
                        interfaceC0705a.onBrowserConnected(c1483x);
                    }
                } catch (Exception unused2) {
                }
                bVar.f59747a = null;
            }
        }
    }

    public static void e() {
        HashSet<b> hashSet = f59744d;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        Iterator it = arrayList.iterator();
        l.f(it, "iterator(...)");
        while (it.hasNext()) {
            b bVar = (b) it.next();
            try {
                InterfaceC0705a interfaceC0705a = bVar.f59747a;
                if (interfaceC0705a != null) {
                    interfaceC0705a.onConnectionFailed();
                }
            } catch (Exception unused) {
            }
            bVar.f59747a = null;
        }
    }

    public static final void f(InterfaceC0705a listener) {
        l.g(listener, "listener");
        f59743c.remove(listener);
    }

    @Override // J4.B.a
    public final q<v4> i(B controller, r4 r4Var, Bundle args) {
        l.g(controller, "controller");
        l.g(args, "args");
        return C3890e.f46359a.i(controller, r4Var, args);
    }

    @Override // J4.B.a
    public final void l(B controller) {
        l.g(controller, "controller");
        f59742b = false;
        f59746f = null;
        D d10 = f59745e;
        if (d10 != null) {
            B.o0(d10);
        }
        f59745e = null;
        C3890e.f46359a.l(controller);
    }

    @Override // J4.B.a
    public final void u(B controller, Bundle extras) {
        l.g(controller, "controller");
        l.g(extras, "extras");
        extras.size();
        C3890e.f46359a.u(controller, extras);
    }

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0705a {
        default void onBrowserConnected(C1483x mediaBrowser) {
            l.g(mediaBrowser, "mediaBrowser");
        }

        default void onConnectionFailed() {
        }
    }
}
