package p388sj;

import Ei.B;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import Ei.U;
import Ei.b0;
import Ei.r;
import Hi.T;
import Wi.p;
import Yi.m;
import kotlin.jvm.internal.l;
import p021aj.b;
import p021aj.c;
import p021aj.g;
import p021aj.h;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends T implements b {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final m f75780c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final c f75781d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final g f75782e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final h f75783f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p f75784g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(InterfaceC1078k containingDeclaration, U u9, Fi.g annotations, B modality, r visibility, boolean z10, f name, InterfaceC1069b.a kind, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, m proto, c nameResolver, g typeTable, h versionRequirementTable, p pVar) {
        super(containingDeclaration, u9, annotations, modality, visibility, z10, name, kind, b0.f3431a, z11, z12, z15, z13, z14);
        l.g(containingDeclaration, "containingDeclaration");
        l.g(annotations, "annotations");
        l.g(modality, "modality");
        l.g(visibility, "visibility");
        l.g(name, "name");
        l.g(kind, "kind");
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        l.g(versionRequirementTable, "versionRequirementTable");
        this.f75780c0 = proto;
        this.f75781d0 = nameResolver;
        this.f75782e0 = typeTable;
        this.f75783f0 = versionRequirementTable;
        this.f75784g0 = pVar;
    }

    @Override // p388sj.p
    public final g G() {
        return this.f75782e0;
    }

    @Override // p388sj.p
    public final c I() {
        return this.f75781d0;
    }

    @Override // p388sj.p
    public final o J() {
        return this.f75784g0;
    }

    @Override // Hi.T
    public final T P0(InterfaceC1078k newOwner, B newModality, r newVisibility, U u9, InterfaceC1069b.a kind, f newName) {
        l.g(newOwner, "newOwner");
        l.g(newModality, "newModality");
        l.g(newVisibility, "newVisibility");
        l.g(kind, "kind");
        l.g(newName, "newName");
        return new u(newOwner, u9, getAnnotations(), newModality, newVisibility, this.f6498f, newName, kind, this.f6431H, this.f6432L, isExternal(), this.f6435T, this.f6433M, this.f75780c0, this.f75781d0, this.f75782e0, this.f75783f0, this.f75784g0);
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
        return this.f75780c0;
    }

    @Override // Hi.T, Ei.A
    public final boolean isExternal() {
        return b.f29140E.c(this.f75780c0.f27235d).booleanValue();
    }
}
