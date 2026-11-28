package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class D extends com.google.android.gms.common.api.internal.BasePendingResult {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p082de.B f56747n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f56748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p082de.C4929h f56749p;

    public D(p082de.C4929h r1, boolean r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f56749p = r1
            r1 = 0
            r0.<init>(r1)
            r0.f56748o = r2
            return
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p227ke.k d(com.google.android.gms.common.api.Status r2) {
            r1 = this;
            de.C r0 = new de.C
            r0.<init>(r1, r2)
            return r0
    }

    public abstract void l() throws p146ge.p;

    public final p146ge.r m() {
            r1 = this;
            de.B r0 = r1.f56747n
            if (r0 != 0) goto Lb
            de.B r0 = new de.B
            r0.<init>(r1)
            r1.f56747n = r0
        Lb:
            de.B r1 = r1.f56747n
            return r1
    }

    public final void n() {
            r3 = this;
            boolean r0 = r3.f56748o
            if (r0 != 0) goto L32
            de.h r0 = r3.f56749p
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.f56839h
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r1.next()
            de.h$b r2 = (p082de.C4929h.b) r2
            r2.d()
            goto Lc
        L1c:
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f56840j
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            de.h$a r1 = (p082de.C4929h.a) r1
            r1.onSendingRemoteMediaRequest()
            goto L22
        L32:
            de.h r0 = r3.f56749p     // Catch: p146ge.p -> L3f
            java.lang.Object r0 = r0.f56832a     // Catch: p146ge.p -> L3f
            monitor-enter(r0)     // Catch: p146ge.p -> L3f
            r3.l()     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            return
        L3c:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r1     // Catch: p146ge.p -> L3f
        L3f:
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 0
            r2 = 2100(0x834, float:2.943E-42)
            r0.<init>(r2, r1, r1, r1)
            de.C r1 = new de.C
            r1.<init>(r3, r0)
            r3.g(r1)
            return
    }
}
