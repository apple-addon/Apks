package p268mh;

/* JADX INFO: renamed from: mh.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5517n {
    public static final void a(p268mh.C5514k r3, X0.c r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            if (r0 < r1) goto L20
            X0.a$b r4 = r4.E1()
            V0.x r4 = r4.a()
            android.graphics.Canvas r4 = V0.C2537c.b(r4)
            boolean r4 = r4.isHardwareAccelerated()
            if (r4 == 0) goto L20
            r4 = 1
            goto L21
        L20:
            r4 = r2
        L21:
            boolean r0 = p268mh.C5516m.e(r3)
            if (r0 == 0) goto L39
            if (r4 == 0) goto L39
            mh.a r4 = r3.f65586m0
            boolean r0 = r4 instanceof p268mh.F
            if (r0 == 0) goto L30
            goto L35
        L30:
            mh.F r4 = new mh.F
            r4.<init>(r3)
        L35:
            r3.v2(r4)
            return
        L39:
            if (r0 == 0) goto L6e
            mh.a r4 = r3.f65586m0
            boolean r0 = r4 instanceof p268mh.M
            if (r0 == 0) goto L42
            goto L68
        L42:
            mh.M$a r4 = p268mh.M.f65504h
            r4.getClass()
            boolean r4 = p268mh.M.f65505i
            r0 = 0
            if (r4 == 0) goto L67
            mh.M r4 = new mh.M     // Catch: java.lang.Throwable -> L52
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L52
            goto L57
        L52:
            r4 = move-exception
            ai.q$a r4 = p020ai.r.a(r4)
        L57:
            java.lang.Throwable r1 = p020ai.q.a(r4)
            if (r1 == 0) goto L5f
            p268mh.M.f65505i = r2
        L5f:
            boolean r1 = r4 instanceof ai.q.a
            if (r1 == 0) goto L64
            goto L65
        L64:
            r0 = r4
        L65:
            mh.M r0 = (p268mh.M) r0
        L67:
            r4 = r0
        L68:
            if (r4 == 0) goto L6e
            r3.v2(r4)
            return
        L6e:
            mh.a r4 = r3.f65586m0
            boolean r4 = r4 instanceof p268mh.V
            if (r4 != 0) goto L7c
            mh.V r4 = new mh.V
            r4.<init>(r3)
            r3.v2(r4)
        L7c:
            return
    }
}
