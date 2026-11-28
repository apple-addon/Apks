package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements p195j3.InterfaceC5091k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<? extends androidx.work.c> f60106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p195j3.l f60107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j3.K.a f60108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zj.c f60109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p195j3.q f60110e;

    public r() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public r(int r3) {
            r2 = this;
            j3.l r3 = new j3.l
            r0 = 0
            r3.<init>(r0)
            j3.K$a r0 = p195j3.K.f60041a
            r2.<init>()
            java.lang.Class<androidx.glance.session.SessionWorker> r1 = androidx.glance.session.SessionWorker.class
            r2.f60106a = r1
            r2.f60107b = r3
            r2.f60108c = r0
            Zj.c r3 = Zj.d.a()
            r2.f60109d = r3
            j3.q r3 = new j3.q
            r3.<init>(r2)
            r2.f60110e = r3
            return
    }

    public static java.lang.Object b(p195j3.r r7, p308oi.p r8, p150gi.c r9) {
            boolean r0 = r9 instanceof p195j3.m
            if (r0 == 0) goto L13
            r0 = r9
            j3.m r0 = (p195j3.m) r0
            int r1 = r0.f60092f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60092f = r1
            goto L18
        L13:
            j3.m r0 = new j3.m
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f60090d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60092f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.f60087a
            Zj.a r7 = (Zj.a) r7
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L6f
        L2f:
            r8 = move-exception
            goto L75
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            Zj.c r7 = r0.f60089c
            oi.p r8 = r0.f60088b
            java.lang.Object r2 = r0.f60087a
            j3.r r2 = (p195j3.r) r2
            p020ai.r.b(r9)
            r9 = r7
            r7 = r2
            goto L5b
        L47:
            p020ai.r.b(r9)
            Zj.c r9 = r7.f60109d
            r0.f60087a = r7
            r0.f60088b = r8
            r0.f60089c = r9
            r0.f60092f = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L5b
            goto L6b
        L5b:
            j3.q r7 = r7.f60110e     // Catch: java.lang.Throwable -> L73
            r0.f60087a = r9     // Catch: java.lang.Throwable -> L73
            r0.f60088b = r5     // Catch: java.lang.Throwable -> L73
            r0.f60089c = r5     // Catch: java.lang.Throwable -> L73
            r0.f60092f = r3     // Catch: java.lang.Throwable -> L73
            java.lang.Object r7 = r8.invoke(r7, r0)     // Catch: java.lang.Throwable -> L73
            if (r7 != r1) goto L6c
        L6b:
            return r1
        L6c:
            r6 = r9
            r9 = r7
            r7 = r6
        L6f:
            r7.b(r5)
            return r9
        L73:
            r8 = move-exception
            r7 = r9
        L75:
            r7.b(r5)
            throw r8
    }

    @Override // p195j3.InterfaceC5091k
    public final java.lang.Object a(p308oi.p r1, p150gi.c r2) {
            r0 = this;
            java.lang.Object r0 = b(r0, r1, r2)
            return r0
    }
}
