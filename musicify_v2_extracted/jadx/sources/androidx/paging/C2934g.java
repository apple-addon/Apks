package androidx.paging;

import Nj.C1699g;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.paging.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2934g<K, V> extends T<V> {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f32728Y = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f32729H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f32730L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f32731M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f32732Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f32733T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f32734U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f32735V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f32736W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final r<K, V> f32737X;
    public final b0<K, V> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final T.a<V> f32738x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K f32739y;

    /* JADX INFO: renamed from: androidx.paging.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.ContiguousPagedList$tryDispatchBoundaryCallbacks$1", f = "ContiguousPagedList.jvm.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2934g<K, V> f32740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f32741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f32742c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2934g<K, V> c2934g, boolean z10, boolean z11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32740a = c2934g;
            this.f32741b = z10;
            this.f32742c = z11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f32740a, this.f32741b, this.f32742c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            int i10 = C2934g.f32728Y;
            this.f32740a.E(this.f32741b, this.f32742c);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public C2934g(Nj.C notifyDispatcher, Nj.C backgroundDispatcher, Nj.G coroutineScope, T.a aVar, T.d config, b0.b.C0388b initialPage, b0 pagingSource, Object obj) {
        b0.b.C0388b c0388b;
        super(pagingSource, coroutineScope, notifyDispatcher, new V(), config);
        kotlin.jvm.internal.l.g(pagingSource, "pagingSource");
        kotlin.jvm.internal.l.g(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.l.g(notifyDispatcher, "notifyDispatcher");
        kotlin.jvm.internal.l.g(backgroundDispatcher, "backgroundDispatcher");
        kotlin.jvm.internal.l.g(config, "config");
        kotlin.jvm.internal.l.g(initialPage, "initialPage");
        this.l = pagingSource;
        this.f32738x = aVar;
        this.f32739y = obj;
        this.f32733T = Log.LOG_LEVEL_OFF;
        this.f32734U = Integer.MIN_VALUE;
        boolean z10 = false;
        this.f32736W = false;
        r.a aVar2 = this.f32608d;
        kotlin.jvm.internal.l.e(aVar2, "null cannot be cast to non-null type androidx.paging.LegacyPageFetcher.KeyProvider<K of androidx.paging.ContiguousPagedList>");
        this.f32737X = new r<>(coroutineScope, config, pagingSource, notifyDispatcher, backgroundDispatcher, this, aVar2);
        boolean z11 = config.f32616c;
        int i10 = initialPage.f32700d;
        if (z11) {
            V<T> v9 = this.f32608d;
            int i11 = i10 != Integer.MIN_VALUE ? i10 : 0;
            int i12 = initialPage.f32701e;
            int i13 = i12 != Integer.MIN_VALUE ? i12 : 0;
            if (i10 != Integer.MIN_VALUE && i12 != Integer.MIN_VALUE) {
                z10 = true;
            }
            v9.q(i11, initialPage, i13, 0, this, z10);
            c0388b = initialPage;
        } else {
            c0388b = initialPage;
            this.f32608d.q(0, c0388b, 0, i10 != Integer.MIN_VALUE ? i10 : 0, this, false);
        }
        H(T4.D.REFRESH, c0388b.f32697a);
    }

    @Override // androidx.paging.T
    public final void D(T4.D loadType, AbstractC2950x.b loadState) {
        kotlin.jvm.internal.l.g(loadType, "loadType");
        kotlin.jvm.internal.l.g(loadState, "loadState");
        this.f32737X.f32852i.b(loadType, loadState);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void E(boolean z10, boolean z11) {
        V<T> v9 = this.f32608d;
        T.a<V> aVar = this.f32738x;
        if (z10) {
            kotlin.jvm.internal.l.d(aVar);
            aVar.b((V) p042bi.v.b0(((b0.b.C0388b) p042bi.v.b0(v9.f32631a)).f32697a));
        }
        if (z11) {
            kotlin.jvm.internal.l.d(aVar);
            aVar.a((V) p042bi.v.l0(((b0.b.C0388b) p042bi.v.l0(v9.f32631a)).f32697a));
        }
    }

    public final void F(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator it = p042bi.v.x0(this.f32612h).iterator();
        while (it.hasNext()) {
            T.b bVar = (T.b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.c(i10, i11);
            }
        }
    }

    public final void H(T4.D d10, List<? extends V> list) {
        if (this.f32738x != null) {
            T4.g0 g0Var = this.f32608d;
            boolean z10 = g0Var.getSize() == 0;
            boolean z11 = !z10 && d10 == T4.D.PREPEND && list.isEmpty();
            boolean z12 = !z10 && d10 == T4.D.APPEND && list.isEmpty();
            if (this.f32733T == Integer.MAX_VALUE) {
                this.f32733T = g0Var.getSize();
            }
            if (this.f32734U == Integer.MIN_VALUE) {
                this.f32734U = 0;
            }
            if (z10 || z11 || z12) {
                C1699g.c(this.f32606b, this.f32607c, null, new C2933f(z10, this, z11, z12, null), 2);
            }
        }
    }

    public final void I(boolean z10) {
        boolean z11 = this.f32731M;
        T.d dVar = this.f32609e;
        boolean z12 = z11 && this.f32733T <= dVar.f32615b;
        boolean z13 = this.f32732Q && this.f32734U >= (this.f32608d.getSize() - 1) - dVar.f32615b;
        if (z12 || z13) {
            if (z12) {
                this.f32731M = false;
            }
            if (z13) {
                this.f32732Q = false;
            }
            if (z10) {
                C1699g.c(this.f32606b, this.f32607c, null, new a(this, z12, z13, null), 2);
            } else {
                E(z12, z13);
            }
        }
    }

    @Override // androidx.paging.T
    public final void e(C2929b callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
        C2945s c2945s = this.f32737X.f32852i;
        c2945s.getClass();
        callback.invoke(T4.D.REFRESH, c2945s.f32622a);
        callback.invoke(T4.D.PREPEND, c2945s.f32623b);
        callback.invoke(T4.D.APPEND, c2945s.f32624c);
    }

    @Override // androidx.paging.T
    public final K g() {
        d0<K, V> d0Var;
        K kB;
        V<T> v9 = this.f32608d;
        v9.getClass();
        T.d config = this.f32609e;
        kotlin.jvm.internal.l.g(config, "config");
        ArrayList arrayList = v9.f32631a;
        if (arrayList.isEmpty()) {
            d0Var = null;
        } else {
            d0Var = new d0<>(p042bi.v.M0(arrayList), Integer.valueOf(v9.f32632b + v9.f32637g), new T4.b0(config.f32616c, config.f32614a, config.f32615b, config.f32617d, 32), v9.f32632b);
        }
        return (d0Var == null || (kB = this.l.b(d0Var)) == null) ? this.f32739y : kB;
    }

    @Override // androidx.paging.T
    public final b0<K, V> n() {
        return this.l;
    }

    @Override // androidx.paging.T
    public final boolean q() {
        return this.f32737X.f32851h.get();
    }

    @Override // androidx.paging.T
    public final void u(int i10) {
        int i11 = this.f32609e.f32615b;
        V<T> v9 = this.f32608d;
        int i12 = v9.f32632b;
        int i13 = i11 - (i10 - i12);
        int i14 = ((i11 + i10) + 1) - (i12 + v9.f32636f);
        int iMax = Math.max(i13, this.f32729H);
        this.f32729H = iMax;
        r<K, V> rVar = this.f32737X;
        if (iMax > 0) {
            AbstractC2950x abstractC2950x = rVar.f32852i.f32623b;
            if ((abstractC2950x instanceof AbstractC2950x.c) && !abstractC2950x.f32874a) {
                rVar.c();
            }
        }
        int iMax2 = Math.max(i14, this.f32730L);
        this.f32730L = iMax2;
        if (iMax2 > 0) {
            AbstractC2950x abstractC2950x2 = rVar.f32852i.f32624c;
            if ((abstractC2950x2 instanceof AbstractC2950x.c) && !abstractC2950x2.f32874a) {
                rVar.b();
            }
        }
        this.f32733T = Math.min(this.f32733T, i10);
        this.f32734U = Math.max(this.f32734U, i10);
        I(true);
    }
}
