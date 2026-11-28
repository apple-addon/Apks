package Uj;

/* JADX INFO: renamed from: Uj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2509h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uj.y f22931a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uj.y f22932b = null;

    static {
            Uj.y r0 = new Uj.y
            java.lang.String r1 = "UNDEFINED"
            r0.<init>(r1)
            Uj.C2509h.f22931a = r0
            Uj.y r0 = new Uj.y
            java.lang.String r1 = "REUSABLE_CLAIMED"
            r0.<init>(r1)
            Uj.C2509h.f22932b = r0
            return
    }

    public static final void a(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            boolean r0 = r10 instanceof Uj.C2508g
            if (r0 == 0) goto Lb0
            Uj.g r10 = (Uj.C2508g) r10
            java.lang.Throwable r0 = p020ai.q.a(r9)
            if (r0 != 0) goto Le
            r1 = r9
            goto L14
        Le:
            Nj.u r1 = new Nj.u
            r2 = 0
            r1.<init>(r0, r2)
        L14:
            gi.c r0 = r10.f22928e
            ei.e r2 = r0.getContext()
            Nj.C r3 = r10.f22927d
            boolean r2 = c(r3, r2)
            r4 = 1
            if (r2 == 0) goto L2f
            r10.f22929f = r1
            r10.f13592c = r4
            ei.e r9 = r0.getContext()
            b(r3, r9, r10)
            return
        L2f:
            Nj.e0 r2 = Nj.N0.a()
            long r5 = r2.f13617b
            r7 = 4294967296(0x100000000, double:2.121995791E-314)
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 < 0) goto L46
            r10.f22929f = r1
            r10.f13592c = r4
            r2.A0(r10)
            goto Laa
        L46:
            r2.D0(r4)
            ei.e r1 = r0.getContext()     // Catch: java.lang.Throwable -> L69
            Nj.r0$a r3 = Nj.InterfaceC1721r0.a.f13653a     // Catch: java.lang.Throwable -> L69
            ei.e$a r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L69
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L6b
            boolean r3 = r1.isActive()     // Catch: java.lang.Throwable -> L69
            if (r3 != 0) goto L6b
            java.util.concurrent.CancellationException r9 = r1.i()     // Catch: java.lang.Throwable -> L69
            ai.q$a r9 = p020ai.r.a(r9)     // Catch: java.lang.Throwable -> L69
            r10.resumeWith(r9)     // Catch: java.lang.Throwable -> L69
            goto L8f
        L69:
            r9 = move-exception
            goto La6
        L6b:
            java.lang.Object r1 = r10.f22930g     // Catch: java.lang.Throwable -> L69
            ei.e r3 = r0.getContext()     // Catch: java.lang.Throwable -> L69
            java.lang.Object r1 = Uj.C.c(r3, r1)     // Catch: java.lang.Throwable -> L69
            Uj.y r5 = Uj.C.f22905a     // Catch: java.lang.Throwable -> L69
            if (r1 == r5) goto L7e
            Nj.U0 r5 = Nj.A.c(r0, r3, r1)     // Catch: java.lang.Throwable -> L69
            goto L7f
        L7e:
            r5 = 0
        L7f:
            r0.resumeWith(r9)     // Catch: java.lang.Throwable -> L99
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L99
            if (r5 == 0) goto L8c
            boolean r9 = r5.D0()     // Catch: java.lang.Throwable -> L69
            if (r9 == 0) goto L8f
        L8c:
            Uj.C.a(r3, r1)     // Catch: java.lang.Throwable -> L69
        L8f:
            boolean r9 = r2.M0()     // Catch: java.lang.Throwable -> L69
            if (r9 != 0) goto L8f
        L95:
            r2.z0(r4)
            goto Laa
        L99:
            r9 = move-exception
            if (r5 == 0) goto La2
            boolean r0 = r5.D0()     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto La5
        La2:
            Uj.C.a(r3, r1)     // Catch: java.lang.Throwable -> L69
        La5:
            throw r9     // Catch: java.lang.Throwable -> L69
        La6:
            r10.i(r9)     // Catch: java.lang.Throwable -> Lab
            goto L95
        Laa:
            return
        Lab:
            r9 = move-exception
            r2.z0(r4)
            throw r9
        Lb0:
            r10.resumeWith(r9)
            return
    }

    public static final void b(Nj.C r1, p108ei.e r2, java.lang.Runnable r3) {
            r1.c0(r2, r3)     // Catch: java.lang.Throwable -> L4
            return
        L4:
            r3 = move-exception
            Nj.U r0 = new Nj.U
            r0.<init>(r3, r1, r2)
            throw r0
    }

    public static final boolean c(Nj.C r2, p108ei.e r3) {
            boolean r2 = r2.o0(r3)     // Catch: java.lang.Throwable -> L5
            return r2
        L5:
            r0 = move-exception
            Nj.U r1 = new Nj.U
            r1.<init>(r0, r2, r3)
            throw r1
    }
}
