package p212k;

import F.C1094b;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f61551a = new c(new d());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f61552b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p352r2.f f61553c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p352r2.f f61554d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f61555e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f61556f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1094b<WeakReference<f>> f61557g = new C1094b<>(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f61558h = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f61559j = new Object();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f61560a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayDeque f61561b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f61562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Runnable f61563d;

        public c(d dVar) {
            this.f61562c = dVar;
        }

        public final void a() {
            synchronized (this.f61560a) {
                try {
                    Runnable runnable = (Runnable) this.f61561b.poll();
                    this.f61563d = runnable;
                    if (runnable != null) {
                        this.f61562c.execute(runnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(final Runnable runnable) {
            synchronized (this.f61560a) {
                try {
                    this.f61561b.add(new Runnable() { // from class: k.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            Runnable runnable2 = runnable;
                            f.c cVar = this.f61564a;
                            cVar.getClass();
                            try {
                                runnable2.run();
                            } finally {
                                cVar.a();
                            }
                        }
                    });
                    if (this.f61563d == null) {
                        a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    public static boolean i(Context context) {
        if (f61555e == null) {
            try {
                int i10 = u.f61672a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) u.class), u.a.a() | 128).metaData;
                if (bundle != null) {
                    f61555e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f61555e = Boolean.FALSE;
            }
        }
        return f61555e.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(h hVar) {
        synchronized (f61558h) {
            try {
                C1094b<WeakReference<f>> c1094b = f61557g;
                c1094b.getClass();
                C1094b.a aVar = new C1094b.a();
                while (aVar.hasNext()) {
                    f fVar = (f) ((WeakReference) aVar.next()).get();
                    if (fVar == hVar || fVar == null) {
                        aVar.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean d();

    public abstract <T extends View> T e(int i10);

    public Context f() {
        return null;
    }

    public abstract void g();

    public abstract void h();

    public abstract void j();

    public abstract void k();

    public abstract void l();

    public abstract boolean n(int i10);

    public abstract void o(int i10);

    public abstract void p(View view);

    public abstract void q(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void r(CharSequence charSequence);

    public abstract p289o.b s(o.b.a aVar);
}
