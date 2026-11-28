package p807p0;

import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p174I3.C2212d;
import p419U0.C6543c;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p558b0.EnumC9597F0;
import p558b0.InterfaceC9700m1;

/* JADX INFO: renamed from: p0.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21349n0 implements InterfaceC9700m1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21353p0 f69323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f69324b;

    public C21349n0(C21353p0 c21353p0, boolean z10) {
        this.f69323a = c21353p0;
        this.f69324b = z10;
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: a */
    public final void mo14030a() {
        C21353p0 c21353p0 = this.f69323a;
        c21353p0.f69357s.setValue(null);
        c21353p0.f69358t.setValue(null);
        c21353p0.m28127t(true);
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: b */
    public final void mo14031b() {
        C9625O1 c9625o1M14004d;
        boolean z10 = this.f69324b;
        EnumC9597F0 enumC9597F0 = z10 ? EnumC9597F0.SelectionStart : EnumC9597F0.SelectionEnd;
        C21353p0 c21353p0 = this.f69323a;
        c21353p0.f69357s.setValue(enumC9597F0);
        long jM28069a = C21314S.m28069a(c21353p0.m28119l(z10));
        C9641U0 c9641u0 = c21353p0.f69342d;
        if (c9641u0 == null || (c9625o1M14004d = c9641u0.m14004d()) == null) {
            return;
        }
        long jM13986e = c9625o1M14004d.m13986e(jM28069a);
        c21353p0.f69354p = jM13986e;
        c21353p0.f69358t.setValue(new C6543c(jM13986e));
        c21353p0.f69356r = 0L;
        c21353p0.f69359u = -1;
        C9641U0 c9641u1 = c21353p0.f69342d;
        if (c9641u1 != null) {
            c9641u1.f34933q.setValue(Boolean.TRUE);
        }
        c21353p0.m28127t(false);
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: d */
    public final void mo14033d() {
        C21353p0 c21353p0 = this.f69323a;
        c21353p0.f69357s.setValue(null);
        c21353p0.f69358t.setValue(null);
        c21353p0.m28127t(true);
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: e */
    public final void mo14034e(long j10) {
        C21353p0 c21353p0 = this.f69323a;
        long jM8816f = C6543c.m8816f(c21353p0.f69356r, j10);
        c21353p0.f69356r = jM8816f;
        c21353p0.f69358t.setValue(new C6543c(C6543c.m8816f(c21353p0.f69354p, jM8816f)));
        C0952L c0952lM28121n = c21353p0.m28121n();
        C6543c c6543cM28116i = c21353p0.m28116i();
        C19981l.m26522d(c6543cM28116i);
        C2212d c2212d = InterfaceC21301E.a.f69187e;
        C21353p0.m28110c(c21353p0, c0952lM28121n, c6543cM28116i.f22019a, false, this.f69324b, c2212d, true);
        c21353p0.m28127t(false);
    }

    @Override // p558b0.InterfaceC9700m1
    public final void onCancel() {
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: c */
    public final void mo14032c(long j10, InterfaceC21301E interfaceC21301E) {
    }
}
