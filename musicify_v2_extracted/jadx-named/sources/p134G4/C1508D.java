package p134G4;

import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0519d0;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: G4.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1508D implements InterfaceC1515K {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1507C f4673a;

    /* JADX INFO: renamed from: b */
    public final C0497K f4674b = new C0497K(32);

    /* JADX INFO: renamed from: c */
    public int f4675c;

    /* JADX INFO: renamed from: d */
    public int f4676d;

    /* JADX INFO: renamed from: e */
    public boolean f4677e;

    /* JADX INFO: renamed from: f */
    public boolean f4678f;

    public C1508D(InterfaceC1507C interfaceC1507C) {
        this.f4673a = interfaceC1507C;
    }

    @Override // p134G4.InterfaceC1515K
    /* JADX INFO: renamed from: a */
    public final void mo2602a(C0506U c0506u, InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        this.f4673a.mo2600a(c0506u, interfaceC8202p, cVar);
        this.f4678f = true;
    }

    @Override // p134G4.InterfaceC1515K
    /* JADX INFO: renamed from: b */
    public final void mo2603b(int i10, C0497K c0497k) {
        int iM870A;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iM870A = c0497k.f1632b + c0497k.m870A();
        } else {
            iM870A = -1;
        }
        if (this.f4678f) {
            if (!z10) {
                return;
            }
            this.f4678f = false;
            c0497k.m883N(iM870A);
            this.f4676d = 0;
        }
        while (c0497k.m885a() > 0) {
            int i11 = this.f4676d;
            C0497K c0497k2 = this.f4674b;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iM870A2 = c0497k.m870A();
                    c0497k.m883N(c0497k.f1632b - 1);
                    if (iM870A2 == 255) {
                        this.f4678f = true;
                        return;
                    }
                }
                int iMin = Math.min(c0497k.m885a(), 3 - this.f4676d);
                c0497k.m892k(c0497k2.f1631a, this.f4676d, iMin);
                int i12 = this.f4676d + iMin;
                this.f4676d = i12;
                if (i12 == 3) {
                    c0497k2.m883N(0);
                    c0497k2.m882M(3);
                    c0497k2.m884O(1);
                    int iM870A3 = c0497k2.m870A();
                    int iM870A4 = c0497k2.m870A();
                    this.f4677e = (iM870A3 & 128) != 0;
                    int i13 = (((iM870A3 & 15) << 8) | iM870A4) + 3;
                    this.f4675c = i13;
                    byte[] bArr = c0497k2.f1631a;
                    if (bArr.length < i13) {
                        c0497k2.m886c(Math.min(4098, Math.max(i13, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c0497k.m885a(), this.f4675c - this.f4676d);
                c0497k.m892k(c0497k2.f1631a, this.f4676d, iMin2);
                int i14 = this.f4676d + iMin2;
                this.f4676d = i14;
                int i15 = this.f4675c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f4677e) {
                        c0497k2.m882M(i15);
                    } else {
                        if (C0519d0.m1001o(c0497k2.f1631a, 0, i15, -1) != 0) {
                            this.f4678f = true;
                            return;
                        }
                        c0497k2.m882M(this.f4675c - 4);
                    }
                    c0497k2.m883N(0);
                    this.f4673a.mo2601b(c0497k2);
                    this.f4676d = 0;
                }
            }
        }
    }

    @Override // p134G4.InterfaceC1515K
    public final void seek() {
        this.f4678f = true;
    }
}
