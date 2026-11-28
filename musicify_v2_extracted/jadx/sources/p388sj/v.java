package p388sj;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.a0;
import Ei.b0;
import Hi.D;
import Hi.X;
import Wi.p;
import Yi.h;
import kotlin.jvm.internal.l;
import p021aj.c;
import p021aj.g;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends X implements b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final h f75785g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final c f75786h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final g f75787i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final p021aj.h f75788j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p f75789k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(InterfaceC1078k containingDeclaration, a0 a0Var, Fi.g annotations, f fVar, InterfaceC1069b.a kind, h proto, c nameResolver, g typeTable, p021aj.h versionRequirementTable, p pVar, b0 b0Var) {
        super(containingDeclaration, a0Var, annotations, fVar, kind, b0Var == null ? b0.f3431a : b0Var);
        l.g(containingDeclaration, "containingDeclaration");
        l.g(annotations, "annotations");
        l.g(kind, "kind");
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        l.g(versionRequirementTable, "versionRequirementTable");
        this.f75785g0 = proto;
        this.f75786h0 = nameResolver;
        this.f75787i0 = typeTable;
        this.f75788j0 = versionRequirementTable;
        this.f75789k0 = pVar;
    }

    @Override // p388sj.p
    public final g G() {
        return this.f75787i0;
    }

    @Override // p388sj.p
    public final c I() {
        return this.f75786h0;
    }

    @Override // p388sj.p
    public final o J() {
        return this.f75789k0;
    }

    @Override // Hi.X, Hi.D
    public final D N0(InterfaceC1069b.a kind, InterfaceC1078k newOwner, InterfaceC1088v interfaceC1088v, b0 b0Var, Fi.g annotations, f fVar) {
        f fVar2;
        l.g(newOwner, "newOwner");
        l.g(kind, "kind");
        l.g(annotations, "annotations");
        a0 a0Var = (a0) interfaceC1088v;
        if (fVar == null) {
            f name = getName();
            l.f(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        v vVar = new v(newOwner, a0Var, annotations, fVar2, kind, this.f75785g0, this.f75786h0, this.f75787i0, this.f75788j0, this.f75789k0, b0Var);
        vVar.f6344Y = this.f6344Y;
        return vVar;
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
        return this.f75785g0;
    }
}
