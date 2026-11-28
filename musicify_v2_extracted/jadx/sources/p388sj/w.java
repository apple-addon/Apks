package p388sj;

import Ei.AbstractC1083p;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1079l;
import Ei.g0;
import Ei.k0;
import Hi.AbstractC1211j;
import Hi.C1209h;
import Wi.p;
import Yi.q;
import java.util.List;
import kotlin.jvm.internal.l;
import p021aj.c;
import p021aj.g;
import p021aj.h;
import p087dj.f;
import p426uj.H;
import p426uj.i0;
import p426uj.m0;
import p426uj.p0;
import wj.i;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends AbstractC1211j implements p {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p f75790H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public H f75791L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public H f75792M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public List<? extends g0> f75793Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public H f75794T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f75795k;
    public final c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g f75796x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final h f75797y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(p408tj.c storageManager, InterfaceC1078k containingDeclaration, Fi.g gVar, f fVar, AbstractC1083p visibility, q proto, c nameResolver, g typeTable, h versionRequirementTable, p pVar) {
        super(storageManager, containingDeclaration, gVar, fVar, visibility);
        l.g(storageManager, "storageManager");
        l.g(containingDeclaration, "containingDeclaration");
        l.g(visibility, "visibility");
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        l.g(versionRequirementTable, "versionRequirementTable");
        this.f75795k = proto;
        this.l = nameResolver;
        this.f75796x = typeTable;
        this.f75797y = versionRequirementTable;
        this.f75790H = pVar;
    }

    @Override // p388sj.p
    public final g G() {
        return this.f75796x;
    }

    @Override // Ei.f0
    public final H H() {
        H h3 = this.f75792M;
        if (h3 != null) {
            return h3;
        }
        l.m("expandedType");
        throw null;
    }

    @Override // p388sj.p
    public final c I() {
        return this.l;
    }

    @Override // p388sj.p
    public final o J() {
        return this.f75790H;
    }

    @Override // Hi.AbstractC1211j
    public final List<g0> M0() {
        List list = this.f75793Q;
        if (list != null) {
            return list;
        }
        l.m("typeConstructorParameters");
        throw null;
    }

    public final void N0(List<? extends g0> list, H underlyingType, H expandedType) {
        p288nj.l lVarW;
        l.g(underlyingType, "underlyingType");
        l.g(expandedType, "expandedType");
        this.f6507g = list;
        this.f75791L = underlyingType;
        this.f75792M = expandedType;
        this.f75793Q = k0.g(this);
        InterfaceC1072e interfaceC1072eR = r();
        if (interfaceC1072eR == null || (lVarW = interfaceC1072eR.W()) == null) {
            lVarW = nj.l.b.f66134b;
        }
        C1209h c1209h = new C1209h(this, 0);
        i iVar = m0.f77065a;
        this.f75794T = wj.l.f(this) ? wj.l.c(k.UNABLE_TO_SUBSTITUTE_TYPE, toString()) : m0.l(i(), lVarW, c1209h);
    }

    @Override // Ei.d0
    public final InterfaceC1079l b(p426uj.k0 substitutor) {
        l.g(substitutor, "substitutor");
        if (substitutor.f77062a.e()) {
            return this;
        }
        InterfaceC1078k interfaceC1078kD = d();
        l.f(interfaceC1078kD, "getContainingDeclaration(...)");
        Fi.g annotations = getAnnotations();
        l.f(annotations, "<get-annotations>(...)");
        f name = getName();
        l.f(name, "getName(...)");
        w wVar = new w(this.f6505e, interfaceC1078kD, annotations, name, this.f6506f, this.f75795k, this.l, this.f75796x, this.f75797y, this.f75790H);
        List<g0> listN = n();
        H hS0 = s0();
        p0 p0Var = p0.INVARIANT;
        wVar.N0(listN, i0.a(substitutor.h(hS0, p0Var)), i0.a(substitutor.h(H(), p0Var)));
        return wVar;
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
        return this.f75795k;
    }

    @Override // Ei.InterfaceC1075h
    public final H m() {
        H h3 = this.f75794T;
        if (h3 != null) {
            return h3;
        }
        l.m("defaultTypeImpl");
        throw null;
    }

    @Override // Ei.f0
    public final InterfaceC1072e r() {
        if (p133g1.c.l(H())) {
            return null;
        }
        InterfaceC1075h interfaceC1075hD = H().n0().d();
        if (interfaceC1075hD instanceof InterfaceC1072e) {
            return (InterfaceC1072e) interfaceC1075hD;
        }
        return null;
    }

    @Override // Ei.f0
    public final H s0() {
        H h3 = this.f75791L;
        if (h3 != null) {
            return h3;
        }
        l.m("underlyingType");
        throw null;
    }
}
