package p151H0;

import java.util.Set;
import p022B0.C0212c;
import p984z0.C25576d1;
import p984z0.InterfaceC25573c1;

/* JADX INFO: renamed from: H0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1855k implements InterfaceC25573c1 {

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC25573c1> f5993a;

    /* JADX INFO: renamed from: b */
    public final C0212c<C25576d1> f5994b = new C0212c<>(0, new C25576d1[16]);

    public C1855k(Set<InterfaceC25573c1> set) {
        this.f5993a = set;
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        C0212c<C25576d1> c0212c = this.f5994b;
        C25576d1[] c25576d1Arr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            InterfaceC25573c1 interfaceC25573c1 = c25576d1Arr[i11].f87916a;
            this.f5993a.remove(interfaceC25573c1);
            interfaceC25573c1.mo1182d();
        }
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
