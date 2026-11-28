package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p146ge.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p082de.D f56745a;

    public B(p082de.D r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f56745a = r1
            return
    }

    @Override // p146ge.r
    public final void a(java.lang.String r13, long r14, int r16, G.b r17, long r18, long r20) {
            r12 = this;
            de.D r12 = r12.f56745a
            r0 = 0
            de.E r1 = new de.E     // Catch: java.lang.IllegalStateException -> L13
            com.google.android.gms.common.api.Status r2 = new com.google.android.gms.common.api.Status     // Catch: java.lang.IllegalStateException -> L13
            r7 = r16
            r2.<init>(r7, r0, r0, r0)     // Catch: java.lang.IllegalStateException -> L15
            r1.<init>(r2)     // Catch: java.lang.IllegalStateException -> L15
            r12.g(r1)     // Catch: java.lang.IllegalStateException -> L15
            goto L1f
        L13:
            r7 = r16
        L15:
            ge.b r0 = p082de.C4929h.f56831x
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Result already set when calling onRequestCompleted"
            r0.c(r2, r1)
        L1f:
            de.h r12 = r12.f56749p
            java.util.concurrent.CopyOnWriteArrayList r12 = r12.f56840j
            java.util.Iterator r12 = r12.iterator()
        L27:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r12.next()
            r3 = r0
            de.h$a r3 = (p082de.C4929h.a) r3
            r4 = r13
            r5 = r14
            r8 = r18
            r10 = r20
            r3.zza(r4, r5, r7, r8, r10)
            r7 = r16
            goto L27
        L40:
            return
    }

    @Override // p146ge.r
    public final void b(java.lang.String r11, long r12, long r14, long r16) {
            r10 = this;
            de.D r10 = r10.f56745a
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status     // Catch: java.lang.IllegalStateException -> L13
            r1 = 0
            r2 = 2103(0x837, float:2.947E-42)
            r0.<init>(r2, r1, r1, r1)     // Catch: java.lang.IllegalStateException -> L13
            de.C r1 = new de.C     // Catch: java.lang.IllegalStateException -> L13
            r1.<init>(r10, r0)     // Catch: java.lang.IllegalStateException -> L13
            r10.g(r1)     // Catch: java.lang.IllegalStateException -> L13
            goto L1d
        L13:
            ge.b r0 = p082de.C4929h.f56831x
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "Result already set when calling onRequestReplaced"
            r0.c(r2, r1)
        L1d:
            de.h r10 = r10.f56749p
            java.util.concurrent.CopyOnWriteArrayList r10 = r10.f56840j
            java.util.Iterator r10 = r10.iterator()
        L25:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r10.next()
            r1 = r0
            de.h$a r1 = (p082de.C4929h.a) r1
            r5 = 2103(0x837, float:2.947E-42)
            r2 = r11
            r3 = r12
            r6 = r14
            r8 = r16
            r1.zza(r2, r3, r5, r6, r8)
            goto L25
        L3d:
            return
    }
}
