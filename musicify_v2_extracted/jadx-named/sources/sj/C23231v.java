package sj;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p168Hi.AbstractC1980D;
import p168Hi.C1999X;
import p476Wi.C7502p;
import p515Yi.C8003h;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: sj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23231v extends C1999X implements InterfaceC23211b {

    /* JADX INFO: renamed from: g0 */
    public final C8003h f77520g0;

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC8552c f77521h0;

    /* JADX INFO: renamed from: i0 */
    public final C8556g f77522i0;

    /* JADX INFO: renamed from: j0 */
    public final C8557h f77523j0;

    /* JADX INFO: renamed from: k0 */
    public final C7502p f77524k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23231v(InterfaceC1150k containingDeclaration, InterfaceC1131a0 interfaceC1131a0, InterfaceC1441g annotations, C18167f c18167f, InterfaceC1132b.a kind, C8003h proto, InterfaceC8552c nameResolver, C8556g typeTable, C8557h versionRequirementTable, C7502p c7502p, InterfaceC1133b0 interfaceC1133b0) {
        super(containingDeclaration, interfaceC1131a0, annotations, c18167f, kind, interfaceC1133b0 == null ? InterfaceC1133b0.f3439a : interfaceC1133b0);
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C19981l.m26525g(annotations, "annotations");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(typeTable, "typeTable");
        C19981l.m26525g(versionRequirementTable, "versionRequirementTable");
        this.f77520g0 = proto;
        this.f77521h0 = nameResolver;
        this.f77522i0 = typeTable;
        this.f77523j0 = versionRequirementTable;
        this.f77524k0 = c7502p;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: G */
    public final C8556g mo29506G() {
        return this.f77522i0;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: I */
    public final InterfaceC8552c mo29507I() {
        return this.f77521h0;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: J */
    public final InterfaceC23224o mo29508J() {
        return this.f77524k0;
    }

    @Override // p168Hi.C1999X, p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: N0 */
    public final AbstractC1980D mo1242N0(InterfaceC1132b.a kind, InterfaceC1150k newOwner, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g annotations, C18167f c18167f) {
        C18167f c18167f2;
        C19981l.m26525g(newOwner, "newOwner");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(annotations, "annotations");
        InterfaceC1131a0 interfaceC1131a0 = (InterfaceC1131a0) interfaceC1168v;
        if (c18167f == null) {
            C18167f name = getName();
            C19981l.m26524f(name, "getName(...)");
            c18167f2 = name;
        } else {
            c18167f2 = c18167f;
        }
        C23231v c23231v = new C23231v(newOwner, interfaceC1131a0, annotations, c18167f2, kind, this.f77520g0, this.f77521h0, this.f77522i0, this.f77523j0, this.f77524k0, interfaceC1133b0);
        c23231v.f6398Y = this.f6398Y;
        return c23231v;
    }

    @Override // sj.InterfaceC23225p
    /* JADX INFO: renamed from: d0 */
    public final InterfaceC18328p mo29510d0() {
        return this.f77520g0;
    }
}
