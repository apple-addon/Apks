package Qj;

import Nj.C1709l;
import Rj.AbstractC2044b;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends Rj.d<o0<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f16206a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1709l f16207b;

    @Override // Rj.d
    public final boolean a(AbstractC2044b abstractC2044b) {
        o0 o0Var = (o0) abstractC2044b;
        if (this.f16206a >= 0) {
            return false;
        }
        long j10 = o0Var.f16147j;
        if (j10 < o0Var.f16148k) {
            o0Var.f16148k = j10;
        }
        this.f16206a = j10;
        return true;
    }

    @Override // Rj.d
    public final Continuation[] b(AbstractC2044b abstractC2044b) {
        long j10 = this.f16206a;
        this.f16206a = -1L;
        this.f16207b = null;
        return ((o0) abstractC2044b).v(j10);
    }
}
