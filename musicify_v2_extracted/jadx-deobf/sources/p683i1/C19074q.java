package p683i1;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: i1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19074q extends CancellationException {
    public C19074q(long j10) {
        super("Timed out waiting for " + j10 + " ms");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(C19052N.f61007a);
        return this;
    }
}
