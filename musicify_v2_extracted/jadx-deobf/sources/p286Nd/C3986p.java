package p286Nd;

import java.util.concurrent.Executor;
import p106Ei.C1122S;
import p205Jd.InterfaceC2864b;
import p307Od.InterfaceC4473d;
import p328Pd.InterfaceC4612b;
import p535Zh.InterfaceC8343a;

/* JADX INFO: renamed from: Nd.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3986p implements InterfaceC2864b<C3985o> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8343a<Executor> f13599a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8343a<InterfaceC4473d> f13600b;

    /* JADX INFO: renamed from: c */
    public final C1122S f13601c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8343a<InterfaceC4612b> f13602d;

    public C3986p(InterfaceC8343a interfaceC8343a, InterfaceC8343a interfaceC8343a2, C1122S c1122s, InterfaceC8343a interfaceC8343a3) {
        this.f13599a = interfaceC8343a;
        this.f13600b = interfaceC8343a2;
        this.f13601c = c1122s;
        this.f13602d = interfaceC8343a3;
    }

    @Override // p535Zh.InterfaceC8343a
    public final Object get() {
        return new C3985o(this.f13599a.get(), this.f13600b.get(), (InterfaceC3987q) this.f13601c.get(), this.f13602d.get());
    }
}
