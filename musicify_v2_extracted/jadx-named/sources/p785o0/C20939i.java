package p785o0;

import p116F7.C1320c;
import p294O0.InterfaceC4280i;
import p349Qd.C4787b;
import p683i1.C19050L;
import p683i1.C19051M;
import p683i1.C19072o;
import p683i1.C19079v;
import p683i1.InterfaceC19077t;
import p807p0.InterfaceC21321Z;
import p984z0.InterfaceC25573c1;

/* JADX INFO: renamed from: o0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20939i implements InterfaceC25573c1 {

    /* JADX INFO: renamed from: a */
    public final long f68038a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21321Z f68039b;

    /* JADX INFO: renamed from: c */
    public final long f68040c;

    /* JADX INFO: renamed from: d */
    public C20943m f68041d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4280i f68042e;

    public C20939i(long j10, InterfaceC21321Z interfaceC21321Z, long j11) {
        C20943m c20943m = C20943m.f68053c;
        this.f68038a = j10;
        this.f68039b = interfaceC21321Z;
        this.f68040c = j11;
        this.f68041d = c20943m;
        C1320c c1320c = new C1320c(this, 12);
        C20941k c20941k = new C20941k(c1320c, interfaceC21321Z, j10);
        C20942l c20942l = new C20942l(c1320c, interfaceC21321Z, j10);
        C20940j c20940j = new C20940j(c20942l, c20941k);
        C19072o c19072o = C19051M.f61006a;
        C19050L c19050l = new C19050L(c20942l, c20941k, null, c20940j, 4);
        InterfaceC19077t.f61088a.getClass();
        this.f68042e = C4787b.m7064h(c19050l, C19079v.f61091b);
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        this.f68039b.m28077e();
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
    }
}
