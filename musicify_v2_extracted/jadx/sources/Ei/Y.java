package Ei;

import p503yi.C6951y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3424b;

    public /* synthetic */ Y(Object obj, int i10) {
        this.f3423a = i10;
        this.f3424b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f3423a) {
            case 0:
                Z z10 = (Z) this.f3424b;
                return (p288nj.l) z10.f3428b.invoke(z10.f3429c);
            case 1:
                Hi.H h3 = (Hi.H) this.f3424b;
                Hi.N n10 = h3.f6388c;
                n10.L0();
                return N.g((Hi.r) n10.l.getValue(), h3.f6389d);
            default:
                return p503yi.p0.d(((C6951y.a) this.f3424b).b());
        }
    }
}
