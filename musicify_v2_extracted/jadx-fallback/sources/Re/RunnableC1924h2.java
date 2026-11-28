package Re;

/* JADX INFO: renamed from: Re.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1924h2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f17852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17853b;

    public RunnableC1924h2(Re.I1 r1, android.os.Bundle r2) {
            r0 = this;
            r0.<init>()
            r0.f17852a = r2
            r0.f17853b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r25 = this;
            r0 = r25
            java.lang.String r1 = "app_id"
            Re.I1 r2 = r0.f17853b
            r2.g()
            r2.n()
            android.os.Bundle r0 = r0.f17852a
            java.lang.String r3 = "name"
            java.lang.String r8 = r0.getString(r3)
            java.lang.String r3 = "origin"
            java.lang.String r12 = r0.getString(r3)
            p283ne.C5538m.e(r8)
            p283ne.C5538m.e(r12)
            java.lang.String r3 = "value"
            java.lang.Object r4 = r0.get(r3)
            p283ne.C5538m.h(r4)
            Re.R0 r10 = r2.f18141a
            boolean r4 = r10.i()
            if (r4 != 0) goto L3d
            Re.m0 r0 = r2.j()
            java.lang.String r1 = "Conditional property not set since app measurement is disabled"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            return
        L3d:
            Re.i4 r4 = new Re.i4
            java.lang.String r5 = "triggered_timestamp"
            long r5 = r0.getLong(r5)
            java.lang.Object r7 = r0.get(r3)
            r9 = r12
            r4.<init>(r5, r7, r8, r9)
            Re.o4 r9 = r2.e()     // Catch: java.lang.IllegalArgumentException -> Lcb
            r0.getString(r1)     // Catch: java.lang.IllegalArgumentException -> Lcb
            java.lang.String r3 = "triggered_event_name"
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.IllegalArgumentException -> Lcb
            java.lang.String r5 = "triggered_event_params"
            android.os.Bundle r11 = r0.getBundle(r5)     // Catch: java.lang.IllegalArgumentException -> Lcb
            r13 = 0
            r15 = 1
            r24 = r10
            r10 = r3
            r3 = r24
            Re.G r20 = r9.r(r10, r11, r12, r13, r15)     // Catch: java.lang.IllegalArgumentException -> Lcb
            Re.o4 r9 = r2.e()     // Catch: java.lang.IllegalArgumentException -> Lcb
            r0.getString(r1)     // Catch: java.lang.IllegalArgumentException -> Lcb
            java.lang.String r5 = "timed_out_event_name"
            java.lang.String r10 = r0.getString(r5)     // Catch: java.lang.IllegalArgumentException -> Lcb
            java.lang.String r5 = "timed_out_event_params"
            android.os.Bundle r11 = r0.getBundle(r5)     // Catch: java.lang.IllegalArgumentException -> Lcb
            r13 = 0
            r15 = 1
            Re.G r17 = r9.r(r10, r11, r12, r13, r15)     // Catch: java.lang.IllegalArgumentException -> Lcb
            Re.o4 r9 = r2.e()     // Catch: java.lang.IllegalArgumentException -> Lcb
            r0.getString(r1)     // Catch: java.lang.IllegalArgumentException -> Lcb
            java.lang.String r2 = "expired_event_name"
            java.lang.String r10 = r0.getString(r2)     // Catch: java.lang.IllegalArgumentException -> Lcb
            java.lang.String r2 = "expired_event_params"
            android.os.Bundle r11 = r0.getBundle(r2)     // Catch: java.lang.IllegalArgumentException -> Lcb
            r13 = 0
            r15 = 1
            Re.G r23 = r9.r(r10, r11, r12, r13, r15)     // Catch: java.lang.IllegalArgumentException -> Lcb
            Re.i r9 = new Re.i
            java.lang.String r10 = r0.getString(r1)
            java.lang.String r1 = "creation_timestamp"
            long r13 = r0.getLong(r1)
            java.lang.String r1 = "trigger_event_name"
            java.lang.String r16 = r0.getString(r1)
            java.lang.String r1 = "trigger_timeout"
            long r18 = r0.getLong(r1)
            java.lang.String r1 = "time_to_live"
            long r21 = r0.getLong(r1)
            r15 = 0
            r11 = r12
            r12 = r4
            r9.<init>(r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r23)
            Re.K2 r0 = r3.s()
            r0.p(r9)
        Lcb:
            return
    }
}
