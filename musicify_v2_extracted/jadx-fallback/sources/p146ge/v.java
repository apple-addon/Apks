package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p146ge.C4993b f58823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f58824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p082de.C4944x f58825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List f58826d;

    public v(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            p146ge.C4992a.c(r3)
            r2.f58824b = r3
            ge.b r3 = new ge.b
            java.lang.String r0 = "MediaControlChannel"
            r1 = 0
            r3.<init>(r0, r1)
            r2.f58823a = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r3 = java.util.Collections.synchronizedList(r3)
            r2.f58826d = r3
            return
    }

    public final void a(p146ge.t r1) {
            r0 = this;
            java.util.List r0 = r0.f58826d
            r0.add(r1)
            return
    }

    public final void b(long r5, java.lang.String r7) throws java.lang.IllegalStateException {
            r4 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[]{r7, r0}
            ge.b r1 = r4.f58823a
            r1.getClass()
            java.lang.String r2 = android.os.Build.TYPE
            java.lang.String r3 = "user"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L26
            boolean r2 = r1.f58771b
            if (r2 == 0) goto L26
            java.lang.String r2 = r1.f58770a
            r3 = 2
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L26
            java.lang.String r2 = "Sending text message: %s to: %s"
            r1.c(r2, r0)
        L26:
            de.x r0 = r4.f58825c
            if (r0 != 0) goto L33
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "Attempt to send text message without a sink"
            r1.c(r5, r4)
            return
        L33:
            be.Q r1 = r0.f56865a
            if (r1 == 0) goto L46
            java.lang.String r4 = r4.f58824b
            Ve.F r4 = r1.l(r4, r7)
            de.w r7 = new de.w
            r7.<init>(r0, r5)
            r4.d(r7)
            return
        L46:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Device is not connected"
            r4.<init>(r5)
            throw r4
    }

    public final long c() {
            r2 = this;
            de.x r0 = r2.f58825c
            if (r0 != 0) goto L11
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            ge.b r2 = r2.f58823a
            java.lang.String r1 = "Attempt to generate requestId without a sink"
            r2.c(r1, r0)
            r0 = 0
            return r0
        L11:
            java.util.concurrent.atomic.AtomicLong r2 = r0.f56866b
            long r0 = r2.getAndIncrement()
            return r0
    }
}
