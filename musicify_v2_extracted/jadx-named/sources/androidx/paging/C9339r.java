package androidx.paging;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p292Nj.AbstractC4044C;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9339r<K, V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4052G f33344a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9299T.d f33345b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9309b0<K, V> f33346c;

    /* JADX INFO: renamed from: d */
    public final AbstractC4044C f33347d;

    /* JADX INFO: renamed from: e */
    public final AbstractC4044C f33348e;

    /* JADX INFO: renamed from: f */
    public final C9318g f33349f;

    /* JADX INFO: renamed from: g */
    public final a<K> f33350g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f33351h;

    /* JADX INFO: renamed from: i */
    public final C9340s f33352i;

    /* JADX INFO: renamed from: androidx.paging.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<K> {
        /* JADX INFO: renamed from: e */
        K mo13182e();

        /* JADX INFO: renamed from: g */
        K mo13183g();
    }

    /* JADX INFO: renamed from: androidx.paging.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33353a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33353a = iArr;
        }
    }

    public C9339r(InterfaceC4052G pagedListScope, AbstractC9299T.d config, AbstractC9309b0 source, AbstractC4044C notifyDispatcher, AbstractC4044C fetchDispatcher, C9318g c9318g, a keyProvider) {
        C19981l.m26525g(pagedListScope, "pagedListScope");
        C19981l.m26525g(config, "config");
        C19981l.m26525g(source, "source");
        C19981l.m26525g(notifyDispatcher, "notifyDispatcher");
        C19981l.m26525g(fetchDispatcher, "fetchDispatcher");
        C19981l.m26525g(keyProvider, "keyProvider");
        this.f33344a = pagedListScope;
        this.f33345b = config;
        this.f33346c = source;
        this.f33347d = notifyDispatcher;
        this.f33348e = fetchDispatcher;
        this.f33349f = c9318g;
        this.f33350g = keyProvider;
        this.f33351h = new AtomicBoolean(false);
        this.f33352i = new C9340s(this);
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
    /* JADX INFO: renamed from: a */
    public final void m13218a(EnumC6285D type, AbstractC9309b0.b.C26106b<K, V> page) {
        boolean z10;
        int i10;
        if (this.f33351h.get()) {
            return;
        }
        C9318g c9318g = this.f33349f;
        C19981l.m26525g(type, "type");
        C19981l.m26525g(page, "page");
        C9301V<T> c9301v = c9318g.f33104d;
        int i11 = c9301v.f33128b;
        int i12 = c9301v.f33133g + i11;
        int i13 = (c9301v.f33132f / 2) + i11;
        int i14 = 1;
        int i15 = 0;
        boolean z11 = i12 > i13;
        ArrayList arrayList = c9301v.f33127a;
        List<V> list = page.f33194a;
        boolean z12 = c9318g.f33233W;
        int i16 = c9318g.f33107g;
        AbstractC9299T.d dVar = c9318g.f33105e;
        if (z12) {
            dVar.getClass();
            if (c9301v.f33132f + list.size() <= Integer.MAX_VALUE || arrayList.size() <= 1 || c9301v.f33132f < i16) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if (type == EnumC6285D.APPEND) {
            if (!z10 || z11) {
                int size = list.size();
                if (size != 0) {
                    arrayList.add(page);
                    c9301v.f33132f += size;
                    int iMin = Math.min(c9301v.f33129c, size);
                    int i17 = size - iMin;
                    if (iMin != 0) {
                        c9301v.f33129c -= iMin;
                    }
                    int i18 = (c9301v.f33128b + c9301v.f33132f) - size;
                    c9318g.m13170y(i18, iMin);
                    c9318g.m13158A(i18 + iMin, i17);
                }
                int size2 = c9318g.f33227L - list.size();
                c9318g.f33227L = size2;
                if (size2 > 0 && !list.isEmpty()) {
                    i10 = i14;
                }
            } else {
                c9318g.f33227L = 0;
                i14 = 1;
            }
            i10 = 0;
        } else {
            i14 = 1;
            if (type != EnumC6285D.PREPEND) {
                throw new IllegalArgumentException("unexpected result type " + type);
            }
            if (z10 && z11) {
                c9318g.f33226H = 0;
            } else {
                int size3 = list.size();
                if (size3 != 0) {
                    arrayList.add(0, page);
                    c9301v.f33132f += size3;
                    int iMin2 = Math.min(c9301v.f33128b, size3);
                    int i19 = size3 - iMin2;
                    if (iMin2 != 0) {
                        c9301v.f33128b -= iMin2;
                    }
                    c9301v.f33130d -= i19;
                    c9318g.m13170y(c9301v.f33128b, iMin2);
                    c9318g.m13158A(0, i19);
                    c9318g.f33230T += i19;
                    c9318g.f33231U += i19;
                }
                int size4 = c9318g.f33226H - list.size();
                c9318g.f33226H = size4;
                if (size4 > 0 && !list.isEmpty()) {
                    i10 = i14;
                }
            }
            i10 = 0;
        }
        AbstractC9345x.c cVar = AbstractC9345x.c.f33377c;
        if (z12) {
            C9339r<K, V> c9339r = c9318g.f33234X;
            if (z11) {
                if (!(c9339r.f33352i.f33119b instanceof AbstractC9345x.b)) {
                    boolean z13 = c9318g.f33232V;
                    dVar.getClass();
                    int i20 = 0;
                    while (c9301v.m13185r(i16, 0)) {
                        int size5 = ((AbstractC9309b0.b.C26106b) arrayList.remove(0)).f33194a.size();
                        i20 += size5;
                        c9301v.f33132f -= size5;
                    }
                    int i21 = c9301v.f33133g - i20;
                    c9301v.f33133g = i21 >= 0 ? i21 : 0;
                    if (i20 > 0) {
                        if (z13) {
                            int i22 = c9301v.f33128b;
                            c9301v.f33128b = i22 + i20;
                            c9318g.m13170y(i22, i20);
                        } else {
                            c9301v.f33130d += i20;
                            c9318g.m13200F(c9301v.f33128b, i20);
                        }
                    }
                    if (i20 > 0) {
                        c9339r.f33352i.m13181b(EnumC6285D.PREPEND, cVar);
                    }
                }
            } else if (!(c9339r.f33352i.f33120c instanceof AbstractC9345x.b)) {
                boolean z14 = c9318g.f33232V;
                dVar.getClass();
                while (c9301v.m13185r(i16, arrayList.size() - 1)) {
                    int size6 = ((AbstractC9309b0.b.C26106b) arrayList.remove(arrayList.size() - 1)).f33194a.size();
                    i15 += size6;
                    c9301v.f33132f -= size6;
                }
                int i23 = c9301v.f33133g;
                int i24 = c9301v.f33132f;
                int i25 = i24 - 1;
                if (i23 > i25) {
                    i23 = i25;
                }
                c9301v.f33133g = i23;
                if (i15 > 0) {
                    int i26 = c9301v.f33128b + i24;
                    if (z14) {
                        c9301v.f33129c += i15;
                        c9318g.m13170y(i26, i15);
                    } else {
                        c9318g.m13200F(i26, i15);
                    }
                }
                if (i15 > 0) {
                    c9339r.f33352i.m13181b(EnumC6285D.APPEND, cVar);
                }
            }
        }
        c9318g.m13201H(type, list);
        if (i10 == 0) {
            C9340s c9340s = this.f33352i;
            if (list.isEmpty()) {
                cVar = AbstractC9345x.c.f33376b;
            }
            c9340s.m13181b(type, cVar);
            return;
        }
        int i27 = b.f33353a[type.ordinal()];
        if (i27 == i14) {
            m13220c();
        } else {
            if (i27 != 2) {
                throw new IllegalStateException("Can only fetch more during append/prepend");
            }
            m13219b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13219b() {
        K kMo13182e = this.f33350g.mo13182e();
        if (kMo13182e == null) {
            EnumC6285D enumC6285D = EnumC6285D.APPEND;
            AbstractC9309b0.b.C26106b<K, V> c26106b = AbstractC9309b0.b.C26106b.f33193f;
            C19981l.m26523e(c26106b, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>");
            m13218a(enumC6285D, c26106b);
            return;
        }
        C9340s c9340s = this.f33352i;
        EnumC6285D enumC6285D2 = EnumC6285D.APPEND;
        c9340s.m13181b(enumC6285D2, AbstractC9345x.b.f33375b);
        AbstractC9299T.d dVar = this.f33345b;
        C9341t c9341t = new C9341t(this, new AbstractC9309b0.a.C26105a(dVar.f33110a, kMo13182e, dVar.f33112c), enumC6285D2, null);
        C4101g.m6221c(this.f33344a, this.f33348e, null, c9341t, 2);
    }

    /* JADX INFO: renamed from: c */
    public final void m13220c() {
        K kMo13183g = this.f33350g.mo13183g();
        if (kMo13183g == null) {
            EnumC6285D enumC6285D = EnumC6285D.PREPEND;
            AbstractC9309b0.b.C26106b<K, V> c26106b = AbstractC9309b0.b.C26106b.f33193f;
            C19981l.m26523e(c26106b, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>");
            m13218a(enumC6285D, c26106b);
            return;
        }
        C9340s c9340s = this.f33352i;
        EnumC6285D enumC6285D2 = EnumC6285D.PREPEND;
        c9340s.m13181b(enumC6285D2, AbstractC9345x.b.f33375b);
        AbstractC9299T.d dVar = this.f33345b;
        C9341t c9341t = new C9341t(this, new AbstractC9309b0.a.b(dVar.f33110a, kMo13183g, dVar.f33112c), enumC6285D2, null);
        C4101g.m6221c(this.f33344a, this.f33348e, null, c9341t, 2);
    }
}
