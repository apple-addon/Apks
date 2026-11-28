package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final java.lang.Object a(androidx.lifecycle.AbstractC2922u r5, p150gi.c r6) {
            boolean r0 = r6 instanceof p276n6.c
            if (r0 == 0) goto L13
            r0 = r6
            n6.c r0 = (p276n6.c) r0
            int r1 = r0.f65737d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65737d = r1
            goto L18
        L13:
            n6.c r0 = new n6.c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f65736c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65737d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.jvm.internal.F r5 = r0.f65735b
            androidx.lifecycle.u r0 = r0.f65734a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L2b
            goto L71
        L2b:
            r6 = move-exception
            goto L82
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r6)
            androidx.lifecycle.u$b r6 = r5.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r6 = r6.a(r2)
            if (r6 == 0) goto L47
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L47:
            kotlin.jvm.internal.F r6 = new kotlin.jvm.internal.F
            r6.<init>()
            r0.f65734a = r5     // Catch: java.lang.Throwable -> L7d
            r0.f65735b = r6     // Catch: java.lang.Throwable -> L7d
            r0.f65737d = r3     // Catch: java.lang.Throwable -> L7d
            Nj.l r2 = new Nj.l     // Catch: java.lang.Throwable -> L7d
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L7d
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L7d
            r2.s()     // Catch: java.lang.Throwable -> L7d
            n6.d r0 = new n6.d     // Catch: java.lang.Throwable -> L7d
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L7d
            r6.f62969a = r0     // Catch: java.lang.Throwable -> L7d
            r5.a(r0)     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r0 = r2.r()     // Catch: java.lang.Throwable -> L7d
            if (r0 != r1) goto L6f
            return r1
        L6f:
            r0 = r5
            r5 = r6
        L71:
            T r5 = r5.f62969a
            androidx.lifecycle.B r5 = (androidx.lifecycle.B) r5
            if (r5 == 0) goto L7a
            r0.d(r5)
        L7a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L7d:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L82:
            T r5 = r5.f62969a
            androidx.lifecycle.B r5 = (androidx.lifecycle.B) r5
            if (r5 == 0) goto L8b
            r0.d(r5)
        L8b:
            throw r6
    }
}
