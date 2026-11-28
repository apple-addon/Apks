package p609e;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10073l;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p150H.C1803f0;
import p498Y0.C7877b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: e.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18214y {

    /* JADX INFO: renamed from: a */
    public final Runnable f58559a;

    /* JADX INFO: renamed from: b */
    public final C10073l<AbstractC18209t> f58560b;

    /* JADX INFO: renamed from: c */
    public AbstractC18209t f58561c;

    /* JADX INFO: renamed from: d */
    public final OnBackInvokedCallback f58562d;

    /* JADX INFO: renamed from: e */
    public OnBackInvokedDispatcher f58563e;

    /* JADX INFO: renamed from: f */
    public boolean f58564f;

    /* JADX INFO: renamed from: g */
    public boolean f58565g;

    /* JADX INFO: renamed from: e.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m24237a(Object dispatcher, Object callback) {
            C19981l.m26525g(dispatcher, "dispatcher");
            C19981l.m26525g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(0, (OnBackInvokedCallback) callback);
        }

        /* JADX INFO: renamed from: b */
        public static void m24238b(Object dispatcher, Object callback) {
            C19981l.m26525g(dispatcher, "dispatcher");
            C19981l.m26525g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: renamed from: e.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: renamed from: e.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC9129A, InterfaceC18192c {

        /* JADX INFO: renamed from: a */
        public final AbstractC9187u f58566a;

        /* JADX INFO: renamed from: b */
        public final AbstractC18209t f58567b;

        /* JADX INFO: renamed from: c */
        public d f58568c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C18214y f58569d;

        public c(C18214y c18214y, AbstractC9187u abstractC9187u, AbstractC18209t onBackPressedCallback) {
            C19981l.m26525g(onBackPressedCallback, "onBackPressedCallback");
            this.f58569d = c18214y;
            this.f58566a = abstractC9187u;
            this.f58567b = onBackPressedCallback;
            abstractC9187u.mo12769a(this);
        }

        @Override // p609e.InterfaceC18192c
        public final void cancel() {
            this.f58566a.mo12772d(this);
            this.f58567b.f58553b.remove(this);
            d dVar = this.f58568c;
            if (dVar != null) {
                dVar.cancel();
            }
            this.f58568c = null;
        }

        @Override // androidx.lifecycle.InterfaceC9129A
        /* JADX INFO: renamed from: i */
        public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            if (aVar == AbstractC9187u.a.ON_START) {
                this.f58568c = this.f58569d.m24232b(this.f58567b);
                return;
            }
            if (aVar != AbstractC9187u.a.ON_STOP) {
                if (aVar == AbstractC9187u.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                d dVar = this.f58568c;
                if (dVar != null) {
                    dVar.cancel();
                }
            }
        }
    }

    /* JADX INFO: renamed from: e.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements InterfaceC18192c {

        /* JADX INFO: renamed from: a */
        public final AbstractC18209t f58570a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18214y f58571b;

        public d(C18214y c18214y, AbstractC18209t onBackPressedCallback) {
            C19981l.m26525g(onBackPressedCallback, "onBackPressedCallback");
            this.f58571b = c18214y;
            this.f58570a = onBackPressedCallback;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.internal.k, oi.a] */
        @Override // p609e.InterfaceC18192c
        public final void cancel() {
            C18214y c18214y = this.f58571b;
            C10073l<AbstractC18209t> c10073l = c18214y.f58560b;
            AbstractC18209t abstractC18209t = this.f58570a;
            c10073l.remove(abstractC18209t);
            if (C19981l.m26521c(c18214y.f58561c, abstractC18209t)) {
                abstractC18209t.mo24226a();
                c18214y.f58561c = null;
            }
            abstractC18209t.f58553b.remove(this);
            ?? r10 = abstractC18209t.f58554c;
            if (r10 != 0) {
                r10.invoke();
            }
            abstractC18209t.f58554c = null;
        }
    }

    /* JADX INFO: renamed from: e.y$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((C18214y) this.receiver).m24236f();
            return Unit.f64582a;
        }
    }

    public C18214y(Runnable runnable) {
        OnBackInvokedCallback c18215z;
        this.f58559a = runnable;
        this.f58560b = new C10073l<>();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            if (i10 >= 34) {
                c18215z = new C18215z(new C1803f0(this, 1), new C7877b(this, 1), new C18210u(this), new C18211v(this));
            } else {
                final C18212w c18212w = new C18212w(this);
                c18215z = new OnBackInvokedCallback() { // from class: e.x
                    public final void onBackInvoked() {
                        c18212w.invoke();
                    }
                };
            }
            this.f58562d = c18215z;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24231a(InterfaceC9131C owner, AbstractC18209t onBackPressedCallback) {
        C19981l.m26525g(owner, "owner");
        C19981l.m26525g(onBackPressedCallback, "onBackPressedCallback");
        AbstractC9187u lifecycle = owner.getLifecycle();
        if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.f58553b.add(new c(this, lifecycle, onBackPressedCallback));
        m24236f();
        onBackPressedCallback.f58554c = new e(0, this, C18214y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
    }

    /* JADX INFO: renamed from: b */
    public final d m24232b(AbstractC18209t onBackPressedCallback) {
        C19981l.m26525g(onBackPressedCallback, "onBackPressedCallback");
        this.f58560b.addLast(onBackPressedCallback);
        d dVar = new d(this, onBackPressedCallback);
        onBackPressedCallback.f58553b.add(dVar);
        m24236f();
        onBackPressedCallback.f58554c = new C18183A(0, this, C18214y.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        return dVar;
    }

    /* JADX INFO: renamed from: c */
    public final void m24233c() {
        AbstractC18209t abstractC18209tPrevious;
        AbstractC18209t abstractC18209t = this.f58561c;
        if (abstractC18209t == null) {
            C10073l<AbstractC18209t> c10073l = this.f58560b;
            ListIterator<AbstractC18209t> listIterator = c10073l.listIterator(c10073l.size());
            do {
                if (!listIterator.hasPrevious()) {
                    abstractC18209tPrevious = null;
                    break;
                }
                abstractC18209tPrevious = listIterator.previous();
            } while (!abstractC18209tPrevious.f58552a);
            abstractC18209t = abstractC18209tPrevious;
        }
        this.f58561c = null;
        if (abstractC18209t != null) {
            abstractC18209t.mo24226a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m24234d() {
        AbstractC18209t abstractC18209tPrevious;
        AbstractC18209t abstractC18209t = this.f58561c;
        if (abstractC18209t == null) {
            C10073l<AbstractC18209t> c10073l = this.f58560b;
            ListIterator<AbstractC18209t> listIterator = c10073l.listIterator(c10073l.mo1339d());
            do {
                if (!listIterator.hasPrevious()) {
                    abstractC18209tPrevious = null;
                    break;
                }
                abstractC18209tPrevious = listIterator.previous();
            } while (!abstractC18209tPrevious.f58552a);
            abstractC18209t = abstractC18209tPrevious;
        }
        this.f58561c = null;
        if (abstractC18209t != null) {
            abstractC18209t.mo6725b();
            return;
        }
        Runnable runnable = this.f58559a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m24235e(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f58563e;
        OnBackInvokedCallback onBackInvokedCallback = this.f58562d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f58564f) {
            a.m24237a(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f58564f = true;
        } else {
            if (z10 || !this.f58564f) {
                return;
            }
            a.m24238b(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f58564f = false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24236f() {
        boolean z10 = this.f58565g;
        boolean z11 = false;
        C10073l<AbstractC18209t> c10073l = this.f58560b;
        if (c10073l == null || !c10073l.isEmpty()) {
            Iterator<AbstractC18209t> it = c10073l.iterator();
            while (it.hasNext()) {
                if (it.next().f58552a) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f58565g = z11;
        if (z11 == z10 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        m24235e(z11);
    }

    public C18214y() {
        this(null);
    }
}
