package Re;

/* JADX INFO: renamed from: Re.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1939k2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f17923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17924b;

    public RunnableC1939k2(Re.I1 r1, android.os.Bundle r2) {
            r0 = this;
            r0.<init>()
            r0.f17923a = r2
            r0.f17924b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r20 = this;
            r0 = r20
            java.lang.String r1 = "creation_timestamp"
            java.lang.String r2 = "app_id"
            Re.I1 r3 = r0.f17924b
            r3.g()
            r3.n()
            android.os.Bundle r0 = r0.f17923a
            java.lang.String r4 = "name"
            java.lang.String r9 = r0.getString(r4)
            p283ne.C5538m.e(r9)
            Re.R0 r4 = r3.f18141a
            boolean r5 = r4.i()
            if (r5 != 0) goto L2d
            Re.m0 r0 = r3.j()
            java.lang.String r1 = "Conditional property not cleared since app measurement is disabled"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            return
        L2d:
            Re.i4 r5 = new Re.i4
            r6 = 0
            r8 = 0
            java.lang.String r10 = ""
            r5.<init>(r6, r8, r9, r10)
            Re.o4 r6 = r3.e()     // Catch: java.lang.IllegalArgumentException -> L87
            r0.getString(r2)     // Catch: java.lang.IllegalArgumentException -> L87
            java.lang.String r3 = "expired_event_name"
            java.lang.String r7 = r0.getString(r3)     // Catch: java.lang.IllegalArgumentException -> L87
            java.lang.String r3 = "expired_event_params"
            android.os.Bundle r8 = r0.getBundle(r3)     // Catch: java.lang.IllegalArgumentException -> L87
            java.lang.String r9 = ""
            long r10 = r0.getLong(r1)     // Catch: java.lang.IllegalArgumentException -> L87
            r12 = 1
            Re.G r19 = r6.r(r7, r8, r9, r10, r12)     // Catch: java.lang.IllegalArgumentException -> L87
            r8 = r5
            Re.i r5 = new Re.i
            java.lang.String r6 = r0.getString(r2)
            long r9 = r0.getLong(r1)
            java.lang.String r1 = "active"
            boolean r11 = r0.getBoolean(r1)
            java.lang.String r1 = "trigger_event_name"
            java.lang.String r12 = r0.getString(r1)
            java.lang.String r1 = "trigger_timeout"
            long r14 = r0.getLong(r1)
            java.lang.String r1 = "time_to_live"
            long r17 = r0.getLong(r1)
            r16 = 0
            java.lang.String r7 = ""
            r13 = 0
            r5.<init>(r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r19)
            Re.K2 r0 = r4.s()
            r0.p(r5)
        L87:
            return
    }
}
