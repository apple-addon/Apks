package sj;

import dj.C18167f;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1160p;
import p106Ei.C1151k0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1152l;
import p127Fi.InterfaceC1441g;
import p168Hi.AbstractC2018j;
import p168Hi.C2016h;
import p476Wi.C7502p;
import p515Yi.C8012q;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p626ej.InterfaceC18328p;
import p649g1.C18623c;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.C23582i0;
import p903uj.C23586k0;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p938wj.C24721i;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import tj.C23360c;

/* JADX INFO: renamed from: sj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23232w extends AbstractC2018j implements InterfaceC23225p {

    /* JADX INFO: renamed from: H */
    public final C7502p f77525H;

    /* JADX INFO: renamed from: L */
    public AbstractC23547H f77526L;

    /* JADX INFO: renamed from: M */
    public AbstractC23547H f77527M;

    /* JADX INFO: renamed from: Q */
    public List<? extends InterfaceC1143g0> f77528Q;

    /* JADX INFO: renamed from: T */
    public AbstractC23547H f77529T;

    /* JADX INFO: renamed from: k */
    public final C8012q f77530k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC8552c f77531l;

    /* JADX INFO: renamed from: x */
    public final C8556g f77532x;

    /* JADX INFO: renamed from: y */
    public final C8557h f77533y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23232w(C23360c storageManager, InterfaceC1150k containingDeclaration, InterfaceC1441g interfaceC1441g, C18167f c18167f, AbstractC1160p visibility, C8012q proto, InterfaceC8552c nameResolver, C8556g typeTable, C8557h versionRequirementTable, C7502p c7502p) {
        super(storageManager, containingDeclaration, interfaceC1441g, c18167f, visibility);
        C19981l.m26525g(storageManager, "storageManager");
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C19981l.m26525g(visibility, "visibility");
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(typeTable, "typeTable");
        C19981l.m26525g(versionRequirementTable, "versionRequirementTable");
        this.f77530k = proto;
        this.f77531l = nameResolver;
        this.f77532x = typeTable;
        this.f77533y = versionRequirementTable;
        this.f77525H = c7502p;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: G */
    public final C8556g mo29506G() {
        return this.f77532x;
    }

    @Override // p106Ei.InterfaceC1141f0
    /* JADX INFO: renamed from: H */
    public final AbstractC23547H mo1874H() {
        AbstractC23547H abstractC23547H = this.f77527M;
        if (abstractC23547H != null) {
            return abstractC23547H;
        }
        C19981l.m26531m("expandedType");
        throw null;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: I */
    public final InterfaceC8552c mo29507I() {
        return this.f77531l;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: J */
    public final InterfaceC23224o mo29508J() {
        return this.f77525H;
    }

    @Override // p168Hi.AbstractC2018j
    /* JADX INFO: renamed from: M0 */
    public final List<InterfaceC1143g0> mo3339M0() {
        List list = this.f77528Q;
        if (list != null) {
            return list;
        }
        C19981l.m26531m("typeConstructorParameters");
        throw null;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m29533N0(List<? extends InterfaceC1143g0> list, AbstractC23547H underlyingType, AbstractC23547H expandedType) {
        InterfaceC20897l interfaceC20897lMo1870W;
        C19981l.m26525g(underlyingType, "underlyingType");
        C19981l.m26525g(expandedType, "expandedType");
        this.f6570g = list;
        this.f77526L = underlyingType;
        this.f77527M = expandedType;
        this.f77528Q = C1151k0.m1884g(this);
        InterfaceC1138e interfaceC1138eMo1875r = mo1875r();
        if (interfaceC1138eMo1875r == null || (interfaceC20897lMo1870W = interfaceC1138eMo1875r.mo1870W()) == null) {
            interfaceC20897lMo1870W = InterfaceC20897l.b.f67795b;
        }
        C2016h c2016h = new C2016h(this, 0);
        C24721i c24721i = C23590m0.f78821a;
        this.f77529T = C24724l.m30719f(this) ? C24724l.m30716c(EnumC24723k.UNABLE_TO_SUBSTITUTE_TYPE, toString()) : C23590m0.m29954l(mo1227i(), interfaceC20897lMo1870W, c2016h);
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1152l mo1847b(C23586k0 substitutor) {
        C19981l.m26525g(substitutor, "substitutor");
        if (substitutor.f78818a.mo25163e()) {
            return this;
        }
        InterfaceC1150k interfaceC1150kMo1223d = mo1223d();
        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
        InterfaceC1441g annotations = getAnnotations();
        C19981l.m26524f(annotations, "<get-annotations>(...)");
        C18167f name = getName();
        C19981l.m26524f(name, "getName(...)");
        C23232w c23232w = new C23232w(this.f6568e, interfaceC1150kMo1223d, annotations, name, this.f6569f, this.f77530k, this.f77531l, this.f77532x, this.f77533y, this.f77525H);
        List<InterfaceC1143g0> listMo1230n = mo1230n();
        AbstractC23547H abstractC23547HMo1876s0 = mo1876s0();
        EnumC23596p0 enumC23596p0 = EnumC23596p0.INVARIANT;
        c23232w.m29533N0(listMo1230n, C23582i0.m29927a(substitutor.m29940h(abstractC23547HMo1876s0, enumC23596p0)), C23582i0.m29927a(substitutor.m29940h(mo1874H(), enumC23596p0)));
        return c23232w;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: d0 */
    public final InterfaceC18328p mo29510d0() {
        return this.f77530k;
    }

    @Override // p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: m */
    public final AbstractC23547H mo1865m() {
        AbstractC23547H abstractC23547H = this.f77529T;
        if (abstractC23547H != null) {
            return abstractC23547H;
        }
        C19981l.m26531m("defaultTypeImpl");
        throw null;
    }

    @Override // p106Ei.InterfaceC1141f0
    /* JADX INFO: renamed from: r */
    public final InterfaceC1138e mo1875r() {
        if (C18623c.m24757l(mo1874H())) {
            return null;
        }
        InterfaceC1144h interfaceC1144hMo1235d = mo1874H().mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d instanceof InterfaceC1138e) {
            return (InterfaceC1138e) interfaceC1144hMo1235d;
        }
        return null;
    }

    @Override // p106Ei.InterfaceC1141f0
    /* JADX INFO: renamed from: s0 */
    public final AbstractC23547H mo1876s0() {
        AbstractC23547H abstractC23547H = this.f77526L;
        if (abstractC23547H != null) {
            return abstractC23547H;
        }
        C19981l.m26531m("underlyingType");
        throw null;
    }
}
