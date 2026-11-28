package p920w0;

import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p786o1.C21004i;

/* JADX INFO: renamed from: w0.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24216w1 implements InterfaceC6957C {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24223x1 f81716a;

    public C24216w1(C24223x1 c24223x1) {
        this.f81716a = c24223x1;
    }

    @Override // p438V0.InterfaceC6957C
    /* JADX INFO: renamed from: a */
    public final long mo9332a() {
        C24223x1 c24223x1 = this.f81716a;
        long jMo9332a = c24223x1.f81781V.mo9332a();
        if (jMo9332a != 16) {
            return jMo9332a;
        }
        C23868A3 c23868a3 = (C23868A3) C21004i.m27763a(c24223x1, C23882C3.f79788a);
        if (c23868a3 != null) {
            long j10 = c23868a3.f79710a;
            if (j10 != 16) {
                return j10;
            }
        }
        return ((C7017y) C21004i.m27763a(c24223x1, C24215w0.f81714a)).f23614a;
    }
}
