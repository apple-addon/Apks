package androidx.paging;

import J3.C1334e;
import Nj.C1699g;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public abstract class T<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f32604k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0<?, T> f32605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.G f32606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.C f32607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V<T> f32608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f32609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f32610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f32612h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f32613j;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> {
        public abstract void a(T t9);

        public abstract void b(T t9);

        public abstract void c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public abstract void a(int i10, int i11);

        public abstract void b(int i10, int i11);

        public abstract void c(int i10, int i11);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        public static C2934g a(Nj.C notifyDispatcher, Nj.C fetchDispatcher, Nj.G coroutineScope, a aVar, d config, b0.b.C0388b c0388b, b0 pagingSource, Object obj) {
            Object obj2;
            b0.b.C0388b c0388b2;
            kotlin.jvm.internal.l.g(pagingSource, "pagingSource");
            kotlin.jvm.internal.l.g(coroutineScope, "coroutineScope");
            kotlin.jvm.internal.l.g(notifyDispatcher, "notifyDispatcher");
            kotlin.jvm.internal.l.g(fetchDispatcher, "fetchDispatcher");
            kotlin.jvm.internal.l.g(config, "config");
            if (c0388b == null) {
                obj2 = obj;
                c0388b2 = (b0.b.C0388b) C1699g.d(p108ei.f.f57341a, new U(pagingSource, new b0.a.c(config.f32617d, obj2, config.f32616c), null));
            } else {
                obj2 = obj;
                c0388b2 = c0388b;
            }
            return new C2934g(notifyDispatcher, fetchDispatcher, coroutineScope, aVar, config, c0388b2, pagingSource, obj2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f32616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32617d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f32618a = -1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32619b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f32620c = -1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f32621d = true;

            public final d a() {
                if (this.f32619b < 0) {
                    this.f32619b = this.f32618a;
                }
                if (this.f32620c < 0) {
                    this.f32620c = this.f32618a * 3;
                }
                boolean z10 = this.f32621d;
                if (z10 || this.f32619b != 0) {
                    return new d(this.f32618a, this.f32619b, this.f32620c, z10);
                }
                throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
            }

            public final void b(int i10) {
                if (i10 < 1) {
                    throw new IllegalArgumentException("Page size must be a positive number");
                }
                this.f32618a = i10;
            }
        }

        public d(int i10, int i11, int i12, boolean z10) {
            this.f32614a = i10;
            this.f32615b = i11;
            this.f32616c = z10;
            this.f32617d = i12;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AbstractC2950x f32622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AbstractC2950x f32623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AbstractC2950x f32624c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32625a;

            static {
                int[] iArr = new int[T4.D.values().length];
                try {
                    iArr[T4.D.REFRESH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[T4.D.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[T4.D.APPEND.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f32625a = iArr;
            }
        }

        public e() {
            AbstractC2950x.c cVar = AbstractC2950x.c.f32877c;
            this.f32622a = cVar;
            this.f32623b = cVar;
            this.f32624c = cVar;
        }

        public abstract void a(T4.D d10, AbstractC2950x abstractC2950x);

        public final void b(T4.D type, AbstractC2950x state) {
            kotlin.jvm.internal.l.g(type, "type");
            kotlin.jvm.internal.l.g(state, "state");
            int i10 = a.f32625a[type.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (kotlin.jvm.internal.l.c(this.f32624c, state)) {
                            return;
                        } else {
                            this.f32624c = state;
                        }
                    }
                } else if (kotlin.jvm.internal.l.c(this.f32623b, state)) {
                    return;
                } else {
                    this.f32623b = state;
                }
            } else if (kotlin.jvm.internal.l.c(this.f32622a, state)) {
                return;
            } else {
                this.f32622a = state;
            }
            a(type, state);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<WeakReference<b>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f32626a = new f(1);

        @Override // p308oi.l
        public final Boolean invoke(WeakReference<b> weakReference) {
            WeakReference<b> it = weakReference;
            kotlin.jvm.internal.l.g(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.l<WeakReference<b>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f32627a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(b bVar) {
            super(1);
            this.f32627a = bVar;
        }

        @Override // p308oi.l
        public final Boolean invoke(WeakReference<b> weakReference) {
            WeakReference<b> it = weakReference;
            kotlin.jvm.internal.l.g(it, "it");
            return Boolean.valueOf(it.get() == null || it.get() == this.f32627a);
        }
    }

    public T(b0<?, T> pagingSource, Nj.G coroutineScope, Nj.C notifyDispatcher, V<T> v9, d config) {
        kotlin.jvm.internal.l.g(pagingSource, "pagingSource");
        kotlin.jvm.internal.l.g(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.l.g(notifyDispatcher, "notifyDispatcher");
        kotlin.jvm.internal.l.g(config, "config");
        this.f32605a = pagingSource;
        this.f32606b = coroutineScope;
        this.f32607c = notifyDispatcher;
        this.f32608d = v9;
        this.f32609e = config;
        this.f32611g = (config.f32615b * 2) + config.f32614a;
        this.f32612h = new ArrayList();
        this.f32613j = new ArrayList();
    }

    public final void A(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator<T> it = p042bi.v.x0(this.f32612h).iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.b(i10, i11);
            }
        }
    }

    public final void B(b callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
        p042bi.s.K(this.f32612h, new g(callback));
    }

    public void D(T4.D loadType, AbstractC2950x.b loadState) {
        kotlin.jvm.internal.l.g(loadType, "loadType");
        kotlin.jvm.internal.l.g(loadState, "loadState");
    }

    public final void d(b callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
        ArrayList arrayList = this.f32612h;
        p042bi.s.K(arrayList, f.f32626a);
        arrayList.add(new WeakReference(callback));
    }

    public abstract void e(C2929b c2929b);

    public final AbstractC2935h<?, T> f() {
        b0<?, T> b0VarN = n();
        if (b0VarN instanceof C2947u) {
            AbstractC2935h<?, T> abstractC2935h = (AbstractC2935h<?, T>) ((C2947u) b0VarN).f32864c;
            kotlin.jvm.internal.l.e(abstractC2935h, "null cannot be cast to non-null type androidx.paging.DataSource<*, T of androidx.paging.PagedList>");
            return abstractC2935h;
        }
        throw new IllegalStateException("Attempt to access dataSource on a PagedList that was instantiated with a " + b0VarN.getClass().getSimpleName() + " instead of a DataSource");
    }

    public abstract Object g();

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        return this.f32608d.get(i10);
    }

    public b0<?, T> n() {
        return this.f32605a;
    }

    public abstract boolean q();

    public boolean r() {
        return q();
    }

    public final void s(int i10) {
        V<T> v9 = this.f32608d;
        if (i10 < 0 || i10 >= v9.getSize()) {
            StringBuilder sbC = C1334e.c(i10, "Index: ", ", Size: ");
            sbC.append(v9.getSize());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        v9.f32637g = p425ui.j.h(i10 - v9.f32632b, 0, v9.f32636f - 1);
        u(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32608d.getSize();
    }

    public abstract void u(int i10);

    public final void y(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator<T> it = p042bi.v.x0(this.f32612h).iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.a(i10, i11);
            }
        }
    }
}
