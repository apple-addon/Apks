package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk.f.c f74576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qk.v f74577f;

    public j(java.lang.String r1, qk.f.c r2, qk.v r3) {
            r0 = this;
            r0.f74576e = r2
            r0.f74577f = r3
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // mk.a
    public final long a() {
            r12 = this;
            qk.f$c r0 = r12.f74576e
            qk.v r12 = r12.f74577f
            r0.getClass()
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            qk.f r0 = r0.f74562b
            qk.s r2 = r0.f74538Y
            monitor-enter(r2)
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L83
            qk.v r3 = r0.f74532Q     // Catch: java.lang.Throwable -> L4b
            qk.v r4 = new qk.v     // Catch: java.lang.Throwable -> L4b
            r4.<init>()     // Catch: java.lang.Throwable -> L4b
            r4.b(r3)     // Catch: java.lang.Throwable -> L4b
            r4.b(r12)     // Catch: java.lang.Throwable -> L4b
            r1.f62969a = r4     // Catch: java.lang.Throwable -> L4b
            int r12 = r4.a()     // Catch: java.lang.Throwable -> L4b
            long r4 = (long) r12     // Catch: java.lang.Throwable -> L4b
            int r12 = r3.a()     // Catch: java.lang.Throwable -> L4b
            long r6 = (long) r12     // Catch: java.lang.Throwable -> L4b
            long r4 = r4 - r6
            r6 = 0
            int r12 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r3 = 0
            if (r12 == 0) goto L4d
            java.util.LinkedHashMap r8 = r0.f74542b     // Catch: java.lang.Throwable -> L4b
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L3c
            goto L4d
        L3c:
            java.util.LinkedHashMap r8 = r0.f74542b     // Catch: java.lang.Throwable -> L4b
            java.util.Collection r8 = r8.values()     // Catch: java.lang.Throwable -> L4b
            qk.r[] r9 = new qk.r[r3]     // Catch: java.lang.Throwable -> L4b
            java.lang.Object[] r8 = r8.toArray(r9)     // Catch: java.lang.Throwable -> L4b
            qk.r[] r8 = (qk.r[]) r8     // Catch: java.lang.Throwable -> L4b
            goto L4e
        L4b:
            r12 = move-exception
            goto Laa
        L4d:
            r8 = 0
        L4e:
            T r9 = r1.f62969a     // Catch: java.lang.Throwable -> L4b
            qk.v r9 = (qk.v) r9     // Catch: java.lang.Throwable -> L4b
            java.lang.String r10 = "<set-?>"
            kotlin.jvm.internal.l.g(r9, r10)     // Catch: java.lang.Throwable -> L4b
            r0.f74532Q = r9     // Catch: java.lang.Throwable -> L4b
            mk.c r9 = r0.f74550k     // Catch: java.lang.Throwable -> L4b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r10.<init>()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r11 = r0.f74543c     // Catch: java.lang.Throwable -> L4b
            r10.append(r11)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r11 = " onSettings"
            r10.append(r11)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L4b
            qk.g r11 = new qk.g     // Catch: java.lang.Throwable -> L4b
            r11.<init>(r10, r0, r1)     // Catch: java.lang.Throwable -> L4b
            r9.c(r11, r6)     // Catch: java.lang.Throwable -> L4b
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L83
            qk.s r6 = r0.f74538Y     // Catch: java.lang.Throwable -> L83 java.io.IOException -> L85
            T r1 = r1.f62969a     // Catch: java.lang.Throwable -> L83 java.io.IOException -> L85
            qk.v r1 = (qk.v) r1     // Catch: java.lang.Throwable -> L83 java.io.IOException -> L85
            r6.a(r1)     // Catch: java.lang.Throwable -> L83 java.io.IOException -> L85
            goto L89
        L83:
            r12 = move-exception
            goto Lac
        L85:
            r1 = move-exception
            r0.b(r1)     // Catch: java.lang.Throwable -> L83
        L89:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L83
            monitor-exit(r2)
            if (r8 == 0) goto La7
            int r0 = r8.length
        L8f:
            if (r3 >= r0) goto La7
            r1 = r8[r3]
            monitor-enter(r1)
            long r6 = r1.f74614f     // Catch: java.lang.Throwable -> La4
            long r6 = r6 + r4
            r1.f74614f = r6     // Catch: java.lang.Throwable -> La4
            if (r12 <= 0) goto L9e
            r1.notifyAll()     // Catch: java.lang.Throwable -> La4
        L9e:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La4
            monitor-exit(r1)
            int r3 = r3 + 1
            goto L8f
        La4:
            r12 = move-exception
            monitor-exit(r1)
            throw r12
        La7:
            r0 = -1
            return r0
        Laa:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L83
            throw r12     // Catch: java.lang.Throwable -> L83
        Lac:
            monitor-exit(r2)
            throw r12
    }
}
