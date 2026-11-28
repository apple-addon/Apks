package p422ud;

import Bd.h;
import Bd.j;
import Bd.k;
import Bd.m;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p082de.AbstractC4927f;
import p164hd.A;
import p164hd.B;
import p164hd.C;
import p164hd.D;
import p164hd.E;
import p164hd.H;
import p164hd.InterfaceC5007a;
import p164hd.InterfaceC5008b;
import p164hd.InterfaceC5009c;
import p164hd.InterfaceC5010d;
import p164hd.InterfaceC5011e;
import p164hd.InterfaceC5012f;
import p164hd.InterfaceC5013g;
import p164hd.InterfaceC5014h;
import p164hd.InterfaceC5015i;
import p164hd.InterfaceC5016j;
import p164hd.InterfaceC5017k;
import p164hd.InterfaceC5018l;
import p164hd.J;
import p164hd.o;
import p164hd.p;
import p164hd.q;
import p164hd.r;
import p164hd.t;
import p164hd.u;
import p164hd.v;
import p164hd.w;
import p164hd.x;
import p164hd.y;
import p164hd.z;
import p303od.g;
import p303od.l;
import p303od.n;
import p323pd.c;
import p323pd.d;
import p323pd.e;
import p342qd.f;
import p440vd.b;
import p459wd.i;
import p518zd.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends p303od.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<? extends Annotation>[] f76818c = {e.class, E.class, InterfaceC5015i.class, A.class, v.class, C.class, InterfaceC5012f.class, q.class};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Class<? extends Annotation>[] f76819d = {c.class, E.class, InterfaceC5015i.class, A.class, C.class, InterfaceC5012f.class, q.class, r.class};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p402td.a f76820e;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient j<Class<?>, Boolean> f76821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f76822b;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76823a;

        static {
            int[] iArr = new int[e.a.values().length];
            f76823a = iArr;
            try {
                iArr[e.a.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76823a[e.a.NON_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76823a[e.a.NON_DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f76823a[e.a.NON_EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f76823a[e.a.DEFAULT_INCLUSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        p402td.a aVar;
        try {
            aVar = p402td.a.f76243a;
        } catch (Throwable unused) {
            aVar = null;
        }
        f76820e = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    public static p440vd.c c0(f fVar, AbstractC4927f abstractC4927f, g gVar) {
        p440vd.c iVar;
        p323pd.f fVar2;
        i iVarB;
        A.a aVarInclude;
        String strProperty;
        Class<?> clsDefaultImpl;
        A a10 = (A) abstractC4927f.P0(A.class);
        p323pd.g gVar2 = (p323pd.g) abstractC4927f.P0(p323pd.g.class);
        b bVar = null;
        if (gVar2 != null) {
            if (a10 != null) {
                Class<? extends p440vd.c<?>> clsValue = gVar2.value();
                fVar.e();
                iVar = (p440vd.c) Bd.g.e(clsValue, fVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS));
                fVar2 = (p323pd.f) abstractC4927f.P0(p323pd.f.class);
                if (fVar2 != null) {
                    Class<? extends b> clsValue2 = fVar2.value();
                    fVar.e();
                    bVar = (b) Bd.g.e(clsValue2, fVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS));
                }
                iVarB = iVar.b(a10.use(), bVar);
                aVarInclude = a10.include();
                if (aVarInclude == A.a.EXTERNAL_PROPERTY && (abstractC4927f instanceof C6303a)) {
                    aVarInclude = A.a.PROPERTY;
                }
                if (aVarInclude != null) {
                    throw new IllegalArgumentException("includeAs cannot be null");
                }
                iVarB.f82312b = aVarInclude;
                strProperty = a10.property();
                if (strProperty != null || strProperty.length() == 0) {
                    strProperty = iVarB.f82311a.a();
                }
                iVarB.f82313c = strProperty;
                clsDefaultImpl = a10.defaultImpl();
                if (clsDefaultImpl != A.c.class) {
                    clsDefaultImpl.isAnnotation();
                }
                a10.visible();
                return iVarB;
            }
            return null;
        }
        if (a10 != null) {
            A.b bVarUse = a10.use();
            A.b bVar2 = A.b.NONE;
            if (bVarUse == bVar2) {
                i iVar2 = new i();
                if (bVar2 == null) {
                    throw new IllegalArgumentException("idType cannot be null");
                }
                iVar2.f82311a = bVar2;
                iVar2.f82314d = null;
                iVar2.f82313c = bVar2.a();
                return iVar2;
            }
            iVar = new i();
            fVar2 = (p323pd.f) abstractC4927f.P0(p323pd.f.class);
            if (fVar2 != null) {
                Class<? extends b> clsValue3 = fVar2.value();
                fVar.e();
                bVar = (b) Bd.g.e(clsValue3, fVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS));
            }
            iVarB = iVar.b(a10.use(), bVar);
            aVarInclude = a10.include();
            if (aVarInclude == A.a.EXTERNAL_PROPERTY) {
                aVarInclude = A.a.PROPERTY;
            }
            if (aVarInclude != null) {
                throw new IllegalArgumentException("includeAs cannot be null");
            }
            iVarB.f82312b = aVarInclude;
            strProperty = a10.property();
            if (strProperty != null) {
                strProperty = iVarB.f82311a.a();
            } else {
                strProperty = iVarB.f82311a.a();
            }
            iVarB.f82313c = strProperty;
            clsDefaultImpl = a10.defaultImpl();
            if (clsDefaultImpl != A.c.class) {
                clsDefaultImpl.isAnnotation();
            }
            a10.visible();
            return iVarB;
        }
        return null;
    }

    public static boolean d0(Class cls, Class cls2) {
        if (cls.isPrimitive()) {
            return cls == Bd.g.p(cls2);
        }
        return cls2.isPrimitive() && cls2 == Bd.g.p(cls);
    }

    @Override // p303od.a
    public final p440vd.c<?> A(f<?> fVar, g gVar, g gVar2) {
        if (gVar2.x1() || gVar2.Y0()) {
            return null;
        }
        return c0(fVar, gVar, gVar2);
    }

    @Override // p303od.a
    public final p303od.a.C0790a B(g gVar) {
        q qVar = (q) gVar.P0(q.class);
        if (qVar != null) {
            qVar.value();
            return new p303od.a.C0790a(p303od.a.C0790a.EnumC0791a.MANAGED_REFERENCE);
        }
        InterfaceC5012f interfaceC5012f = (InterfaceC5012f) gVar.P0(InterfaceC5012f.class);
        if (interfaceC5012f == null) {
            return null;
        }
        interfaceC5012f.value();
        return new p303od.a.C0790a(p303od.a.C0790a.EnumC0791a.BACK_REFERENCE);
    }

    @Override // p303od.a
    public final p303od.r C(C6303a c6303a) {
        w wVar = (w) c6303a.f76744k.a(w.class);
        if (wVar == null) {
            return null;
        }
        String strNamespace = wVar.namespace();
        return p303od.r.b(wVar.value(), (strNamespace == null || strNamespace.length() != 0) ? strNamespace : null);
    }

    @Override // p303od.a
    public final Object D(g gVar) {
        e eVar = (e) gVar.P0(e.class);
        if (eVar == null) {
            return null;
        }
        Class<? extends h> clsContentConverter = eVar.contentConverter();
        if (clsContentConverter == null || Bd.g.l(clsContentConverter)) {
            clsContentConverter = null;
        }
        if (clsContentConverter == null || clsContentConverter == h.a.class) {
            return null;
        }
        return clsContentConverter;
    }

    @Override // p303od.a
    public final Object E(AbstractC4927f abstractC4927f) {
        e eVar = (e) abstractC4927f.P0(e.class);
        if (eVar == null) {
            return null;
        }
        Class<? extends h> clsConverter = eVar.converter();
        if (clsConverter == null || Bd.g.l(clsConverter)) {
            clsConverter = null;
        }
        if (clsConverter == null || clsConverter == h.a.class) {
            return null;
        }
        return clsConverter;
    }

    @Override // p303od.a
    public final String[] F(C6303a c6303a) {
        u uVar = (u) c6303a.f76744k.a(u.class);
        if (uVar == null) {
            return null;
        }
        return uVar.value();
    }

    @Override // p303od.a
    public final Boolean G(AbstractC4927f abstractC4927f) {
        u uVar = (u) abstractC4927f.P0(u.class);
        if (uVar == null || !uVar.alphabetic()) {
            return null;
        }
        return Boolean.TRUE;
    }

    @Override // p303od.a
    public final e.b H(AbstractC4927f abstractC4927f) {
        e eVar = (e) abstractC4927f.P0(e.class);
        if (eVar == null) {
            return null;
        }
        return eVar.typing();
    }

    @Override // p303od.a
    public final Object I(AbstractC4927f abstractC4927f) {
        Class<? extends l> clsUsing;
        e eVar = (e) abstractC4927f.P0(e.class);
        if (eVar != null && (clsUsing = eVar.using()) != l.a.class) {
            return clsUsing;
        }
        v vVar = (v) abstractC4927f.P0(v.class);
        if (vVar == null || !vVar.value()) {
            return null;
        }
        return new F(0, abstractC4927f.T0());
    }

    @Override // p303od.a
    public final x.a J(g gVar) {
        x xVar = (x) gVar.P0(x.class);
        x.a aVar = x.a.f59221c;
        if (xVar == null) {
            return aVar;
        }
        p164hd.F fNulls = xVar.nulls();
        p164hd.F fContentNulls = xVar.contentNulls();
        if (fNulls == null) {
            fNulls = p164hd.F.DEFAULT;
        }
        if (fContentNulls == null) {
            fContentNulls = p164hd.F.DEFAULT;
        }
        p164hd.F f10 = p164hd.F.DEFAULT;
        return (fNulls == f10 && fContentNulls == f10) ? aVar : new x.a(fNulls, fContentNulls);
    }

    @Override // p303od.a
    public final List<p440vd.a> K(AbstractC4927f abstractC4927f) {
        y yVar = (y) abstractC4927f.P0(y.class);
        if (yVar == null) {
            return null;
        }
        y.a[] aVarArrValue = yVar.value();
        ArrayList arrayList = new ArrayList(aVarArrValue.length);
        for (y.a aVar : aVarArrValue) {
            arrayList.add(new p440vd.a(aVar.value(), aVar.name()));
        }
        return arrayList;
    }

    @Override // p303od.a
    public final String L(C6303a c6303a) {
        B b10 = (B) c6303a.f76744k.a(B.class);
        if (b10 == null) {
            return null;
        }
        return b10.value();
    }

    @Override // p303od.a
    public final p440vd.c M(g gVar, p303od.u uVar, C6303a c6303a) {
        return c0(uVar, c6303a, gVar);
    }

    @Override // p303od.a
    public final Bd.n N(g gVar) {
        C c10 = (C) gVar.P0(C.class);
        if (c10 == null || !c10.enabled()) {
            return null;
        }
        String strPrefix = c10.prefix();
        String strSuffix = c10.suffix();
        boolean z10 = false;
        boolean z11 = strPrefix != null && strPrefix.length() > 0;
        if (strSuffix != null && strSuffix.length() > 0) {
            z10 = true;
        }
        if (z11) {
            return z10 ? new k(strPrefix, strSuffix) : new Bd.l(strPrefix);
        }
        return z10 ? new m(strSuffix) : Bd.n.f1263a;
    }

    @Override // p303od.a
    public final Class<?>[] O(AbstractC4927f abstractC4927f) {
        E e10 = (E) abstractC4927f.P0(E.class);
        if (e10 == null) {
            return null;
        }
        return e10.value();
    }

    @Override // p303od.a
    public final Boolean P(h hVar) {
        InterfaceC5009c interfaceC5009c = (InterfaceC5009c) hVar.P0(InterfaceC5009c.class);
        if (interfaceC5009c == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC5009c.enabled());
    }

    @Override // p303od.a
    @Deprecated
    public final boolean Q(h hVar) {
        return hVar.l1(InterfaceC5009c.class);
    }

    @Override // p303od.a
    public final Boolean R(g gVar) {
        InterfaceC5010d interfaceC5010d = (InterfaceC5010d) gVar.P0(InterfaceC5010d.class);
        if (interfaceC5010d == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC5010d.enabled());
    }

    @Override // p303od.a
    public final Boolean S(g gVar) {
        D d10 = (D) gVar.P0(D.class);
        if (d10 == null) {
            return null;
        }
        return Boolean.valueOf(d10.value());
    }

    @Override // p303od.a
    @Deprecated
    public final boolean T(h hVar) {
        D d10 = (D) hVar.P0(D.class);
        return d10 != null && d10.value();
    }

    @Override // p303od.a
    @Deprecated
    public final boolean U(AbstractC4927f abstractC4927f) {
        p402td.a aVar;
        Boolean boolD;
        InterfaceC5013g interfaceC5013g = (InterfaceC5013g) abstractC4927f.P0(InterfaceC5013g.class);
        if (interfaceC5013g != null) {
            return interfaceC5013g.mode() != InterfaceC5013g.a.DISABLED;
        }
        if (!this.f76822b || !(abstractC4927f instanceof C6305c) || (aVar = f76820e) == null || (boolD = aVar.d(abstractC4927f)) == null) {
            return false;
        }
        return boolD.booleanValue();
    }

    @Override // p303od.a
    public final boolean V(g gVar) {
        Boolean boolB;
        p164hd.m mVar = (p164hd.m) gVar.P0(p164hd.m.class);
        if (mVar != null) {
            return mVar.value();
        }
        p402td.a aVar = f76820e;
        if (aVar == null || (boolB = aVar.b(gVar)) == null) {
            return false;
        }
        return boolB.booleanValue();
    }

    @Override // p303od.a
    public final Boolean W(g gVar) {
        p164hd.s sVar = (p164hd.s) gVar.P0(p164hd.s.class);
        if (sVar != null) {
            return Boolean.valueOf(sVar.required());
        }
        return null;
    }

    @Override // p303od.a
    public final boolean X(Annotation annotation) {
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        Boolean boolValueOf = this.f76821a.f1257b.get(clsAnnotationType);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(clsAnnotationType.getAnnotation(InterfaceC5007a.class) != null);
            this.f76821a.b(clsAnnotationType, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    @Override // p303od.a
    public final Boolean Y(C6303a c6303a) {
        o oVar = (o) c6303a.f76744k.a(o.class);
        if (oVar == null) {
            return null;
        }
        return Boolean.valueOf(oVar.value());
    }

    @Override // p303od.a
    public final Boolean Z(g gVar) {
        return Boolean.valueOf(gVar.l1(z.class));
    }

    @Override // p303od.a
    public final void a(f fVar, C6303a c6303a, ArrayList arrayList) {
        Class<?> cls;
        p303od.r rVarA;
        p303od.r rVarA2;
        p323pd.b bVar = (p323pd.b) c6303a.f76744k.a(p323pd.b.class);
        if (bVar == null) {
            return;
        }
        boolean zPrepend = bVar.prepend();
        pd.b.a[] aVarArrAttrs = bVar.attrs();
        int length = aVarArrAttrs.length;
        int i10 = 0;
        g gVarB = null;
        while (true) {
            cls = c6303a.f76737c;
            if (i10 >= length) {
                break;
            }
            if (gVarB == null) {
                gVarB = fVar.b(Object.class);
            }
            pd.b.a aVar = aVarArrAttrs[i10];
            p303od.q qVar = aVar.required() ? p303od.q.f67388h : p303od.q.f67389j;
            String strValue = aVar.value();
            String strPropName = aVar.propName();
            String strPropNamespace = aVar.propNamespace();
            if (strPropName.isEmpty()) {
                rVarA2 = p303od.r.f67398d;
            } else {
                rVarA2 = (strPropNamespace == null || strPropNamespace.isEmpty()) ? p303od.r.a(strPropName) : p303od.r.b(strPropName, strPropNamespace);
            }
            if (rVarA2.f67400a.length() <= 0) {
                rVarA2 = p303od.r.a(strValue);
            }
            p498yd.a aVar2 = new p498yd.a(strValue, Bd.q.z(fVar, new E(c6303a, cls, strValue, gVarB), rVarA2, qVar, aVar.include()), c6303a.f76744k, gVarB);
            if (zPrepend) {
                arrayList.add(i10, aVar2);
            } else {
                arrayList.add(aVar2);
            }
            i10++;
        }
        p323pd.b.InterfaceC0804b[] interfaceC0804bArrProps = bVar.props();
        if (interfaceC0804bArrProps.length > 0) {
            p323pd.b.InterfaceC0804b interfaceC0804b = interfaceC0804bArrProps[0];
            p303od.q qVar2 = interfaceC0804b.required() ? p303od.q.f67388h : p303od.q.f67389j;
            String strName = interfaceC0804b.name();
            String strNamespace = interfaceC0804b.namespace();
            if (strName.isEmpty()) {
                rVarA = p303od.r.f67398d;
            } else {
                rVarA = (strNamespace == null || strNamespace.isEmpty()) ? p303od.r.a(strName) : p303od.r.b(strName, strNamespace);
            }
            Bd.q.z(fVar, new E(c6303a, cls, rVarA.f67400a, fVar.b(interfaceC0804b.type())), rVarA, qVar2, interfaceC0804b.include());
            Class<? extends p478xd.n> clsValue = interfaceC0804b.value();
            fVar.e();
            ((p478xd.n) Bd.g.e(clsValue, fVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS))).m();
            throw null;
        }
    }

    @Override // p303od.a
    public final g a0(f<?> fVar, AbstractC4927f abstractC4927f, g gVar) throws p303od.i {
        Class<?> clsAs;
        Class<?> clsContentAs;
        g gVarK1;
        Class<?> clsKeyAs;
        g gVarK2;
        Ad.n nVar = fVar.f74283b.f74271c;
        e eVar = (e) abstractC4927f.P0(e.class);
        if (eVar == null || (clsAs = eVar.as()) == null || Bd.g.l(clsAs)) {
            clsAs = null;
        }
        if (clsAs != null) {
            if (gVar.v1(clsAs)) {
                gVar = gVar.K1();
            } else {
                Class<?> cls = gVar.f67370b;
                try {
                    if (clsAs.isAssignableFrom(cls)) {
                        nVar.getClass();
                        gVar = Ad.n.f(clsAs, gVar);
                    } else if (cls.isAssignableFrom(clsAs)) {
                        gVar = nVar.g(clsAs, gVar);
                    } else {
                        if (!d0(cls, clsAs)) {
                            throw new p303od.i(null, String.format("Cannot refine serialization type %s into %s; types not related", gVar, clsAs.getName()));
                        }
                        gVar = gVar.K1();
                    }
                } catch (IllegalArgumentException e10) {
                    throw new p303od.i(null, String.format("Failed to widen type %s with annotation (value %s), from '%s': %s", gVar, clsAs.getName(), abstractC4927f.getName(), e10.getMessage()), e10);
                }
            }
        }
        if (gVar.z1()) {
            g gVarO1 = gVar.o1();
            if (eVar == null || (clsKeyAs = eVar.keyAs()) == null || Bd.g.l(clsKeyAs)) {
                clsKeyAs = null;
            }
            if (clsKeyAs != null) {
                if (gVarO1.v1(clsKeyAs)) {
                    gVarK2 = gVarO1.K1();
                } else {
                    Class<?> cls2 = gVarO1.f67370b;
                    try {
                        if (clsKeyAs.isAssignableFrom(cls2)) {
                            nVar.getClass();
                            gVarK2 = Ad.n.f(clsKeyAs, gVarO1);
                        } else if (cls2.isAssignableFrom(clsKeyAs)) {
                            gVarK2 = nVar.g(clsKeyAs, gVarO1);
                        } else {
                            if (!d0(cls2, clsKeyAs)) {
                                throw new p303od.i(null, String.format("Cannot refine serialization key type %s into %s; types not related", gVarO1, clsKeyAs.getName()));
                            }
                            gVarK2 = gVarO1.K1();
                        }
                    } catch (IllegalArgumentException e11) {
                        throw new p303od.i(null, String.format("Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s", gVar, clsKeyAs.getName(), abstractC4927f.getName(), e11.getMessage()), e11);
                    }
                }
                gVar = ((Ad.f) gVar).K1(gVarK2);
            }
        }
        g gVarL1 = gVar.l1();
        if (gVarL1 != null) {
            if (eVar == null || (clsContentAs = eVar.contentAs()) == null || Bd.g.l(clsContentAs)) {
                clsContentAs = null;
            }
            if (clsContentAs != null) {
                if (gVarL1.v1(clsContentAs)) {
                    gVarK1 = gVarL1.K1();
                } else {
                    Class<?> cls3 = gVarL1.f67370b;
                    try {
                        if (clsContentAs.isAssignableFrom(cls3)) {
                            nVar.getClass();
                            gVarK1 = Ad.n.f(clsContentAs, gVarL1);
                        } else if (cls3.isAssignableFrom(clsContentAs)) {
                            gVarK1 = nVar.g(clsContentAs, gVarL1);
                        } else {
                            if (!d0(cls3, clsContentAs)) {
                                throw new p303od.i(null, String.format("Cannot refine serialization content type %s into %s; types not related", gVarL1, clsContentAs.getName()));
                            }
                            gVarK1 = gVarL1.K1();
                        }
                    } catch (IllegalArgumentException e12) {
                        throw new p303od.i(null, String.format("Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s", gVar, clsContentAs.getName(), abstractC4927f.getName(), e12.getMessage()), e12);
                    }
                }
                return gVar.B1(gVarK1);
            }
        }
        return gVar;
    }

    @Override // p303od.a
    public final F<?> b(C6303a c6303a, F<?> f10) {
        InterfaceC5011e interfaceC5011e = (InterfaceC5011e) c6303a.f76744k.a(InterfaceC5011e.class);
        if (interfaceC5011e == null) {
            return f10;
        }
        F.a aVar = (F.a) f10;
        aVar.getClass();
        InterfaceC5011e.b bVar = interfaceC5011e.getterVisibility();
        InterfaceC5011e.b bVar2 = InterfaceC5011e.b.DEFAULT;
        InterfaceC5011e.b bVar3 = aVar.f76729a;
        InterfaceC5011e.b bVar4 = bVar == bVar2 ? bVar3 : bVar;
        InterfaceC5011e.b bVarIsGetterVisibility = interfaceC5011e.isGetterVisibility();
        InterfaceC5011e.b bVar5 = aVar.f76730b;
        InterfaceC5011e.b bVar6 = bVarIsGetterVisibility == bVar2 ? bVar5 : bVarIsGetterVisibility;
        InterfaceC5011e.b bVar7 = interfaceC5011e.setterVisibility();
        InterfaceC5011e.b bVar8 = aVar.f76731c;
        if (bVar7 == bVar2) {
            bVar7 = bVar8;
        }
        InterfaceC5011e.b bVarCreatorVisibility = interfaceC5011e.creatorVisibility();
        InterfaceC5011e.b bVar9 = aVar.f76732d;
        if (bVarCreatorVisibility == bVar2) {
            bVarCreatorVisibility = bVar9;
        }
        InterfaceC5011e.b bVarFieldVisibility = interfaceC5011e.fieldVisibility();
        InterfaceC5011e.b bVar10 = aVar.f76733e;
        if (bVarFieldVisibility == bVar2) {
            bVarFieldVisibility = bVar10;
        }
        if (bVar4 == bVar3 && bVar6 == bVar5 && bVar7 == bVar8 && bVarCreatorVisibility == bVar9 && bVarFieldVisibility == bVar10) {
            return aVar;
        }
        return new F.a(bVar4, bVar6, bVar7, bVarCreatorVisibility, bVarFieldVisibility);
    }

    @Override // p303od.a
    public final h b0(h hVar, h hVar2) {
        Class<?>[] clsArrR1 = hVar.r1();
        Class<?> cls = clsArrR1.length <= 0 ? null : clsArrR1[0];
        Class<?>[] clsArrR2 = hVar2.r1();
        Class<?> cls2 = clsArrR2.length <= 0 ? null : clsArrR2[0];
        if (cls.isPrimitive()) {
            if (cls2.isPrimitive()) {
            }
            return hVar;
        }
        if (!cls2.isPrimitive()) {
        }
        return hVar2;
        if (cls == String.class) {
            if (cls2 != String.class) {
                return hVar;
            }
        } else if (cls2 == String.class) {
            return hVar2;
        }
        return null;
    }

    @Override // p303od.a
    public final Object c(AbstractC4927f abstractC4927f) {
        Class<? extends l> clsContentUsing;
        e eVar = (e) abstractC4927f.P0(e.class);
        if (eVar == null || (clsContentUsing = eVar.contentUsing()) == l.a.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // p303od.a
    public final InterfaceC5013g.a d(p303od.u uVar, AbstractC4927f abstractC4927f) {
        p402td.a aVar;
        Boolean boolD;
        InterfaceC5013g interfaceC5013g = (InterfaceC5013g) abstractC4927f.P0(InterfaceC5013g.class);
        if (interfaceC5013g != null) {
            return interfaceC5013g.mode();
        }
        if (this.f76822b && uVar.g(n.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES) && (abstractC4927f instanceof C6305c) && (aVar = f76820e) != null && (boolD = aVar.d(abstractC4927f)) != null && boolD.booleanValue()) {
            return InterfaceC5013g.a.PROPERTIES;
        }
        return null;
    }

    @Override // p303od.a
    @Deprecated
    public final InterfaceC5013g.a e(AbstractC4927f abstractC4927f) {
        InterfaceC5013g interfaceC5013g = (InterfaceC5013g) abstractC4927f.P0(InterfaceC5013g.class);
        if (interfaceC5013g == null) {
            return null;
        }
        return interfaceC5013g.mode();
    }

    @Override // p303od.a
    public final String[] f(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        p164hd.s sVar;
        Annotation[] annotationArr = Bd.g.f1245a;
        HashMap map = null;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (sVar = (p164hd.s) field.getAnnotation(p164hd.s.class)) != null) {
                String strValue = sVar.value();
                if (!strValue.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(field.getName(), strValue);
                }
            }
        }
        if (map != null) {
            int length = enumArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = (String) map.get(enumArr[i10].name());
                if (str != null) {
                    strArr[i10] = str;
                }
            }
        }
        return strArr;
    }

    @Override // p303od.a
    public final Object g(AbstractC4927f abstractC4927f) {
        InterfaceC5014h interfaceC5014h = (InterfaceC5014h) abstractC4927f.P0(InterfaceC5014h.class);
        if (interfaceC5014h == null) {
            return null;
        }
        String strValue = interfaceC5014h.value();
        if (strValue.length() > 0) {
            return strValue;
        }
        return null;
    }

    @Override // p303od.a
    public final InterfaceC5015i.d h(AbstractC4927f abstractC4927f) {
        InterfaceC5015i interfaceC5015i = (InterfaceC5015i) abstractC4927f.P0(InterfaceC5015i.class);
        if (interfaceC5015i == null) {
            return null;
        }
        String strPattern = interfaceC5015i.pattern();
        InterfaceC5015i.c cVarShape = interfaceC5015i.shape();
        String strLocale = interfaceC5015i.locale();
        String strTimezone = interfaceC5015i.timezone();
        InterfaceC5015i.a[] aVarArrWith = interfaceC5015i.with();
        InterfaceC5015i.a[] aVarArrWithout = interfaceC5015i.without();
        int iOrdinal = 0;
        for (InterfaceC5015i.a aVar : aVarArrWith) {
            iOrdinal |= 1 << aVar.ordinal();
        }
        int iOrdinal2 = 0;
        for (InterfaceC5015i.a aVar2 : aVarArrWithout) {
            iOrdinal2 |= 1 << aVar2.ordinal();
        }
        InterfaceC5015i.b bVar = new InterfaceC5015i.b(iOrdinal, iOrdinal2);
        J jLenient = interfaceC5015i.lenient();
        jLenient.getClass();
        return new InterfaceC5015i.d(strPattern, cVarShape, strLocale, strTimezone, bVar, jLenient != J.DEFAULT ? jLenient == J.TRUE ? Boolean.TRUE : Boolean.FALSE : null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    @Override // p303od.a
    public final String i(g gVar) {
        p303od.r rVarA;
        p402td.a aVar;
        if (gVar instanceof k) {
            k kVar = (k) gVar;
            if (kVar.f76783d == null || (aVar = f76820e) == null || (rVarA = aVar.a(kVar)) == null) {
                rVarA = null;
            }
        } else {
            rVarA = null;
        }
        if (rVarA == null) {
            return null;
        }
        return rVarA.f67400a;
    }

    @Override // p303od.a
    public final InterfaceC5008b.a j(g gVar) {
        Boolean bool;
        String name;
        InterfaceC5008b interfaceC5008b = (InterfaceC5008b) gVar.P0(InterfaceC5008b.class);
        if (interfaceC5008b == null) {
            return null;
        }
        String strValue = interfaceC5008b.value();
        J jUseInput = interfaceC5008b.useInput();
        jUseInput.getClass();
        if (jUseInput == J.DEFAULT) {
            bool = null;
        } else {
            bool = jUseInput == J.TRUE ? Boolean.TRUE : Boolean.FALSE;
        }
        if ("".equals(strValue)) {
            strValue = null;
        }
        InterfaceC5008b.a aVar = (strValue == null && bool == null) ? InterfaceC5008b.a.f59194c : new InterfaceC5008b.a(bool, strValue);
        Object obj = aVar.f59195a;
        if (obj == null) {
            if (gVar instanceof h) {
                h hVar = (h) gVar;
                if (hVar.r1().length == 0) {
                    name = gVar.T0().getName();
                } else {
                    Class<?>[] clsArrR1 = hVar.r1();
                    name = (clsArrR1.length > 0 ? clsArrR1[0] : null).getName();
                }
            } else {
                name = gVar.T0().getName();
            }
            if (!name.equals(obj)) {
                return new InterfaceC5008b.a(aVar.f59196b, name);
            }
        }
        return aVar;
    }

    @Override // p303od.a
    @Deprecated
    public final Object k(g gVar) {
        InterfaceC5008b.a aVarJ = j(gVar);
        if (aVarJ == null) {
            return null;
        }
        return aVarJ.f59195a;
    }

    @Override // p303od.a
    public final Object l(AbstractC4927f abstractC4927f) {
        Class<? extends l> clsKeyUsing;
        e eVar = (e) abstractC4927f.P0(e.class);
        if (eVar == null || (clsKeyUsing = eVar.keyUsing()) == l.a.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // p303od.a
    public final Boolean m(g gVar) {
        r rVar = (r) gVar.P0(r.class);
        if (rVar == null) {
            return null;
        }
        J jValue = rVar.value();
        jValue.getClass();
        if (jValue == J.DEFAULT) {
            return null;
        }
        return jValue == J.TRUE ? Boolean.TRUE : Boolean.FALSE;
    }

    @Override // p303od.a
    public final p303od.r n(g gVar) {
        boolean z10;
        x xVar = (x) gVar.P0(x.class);
        if (xVar != null) {
            String strValue = xVar.value();
            if (!strValue.isEmpty()) {
                return p303od.r.a(strValue);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        p164hd.s sVar = (p164hd.s) gVar.P0(p164hd.s.class);
        if (sVar != null) {
            return p303od.r.a(sVar.value());
        }
        if (z10 || gVar.m1(f76819d)) {
            return p303od.r.f67398d;
        }
        return null;
    }

    @Override // p303od.a
    public final p303od.r o(g gVar) {
        boolean z10;
        InterfaceC5016j interfaceC5016j = (InterfaceC5016j) gVar.P0(InterfaceC5016j.class);
        if (interfaceC5016j != null) {
            String strValue = interfaceC5016j.value();
            if (!strValue.isEmpty()) {
                return p303od.r.a(strValue);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        p164hd.s sVar = (p164hd.s) gVar.P0(p164hd.s.class);
        if (sVar != null) {
            return p303od.r.a(sVar.value());
        }
        if (z10 || gVar.m1(f76818c)) {
            return p303od.r.f67398d;
        }
        return null;
    }

    @Override // p303od.a
    public final Object p(C6303a c6303a) {
        d dVar = (d) c6303a.f76744k.a(d.class);
        if (dVar == null) {
            return null;
        }
        return dVar.value();
    }

    @Override // p303od.a
    public final Object q(g gVar) {
        Class<? extends l> clsNullsUsing;
        e eVar = (e) gVar.P0(e.class);
        if (eVar == null || (clsNullsUsing = eVar.nullsUsing()) == l.a.class) {
            return null;
        }
        return clsNullsUsing;
    }

    @Override // p303od.a
    public final v r(AbstractC4927f abstractC4927f) {
        InterfaceC5017k interfaceC5017k = (InterfaceC5017k) abstractC4927f.P0(InterfaceC5017k.class);
        if (interfaceC5017k == null || interfaceC5017k.generator() == H.class) {
            return null;
        }
        return new v(p303od.r.a(interfaceC5017k.property()), interfaceC5017k.scope(), interfaceC5017k.generator(), false, interfaceC5017k.resolver());
    }

    public Object readResolve() {
        if (this.f76821a == null) {
            this.f76821a = new j<>(48, 48);
        }
        return this;
    }

    @Override // p303od.a
    public final v s(AbstractC4927f abstractC4927f, v vVar) {
        InterfaceC5018l interfaceC5018l = (InterfaceC5018l) abstractC4927f.P0(InterfaceC5018l.class);
        if (interfaceC5018l == null) {
            return vVar;
        }
        if (vVar == null) {
            vVar = v.f76828f;
        }
        boolean zAlwaysAsId = interfaceC5018l.alwaysAsId();
        if (vVar.f76833e == zAlwaysAsId) {
            return vVar;
        }
        return new v(vVar.f76829a, vVar.f76832d, vVar.f76830b, zAlwaysAsId, vVar.f76831c);
    }

    @Override // p303od.a
    public final hd.s.a t(AbstractC4927f abstractC4927f) {
        p164hd.s sVar = (p164hd.s) abstractC4927f.P0(p164hd.s.class);
        if (sVar != null) {
            return sVar.access();
        }
        return null;
    }

    @Override // p303od.a
    public final p440vd.c<?> u(f<?> fVar, g gVar, g gVar2) {
        if (gVar2.l1() != null) {
            return c0(fVar, gVar, gVar2);
        }
        throw new IllegalArgumentException("Must call method with a container or reference type (got " + gVar2 + ")");
    }

    @Override // p303od.a
    public final String v(g gVar) {
        p164hd.s sVar = (p164hd.s) gVar.P0(p164hd.s.class);
        if (sVar != null) {
            String strDefaultValue = sVar.defaultValue();
            if (!strDefaultValue.isEmpty()) {
                return strDefaultValue;
            }
        }
        return null;
    }

    @Override // p303od.a
    public final String w(g gVar) {
        t tVar = (t) gVar.P0(t.class);
        if (tVar == null) {
            return null;
        }
        return tVar.value();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Set] */
    @Override // p303od.a
    public final hd.n.a x(AbstractC4927f abstractC4927f) {
        ?? hashSet;
        p164hd.n nVar = (p164hd.n) abstractC4927f.P0(p164hd.n.class);
        if (nVar == null) {
            return hd.n.a.f59210f;
        }
        hd.n.a aVar = hd.n.a.f59210f;
        String[] strArrValue = nVar.value();
        if (strArrValue == null || strArrValue.length == 0) {
            hashSet = Collections.EMPTY_SET;
        } else {
            hashSet = new HashSet(strArrValue.length);
            for (String str : strArrValue) {
                hashSet.add(str);
            }
        }
        ?? r10 = hashSet;
        boolean zIgnoreUnknown = nVar.ignoreUnknown();
        boolean zAllowGetters = nVar.allowGetters();
        boolean zAllowSetters = nVar.allowSetters();
        return hd.n.a.a(r10, zIgnoreUnknown, zAllowGetters, zAllowSetters, false) ? hd.n.a.f59210f : new hd.n.a(r10, zIgnoreUnknown, zAllowGetters, zAllowSetters, false);
    }

    @Override // p303od.a
    public final p.b y(AbstractC4927f abstractC4927f) {
        p.b bVar;
        e eVar;
        p pVar = (p) abstractC4927f.P0(p.class);
        if (pVar == null) {
            bVar = p.b.f59216e;
        } else {
            p.b bVar2 = p.b.f59216e;
            p.a aVarValue = pVar.value();
            p.a aVarContent = pVar.content();
            p.a aVar = p.a.USE_DEFAULTS;
            if (aVarValue == aVar && aVarContent == aVar) {
                bVar = bVar2;
            } else {
                Class<?> clsValueFilter = pVar.valueFilter();
                if (clsValueFilter == Void.class) {
                    clsValueFilter = null;
                }
                Class<?> clsContentFilter = pVar.contentFilter();
                bVar = new p.b(aVarValue, aVarContent, clsValueFilter, clsContentFilter != Void.class ? clsContentFilter : null);
            }
        }
        if (bVar.f59217a != p.a.USE_DEFAULTS || (eVar = (e) abstractC4927f.P0(e.class)) == null) {
            return bVar;
        }
        int i10 = a.f76823a[eVar.include().ordinal()];
        if (i10 == 1) {
            return bVar.b(p.a.ALWAYS);
        }
        if (i10 == 2) {
            return bVar.b(p.a.NON_NULL);
        }
        if (i10 != 3) {
            return i10 != 4 ? bVar : bVar.b(p.a.NON_EMPTY);
        }
        return bVar.b(p.a.NON_DEFAULT);
    }

    @Override // p303od.a
    public final Integer z(g gVar) {
        int iIndex;
        p164hd.s sVar = (p164hd.s) gVar.P0(p164hd.s.class);
        if (sVar == null || (iIndex = sVar.index()) == -1) {
            return null;
        }
        return Integer.valueOf(iIndex);
    }
}
