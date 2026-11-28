package p355Qj;

import kotlin.coroutines.Continuation;
import p292Nj.C4111l;
import p376Rj.AbstractC5487b;
import p376Rj.AbstractC5489d;

/* JADX INFO: renamed from: Qj.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4887r0 extends AbstractC5489d<C4881o0<?>> {

    /* JADX INFO: renamed from: a */
    public long f16406a = -1;

    /* JADX INFO: renamed from: b */
    public C4111l f16407b;

    @Override // p376Rj.AbstractC5489d
    /* JADX INFO: renamed from: a */
    public final boolean mo7094a(AbstractC5487b abstractC5487b) {
        C4881o0 c4881o0 = (C4881o0) abstractC5487b;
        if (this.f16406a >= 0) {
            return false;
        }
        long j10 = c4881o0.f16346j;
        if (j10 < c4881o0.f16347k) {
            c4881o0.f16347k = j10;
        }
        this.f16406a = j10;
        return true;
    }

    @Override // p376Rj.AbstractC5489d
    /* JADX INFO: renamed from: b */
    public final Continuation[] mo7095b(AbstractC5487b abstractC5487b) {
        long j10 = this.f16406a;
        this.f16406a = -1L;
        this.f16407b = null;
        return ((C4881o0) abstractC5487b).m7123v(j10);
    }
}
