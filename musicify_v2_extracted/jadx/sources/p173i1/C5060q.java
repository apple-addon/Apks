package p173i1;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: i1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5060q extends CancellationException {
    public C5060q(long j10) {
        super("Timed out waiting for " + j10 + " ms");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(N.f59445a);
        return this;
    }
}
