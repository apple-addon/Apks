package p233l0;

import C4.f;
import Y.d;
import com.apple.android.music.library3.N0;
import p252m1.A;
import p506z0.C0;
import p506z0.C7004v0;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i1 f63316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i1 f63317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f63318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f63319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f63320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f63321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f63322g;

    public l1() {
        i1 i1Var = new i1();
        this.f63316a = i1Var;
        this.f63317b = i1Var;
        C7004v0 c7004v0 = C7004v0.f86196a;
        this.f63318c = new C0(null, c7004v0);
        this.f63319d = new C0(null, c7004v0);
        this.f63320e = new C0(null, c7004v0);
        this.f63321f = f.h(new O1.f(0));
        this.f63322g = new d();
    }

    public final long a(long j10) {
        U0.d dVarN;
        A aE = e();
        U0.d dVar = U0.d.f21744e;
        if (aE != null) {
            if (aE.b()) {
                A aB = b();
                dVarN = aB != null ? aB.N(aE, true) : null;
            } else {
                dVarN = dVar;
            }
            if (dVarN != null) {
                dVar = dVarN;
            }
        }
        return N0.e(j10, dVar);
    }

    public final A b() {
        return (A) this.f63320e.getValue();
    }

    public final Q c() {
        return (Q) this.f63317b.getValue();
    }

    public final int d(long j10, boolean z10) {
        Q qC = c();
        if (qC == null) {
            return -1;
        }
        if (z10) {
            j10 = a(j10);
        }
        return qC.f86314b.g(N0.f(this, j10));
    }

    public final A e() {
        return (A) this.f63318c.getValue();
    }

    public final boolean f(long j10) {
        Q qC = c();
        if (qC == null) {
            return false;
        }
        long jF = N0.f(this, a(j10));
        int iE = qC.f86314b.e(Float.intBitsToFloat((int) (4294967295L & jF)));
        int i10 = (int) (jF >> 32);
        return Float.intBitsToFloat(i10) >= qC.f(iE) && Float.intBitsToFloat(i10) <= qC.g(iE);
    }
}
