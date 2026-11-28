package sj;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p168Hi.C1995T;
import p476Wi.C7502p;
import p515Yi.C8008m;
import p552aj.C8551b;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: sj.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23230u extends C1995T implements InterfaceC23211b {

    /* JADX INFO: renamed from: c0 */
    public final C8008m f77515c0;

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC8552c f77516d0;

    /* JADX INFO: renamed from: e0 */
    public final C8556g f77517e0;

    /* JADX INFO: renamed from: f0 */
    public final C8557h f77518f0;

    /* JADX INFO: renamed from: g0 */
    public final C7502p f77519g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23230u(InterfaceC1150k containingDeclaration, InterfaceC1124U interfaceC1124U, InterfaceC1441g annotations, EnumC1106B modality, AbstractC1164r visibility, boolean z10, C18167f name, InterfaceC1132b.a kind, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, C8008m proto, InterfaceC8552c nameResolver, C8556g typeTable, C8557h versionRequirementTable, C7502p c7502p) {
        super(containingDeclaration, interfaceC1124U, annotations, modality, visibility, z10, name, kind, InterfaceC1133b0.f3439a, z11, z12, z15, z13, z14);
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C19981l.m26525g(annotations, "annotations");
        C19981l.m26525g(modality, "modality");
        C19981l.m26525g(visibility, "visibility");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(typeTable, "typeTable");
        C19981l.m26525g(versionRequirementTable, "versionRequirementTable");
        this.f77515c0 = proto;
        this.f77516d0 = nameResolver;
        this.f77517e0 = typeTable;
        this.f77518f0 = versionRequirementTable;
        this.f77519g0 = c7502p;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: G */
    public final C8556g mo29506G() {
        return this.f77517e0;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: I */
    public final InterfaceC8552c mo29507I() {
        return this.f77516d0;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: J */
    public final InterfaceC23224o mo29508J() {
        return this.f77519g0;
    }

    @Override // p168Hi.C1995T
    /* JADX INFO: renamed from: P0 */
    public final C1995T mo3299P0(InterfaceC1150k newOwner, EnumC1106B newModality, AbstractC1164r newVisibility, InterfaceC1124U interfaceC1124U, InterfaceC1132b.a kind, C18167f newName) {
        C19981l.m26525g(newOwner, "newOwner");
        C19981l.m26525g(newModality, "newModality");
        C19981l.m26525g(newVisibility, "newVisibility");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(newName, "newName");
        return new C23230u(newOwner, interfaceC1124U, getAnnotations(), newModality, newVisibility, this.f6561f, newName, kind, this.f6491H, this.f6492L, isExternal(), this.f6495T, this.f6493M, this.f77515c0, this.f77516d0, this.f77517e0, this.f77518f0, this.f77519g0);
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: d0 */
    public final InterfaceC18328p mo29510d0() {
        return this.f77515c0;
    }

    @Override // p168Hi.C1995T, p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return C8551b.f29554E.m11037c(this.f77515c0.f27611d).booleanValue();
    }
}
