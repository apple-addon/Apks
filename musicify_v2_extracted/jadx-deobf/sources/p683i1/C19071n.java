package p683i1;

import p022B0.C0212c;
import p108F.C1181H;
import p108F.C1226u;
import p757m1.InterfaceC20458A;

/* JADX INFO: renamed from: i1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C19071n {

    /* JADX INFO: renamed from: a */
    public final C0212c<C19070m> f61078a = new C0212c<>(0, new C19070m[16]);

    /* JADX INFO: renamed from: b */
    public final C1181H<C19071n> f61079b = new C1181H<>(10);

    /* JADX INFO: renamed from: a */
    public boolean mo25288a(C1226u<C19081x> c1226u, InterfaceC20458A interfaceC20458A, C19067j c19067j, boolean z10) {
        C0212c<C19070m> c0212c = this.f61078a;
        C19070m[] c19070mArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        boolean z11 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            z11 = c19070mArr[i11].mo25288a(c1226u, interfaceC20458A, c19067j, z10) || z11;
        }
        return z11;
    }

    /* JADX INFO: renamed from: b */
    public void mo25289b(C19067j c19067j) {
        C0212c<C19070m> c0212c = this.f61078a;
        int i10 = c0212c.f734c;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            }
            if (c0212c.f732a[i10].f61071d.f61555a == 0) {
                c0212c.m412t(i10);
            }
        }
    }
}
