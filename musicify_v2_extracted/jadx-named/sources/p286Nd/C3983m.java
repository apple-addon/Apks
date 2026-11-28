package p286Nd;

import android.content.Context;
import java.util.concurrent.Executor;
import p025B3.C0236h;
import p106Ei.C1122S;
import p184Id.InterfaceC2373e;
import p205Jd.C2865c;
import p205Jd.InterfaceC2864b;
import p307Od.InterfaceC4472c;
import p307Od.InterfaceC4473d;
import p328Pd.InterfaceC4612b;
import p349Qd.C4787b;
import p535Zh.InterfaceC8343a;

/* JADX INFO: renamed from: Nd.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3983m implements InterfaceC2864b<C3982l> {

    /* JADX INFO: renamed from: a */
    public final C2865c f13587a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8343a<InterfaceC2373e> f13588b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8343a<InterfaceC4473d> f13589c;

    /* JADX INFO: renamed from: d */
    public final C1122S f13590d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8343a<Executor> f13591e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8343a<InterfaceC4612b> f13592f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC8343a<InterfaceC4472c> f13593g;

    public C3983m(C2865c c2865c, InterfaceC8343a interfaceC8343a, InterfaceC8343a interfaceC8343a2, C1122S c1122s, InterfaceC8343a interfaceC8343a3, InterfaceC8343a interfaceC8343a4, InterfaceC8343a interfaceC8343a5) {
        this.f13587a = c2865c;
        this.f13588b = interfaceC8343a;
        this.f13589c = interfaceC8343a2;
        this.f13590d = c1122s;
        this.f13591e = interfaceC8343a3;
        this.f13592f = interfaceC8343a4;
        this.f13593g = interfaceC8343a5;
    }

    @Override // p535Zh.InterfaceC8343a
    public final Object get() {
        return new C3982l((Context) this.f13587a.f9433a, this.f13588b.get(), this.f13589c.get(), (InterfaceC3987q) this.f13590d.get(), this.f13591e.get(), this.f13592f.get(), new C0236h(), new C4787b(0), this.f13593g.get());
    }
}
