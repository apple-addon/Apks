package G4;

import C3.U;
import C3.d0;
import Z3.InterfaceC2808p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f4652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4653b = new C3.K(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4657f;

    public D(C c10) {
        this.f4652a = c10;
    }

    @Override // G4.K
    public final void a(U u9, InterfaceC2808p interfaceC2808p, K.c cVar) {
        this.f4652a.a(u9, interfaceC2808p, cVar);
        this.f4657f = true;
    }

    @Override // G4.K
    public final void b(int i10, C3.K k10) {
        int iA;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iA = k10.f1639b + k10.A();
        } else {
            iA = -1;
        }
        if (this.f4657f) {
            if (!z10) {
                return;
            }
            this.f4657f = false;
            k10.N(iA);
            this.f4655d = 0;
        }
        while (k10.a() > 0) {
            int i11 = this.f4655d;
            C3.K k11 = this.f4653b;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iA2 = k10.A();
                    k10.N(k10.f1639b - 1);
                    if (iA2 == 255) {
                        this.f4657f = true;
                        return;
                    }
                }
                int iMin = Math.min(k10.a(), 3 - this.f4655d);
                k10.k(k11.f1638a, this.f4655d, iMin);
                int i12 = this.f4655d + iMin;
                this.f4655d = i12;
                if (i12 == 3) {
                    k11.N(0);
                    k11.M(3);
                    k11.O(1);
                    int iA3 = k11.A();
                    int iA4 = k11.A();
                    this.f4656e = (iA3 & 128) != 0;
                    int i13 = (((iA3 & 15) << 8) | iA4) + 3;
                    this.f4654c = i13;
                    byte[] bArr = k11.f1638a;
                    if (bArr.length < i13) {
                        k11.c(Math.min(4098, Math.max(i13, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(k10.a(), this.f4654c - this.f4655d);
                k10.k(k11.f1638a, this.f4655d, iMin2);
                int i14 = this.f4655d + iMin2;
                this.f4655d = i14;
                int i15 = this.f4654c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f4656e) {
                        k11.M(i15);
                    } else {
                        if (d0.o(k11.f1638a, 0, i15, -1) != 0) {
                            this.f4657f = true;
                            return;
                        }
                        k11.M(this.f4654c - 4);
                    }
                    k11.N(0);
                    this.f4652a.b(k11);
                    this.f4655d = 0;
                }
            }
        }
    }

    @Override // G4.K
    public final void seek() {
        this.f4657f = true;
    }
}
