package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements android.os.Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p283ne.f0 f65992a;

    public /* synthetic */ e0(p283ne.f0 r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f65992a = r1
            return
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r8) {
            r7 = this;
            int r0 = r8.what
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L55
            if (r0 == r2) goto L9
            return r1
        L9:
            ne.f0 r7 = r7.f65992a
            java.util.HashMap r0 = r7.f66008d
            monitor-enter(r0)
            java.lang.Object r8 = r8.obj     // Catch: java.lang.Throwable -> L4c
            ne.c0 r8 = (p283ne.c0) r8     // Catch: java.lang.Throwable -> L4c
            java.util.HashMap r7 = r7.f66008d     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r7 = r7.get(r8)     // Catch: java.lang.Throwable -> L4c
            ne.d0 r7 = (p283ne.d0) r7     // Catch: java.lang.Throwable -> L4c
            if (r7 == 0) goto L51
            int r1 = r7.f65980b     // Catch: java.lang.Throwable -> L4c
            r3 = 3
            if (r1 != r3) goto L51
            java.lang.String r1 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L4c
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L4c
            int r1 = r1 + 47
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L4c
            java.lang.Exception r1 = new java.lang.Exception     // Catch: java.lang.Throwable -> L4c
            r1.<init>()     // Catch: java.lang.Throwable -> L4c
            android.content.ComponentName r1 = r7.f65984f     // Catch: java.lang.Throwable -> L4c
            if (r1 != 0) goto L3d
            r8.getClass()     // Catch: java.lang.Throwable -> L4c
            r1 = 0
        L3d:
            if (r1 != 0) goto L4e
            android.content.ComponentName r1 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L4c
            java.lang.String r8 = r8.f65965b     // Catch: java.lang.Throwable -> L4c
            p283ne.C5538m.h(r8)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = "unknown"
            r1.<init>(r8, r3)     // Catch: java.lang.Throwable -> L4c
            goto L4e
        L4c:
            r7 = move-exception
            goto L53
        L4e:
            r7.onServiceDisconnected(r1)     // Catch: java.lang.Throwable -> L4c
        L51:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4c
            return r2
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4c
            throw r7
        L55:
            ne.f0 r7 = r7.f65992a
            java.util.HashMap r0 = r7.f66008d
            monitor-enter(r0)
            java.lang.Object r8 = r8.obj     // Catch: java.lang.Throwable -> L8f
            ne.c0 r8 = (p283ne.c0) r8     // Catch: java.lang.Throwable -> L8f
            java.util.HashMap r3 = r7.f66008d     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r3 = r3.get(r8)     // Catch: java.lang.Throwable -> L8f
            ne.d0 r3 = (p283ne.d0) r3     // Catch: java.lang.Throwable -> L8f
            if (r3 == 0) goto L91
            java.util.HashMap r4 = r3.f65979a     // Catch: java.lang.Throwable -> L8f
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L8f
            if (r4 == 0) goto L91
            boolean r4 = r3.f65981c     // Catch: java.lang.Throwable -> L8f
            if (r4 == 0) goto L89
            ne.c0 r4 = r3.f65983e     // Catch: java.lang.Throwable -> L8f
            ne.f0 r5 = r3.f65985g     // Catch: java.lang.Throwable -> L8f
            Ie.k r6 = r5.f66010f     // Catch: java.lang.Throwable -> L8f
            r6.removeMessages(r2, r4)     // Catch: java.lang.Throwable -> L8f
            re.a r4 = r5.f66011g     // Catch: java.lang.Throwable -> L8f
            android.content.Context r5 = r5.f66009e     // Catch: java.lang.Throwable -> L8f
            r4.c(r5, r3)     // Catch: java.lang.Throwable -> L8f
            r3.f65981c = r1     // Catch: java.lang.Throwable -> L8f
            r1 = 2
            r3.f65980b = r1     // Catch: java.lang.Throwable -> L8f
        L89:
            java.util.HashMap r7 = r7.f66008d     // Catch: java.lang.Throwable -> L8f
            r7.remove(r8)     // Catch: java.lang.Throwable -> L8f
            goto L91
        L8f:
            r7 = move-exception
            goto L93
        L91:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8f
            return r2
        L93:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8f
            throw r7
    }
}
