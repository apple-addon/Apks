package p388sj;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.b0;
import Hi.C1216o;
import Hi.D;
import Wi.p;
import kotlin.jvm.internal.l;
import p021aj.g;
import p021aj.h;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends C1216o implements b {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Yi.c f75707h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p021aj.c f75708i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final g f75709j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final h f75710k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final p f75711l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC1072e containingDeclaration, InterfaceC1077j interfaceC1077j, Fi.g annotations, boolean z10, InterfaceC1069b.a kind, Yi.c proto, p021aj.c nameResolver, g typeTable, h versionRequirementTable, p pVar, b0 b0Var) {
        super(containingDeclaration, interfaceC1077j, annotations, z10, kind, b0Var == null ? b0.f3431a : b0Var);
        l.g(containingDeclaration, "containingDeclaration");
        l.g(annotations, "annotations");
        l.g(kind, "kind");
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        l.g(versionRequirementTable, "versionRequirementTable");
        this.f75707h0 = proto;
        this.f75708i0 = nameResolver;
        this.f75709j0 = typeTable;
        this.f75710k0 = versionRequirementTable;
        this.f75711l0 = pVar;
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean D() {
        return false;
    }

    @Override // p388sj.p
    public final g G() {
        return this.f75709j0;
    }

    @Override // p388sj.p
    public final p021aj.c I() {
        return this.f75708i0;
    }

    @Override // p388sj.p
    public final o J() {
        return this.f75711l0;
    }

    @Override // Hi.C1216o, Hi.D
    public final /* bridge */ /* synthetic */ D N0(InterfaceC1069b.a aVar, InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, b0 b0Var, Fi.g gVar, f fVar) {
        return a1(interfaceC1078k, interfaceC1088v, aVar, gVar, b0Var);
    }

    @Override // Hi.C1216o
    /* JADX INFO: renamed from: W0 */
    public final /* bridge */ /* synthetic */ C1216o N0(InterfaceC1069b.a aVar, InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, b0 b0Var, Fi.g gVar, f fVar) {
        return a1(interfaceC1078k, interfaceC1088v, aVar, gVar, b0Var);
    }

    public final c a1(InterfaceC1078k newOwner, InterfaceC1088v interfaceC1088v, InterfaceC1069b.a kind, Fi.g annotations, b0 b0Var) {
        l.g(newOwner, "newOwner");
        l.g(kind, "kind");
        l.g(annotations, "annotations");
        c cVar = new c((InterfaceC1072e) newOwner, (InterfaceC1077j) interfaceC1088v, annotations, this.f6524g0, kind, this.f75707h0, this.f75708i0, this.f75709j0, this.f75710k0, this.f75711l0, b0Var);
        cVar.f6344Y = this.f6344Y;
        return cVar;
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
        return this.f75707h0;
    }

    @Override // Hi.D, Ei.A
    public final boolean isExternal() {
        return false;
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean isInline() {
        return false;
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean isSuspend() {
        return false;
    }
}
