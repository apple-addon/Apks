package p683i1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import p108F.C1226u;
import p306Oc.C4446c;
import p419U0.C6543c;
import p786o1.C20956E;
import p786o1.C21028u;

/* JADX INFO: renamed from: i1.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19040B {

    /* JADX INFO: renamed from: a */
    public final C20956E f60981a;

    /* JADX INFO: renamed from: b */
    public final C19063f f60982b;

    /* JADX INFO: renamed from: c */
    public final C19082y f60983c = new C19082y();

    /* JADX INFO: renamed from: d */
    public final C21028u f60984d = new C21028u();

    /* JADX INFO: renamed from: e */
    public boolean f60985e;

    public C19040B(C20956E c20956e) {
        this.f60981a = c20956e;
        this.f60982b = new C19063f(c20956e.f68163i0.f68351c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final int m25256a(C19083z c19083z, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, boolean z10) {
        int i10;
        Object[] objArr;
        C19063f c19063f;
        int i11;
        int i12;
        C21028u c21028u = this.f60984d;
        if (this.f60985e) {
            return 0;
        }
        try {
            this.f60985e = true;
            C19067j c19067jM25299a = this.f60983c.m25299a(c19083z, viewTreeObserverOnGlobalLayoutListenerC8824a);
            C1226u<C19081x> c1226u = c19067jM25299a.f61059a;
            int iM2131k = c1226u.m2131k();
            while (true) {
                if (i10 >= iM2131k) {
                    objArr = true;
                    break;
                }
                C19081x c19081xM2132l = c1226u.m2132l(i10);
                i10 = (c19081xM2132l.f61096d || c19081xM2132l.f61100h) ? 0 : i10 + 1;
                objArr = false;
                break;
            }
            int iM2131k2 = c1226u.m2131k();
            int i13 = 0;
            while (true) {
                c19063f = this.f60982b;
                if (i13 >= iM2131k2) {
                    break;
                }
                C19081x c19081xM2132l2 = c1226u.m2132l(i13);
                if (objArr != false || C4446c.m6767e(c19081xM2132l2)) {
                    C20956E c20956e = this.f60981a;
                    long j10 = c19081xM2132l2.f61095c;
                    C21028u c21028u2 = this.f60984d;
                    int i14 = c19081xM2132l2.f61101i;
                    C20956E.c cVar = C20956E.f68132u0;
                    c20956e.m27567L(j10, c21028u2, i14, true);
                    if (!c21028u.f68472a.m2063d()) {
                        c19063f.m25275a(c19081xM2132l2.f61093a, c21028u, C4446c.m6767e(c19081xM2132l2));
                        c21028u.clear();
                    }
                }
                i13++;
            }
            boolean zM25276b = c19063f.m25276b(c19067jM25299a, z10);
            if (c19067jM25299a.f61061c) {
                i11 = 0;
                break;
            }
            int iM2131k3 = c1226u.m2131k();
            int i15 = 0;
            while (true) {
                if (i15 >= iM2131k3) {
                    i11 = 0;
                    break;
                }
                C19081x c19081xM2132l3 = c1226u.m2132l(i15);
                if (!C6543c.m8812b(C4446c.m6775m(c19081xM2132l3, true), 0L) && c19081xM2132l3.m25298b()) {
                    i11 = 1;
                    break;
                }
                i15++;
            }
            int iM2131k4 = c1226u.m2131k();
            for (int i16 = 0; i16 < iM2131k4; i16++) {
                if (c1226u.m2132l(i16).m25298b()) {
                    i12 = 1;
                    return (((i11 << 1) | (zM25276b ? 1 : 0)) == true ? 1 : 0) | (i12 << 2);
                }
            }
            i12 = 0;
            return (((i11 << 1) | (zM25276b ? 1 : 0)) == true ? 1 : 0) | (i12 << 2);
        } finally {
            this.f60985e = false;
        }
    }
}
