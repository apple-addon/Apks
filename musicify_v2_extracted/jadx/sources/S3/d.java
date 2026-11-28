package S3;

import F3.f;
import F3.n;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f19115j;

    public d(f fVar, n nVar, r rVar, int i10, Object obj, long j10, long j11, long j12) {
        super(fVar, nVar, 1, rVar, i10, obj, j10, j11);
        this.f19115j = j12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" ");
        n nVar = this.f19105b;
        sb2.append(nVar.f3764f);
        sb2.append("-");
        sb2.append(nVar.f3765g);
        return sb2.toString();
    }
}
