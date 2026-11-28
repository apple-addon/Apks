package p903uj;

import ai.C8537n;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p067D1.C0767v;
import p085Dj.C0907d;
import p085Dj.C0908e;
import p106Ei.InterfaceC1143g0;
import p918vj.AbstractC23843g;
import p918vj.InterfaceC23838b;
import p960xj.C25190a;
import p960xj.EnumC25191b;
import p960xj.EnumC25206q;
import p960xj.InterfaceC25192c;
import p960xj.InterfaceC25194e;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25196g;
import p960xj.InterfaceC25198i;
import p960xj.InterfaceC25199j;
import p960xj.InterfaceC25200k;
import p960xj.InterfaceC25201l;
import p960xj.InterfaceC25205p;

/* JADX INFO: renamed from: uj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23573e {

    /* JADX INFO: renamed from: a */
    public static final C23573e f78800a = new C23573e();

    /* JADX INFO: renamed from: uj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78801a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f78802b;

        static {
            int[] iArr = new int[EnumC25206q.values().length];
            try {
                iArr[EnumC25206q.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25206q.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25206q.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78801a = iArr;
            int[] iArr2 = new int[C23562X.a.values().length];
            try {
                iArr2[C23562X.a.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[C23562X.a.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C23562X.a.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f78802b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m29913a(InterfaceC23838b interfaceC23838b, InterfaceC25196g interfaceC25196g) {
        AbstractC23594o0 abstractC23594o0Mo24984G;
        return interfaceC23838b.mo25024k(interfaceC25196g) || ((interfaceC25196g instanceof InterfaceC25192c) && (abstractC23594o0Mo24984G = interfaceC23838b.mo24984G(interfaceC23838b.mo25039t(interfaceC23838b.mo25021i0((InterfaceC25192c) interfaceC25196g)))) != null && interfaceC23838b.mo25024k(interfaceC23838b.mo24998U(abstractC23594o0Mo24984G)));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m29914b(InterfaceC23838b interfaceC23838b, C23562X c23562x, InterfaceC25196g interfaceC25196g, InterfaceC25196g interfaceC25196g2, boolean z10) {
        Collection<InterfaceC25195f> collectionMo25020i = interfaceC23838b.mo25020i(interfaceC25196g);
        if ((collectionMo25020i instanceof Collection) && collectionMo25020i.isEmpty()) {
            return false;
        }
        for (InterfaceC25195f interfaceC25195f : collectionMo25020i) {
            if (C19981l.m26521c(interfaceC23838b.mo25035p0(interfaceC25195f), interfaceC23838b.mo25045z(interfaceC25196g2))) {
                return true;
            }
            if (z10 && m29921i(f78800a, c23562x, interfaceC25196g2, interfaceC25195f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static List m29915c(C23562X c23562x, InterfaceC25196g interfaceC25196g, InterfaceC25200k interfaceC25200k) {
        C23562X.b bVarMo25016g;
        InterfaceC23838b interfaceC23838b = c23562x.f78779c;
        interfaceC23838b.mo24980C(interfaceC25196g, interfaceC25200k);
        boolean zMo24986I = interfaceC23838b.mo24986I(interfaceC25200k);
        C10085x c10085x = C10085x.f36819a;
        if (zMo24986I || !interfaceC23838b.mo24990M(interfaceC25196g)) {
            if (!interfaceC23838b.mo25012e(interfaceC25200k)) {
                C0907d c0907d = new C0907d();
                c23562x.m29900b();
                ArrayDeque<InterfaceC25196g> arrayDeque = c23562x.f78783g;
                C19981l.m26522d(arrayDeque);
                C0908e c0908e = c23562x.f78784h;
                C19981l.m26522d(c0908e);
                arrayDeque.push(interfaceC25196g);
                while (!arrayDeque.isEmpty()) {
                    InterfaceC25196g interfaceC25196gPop = arrayDeque.pop();
                    C19981l.m26522d(interfaceC25196gPop);
                    if (c0908e.add(interfaceC25196gPop)) {
                        InterfaceC25196g interfaceC25196gMo24992O = interfaceC23838b.mo24992O(interfaceC25196gPop, EnumC25191b.FOR_SUBTYPING);
                        if (interfaceC25196gMo24992O == null) {
                            interfaceC25196gMo24992O = interfaceC25196gPop;
                        }
                        if (interfaceC23838b.mo25003Z(interfaceC23838b.mo25045z(interfaceC25196gMo24992O), interfaceC25200k)) {
                            c0907d.add(interfaceC25196gMo24992O);
                            bVarMo25016g = C23562X.b.c.f78786a;
                        } else {
                            bVarMo25016g = interfaceC23838b.mo24979B(interfaceC25196gMo24992O) == 0 ? C23562X.b.C26273b.f78785a : interfaceC23838b.mo25016g(interfaceC25196gMo24992O);
                        }
                        if (C19981l.m26521c(bVarMo25016g, C23562X.b.c.f78786a)) {
                            bVarMo25016g = null;
                        }
                        if (bVarMo25016g != null) {
                            Iterator<InterfaceC25195f> it = interfaceC23838b.mo25030n(interfaceC23838b.mo25045z(interfaceC25196gPop)).iterator();
                            while (it.hasNext()) {
                                arrayDeque.add(bVarMo25016g.mo29902a(c23562x, it.next()));
                            }
                        }
                    }
                }
                c23562x.m29899a();
                return c0907d;
            }
            if (interfaceC23838b.mo25003Z(interfaceC23838b.mo25045z(interfaceC25196g), interfaceC25200k)) {
                AbstractC23547H abstractC23547HMo24992O = interfaceC23838b.mo24992O(interfaceC25196g, EnumC25191b.FOR_SUBTYPING);
                if (abstractC23547HMo24992O != null) {
                    interfaceC25196g = abstractC23547HMo24992O;
                }
                return C0354c.m568l(interfaceC25196g);
            }
        }
        return c10085x;
    }

    /* JADX INFO: renamed from: d */
    public static List m29916d(C23562X c23562x, InterfaceC25196g interfaceC25196g, InterfaceC25200k interfaceC25200k) {
        List listM29915c = m29915c(c23562x, interfaceC25196g, interfaceC25200k);
        if (listM29915c.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM29915c) {
                InterfaceC23838b interfaceC23838b = c23562x.f78779c;
                InterfaceC25198i interfaceC25198iMo24987J = interfaceC23838b.mo24987J((InterfaceC25196g) obj);
                int iMo25010d = interfaceC23838b.mo25010d(interfaceC25198iMo24987J);
                int i10 = 0;
                while (true) {
                    if (i10 >= iMo25010d) {
                        arrayList.add(obj);
                        break;
                    }
                    AbstractC23594o0 abstractC23594o0Mo24984G = interfaceC23838b.mo24984G(interfaceC23838b.mo25036q(interfaceC25198iMo24987J, i10));
                    if ((abstractC23594o0Mo24984G != null ? interfaceC23838b.mo25031n0(abstractC23594o0Mo24984G) : null) != null) {
                        break;
                    }
                    i10++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return listM29915c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m29917e(C23562X c23562x, InterfaceC25195f a10, InterfaceC25195f b10) {
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        if (a10 == b10) {
            return true;
        }
        C23573e c23573e = f78800a;
        InterfaceC23838b interfaceC23838b = c23562x.f78779c;
        if (m29919g(interfaceC23838b, a10) && m29919g(interfaceC23838b, b10)) {
            AbstractC23843g abstractC23843g = c23562x.f78781e;
            InterfaceC25195f interfaceC25195fM29901c = c23562x.m29901c(abstractC23843g.mo29925c(a10));
            InterfaceC25195f interfaceC25195fM29901c2 = c23562x.m29901c(abstractC23843g.mo29925c(b10));
            AbstractC23547H abstractC23547HMo25038s = interfaceC23838b.mo25038s(interfaceC25195fM29901c);
            if (!interfaceC23838b.mo25003Z(interfaceC23838b.mo25035p0(interfaceC25195fM29901c), interfaceC23838b.mo25035p0(interfaceC25195fM29901c2))) {
                return false;
            }
            if (interfaceC23838b.mo24979B(abstractC23547HMo25038s) == 0) {
                return interfaceC23838b.mo24985H(interfaceC25195fM29901c) || interfaceC23838b.mo24985H(interfaceC25195fM29901c2) || interfaceC23838b.mo25017g0(abstractC23547HMo25038s) == interfaceC23838b.mo25017g0(interfaceC23838b.mo25038s(interfaceC25195fM29901c2));
            }
        }
        return m29921i(c23573e, c23562x, a10, b10) && m29921i(c23573e, c23562x, b10, a10);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC25201l m29918f(InterfaceC23838b interfaceC23838b, InterfaceC25195f interfaceC25195f, InterfaceC25196g interfaceC25196g) {
        AbstractC23594o0 abstractC23594o0Mo24984G;
        int iMo24979B = interfaceC23838b.mo24979B(interfaceC25195f);
        int i10 = 0;
        while (true) {
            if (i10 >= iMo24979B) {
                return null;
            }
            InterfaceC25199j interfaceC25199jMo24995R = interfaceC23838b.mo24995R(interfaceC25195f, i10);
            InterfaceC25199j interfaceC25199j = interfaceC23838b.mo25034p(interfaceC25199jMo24995R) ? null : interfaceC25199jMo24995R;
            if (interfaceC25199j != null && (abstractC23594o0Mo24984G = interfaceC23838b.mo24984G(interfaceC25199j)) != null) {
                boolean z10 = interfaceC23838b.mo25013e0(interfaceC23838b.mo25038s(abstractC23594o0Mo24984G)) && interfaceC23838b.mo25013e0(interfaceC23838b.mo25038s(interfaceC25196g));
                if (abstractC23594o0Mo24984G.equals(interfaceC25196g) || (z10 && C19981l.m26521c(interfaceC23838b.mo25035p0(abstractC23594o0Mo24984G), interfaceC23838b.mo25035p0(interfaceC25196g)))) {
                    return interfaceC23838b.mo25011d0(interfaceC23838b.mo25035p0(interfaceC25195f), i10);
                }
                InterfaceC25201l interfaceC25201lM29918f = m29918f(interfaceC23838b, abstractC23594o0Mo24984G, interfaceC25196g);
                if (interfaceC25201lM29918f != null) {
                    return interfaceC25201lM29918f;
                }
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m29919g(InterfaceC23838b interfaceC23838b, InterfaceC25195f interfaceC25195f) {
        return (!interfaceC23838b.mo25018h(interfaceC23838b.mo25035p0(interfaceC25195f)) || interfaceC23838b.mo24996S(interfaceC25195f) || interfaceC23838b.mo24994Q(interfaceC25195f) || interfaceC23838b.mo25037r(interfaceC25195f) || interfaceC23838b.mo25004a(interfaceC25195f)) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m29920h(C23562X c23562x, InterfaceC25198i capturedSubArguments, InterfaceC25196g interfaceC25196g) {
        boolean zM29917e;
        C19981l.m26525g(capturedSubArguments, "capturedSubArguments");
        InterfaceC23838b interfaceC23838b = c23562x.f78779c;
        InterfaceC23563Y interfaceC23563YMo25045z = interfaceC23838b.mo25045z(interfaceC25196g);
        int iMo25010d = interfaceC23838b.mo25010d(capturedSubArguments);
        int iMo25019h0 = interfaceC23838b.mo25019h0(interfaceC23563YMo25045z);
        if (iMo25010d == iMo25019h0 && iMo25010d == interfaceC23838b.mo24979B(interfaceC25196g)) {
            for (int i10 = 0; i10 < iMo25019h0; i10++) {
                InterfaceC25199j interfaceC25199jMo24995R = interfaceC23838b.mo24995R(interfaceC25196g, i10);
                AbstractC23594o0 abstractC23594o0Mo24984G = interfaceC23838b.mo24984G(interfaceC25199jMo24995R);
                if (abstractC23594o0Mo24984G != null) {
                    InterfaceC25199j interfaceC25199jMo25036q = interfaceC23838b.mo25036q(capturedSubArguments, i10);
                    interfaceC23838b.mo24981D(interfaceC25199jMo25036q);
                    EnumC25206q enumC25206q = EnumC25206q.INV;
                    AbstractC23594o0 abstractC23594o0Mo24984G2 = interfaceC23838b.mo24984G(interfaceC25199jMo25036q);
                    C19981l.m26522d(abstractC23594o0Mo24984G2);
                    EnumC25206q declared = interfaceC23838b.mo25027l0(interfaceC23838b.mo25011d0(interfaceC23563YMo25045z, i10));
                    EnumC25206q useSite = interfaceC23838b.mo24981D(interfaceC25199jMo24995R);
                    C19981l.m26525g(declared, "declared");
                    C19981l.m26525g(useSite, "useSite");
                    if (declared == enumC25206q) {
                        declared = useSite;
                    } else if (useSite != enumC25206q && declared != useSite) {
                        declared = null;
                    }
                    if (declared == null) {
                        return c23562x.f78777a;
                    }
                    C23573e c23573e = f78800a;
                    if (declared != enumC25206q || (!m29922j(interfaceC23838b, abstractC23594o0Mo24984G2, abstractC23594o0Mo24984G, interfaceC23563YMo25045z) && !m29922j(interfaceC23838b, abstractC23594o0Mo24984G, abstractC23594o0Mo24984G2, interfaceC23563YMo25045z))) {
                        int i11 = c23562x.f78782f;
                        if (i11 > 100) {
                            throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + abstractC23594o0Mo24984G2).toString());
                        }
                        c23562x.f78782f = i11 + 1;
                        int i12 = a.f78801a[declared.ordinal()];
                        if (i12 == 1) {
                            zM29917e = m29917e(c23562x, abstractC23594o0Mo24984G2, abstractC23594o0Mo24984G);
                        } else if (i12 == 2) {
                            zM29917e = m29921i(c23573e, c23562x, abstractC23594o0Mo24984G2, abstractC23594o0Mo24984G);
                        } else {
                            if (i12 != 3) {
                                throw new C8537n();
                            }
                            zM29917e = m29921i(c23573e, c23562x, abstractC23594o0Mo24984G, abstractC23594o0Mo24984G2);
                        }
                        c23562x.f78782f--;
                        if (!zM29917e) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0284  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:370:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:? A[LOOP:12: B:69:0x010e->B:372:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:? A[LOOP:13: B:85:0x014d->B:375:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0114  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:84:0x0149  */
    /* JADX WARN: Code duplicated, block: B:87:0x0153  */
    /* JADX WARN: Code duplicated, block: B:90:0x015e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0164  */
    /* JADX WARN: Code duplicated, block: B:95:0x0171  */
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
    /* JADX INFO: renamed from: i */
    public static boolean m29921i(C23573e c23573e, C23562X c23562x, InterfaceC25195f subType, InterfaceC25195f superType) {
        Boolean boolValueOf;
        Boolean bool;
        List listM29915c;
        C23562X.b bVar;
        boolean z10;
        boolean z11;
        AbstractC23594o0 abstractC23594o0Mo24984G;
        InterfaceC23563Y interfaceC23563YMo25045z;
        InterfaceC23563Y interfaceC23563YMo25045z2;
        InterfaceC25201l interfaceC25201lM29918f;
        Collection<InterfaceC25195f> collectionMo25030n;
        Iterator<T> it;
        Collection<InterfaceC25195f> collectionMo25030n2;
        Iterator<T> it2;
        boolean z12;
        boolean z13 = true;
        c23573e.getClass();
        C19981l.m26525g(subType, "subType");
        C19981l.m26525g(superType, "superType");
        if (subType != superType) {
            c23562x.getClass();
            boolean z14 = false;
            AbstractC23843g abstractC23843g = c23562x.f78781e;
            InterfaceC25195f interfaceC25195fM29901c = c23562x.m29901c(abstractC23843g.mo29925c(subType));
            InterfaceC25195f interfaceC25195fM29901c2 = c23562x.m29901c(abstractC23843g.mo29925c(superType));
            InterfaceC23838b interfaceC23838b = c23562x.f78779c;
            AbstractC23547H abstractC23547HMo25038s = interfaceC23838b.mo25038s(interfaceC25195fM29901c);
            AbstractC23547H abstractC23547HMo24998U = interfaceC23838b.mo24998U(interfaceC25195fM29901c2);
            boolean zMo25023j0 = interfaceC23838b.mo25023j0(abstractC23547HMo25038s);
            C23573e c23573e2 = f78800a;
            if (!zMo25023j0 && !interfaceC23838b.mo25023j0(abstractC23547HMo24998U)) {
                boolean zMo24993P = interfaceC23838b.mo24993P(abstractC23547HMo25038s);
                boolean z15 = c23562x.f78778b;
                if (zMo24993P && interfaceC23838b.mo24993P(abstractC23547HMo24998U)) {
                    boolValueOf = Boolean.valueOf((interfaceC23838b.mo25045z(abstractC23547HMo25038s) == interfaceC23838b.mo25045z(abstractC23547HMo24998U) && ((interfaceC23838b.mo25005a0(abstractC23547HMo25038s) || !interfaceC23838b.mo25005a0(abstractC23547HMo24998U)) && (!interfaceC23838b.mo25017g0(abstractC23547HMo25038s) || interfaceC23838b.mo25017g0(abstractC23547HMo24998U)))) || z15);
                } else if (interfaceC23838b.mo25009c0(abstractC23547HMo25038s) || interfaceC23838b.mo25009c0(abstractC23547HMo24998U)) {
                    boolValueOf = Boolean.valueOf(z15);
                } else {
                    InterfaceC25192c interfaceC25192cMo25014f = interfaceC23838b.mo25014f(abstractC23547HMo24998U);
                    InterfaceC25195f interfaceC25195fMo25002Y = interfaceC25192cMo25014f != null ? interfaceC23838b.mo25002Y(interfaceC25192cMo25014f) : null;
                    if (interfaceC25192cMo25014f == null || interfaceC25195fMo25002Y == null) {
                        interfaceC23563YMo25045z = interfaceC23838b.mo25045z(abstractC23547HMo24998U);
                        if (interfaceC23838b.mo24991N(interfaceC23563YMo25045z)) {
                            interfaceC23838b.mo25017g0(abstractC23547HMo24998U);
                            collectionMo25030n2 = interfaceC23838b.mo25030n(interfaceC23563YMo25045z);
                            if (!(collectionMo25030n2 instanceof Collection) && collectionMo25030n2.isEmpty()) {
                                z12 = true;
                                break;
                            }
                            it2 = collectionMo25030n2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z12 = true;
                                    break;
                                }
                                if (!m29921i(c23573e2, c23562x, abstractC23547HMo25038s, (InterfaceC25195f) it2.next())) {
                                    z12 = false;
                                    break;
                                }
                            }
                            boolValueOf = Boolean.valueOf(z12);
                        } else {
                            interfaceC23563YMo25045z2 = interfaceC23838b.mo25045z(abstractC23547HMo25038s);
                            if (abstractC23547HMo25038s instanceof InterfaceC25192c) {
                                interfaceC25201lM29918f = m29918f(interfaceC23838b, abstractC23547HMo24998U, abstractC23547HMo25038s);
                                if (interfaceC25201lM29918f == null && interfaceC23838b.mo25029m0(interfaceC25201lM29918f, interfaceC23838b.mo25045z(abstractC23547HMo24998U))) {
                                    boolValueOf = Boolean.TRUE;
                                } else {
                                    boolValueOf = null;
                                }
                            } else {
                                if (interfaceC23838b.mo24991N(interfaceC23563YMo25045z2)) {
                                    collectionMo25030n = interfaceC23838b.mo25030n(interfaceC23563YMo25045z2);
                                    if ((collectionMo25030n instanceof Collection) || !collectionMo25030n.isEmpty()) {
                                        it = collectionMo25030n.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                interfaceC25201lM29918f = m29918f(interfaceC23838b, abstractC23547HMo24998U, abstractC23547HMo25038s);
                                                if (interfaceC25201lM29918f == null) {
                                                }
                                            } else if (!(((InterfaceC25195f) it.next()) instanceof InterfaceC25192c)) {
                                            }
                                        }
                                    } else {
                                        interfaceC25201lM29918f = m29918f(interfaceC23838b, abstractC23547HMo24998U, abstractC23547HMo25038s);
                                        if (interfaceC25201lM29918f == null) {
                                        }
                                    }
                                }
                                boolValueOf = null;
                            }
                        }
                    } else {
                        if (interfaceC23838b.mo25017g0(abstractC23547HMo24998U)) {
                            interfaceC25195fMo25002Y = interfaceC23838b.mo25044y(interfaceC25195fMo25002Y);
                        } else if (interfaceC23838b.mo25005a0(abstractC23547HMo24998U)) {
                            interfaceC25195fMo25002Y = interfaceC23838b.mo25025k0(interfaceC25195fMo25002Y);
                        }
                        int i10 = a.f78802b[C23562X.a.CHECK_SUBTYPE_AND_LOWER.ordinal()];
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new C8537n();
                                }
                            } else if (m29921i(c23573e2, c23562x, abstractC23547HMo25038s, interfaceC25195fMo25002Y)) {
                                boolValueOf = Boolean.TRUE;
                            }
                            interfaceC23563YMo25045z = interfaceC23838b.mo25045z(abstractC23547HMo24998U);
                            if (interfaceC23838b.mo24991N(interfaceC23563YMo25045z)) {
                                interfaceC23838b.mo25017g0(abstractC23547HMo24998U);
                                collectionMo25030n2 = interfaceC23838b.mo25030n(interfaceC23563YMo25045z);
                                if (!(collectionMo25030n2 instanceof Collection)) {
                                    it2 = collectionMo25030n2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z12 = true;
                                            break;
                                        }
                                        if (!m29921i(c23573e2, c23562x, abstractC23547HMo25038s, (InterfaceC25195f) it2.next())) {
                                            z12 = false;
                                            break;
                                        }
                                    }
                                } else {
                                    it2 = collectionMo25030n2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z12 = true;
                                            break;
                                        }
                                        if (!m29921i(c23573e2, c23562x, abstractC23547HMo25038s, (InterfaceC25195f) it2.next())) {
                                            z12 = false;
                                            break;
                                        }
                                    }
                                }
                                boolValueOf = Boolean.valueOf(z12);
                            } else {
                                interfaceC23563YMo25045z2 = interfaceC23838b.mo25045z(abstractC23547HMo25038s);
                                if (abstractC23547HMo25038s instanceof InterfaceC25192c) {
                                    interfaceC25201lM29918f = m29918f(interfaceC23838b, abstractC23547HMo24998U, abstractC23547HMo25038s);
                                    if (interfaceC25201lM29918f == null) {
                                        boolValueOf = null;
                                    } else {
                                        boolValueOf = null;
                                    }
                                } else {
                                    if (interfaceC23838b.mo24991N(interfaceC23563YMo25045z2)) {
                                        collectionMo25030n = interfaceC23838b.mo25030n(interfaceC23563YMo25045z2);
                                        if (collectionMo25030n instanceof Collection) {
                                            it = collectionMo25030n.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    interfaceC25201lM29918f = m29918f(interfaceC23838b, abstractC23547HMo24998U, abstractC23547HMo25038s);
                                                    if (interfaceC25201lM29918f == null) {
                                                    }
                                                } else if (!(((InterfaceC25195f) it.next()) instanceof InterfaceC25192c)) {
                                                }
                                            }
                                        } else {
                                            it = collectionMo25030n.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    interfaceC25201lM29918f = m29918f(interfaceC23838b, abstractC23547HMo24998U, abstractC23547HMo25038s);
                                                    if (interfaceC25201lM29918f == null) {
                                                    }
                                                } else if (!(((InterfaceC25195f) it.next()) instanceof InterfaceC25192c)) {
                                                }
                                            }
                                        }
                                    }
                                    boolValueOf = null;
                                }
                            }
                        } else {
                            boolValueOf = Boolean.valueOf(m29921i(c23573e2, c23562x, abstractC23547HMo25038s, interfaceC25195fMo25002Y));
                        }
                    }
                }
            } else if (c23562x.f78777a) {
                boolValueOf = Boolean.TRUE;
            } else if (!interfaceC23838b.mo25017g0(abstractC23547HMo25038s) || interfaceC23838b.mo25017g0(abstractC23547HMo24998U)) {
                AbstractC23547H a10 = interfaceC23838b.mo25028m(abstractC23547HMo25038s);
                AbstractC23547H b10 = interfaceC23838b.mo25028m(abstractC23547HMo24998U);
                C19981l.m26525g(a10, "a");
                C19981l.m26525g(b10, "b");
                boolValueOf = Boolean.valueOf(C0767v.m1401m(interfaceC23838b, a10, b10));
            } else {
                boolValueOf = Boolean.FALSE;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            InterfaceC25196g interfaceC25196gMo25038s = interfaceC23838b.mo25038s(interfaceC25195fM29901c);
            AbstractC23547H abstractC23547HMo24998U2 = interfaceC23838b.mo24998U(interfaceC25195fM29901c2);
            if (!interfaceC23838b.mo25017g0(abstractC23547HMo24998U2) && !interfaceC23838b.mo25005a0(interfaceC25196gMo25038s) && !interfaceC23838b.mo25037r(interfaceC25196gMo25038s) && ((!(interfaceC25196gMo25038s instanceof InterfaceC25192c) || !interfaceC23838b.mo25042w((InterfaceC25192c) interfaceC25196gMo25038s)) && !C23569c.m29908a(c23562x, interfaceC25196gMo25038s, C23562X.b.C26273b.f78785a))) {
                if (interfaceC23838b.mo25005a0(abstractC23547HMo24998U2) || C23569c.m29908a(c23562x, abstractC23547HMo24998U2, C23562X.b.d.f78787a) || interfaceC23838b.mo24990M(interfaceC25196gMo25038s)) {
                    return false;
                }
                InterfaceC23563Y end = interfaceC23838b.mo25045z(abstractC23547HMo24998U2);
                C19981l.m26525g(end, "end");
                if (!C23569c.m29909b(c23562x, interfaceC25196gMo25038s, end)) {
                    c23562x.m29900b();
                    ArrayDeque<InterfaceC25196g> arrayDeque = c23562x.f78783g;
                    C19981l.m26522d(arrayDeque);
                    C0908e c0908e = c23562x.f78784h;
                    C19981l.m26522d(c0908e);
                    arrayDeque.push(interfaceC25196gMo25038s);
                    loop0: while (true) {
                        if (arrayDeque.isEmpty()) {
                            c23562x.m29899a();
                            return false;
                        }
                        InterfaceC25196g interfaceC25196gPop = arrayDeque.pop();
                        C19981l.m26522d(interfaceC25196gPop);
                        if (c0908e.add(interfaceC25196gPop)) {
                            C23562X.b bVar2 = interfaceC23838b.mo25017g0(interfaceC25196gPop) ? C23562X.b.c.f78786a : C23562X.b.C26273b.f78785a;
                            if (C19981l.m26521c(bVar2, C23562X.b.c.f78786a)) {
                                bVar2 = null;
                            }
                            if (bVar2 == null) {
                                continue;
                            } else {
                                Iterator<InterfaceC25195f> it3 = interfaceC23838b.mo25030n(interfaceC23838b.mo25045z(interfaceC25196gPop)).iterator();
                                while (it3.hasNext()) {
                                    InterfaceC25196g interfaceC25196gMo29902a = bVar2.mo29902a(c23562x, it3.next());
                                    if (C23569c.m29909b(c23562x, interfaceC25196gMo29902a, end)) {
                                        c23562x.m29899a();
                                        break loop0;
                                    }
                                    arrayDeque.add(interfaceC25196gMo29902a);
                                }
                            }
                        }
                    }
                }
            }
            if (!interfaceC23838b.mo25024k(interfaceC25196gMo25038s) && !interfaceC23838b.mo25024k(abstractC23547HMo24998U2)) {
                bool = null;
            } else if (m29913a(interfaceC23838b, interfaceC25196gMo25038s) && m29913a(interfaceC23838b, abstractC23547HMo24998U2)) {
                bool = Boolean.TRUE;
            } else if (interfaceC23838b.mo25024k(interfaceC25196gMo25038s)) {
                if (m29914b(interfaceC23838b, c23562x, interfaceC25196gMo25038s, abstractC23547HMo24998U2, false)) {
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                }
            } else if (interfaceC23838b.mo25024k(abstractC23547HMo24998U2)) {
                InterfaceC23563Y interfaceC23563YMo25045z3 = interfaceC23838b.mo25045z(interfaceC25196gMo25038s);
                if (interfaceC23563YMo25045z3 instanceof InterfaceC25194e) {
                    Collection<InterfaceC25195f> collectionMo25030n3 = interfaceC23838b.mo25030n(interfaceC23563YMo25045z3);
                    if (!(collectionMo25030n3 instanceof Collection) || !collectionMo25030n3.isEmpty()) {
                        Iterator<T> it4 = collectionMo25030n3.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                AbstractC23547H abstractC23547HMo24982E = interfaceC23838b.mo24982E((InterfaceC25195f) it4.next());
                                if (abstractC23547HMo24982E == null || !interfaceC23838b.mo25024k(abstractC23547HMo24982E)) {
                                }
                            } else if (!m29914b(interfaceC23838b, c23562x, abstractC23547HMo24998U2, interfaceC25196gMo25038s, true)) {
                                bool = null;
                            }
                        }
                    } else if (!m29914b(interfaceC23838b, c23562x, abstractC23547HMo24998U2, interfaceC25196gMo25038s, true)) {
                        bool = null;
                    }
                } else if (!m29914b(interfaceC23838b, c23562x, abstractC23547HMo24998U2, interfaceC25196gMo25038s, true)) {
                    bool = null;
                }
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            InterfaceC23563Y superConstructor = interfaceC23838b.mo25045z(abstractC23547HMo24998U2);
            if ((!interfaceC23838b.mo25003Z(interfaceC23838b.mo25045z(interfaceC25196gMo25038s), superConstructor) || interfaceC23838b.mo25019h0(superConstructor) != 0) && !interfaceC23838b.mo24983F(interfaceC23838b.mo25045z(abstractC23547HMo24998U2))) {
                C19981l.m26525g(superConstructor, "superConstructor");
                if (interfaceC23838b.mo24990M(interfaceC25196gMo25038s)) {
                    listM29915c = m29916d(c23562x, interfaceC25196gMo25038s, superConstructor);
                } else if (interfaceC23838b.mo24986I(superConstructor) || interfaceC23838b.mo24978A(superConstructor)) {
                    C0907d<InterfaceC25196g> c0907d = new C0907d();
                    c23562x.m29900b();
                    ArrayDeque<InterfaceC25196g> arrayDeque2 = c23562x.f78783g;
                    C19981l.m26522d(arrayDeque2);
                    C0908e c0908e2 = c23562x.f78784h;
                    C19981l.m26522d(c0908e2);
                    arrayDeque2.push(interfaceC25196gMo25038s);
                    while (!arrayDeque2.isEmpty()) {
                        InterfaceC25196g interfaceC25196gPop2 = arrayDeque2.pop();
                        C19981l.m26522d(interfaceC25196gPop2);
                        if (c0908e2.add(interfaceC25196gPop2)) {
                            if (interfaceC23838b.mo24990M(interfaceC25196gPop2)) {
                                c0907d.add(interfaceC25196gPop2);
                                bVar = C23562X.b.c.f78786a;
                            } else {
                                bVar = C23562X.b.C26273b.f78785a;
                            }
                            if (C19981l.m26521c(bVar, C23562X.b.c.f78786a)) {
                                bVar = null;
                            }
                            if (bVar != null) {
                                Iterator<InterfaceC25195f> it5 = interfaceC23838b.mo25030n(interfaceC23838b.mo25045z(interfaceC25196gPop2)).iterator();
                                while (it5.hasNext()) {
                                    arrayDeque2.add(bVar.mo29902a(c23562x, it5.next()));
                                }
                            }
                        }
                    }
                    c23562x.m29899a();
                    ArrayList arrayList = new ArrayList();
                    for (InterfaceC25196g interfaceC25196g : c0907d) {
                        C19981l.m26522d(interfaceC25196g);
                        C10080s.m14400D(m29916d(c23562x, interfaceC25196g, superConstructor), arrayList);
                    }
                    listM29915c = arrayList;
                } else {
                    listM29915c = m29915c(c23562x, interfaceC25196gMo25038s, superConstructor);
                }
                listM29915c.size();
                List<InterfaceC25196g> list = listM29915c;
                int i11 = 10;
                ArrayList<InterfaceC25196g> arrayList2 = new ArrayList(C10077p.m14397A(list, 10));
                for (InterfaceC25196g interfaceC25196g2 : list) {
                    AbstractC23547H abstractC23547HMo24982E2 = interfaceC23838b.mo24982E(c23562x.m29901c(interfaceC25196g2));
                    if (abstractC23547HMo24982E2 != null) {
                        interfaceC25196g2 = abstractC23547HMo24982E2;
                    }
                    arrayList2.add(interfaceC25196g2);
                }
                int size = arrayList2.size();
                if (size == 0) {
                    InterfaceC23563Y interfaceC23563YMo25045z4 = interfaceC23838b.mo25045z(interfaceC25196gMo25038s);
                    if (interfaceC23838b.mo24986I(interfaceC23563YMo25045z4)) {
                        return interfaceC23838b.mo25022j(interfaceC23563YMo25045z4);
                    }
                    if (interfaceC23838b.mo25022j(interfaceC23838b.mo25045z(interfaceC25196gMo25038s))) {
                        return true;
                    }
                    c23562x.m29900b();
                    ArrayDeque<InterfaceC25196g> arrayDeque3 = c23562x.f78783g;
                    C19981l.m26522d(arrayDeque3);
                    C0908e c0908e3 = c23562x.f78784h;
                    C19981l.m26522d(c0908e3);
                    arrayDeque3.push(interfaceC25196gMo25038s);
                    while (!arrayDeque3.isEmpty()) {
                        InterfaceC25196g interfaceC25196gPop3 = arrayDeque3.pop();
                        C19981l.m26522d(interfaceC25196gPop3);
                        if (c0908e3.add(interfaceC25196gPop3)) {
                            C23562X.b bVar3 = interfaceC23838b.mo24990M(interfaceC25196gPop3) ? C23562X.b.c.f78786a : C23562X.b.C26273b.f78785a;
                            if (C19981l.m26521c(bVar3, C23562X.b.c.f78786a)) {
                                bVar3 = null;
                            }
                            if (bVar3 == null) {
                                continue;
                            } else {
                                Iterator<InterfaceC25195f> it6 = interfaceC23838b.mo25030n(interfaceC23838b.mo25045z(interfaceC25196gPop3)).iterator();
                                while (it6.hasNext()) {
                                    InterfaceC25196g interfaceC25196gMo29902a2 = bVar3.mo29902a(c23562x, it6.next());
                                    if (interfaceC23838b.mo25022j(interfaceC23838b.mo25045z(interfaceC25196gMo29902a2))) {
                                        c23562x.m29899a();
                                        return true;
                                    }
                                    arrayDeque3.add(interfaceC25196gMo29902a2);
                                }
                            }
                        }
                    }
                    c23562x.m29899a();
                    return false;
                }
                if (size == 1) {
                    return m29920h(c23562x, interfaceC23838b.mo24987J((InterfaceC25196g) C10083v.m14445a0(arrayList2)), abstractC23547HMo24998U2);
                }
                C25190a c25190a = new C25190a(interfaceC23838b.mo25019h0(superConstructor));
                int iMo25019h0 = interfaceC23838b.mo25019h0(superConstructor);
                int i12 = 0;
                boolean z16 = false;
                while (i12 < iMo25019h0) {
                    z16 = (z16 || interfaceC23838b.mo25027l0(interfaceC23838b.mo25011d0(superConstructor, i12)) != EnumC25206q.OUT) ? z13 : z14;
                    if (z16) {
                        z10 = z13;
                        z11 = z14;
                    } else {
                        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, i11));
                        for (InterfaceC25196g interfaceC25196g3 : arrayList2) {
                            boolean z17 = z13;
                            boolean z18 = z14;
                            InterfaceC25199j interfaceC25199jMo25007b0 = interfaceC23838b.mo25007b0(interfaceC25196g3, i12);
                            if (interfaceC25199jMo25007b0 != null) {
                                if (interfaceC23838b.mo24981D(interfaceC25199jMo25007b0) != EnumC25206q.INV) {
                                    interfaceC25199jMo25007b0 = null;
                                }
                                if (interfaceC25199jMo25007b0 != null && (abstractC23594o0Mo24984G = interfaceC23838b.mo24984G(interfaceC25199jMo25007b0)) != null) {
                                    arrayList3.add(abstractC23594o0Mo24984G);
                                    z14 = z18;
                                    z13 = z17;
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + interfaceC25196g3 + ", subType: " + interfaceC25196gMo25038s + ", superType: " + abstractC23547HMo24998U2).toString());
                        }
                        z10 = z13;
                        z11 = z14;
                        c25190a.add(interfaceC23838b.mo25032o(interfaceC23838b.mo25041v(arrayList3)));
                    }
                    i12++;
                    i11 = 10;
                    z14 = z11;
                    z13 = z10;
                }
                boolean z19 = z13;
                boolean z20 = z14;
                if (!z16 && m29920h(c23562x, c25190a, abstractC23547HMo24998U2)) {
                    return z19;
                }
                boolean zM29920h = z20;
                for (InterfaceC25196g interfaceC25196g4 : arrayList2) {
                    if (!zM29920h) {
                        zM29920h = m29920h(c23562x, interfaceC23838b.mo24987J(interfaceC25196g4), abstractC23547HMo24998U2);
                    }
                }
                Unit unit = Unit.f64582a;
                return zM29920h;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m29922j(InterfaceC23838b interfaceC23838b, InterfaceC25195f interfaceC25195f, InterfaceC25195f interfaceC25195f2, InterfaceC25200k interfaceC25200k) {
        InterfaceC1143g0 interfaceC1143g0Mo25000W;
        InterfaceC25195f interfaceC25195fMo24982E = interfaceC23838b.mo24982E(interfaceC25195f);
        if (!(interfaceC25195fMo24982E instanceof InterfaceC25192c)) {
            return false;
        }
        InterfaceC25192c interfaceC25192c = (InterfaceC25192c) interfaceC25195fMo24982E;
        if (interfaceC23838b.mo25015f0(interfaceC25192c) || !interfaceC23838b.mo25034p(interfaceC23838b.mo25039t(interfaceC23838b.mo25021i0(interfaceC25192c))) || interfaceC23838b.mo24999V(interfaceC25192c) != EnumC25191b.FOR_SUBTYPING) {
            return false;
        }
        InterfaceC23563Y interfaceC23563YMo25035p0 = interfaceC23838b.mo25035p0(interfaceC25195f2);
        InterfaceC25205p interfaceC25205p = interfaceC23563YMo25035p0 instanceof InterfaceC25205p ? (InterfaceC25205p) interfaceC23563YMo25035p0 : null;
        return (interfaceC25205p == null || (interfaceC1143g0Mo25000W = interfaceC23838b.mo25000W(interfaceC25205p)) == null || !interfaceC23838b.mo25029m0(interfaceC1143g0Mo25000W, interfaceC25200k)) ? false : true;
    }
}
