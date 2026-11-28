package p212K;

import bi.C10086y;
import com.google.android.exoplayer2.util.Log;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC20961G0;
import p869s7.C23116x;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24273n;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: K.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3030m1 extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public C3039p1 f9857L;

    /* JADX INFO: renamed from: M */
    public boolean f9858M;

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        C24249H.m30478r(interfaceC24253L);
        C24273n c24273n = new C24273n(new C3024k1(this, 0), new C3027l1(this, 0));
        if (this.f9858M) {
            C24252K<C24273n> c24252k = C24245D.f81910v;
            InterfaceC23823l<Object> interfaceC23823l = C24249H.f81936a[13];
            interfaceC24253L.mo11527d(c24252k, c24273n);
        } else {
            C24252K<C24273n> c24252k2 = C24245D.f81909u;
            InterfaceC23823l<Object> interfaceC23823l2 = C24249H.f81936a[12];
            interfaceC24253L.mo11527d(c24252k2, c24273n);
        }
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (this.f9858M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC20547u.mo27068v(i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (!this.f9858M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC20547u.mo27067o(i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (!this.f9858M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC20547u.mo27066f(i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        C23116x.m29405c(j10, this.f9858M ? EnumC4150D0.Vertical : EnumC4150D0.Horizontal);
        boolean z10 = this.f9858M;
        int iM6453h = Log.LOG_LEVEL_OFF;
        int iM6452g = z10 ? Integer.MAX_VALUE : C4287a.m6452g(j10);
        if (this.f9858M) {
            iM6453h = C4287a.m6453h(j10);
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4287a.m6446a(j10, 0, iM6453h, 0, iM6452g, 5));
        int i10 = abstractC20556y0Mo27057z.f66670a;
        int iM6453h2 = C4287a.m6453h(j10);
        if (i10 > iM6453h2) {
            i10 = iM6453h2;
        }
        int i11 = abstractC20556y0Mo27057z.f66671b;
        int iM6452g2 = C4287a.m6452g(j10);
        if (i11 > iM6452g2) {
            i11 = iM6452g2;
        }
        int i12 = abstractC20556y0Mo27057z.f66671b - i11;
        int i13 = abstractC20556y0Mo27057z.f66670a - i10;
        if (!this.f9858M) {
            i12 = i13;
        }
        this.f9857L.m4868f(i12);
        this.f9857L.f9872b.mo31949f(this.f9858M ? i11 : i10);
        this.f9857L.f9873c.mo31949f(this.f9858M ? abstractC20556y0Mo27057z.f66671b : abstractC20556y0Mo27057z.f66670a);
        return interfaceC20514d0.mo9770G0(i10, i11, C10086y.f36820a, new C3021j1(this, i12, abstractC20556y0Mo27057z));
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (this.f9858M) {
            i10 = Log.LOG_LEVEL_OFF;
        }
        return interfaceC20547u.mo27069x(i10);
    }
}
