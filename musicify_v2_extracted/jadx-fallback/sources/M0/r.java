package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f11921a = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            M0.r.f11921a = r0
            return
    }

    public static final void a(int r3, int r4) {
            if (r3 < 0) goto L5
            if (r3 >= r4) goto L5
            return
        L5:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "index ("
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ") is out of bound of [0, "
            r1.append(r3)
            r1.append(r4)
            r3 = 41
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final <T> boolean b(M0.v<T> r2, int r3, D0.c r4, boolean r5) {
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            int r1 = r2.f11952d     // Catch: java.lang.Throwable -> L12
            if (r1 != r3) goto L18
            r2.f11951c = r4     // Catch: java.lang.Throwable -> L12
            r3 = 1
            if (r5 == 0) goto L14
            int r4 = r2.f11953e     // Catch: java.lang.Throwable -> L12
            int r4 = r4 + r3
            r2.f11953e = r4     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r2 = move-exception
            goto L1b
        L14:
            int r1 = r1 + r3
            r2.f11952d = r1     // Catch: java.lang.Throwable -> L12
            goto L19
        L18:
            r3 = 0
        L19:
            monitor-exit(r0)
            return r3
        L1b:
            monitor-exit(r0)
            throw r2
    }

    public static final <T> M0.v<T> c(M0.q<T> r2) {
            M0.v r0 = r2.f11920a
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>"
            kotlin.jvm.internal.l.e(r0, r1)
            M0.y r2 = M0.n.t(r0, r2)
            M0.v r2 = (M0.v) r2
            return r2
    }

    public static final <T> int d(M0.q<T> r1) {
            M0.v r1 = r1.f11920a
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r1, r0)
            M0.y r1 = M0.n.h(r1)
            M0.v r1 = (M0.v) r1
            int r1 = r1.f11953e
            return r1
    }

    public static final <T> boolean e(M0.q<T> r7, p308oi.l<? super java.util.List<T>, java.lang.Boolean> r8) {
        L0:
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            M0.v r1 = r7.f11920a     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r1, r2)     // Catch: java.lang.Throwable -> L56
            M0.y r1 = M0.n.h(r1)     // Catch: java.lang.Throwable -> L56
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L56
            int r2 = r1.f11952d     // Catch: java.lang.Throwable -> L56
            D0.c r1 = r1.f11951c     // Catch: java.lang.Throwable -> L56
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L56
            monitor-exit(r0)
            kotlin.jvm.internal.l.d(r1)
            D0.h r0 = r1.q()
            java.lang.Object r3 = r8.invoke(r0)
            D0.c r0 = r0.f()
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L4f
            M0.v r1 = r7.f11920a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r1, r4)
            java.lang.Object r4 = M0.n.f11908c
            monitor-enter(r4)
            M0.g r5 = M0.n.j()     // Catch: java.lang.Throwable -> L4c
            M0.y r1 = M0.n.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L4c
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L4c
            r6 = 1
            boolean r0 = b(r1, r2, r0, r6)     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r4)
            M0.n.n(r5, r7)
            if (r0 == 0) goto L0
            goto L4f
        L4c:
            r7 = move-exception
            monitor-exit(r4)
            throw r7
        L4f:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r7 = r3.booleanValue()
            return r7
        L56:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
    }
}
