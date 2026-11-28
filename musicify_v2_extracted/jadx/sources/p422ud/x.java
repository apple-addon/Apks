package p422ud;

import A6.m;
import Ad.n;
import J3.C1340h;
import L4.h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import p082de.AbstractC4927f;
import p164hd.F;
import p164hd.p;
import p164hd.s;
import p303od.g;
import p303od.q;
import p303od.r;
import p303od.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x extends p implements Comparable<x> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p303od.a.C0790a f76851y = new p303od.a.C0790a(p303od.a.C0790a.EnumC0791a.MANAGED_REFERENCE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f76852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f76853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.a f76854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f76855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f76856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e<C6307e> f76857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e<k> f76858h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e<h> f76859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e<h> f76860k;
    public transient q l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public transient p303od.a.C0790a f76861x;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76862a;

        static {
            int[] iArr = new int[s.a.values().length];
            f76862a = iArr;
            try {
                iArr[s.a.READ_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76862a[s.a.READ_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76862a[s.a.WRITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76862a[s.a.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements f<Class<?>[]> {
        public b() {
        }

        @Override // ud.x.f
        public final Class<?>[] a(g gVar) {
            return x.this.f76854d.O(gVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements f<p303od.a.C0790a> {
        public c() {
        }

        @Override // ud.x.f
        public final p303od.a.C0790a a(g gVar) {
            return x.this.f76854d.B(gVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements f<Boolean> {
        public d() {
        }

        @Override // ud.x.f
        public final Boolean a(g gVar) {
            return x.this.f76854d.Z(gVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f76866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<T> f76867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r f76868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f76869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f76870e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f76871f;

        public e(g gVar, e eVar, r rVar, boolean z10, boolean z11, boolean z12) {
            this.f76866a = gVar;
            this.f76867b = eVar;
            r rVar2 = (rVar == null || rVar.c()) ? null : rVar;
            this.f76868c = rVar2;
            if (z10) {
                if (rVar2 == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                }
                if (rVar.f67400a.length() <= 0) {
                    z10 = false;
                }
            }
            this.f76869d = z10;
            this.f76870e = z11;
            this.f76871f = z12;
        }

        public final e<T> a(e<T> eVar) {
            e<T> eVar2 = this.f76867b;
            return eVar2 == null ? c(eVar) : c(eVar2.a(eVar));
        }

        public final e<T> b() {
            e<T> eVar = this.f76867b;
            if (eVar == null) {
                return this;
            }
            e<T> eVarB = eVar.b();
            if (this.f76868c != null) {
                return eVarB.f76868c == null ? c(null) : c(eVarB);
            }
            if (eVarB.f76868c == null) {
                boolean z10 = eVarB.f76870e;
                boolean z11 = this.f76870e;
                if (z11 == z10) {
                    return c(eVarB);
                }
                if (z11) {
                    return c(null);
                }
            }
            return eVarB;
        }

        public final e<T> c(e<T> eVar) {
            if (eVar == this.f76867b) {
                return this;
            }
            return new e<>(this.f76866a, eVar, this.f76868c, this.f76869d, this.f76870e, this.f76871f);
        }

        public final e<T> d() {
            e<T> eVarD;
            boolean z10 = this.f76871f;
            e<T> eVar = this.f76867b;
            if (!z10) {
                return (eVar == null || (eVarD = eVar.d()) == eVar) ? this : c(eVarD);
            }
            if (eVar == null) {
                return null;
            }
            return eVar.d();
        }

        public final e<T> e() {
            e<T> eVar = this.f76867b;
            e<T> eVarE = eVar == null ? null : eVar.e();
            return this.f76870e ? c(eVarE) : eVarE;
        }

        public final String toString() {
            StringBuilder sbE = A.e.e(this.f76866a.toString(), "[visible=");
            sbE.append(this.f76870e);
            sbE.append(",ignore=");
            sbE.append(this.f76871f);
            sbE.append(",explicitName=");
            String strB = C1340h.b(sbE, this.f76869d, "]");
            e<T> eVar = this.f76867b;
            if (eVar == null) {
                return strB;
            }
            StringBuilder sbE2 = A.e.e(strB, ", ");
            sbE2.append(eVar.toString());
            return sbE2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f<T> {
        T a(g gVar);
    }

    public x() {
        throw null;
    }

    public x(u uVar, p303od.a aVar, boolean z10, r rVar, r rVar2) {
        this.f76853c = uVar;
        this.f76854d = aVar;
        this.f76856f = rVar;
        this.f76855e = rVar2;
        this.f76852b = z10;
    }

    public static boolean A(e eVar) {
        while (eVar != null) {
            r rVar = eVar.f76868c;
            if (rVar != null && rVar.f67400a.length() > 0) {
                return true;
            }
            eVar = eVar.f76867b;
        }
        return false;
    }

    public static boolean B(e eVar) {
        while (eVar != null) {
            if (eVar.f76871f) {
                return true;
            }
            eVar = eVar.f76867b;
        }
        return false;
    }

    public static boolean C(e eVar) {
        while (eVar != null) {
            if (eVar.f76870e) {
                return true;
            }
            eVar = eVar.f76867b;
        }
        return false;
    }

    public static e D(e eVar, h hVar) {
        g gVar = (g) eVar.f76866a.n1(hVar);
        e<T> eVar2 = eVar.f76867b;
        if (eVar2 != 0) {
            eVar = eVar.c(D(eVar2, hVar));
        }
        if (gVar == eVar.f76866a) {
            return eVar;
        }
        return new e(gVar, eVar.f76867b, eVar.f76868c, eVar.f76869d, eVar.f76870e, eVar.f76871f);
    }

    public static Set F(e eVar, Set set) {
        r rVar;
        while (eVar != null) {
            if (eVar.f76869d && (rVar = eVar.f76868c) != null) {
                if (set == null) {
                    set = new HashSet();
                }
                set.add(rVar);
            }
            eVar = eVar.f76867b;
        }
        return set;
    }

    public static h G(e eVar) {
        h hVar = eVar.f76866a.f76771c;
        e<T> eVar2 = eVar.f76867b;
        return eVar2 != 0 ? h.s(hVar, G(eVar2)) : hVar;
    }

    public static int H(h hVar) {
        String name = hVar.f76772e.getName();
        if (!name.startsWith("get") || name.length() <= 3) {
            return (!name.startsWith("is") || name.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    public static h I(int i10, e... eVarArr) {
        h hVarG = G(eVarArr[i10]);
        do {
            i10++;
            if (i10 >= eVarArr.length) {
                return hVarG;
            }
        } while (eVarArr[i10] == null);
        return h.s(hVarG, I(i10, eVarArr));
    }

    public static boolean z(e eVar) {
        while (eVar != null) {
            if (eVar.f76868c != null && eVar.f76869d) {
                return true;
            }
            eVar = eVar.f76867b;
        }
        return false;
    }

    public final void E(Set set, HashMap map, e eVar) {
        r rVar;
        for (e eVar2 = eVar; eVar2 != null; eVar2 = eVar2.f76867b) {
            if (eVar2.f76869d && (rVar = eVar2.f76868c) != null) {
                x xVar = (x) map.get(rVar);
                if (xVar == null) {
                    x xVar2 = new x(this.f76853c, this.f76854d, this.f76852b, this.f76856f, rVar);
                    map.put(rVar, xVar2);
                    xVar = xVar2;
                }
                if (eVar == this.f76857g) {
                    xVar.f76857g = eVar2.c(xVar.f76857g);
                } else if (eVar == this.f76859j) {
                    xVar.f76859j = eVar2.c(xVar.f76859j);
                } else if (eVar == this.f76860k) {
                    xVar.f76860k = eVar2.c(xVar.f76860k);
                } else {
                    if (eVar != this.f76858h) {
                        throw new IllegalStateException("Internal error: mismatched accessors, property: " + this);
                    }
                    xVar.f76858h = eVar2.c(xVar.f76858h);
                }
            } else if (eVar2.f76870e) {
                throw new IllegalStateException("Conflicting/ambiguous property name definitions (implicit name '" + this.f76855e + "'): found multiple explicit names: " + set + ", but also implicit accessor: " + eVar2);
            }
        }
    }

    public final void J(x xVar) {
        e<C6307e> eVarA = this.f76857g;
        e<C6307e> eVar = xVar.f76857g;
        if (eVarA == null) {
            eVarA = eVar;
        } else if (eVar != null) {
            eVarA = eVarA.a(eVar);
        }
        this.f76857g = eVarA;
        e<k> eVarA2 = this.f76858h;
        e<k> eVar2 = xVar.f76858h;
        if (eVarA2 == null) {
            eVarA2 = eVar2;
        } else if (eVar2 != null) {
            eVarA2 = eVarA2.a(eVar2);
        }
        this.f76858h = eVarA2;
        e<h> eVarA3 = this.f76859j;
        e<h> eVar3 = xVar.f76859j;
        if (eVarA3 == null) {
            eVarA3 = eVar3;
        } else if (eVar3 != null) {
            eVarA3 = eVarA3.a(eVar3);
        }
        this.f76859j = eVarA3;
        e<h> eVarA4 = this.f76860k;
        e<h> eVar4 = xVar.f76860k;
        if (eVarA4 == null) {
            eVarA4 = eVar4;
        } else if (eVar4 != null) {
            eVarA4 = eVarA4.a(eVar4);
        }
        this.f76860k = eVarA4;
    }

    public final <T> T K(f<T> fVar) {
        e<h> eVar;
        e<C6307e> eVar2;
        T tA = null;
        if (this.f76854d != null) {
            if (this.f76852b) {
                e<h> eVar3 = this.f76859j;
                if (eVar3 != null) {
                    tA = fVar.a(eVar3.f76866a);
                }
            } else {
                e<k> eVar4 = this.f76858h;
                tA = eVar4 != null ? fVar.a(eVar4.f76866a) : null;
                if (tA == null && (eVar = this.f76860k) != null) {
                    tA = fVar.a(eVar.f76866a);
                }
            }
            if (tA == null && (eVar2 = this.f76857g) != null) {
                return fVar.a(eVar2.f76866a);
            }
        }
        return tA;
    }

    public final g L() {
        if (this.f76852b) {
            return o();
        }
        g gVarP = p();
        if (gVarP == null && (gVarP = v()) == null) {
            gVarP = q();
        }
        return gVarP == null ? o() : gVarP;
    }

    @Override // p422ud.p
    public final boolean a() {
        return (this.f76858h == null && this.f76860k == null && this.f76857g == null) ? false : true;
    }

    @Override // java.lang.Comparable
    public final int compareTo(x xVar) {
        x xVar2 = xVar;
        if (this.f76858h != null) {
            if (xVar2.f76858h == null) {
                return -1;
            }
        } else if (xVar2.f76858h != null) {
            return 1;
        }
        return t().compareTo(xVar2.t());
    }

    @Override // p422ud.p
    public final p.b e() {
        g gVarO = o();
        p303od.a aVar = this.f76854d;
        p.b bVarY = aVar == null ? null : aVar.y(gVarO);
        return bVarY == null ? p.b.f59216e : bVarY;
    }

    @Override // p422ud.p
    public final p303od.a.C0790a g() {
        p303od.a.C0790a c0790a = this.f76861x;
        p303od.a.C0790a c0790a2 = f76851y;
        if (c0790a != null) {
            if (c0790a == c0790a2) {
                return null;
            }
            return c0790a;
        }
        p303od.a.C0790a c0790a3 = (p303od.a.C0790a) K(new c());
        if (c0790a3 != null) {
            c0790a2 = c0790a3;
        }
        this.f76861x = c0790a2;
        return c0790a3;
    }

    @Override // p422ud.p
    public final Class<?>[] n() {
        return (Class[]) K(new b());
    }

    @Override // p422ud.p
    public final k p() {
        e eVar = this.f76858h;
        if (eVar == null) {
            return null;
        }
        do {
            k kVar = (k) eVar.f76866a;
            if (kVar.f76783d instanceof C6305c) {
                return kVar;
            }
            eVar = eVar.f76867b;
        } while (eVar != null);
        return (k) this.f76858h.f76866a;
    }

    @Override // p422ud.p
    public final C6307e q() {
        e<C6307e> eVar = this.f76857g;
        if (eVar == null) {
            return null;
        }
        C6307e c6307e = (C6307e) eVar.f76866a;
        for (e eVar2 = eVar.f76867b; eVar2 != null; eVar2 = eVar2.f76867b) {
            C6307e c6307e2 = (C6307e) eVar2.f76866a;
            Class<?> declaringClass = c6307e.f76761d.getDeclaringClass();
            Class<?> declaringClass2 = c6307e2.f76761d.getDeclaringClass();
            if (declaringClass != declaringClass2) {
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    c6307e = c6307e2;
                } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                }
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + t() + "\": " + c6307e.i1() + " vs " + c6307e2.i1());
        }
        return c6307e;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:34:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0042 A[SYNTHETIC] */
    @Override // p422ud.p
    public final h r() {
        int iH;
        int iH2;
        e eVar = this.f76859j;
        if (eVar == null) {
            return null;
        }
        e eVar2 = eVar.f76867b;
        if (eVar2 == null) {
            return (h) eVar.f76866a;
        }
        while (true) {
            g gVar = eVar.f76866a;
            if (eVar2 == null) {
                if (eVar.f76867b != null) {
                    eVar = new e(gVar, null, eVar.f76868c, eVar.f76869d, eVar.f76870e, eVar.f76871f);
                }
                this.f76859j = eVar;
                return (h) gVar;
            }
            h hVar = (h) gVar;
            Class<?> declaringClass = hVar.f76772e.getDeclaringClass();
            h hVar2 = (h) eVar2.f76866a;
            Class<?> declaringClass2 = hVar2.f76772e.getDeclaringClass();
            if (declaringClass == declaringClass2) {
                iH = H(hVar2);
                iH2 = H(hVar);
                if (iH != iH2) {
                    throw new IllegalArgumentException("Conflicting getter definitions for property \"" + t() + "\": " + hVar.i1() + " vs " + hVar2.i1());
                }
                if (iH < iH2) {
                    eVar = eVar2;
                }
            } else if (declaringClass.isAssignableFrom(declaringClass2)) {
                eVar = eVar2;
            } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                continue;
            } else {
                iH = H(hVar2);
                iH2 = H(hVar);
                if (iH != iH2) {
                    throw new IllegalArgumentException("Conflicting getter definitions for property \"" + t() + "\": " + hVar.i1() + " vs " + hVar2.i1());
                }
                if (iH < iH2) {
                    eVar = eVar2;
                }
            }
            eVar2 = eVar2.f76867b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d2 A[PHI: r1 r6
      0x00d2: PHI (r1v23 od.q) = (r1v17 od.q), (r1v25 od.q) binds: [B:31:0x0092, B:40:0x00c3] A[DONT_GENERATE, DONT_INLINE]
      0x00d2: PHI (r6v5 boolean) = (r6v2 boolean), (r6v7 boolean) binds: [B:31:0x0092, B:40:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p422ud.p
    public final q s() {
        q qVar;
        F f10;
        F f11;
        Boolean boolM;
        if (this.l == null) {
            Boolean bool = (Boolean) K(new y(this));
            String str = (String) K(new z(this));
            Integer num = (Integer) K(new A(this));
            String str2 = (String) K(new B(this));
            if (bool == null && num == null && str2 == null) {
                q qVar2 = q.f67390k;
                if (str != null) {
                    qVar2 = new q(qVar2.f67391a, str, qVar2.f67393c, qVar2.f67394d, qVar2.f67395e, qVar2.f67396f, qVar2.f67397g);
                }
                this.l = qVar2;
            } else {
                q qVar3 = q.f67388h;
                if (str != null || num != null || str2 != null) {
                    qVar = new q(bool, str, num, str2, null, null, null);
                } else if (bool == null) {
                    qVar = q.f67390k;
                } else {
                    qVar = bool.booleanValue() ? q.f67388h : q.f67389j;
                }
                this.l = qVar;
            }
            if (!this.f76852b) {
                q qVar4 = this.l;
                g gVarL = L();
                g gVarO = o();
                u uVar = this.f76853c;
                boolean z10 = true;
                if (gVarL != null) {
                    p303od.a aVar = this.f76854d;
                    if (aVar == null) {
                        f10 = null;
                        f11 = null;
                    } else {
                        if (gVarO != null && (boolM = aVar.m(gVarL)) != null) {
                            if (boolM.booleanValue()) {
                                z10 = false;
                                qVar4 = new q(qVar4.f67391a, qVar4.f67392b, qVar4.f67393c, qVar4.f67394d, new q.a(), qVar4.f67396f, qVar4.f67397g);
                            } else {
                                z10 = false;
                            }
                        }
                        hd.x.a aVarJ = aVar.J(gVarL);
                        if (aVarJ != null) {
                            F f12 = F.DEFAULT;
                            f11 = aVarJ.f59222a;
                            if (f11 == f12) {
                                f11 = null;
                            }
                            f10 = aVarJ.f59223b;
                            if (f10 == f12) {
                                f10 = null;
                            }
                        } else {
                            f10 = null;
                            f11 = null;
                        }
                    }
                    if (z10 || f11 == null || f10 == null) {
                        uVar.h(u()).getClass();
                    }
                } else {
                    f10 = null;
                    f11 = null;
                }
                if (z10 || f11 == null || f10 == null) {
                    uVar.f74290h.getClass();
                    hd.x.a aVar2 = hd.x.a.f59221c;
                    if (f11 == null) {
                        F f13 = F.DEFAULT;
                        F f14 = aVar2.f59222a;
                        f11 = f14 == f13 ? null : f14;
                    }
                    if (f10 == null) {
                        F f15 = F.DEFAULT;
                        F f16 = aVar2.f59223b;
                        f10 = f16 == f15 ? null : f16;
                    }
                    if (z10) {
                        uVar.f74290h.getClass();
                        if (Boolean.TRUE.equals(null) && gVarO != null) {
                            qVar4 = new q(qVar4.f67391a, qVar4.f67392b, qVar4.f67393c, qVar4.f67394d, new q.a(), qVar4.f67396f, qVar4.f67397g);
                        }
                    }
                }
                F f17 = f10;
                if (f11 != null || f17 != null) {
                    qVar4 = new q(qVar4.f67391a, qVar4.f67392b, qVar4.f67393c, qVar4.f67394d, qVar4.f67395e, f11, f17);
                }
                this.l = qVar4;
            }
        }
        return this.l;
    }

    @Override // p422ud.p
    public final String t() {
        r rVar = this.f76855e;
        if (rVar == null) {
            return null;
        }
        return rVar.f67400a;
    }

    public final String toString() {
        return "[Property '" + this.f76855e + "'; ctors: " + this.f76858h + ", field(s): " + this.f76857g + ", getter(s): " + this.f76859j + ", setter(s): " + this.f76860k + "]";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042 A[PHI: r0
      0x0042: PHI (r0v3 de.f) = (r0v2 de.f), (r0v4 de.f) binds: [B:17:0x0035, B:19:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p422ud.p
    public final Class<?> u() {
        g gVarV0;
        if (this.f76852b) {
            h hVarR = r();
            if (hVarR == null) {
                C6307e c6307eQ = q();
                gVarV0 = c6307eQ == null ? n.j() : c6307eQ.V0();
            } else {
                gVarV0 = hVarR.V0();
            }
        } else {
            AbstractC4927f abstractC4927fP = p();
            if (abstractC4927fP == null) {
                h hVarV = v();
                if (hVarV != null) {
                    gVarV0 = hVarV.q1(0);
                } else {
                    abstractC4927fP = q();
                    if (abstractC4927fP == null) {
                        gVarV0 = abstractC4927fP.V0();
                    } else {
                        gVarV0 = abstractC4927fP.V0();
                    }
                }
            } else if (abstractC4927fP == null || (abstractC4927fP = r()) != null) {
                gVarV0 = abstractC4927fP.V0();
            } else {
                gVarV0 = n.j();
            }
        }
        return gVarV0.f67370b;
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
    @Override // p422ud.p
    public final h v() {
        String name;
        char c10;
        char c11;
        String name2;
        p303od.a aVar;
        h hVarB0;
        e eVar = this.f76860k;
        if (eVar == null) {
            return null;
        }
        e eVar2 = eVar.f76867b;
        if (eVar2 == null) {
            return (h) eVar.f76866a;
        }
        while (true) {
            g gVar = eVar.f76866a;
            if (eVar2 == null) {
                if (eVar.f76867b != null) {
                    eVar = new e(gVar, null, eVar.f76868c, eVar.f76869d, eVar.f76870e, eVar.f76871f);
                }
                this.f76860k = eVar;
                return (h) gVar;
            }
            h hVar = (h) gVar;
            Class<?> declaringClass = hVar.f76772e.getDeclaringClass();
            h hVar2 = (h) eVar2.f76866a;
            Class<?> declaringClass2 = hVar2.f76772e.getDeclaringClass();
            if (declaringClass == declaringClass2) {
                name = hVar2.f76772e.getName();
                c10 = 2;
                if (name.startsWith("set") || name.length() <= 3) {
                    c11 = 2;
                } else {
                    c11 = 1;
                }
                name2 = hVar.f76772e.getName();
                if (name2.startsWith("set") && name2.length() > 3) {
                    c10 = 1;
                }
                if (c11 != c10) {
                    aVar = this.f76854d;
                    if (aVar == null) {
                        hVarB0 = aVar.b0(hVar, hVar2);
                        if (hVarB0 != hVar) {
                            if (hVarB0 != hVar2) {
                            }
                            eVar = eVar2;
                        } else {
                            continue;
                        }
                    }
                    String strT = t();
                    String strI1 = hVar.i1();
                    String strI2 = hVar2.i1();
                    StringBuilder sbB = m.b("Conflicting setter definitions for property \"", strT, "\": ", strI1, " vs ");
                    sbB.append(strI2);
                    throw new IllegalArgumentException(sbB.toString());
                }
                if (c11 < c10) {
                    eVar = eVar2;
                }
            } else if (declaringClass.isAssignableFrom(declaringClass2)) {
                eVar = eVar2;
            } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                continue;
            } else {
                name = hVar2.f76772e.getName();
                c10 = 2;
                if (name.startsWith("set")) {
                    c11 = 2;
                } else {
                    c11 = 2;
                }
                name2 = hVar.f76772e.getName();
                if (name2.startsWith("set")) {
                    c10 = 1;
                }
                if (c11 != c10) {
                    aVar = this.f76854d;
                    if (aVar == null) {
                        hVarB0 = aVar.b0(hVar, hVar2);
                        if (hVarB0 != hVar) {
                            if (hVarB0 != hVar2) {
                            }
                            eVar = eVar2;
                        } else {
                            continue;
                        }
                    }
                    String strT2 = t();
                    String strI3 = hVar.i1();
                    String strI4 = hVar2.i1();
                    StringBuilder sbB2 = m.b("Conflicting setter definitions for property \"", strT2, "\": ", strI3, " vs ");
                    sbB2.append(strI4);
                    throw new IllegalArgumentException(sbB2.toString());
                }
                if (c11 < c10) {
                    eVar = eVar2;
                }
            }
            eVar2 = eVar2.f76867b;
        }
    }

    @Override // p422ud.p
    public final void w() {
        L();
    }

    @Override // p422ud.p
    public final boolean x() {
        return A(this.f76857g) || A(this.f76859j) || A(this.f76860k) || z(this.f76858h);
    }

    @Override // p422ud.p
    public final boolean y() {
        Boolean bool = (Boolean) K(new d());
        return bool != null && bool.booleanValue();
    }

    public x(x xVar, r rVar) {
        this.f76853c = xVar.f76853c;
        this.f76854d = xVar.f76854d;
        this.f76856f = xVar.f76856f;
        this.f76855e = rVar;
        this.f76857g = xVar.f76857g;
        this.f76858h = xVar.f76858h;
        this.f76859j = xVar.f76859j;
        this.f76860k = xVar.f76860k;
        this.f76852b = xVar.f76852b;
    }
}
