package p290o0;

import Bd.c;
import C9.k;
import D1.f;
import F9.j;
import I.E0;
import K.L0;
import O0.i;
import Sb.C2305w;
import Sb.K1;
import U0.d;
import V0.C;
import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p024b0.C3021l1;
import p252m1.AbstractC5433a;
import p252m1.C5435b;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p291o1.C5571k;
import p291o1.C5583s;
import p291o1.G0;
import p291o1.r;
import p308oi.l;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.D;
import p447w1.H;
import p447w1.K;
import p447w1.L;
import p507z1.A;
import p507z1.C7015c;
import p507z1.Q;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends i.c implements B, r, G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C7015c f66399L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public X f66400M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public f.a f66401Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public l<? super Q, Unit> f66402T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f66403U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f66404V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f66405W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f66406X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public List<C7015c.d<A>> f66407Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public l<? super List<d>, Unit> f66408Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public i f66409a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public C f66410b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public l<? super a, Unit> f66411c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Map<AbstractC5433a, Integer> f66412d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public e f66413e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public E0 f66414f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public a f66415g0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C7015c f66416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C7015c f66417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f66418c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f66419d = null;

        public a(C7015c c7015c, C7015c c7015c2) {
            this.f66416a = c7015c;
            this.f66417b = c7015c2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f66416a, aVar.f66416a) && kotlin.jvm.internal.l.c(this.f66417b, aVar.f66417b) && this.f66418c == aVar.f66418c && kotlin.jvm.internal.l.c(this.f66419d, aVar.f66419d);
        }

        public final int hashCode() {
            int iB = j.b((this.f66417b.hashCode() + (this.f66416a.hashCode() * 31)) * 31, 31, this.f66418c);
            e eVar = this.f66419d;
            return iB + (eVar == null ? 0 : eVar.hashCode());
        }

        public final String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.f66416a) + ", substitution=" + ((Object) this.f66417b) + ", isShowingSubstitution=" + this.f66418c + ", layoutCache=" + this.f66419d + ')';
        }
    }

    public o() {
        throw null;
    }

    public o(C7015c c7015c, X x10, f.a aVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, i iVar, C c10, l lVar3) {
        this.f66399L = c7015c;
        this.f66400M = x10;
        this.f66401Q = aVar;
        this.f66402T = lVar;
        this.f66403U = i10;
        this.f66404V = z10;
        this.f66405W = i11;
        this.f66406X = i12;
        this.f66407Y = list;
        this.f66408Z = lVar2;
        this.f66409a0 = iVar;
        this.f66410b0 = c10;
        this.f66411c0 = lVar3;
    }

    @Override // p291o1.G0
    public final void I0(L l) {
        int i10 = 9;
        E0 e10 = this.f66414f0;
        if (e10 == null) {
            e10 = new E0(this, i10);
            this.f66414f0 = e10;
        }
        C7015c c7015c = this.f66399L;
        p445vi.l<Object>[] lVarArr = H.f80111a;
        l.d(D.f80051B, c.l(c7015c));
        a aVar = this.f66415g0;
        if (aVar != null) {
            C7015c c7015c2 = aVar.f66417b;
            K<C7015c> k10 = D.f80052C;
            p445vi.l<Object>[] lVarArr2 = H.f80111a;
            p445vi.l<Object> lVar = lVarArr2[16];
            l.d(k10, c7015c2);
            boolean z10 = aVar.f66418c;
            K<Boolean> k11 = D.f80053D;
            p445vi.l<Object> lVar2 = lVarArr2[17];
            l.d(k11, Boolean.valueOf(z10));
        }
        l.d(C6561p.l, new C6546a(null, new k(this, 13)));
        l.d(C6561p.f80164m, new C6546a(null, new K1(this, 11)));
        l.d(C6561p.f80165n, new C6546a(null, new L0(this, i10)));
        H.b(l, e10);
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.B
    public final int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return C3021l1.a(t2(l).e(l.getLayoutDirection()).c());
    }

    /* JADX WARN: Failed to calculate best type for var: r4v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v15 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // p291o1.r
    public final void i(p291o1.H r24) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p290o0.o.i(o1.H):void");
    }

    @Override // p291o1.B
    public final int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return t2(l).a(i10, l.getLayoutDirection());
    }

    @Override // p291o1.B
    public final int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return t2(l).a(i10, l.getLayoutDirection());
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            e eVarT2 = t2(interfaceC5440d0);
            boolean zC = eVarT2.c(j10, interfaceC5440d0.getLayoutDirection());
            Q q2 = eVarT2.f66335n;
            if (q2 == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + eVarT2);
            }
            q2.f86314b.f86397a.a();
            if (zC) {
                C5571k.e(this, 2).C1();
                l<? super Q, Unit> lVar = this.f66402T;
                if (lVar != null) {
                    lVar.invoke(q2);
                }
                i iVar = this.f66409a0;
                if (iVar != null) {
                    Q q10 = iVar.f66373d.f66387b;
                    if (q10 != null && !kotlin.jvm.internal.l.c(q10.f86313a.f86303a, q2.f86313a.f86303a)) {
                        iVar.f66371b.c();
                    }
                    iVar.f66373d = m.a(iVar.f66373d, null, q2, 1);
                }
                Map<AbstractC5433a, Integer> linkedHashMap = this.f66412d0;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>(2);
                }
                linkedHashMap.put(C5435b.f64951a, Integer.valueOf(Math.round(q2.f86316d)));
                linkedHashMap.put(C5435b.f64952b, Integer.valueOf(Math.round(q2.f86317e)));
                this.f66412d0 = linkedHashMap;
            }
            l<? super List<d>, Unit> lVar2 = this.f66408Z;
            if (lVar2 != null) {
                lVar2.invoke(q2.f86318f);
            }
            long j11 = q2.f86315c;
            int i10 = (int) (j11 >> 32);
            int i11 = (int) (j11 & 4294967295L);
            y0 y0VarZ = z10.z(O1.a.C0145a.b(i10, i10, i11, i11));
            Map<AbstractC5433a, Integer> map = this.f66412d0;
            kotlin.jvm.internal.l.d(map);
            InterfaceC5436b0 interfaceC5436b0G0 = interfaceC5440d0.G0(i10, i11, map, new C2305w(y0VarZ, 5));
            Trace.endSection();
            return interfaceC5436b0G0;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void r2(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (z11 || z12 || z13) {
            e eVarS2 = s2();
            C7015c c7015c = this.f66399L;
            X x10 = this.f66400M;
            f.a aVar = this.f66401Q;
            int i10 = this.f66403U;
            boolean z14 = this.f66404V;
            int i11 = this.f66405W;
            int i12 = this.f66406X;
            List<C7015c.d<A>> list = this.f66407Y;
            eVarS2.f66323a = c7015c;
            boolean zC = x10.c(eVarS2.f66333k);
            eVarS2.f66333k = x10;
            if (!zC) {
                eVarS2.f66338q <<= 2;
                eVarS2.l = null;
                eVarS2.f66335n = null;
                eVarS2.f66337p = -1;
                eVarS2.f66336o = -1;
            }
            eVarS2.f66324b = aVar;
            eVarS2.f66325c = i10;
            eVarS2.f66326d = z14;
            eVarS2.f66327e = i11;
            eVarS2.f66328f = i12;
            eVarS2.f66329g = list;
            eVarS2.f66338q = (eVarS2.f66338q << 2) | 2;
            eVarS2.l = null;
            eVarS2.f66335n = null;
            eVarS2.f66337p = -1;
            eVarS2.f66336o = -1;
        }
        if (this.f14366H) {
            if (z11 || (z10 && this.f66414f0 != null)) {
                C5571k.g(this).Q();
            }
            if (z11 || z12 || z13) {
                C5571k.g(this).P();
                C5583s.a(this);
            }
            if (z10) {
                C5583s.a(this);
            }
        }
    }

    @Override // p291o1.B
    public final int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return C3021l1.a(t2(l).e(l.getLayoutDirection()).b());
    }

    public final e s2() {
        if (this.f66413e0 == null) {
            this.f66413e0 = new e(this.f66399L, this.f66400M, this.f66401Q, this.f66403U, this.f66404V, this.f66405W, this.f66406X, this.f66407Y);
        }
        e eVar = this.f66413e0;
        kotlin.jvm.internal.l.d(eVar);
        return eVar;
    }

    public final e t2(O1.c cVar) {
        e eVar;
        a aVar = this.f66415g0;
        if (aVar != null && aVar.f66418c && (eVar = aVar.f66419d) != null) {
            eVar.d(cVar);
            return eVar;
        }
        e eVarS2 = s2();
        eVarS2.d(cVar);
        return eVarS2;
    }

    public final boolean u2(l<? super Q, Unit> lVar, l<? super List<d>, Unit> lVar2, i iVar, l<? super a, Unit> lVar3) {
        boolean z10;
        if (this.f66402T != lVar) {
            this.f66402T = lVar;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f66408Z != lVar2) {
            this.f66408Z = lVar2;
            z10 = true;
        }
        if (!kotlin.jvm.internal.l.c(this.f66409a0, iVar)) {
            this.f66409a0 = iVar;
            z10 = true;
        }
        if (this.f66411c0 == lVar3) {
            return z10;
        }
        this.f66411c0 = lVar3;
        return true;
    }

    public final boolean v2(X x10, List list, int i10, int i11, boolean z10, f.a aVar, int i12) {
        boolean z11 = !this.f66400M.c(x10);
        this.f66400M = x10;
        if (!kotlin.jvm.internal.l.c(this.f66407Y, list)) {
            this.f66407Y = list;
            z11 = true;
        }
        if (this.f66406X != i10) {
            this.f66406X = i10;
            z11 = true;
        }
        if (this.f66405W != i11) {
            this.f66405W = i11;
            z11 = true;
        }
        if (this.f66404V != z10) {
            this.f66404V = z10;
            z11 = true;
        }
        if (!kotlin.jvm.internal.l.c(this.f66401Q, aVar)) {
            this.f66401Q = aVar;
            z11 = true;
        }
        if (this.f66403U == i12) {
            return z11;
        }
        this.f66403U = i12;
        return true;
    }

    public final boolean w2(C7015c c7015c) {
        boolean zC = kotlin.jvm.internal.l.c(this.f66399L.f86347b, c7015c.f86347b);
        boolean z10 = (zC && kotlin.jvm.internal.l.c(this.f66399L.f86346a, c7015c.f86346a)) ? false : true;
        if (z10) {
            this.f66399L = c7015c;
        }
        if (!zC) {
            this.f66415g0 = null;
        }
        return z10;
    }
}
