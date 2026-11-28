package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Set;
import md.C20652a;
import p035Bd.AbstractC0365n;
import p035Bd.InterfaceC0359h;
import p674hd.InterfaceC18939i;
import p715jd.C19501e;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21200r;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p954xd.C25098a;
import p954xd.C25100c;
import p954xd.C25102e;
import p954xd.InterfaceC25105h;
import p954xd.InterfaceC25109l;
import p976yd.C25384j;
import p976yd.C25394t;

/* JADX INFO: renamed from: zd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25822d extends AbstractC25813U<Object> implements InterfaceC25105h, InterfaceC25109l {

    /* JADX INFO: renamed from: l */
    public static final C25100c[] f89347l;

    /* JADX INFO: renamed from: c */
    public final AbstractC21189g f89348c;

    /* JADX INFO: renamed from: d */
    public final C25100c[] f89349d;

    /* JADX INFO: renamed from: e */
    public final C25100c[] f89350e;

    /* JADX INFO: renamed from: f */
    public final C25098a f89351f;

    /* JADX INFO: renamed from: g */
    public final Object f89352g;

    /* JADX INFO: renamed from: h */
    public final AbstractC23492g f89353h;

    /* JADX INFO: renamed from: j */
    public final C25384j f89354j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC18939i.c f89355k;

    /* JADX INFO: renamed from: zd.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f89356a;

        static {
            int[] iArr = new int[InterfaceC18939i.c.values().length];
            f89356a = iArr;
            try {
                iArr[InterfaceC18939i.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f89356a[InterfaceC18939i.c.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f89356a[InterfaceC18939i.c.NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        new C21200r("#object-ref", null);
        f89347l = new C25100c[0];
    }

    public AbstractC25822d(AbstractC21189g abstractC21189g, C25102e c25102e, C25100c[] c25100cArr, C25100c[] c25100cArr2) {
        super(abstractC21189g);
        this.f89348c = abstractC21189g;
        this.f89349d = c25100cArr;
        this.f89350e = c25100cArr2;
        if (c25102e == null) {
            this.f89353h = null;
            this.f89351f = null;
            this.f89352g = null;
            this.f89354j = null;
            this.f89355k = null;
            return;
        }
        this.f89353h = c25102e.f85665g;
        this.f89351f = c25102e.f85663e;
        this.f89352g = c25102e.f85664f;
        this.f89354j = c25102e.f85666h;
        InterfaceC18939i.d dVarM29782b = c25102e.f85659a.m29782b();
        this.f89355k = dVarM29782b != null ? dVarM29782b.f60764b : null;
    }

    /* JADX INFO: renamed from: s */
    public static final C25100c[] m32218s(C25100c[] c25100cArr, AbstractC0365n abstractC0365n) {
        if (c25100cArr == null || c25100cArr.length == 0 || abstractC0365n == null || abstractC0365n == AbstractC0365n.f1245a) {
            return c25100cArr;
        }
        int length = c25100cArr.length;
        C25100c[] c25100cArr2 = new C25100c[length];
        for (int i10 = 0; i10 < length; i10++) {
            C25100c c25100c = c25100cArr[i10];
            if (c25100c != null) {
                c25100cArr2[i10] = c25100c.mo31201h(abstractC0365n);
            }
        }
        return c25100cArr2;
    }

    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final p798od.AbstractC21194l<?> mo31215a(p798od.AbstractC21205w r28, p798od.InterfaceC21185c r29) throws p798od.C21191i {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p996zd.AbstractC25822d.mo31215a(od.w, od.c):od.l");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    @Override // p954xd.InterfaceC25109l
    /* JADX INFO: renamed from: b */
    public final void mo31219b(AbstractC21205w abstractC21205w) throws C21191i {
        C25100c c25100c;
        AbstractC23742d abstractC23742d;
        Object objMo27881E;
        C25839u c25839u;
        C25100c c25100c2;
        C25100c[] c25100cArr = this.f89350e;
        int length = c25100cArr == null ? 0 : c25100cArr.length;
        C25100c[] c25100cArr2 = this.f89349d;
        int length2 = c25100cArr2.length;
        for (int i10 = 0; i10 < length2; i10++) {
            C25100c c25100c3 = c25100cArr2[i10];
            if (!c25100c3.f85643L && c25100c3.f85656x == null && (c25839u = abstractC21205w.f69090f) != null) {
                c25100c3.mo31199f(c25839u);
                if (i10 < length && (c25100c2 = c25100cArr[i10]) != null) {
                    c25100c2.mo31199f(c25839u);
                }
            }
            if (c25100c3.f85655l == null) {
                AbstractC21183a abstractC21183aM29121c = abstractC21205w.f69085a.m29121c();
                AbstractC21194l<Object> abstractC21194lM27974n = null;
                AbstractC23492g abstractC23492g = c25100c3.f85652h;
                if (abstractC23492g != null && (objMo27881E = abstractC21183aM29121c.mo27881E(abstractC23492g)) != null) {
                    InterfaceC0359h interfaceC0359hM27935b = abstractC21205w.m27935b(objMo27881E);
                    abstractC21205w.m27975o();
                    AbstractC21189g abstractC21189gM596a = interfaceC0359hM27935b.m596a();
                    abstractC21194lM27974n = new C25806M(interfaceC0359hM27935b, abstractC21189gM596a, abstractC21189gM596a.m27940y1() ? null : abstractC21205w.m27974n(abstractC21189gM596a, c25100c3));
                }
                if (abstractC21194lM27974n == null) {
                    AbstractC21189g abstractC21189g = c25100c3.f85650f;
                    if (abstractC21189g == null) {
                        abstractC21189g = c25100c3.f85649e;
                        if (!Modifier.isFinal(abstractC21189g.f69047b.getModifiers())) {
                            if (abstractC21189g.mo255x1() || abstractC21189g.mo288i1() > 0) {
                                c25100c3.f85651g = abstractC21189g;
                            }
                        }
                    }
                    abstractC21194lM27974n = abstractC21205w.m27974n(abstractC21189g, c25100c3);
                    if (abstractC21189g.mo255x1() && (abstractC23742d = (AbstractC23742d) abstractC21189g.mo251l1().f69050e) != null && (abstractC21194lM27974n instanceof AbstractC25104g)) {
                        abstractC21194lM27974n = ((AbstractC25104g) abstractC21194lM27974n).mo31214o(abstractC23742d);
                    }
                    if (i10 < length) {
                        c25100c3.mo31200g(abstractC21194lM27974n);
                    } else {
                        c25100c3.mo31200g(abstractC21194lM27974n);
                    }
                } else if (i10 < length || (c25100c = c25100cArr[i10]) == null) {
                    c25100c3.mo31200g(abstractC21194lM27974n);
                } else {
                    c25100c.mo31200g(abstractC21194lM27974n);
                }
            }
        }
        C25098a c25098a = this.f89351f;
        if (c25098a != null) {
            AbstractC21194l<?> abstractC21194l = c25098a.f85635c;
            if (abstractC21194l instanceof InterfaceC25105h) {
                AbstractC21194l<?> abstractC21194lM27977q = abstractC21205w.m27977q(abstractC21194l, c25098a.f85633a);
                c25098a.f85635c = abstractC21194lM27977q;
                if (abstractC21194lM27977q instanceof C25838t) {
                    c25098a.f85636d = (C25838t) abstractC21194lM27977q;
                }
            }
        }
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        if (this.f89354j != null) {
            abstractC16302f.mo20139h(obj);
            m32219o(obj, abstractC16302f, abstractC21205w, abstractC23742d);
            return;
        }
        abstractC16302f.mo20139h(obj);
        C20652a c20652aM32221q = m32221q(abstractC23742d, obj, EnumC16307k.START_OBJECT);
        abstractC23742d.mo30095e(abstractC16302f, c20652aM32221q);
        if (this.f89352g != null) {
            m32223u(abstractC21205w);
            throw null;
        }
        m32222t(obj, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aM32221q);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: i */
    public final boolean mo27950i() {
        return this.f89354j != null;
    }

    /* JADX INFO: renamed from: o */
    public final void m32219o(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        C25384j c25384j = this.f89354j;
        C25394t c25394tMo27970j = abstractC21205w.mo27970j(obj, c25384j.f87121c);
        Object obj2 = c25394tMo27970j.f87152b;
        boolean z10 = c25384j.f87123e;
        AbstractC21194l<Object> abstractC21194l = c25384j.f87122d;
        if (obj2 != null && (c25394tMo27970j.f87153c || z10)) {
            abstractC16302f.getClass();
            abstractC21194l.mo27947f(c25394tMo27970j.f87152b, abstractC16302f, abstractC21205w);
            return;
        }
        if (obj2 == null) {
            c25394tMo27970j.f87152b = c25394tMo27970j.f87151a.mo25135c(obj);
        }
        Object obj3 = c25394tMo27970j.f87152b;
        if (z10) {
            abstractC21194l.mo27947f(obj3, abstractC16302f, abstractC21205w);
            return;
        }
        C20652a c20652aM32221q = m32221q(abstractC23742d, obj, EnumC16307k.START_OBJECT);
        abstractC23742d.mo30095e(abstractC16302f, c20652aM32221q);
        c25394tMo27970j.f87153c = true;
        abstractC16302f.getClass();
        C19501e c19501e = c25384j.f87120b;
        if (c19501e != null) {
            abstractC16302f.mo636o(c19501e);
            abstractC21194l.mo27947f(c25394tMo27970j.f87152b, abstractC16302f, abstractC21205w);
        }
        if (this.f89352g != null) {
            m32223u(abstractC21205w);
            throw null;
        }
        m32222t(obj, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aM32221q);
    }

    /* JADX INFO: renamed from: p */
    public final void m32220p(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, boolean z10) throws IOException {
        C25384j c25384j = this.f89354j;
        C25394t c25394tMo27970j = abstractC21205w.mo27970j(obj, c25384j.f87121c);
        Object obj2 = c25394tMo27970j.f87152b;
        boolean z11 = c25384j.f87123e;
        AbstractC21194l<Object> abstractC21194l = c25384j.f87122d;
        if (obj2 != null && (c25394tMo27970j.f87153c || z11)) {
            abstractC21194l.mo27947f(obj2, abstractC16302f, abstractC21205w);
            return;
        }
        if (obj2 == null) {
            c25394tMo27970j.f87152b = c25394tMo27970j.f87151a.mo25135c(obj);
        }
        Object obj3 = c25394tMo27970j.f87152b;
        if (z11) {
            abstractC21194l.mo27947f(obj3, abstractC16302f, abstractC21205w);
            return;
        }
        if (z10) {
            abstractC16302f.mo633l0(obj);
        }
        c25394tMo27970j.f87153c = true;
        C19501e c19501e = c25384j.f87120b;
        if (c19501e != null) {
            abstractC16302f.mo636o(c19501e);
            abstractC21194l.mo27947f(c25394tMo27970j.f87152b, abstractC16302f, abstractC21205w);
        }
        if (this.f89352g != null) {
            m32223u(abstractC21205w);
            throw null;
        }
        m32222t(obj, abstractC16302f, abstractC21205w);
        if (z10) {
            abstractC16302f.mo634m();
        }
    }

    /* JADX INFO: renamed from: q */
    public final C20652a m32221q(AbstractC23742d abstractC23742d, Object obj, EnumC16307k enumC16307k) {
        AbstractC23492g abstractC23492g = this.f89353h;
        if (abstractC23492g == null) {
            return abstractC23742d.m30094d(obj, enumC16307k);
        }
        Object objMo29753k1 = abstractC23492g.mo29753k1(obj);
        if (objMo29753k1 == null) {
            objMo29753k1 = "";
        }
        C20652a c20652aM30094d = abstractC23742d.m30094d(obj, enumC16307k);
        c20652aM30094d.f67117c = objMo29753k1;
        return c20652aM30094d;
    }

    /* JADX INFO: renamed from: r */
    public abstract AbstractC25822d mo31205r();

    /* JADX INFO: renamed from: t */
    public final void m32222t(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        if (this.f89350e != null) {
            abstractC21205w.getClass();
        }
        C25100c[] c25100cArr = this.f89349d;
        int i10 = 0;
        try {
            int length = c25100cArr.length;
            while (i10 < length) {
                C25100c c25100c = c25100cArr[i10];
                if (c25100c != null) {
                    c25100c.mo31203j(obj, abstractC16302f, abstractC21205w);
                }
                i10++;
            }
            C25098a c25098a = this.f89351f;
            if (c25098a != null) {
                c25098a.m31191a(obj, abstractC16302f, abstractC21205w);
            }
        } catch (Exception e10) {
            AbstractC25813U.m32212n(abstractC21205w, e10, obj, i10 != c25100cArr.length ? c25100cArr[i10].f85647c.f62695a : "[anySetter]");
            throw null;
        } catch (StackOverflowError e11) {
            C21191i c21191i = new C21191i(abstractC16302f, "Infinite recursion (StackOverflowError)", e11);
            c21191i.m27943d(new C21191i.a(obj, i10 != c25100cArr.length ? c25100cArr[i10].f85647c.f62695a : "[anySetter]"));
            throw c21191i;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m32223u(AbstractC21205w abstractC21205w) throws IOException {
        if (this.f89350e != null) {
            abstractC21205w.getClass();
        }
        m32213l(this.f89352g, abstractC21205w);
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public abstract AbstractC25822d mo31206v(Object obj);

    /* JADX INFO: renamed from: w */
    public abstract AbstractC25822d mo31207w(Set<String> set);

    /* JADX INFO: renamed from: x */
    public abstract AbstractC25822d mo31208x(C25384j c25384j);

    public AbstractC25822d(AbstractC25822d abstractC25822d, C25384j c25384j, Object obj) {
        super(abstractC25822d.f89335a);
        this.f89348c = abstractC25822d.f89348c;
        this.f89349d = abstractC25822d.f89349d;
        this.f89350e = abstractC25822d.f89350e;
        this.f89353h = abstractC25822d.f89353h;
        this.f89351f = abstractC25822d.f89351f;
        this.f89354j = c25384j;
        this.f89352g = obj;
        this.f89355k = abstractC25822d.f89355k;
    }

    public AbstractC25822d(AbstractC25822d abstractC25822d, Set<String> set) {
        super(abstractC25822d.f89335a);
        this.f89348c = abstractC25822d.f89348c;
        C25100c[] c25100cArr = abstractC25822d.f89349d;
        C25100c[] c25100cArr2 = abstractC25822d.f89350e;
        int length = c25100cArr.length;
        ArrayList arrayList = new ArrayList(length);
        ArrayList arrayList2 = c25100cArr2 == null ? null : new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            C25100c c25100c = c25100cArr[i10];
            if (!set.contains(c25100c.f85647c.f62695a)) {
                arrayList.add(c25100c);
                if (c25100cArr2 != null) {
                    arrayList2.add(c25100cArr2[i10]);
                }
            }
        }
        this.f89349d = (C25100c[]) arrayList.toArray(new C25100c[arrayList.size()]);
        this.f89350e = arrayList2 != null ? (C25100c[]) arrayList2.toArray(new C25100c[arrayList2.size()]) : null;
        this.f89353h = abstractC25822d.f89353h;
        this.f89351f = abstractC25822d.f89351f;
        this.f89354j = abstractC25822d.f89354j;
        this.f89352g = abstractC25822d.f89352g;
        this.f89355k = abstractC25822d.f89355k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC25822d(AbstractC25822d abstractC25822d, AbstractC0365n abstractC0365n) {
        super(abstractC25822d.f89335a);
        C25100c[] c25100cArrM32218s = m32218s(abstractC25822d.f89349d, abstractC0365n);
        C25100c[] c25100cArrM32218s2 = m32218s(abstractC25822d.f89350e, abstractC0365n);
        this.f89348c = abstractC25822d.f89348c;
        this.f89349d = c25100cArrM32218s;
        this.f89350e = c25100cArrM32218s2;
        this.f89353h = abstractC25822d.f89353h;
        this.f89351f = abstractC25822d.f89351f;
        this.f89354j = abstractC25822d.f89354j;
        this.f89352g = abstractC25822d.f89352g;
        this.f89355k = abstractC25822d.f89355k;
    }
}
