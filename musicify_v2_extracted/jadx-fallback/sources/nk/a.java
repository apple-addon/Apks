package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements jk.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nk.a f66152a = null;

    static {
            nk.a r0 = new nk.a
            r0.<init>()
            nk.a.f66152a = r0
            return
    }

    @Override // jk.v
    public final jk.D a(ok.f r11) throws java.io.IOException {
            r10 = this;
            nk.e r1 = r11.f67434a
            r1.getClass()
            monitor-enter(r1)
            boolean r2 = r1.f66198y     // Catch: java.lang.Throwable -> L84
            if (r2 == 0) goto L96
            boolean r2 = r1.f66197x     // Catch: java.lang.Throwable -> L84
            if (r2 != 0) goto L8e
            boolean r2 = r1.l     // Catch: java.lang.Throwable -> L84
            if (r2 != 0) goto L86
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L84
            monitor-exit(r1)
            nk.d r3 = r1.f66194h
            kotlin.jvm.internal.l.d(r3)
            jk.y r2 = r1.f66187a
            java.lang.String r4 = "client"
            kotlin.jvm.internal.l.g(r2, r4)
            int r4 = r11.f67439f     // Catch: java.io.IOException -> L71 nk.l -> L73
            int r5 = r11.f67440g     // Catch: java.io.IOException -> L71 nk.l -> L73
            int r6 = r11.f67441h     // Catch: java.io.IOException -> L71 nk.l -> L73
            boolean r7 = r2.f61513f     // Catch: java.io.IOException -> L71 nk.l -> L73
            jk.A r8 = r11.f67438e     // Catch: java.io.IOException -> L71 nk.l -> L73
            java.lang.String r8 = r8.f61279b     // Catch: java.io.IOException -> L71 nk.l -> L73
            java.lang.String r9 = "GET"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)     // Catch: java.io.IOException -> L71 nk.l -> L73
            r9 = 1
            r8 = r8 ^ r9
            nk.g r4 = r3.a(r4, r5, r6, r7, r8)     // Catch: java.io.IOException -> L71 nk.l -> L73
            ok.d r2 = r4.j(r2, r11)     // Catch: java.io.IOException -> L71 nk.l -> L73
            nk.c r4 = new nk.c
            jk.p r5 = r1.f66190d
            r4.<init>(r1, r5, r3, r2)
            r1.f66196k = r4
            r1.f66185L = r4
            monitor-enter(r1)
            r1.l = r9     // Catch: java.lang.Throwable -> L6e
            r1.f66197x = r9     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r1)
            boolean r1 = r1.f66184H
            if (r1 != 0) goto L66
            r5 = 0
            r6 = 0
            r1 = 0
            r3 = 0
            r2 = r4
            r4 = 0
            r7 = 61
            r0 = r11
            ok.f r1 = ok.f.e(r0, r1, r2, r3, r4, r5, r6, r7)
            jk.A r0 = r11.f67438e
            jk.D r0 = r1.b(r0)
            return r0
        L66:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Canceled"
            r0.<init>(r1)
            throw r0
        L6e:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L71:
            r0 = move-exception
            goto L75
        L73:
            r0 = move-exception
            goto L7e
        L75:
            r3.c(r0)
            nk.l r1 = new nk.l
            r1.<init>(r0)
            throw r1
        L7e:
            java.io.IOException r1 = r0.f66231b
            r3.c(r1)
            throw r0
        L84:
            r0 = move-exception
            goto L9e
        L86:
            java.lang.String r0 = "Check failed."
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L84
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L84
            throw r2     // Catch: java.lang.Throwable -> L84
        L8e:
            java.lang.String r0 = "Check failed."
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L84
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L84
            throw r2     // Catch: java.lang.Throwable -> L84
        L96:
            java.lang.String r0 = "released"
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L84
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L84
            throw r2     // Catch: java.lang.Throwable -> L84
        L9e:
            monitor-exit(r1)
            throw r0
    }
}
