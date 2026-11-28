package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class W<T> extends Xj.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13592c;

    public W(int r1) {
            r0 = this;
            r0.<init>()
            r0.f13592c = r1
            return
    }

    public void a(java.util.concurrent.CancellationException r1) {
            r0 = this;
            return
    }

    public abstract kotlin.coroutines.Continuation<T> b();

    public java.lang.Throwable e(java.lang.Object r2) {
            r1 = this;
            boolean r1 = r2 instanceof Nj.C1726u
            r0 = 0
            if (r1 == 0) goto L8
            Nj.u r2 = (Nj.C1726u) r2
            goto L9
        L8:
            r2 = r0
        L9:
            if (r2 == 0) goto Le
            java.lang.Throwable r1 = r2.f13662a
            return r1
        Le:
            return r0
    }

    public <T> T h(java.lang.Object r1) {
            r0 = this;
            return r1
    }

    public final void i(java.lang.Throwable r4) {
            r3 = this;
            Nj.J r0 = new Nj.J
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Fatal exception in coroutines machinery for "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            kotlin.coroutines.Continuation r3 = r3.b()
            ei.e r3 = r3.getContext()
            Nj.E.a(r3, r0)
            return
    }

    public abstract java.lang.Object j();

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            kotlin.coroutines.Continuation r0 = r11.b()     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            kotlin.jvm.internal.l.e(r0, r1)     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            Uj.g r0 = (Uj.C2508g) r0     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            gi.c r1 = r0.f22928e     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            java.lang.Object r0 = r0.f22930g     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            ei.e r2 = r1.getContext()     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            java.lang.Object r0 = Uj.C.c(r2, r0)     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            Uj.y r3 = Uj.C.f22905a     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            r4 = 0
            if (r0 == r3) goto L27
            Nj.U0 r3 = Nj.A.c(r1, r2, r0)     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            goto L28
        L21:
            r0 = move-exception
            goto L8f
        L24:
            r0 = move-exception
            goto L93
        L27:
            r3 = r4
        L28:
            ei.e r5 = r1.getContext()     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r6 = r11.j()     // Catch: java.lang.Throwable -> L4b
            java.lang.Throwable r7 = r11.e(r6)     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L4d
            int r8 = r11.f13592c     // Catch: java.lang.Throwable -> L4b
            r9 = 1
            if (r8 == r9) goto L40
            r10 = 2
            if (r8 != r10) goto L3f
            goto L40
        L3f:
            r9 = 0
        L40:
            if (r9 == 0) goto L4d
            Nj.r0$a r4 = Nj.InterfaceC1721r0.a.f13653a     // Catch: java.lang.Throwable -> L4b
            ei.e$a r4 = r5.get(r4)     // Catch: java.lang.Throwable -> L4b
            Nj.r0 r4 = (Nj.InterfaceC1721r0) r4     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r1 = move-exception
            goto L83
        L4d:
            if (r4 == 0) goto L64
            boolean r5 = r4.isActive()     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L64
            java.util.concurrent.CancellationException r4 = r4.i()     // Catch: java.lang.Throwable -> L4b
            r11.a(r4)     // Catch: java.lang.Throwable -> L4b
            ai.q$a r4 = p020ai.r.a(r4)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L64:
            if (r7 == 0) goto L6e
            ai.q$a r4 = p020ai.r.a(r7)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L75
        L6e:
            java.lang.Object r4 = r11.h(r6)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
        L75:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L7f
            boolean r1 = r3.D0()     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            if (r1 == 0) goto La0
        L7f:
            Uj.C.a(r2, r0)     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            return
        L83:
            if (r3 == 0) goto L8b
            boolean r3 = r3.D0()     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
            if (r3 == 0) goto L8e
        L8b:
            Uj.C.a(r2, r0)     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
        L8e:
            throw r1     // Catch: java.lang.Throwable -> L21 Nj.U -> L24
        L8f:
            r11.i(r0)
            goto La0
        L93:
            kotlin.coroutines.Continuation r11 = r11.b()
            ei.e r11 = r11.getContext()
            java.lang.Throwable r0 = r0.f13588a
            Nj.E.a(r11, r0)
        La0:
            return
    }
}
