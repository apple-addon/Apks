package p245le;

import Ge.f;
import Ve.InterfaceC2602e;
import Ve.k;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import p206je.C5155b;
import p227ke.b;
import p283ne.AbstractC5527b;
import p283ne.C5530e;
import p283ne.C5536k;
import p283ne.C5539n;
import p283ne.C5540o;
import p283ne.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5400e f64347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5396a f64349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f64350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f64351e;

    public F(C5400e c5400e, int i10, C5396a c5396a, long j10, long j11) {
        this.f64347a = c5400e;
        this.f64348b = i10;
        this.f64349c = c5396a;
        this.f64350d = j10;
        this.f64351e = j11;
    }

    public static C5530e a(C5419y c5419y, AbstractC5527b abstractC5527b, int i10) {
        Y y10 = abstractC5527b.f65947Z;
        C5530e c5530e = y10 == null ? null : y10.f65934d;
        if (c5530e != null && c5530e.f65987b) {
            int[] iArr = c5530e.f65989d;
            int i11 = 0;
            if (iArr == null) {
                int[] iArr2 = c5530e.f65991f;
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
            if (c5419y.f64469q < c5530e.f65990e) {
                return c5530e;
            }
        }
        return null;
    }

    @Override // Ve.InterfaceC2602e
    public final void b(k kVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j10;
        long j11;
        C5400e c5400e = this.f64347a;
        if (c5400e.f()) {
            C5540o c5540o = C5539n.a().f66036a;
            if (c5540o == null || c5540o.f66038b) {
                C5419y c5419y = (C5419y) c5400e.f64414k.get(this.f64349c);
                if (c5419y != null) {
                    Object obj = c5419y.f64460g;
                    if (obj instanceof AbstractC5527b) {
                        AbstractC5527b abstractC5527b = (AbstractC5527b) obj;
                        long j12 = this.f64350d;
                        int i15 = 0;
                        boolean z10 = j12 > 0;
                        int i16 = abstractC5527b.f65941T;
                        if (c5540o != null) {
                            z10 &= c5540o.f66039c;
                            boolean z11 = abstractC5527b.f65947Z != null;
                            i10 = c5540o.f66040d;
                            i11 = c5540o.f66037a;
                            if (!z11 || abstractC5527b.b()) {
                                i12 = c5540o.f66041e;
                            } else {
                                C5530e c5530eA = a(c5419y, abstractC5527b, this.f64348b);
                                if (c5530eA == null) {
                                    return;
                                }
                                boolean z12 = c5530eA.f65988c && j12 > 0;
                                i12 = c5530eA.f65990e;
                                z10 = z12;
                            }
                        } else {
                            i10 = 5000;
                            i11 = 0;
                            i12 = 100;
                        }
                        int iElapsedRealtime = -1;
                        if (kVar.o()) {
                            i14 = 0;
                        } else if (kVar.m()) {
                            i15 = -1;
                            i14 = 100;
                        } else {
                            Exception excJ = kVar.j();
                            if (excJ instanceof b) {
                                Status status = ((b) excJ).f62858a;
                                i13 = status.f52827a;
                                C5155b c5155b = status.f52830d;
                                if (c5155b != null) {
                                    i14 = i13;
                                    i15 = c5155b.f61141b;
                                }
                            } else {
                                i13 = 101;
                            }
                            i14 = i13;
                            i15 = -1;
                        }
                        if (z10) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f64351e);
                            j11 = jCurrentTimeMillis;
                            j10 = j12;
                        } else {
                            j10 = 0;
                            j11 = 0;
                        }
                        G g10 = new G(new C5536k(this.f64348b, i14, i15, j10, j11, null, null, i16, iElapsedRealtime), i11, i10, i12);
                        f fVar = c5400e.f64403H;
                        fVar.sendMessage(fVar.obtainMessage(18, g10));
                    }
                }
            }
        }
    }
}
