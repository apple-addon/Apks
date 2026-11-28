package p168Hi;

import ai.C8537n;
import bi.C10077p;
import com.apple.android.music.library3.C12941N0;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.AbstractC1153l0;
import p106Ei.AbstractC1164r;
import p106Ei.C1109E;
import p106Ei.C1169w;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1152l;
import p106Ei.InterfaceC1154m;
import p127Fi.InterfaceC1441g;
import p659gj.C18789h;
import p738kj.C19955d;
import p782nj.C20904s;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23578g0;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23579h;
import p903uj.C23583j;
import p903uj.C23586k0;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.AbstractC23843g;
import p960xj.InterfaceC25196g;
import tj.C23360c;

/* JADX INFO: renamed from: Hi.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1985I extends AbstractC1986J {

    /* JADX INFO: renamed from: a */
    public final AbstractC1986J f6450a;

    /* JADX INFO: renamed from: b */
    public final C23586k0 f6451b;

    /* JADX INFO: renamed from: c */
    public C23586k0 f6452c;

    /* JADX INFO: renamed from: d */
    public ArrayList f6453d;

    /* JADX INFO: renamed from: e */
    public ArrayList f6454e;

    /* JADX INFO: renamed from: f */
    public C23583j f6455f;

    public C1985I(AbstractC1986J abstractC1986J, C23586k0 c23586k0) {
        this.f6450a = abstractC1986J;
        this.f6451b = c23586k0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3286u(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: A */
    public final boolean mo1216A() {
        return this.f6450a.mo1216A();
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1891b(this, d10);
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: F */
    public final InterfaceC1136d mo1217F() {
        return this.f6450a.mo1217F();
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: G0 */
    public final boolean mo1218G0() {
        return this.f6450a.mo1218G0();
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: H0 */
    public final InterfaceC1127X mo1867H0() {
        throw new UnsupportedOperationException();
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: K */
    public final InterfaceC20897l mo1868K(AbstractC23578g0 abstractC23578g0) {
        return mo3287o(abstractC23578g0, C19955d.m26455i(C18789h.m24928d(this)));
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: S */
    public final InterfaceC20897l mo1869S() {
        InterfaceC20897l interfaceC20897lMo1869S = this.f6450a.mo1869S();
        if (interfaceC20897lMo1869S != null) {
            return interfaceC20897lMo1869S;
        }
        m3286u(28);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: T */
    public final AbstractC1153l0<AbstractC23547H> mo1219T() {
        AbstractC1153l0<AbstractC23547H> abstractC1153l0Mo1219T = this.f6450a.mo1219T();
        if (abstractC1153l0Mo1219T == null) {
            return null;
        }
        boolean z10 = abstractC1153l0Mo1219T instanceof C1169w;
        C23586k0 c23586k0 = this.f6451b;
        if (z10) {
            C1169w c1169w = (C1169w) abstractC1153l0Mo1219T;
            AbstractC23547H abstractC23547H = (AbstractC23547H) c1169w.f3484b;
            if (abstractC23547H != null && !c23586k0.f78818a.mo25163e()) {
                abstractC23547H = (AbstractC23547H) m3288y().m29941j(abstractC23547H, EnumC23596p0.INVARIANT);
            }
            return new C1169w(c1169w.f3483a, abstractC23547H);
        }
        if (!(abstractC1153l0Mo1219T instanceof C1109E)) {
            throw new C8537n();
        }
        ArrayList<Pair> arrayList = ((C1109E) abstractC1153l0Mo1219T).f3407a;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        for (Pair pair : arrayList) {
            C18167f c18167f = (C18167f) pair.component1();
            AbstractC23547H abstractC23547H2 = (AbstractC23547H) ((InterfaceC25196g) pair.component2());
            if (abstractC23547H2 != null && !c23586k0.f78818a.mo25163e()) {
                abstractC23547H2 = (AbstractC23547H) m3288y().m29941j(abstractC23547H2, EnumC23596p0.INVARIANT);
            }
            arrayList2.add(new Pair(c18167f, abstractC23547H2));
        }
        return new C1109E(arrayList2);
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: W */
    public final InterfaceC20897l mo1870W() {
        InterfaceC20897l interfaceC20897lMo1233t = mo1233t(C19955d.m26455i(C18789h.m24928d(this.f6450a)));
        if (interfaceC20897lMo1233t != null) {
            return interfaceC20897lMo1233t;
        }
        m3286u(12);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        return this.f6450a.mo1220X();
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: Y */
    public final List<InterfaceC1127X> mo1871Y() {
        List<InterfaceC1127X> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3286u(17);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: Z */
    public final boolean mo1221Z() {
        return this.f6450a.mo1221Z();
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1152l mo1847b(C23586k0 c23586k0) {
        if (c23586k0 != null) {
            return c23586k0.f78818a.mo25163e() ? this : new C1985I(this, C23586k0.m29937f(c23586k0.m29939g(), m3288y().m29939g()));
        }
        m3286u(23);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: c0 */
    public final boolean mo1222c0() {
        return this.f6450a.mo1222c0();
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        InterfaceC1150k interfaceC1150kMo1223d = this.f6450a.mo1223d();
        if (interfaceC1150kMo1223d != null) {
            return interfaceC1150kMo1223d;
        }
        m3286u(22);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC1136d> mo1224f() {
        Collection<InterfaceC1136d> collectionMo1224f = this.f6450a.mo1224f();
        ArrayList arrayList = new ArrayList(collectionMo1224f.size());
        for (InterfaceC1136d interfaceC1136d : collectionMo1224f) {
            arrayList.add(((InterfaceC1136d) interfaceC1136d.mo1969F0().mo1979i(interfaceC1136d.mo1846a()).mo1987q(interfaceC1136d.mo1231p()).mo1986p(interfaceC1136d.getVisibility()).mo1978h(interfaceC1136d.getKind()).mo1973c().build()).mo1847b(m3288y()));
        }
        return arrayList;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        InterfaceC1441g annotations = this.f6450a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        m3286u(19);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    public final EnumC1140f getKind() {
        EnumC1140f kind = this.f6450a.getKind();
        if (kind != null) {
            return kind;
        }
        m3286u(25);
        throw null;
    }

    @Override // p106Ei.InterfaceC1150k
    public final C18167f getName() {
        C18167f name = this.f6450a.getName();
        if (name != null) {
            return name;
        }
        m3286u(20);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A, p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        AbstractC1164r visibility = this.f6450a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        m3286u(27);
        throw null;
    }

    @Override // p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo1225h() {
        return InterfaceC1133b0.f3439a;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return this.f6450a.mo1226h0();
    }

    @Override // p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: i */
    public final InterfaceC23563Y mo1227i() {
        InterfaceC23563Y interfaceC23563YMo1227i = this.f6450a.mo1227i();
        if (this.f6451b.f78818a.mo25163e()) {
            if (interfaceC23563YMo1227i != null) {
                return interfaceC23563YMo1227i;
            }
            m3286u(0);
            throw null;
        }
        if (this.f6455f == null) {
            C23586k0 c23586k0M3288y = m3288y();
            Collection<AbstractC23607z> collectionMo3337b = interfaceC23563YMo1227i.mo3337b();
            ArrayList arrayList = new ArrayList(collectionMo3337b.size());
            Iterator<AbstractC23607z> it = collectionMo3337b.iterator();
            while (it.hasNext()) {
                arrayList.add(c23586k0M3288y.m29941j(it.next(), EnumC23596p0.INVARIANT));
            }
            this.f6455f = new C23583j(this, this.f6453d, arrayList, C23360c.f78045e);
        }
        C23583j c23583j = this.f6455f;
        if (c23583j != null) {
            return c23583j;
        }
        m3286u(1);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return this.f6450a.isExternal();
    }

    @Override // p106Ei.InterfaceC1138e
    public final boolean isInline() {
        return this.f6450a.isInline();
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: j0 */
    public final InterfaceC20897l mo1228j0() {
        InterfaceC20897l interfaceC20897lMo1228j0 = this.f6450a.mo1228j0();
        if (interfaceC20897lMo1228j0 != null) {
            return interfaceC20897lMo1228j0;
        }
        m3286u(15);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: k0 */
    public final InterfaceC1138e mo1229k0() {
        return this.f6450a.mo1229k0();
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: m */
    public final AbstractC23547H mo1865m() {
        C23561W c23561wM29897j;
        List<InterfaceC23572d0> listM29946d = C23590m0.m29946d(mo1227i().getParameters());
        InterfaceC1441g annotations = getAnnotations();
        if (annotations.isEmpty()) {
            C23561W.f78775b.getClass();
            c23561wM29897j = C23561W.f78776c;
        } else {
            C23561W.a aVar = C23561W.f78775b;
            List listM568l = C0354c.m568l(new C23579h(annotations));
            aVar.getClass();
            c23561wM29897j = C23561W.a.m29897j(listM568l);
        }
        return C23542C.m29871d(listM29946d, mo1870W(), c23561wM29897j, mo1227i(), false);
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: n */
    public final List<InterfaceC1143g0> mo1230n() {
        m3288y();
        ArrayList arrayList = this.f6454e;
        if (arrayList != null) {
            return arrayList;
        }
        m3286u(30);
        throw null;
    }

    @Override // p168Hi.AbstractC1986J
    /* JADX INFO: renamed from: o */
    public final InterfaceC20897l mo3287o(AbstractC23578g0 abstractC23578g0, AbstractC23843g abstractC23843g) {
        if (abstractC23843g == null) {
            m3286u(6);
            throw null;
        }
        InterfaceC20897l interfaceC20897lMo3287o = this.f6450a.mo3287o(abstractC23578g0, abstractC23843g);
        if (!this.f6451b.f78818a.mo25163e()) {
            return new C20904s(interfaceC20897lMo3287o, m3288y());
        }
        if (interfaceC20897lMo3287o != null) {
            return interfaceC20897lMo3287o;
        }
        m3286u(7);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106BMo1231p = this.f6450a.mo1231p();
        if (enumC1106BMo1231p != null) {
            return enumC1106BMo1231p;
        }
        m3286u(26);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: q */
    public final boolean mo1232q() {
        return this.f6450a.mo1232q();
    }

    @Override // p168Hi.AbstractC1986J
    /* JADX INFO: renamed from: t */
    public final InterfaceC20897l mo1233t(AbstractC23843g abstractC23843g) {
        if (abstractC23843g == null) {
            m3286u(13);
            throw null;
        }
        InterfaceC20897l interfaceC20897lMo1233t = this.f6450a.mo1233t(abstractC23843g);
        if (!this.f6451b.f78818a.mo25163e()) {
            return new C20904s(interfaceC20897lMo1233t, m3288y());
        }
        if (interfaceC20897lMo1233t != null) {
            return interfaceC20897lMo1233t;
        }
        m3286u(14);
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public final C23586k0 m3288y() {
        if (this.f6452c == null) {
            C23586k0 c23586k0 = this.f6451b;
            if (c23586k0.f78818a.mo25163e()) {
                this.f6452c = c23586k0;
            } else {
                List<InterfaceC1143g0> parameters = this.f6450a.mo1227i().getParameters();
                this.f6453d = new ArrayList(parameters.size());
                this.f6452c = C12941N0.m16661i(parameters, c23586k0.m29939g(), this, this.f6453d);
                ArrayList arrayList = this.f6453d;
                C19981l.m26525g(arrayList, "<this>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!((InterfaceC1143g0) obj).mo1864Q()) {
                        arrayList2.add(obj);
                    }
                }
                this.f6454e = arrayList2;
            }
        }
        return this.f6452c;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: z */
    public final Collection<InterfaceC1138e> mo1234z() {
        Collection<InterfaceC1138e> collectionMo1234z = this.f6450a.mo1234z();
        if (collectionMo1234z != null) {
            return collectionMo1234z;
        }
        m3286u(31);
        throw null;
    }

    @Override // p168Hi.AbstractC1986J, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1138e mo1846a() {
        InterfaceC1138e interfaceC1138eMo1846a = this.f6450a.mo1846a();
        if (interfaceC1138eMo1846a != null) {
            return interfaceC1138eMo1846a;
        }
        m3286u(21);
        throw null;
    }
}
