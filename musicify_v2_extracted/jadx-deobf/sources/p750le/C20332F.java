package p750le;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import je.C19512b;
import ke.C19921b;
import ne.AbstractC20834b;
import ne.C20830Y;
import ne.C20840e;
import ne.C20852k;
import ne.C20857n;
import ne.C20858o;
import p144Ge.HandlerC1671f;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7195e;

/* JADX INFO: renamed from: le.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20332F implements InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public final C20360e f65989a;

    /* JADX INFO: renamed from: b */
    public final int f65990b;

    /* JADX INFO: renamed from: c */
    public final C20352a f65991c;

    /* JADX INFO: renamed from: d */
    public final long f65992d;

    /* JADX INFO: renamed from: e */
    public final long f65993e;

    public C20332F(C20360e c20360e, int i10, C20352a c20352a, long j10, long j11) {
        this.f65989a = c20360e;
        this.f65990b = i10;
        this.f65991c = c20352a;
        this.f65992d = j10;
        this.f65993e = j11;
    }

    /* JADX INFO: renamed from: a */
    public static C20840e m26803a(C20385y c20385y, AbstractC20834b abstractC20834b, int i10) {
        C20830Y c20830y = abstractC20834b.f67603Z;
        C20840e c20840e = c20830y == null ? null : c20830y.f67590d;
        if (c20840e != null && c20840e.f67644b) {
            int[] iArr = c20840e.f67646d;
            int i11 = 0;
            if (iArr == null) {
                int[] iArr2 = c20840e.f67648f;
                if (iArr2 != null) {
                    while (i11 < iArr2.length) {
                        if (iArr2[i11] == i10) {
                            return null;
                        }
                        i11++;
                    }
                }
            } else {
                while (i11 < iArr.length) {
                    if (iArr[i11] != i10) {
                        i11++;
                    }
                }
            }
            if (c20385y.f66114q < c20840e.f67647e) {
                return c20840e;
            }
        }
        return null;
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public final void mo388b(AbstractC7201k abstractC7201k) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j10;
        long j11;
        C20360e c20360e = this.f65989a;
        if (c20360e.m26827f()) {
            C20858o c20858o = C20857n.m27430a().f67694a;
            if (c20858o == null || c20858o.f67696b) {
                C20385y c20385y = (C20385y) c20360e.f66057k.get(this.f65991c);
                if (c20385y != null) {
                    Object obj = c20385y.f66104g;
                    if (obj instanceof AbstractC20834b) {
                        AbstractC20834b abstractC20834b = (AbstractC20834b) obj;
                        long j12 = this.f65992d;
                        int i15 = 0;
                        boolean z10 = j12 > 0;
                        int i16 = abstractC20834b.f67597T;
                        if (c20858o != null) {
                            z10 &= c20858o.f67697c;
                            boolean z11 = abstractC20834b.f67603Z != null;
                            i10 = c20858o.f67698d;
                            i11 = c20858o.f67695a;
                            if (!z11 || abstractC20834b.m27397b()) {
                                i12 = c20858o.f67699e;
                            } else {
                                C20840e c20840eM26803a = m26803a(c20385y, abstractC20834b, this.f65990b);
                                if (c20840eM26803a == null) {
                                    return;
                                }
                                boolean z12 = c20840eM26803a.f67645c && j12 > 0;
                                i12 = c20840eM26803a.f67647e;
                                z10 = z12;
                            }
                        } else {
                            i10 = 5000;
                            i11 = 0;
                            i12 = 100;
                        }
                        int iElapsedRealtime = -1;
                        if (abstractC7201k.mo9675o()) {
                            i14 = 0;
                        } else if (abstractC7201k.mo9673m()) {
                            i15 = -1;
                            i14 = 100;
                        } else {
                            Exception excMo9670j = abstractC7201k.mo9670j();
                            if (excMo9670j instanceof C19921b) {
                                Status status = ((C19921b) excMo9670j).f64474a;
                                i13 = status.f54261a;
                                C19512b c19512b = status.f54264d;
                                if (c19512b != null) {
                                    i14 = i13;
                                    i15 = c19512b.f62730b;
                                }
                            } else {
                                i13 = 101;
                            }
                            i14 = i13;
                            i15 = -1;
                        }
                        if (z10) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f65993e);
                            j11 = jCurrentTimeMillis;
                            j10 = j12;
                        } else {
                            j10 = 0;
                            j11 = 0;
                        }
                        C20333G c20333g = new C20333G(new C20852k(this.f65990b, i14, i15, j10, j11, null, null, i16, iElapsedRealtime), i11, i10, i12);
                        HandlerC1671f handlerC1671f = c20360e.f66046H;
                        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(18, c20333g));
                    }
                }
            }
        }
    }
}
