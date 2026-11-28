package p785o0;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p053C9.C0595k;
import p067D1.AbstractC0751f;
import p118F9.C1364j;
import p170I.C2050E0;
import p212K.C2964L0;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.InterfaceC4289c;
import p389Sb.C5894K1;
import p389Sb.C6164w;
import p419U0.C6544d;
import p438V0.InterfaceC6957C;
import p558b0.C9697l1;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.C20509b;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.C21008k;
import p786o1.C21024s;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC20961G0;
import p786o1.InterfaceC21022r;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import p985z1.C25643A;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25672c;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: o0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20945o extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC21022r, InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public C25672c f68068L;

    /* JADX INFO: renamed from: M */
    public C25665X f68069M;

    /* JADX INFO: renamed from: Q */
    public AbstractC0751f.a f68070Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC21233l<? super C25659Q, Unit> f68071T;

    /* JADX INFO: renamed from: U */
    public int f68072U;

    /* JADX INFO: renamed from: V */
    public boolean f68073V;

    /* JADX INFO: renamed from: W */
    public int f68074W;

    /* JADX INFO: renamed from: X */
    public int f68075X;

    /* JADX INFO: renamed from: Y */
    public List<C25672c.d<C25643A>> f68076Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC21233l<? super List<C6544d>, Unit> f68077Z;

    /* JADX INFO: renamed from: a0 */
    public C20939i f68078a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC6957C f68079b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC21233l<? super a, Unit> f68080c0;

    /* JADX INFO: renamed from: d0 */
    public Map<AbstractC20507a, Integer> f68081d0;

    /* JADX INFO: renamed from: e0 */
    public C20935e f68082e0;

    /* JADX INFO: renamed from: f0 */
    public C2050E0 f68083f0;

    /* JADX INFO: renamed from: g0 */
    public a f68084g0;

    /* JADX INFO: renamed from: o0.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C25672c f68085a;

        /* JADX INFO: renamed from: b */
        public C25672c f68086b;

        /* JADX INFO: renamed from: c */
        public boolean f68087c = false;

        /* JADX INFO: renamed from: d */
        public C20935e f68088d = null;

        public a(C25672c c25672c, C25672c c25672c2) {
            this.f68085a = c25672c;
            this.f68086b = c25672c2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f68085a, aVar.f68085a) && C19981l.m26521c(this.f68086b, aVar.f68086b) && this.f68087c == aVar.f68087c && C19981l.m26521c(this.f68088d, aVar.f68088d);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b((this.f68086b.hashCode() + (this.f68085a.hashCode() * 31)) * 31, 31, this.f68087c);
            C20935e c20935e = this.f68088d;
            return iM2296b + (c20935e == null ? 0 : c20935e.hashCode());
        }

        public final String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.f68085a) + ", substitution=" + ((Object) this.f68086b) + ", isShowingSubstitution=" + this.f68087c + ", layoutCache=" + this.f68088d + ')';
        }
    }

    public C20945o() {
        throw null;
    }

    public C20945o(C25672c c25672c, C25665X c25665x, AbstractC0751f.a aVar, InterfaceC21233l interfaceC21233l, int i10, boolean z10, int i11, int i12, List list, InterfaceC21233l interfaceC21233l2, C20939i c20939i, InterfaceC6957C interfaceC6957C, InterfaceC21233l interfaceC21233l3) {
        this.f68068L = c25672c;
        this.f68069M = c25665x;
        this.f68070Q = aVar;
        this.f68071T = interfaceC21233l;
        this.f68072U = i10;
        this.f68073V = z10;
        this.f68074W = i11;
        this.f68075X = i12;
        this.f68076Y = list;
        this.f68077Z = interfaceC21233l2;
        this.f68078a0 = c20939i;
        this.f68079b0 = interfaceC6957C;
        this.f68080c0 = interfaceC21233l3;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        int i10 = 9;
        C2050E0 c2050e0 = this.f68083f0;
        if (c2050e0 == null) {
            c2050e0 = new C2050E0(this, i10);
            this.f68083f0 = c2050e0;
        }
        C25672c c25672c = this.f68068L;
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        interfaceC24253L.mo11527d(C24245D.f81874B, C0354c.m568l(c25672c));
        a aVar = this.f68084g0;
        if (aVar != null) {
            C25672c c25672c2 = aVar.f68086b;
            C24252K<C25672c> c24252k = C24245D.f81875C;
            InterfaceC23823l<Object>[] interfaceC23823lArr2 = C24249H.f81936a;
            InterfaceC23823l<Object> interfaceC23823l = interfaceC23823lArr2[16];
            interfaceC24253L.mo11527d(c24252k, c25672c2);
            boolean z10 = aVar.f68087c;
            C24252K<Boolean> c24252k2 = C24245D.f81876D;
            InterfaceC23823l<Object> interfaceC23823l2 = interfaceC23823lArr2[17];
            interfaceC24253L.mo11527d(c24252k2, Boolean.valueOf(z10));
        }
        interfaceC24253L.mo11527d(C24275p.f81989l, new C24260a(null, new C0595k(this, 13)));
        interfaceC24253L.mo11527d(C24275p.f81990m, new C24260a(null, new C5894K1(this, 11)));
        interfaceC24253L.mo11527d(C24275p.f81991n, new C24260a(null, new C2964L0(this, i10)));
        C24249H.m30462b(interfaceC24253L, c2050e0);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return C9697l1.m14029a(m27537t2(abstractC20970L).m27526e(abstractC20970L.getLayoutDirection()).mo3108c());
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
    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(p786o1.C20962H r24) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p785o0.C20945o.mo4790i(o1.H):void");
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return m27537t2(abstractC20970L).m27522a(i10, abstractC20970L.getLayoutDirection());
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return m27537t2(abstractC20970L).m27522a(i10, abstractC20970L.getLayoutDirection());
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            C20935e c20935eM27537t2 = m27537t2(interfaceC20514d0);
            boolean zM27524c = c20935eM27537t2.m27524c(j10, interfaceC20514d0.getLayoutDirection());
            C25659Q c25659q = c20935eM27537t2.f68001n;
            if (c25659q == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + c20935eM27537t2);
            }
            c25659q.f88232b.f88315a.mo3106a();
            if (zM27524c) {
                C21008k.m27768e(this, 2).m27717C1();
                InterfaceC21233l<? super C25659Q, Unit> interfaceC21233l = this.f68071T;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(c25659q);
                }
                C20939i c20939i = this.f68078a0;
                if (c20939i != null) {
                    C25659Q c25659q2 = c20939i.f68041d.f68055b;
                    if (c25659q2 != null && !C19981l.m26521c(c25659q2.f88231a.f88221a, c25659q.f88231a.f88221a)) {
                        c20939i.f68039b.m28075c();
                    }
                    c20939i.f68041d = C20943m.m27534a(c20939i.f68041d, null, c25659q, 1);
                }
                Map<AbstractC20507a, Integer> linkedHashMap = this.f68081d0;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>(2);
                }
                linkedHashMap.put(C20509b.f66602a, Integer.valueOf(Math.round(c25659q.f88234d)));
                linkedHashMap.put(C20509b.f66603b, Integer.valueOf(Math.round(c25659q.f88235e)));
                this.f68081d0 = linkedHashMap;
            }
            InterfaceC21233l<? super List<C6544d>, Unit> interfaceC21233l2 = this.f68077Z;
            if (interfaceC21233l2 != null) {
                interfaceC21233l2.invoke(c25659q.f88236f);
            }
            long j11 = c25659q.f88233c;
            int i10 = (int) (j11 >> 32);
            int i11 = (int) (j11 & 4294967295L);
            AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4287a.a.m6458b(i10, i10, i11, i11));
            Map<AbstractC20507a, Integer> map = this.f68081d0;
            C19981l.m26522d(map);
            InterfaceC20510b0 interfaceC20510b0Mo9770G0 = interfaceC20514d0.mo9770G0(i10, i11, map, new C6164w(abstractC20556y0Mo27057z, 5));
            Trace.endSection();
            return interfaceC20510b0Mo9770G0;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final void m27535r2(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (z11 || z12 || z13) {
            C20935e c20935eM27536s2 = m27536s2();
            C25672c c25672c = this.f68068L;
            C25665X c25665x = this.f68069M;
            AbstractC0751f.a aVar = this.f68070Q;
            int i10 = this.f68072U;
            boolean z14 = this.f68073V;
            int i11 = this.f68074W;
            int i12 = this.f68075X;
            List<C25672c.d<C25643A>> list = this.f68076Y;
            c20935eM27536s2.f67988a = c25672c;
            boolean zM31997c = c25665x.m31997c(c20935eM27536s2.f67998k);
            c20935eM27536s2.f67998k = c25665x;
            if (!zM31997c) {
                c20935eM27536s2.f68004q <<= 2;
                c20935eM27536s2.f67999l = null;
                c20935eM27536s2.f68001n = null;
                c20935eM27536s2.f68003p = -1;
                c20935eM27536s2.f68002o = -1;
            }
            c20935eM27536s2.f67989b = aVar;
            c20935eM27536s2.f67990c = i10;
            c20935eM27536s2.f67991d = z14;
            c20935eM27536s2.f67992e = i11;
            c20935eM27536s2.f67993f = i12;
            c20935eM27536s2.f67994g = list;
            c20935eM27536s2.f68004q = (c20935eM27536s2.f68004q << 2) | 2;
            c20935eM27536s2.f67999l = null;
            c20935eM27536s2.f68001n = null;
            c20935eM27536s2.f68003p = -1;
            c20935eM27536s2.f68002o = -1;
        }
        if (this.f14548H) {
            if (z11 || (z10 && this.f68083f0 != null)) {
                C21008k.m27770g(this).m27572Q();
            }
            if (z11 || z12 || z13) {
                C21008k.m27770g(this).m27571P();
                C21024s.m27795a(this);
            }
            if (z10) {
                C21024s.m27795a(this);
            }
        }
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return C9697l1.m14029a(m27537t2(abstractC20970L).m27526e(abstractC20970L.getLayoutDirection()).mo3107b());
    }

    /* JADX INFO: renamed from: s2 */
    public final C20935e m27536s2() {
        if (this.f68082e0 == null) {
            this.f68082e0 = new C20935e(this.f68068L, this.f68069M, this.f68070Q, this.f68072U, this.f68073V, this.f68074W, this.f68075X, this.f68076Y);
        }
        C20935e c20935e = this.f68082e0;
        C19981l.m26522d(c20935e);
        return c20935e;
    }

    /* JADX INFO: renamed from: t2 */
    public final C20935e m27537t2(InterfaceC4289c interfaceC4289c) {
        C20935e c20935e;
        a aVar = this.f68084g0;
        if (aVar != null && aVar.f68087c && (c20935e = aVar.f68088d) != null) {
            c20935e.m27525d(interfaceC4289c);
            return c20935e;
        }
        C20935e c20935eM27536s2 = m27536s2();
        c20935eM27536s2.m27525d(interfaceC4289c);
        return c20935eM27536s2;
    }

    /* JADX INFO: renamed from: u2 */
    public final boolean m27538u2(InterfaceC21233l<? super C25659Q, Unit> interfaceC21233l, InterfaceC21233l<? super List<C6544d>, Unit> interfaceC21233l2, C20939i c20939i, InterfaceC21233l<? super a, Unit> interfaceC21233l3) {
        boolean z10;
        if (this.f68071T != interfaceC21233l) {
            this.f68071T = interfaceC21233l;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f68077Z != interfaceC21233l2) {
            this.f68077Z = interfaceC21233l2;
            z10 = true;
        }
        if (!C19981l.m26521c(this.f68078a0, c20939i)) {
            this.f68078a0 = c20939i;
            z10 = true;
        }
        if (this.f68080c0 == interfaceC21233l3) {
            return z10;
        }
        this.f68080c0 = interfaceC21233l3;
        return true;
    }

    /* JADX INFO: renamed from: v2 */
    public final boolean m27539v2(C25665X c25665x, List list, int i10, int i11, boolean z10, AbstractC0751f.a aVar, int i12) {
        boolean z11 = !this.f68069M.m31997c(c25665x);
        this.f68069M = c25665x;
        if (!C19981l.m26521c(this.f68076Y, list)) {
            this.f68076Y = list;
            z11 = true;
        }
        if (this.f68075X != i10) {
            this.f68075X = i10;
            z11 = true;
        }
        if (this.f68074W != i11) {
            this.f68074W = i11;
            z11 = true;
        }
        if (this.f68073V != z10) {
            this.f68073V = z10;
            z11 = true;
        }
        if (!C19981l.m26521c(this.f68070Q, aVar)) {
            this.f68070Q = aVar;
            z11 = true;
        }
        if (this.f68072U == i12) {
            return z11;
        }
        this.f68072U = i12;
        return true;
    }

    /* JADX INFO: renamed from: w2 */
    public final boolean m27540w2(C25672c c25672c) {
        boolean zM26521c = C19981l.m26521c(this.f68068L.f88265b, c25672c.f88265b);
        boolean z10 = (zM26521c && C19981l.m26521c(this.f68068L.f88264a, c25672c.f88264a)) ? false : true;
        if (z10) {
            this.f68068L = c25672c;
        }
        if (!zM26521c) {
            this.f68084g0 = null;
        }
        return z10;
    }
}
