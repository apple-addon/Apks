package p843r2;

import ai.C8541r;
import android.p554os.OutcomeReceiver;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import p292Nj.C4111l;

/* JADX INFO: renamed from: r2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22904e<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    public final C4111l f76385a;

    public C22904e(C4111l c4111l) {
        super(false);
        this.f76385a = c4111l;
    }

    public final void onError(E e10) {
        if (compareAndSet(false, true)) {
            this.f76385a.resumeWith(C8541r.m11033a(e10));
        }
    }

    public final void onResult(R r10) {
        if (compareAndSet(false, true)) {
            this.f76385a.resumeWith(r10);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
