package androidx.paging;

import ai.InterfaceC8527d;
import bi.C10080s;
import bi.C10083v;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p195J3.C2495e;
import p292Nj.AbstractC4044C;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p402T4.EnumC6285D;
import p625ei.C18311f;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;

/* JADX INFO: renamed from: androidx.paging.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public abstract class AbstractC9299T<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f33100k = 0;

    /* JADX INFO: renamed from: a */
    public final AbstractC9309b0<?, T> f33101a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4052G f33102b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4044C f33103c;

    /* JADX INFO: renamed from: d */
    public final C9301V<T> f33104d;

    /* JADX INFO: renamed from: e */
    public final d f33105e;

    /* JADX INFO: renamed from: f */
    public Runnable f33106f;

    /* JADX INFO: renamed from: g */
    public final int f33107g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f33108h;

    /* JADX INFO: renamed from: j */
    public final ArrayList f33109j;

    /* JADX INFO: renamed from: androidx.paging.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> {
        /* JADX INFO: renamed from: a */
        public abstract void mo13171a(T t9);

        /* JADX INFO: renamed from: b */
        public abstract void mo13172b(T t9);

        /* JADX INFO: renamed from: c */
        public abstract void mo13173c();
    }

    /* JADX INFO: renamed from: androidx.paging.T$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract void mo13174a(int i10, int i11);

        /* JADX INFO: renamed from: b */
        public abstract void mo13175b(int i10, int i11);

        /* JADX INFO: renamed from: c */
        public abstract void mo13176c(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.paging.T$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static C9318g m13177a(AbstractC4044C notifyDispatcher, AbstractC4044C fetchDispatcher, InterfaceC4052G coroutineScope, a aVar, d config, AbstractC9309b0.b.C26106b c26106b, AbstractC9309b0 pagingSource, Object obj) {
            Object obj2;
            AbstractC9309b0.b.C26106b c26106b2;
            C19981l.m26525g(pagingSource, "pagingSource");
            C19981l.m26525g(coroutineScope, "coroutineScope");
            C19981l.m26525g(notifyDispatcher, "notifyDispatcher");
            C19981l.m26525g(fetchDispatcher, "fetchDispatcher");
            C19981l.m26525g(config, "config");
            if (c26106b == null) {
                obj2 = obj;
                c26106b2 = (AbstractC9309b0.b.C26106b) C4101g.m6222d(C18311f.f58862a, new C9300U(pagingSource, new AbstractC9309b0.a.c(config.f33113d, obj2, config.f33112c), null));
            } else {
                obj2 = obj;
                c26106b2 = c26106b;
            }
            return new C9318g(notifyDispatcher, fetchDispatcher, coroutineScope, aVar, config, c26106b2, pagingSource, obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.T$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f33110a;

        /* JADX INFO: renamed from: b */
        public final int f33111b;

        /* JADX INFO: renamed from: c */
        public final boolean f33112c;

        /* JADX INFO: renamed from: d */
        public final int f33113d;

        /* JADX INFO: renamed from: androidx.paging.T$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public int f33114a = -1;

            /* JADX INFO: renamed from: b */
            public int f33115b = -1;

            /* JADX INFO: renamed from: c */
            public int f33116c = -1;

            /* JADX INFO: renamed from: d */
            public boolean f33117d = true;

            /* JADX INFO: renamed from: a */
            public final d m13178a() {
                if (this.f33115b < 0) {
                    this.f33115b = this.f33114a;
                }
                if (this.f33116c < 0) {
                    this.f33116c = this.f33114a * 3;
                }
                boolean z10 = this.f33117d;
                if (z10 || this.f33115b != 0) {
                    return new d(this.f33114a, this.f33115b, this.f33116c, z10);
                }
                throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
            }

            /* JADX INFO: renamed from: b */
            public final void m13179b(int i10) {
                if (i10 < 1) {
                    throw new IllegalArgumentException("Page size must be a positive number");
                }
                this.f33114a = i10;
            }
        }

        public d(int i10, int i11, int i12, boolean z10) {
            this.f33110a = i10;
            this.f33111b = i11;
            this.f33112c = z10;
            this.f33113d = i12;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.T$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public AbstractC9345x f33118a;

        /* JADX INFO: renamed from: b */
        public AbstractC9345x f33119b;

        /* JADX INFO: renamed from: c */
        public AbstractC9345x f33120c;

        /* JADX INFO: renamed from: androidx.paging.T$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f33121a;

            static {
                int[] iArr = new int[EnumC6285D.values().length];
                try {
                    iArr[EnumC6285D.REFRESH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6285D.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC6285D.APPEND.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f33121a = iArr;
            }
        }

        public e() {
            AbstractC9345x.c cVar = AbstractC9345x.c.f33377c;
            this.f33118a = cVar;
            this.f33119b = cVar;
            this.f33120c = cVar;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo13180a(EnumC6285D enumC6285D, AbstractC9345x abstractC9345x);

        /* JADX INFO: renamed from: b */
        public final void m13181b(EnumC6285D type, AbstractC9345x state) {
            C19981l.m26525g(type, "type");
            C19981l.m26525g(state, "state");
            int i10 = a.f33121a[type.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (C19981l.m26521c(this.f33120c, state)) {
                            return;
                        } else {
                            this.f33120c = state;
                        }
                    }
                } else if (C19981l.m26521c(this.f33119b, state)) {
                    return;
                } else {
                    this.f33119b = state;
                }
            } else if (C19981l.m26521c(this.f33118a, state)) {
                return;
            } else {
                this.f33118a = state;
            }
            mo13180a(type, state);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.T$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21233l<WeakReference<b>, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final f f33122a = new f(1);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(WeakReference<b> weakReference) {
            WeakReference<b> it = weakReference;
            C19981l.m26525g(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.T$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21233l<WeakReference<b>, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f33123a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(b bVar) {
            super(1);
            this.f33123a = bVar;
        }

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(WeakReference<b> weakReference) {
            WeakReference<b> it = weakReference;
            C19981l.m26525g(it, "it");
            return Boolean.valueOf(it.get() == null || it.get() == this.f33123a);
        }
    }

    public AbstractC9299T(AbstractC9309b0<?, T> pagingSource, InterfaceC4052G coroutineScope, AbstractC4044C notifyDispatcher, C9301V<T> c9301v, d config) {
        C19981l.m26525g(pagingSource, "pagingSource");
        C19981l.m26525g(coroutineScope, "coroutineScope");
        C19981l.m26525g(notifyDispatcher, "notifyDispatcher");
        C19981l.m26525g(config, "config");
        this.f33101a = pagingSource;
        this.f33102b = coroutineScope;
        this.f33103c = notifyDispatcher;
        this.f33104d = c9301v;
        this.f33105e = config;
        this.f33107g = (config.f33111b * 2) + config.f33110a;
        this.f33108h = new ArrayList();
        this.f33109j = new ArrayList();
    }

    /* JADX INFO: renamed from: A */
    public final void m13158A(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator<T> it = C10083v.m14468x0(this.f33108h).iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.mo13175b(i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m13159B(b callback) {
        C19981l.m26525g(callback, "callback");
        C10080s.m14407K(this.f33108h, new g(callback));
    }

    /* JADX INFO: renamed from: D */
    public void mo13160D(EnumC6285D loadType, AbstractC9345x.b loadState) {
        C19981l.m26525g(loadType, "loadType");
        C19981l.m26525g(loadState, "loadState");
    }

    /* JADX INFO: renamed from: d */
    public final void m13161d(b callback) {
        C19981l.m26525g(callback, "callback");
        ArrayList arrayList = this.f33108h;
        C10080s.m14407K(arrayList, f.f33122a);
        arrayList.add(new WeakReference(callback));
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo13162e(C9308b c9308b);

    /* JADX INFO: renamed from: f */
    public final AbstractC9320h<?, T> m13163f() {
        AbstractC9309b0<?, T> abstractC9309b0Mo13165n = mo13165n();
        if (abstractC9309b0Mo13165n instanceof C9342u) {
            AbstractC9320h<?, T> abstractC9320h = (AbstractC9320h<?, T>) ((C9342u) abstractC9309b0Mo13165n).f33364c;
            C19981l.m26523e(abstractC9320h, "null cannot be cast to non-null type androidx.paging.DataSource<*, T of androidx.paging.PagedList>");
            return abstractC9320h;
        }
        throw new IllegalStateException("Attempt to access dataSource on a PagedList that was instantiated with a " + abstractC9309b0Mo13165n.getClass().getSimpleName() + " instead of a DataSource");
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo13164g();

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        return this.f33104d.get(i10);
    }

    /* JADX INFO: renamed from: n */
    public AbstractC9309b0<?, T> mo13165n() {
        return this.f33101a;
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo13166q();

    /* JADX INFO: renamed from: r */
    public boolean mo13167r() {
        return mo13166q();
    }

    /* JADX INFO: renamed from: s */
    public final void m13168s(int i10) {
        C9301V<T> c9301v = this.f33104d;
        if (i10 < 0 || i10 >= c9301v.getSize()) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index: ", ", Size: ");
            sbM3981c.append(c9301v.getSize());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        c9301v.f33133g = C23539j.m29860h(i10 - c9301v.f33128b, 0, c9301v.f33132f - 1);
        mo13169u(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33104d.getSize();
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo13169u(int i10);

    /* JADX INFO: renamed from: y */
    public final void m13170y(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator<T> it = C10083v.m14468x0(this.f33108h).iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.mo13174a(i10, i11);
            }
        }
    }
}
