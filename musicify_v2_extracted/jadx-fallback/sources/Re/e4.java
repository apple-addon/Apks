package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e4 extends Re.AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.c4 f17820e;

    public e4(Re.c4 r1, Re.InterfaceC1997w1 r2) {
            r0 = this;
            r0.f17820e = r1
            r0.<init>(r2)
            return
    }

    @Override // Re.AbstractC1990v
    public final void c() {
            r4 = this;
            Re.c4 r4 = r4.f17820e
            Re.O0 r0 = r4.k()
            r0.g()
            java.util.LinkedList r0 = r4.f17748Q
            java.lang.Object r0 = r0.pollFirst()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L55
            se.a r1 = r4.b()
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            r4.f17776k0 = r1
            Re.m0 r1 = r4.j()
            java.lang.String r2 = "Sending trigger URI notification to app"
            Re.o0 r1 = r1.f17987H
            r1.a(r0, r2)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r2 = "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"
            r1.setAction(r2)
            r1.setPackage(r0)
            Re.R0 r0 = r4.f17778x
            android.content.Context r0 = r0.f17583a
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 >= r3) goto L46
            r0.sendBroadcast(r1)
            goto L55
        L46:
            android.app.BroadcastOptions r2 = p104ee.l.a()
            android.app.BroadcastOptions r2 = p104ee.m.a(r2)
            android.os.Bundle r2 = p104ee.n.a(r2)
            p104ee.o.b(r0, r1, r2)
        L55:
            r4.J()
            return
    }
}
