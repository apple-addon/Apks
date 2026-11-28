package p680hj;

import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.C23561W;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.AbstractC23843g;
import p938wj.C24724l;
import p938wj.EnumC24720h;
import p960xj.InterfaceC25192c;

/* JADX INFO: renamed from: hj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18964a extends AbstractC23547H implements InterfaceC25192c {

    /* JADX INFO: renamed from: b */
    public final InterfaceC23572d0 f60815b;

    /* JADX INFO: renamed from: c */
    public final C18966c f60816c;

    /* JADX INFO: renamed from: d */
    public final boolean f60817d;

    /* JADX INFO: renamed from: e */
    public final C23561W f60818e;

    public C18964a(InterfaceC23572d0 typeProjection, C18966c constructor, boolean z10, C23561W attributes) {
        C19981l.m26525g(typeProjection, "typeProjection");
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(attributes, "attributes");
        this.f60815b = typeProjection;
        this.f60816c = constructor;
        this.f60817d = z10;
        this.f60818e = attributes;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return this.f60817d;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC23607z mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C18964a(this.f60815b.mo29881a(kotlinTypeRefiner), this.f60816c, this.f60817d, this.f60818e);
    }

    @Override // p903uj.AbstractC23547H, p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: L0 */
    public final AbstractC23594o0 mo8493L0(boolean z10) {
        if (z10 == this.f60817d) {
            return this;
        }
        return new C18964a(this.f60815b, this.f60816c, z10, this.f60818e);
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: M0 */
    public final AbstractC23594o0 mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C18964a(this.f60815b.mo29881a(kotlinTypeRefiner), this.f60816c, this.f60817d, this.f60818e);
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        if (z10 == this.f60817d) {
            return this;
        }
        return new C18964a(this.f60815b, this.f60816c, z10, this.f60818e);
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C18964a(this.f60815b, this.f60816c, this.f60817d, newAttributes);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public final C23561W mo25156U() {
        return this.f60818e;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo8499l() {
        return C24724l.m30714a(EnumC24720h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC23563Y mo25157n0() {
        return this.f60816c;
    }

    @Override // p903uj.AbstractC23547H
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.f60815b);
        sb2.append(')');
        sb2.append(this.f60817d ? "?" : "");
        return sb2.toString();
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: y */
    public final List<InterfaceC23572d0> mo25158y() {
        return C10085x.f36819a;
    }
}
