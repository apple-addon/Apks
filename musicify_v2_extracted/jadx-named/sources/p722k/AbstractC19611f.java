package p722k;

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
import p108F.C1201b;
import p784o.AbstractC20923b;
import p843r2.C22905f;

/* JADX INFO: renamed from: k.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19611f {

    /* JADX INFO: renamed from: a */
    public static final c f63149a = new c(new d());

    /* JADX INFO: renamed from: b */
    public static int f63150b = -100;

    /* JADX INFO: renamed from: c */
    public static C22905f f63151c = null;

    /* JADX INFO: renamed from: d */
    public static C22905f f63152d = null;

    /* JADX INFO: renamed from: e */
    public static Boolean f63153e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f63154f = false;

    /* JADX INFO: renamed from: g */
    public static final C1201b<WeakReference<AbstractC19611f>> f63155g = new C1201b<>(null);

    /* JADX INFO: renamed from: h */
    public static final Object f63156h = new Object();

    /* JADX INFO: renamed from: j */
    public static final Object f63157j = new Object();

    /* JADX INFO: renamed from: k.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static LocaleList m26121a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: renamed from: k.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static LocaleList m26122a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* JADX INFO: renamed from: b */
        public static void m26123b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: k.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Executor {

        /* JADX INFO: renamed from: a */
        public final Object f63158a = new Object();

        /* JADX INFO: renamed from: b */
        public final ArrayDeque f63159b = new ArrayDeque();

        /* JADX INFO: renamed from: c */
        public final d f63160c;

        /* JADX INFO: renamed from: d */
        public Runnable f63161d;

        public c(d dVar) {
            this.f63160c = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m26124a() {
            synchronized (this.f63158a) {
                try {
                    Runnable runnable = (Runnable) this.f63159b.poll();
                    this.f63161d = runnable;
                    if (runnable != null) {
                        this.f63160c.execute(runnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(final Runnable runnable) {
            synchronized (this.f63158a) {
                try {
                    this.f63159b.add(new Runnable() { // from class: k.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            Runnable runnable2 = runnable;
                            AbstractC19611f.c cVar = this.f63162a;
                            cVar.getClass();
                            try {
                                runnable2.run();
                            } finally {
                                cVar.m26124a();
                            }
                        }
                    });
                    if (this.f63161d == null) {
                        m26124a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m26104i(Context context) {
        if (f63153e == null) {
            try {
                int i10 = ServiceC19626u.f63272a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ServiceC19626u.class), ServiceC19626u.a.m26171a() | 128).metaData;
                if (bundle != null) {
                    f63153e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f63153e = Boolean.FALSE;
            }
        }
        return f63153e.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static void m26105m(LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h) {
        synchronized (f63156h) {
            try {
                C1201b<WeakReference<AbstractC19611f>> c1201b = f63155g;
                c1201b.getClass();
                C1201b.a aVar = new C1201b.a();
                while (aVar.hasNext()) {
                    AbstractC19611f abstractC19611f = (AbstractC19611f) ((WeakReference) aVar.next()).get();
                    if (abstractC19611f == layoutInflaterFactory2C19613h || abstractC19611f == null) {
                        aVar.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo26106c(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo26107d();

    /* JADX INFO: renamed from: e */
    public abstract <T extends View> T mo26108e(int i10);

    /* JADX INFO: renamed from: f */
    public Context mo26109f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo26110g();

    /* JADX INFO: renamed from: h */
    public abstract void mo26111h();

    /* JADX INFO: renamed from: j */
    public abstract void mo26112j();

    /* JADX INFO: renamed from: k */
    public abstract void mo26113k();

    /* JADX INFO: renamed from: l */
    public abstract void mo26114l();

    /* JADX INFO: renamed from: n */
    public abstract boolean mo26115n(int i10);

    /* JADX INFO: renamed from: o */
    public abstract void mo26116o(int i10);

    /* JADX INFO: renamed from: p */
    public abstract void mo26117p(View view);

    /* JADX INFO: renamed from: q */
    public abstract void mo26118q(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: r */
    public abstract void mo26119r(CharSequence charSequence);

    /* JADX INFO: renamed from: s */
    public abstract AbstractC20923b mo26120s(AbstractC20923b.a aVar);
}
