package p918vj;

import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p487Xa.C7763l;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.C23561W;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p938wj.C24724l;
import p938wj.EnumC24720h;
import p960xj.EnumC25191b;
import p960xj.InterfaceC25192c;

/* JADX INFO: renamed from: vj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23845i extends AbstractC23547H implements InterfaceC25192c {

    /* JADX INFO: renamed from: b */
    public final EnumC25191b f79672b;

    /* JADX INFO: renamed from: c */
    public final C23849m f79673c;

    /* JADX INFO: renamed from: d */
    public final AbstractC23594o0 f79674d;

    /* JADX INFO: renamed from: e */
    public final C23561W f79675e;

    /* JADX INFO: renamed from: f */
    public final boolean f79676f;

    /* JADX INFO: renamed from: g */
    public final boolean f79677g;

    /* JADX WARN: Illegal instructions before constructor call */
    public C23845i(EnumC25191b enumC25191b, C23849m c23849m, AbstractC23594o0 abstractC23594o0, C23561W c23561w, boolean z10, int i10) {
        if ((i10 & 8) != 0) {
            C23561W.f78775b.getClass();
            c23561w = C23561W.f78776c;
        }
        this(enumC25191b, c23849m, abstractC23594o0, c23561w, (i10 & 16) != 0 ? false : z10, false);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return this.f79676f;
    }

    @Override // p903uj.AbstractC23547H, p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: L0 */
    public final AbstractC23594o0 mo8493L0(boolean z10) {
        return new C23845i(this.f79672b, this.f79673c, this.f79674d, this.f79675e, z10, 32);
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        return new C23845i(this.f79672b, this.f79673c, this.f79674d, this.f79675e, z10, 32);
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C23845i(this.f79672b, this.f79673c, this.f79674d, newAttributes, this.f79676f, this.f79677g);
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final C23845i mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        C23849m c23849m = this.f79673c;
        c23849m.getClass();
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC23572d0 interfaceC23572d0Mo29881a = c23849m.f79682a.mo29881a(kotlinTypeRefiner);
        C7763l c7763l = c23849m.f79683b != null ? new C7763l(c23849m, 1, kotlinTypeRefiner) : null;
        C23849m c23849m2 = c23849m.f79684c;
        if (c23849m2 == null) {
            c23849m2 = c23849m;
        }
        C23849m c23849m3 = new C23849m(interfaceC23572d0Mo29881a, c7763l, c23849m2, c23849m.f79685d);
        AbstractC23594o0 abstractC23594o0 = this.f79674d;
        return new C23845i(this.f79672b, c23849m3, abstractC23594o0 != null ? kotlinTypeRefiner.mo29925c(abstractC23594o0).mo29958K0() : null, this.f79675e, this.f79676f, 32);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public final C23561W mo25156U() {
        return this.f79675e;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo8499l() {
        return C24724l.m30714a(EnumC24720h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC23563Y mo25157n0() {
        return this.f79673c;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: y */
    public final List<InterfaceC23572d0> mo25158y() {
        return C10085x.f36819a;
    }

    public C23845i(EnumC25191b captureStatus, C23849m constructor, AbstractC23594o0 abstractC23594o0, C23561W attributes, boolean z10, boolean z11) {
        C19981l.m26525g(captureStatus, "captureStatus");
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(attributes, "attributes");
        this.f79672b = captureStatus;
        this.f79673c = constructor;
        this.f79674d = abstractC23594o0;
        this.f79675e = attributes;
        this.f79676f = z10;
        this.f79677g = z11;
    }
}
