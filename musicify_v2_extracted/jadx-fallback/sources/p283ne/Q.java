package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends Ie.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p283ne.AbstractC5527b f65920a;

    public Q(p283ne.AbstractC5527b r1, android.os.Looper r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f65920a = r1
            r0.<init>(r2)
            return
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r10) {
            r9 = this;
            ne.b r9 = r9.f65920a
            java.util.concurrent.atomic.AtomicInteger r0 = r9.f65949a0
            int r0 = r0.get()
            int r1 = r10.arg1
            r2 = 7
            r3 = 1
            r4 = 2
            r5 = 0
            if (r0 == r1) goto L36
            int r9 = r10.what
            if (r9 == r4) goto L1a
            if (r9 == r3) goto L1a
            if (r9 != r2) goto L19
            goto L1a
        L19:
            return
        L1a:
            java.lang.Object r9 = r10.obj
            ne.S r9 = (p283ne.S) r9
            if (r9 == 0) goto L17b
            monitor-enter(r9)
            r9.f65921a = r5     // Catch: java.lang.Throwable -> L33
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L33
            ne.b r10 = r9.f65923c
            java.util.ArrayList r0 = r10.f65960y
            monitor-enter(r0)
            java.util.ArrayList r10 = r10.f65960y     // Catch: java.lang.Throwable -> L30
            r10.remove(r9)     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            return
        L30:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r9
        L33:
            r10 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L33
            throw r10
        L36:
            int r0 = r10.what
            r1 = 4
            r6 = 5
            if (r0 == r3) goto L43
            if (r0 == r2) goto L43
            if (r0 != r1) goto L41
            goto L43
        L41:
            if (r0 != r6) goto L49
        L43:
            boolean r0 = r9.b()
            if (r0 == 0) goto L15f
        L49:
            int r0 = r10.what
            r7 = 8
            r8 = 3
            if (r0 != r1) goto L93
            je.b r0 = new je.b
            int r10 = r10.arg2
            r0.<init>(r10, r5, r5)
            r9.f65945X = r0
            boolean r10 = r9.f65946Y
            if (r10 == 0) goto L5e
            goto L80
        L5e:
            java.lang.String r10 = r9.A()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 == 0) goto L69
            goto L80
        L69:
            boolean r10 = android.text.TextUtils.isEmpty(r5)
            if (r10 == 0) goto L70
            goto L80
        L70:
            java.lang.String r10 = r9.A()     // Catch: java.lang.ClassNotFoundException -> L80
            java.lang.Class.forName(r10)     // Catch: java.lang.ClassNotFoundException -> L80
            boolean r10 = r9.f65946Y
            if (r10 == 0) goto L7c
            goto L80
        L7c:
            r9.H(r8, r5)
            return
        L80:
            je.b r10 = r9.f65945X
            if (r10 == 0) goto L85
            goto L8a
        L85:
            je.b r10 = new je.b
            r10.<init>(r7, r5, r5)
        L8a:
            ne.b$c r0 = r9.l
            r0.a(r10)
            r9.D(r10)
            return
        L93:
            if (r0 != r6) goto La8
            je.b r10 = r9.f65945X
            if (r10 == 0) goto L9a
            goto L9f
        L9a:
            je.b r10 = new je.b
            r10.<init>(r7, r5, r5)
        L9f:
            ne.b$c r0 = r9.l
            r0.a(r10)
            r9.D(r10)
            return
        La8:
            if (r0 != r8) goto Lc4
            java.lang.Object r0 = r10.obj
            boolean r1 = r0 instanceof android.app.PendingIntent
            if (r1 == 0) goto Lb3
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0
            goto Lb4
        Lb3:
            r0 = r5
        Lb4:
            je.b r1 = new je.b
            int r10 = r10.arg2
            r1.<init>(r10, r0, r5)
            ne.b$c r10 = r9.l
            r10.a(r1)
            r9.D(r1)
            return
        Lc4:
            r1 = 6
            if (r0 != r1) goto Lda
            r9.H(r6, r5)
            ne.b$a r0 = r9.f65939M
            if (r0 == 0) goto Ld3
            int r10 = r10.arg2
            r0.A(r10)
        Ld3:
            java.lang.System.currentTimeMillis()
            r9.G(r6, r3, r5)
            return
        Lda:
            if (r0 != r4) goto Lff
            boolean r9 = r9.k()
            if (r9 == 0) goto Le3
            goto Lff
        Le3:
            java.lang.Object r9 = r10.obj
            ne.S r9 = (p283ne.S) r9
            if (r9 == 0) goto L17b
            monitor-enter(r9)
            r9.f65921a = r5     // Catch: java.lang.Throwable -> Lfc
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lfc
            ne.b r10 = r9.f65923c
            java.util.ArrayList r0 = r10.f65960y
            monitor-enter(r0)
            java.util.ArrayList r10 = r10.f65960y     // Catch: java.lang.Throwable -> Lf9
            r10.remove(r9)     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf9
            return
        Lf9:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf9
            throw r9
        Lfc:
            r10 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lfc
            throw r10
        Lff:
            int r9 = r10.what
            if (r9 == r4) goto L11d
            if (r9 == r3) goto L11d
            if (r9 != r2) goto L108
            goto L11d
        L108:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            int r9 = r9.length()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            int r9 = r9 + 34
            r10.<init>(r9)
            java.lang.Exception r9 = new java.lang.Exception
            r9.<init>()
            return
        L11d:
            java.lang.Object r9 = r10.obj
            ne.S r9 = (p283ne.S) r9
            monitor-enter(r9)
            java.lang.Boolean r10 = r9.f65921a     // Catch: java.lang.Throwable -> L138
            boolean r0 = r9.f65922b     // Catch: java.lang.Throwable -> L138
            if (r0 == 0) goto L13a
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Throwable -> L138
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L138
            int r0 = r0 + 47
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L138
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L138
            goto L13a
        L138:
            r10 = move-exception
            goto L15d
        L13a:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L138
            if (r10 == 0) goto L140
            r9.a(r10)
        L140:
            monitor-enter(r9)
            r9.f65922b = r3     // Catch: java.lang.Throwable -> L15a
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L15a
            monitor-enter(r9)
            r9.f65921a = r5     // Catch: java.lang.Throwable -> L157
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L157
            ne.b r10 = r9.f65923c
            java.util.ArrayList r0 = r10.f65960y
            monitor-enter(r0)
            java.util.ArrayList r10 = r10.f65960y     // Catch: java.lang.Throwable -> L154
            r10.remove(r9)     // Catch: java.lang.Throwable -> L154
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L154
            return
        L154:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L154
            throw r9
        L157:
            r10 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L157
            throw r10
        L15a:
            r10 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L15a
            throw r10
        L15d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L138
            throw r10
        L15f:
            java.lang.Object r9 = r10.obj
            ne.S r9 = (p283ne.S) r9
            if (r9 == 0) goto L17b
            monitor-enter(r9)
            r9.f65921a = r5     // Catch: java.lang.Throwable -> L178
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L178
            ne.b r10 = r9.f65923c
            java.util.ArrayList r0 = r10.f65960y
            monitor-enter(r0)
            java.util.ArrayList r10 = r10.f65960y     // Catch: java.lang.Throwable -> L175
            r10.remove(r9)     // Catch: java.lang.Throwable -> L175
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L175
            return
        L175:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L175
            throw r9
        L178:
            r10 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L178
            throw r10
        L17b:
            return
    }
}
