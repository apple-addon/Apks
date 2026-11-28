package p266Md;

import java.util.concurrent.Executor;
import p106Ei.C1122S;
import p184Id.InterfaceC2373e;
import p205Jd.InterfaceC2864b;
import p286Nd.InterfaceC3987q;
import p307Od.InterfaceC4473d;
import p328Pd.InterfaceC4612b;
import p535Zh.InterfaceC8343a;

/* JADX INFO: renamed from: Md.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3703d implements InterfaceC2864b<C3702c> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8343a<Executor> f12603a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8343a<InterfaceC2373e> f12604b;

    /* JADX INFO: renamed from: c */
    public final C1122S f12605c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8343a<InterfaceC4473d> f12606d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8343a<InterfaceC4612b> f12607e;

    public C3703d(InterfaceC8343a interfaceC8343a, InterfaceC8343a interfaceC8343a2, C1122S c1122s, InterfaceC8343a interfaceC8343a3, InterfaceC8343a interfaceC8343a4) {
        this.f12603a = interfaceC8343a;
        this.f12604b = interfaceC8343a2;
        this.f12605c = c1122s;
        this.f12606d = interfaceC8343a3;
        this.f12607e = interfaceC8343a4;
    }

    @Override // p535Zh.InterfaceC8343a
    public final Object get() {
        return new C3702c(this.f12603a.get(), this.f12604b.get(), (InterfaceC3987q) this.f12605c.get(), this.f12606d.get(), this.f12607e.get());
    }
}
