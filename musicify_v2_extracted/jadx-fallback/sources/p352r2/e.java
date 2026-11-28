package p352r2;

import java.lang.Throwable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<R, E extends java.lang.Throwable> extends java.util.concurrent.atomic.AtomicBoolean implements android.os.OutcomeReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.C1709l f74667a;

    public e(Nj.C1709l r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f74667a = r2
            return
    }

    public final void onError(E r3) {
            r2 = this;
            r0 = 0
            r1 = 1
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L11
            Nj.l r2 = r2.f74667a
            ai.q$a r3 = p020ai.r.a(r3)
            r2.resumeWith(r3)
        L11:
            return
    }

    public final void onResult(R r3) {
            r2 = this;
            r0 = 0
            r1 = 1
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto Ld
            Nj.l r2 = r2.f74667a
            r2.resumeWith(r3)
        Ld:
            return
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContinuationOutcomeReceiver(outcomeReceived = "
            r0.<init>(r1)
            boolean r2 = r2.get()
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
