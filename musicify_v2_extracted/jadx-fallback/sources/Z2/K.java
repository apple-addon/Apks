package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {
    @android.annotation.SuppressLint({"VisibleForTests"})
    public static final void a(android.content.BroadcastReceiver r2, Nj.C r3, p308oi.p r4) {
            java.util.concurrent.atomic.AtomicBoolean r0 = Z2.W.f27690a
            boolean r0 = r0.get()
            if (r0 != 0) goto L1b
            Uj.d r3 = Nj.H.a(r3)
            android.content.BroadcastReceiver$PendingResult r2 = r2.goAsync()
            Z2.J r0 = new Z2.J
            r1 = 0
            r0.<init>(r3, r2, r4, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
        L1b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "goAsync must never be called when the AsyncRequestWorker is meant to be used"
            r2.<init>(r3)
            throw r2
    }
}
