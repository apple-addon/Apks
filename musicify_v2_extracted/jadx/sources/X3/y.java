package X3;

import C3.C1007z;
import C3.T;
import C3.d0;
import I3.C1290k;
import J4.P1;
import android.os.SystemClock;
import java.util.NoSuchElementException;
import p509z3.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2711e.a f25770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f25771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o.a f25772c = new o.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T<W> f25773d = new T<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T<Long> f25774e = new T<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1007z f25775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f25776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f25777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f25778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f25779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public W f25780k;
    public long l;

    public y(C2711e.a aVar, o oVar, p pVar) {
        this.f25770a = aVar;
        this.f25771b = oVar;
        this.f25776g = pVar;
        C1007z c1007z = new C1007z();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        c1007z.f1835a = 0;
        c1007z.f1836b = -1;
        c1007z.f1837c = 0;
        c1007z.f1838d = new long[iHighestOneBit];
        c1007z.f1839e = iHighestOneBit - 1;
        this.f25775f = c1007z;
        this.f25777h = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25780k = W.f86688d;
        this.f25778i = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25779j = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public final void a(long j10, long j11) throws C1290k {
        while (true) {
            C1007z c1007z = this.f25775f;
            int i10 = c1007z.f1837c;
            if (i10 == 0) {
                return;
            }
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            long j12 = c1007z.f1838d[c1007z.f1835a];
            Long lF = this.f25774e.f(j12);
            o oVar = this.f25771b;
            if (lF != null && lF.longValue() != this.l) {
                this.l = lF.longValue();
                oVar.e(2);
            }
            long j13 = this.l;
            o.a aVar = this.f25772c;
            int iA = this.f25771b.a(j12, j10, j11, j13, false, false, aVar);
            if (iA != 5 && iA != 4) {
                this.f25776g.a(j12, aVar.f25739a);
            }
            C2711e.a aVar2 = this.f25770a;
            C2711e c2711e = C2711e.this;
            if (iA == 0 || iA == 1) {
                this.f25778i = j12;
                boolean z10 = iA == 0;
                long jA = c1007z.a();
                W wF = this.f25773d.f(jA);
                if (wF != null && !wF.equals(W.f86688d) && !wF.equals(this.f25780k)) {
                    this.f25780k = wF;
                    z3.r.a aVar3 = new z3.r.a();
                    aVar3.f86966u = wF.f86692a;
                    aVar3.f86967v = wF.f86693b;
                    aVar3.f86959n = p509z3.A.n("video/raw");
                    aVar2.f25590a = new p509z3.r(aVar3);
                    c2711e.f25588i.execute(new P1(aVar2, 2, wF));
                }
                long jNanoTime = z10 ? System.nanoTime() : aVar.f25740b;
                boolean z11 = oVar.f25729e != 3;
                oVar.f25729e = 3;
                oVar.l.getClass();
                oVar.f25731g = d0.N(SystemClock.elapsedRealtime());
                if (z11 && c2711e.f25584e != null) {
                    c2711e.f25588i.execute(new A3.a(aVar2, 2));
                }
                p509z3.r rVar = aVar2.f25590a;
                c2711e.f25589j.a(jA, jNanoTime, rVar == null ? new p509z3.r(new z3.r.a()) : rVar, null);
                ((J.b) c2711e.f25583d.remove()).a(jNanoTime);
            } else if (iA == 2 || iA == 3) {
                this.f25778i = j12;
                c1007z.a();
                c2711e.f25588i.execute(new A3.b(aVar2, 3));
                ((J.b) c2711e.f25583d.remove()).b();
            } else {
                if (iA != 4) {
                    if (iA != 5) {
                        throw new IllegalStateException(String.valueOf(iA));
                    }
                    return;
                }
                this.f25778i = j12;
            }
        }
    }
}
