package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.B3 f17443a;

    public J3(Re.B3 r1) {
            r0 = this;
            r0.<init>()
            r0.f17443a = r1
            return
    }

    public final void a() {
            r5 = this;
            Re.B3 r0 = r5.f17443a
            r0.g()
            Re.x0 r1 = r0.d()
            Re.R0 r2 = r0.f18141a
            se.a r3 = r2.f17572H
            r3.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            boolean r1 = r1.m(r3)
            if (r1 == 0) goto L49
            Re.x0 r1 = r0.d()
            Re.w0 r1 = r1.f18206y
            r3 = 1
            r1.a(r3)
            android.app.ActivityManager$RunningAppProcessInfo r1 = new android.app.ActivityManager$RunningAppProcessInfo
            r1.<init>()
            android.app.ActivityManager.getMyMemoryState(r1)
            int r1 = r1.importance
            r3 = 100
            if (r1 != r3) goto L49
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Detected application was in foreground"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            se.a r0 = r2.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            r5.c(r0)
        L49:
            return
    }

    public final void b(long r4) {
            r3 = this;
            Re.B3 r0 = r3.f17443a
            r0.g()
            r0.p()
            Re.x0 r1 = r0.d()
            boolean r1 = r1.m(r4)
            if (r1 == 0) goto L25
            Re.x0 r1 = r0.d()
            Re.w0 r1 = r1.f18206y
            r2 = 1
            r1.a(r2)
            Re.R0 r1 = r0.f18141a
            Re.b0 r1 = r1.o()
            r1.r()
        L25:
            Re.x0 r1 = r0.d()
            Re.y0 r1 = r1.f18187Q
            r1.b(r4)
            Re.x0 r0 = r0.d()
            Re.w0 r0 = r0.f18206y
            boolean r0 = r0.b()
            if (r0 == 0) goto L3d
            r3.c(r4)
        L3d:
            return
    }

    public final void c(long r10) {
            r9 = this;
            Re.B3 r6 = r9.f17443a
            r6.g()
            Re.R0 r0 = r6.f18141a
            boolean r3 = r0.i()
            if (r3 != 0) goto Lf
            goto L8f
        Lf:
            Re.x0 r3 = r6.d()
            Re.y0 r3 = r3.f18187Q
            r3.b(r10)
            se.a r0 = r0.f17572H
            r0.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            Re.m0 r0 = r6.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            Re.o0 r0 = r0.f17987H
            java.lang.String r4 = "Session started, time"
            r0.a(r3, r4)
            r3 = 1000(0x3e8, double:4.94E-321)
            long r7 = r10 / r3
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            Re.I1 r0 = r6.h()
            java.lang.String r4 = "auto"
            java.lang.String r5 = "_sid"
            r1 = r10
            r0.q(r1, r3, r4, r5)
            Re.x0 r0 = r6.d()
            Re.y0 r0 = r0.f18188T
            r0.b(r7)
            Re.x0 r0 = r6.d()
            Re.w0 r0 = r0.f18206y
            r1 = 0
            r0.a(r1)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "_sid"
            r3.putLong(r0, r7)
            Re.I1 r0 = r6.h()
            java.lang.String r4 = "auto"
            java.lang.String r5 = "_s"
            r1 = r10
            r0.p(r1, r3, r4, r5)
            Re.x0 r0 = r6.d()
            Re.A0 r0 = r0.f18193Y
            java.lang.String r0 = r0.a()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L8f
            java.lang.String r1 = "_ffr"
            android.os.Bundle r3 = F9.g.d(r1, r0)
            Re.I1 r0 = r6.h()
            java.lang.String r4 = "auto"
            java.lang.String r5 = "_ssr"
            r1 = r10
            r0.p(r1, r3, r4, r5)
        L8f:
            return
    }
}
