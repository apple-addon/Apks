package p163Hd;

import p025B3.C0236h;
import p205Jd.InterfaceC2864b;
import p266Md.C3703d;
import p266Md.InterfaceC3704e;
import p286Nd.C3982l;
import p286Nd.C3983m;
import p286Nd.C3985o;
import p286Nd.C3986p;
import p349Qd.C4787b;

/* JADX INFO: renamed from: Hd.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1963z implements InterfaceC2864b<C1962y> {

    /* JADX INFO: renamed from: a */
    public final C3703d f6360a;

    /* JADX INFO: renamed from: b */
    public final C3983m f6361b;

    /* JADX INFO: renamed from: c */
    public final C3986p f6362c;

    public C1963z(C3703d c3703d, C3983m c3983m, C3986p c3986p) {
        this.f6360a = c3703d;
        this.f6361b = c3983m;
        this.f6362c = c3986p;
    }

    @Override // p535Zh.InterfaceC8343a
    public final Object get() {
        return new C1962y(new C0236h(), new C4787b(0), (InterfaceC3704e) this.f6360a.get(), (C3982l) this.f6361b.get(), (C3985o) this.f6362c.get());
    }
}
