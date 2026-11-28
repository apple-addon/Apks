package p446w0;

import V0.C;
import V0.C2558y;
import p291o1.C5567i;

/* JADX INFO: renamed from: w0.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6520w1 implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6527x1 f79897a;

    public C6520w1(C6527x1 c6527x1) {
        this.f79897a = c6527x1;
    }

    @Override // V0.C
    public final long a() {
        C6527x1 c6527x1 = this.f79897a;
        long jA = c6527x1.f79960V.a();
        if (jA != 16) {
            return jA;
        }
        A3 a10 = (A3) C5567i.a(c6527x1, C3.f78021a);
        if (a10 != null) {
            long j10 = a10.f77945a;
            if (j10 != 16) {
                return j10;
            }
        }
        return ((C2558y) C5567i.a(c6527x1, C6519w0.f79895a)).f23313a;
    }
}
