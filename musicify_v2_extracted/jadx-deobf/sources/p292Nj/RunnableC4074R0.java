package p292Nj;

import kotlin.coroutines.Continuation;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p436Uj.C6894u;

/* JADX INFO: renamed from: Nj.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4074R0<U, T extends U> extends C6894u<T> implements Runnable {

    /* JADX INFO: renamed from: e */
    public final long f13756e;

    public RunnableC4074R0(long j10, Continuation<? super U> continuation) {
        super(continuation, continuation.getContext());
        this.f13756e = j10;
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: o0 */
    public final String mo6176o0() {
        return super.mo6176o0() + "(timeMillis=" + this.f13756e + ')';
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Instruction removed from duplicated block: B:10:0x001f, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        String strM6186j;
        InterfaceC4070P interfaceC4070PM6180d = C4075S.m6180d(this.f13773c);
        InterfaceC4077T interfaceC4077T = interfaceC4070PM6180d instanceof InterfaceC4077T ? (InterfaceC4077T) interfaceC4070PM6180d : null;
        long j10 = this.f13756e;
        if (interfaceC4077T != null) {
            int i10 = C2035a.f6615d;
            C1710a.m2908v(j10, EnumC2037c.MILLISECONDS);
            strM6186j = interfaceC4077T.m6186j();
            if (strM6186j == null) {
                strM6186j = "Timed out waiting for " + j10 + " ms";
            }
        } else {
            strM6186j = "Timed out waiting for " + j10 + " ms";
        }
        m6279P(new C4073Q0(strM6186j, this));
    }
}
