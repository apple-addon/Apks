package p089e;

import H.C1162f0;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p042bi.C3148l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f57046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3148l<t> f57047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f57048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f57049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f57050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f57051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f57052g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(Object dispatcher, Object callback) {
            l.g(dispatcher, "dispatcher");
            l.g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(0, (OnBackInvokedCallback) callback);
        }

        public static void b(Object dispatcher, Object callback) {
            l.g(dispatcher, "dispatcher");
            l.g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements A, InterfaceC4947c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2922u f57053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t f57054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f57055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ y f57056d;

        public c(y yVar, AbstractC2922u abstractC2922u, t onBackPressedCallback) {
            l.g(onBackPressedCallback, "onBackPressedCallback");
            this.f57056d = yVar;
            this.f57053a = abstractC2922u;
            this.f57054b = onBackPressedCallback;
            abstractC2922u.a(this);
        }

        @Override // p089e.InterfaceC4947c
        public final void cancel() {
            this.f57053a.d(this);
            this.f57054b.f57040b.remove(this);
            d dVar = this.f57055c;
            if (dVar != null) {
                dVar.cancel();
            }
            this.f57055c = null;
        }

        @Override // androidx.lifecycle.A
        public final void i(C c10, AbstractC2922u.a aVar) {
            if (aVar == AbstractC2922u.a.ON_START) {
                this.f57055c = this.f57056d.b(this.f57054b);
                return;
            }
            if (aVar != AbstractC2922u.a.ON_STOP) {
                if (aVar == AbstractC2922u.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                d dVar = this.f57055c;
                if (dVar != null) {
                    dVar.cancel();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d implements InterfaceC4947c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f57057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y f57058b;

        public d(y yVar, t onBackPressedCallback) {
            l.g(onBackPressedCallback, "onBackPressedCallback");
            this.f57058b = yVar;
            this.f57057a = onBackPressedCallback;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.internal.k, oi.a] */
        @Override // p089e.InterfaceC4947c
        public final void cancel() {
            y yVar = this.f57058b;
            C3148l<t> c3148l = yVar.f57047b;
            t tVar = this.f57057a;
            c3148l.remove(tVar);
            if (l.c(yVar.f57048c, tVar)) {
                tVar.a();
                yVar.f57048c = null;
            }
            tVar.f57040b.remove(this);
            ?? r10 = tVar.f57041c;
            if (r10 != 0) {
                r10.invoke();
            }
            tVar.f57041c = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((y) this.receiver).f();
            return Unit.f62964a;
        }
    }

    public y(Runnable runnable) {
        OnBackInvokedCallback zVar;
        this.f57046a = runnable;
        this.f57047b = new C3148l<>();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            if (i10 >= 34) {
                zVar = new z(new C1162f0(this, 1), new Y0.b(this, 1), new u(this), new v(this));
            } else {
                final w wVar = new w(this);
                zVar = new OnBackInvokedCallback() { // from class: e.x
                    public final void onBackInvoked() {
                        wVar.invoke();
                    }
                };
            }
            this.f57049d = zVar;
        }
    }

    public final void a(C owner, t onBackPressedCallback) {
        l.g(owner, "owner");
        l.g(onBackPressedCallback, "onBackPressedCallback");
        AbstractC2922u lifecycle = owner.getLifecycle();
        if (lifecycle.b() == AbstractC2922u.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.f57040b.add(new c(this, lifecycle, onBackPressedCallback));
        f();
        onBackPressedCallback.f57041c = new e(0, this, y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
    }

    public final d b(t onBackPressedCallback) {
        l.g(onBackPressedCallback, "onBackPressedCallback");
        this.f57047b.addLast(onBackPressedCallback);
        d dVar = new d(this, onBackPressedCallback);
        onBackPressedCallback.f57040b.add(dVar);
        f();
        onBackPressedCallback.f57041c = new A(0, this, y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        return dVar;
    }

    public final void c() {
        t tVarPrevious;
        t tVar = this.f57048c;
        if (tVar == null) {
            C3148l<t> c3148l = this.f57047b;
            ListIterator<t> listIterator = c3148l.listIterator(c3148l.size());
            do {
                if (!listIterator.hasPrevious()) {
                    tVarPrevious = null;
                    break;
                }
                tVarPrevious = listIterator.previous();
            } while (!tVarPrevious.f57039a);
            tVar = tVarPrevious;
        }
        this.f57048c = null;
        if (tVar != null) {
            tVar.a();
        }
    }

    public final void d() {
        t tVarPrevious;
        t tVar = this.f57048c;
        if (tVar == null) {
            C3148l<t> c3148l = this.f57047b;
            ListIterator<t> listIterator = c3148l.listIterator(c3148l.d());
            do {
                if (!listIterator.hasPrevious()) {
                    tVarPrevious = null;
                    break;
                }
                tVarPrevious = listIterator.previous();
            } while (!tVarPrevious.f57039a);
            tVar = tVarPrevious;
        }
        this.f57048c = null;
        if (tVar != null) {
            tVar.b();
            return;
        }
        Runnable runnable = this.f57046a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f57050e;
        OnBackInvokedCallback onBackInvokedCallback = this.f57049d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f57051f) {
            a.a(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f57051f = true;
        } else {
            if (z10 || !this.f57051f) {
                return;
            }
            a.b(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f57051f = false;
        }
    }

    public final void f() {
        boolean z10 = this.f57052g;
        boolean z11 = false;
        C3148l<t> c3148l = this.f57047b;
        if (c3148l == null || !c3148l.isEmpty()) {
            Iterator<t> it = c3148l.iterator();
            while (it.hasNext()) {
                if (it.next().f57039a) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f57052g = z11;
        if (z11 == z10 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z11);
    }

    public y() {
        this(null);
    }
}
