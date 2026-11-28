package G4;

import C3.C1005x;
import J3.C1365w;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements InterfaceC1144l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.M f4925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4926c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4929f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4924a = new C3.K(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4927d = com.google.android.exoplayer2.C.TIME_UNSET;

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        this.f4925b.getClass();
        if (this.f4926c) {
            int iA = k10.a();
            int i10 = this.f4929f;
            if (i10 < 10) {
                int iMin = Math.min(iA, 10 - i10);
                byte[] bArr = k10.f1638a;
                int i11 = k10.f1639b;
                C3.K k11 = this.f4924a;
                System.arraycopy(bArr, i11, k11.f1638a, this.f4929f, iMin);
                if (this.f4929f + iMin == 10) {
                    k11.N(0);
                    if (73 != k11.A() || 68 != k11.A() || 51 != k11.A()) {
                        C1005x.g("Discarding invalid ID3 tag");
                        this.f4926c = false;
                        return;
                    } else {
                        k11.O(3);
                        this.f4928e = k11.z() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f4928e - this.f4929f);
            this.f4925b.b(iMin2, k10);
            this.f4929f += iMin2;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
        int i10;
        this.f4925b.getClass();
        if (this.f4926c && (i10 = this.f4928e) != 0 && this.f4929f == i10) {
            F3.m.y(this.f4927d != com.google.android.exoplayer2.C.TIME_UNSET);
            this.f4925b.e(this.f4927d, 1, this.f4928e, 0, null);
            this.f4926c = false;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 5);
        this.f4925b = mTrack;
        z3.r.a aVar = new z3.r.a();
        cVar.b();
        aVar.f86947a = cVar.f4711e;
        aVar.f86958m = p509z3.A.n("video/mp2t");
        aVar.f86959n = p509z3.A.n(MimeTypes.APPLICATION_ID3);
        C1365w.a(aVar, mTrack);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f4926c = true;
        this.f4927d = j10;
        this.f4928e = 0;
        this.f4929f = 0;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4926c = false;
        this.f4927d = com.google.android.exoplayer2.C.TIME_UNSET;
    }
}
