package p311p0;

import E1.M;
import O0.c;
import O1.j;
import O1.k;
import O1.n;
import S1.S;

/* JADX INFO: renamed from: p0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5633p implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f67652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f67653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f67654c = 0;

    public C5633p(c cVar, r rVar) {
        this.f67652a = cVar;
        this.f67653b = rVar;
    }

    @Override // S1.S
    public final long a(k kVar, long j10, n nVar, long j11) {
        long jA = this.f67653b.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.f67654c;
        }
        this.f67654c = jA;
        return j.d(j.d(kVar.c(), M.s(jA)), this.f67652a.a(j11, 0L, nVar));
    }
}
