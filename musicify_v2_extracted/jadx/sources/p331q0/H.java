package p331q0;

import F3.m;
import V0.C;
import V0.C2558y;
import p291o1.C5567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f68957a;

    public H(I i10) {
        this.f68957a = i10;
    }

    @Override // V0.C
    public final long a() {
        I i10 = this.f68957a;
        long jA = i10.f68966V.a();
        if (jA != 16) {
            return jA;
        }
        C5778p0 c5778p0 = (C5778p0) C5567i.a(i10, C5780q0.f69255a);
        if (c5778p0 != null) {
            long j10 = c5778p0.f69254a;
            if (j10 != 16) {
                return j10;
            }
        }
        long j11 = ((C2558y) C5567i.a(i10, C5792x.f69329a)).f23313a;
        return (((C5775o) C5567i.a(i10, C5777p.f69253a)).d() || ((double) m.D(j11)) >= 0.5d) ? j11 : C2558y.f23307e;
    }
}
