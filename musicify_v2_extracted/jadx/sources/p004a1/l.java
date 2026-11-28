package p004a1;

import Ei.N;
import O1.n;
import U0.f;
import V0.C2545k;
import V0.C2558y;
import V0.C2559z;
import V0.U;
import V0.r;
import X0.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f28672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2545k f28673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f28674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f28677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n f28678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f28679h;

    public l(U u9) {
        this.f28672a = u9;
        int i10 = C2558y.f23312j;
        this.f28675d = C2558y.f23311i;
        this.f28676e = 0L;
        this.f28677f = 9205357640488583168L;
        this.f28678g = n.Ltr;
        this.f28679h = 1.0f;
    }

    public abstract void a(e eVar, long j10, long j11, C2545k c2545k);

    public final void b(e eVar, C2559z c2559z, long j10, long j11, float f10, int i10) {
        U u9 = this.f28672a;
        C2559z c2559z2 = null;
        if (u9 instanceof U.a) {
            this.f28673b = ((U.a) u9).f23205a;
            this.f28676e = 0L;
        } else if (u9 instanceof U.c) {
            U.c cVar = (U.c) u9;
            if (N.f(cVar.f23207a)) {
                this.f28673b = null;
                this.f28676e = cVar.f23207a.f21753e;
            } else {
                this.f28673b = cVar.f23208b;
                this.f28676e = 0L;
            }
        } else {
            if (!(u9 instanceof U.b)) {
                throw new p020ai.n();
            }
            this.f28673b = null;
            this.f28676e = 0L;
        }
        if (c2559z != null) {
            c2559z2 = c2559z;
        } else if (j11 != 16) {
            r rVar = this.f28674c;
            if (rVar == null || !C2558y.c(this.f28675d, j11)) {
                rVar = new r(j11, 5);
                this.f28675d = j11;
                this.f28674c = rVar;
            }
            c2559z2 = rVar;
        }
        long j12 = this.f28677f;
        if (j12 == 9205357640488583168L || !f.a(j12, j10) || this.f28678g != eVar.getLayoutDirection() || this.f28679h != eVar.getDensity()) {
            a(eVar, j10, this.f28676e, this.f28673b);
            this.f28677f = j10;
            this.f28678g = eVar.getLayoutDirection();
            this.f28679h = eVar.getDensity();
        }
        c(eVar, this.f28676e, this.f28673b, f10, c2559z2, i10);
    }

    public abstract void c(e eVar, long j10, C2545k c2545k, float f10, C2559z c2559z, int i10);
}
