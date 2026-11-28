package androidx.paging;

import Nj.C1699g;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.G f32844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T.d f32845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0<K, V> f32846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.C f32847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.C f32848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2934g f32849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a<K> f32850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f32851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2945s f32852i;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<K> {
        K e();

        K g();
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32853a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32853a = iArr;
        }
    }

    public r(Nj.G pagedListScope, T.d config, b0 source, Nj.C notifyDispatcher, Nj.C fetchDispatcher, C2934g c2934g, a keyProvider) {
        kotlin.jvm.internal.l.g(pagedListScope, "pagedListScope");
        kotlin.jvm.internal.l.g(config, "config");
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(notifyDispatcher, "notifyDispatcher");
        kotlin.jvm.internal.l.g(fetchDispatcher, "fetchDispatcher");
        kotlin.jvm.internal.l.g(keyProvider, "keyProvider");
        this.f32844a = pagedListScope;
        this.f32845b = config;
        this.f32846c = source;
        this.f32847d = notifyDispatcher;
        this.f32848e = fetchDispatcher;
        this.f32849f = c2934g;
        this.f32850g = keyProvider;
        this.f32851h = new AtomicBoolean(false);
        this.f32852i = new C2945s(this);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7 A[PHI: r16
      0x00a7: PHI (r16v1 int) = (r16v0 int), (r5v1 int) binds: [B:51:0x00fd, B:34:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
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
    public final void a(T4.D type, b0.b.C0388b<K, V> page) {
        boolean z10;
        int i10;
        if (this.f32851h.get()) {
            return;
        }
        C2934g c2934g = this.f32849f;
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(page, "page");
        V<T> v9 = c2934g.f32608d;
        int i11 = v9.f32632b;
        int i12 = v9.f32637g + i11;
        int i13 = (v9.f32636f / 2) + i11;
        int i14 = 1;
        int i15 = 0;
        boolean z11 = i12 > i13;
        ArrayList arrayList = v9.f32631a;
        List<V> list = page.f32697a;
        boolean z12 = c2934g.f32736W;
        int i16 = c2934g.f32611g;
        T.d dVar = c2934g.f32609e;
        if (z12) {
            dVar.getClass();
            if (v9.f32636f + list.size() <= Integer.MAX_VALUE || arrayList.size() <= 1 || v9.f32636f < i16) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (type == T4.D.APPEND) {
            if (!z10 || z11) {
                int size = list.size();
                if (size != 0) {
                    arrayList.add(page);
                    v9.f32636f += size;
                    int iMin = Math.min(v9.f32633c, size);
                    int i17 = size - iMin;
                    if (iMin != 0) {
                        v9.f32633c -= iMin;
                    }
                    int i18 = (v9.f32632b + v9.f32636f) - size;
                    c2934g.y(i18, iMin);
                    c2934g.A(i18 + iMin, i17);
                }
                int size2 = c2934g.f32730L - list.size();
                c2934g.f32730L = size2;
                if (size2 > 0 && !list.isEmpty()) {
                    i10 = i14;
                }
            } else {
                c2934g.f32730L = 0;
                i14 = 1;
            }
            i10 = 0;
        } else {
            i14 = 1;
            if (type != T4.D.PREPEND) {
                throw new IllegalArgumentException("unexpected result type " + type);
            }
            if (z10 && z11) {
                c2934g.f32729H = 0;
            } else {
                int size3 = list.size();
                if (size3 != 0) {
                    arrayList.add(0, page);
                    v9.f32636f += size3;
                    int iMin2 = Math.min(v9.f32632b, size3);
                    int i19 = size3 - iMin2;
                    if (iMin2 != 0) {
                        v9.f32632b -= iMin2;
                    }
                    v9.f32634d -= i19;
                    c2934g.y(v9.f32632b, iMin2);
                    c2934g.A(0, i19);
                    c2934g.f32733T += i19;
                    c2934g.f32734U += i19;
                }
                int size4 = c2934g.f32729H - list.size();
                c2934g.f32729H = size4;
                if (size4 > 0 && !list.isEmpty()) {
                    i10 = i14;
                }
            }
            i10 = 0;
        }
        AbstractC2950x.c cVar = AbstractC2950x.c.f32877c;
        if (z12) {
            r<K, V> rVar = c2934g.f32737X;
            if (z11) {
                if (!(rVar.f32852i.f32623b instanceof AbstractC2950x.b)) {
                    boolean z13 = c2934g.f32735V;
                    dVar.getClass();
                    int i20 = 0;
                    while (v9.r(i16, 0)) {
                        int size5 = ((b0.b.C0388b) arrayList.remove(0)).f32697a.size();
                        i20 += size5;
                        v9.f32636f -= size5;
                    }
                    int i21 = v9.f32637g - i20;
                    v9.f32637g = i21 >= 0 ? i21 : 0;
                    if (i20 > 0) {
                        if (z13) {
                            int i22 = v9.f32632b;
                            v9.f32632b = i22 + i20;
                            c2934g.y(i22, i20);
                        } else {
                            v9.f32634d += i20;
                            c2934g.F(v9.f32632b, i20);
                        }
                    }
                    if (i20 > 0) {
                        rVar.f32852i.b(T4.D.PREPEND, cVar);
                    }
                }
            } else if (!(rVar.f32852i.f32624c instanceof AbstractC2950x.b)) {
                boolean z14 = c2934g.f32735V;
                dVar.getClass();
                while (v9.r(i16, arrayList.size() - 1)) {
                    int size6 = ((b0.b.C0388b) arrayList.remove(arrayList.size() - 1)).f32697a.size();
                    i15 += size6;
                    v9.f32636f -= size6;
                }
                int i23 = v9.f32637g;
                int i24 = v9.f32636f;
                int i25 = i24 - 1;
                if (i23 > i25) {
                    i23 = i25;
                }
                v9.f32637g = i23;
                if (i15 > 0) {
                    int i26 = v9.f32632b + i24;
                    if (z14) {
                        v9.f32633c += i15;
                        c2934g.y(i26, i15);
                    } else {
                        c2934g.F(i26, i15);
                    }
                }
                if (i15 > 0) {
                    rVar.f32852i.b(T4.D.APPEND, cVar);
                }
            }
        }
        c2934g.H(type, list);
        if (i10 == 0) {
            C2945s c2945s = this.f32852i;
            if (list.isEmpty()) {
                cVar = AbstractC2950x.c.f32876b;
            }
            c2945s.b(type, cVar);
            return;
        }
        int i27 = b.f32853a[type.ordinal()];
        if (i27 == i14) {
            c();
        } else {
            if (i27 != 2) {
                throw new IllegalStateException("Can only fetch more during append/prepend");
            }
            b();
        }
    }

    public final void b() {
        K kE = this.f32850g.e();
        if (kE == null) {
            T4.D d10 = T4.D.APPEND;
            b0.b.C0388b<K, V> c0388b = b0.b.C0388b.f32696f;
            kotlin.jvm.internal.l.e(c0388b, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>");
            a(d10, c0388b);
            return;
        }
        C2945s c2945s = this.f32852i;
        T4.D d11 = T4.D.APPEND;
        c2945s.b(d11, AbstractC2950x.b.f32875b);
        T.d dVar = this.f32845b;
        C2946t c2946t = new C2946t(this, new b0.a.C0387a(dVar.f32614a, kE, dVar.f32616c), d11, null);
        C1699g.c(this.f32844a, this.f32848e, null, c2946t, 2);
    }

    public final void c() {
        K kG = this.f32850g.g();
        if (kG == null) {
            T4.D d10 = T4.D.PREPEND;
            b0.b.C0388b<K, V> c0388b = b0.b.C0388b.f32696f;
            kotlin.jvm.internal.l.e(c0388b, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>");
            a(d10, c0388b);
            return;
        }
        C2945s c2945s = this.f32852i;
        T4.D d11 = T4.D.PREPEND;
        c2945s.b(d11, AbstractC2950x.b.f32875b);
        T.d dVar = this.f32845b;
        C2946t c2946t = new C2946t(this, new b0.a.b(dVar.f32614a, kG, dVar.f32616c), d11, null);
        C1699g.c(this.f32844a, this.f32848e, null, c2946t, 2);
    }
}
