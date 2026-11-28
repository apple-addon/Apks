package p692ia;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.search.fragments.viewpager.RunnableC14724g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p047C3.C0519d0;
import p112F3.C1252j;
import p196J4.C2544B;
import p196J4.C2554D;
import p196J4.C2692e;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2805w4;
import p196J4.C2806x;
import p196J4.RunnableC2800w;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: ia.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19132a implements C2806x.a {

    /* JADX INFO: renamed from: a */
    public static final C19132a f61309a = new C19132a();

    /* JADX INFO: renamed from: b */
    public static boolean f61310b;

    /* JADX INFO: renamed from: c */
    public static final Set<a> f61311c;

    /* JADX INFO: renamed from: d */
    public static final HashSet<b> f61312d;

    /* JADX INFO: renamed from: e */
    public static volatile C2554D f61313e;

    /* JADX INFO: renamed from: f */
    public static volatile C2806x f61314f;

    /* JADX INFO: renamed from: ia.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public a f61315a;
    }

    /* JADX INFO: renamed from: ia.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        default C2806x getMediaBrowser() {
            C19132a.f61309a.getClass();
            return C19132a.f61314f;
        }
    }

    static {
        Set<a> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C19981l.m26524f(setNewSetFromMap, "newSetFromMap(...)");
        f61311c = setNewSetFromMap;
        f61312d = new HashSet<>();
    }

    /* JADX INFO: renamed from: a */
    public static final void m25372a(a listener) {
        C19981l.m26525g(listener, "listener");
        f61311c.add(listener);
    }

    /* JADX INFO: renamed from: b */
    public static final void m25373b() {
        int i10 = 1;
        int i11 = 0;
        C2806x c2806x = f61314f;
        boolean z10 = c2806x != null && c2806x.f8087c.mo4184k();
        if (f61310b || z10) {
            if (z10) {
                f61310b = false;
                f61309a.getClass();
                m25375d();
                return;
            }
            return;
        }
        f61310b = true;
        C19132a c19132a = f61309a;
        c19132a.getClass();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        C2805w4 c2805w4 = new C2805w4(AppleMusicApplication.C10541a.m15193a(), new ComponentName(AppleMusicApplication.C10541a.m15193a(), (Class<?>) MediaPlaybackService.class));
        Bundle bundle = Bundle.EMPTY;
        int i12 = C0519d0.f1713a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Looper looper = looperMyLooper;
        C2554D c2554d = new C2554D(looper);
        C0519d0.m974S(new Handler(looper), new RunnableC2800w(c2554d, i11, new C2806x(contextM15193a, c2805w4, bundle, c19132a, looper, c2554d, c2805w4.f9207a.mo4659B() ? new C2692e(new C1252j(new C1252j.a(contextM15193a))) : null)));
        f61313e = c2554d;
        C2554D c2554d2 = f61313e;
        if (c2554d2 != null) {
            c2554d2.mo8594o(new RunnableC14724g(c2554d2, i10), AppleMusicApplication.C10541a.m15193a().getMainExecutor());
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m25374c(a aVar) {
        b bVar = new b();
        bVar.f61315a = aVar;
        f61312d.add(bVar);
        m25373b();
    }

    /* JADX INFO: renamed from: d */
    public static void m25375d() {
        C2806x c2806x = f61314f;
        if (c2806x != null) {
            c2806x.mo4094Y(C13653e.f47630a);
            Iterator<a> it = f61311c.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onBrowserConnected(c2806x);
                } catch (Exception unused) {
                }
            }
            HashSet<b> hashSet = f61312d;
            if (hashSet.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(hashSet);
            hashSet.clear();
            Iterator it2 = arrayList.iterator();
            C19981l.m26524f(it2, "iterator(...)");
            while (it2.hasNext()) {
                b bVar = (b) it2.next();
                try {
                    a aVar = bVar.f61315a;
                    if (aVar != null) {
                        aVar.onBrowserConnected(c2806x);
                    }
                } catch (Exception unused2) {
                }
                bVar.f61315a = null;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m25376e() {
        HashSet<b> hashSet = f61312d;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        Iterator it = arrayList.iterator();
        C19981l.m26524f(it, "iterator(...)");
        while (it.hasNext()) {
            b bVar = (b) it.next();
            try {
                a aVar = bVar.f61315a;
                if (aVar != null) {
                    aVar.onConnectionFailed();
                }
            } catch (Exception unused) {
            }
            bVar.f61315a = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m25377f(a listener) {
        C19981l.m26525g(listener, "listener");
        f61311c.remove(listener);
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: i */
    public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B controller, C2775r4 c2775r4, Bundle args) {
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(args, "args");
        return C13653e.f47630a.mo4140i(controller, c2775r4, args);
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: l */
    public final void mo4142l(C2544B controller) {
        C19981l.m26525g(controller, "controller");
        f61310b = false;
        f61314f = null;
        C2554D c2554d = f61313e;
        if (c2554d != null) {
            C2544B.m4069o0(c2554d);
        }
        f61313e = null;
        C13653e.f47630a.mo4142l(controller);
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: u */
    public final void mo4143u(C2544B controller, Bundle extras) {
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(extras, "extras");
        extras.size();
        C13653e.f47630a.mo4143u(controller, extras);
    }

    /* JADX INFO: renamed from: ia.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default void onBrowserConnected(C2806x mediaBrowser) {
            C19981l.m26525g(mediaBrowser, "mediaBrowser");
        }

        default void onConnectionFailed() {
        }
    }
}
