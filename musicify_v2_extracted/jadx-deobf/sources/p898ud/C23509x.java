package p898ud;

import de.AbstractC18125f;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import p000A.C0004e;
import p006A6.C0087m;
import p013Ad.C0128n;
import p195J3.C2501h;
import p238L4.C3466h;
import p674hd.EnumC18924F;
import p674hd.InterfaceC18946p;
import p674hd.InterfaceC18949s;
import p674hd.InterfaceC18954x;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.C21199q;
import p798od.C21200r;
import p798od.C21203u;

/* JADX INFO: renamed from: ud.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23509x extends AbstractC23501p implements Comparable<C23509x> {

    /* JADX INFO: renamed from: y */
    public static final AbstractC21183a.a f78604y = new AbstractC21183a.a(AbstractC21183a.a.EnumC26256a.MANAGED_REFERENCE);

    /* JADX INFO: renamed from: b */
    public final boolean f78605b;

    /* JADX INFO: renamed from: c */
    public final C21203u f78606c;

    /* JADX INFO: renamed from: d */
    public final AbstractC21183a f78607d;

    /* JADX INFO: renamed from: e */
    public final C21200r f78608e;

    /* JADX INFO: renamed from: f */
    public final C21200r f78609f;

    /* JADX INFO: renamed from: g */
    public e<C23490e> f78610g;

    /* JADX INFO: renamed from: h */
    public e<C23496k> f78611h;

    /* JADX INFO: renamed from: j */
    public e<C23493h> f78612j;

    /* JADX INFO: renamed from: k */
    public e<C23493h> f78613k;

    /* JADX INFO: renamed from: l */
    public transient C21199q f78614l;

    /* JADX INFO: renamed from: x */
    public transient AbstractC21183a.a f78615x;

    /* JADX INFO: renamed from: ud.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78616a;

        static {
            int[] iArr = new int[InterfaceC18949s.a.values().length];
            f78616a = iArr;
            try {
                iArr[InterfaceC18949s.a.READ_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78616a[InterfaceC18949s.a.READ_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78616a[InterfaceC18949s.a.WRITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f78616a[InterfaceC18949s.a.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: ud.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements f<Class<?>[]> {
        public b() {
        }

        @Override // p898ud.C23509x.f
        /* JADX INFO: renamed from: a */
        public final Class<?>[] mo29749a(AbstractC23492g abstractC23492g) {
            return C23509x.this.f78607d.mo27891O(abstractC23492g);
        }
    }

    /* JADX INFO: renamed from: ud.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements f<AbstractC21183a.a> {
        public c() {
        }

        @Override // p898ud.C23509x.f
        /* JADX INFO: renamed from: a */
        public final AbstractC21183a.a mo29749a(AbstractC23492g abstractC23492g) {
            return C23509x.this.f78607d.mo27878B(abstractC23492g);
        }
    }

    /* JADX INFO: renamed from: ud.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements f<Boolean> {
        public d() {
        }

        @Override // p898ud.C23509x.f
        /* JADX INFO: renamed from: a */
        public final Boolean mo29749a(AbstractC23492g abstractC23492g) {
            return C23509x.this.f78607d.mo27902Z(abstractC23492g);
        }
    }

    /* JADX INFO: renamed from: ud.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> {

        /* JADX INFO: renamed from: a */
        public final AbstractC23492g f78620a;

        /* JADX INFO: renamed from: b */
        public final e<T> f78621b;

        /* JADX INFO: renamed from: c */
        public final C21200r f78622c;

        /* JADX INFO: renamed from: d */
        public final boolean f78623d;

        /* JADX INFO: renamed from: e */
        public final boolean f78624e;

        /* JADX INFO: renamed from: f */
        public final boolean f78625f;

        public e(AbstractC23492g abstractC23492g, e eVar, C21200r c21200r, boolean z10, boolean z11, boolean z12) {
            this.f78620a = abstractC23492g;
            this.f78621b = eVar;
            C21200r c21200r2 = (c21200r == null || c21200r.m27955c()) ? null : c21200r;
            this.f78622c = c21200r2;
            if (z10) {
                if (c21200r2 == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                }
                if (c21200r.f69077a.length() <= 0) {
                    z10 = false;
                }
            }
            this.f78623d = z10;
            this.f78624e = z11;
            this.f78625f = z12;
        }

        /* JADX INFO: renamed from: a */
        public final e<T> m29817a(e<T> eVar) {
            e<T> eVar2 = this.f78621b;
            return eVar2 == null ? m29819c(eVar) : m29819c(eVar2.m29817a(eVar));
        }

        /* JADX INFO: renamed from: b */
        public final e<T> m29818b() {
            e<T> eVar = this.f78621b;
            if (eVar == null) {
                return this;
            }
            e<T> eVarM29818b = eVar.m29818b();
            if (this.f78622c != null) {
                return eVarM29818b.f78622c == null ? m29819c(null) : m29819c(eVarM29818b);
            }
            if (eVarM29818b.f78622c == null) {
                boolean z10 = eVarM29818b.f78624e;
                boolean z11 = this.f78624e;
                if (z11 == z10) {
                    return m29819c(eVarM29818b);
                }
                if (z11) {
                    return m29819c(null);
                }
            }
            return eVarM29818b;
        }

        /* JADX INFO: renamed from: c */
        public final e<T> m29819c(e<T> eVar) {
            if (eVar == this.f78621b) {
                return this;
            }
            return new e<>(this.f78620a, eVar, this.f78622c, this.f78623d, this.f78624e, this.f78625f);
        }

        /* JADX INFO: renamed from: d */
        public final e<T> m29820d() {
            e<T> eVarM29820d;
            boolean z10 = this.f78625f;
            e<T> eVar = this.f78621b;
            if (!z10) {
                return (eVar == null || (eVarM29820d = eVar.m29820d()) == eVar) ? this : m29819c(eVarM29820d);
            }
            if (eVar == null) {
                return null;
            }
            return eVar.m29820d();
        }

        /* JADX INFO: renamed from: e */
        public final e<T> m29821e() {
            e<T> eVar = this.f78621b;
            e<T> eVarM29821e = eVar == null ? null : eVar.m29821e();
            return this.f78624e ? m29819c(eVarM29821e) : eVarM29821e;
        }

        public final String toString() {
            StringBuilder sbM32e = C0004e.m32e(this.f78620a.toString(), "[visible=");
            sbM32e.append(this.f78624e);
            sbM32e.append(",ignore=");
            sbM32e.append(this.f78625f);
            sbM32e.append(",explicitName=");
            String strM3991b = C2501h.m3991b(sbM32e, this.f78623d, "]");
            e<T> eVar = this.f78621b;
            if (eVar == null) {
                return strM3991b;
            }
            StringBuilder sbM32e2 = C0004e.m32e(strM3991b, ", ");
            sbM32e2.append(eVar.toString());
            return sbM32e2.toString();
        }
    }

    /* JADX INFO: renamed from: ud.x$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f<T> {
        /* JADX INFO: renamed from: a */
        T mo29749a(AbstractC23492g abstractC23492g);
    }

    public C23509x() {
        throw null;
    }

    public C23509x(C21203u c21203u, AbstractC21183a abstractC21183a, boolean z10, C21200r c21200r, C21200r c21200r2) {
        this.f78606c = c21203u;
        this.f78607d = abstractC21183a;
        this.f78609f = c21200r;
        this.f78608e = c21200r2;
        this.f78605b = z10;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m29804A(e eVar) {
        while (eVar != null) {
            C21200r c21200r = eVar.f78622c;
            if (c21200r != null && c21200r.f69077a.length() > 0) {
                return true;
            }
            eVar = eVar.f78621b;
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m29805B(e eVar) {
        while (eVar != null) {
            if (eVar.f78625f) {
                return true;
            }
            eVar = eVar.f78621b;
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m29806C(e eVar) {
        while (eVar != null) {
            if (eVar.f78624e) {
                return true;
            }
            eVar = eVar.f78621b;
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public static e m29807D(e eVar, C3466h c3466h) {
        AbstractC23492g abstractC23492g = (AbstractC23492g) eVar.f78620a.mo29754n1(c3466h);
        e<T> eVar2 = eVar.f78621b;
        if (eVar2 != 0) {
            eVar = eVar.m29819c(m29807D(eVar2, c3466h));
        }
        if (abstractC23492g == eVar.f78620a) {
            return eVar;
        }
        return new e(abstractC23492g, eVar.f78621b, eVar.f78622c, eVar.f78623d, eVar.f78624e, eVar.f78625f);
    }

    /* JADX INFO: renamed from: F */
    public static Set m29808F(e eVar, Set set) {
        C21200r c21200r;
        while (eVar != null) {
            if (eVar.f78623d && (c21200r = eVar.f78622c) != null) {
                if (set == null) {
                    set = new HashSet();
                }
                set.add(c21200r);
            }
            eVar = eVar.f78621b;
        }
        return set;
    }

    /* JADX INFO: renamed from: G */
    public static C3466h m29809G(e eVar) {
        C3466h c3466h = eVar.f78620a.f78523c;
        e<T> eVar2 = eVar.f78621b;
        return eVar2 != 0 ? C3466h.m5391s(c3466h, m29809G(eVar2)) : c3466h;
    }

    /* JADX INFO: renamed from: H */
    public static int m29810H(C23493h c23493h) {
        String name = c23493h.f78524e.getName();
        if (!name.startsWith("get") || name.length() <= 3) {
            return (!name.startsWith("is") || name.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: I */
    public static C3466h m29811I(int i10, e... eVarArr) {
        C3466h c3466hM29809G = m29809G(eVarArr[i10]);
        do {
            i10++;
            if (i10 >= eVarArr.length) {
                return c3466hM29809G;
            }
        } while (eVarArr[i10] == null);
        return C3466h.m5391s(c3466hM29809G, m29811I(i10, eVarArr));
    }

    /* JADX INFO: renamed from: z */
    public static boolean m29812z(e eVar) {
        while (eVar != null) {
            if (eVar.f78622c != null && eVar.f78623d) {
                return true;
            }
            eVar = eVar.f78621b;
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public final void m29813E(Set set, HashMap map, e eVar) {
        C21200r c21200r;
        for (e eVar2 = eVar; eVar2 != null; eVar2 = eVar2.f78621b) {
            if (eVar2.f78623d && (c21200r = eVar2.f78622c) != null) {
                C23509x c23509x = (C23509x) map.get(c21200r);
                if (c23509x == null) {
                    C23509x c23509x2 = new C23509x(this.f78606c, this.f78607d, this.f78605b, this.f78609f, c21200r);
                    map.put(c21200r, c23509x2);
                    c23509x = c23509x2;
                }
                if (eVar == this.f78610g) {
                    c23509x.f78610g = eVar2.m29819c(c23509x.f78610g);
                } else if (eVar == this.f78612j) {
                    c23509x.f78612j = eVar2.m29819c(c23509x.f78612j);
                } else if (eVar == this.f78613k) {
                    c23509x.f78613k = eVar2.m29819c(c23509x.f78613k);
                } else {
                    if (eVar != this.f78611h) {
                        throw new IllegalStateException("Internal error: mismatched accessors, property: " + this);
                    }
                    c23509x.f78611h = eVar2.m29819c(c23509x.f78611h);
                }
            } else if (eVar2.f78624e) {
                throw new IllegalStateException("Conflicting/ambiguous property name definitions (implicit name '" + this.f78608e + "'): found multiple explicit names: " + set + ", but also implicit accessor: " + eVar2);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m29814J(C23509x c23509x) {
        e<C23490e> eVarM29817a = this.f78610g;
        e<C23490e> eVar = c23509x.f78610g;
        if (eVarM29817a == null) {
            eVarM29817a = eVar;
        } else if (eVar != null) {
            eVarM29817a = eVarM29817a.m29817a(eVar);
        }
        this.f78610g = eVarM29817a;
        e<C23496k> eVarM29817a2 = this.f78611h;
        e<C23496k> eVar2 = c23509x.f78611h;
        if (eVarM29817a2 == null) {
            eVarM29817a2 = eVar2;
        } else if (eVar2 != null) {
            eVarM29817a2 = eVarM29817a2.m29817a(eVar2);
        }
        this.f78611h = eVarM29817a2;
        e<C23493h> eVarM29817a3 = this.f78612j;
        e<C23493h> eVar3 = c23509x.f78612j;
        if (eVarM29817a3 == null) {
            eVarM29817a3 = eVar3;
        } else if (eVar3 != null) {
            eVarM29817a3 = eVarM29817a3.m29817a(eVar3);
        }
        this.f78612j = eVarM29817a3;
        e<C23493h> eVarM29817a4 = this.f78613k;
        e<C23493h> eVar4 = c23509x.f78613k;
        if (eVarM29817a4 == null) {
            eVarM29817a4 = eVar4;
        } else if (eVar4 != null) {
            eVarM29817a4 = eVarM29817a4.m29817a(eVar4);
        }
        this.f78613k = eVarM29817a4;
    }

    /* JADX INFO: renamed from: K */
    public final <T> T m29815K(f<T> fVar) {
        e<C23493h> eVar;
        e<C23490e> eVar2;
        T tMo29749a = null;
        if (this.f78607d != null) {
            if (this.f78605b) {
                e<C23493h> eVar3 = this.f78612j;
                if (eVar3 != null) {
                    tMo29749a = fVar.mo29749a(eVar3.f78620a);
                }
            } else {
                e<C23496k> eVar4 = this.f78611h;
                tMo29749a = eVar4 != null ? fVar.mo29749a(eVar4.f78620a) : null;
                if (tMo29749a == null && (eVar = this.f78613k) != null) {
                    tMo29749a = fVar.mo29749a(eVar.f78620a);
                }
            }
            if (tMo29749a == null && (eVar2 = this.f78610g) != null) {
                return fVar.mo29749a(eVar2.f78620a);
            }
        }
        return tMo29749a;
    }

    /* JADX INFO: renamed from: L */
    public final AbstractC23492g m29816L() {
        if (this.f78605b) {
            return m29789o();
        }
        AbstractC23492g abstractC23492gMo604p = mo604p();
        if (abstractC23492gMo604p == null && (abstractC23492gMo604p = mo610v()) == null) {
            abstractC23492gMo604p = mo605q();
        }
        return abstractC23492gMo604p == null ? m29789o() : abstractC23492gMo604p;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: a */
    public final boolean mo29786a() {
        return (this.f78611h == null && this.f78613k == null && this.f78610g == null) ? false : true;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C23509x c23509x) {
        C23509x c23509x2 = c23509x;
        if (this.f78611h != null) {
            if (c23509x2.f78611h == null) {
                return -1;
            }
        } else if (c23509x2.f78611h != null) {
            return 1;
        }
        return mo608t().compareTo(c23509x2.mo608t());
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: e */
    public final InterfaceC18946p.b mo603e() {
        AbstractC23492g abstractC23492gM29789o = m29789o();
        AbstractC21183a abstractC21183a = this.f78607d;
        InterfaceC18946p.b bVarMo27929y = abstractC21183a == null ? null : abstractC21183a.mo27929y(abstractC23492gM29789o);
        return bVarMo27929y == null ? InterfaceC18946p.b.f60776e : bVarMo27929y;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: g */
    public final AbstractC21183a.a mo29787g() {
        AbstractC21183a.a aVar = this.f78615x;
        AbstractC21183a.a aVar2 = f78604y;
        if (aVar != null) {
            if (aVar == aVar2) {
                return null;
            }
            return aVar;
        }
        AbstractC21183a.a aVar3 = (AbstractC21183a.a) m29815K(new c());
        if (aVar3 != null) {
            aVar2 = aVar3;
        }
        this.f78615x = aVar2;
        return aVar3;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: n */
    public final Class<?>[] mo29788n() {
        return (Class[]) m29815K(new b());
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: p */
    public final C23496k mo604p() {
        e eVar = this.f78611h;
        if (eVar == null) {
            return null;
        }
        do {
            C23496k c23496k = (C23496k) eVar.f78620a;
            if (c23496k.f78535d instanceof C23488c) {
                return c23496k;
            }
            eVar = eVar.f78621b;
        } while (eVar != null);
        return (C23496k) this.f78611h.f78620a;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: q */
    public final C23490e mo605q() {
        e<C23490e> eVar = this.f78610g;
        if (eVar == null) {
            return null;
        }
        C23490e c23490e = (C23490e) eVar.f78620a;
        for (e eVar2 = eVar.f78621b; eVar2 != null; eVar2 = eVar2.f78621b) {
            C23490e c23490e2 = (C23490e) eVar2.f78620a;
            Class<?> declaringClass = c23490e.f78513d.getDeclaringClass();
            Class<?> declaringClass2 = c23490e2.f78513d.getDeclaringClass();
            if (declaringClass != declaringClass2) {
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    c23490e = c23490e2;
                } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                }
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + mo608t() + "\": " + c23490e.mo29769i1() + " vs " + c23490e2.mo29769i1());
        }
        return c23490e;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:34:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0042 A[SYNTHETIC] */
    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: r */
    public final C23493h mo606r() {
        int iM29810H;
        int iM29810H2;
        e eVar = this.f78612j;
        if (eVar == null) {
            return null;
        }
        e eVar2 = eVar.f78621b;
        if (eVar2 == null) {
            return (C23493h) eVar.f78620a;
        }
        while (true) {
            AbstractC23492g abstractC23492g = eVar.f78620a;
            if (eVar2 == null) {
                if (eVar.f78621b != null) {
                    eVar = new e(abstractC23492g, null, eVar.f78622c, eVar.f78623d, eVar.f78624e, eVar.f78625f);
                }
                this.f78612j = eVar;
                return (C23493h) abstractC23492g;
            }
            C23493h c23493h = (C23493h) abstractC23492g;
            Class<?> declaringClass = c23493h.f78524e.getDeclaringClass();
            C23493h c23493h2 = (C23493h) eVar2.f78620a;
            Class<?> declaringClass2 = c23493h2.f78524e.getDeclaringClass();
            if (declaringClass == declaringClass2) {
                iM29810H = m29810H(c23493h2);
                iM29810H2 = m29810H(c23493h);
                if (iM29810H != iM29810H2) {
                    throw new IllegalArgumentException("Conflicting getter definitions for property \"" + mo608t() + "\": " + c23493h.mo29769i1() + " vs " + c23493h2.mo29769i1());
                }
                if (iM29810H < iM29810H2) {
                    eVar = eVar2;
                }
            } else if (declaringClass.isAssignableFrom(declaringClass2)) {
                eVar = eVar2;
            } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                continue;
            } else {
                iM29810H = m29810H(c23493h2);
                iM29810H2 = m29810H(c23493h);
                if (iM29810H != iM29810H2) {
                    throw new IllegalArgumentException("Conflicting getter definitions for property \"" + mo608t() + "\": " + c23493h.mo29769i1() + " vs " + c23493h2.mo29769i1());
                }
                if (iM29810H < iM29810H2) {
                    eVar = eVar2;
                }
            }
            eVar2 = eVar2.f78621b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d2 A[PHI: r1 r6
      0x00d2: PHI (r1v23 od.q) = (r1v17 od.q), (r1v25 od.q) binds: [B:31:0x0092, B:40:0x00c3] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r6v5 boolean) = (r6v2 boolean), (r6v7 boolean) binds: [B:31:0x0092, B:40:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: s */
    public final C21199q mo607s() {
        C21199q c21199q;
        EnumC18924F enumC18924F;
        EnumC18924F enumC18924F2;
        Boolean boolMo27917m;
        if (this.f78614l == null) {
            Boolean bool = (Boolean) m29815K(new C23510y(this));
            String str = (String) m29815K(new C23511z(this));
            Integer num = (Integer) m29815K(new C23480A(this));
            String str2 = (String) m29815K(new C23481B(this));
            if (bool == null && num == null && str2 == null) {
                C21199q c21199q2 = C21199q.f69067k;
                if (str != null) {
                    c21199q2 = new C21199q(c21199q2.f69068a, str, c21199q2.f69070c, c21199q2.f69071d, c21199q2.f69072e, c21199q2.f69073f, c21199q2.f69074g);
                }
                this.f78614l = c21199q2;
            } else {
                C21199q c21199q3 = C21199q.f69065h;
                if (str != null || num != null || str2 != null) {
                    c21199q = new C21199q(bool, str, num, str2, null, null, null);
                } else if (bool == null) {
                    c21199q = C21199q.f69067k;
                } else {
                    c21199q = bool.booleanValue() ? C21199q.f69065h : C21199q.f69066j;
                }
                this.f78614l = c21199q;
            }
            if (!this.f78605b) {
                C21199q c21199q4 = this.f78614l;
                AbstractC23492g abstractC23492gM29816L = m29816L();
                AbstractC23492g abstractC23492gM29789o = m29789o();
                C21203u c21203u = this.f78606c;
                boolean z10 = true;
                if (abstractC23492gM29816L != null) {
                    AbstractC21183a abstractC21183a = this.f78607d;
                    if (abstractC21183a == null) {
                        enumC18924F = null;
                        enumC18924F2 = null;
                    } else {
                        if (abstractC23492gM29789o != null && (boolMo27917m = abstractC21183a.mo27917m(abstractC23492gM29816L)) != null) {
                            if (boolMo27917m.booleanValue()) {
                                z10 = false;
                                c21199q4 = new C21199q(c21199q4.f69068a, c21199q4.f69069b, c21199q4.f69070c, c21199q4.f69071d, new C21199q.a(), c21199q4.f69073f, c21199q4.f69074g);
                            } else {
                                z10 = false;
                            }
                        }
                        InterfaceC18954x.a aVarMo27886J = abstractC21183a.mo27886J(abstractC23492gM29816L);
                        if (aVarMo27886J != null) {
                            EnumC18924F enumC18924F3 = EnumC18924F.DEFAULT;
                            enumC18924F2 = aVarMo27886J.f60782a;
                            if (enumC18924F2 == enumC18924F3) {
                                enumC18924F2 = null;
                            }
                            enumC18924F = aVarMo27886J.f60783b;
                            if (enumC18924F == enumC18924F3) {
                                enumC18924F = null;
                            }
                        } else {
                            enumC18924F = null;
                            enumC18924F2 = null;
                        }
                    }
                    if (z10 || enumC18924F2 == null || enumC18924F == null) {
                        c21203u.m29126h(mo609u()).getClass();
                    }
                } else {
                    enumC18924F = null;
                    enumC18924F2 = null;
                }
                if (z10 || enumC18924F2 == null || enumC18924F == null) {
                    c21203u.f76003h.getClass();
                    InterfaceC18954x.a aVar = InterfaceC18954x.a.f60781c;
                    if (enumC18924F2 == null) {
                        EnumC18924F enumC18924F4 = EnumC18924F.DEFAULT;
                        EnumC18924F enumC18924F5 = aVar.f60782a;
                        enumC18924F2 = enumC18924F5 == enumC18924F4 ? null : enumC18924F5;
                    }
                    if (enumC18924F == null) {
                        EnumC18924F enumC18924F6 = EnumC18924F.DEFAULT;
                        EnumC18924F enumC18924F7 = aVar.f60783b;
                        enumC18924F = enumC18924F7 == enumC18924F6 ? null : enumC18924F7;
                    }
                    if (z10) {
                        c21203u.f76003h.getClass();
                        if (Boolean.TRUE.equals(null) && abstractC23492gM29789o != null) {
                            c21199q4 = new C21199q(c21199q4.f69068a, c21199q4.f69069b, c21199q4.f69070c, c21199q4.f69071d, new C21199q.a(), c21199q4.f69073f, c21199q4.f69074g);
                        }
                    }
                }
                EnumC18924F enumC18924F8 = enumC18924F;
                if (enumC18924F2 != null || enumC18924F8 != null) {
                    c21199q4 = new C21199q(c21199q4.f69068a, c21199q4.f69069b, c21199q4.f69070c, c21199q4.f69071d, c21199q4.f69072e, enumC18924F2, enumC18924F8);
                }
                this.f78614l = c21199q4;
            }
        }
        return this.f78614l;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: t */
    public final String mo608t() {
        C21200r c21200r = this.f78608e;
        if (c21200r == null) {
            return null;
        }
        return c21200r.f69077a;
    }

    public final String toString() {
        return "[Property '" + this.f78608e + "'; ctors: " + this.f78611h + ", field(s): " + this.f78610g + ", getter(s): " + this.f78612j + ", setter(s): " + this.f78613k + "]";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042 A[PHI: r0
      0x0042: PHI (r0v3 de.f) = (r0v2 de.f), (r0v4 de.f) binds: [B:17:0x0035, B:19:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: u */
    public final Class<?> mo609u() {
        AbstractC21189g abstractC21189gMo24115V0;
        if (this.f78605b) {
            C23493h c23493hMo606r = mo606r();
            if (c23493hMo606r == null) {
                C23490e c23490eMo605q = mo605q();
                abstractC21189gMo24115V0 = c23490eMo605q == null ? C0128n.m301j() : c23490eMo605q.mo24115V0();
            } else {
                abstractC21189gMo24115V0 = c23493hMo606r.mo24115V0();
            }
        } else {
            AbstractC18125f abstractC18125fMo604p = mo604p();
            if (abstractC18125fMo604p == null) {
                C23493h c23493hMo610v = mo610v();
                if (c23493hMo610v != null) {
                    abstractC21189gMo24115V0 = c23493hMo610v.mo29762q1(0);
                } else {
                    abstractC18125fMo604p = mo605q();
                    if (abstractC18125fMo604p == null) {
                        abstractC21189gMo24115V0 = abstractC18125fMo604p.mo24115V0();
                    } else {
                        abstractC21189gMo24115V0 = abstractC18125fMo604p.mo24115V0();
                    }
                }
            } else if (abstractC18125fMo604p == null || (abstractC18125fMo604p = mo606r()) != null) {
                abstractC21189gMo24115V0 = abstractC18125fMo604p.mo24115V0();
            } else {
                abstractC21189gMo24115V0 = C0128n.m301j();
            }
        }
        return abstractC21189gMo24115V0.f69047b;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:51:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0075 A[SYNTHETIC] */
    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: v */
    public final C23493h mo610v() {
        String name;
        char c10;
        char c11;
        String name2;
        AbstractC21183a abstractC21183a;
        C23493h c23493hMo27906b0;
        e eVar = this.f78613k;
        if (eVar == null) {
            return null;
        }
        e eVar2 = eVar.f78621b;
        if (eVar2 == null) {
            return (C23493h) eVar.f78620a;
        }
        while (true) {
            AbstractC23492g abstractC23492g = eVar.f78620a;
            if (eVar2 == null) {
                if (eVar.f78621b != null) {
                    eVar = new e(abstractC23492g, null, eVar.f78622c, eVar.f78623d, eVar.f78624e, eVar.f78625f);
                }
                this.f78613k = eVar;
                return (C23493h) abstractC23492g;
            }
            C23493h c23493h = (C23493h) abstractC23492g;
            Class<?> declaringClass = c23493h.f78524e.getDeclaringClass();
            C23493h c23493h2 = (C23493h) eVar2.f78620a;
            Class<?> declaringClass2 = c23493h2.f78524e.getDeclaringClass();
            if (declaringClass == declaringClass2) {
                name = c23493h2.f78524e.getName();
                c10 = 2;
                if (name.startsWith("set") || name.length() <= 3) {
                    c11 = 2;
                } else {
                    c11 = 1;
                }
                name2 = c23493h.f78524e.getName();
                if (name2.startsWith("set") && name2.length() > 3) {
                    c10 = 1;
                }
                if (c11 != c10) {
                    abstractC21183a = this.f78607d;
                    if (abstractC21183a == null) {
                        c23493hMo27906b0 = abstractC21183a.mo27906b0(c23493h, c23493h2);
                        if (c23493hMo27906b0 != c23493h) {
                            if (c23493hMo27906b0 != c23493h2) {
                            }
                            eVar = eVar2;
                        } else {
                            continue;
                        }
                    }
                    String strMo608t = mo608t();
                    String strMo29769i1 = c23493h.mo29769i1();
                    String strMo29769i2 = c23493h2.mo29769i1();
                    StringBuilder sbM226b = C0087m.m226b("Conflicting setter definitions for property \"", strMo608t, "\": ", strMo29769i1, " vs ");
                    sbM226b.append(strMo29769i2);
                    throw new IllegalArgumentException(sbM226b.toString());
                }
                if (c11 < c10) {
                    eVar = eVar2;
                }
            } else if (declaringClass.isAssignableFrom(declaringClass2)) {
                eVar = eVar2;
            } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                continue;
            } else {
                name = c23493h2.f78524e.getName();
                c10 = 2;
                if (name.startsWith("set")) {
                    c11 = 2;
                } else {
                    c11 = 2;
                }
                name2 = c23493h.f78524e.getName();
                if (name2.startsWith("set")) {
                    c10 = 1;
                }
                if (c11 != c10) {
                    abstractC21183a = this.f78607d;
                    if (abstractC21183a == null) {
                        c23493hMo27906b0 = abstractC21183a.mo27906b0(c23493h, c23493h2);
                        if (c23493hMo27906b0 != c23493h) {
                            if (c23493hMo27906b0 != c23493h2) {
                            }
                            eVar = eVar2;
                        } else {
                            continue;
                        }
                    }
                    String strMo608t2 = mo608t();
                    String strMo29769i3 = c23493h.mo29769i1();
                    String strMo29769i4 = c23493h2.mo29769i1();
                    StringBuilder sbM226b2 = C0087m.m226b("Conflicting setter definitions for property \"", strMo608t2, "\": ", strMo29769i3, " vs ");
                    sbM226b2.append(strMo29769i4);
                    throw new IllegalArgumentException(sbM226b2.toString());
                }
                if (c11 < c10) {
                    eVar = eVar2;
                }
            }
            eVar2 = eVar2.f78621b;
        }
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: w */
    public final void mo611w() {
        m29816L();
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: x */
    public final boolean mo612x() {
        return m29804A(this.f78610g) || m29804A(this.f78612j) || m29804A(this.f78613k) || m29812z(this.f78611h);
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: y */
    public final boolean mo29790y() {
        Boolean bool = (Boolean) m29815K(new d());
        return bool != null && bool.booleanValue();
    }

    public C23509x(C23509x c23509x, C21200r c21200r) {
        this.f78606c = c23509x.f78606c;
        this.f78607d = c23509x.f78607d;
        this.f78609f = c23509x.f78609f;
        this.f78608e = c21200r;
        this.f78610g = c23509x.f78610g;
        this.f78611h = c23509x.f78611h;
        this.f78612j = c23509x.f78612j;
        this.f78613k = c23509x.f78613k;
        this.f78605b = c23509x.f78605b;
    }
}
