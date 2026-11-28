package p807p0;

import kotlin.jvm.internal.C19981l;
import p089E1.InterfaceC0942B;
import p292Nj.C4130u0;
import p419U0.C6543c;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p558b0.EnumC9597F0;
import p558b0.InterfaceC9700m1;
import p592d1.InterfaceC18030a;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21345l0 implements InterfaceC9700m1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21353p0 f69317a;

    public C21345l0(C21353p0 c21353p0) {
        this.f69317a = c21353p0;
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: a */
    public final void mo14030a() {
        C21353p0 c21353p0 = this.f69317a;
        c21353p0.f69357s.setValue(null);
        c21353p0.f69358t.setValue(null);
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: c */
    public final void mo14032c(long j10, InterfaceC21301E interfaceC21301E) {
        C9625O1 c9625o1M14004d;
        C21353p0 c21353p0 = this.f69317a;
        long jM28069a = C21314S.m28069a(c21353p0.m28119l(true));
        C9641U0 c9641u0 = c21353p0.f69342d;
        if (c9641u0 == null || (c9625o1M14004d = c9641u0.m14004d()) == null) {
            return;
        }
        long jM13986e = c9625o1M14004d.m13986e(jM28069a);
        c21353p0.f69354p = jM13986e;
        c21353p0.f69358t.setValue(new C6543c(jM13986e));
        c21353p0.f69356r = 0L;
        c21353p0.f69357s.setValue(EnumC9597F0.Cursor);
        c21353p0.m28127t(false);
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: d */
    public final void mo14033d() {
        C21353p0 c21353p0 = this.f69317a;
        c21353p0.f69357s.setValue(null);
        c21353p0.f69358t.setValue(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: e */
    public final void mo14034e(long j10) {
        C9625O1 c9625o1M14004d;
        InterfaceC18030a interfaceC18030a;
        C21353p0 c21353p0 = this.f69317a;
        c21353p0.f69356r = C6543c.m8816f(c21353p0.f69356r, j10);
        C9641U0 c9641u0 = c21353p0.f69342d;
        if (c9641u0 == null || (c9625o1M14004d = c9641u0.m14004d()) == null) {
            return;
        }
        c21353p0.f69358t.setValue(new C6543c(C6543c.m8816f(c21353p0.f69354p, c21353p0.f69356r)));
        InterfaceC0942B interfaceC0942B = c21353p0.f69340b;
        C6543c c6543cM28116i = c21353p0.m28116i();
        C19981l.m26522d(c6543cM28116i);
        int iMo1644a = interfaceC0942B.mo1644a(c9625o1M14004d.m13983b(c6543cM28116i.f22019a, true));
        long jM6260d = C4130u0.m6260d(iMo1644a, iMo1644a);
        if (C25664W.m31987c(jM6260d, c21353p0.m28121n().f3075b)) {
            return;
        }
        C9641U0 c9641u1 = c21353p0.f69342d;
        if ((c9641u1 == null || ((Boolean) c9641u1.f34933q.getValue()).booleanValue()) && (interfaceC18030a = c21353p0.f69350l) != null) {
            interfaceC18030a.mo24018a(9);
        }
        c21353p0.f69341c.invoke(C21353p0.m28111e(c21353p0.m28121n().f3074a, jM6260d));
        c21353p0.f69362x = new C25664W(jM6260d);
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: b */
    public final void mo14031b() {
    }

    @Override // p558b0.InterfaceC9700m1
    public final void onCancel() {
    }
}
