package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends p245le.C5415u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p227ke.f f64344b;

    public D(p227ke.f r1) {
            r0 = this;
            r0.<init>()
            r0.f64344b = r1
            return
    }

    public final com.google.android.gms.common.api.internal.a a(p016ae.l r5) {
            r4 = this;
            ke.f r4 = r4.f64344b
            r4.getClass()
            boolean r0 = r5.l
            r1 = 1
            if (r0 != 0) goto L1a
            le.d0 r0 = com.google.android.gms.common.api.internal.BasePendingResult.f52831m
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L19
            goto L1a
        L19:
            r1 = 0
        L1a:
            r5.l = r1
            le.e r0 = r4.f62877k
            r0.getClass()
            le.U r1 = new le.U
            r1.<init>(r5)
            java.util.concurrent.atomic.AtomicInteger r2 = r0.f64413j
            le.I r3 = new le.I
            int r2 = r2.get()
            r3.<init>(r1, r2, r4)
            Ge.f r4 = r0.f64403H
            r0 = 4
            android.os.Message r0 = r4.obtainMessage(r0, r3)
            r4.sendMessage(r0)
            return r5
    }
}
