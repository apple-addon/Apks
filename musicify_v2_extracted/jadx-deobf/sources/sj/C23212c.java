package sj;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p168Hi.AbstractC1980D;
import p168Hi.C2023o;
import p476Wi.C7502p;
import p515Yi.C7998c;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: sj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23212c extends C2023o implements InterfaceC23211b {

    /* JADX INFO: renamed from: h0 */
    public final C7998c f77441h0;

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC8552c f77442i0;

    /* JADX INFO: renamed from: j0 */
    public final C8556g f77443j0;

    /* JADX INFO: renamed from: k0 */
    public final C8557h f77444k0;

    /* JADX INFO: renamed from: l0 */
    public final C7502p f77445l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23212c(InterfaceC1138e containingDeclaration, InterfaceC1148j interfaceC1148j, InterfaceC1441g annotations, boolean z10, InterfaceC1132b.a kind, C7998c proto, InterfaceC8552c nameResolver, C8556g typeTable, C8557h versionRequirementTable, C7502p c7502p, InterfaceC1133b0 interfaceC1133b0) {
        super(containingDeclaration, interfaceC1148j, annotations, z10, kind, interfaceC1133b0 == null ? InterfaceC1133b0.f3439a : interfaceC1133b0);
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C19981l.m26525g(annotations, "annotations");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(typeTable, "typeTable");
        C19981l.m26525g(versionRequirementTable, "versionRequirementTable");
        this.f77441h0 = proto;
        this.f77442i0 = nameResolver;
        this.f77443j0 = typeTable;
        this.f77444k0 = versionRequirementTable;
        this.f77445l0 = c7502p;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: D */
    public final boolean mo1241D() {
        return false;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: G */
    public final C8556g mo29506G() {
        return this.f77443j0;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: I */
    public final InterfaceC8552c mo29507I() {
        return this.f77442i0;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: J */
    public final InterfaceC23224o mo29508J() {
        return this.f77445l0;
    }

    @Override // p168Hi.C2023o, p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: N0 */
    public final /* bridge */ /* synthetic */ AbstractC1980D mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        return m29509a1(interfaceC1150k, interfaceC1168v, aVar, interfaceC1441g, interfaceC1133b0);
    }

    @Override // p168Hi.C2023o
    /* JADX INFO: renamed from: W0 */
    public final /* bridge */ /* synthetic */ C2023o mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        return m29509a1(interfaceC1150k, interfaceC1168v, aVar, interfaceC1441g, interfaceC1133b0);
    }

    /* JADX INFO: renamed from: a1 */
    public final C23212c m29509a1(InterfaceC1150k newOwner, InterfaceC1168v interfaceC1168v, InterfaceC1132b.a kind, InterfaceC1441g annotations, InterfaceC1133b0 interfaceC1133b0) {
        C19981l.m26525g(newOwner, "newOwner");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(annotations, "annotations");
        C23212c c23212c = new C23212c((InterfaceC1138e) newOwner, (InterfaceC1148j) interfaceC1168v, annotations, this.f6587g0, kind, this.f77441h0, this.f77442i0, this.f77443j0, this.f77444k0, this.f77445l0, interfaceC1133b0);
        c23212c.f6398Y = this.f6398Y;
        return c23212c;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: d0 */
    public final InterfaceC18328p mo29510d0() {
        return this.f77441h0;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return false;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v
    public final boolean isInline() {
        return false;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v
    public final boolean isSuspend() {
        return false;
    }
}
