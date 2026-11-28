package p822q0;

import p112F3.C1255m;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p786o1.C21004i;

/* JADX INFO: renamed from: q0.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21743H implements InterfaceC6957C {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21745I f70654a;

    public C21743H(C21745I c21745i) {
        this.f70654a = c21745i;
    }

    @Override // p438V0.InterfaceC6957C
    /* JADX INFO: renamed from: a */
    public final long mo9332a() {
        C21745I c21745i = this.f70654a;
        long jMo9332a = c21745i.f70663V.mo9332a();
        if (jMo9332a != 16) {
            return jMo9332a;
        }
        C21820p0 c21820p0 = (C21820p0) C21004i.m27763a(c21745i, C21822q0.f70956a);
        if (c21820p0 != null) {
            long j10 = c21820p0.f70955a;
            if (j10 != 16) {
                return j10;
            }
        }
        long j11 = ((C7017y) C21004i.m27763a(c21745i, C21835x.f71034a)).f23614a;
        return (((C21817o) C21004i.m27763a(c21745i, C21819p.f70954a)).m28497d() || ((double) C1255m.m2179D(j11)) >= 0.5d) ? j11 : C7017y.f23608e;
    }
}
