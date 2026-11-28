package Nj;

import Gj.C1149a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R0<U, T extends U> extends Uj.u<T> implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13582e;

    public R0(long j10, Continuation<? super U> continuation) {
        super(continuation, continuation.getContext());
        this.f13582e = j10;
    }

    @Override // Nj.C1733x0
    public final String o0() {
        return super.o0() + "(timeMillis=" + this.f13582e + ')';
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Instruction removed from duplicated block: B:10:0x001f, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        String strJ;
        P pD = S.d(this.f13599c);
        T t9 = pD instanceof T ? (T) pD : null;
        long j10 = this.f13582e;
        if (t9 != null) {
            int i10 = Hj.a.f6551d;
            C1149a.v(j10, Hj.c.MILLISECONDS);
            strJ = t9.j();
            if (strJ == null) {
                strJ = "Timed out waiting for " + j10 + " ms";
            }
        } else {
            strJ = "Timed out waiting for " + j10 + " ms";
        }
        P(new Q0(strJ, this));
    }
}
