package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class q<T> implements android.os.Parcelable, M0.w, java.util.List<T>, java.util.RandomAccess, p328pi.c {
    public static final android.os.Parcelable.Creator<M0.q<java.lang.Object>> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M0.v f11920a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.ClassLoaderCreator<M0.q<java.lang.Object>> {
        public static M0.q a(android.os.Parcel r4, java.lang.ClassLoader r5) {
                if (r5 != 0) goto L8
                java.lang.Class<M0.q$a> r5 = M0.q.a.class
                java.lang.ClassLoader r5 = r5.getClassLoader()
            L8:
                int r0 = r4.readInt()
                if (r0 != 0) goto L14
                M0.q r4 = new M0.q
                r4.<init>()
                return r4
            L14:
                D0.l r1 = D0.l.f2486b
                D0.h r1 = r1.q()
                r2 = 0
            L1b:
                if (r2 >= r0) goto L27
                java.lang.Object r3 = r4.readValue(r5)
                r1.add(r3)
                int r2 = r2 + 1
                goto L1b
            L27:
                M0.q r4 = new M0.q
                D0.c r5 = r1.f()
                r4.<init>(r5)
                return r4
        }

        @Override // android.os.Parcelable.Creator
        public final java.lang.Object createFromParcel(android.os.Parcel r1) {
                r0 = this;
                r0 = 0
                M0.q r0 = a(r1, r0)
                return r0
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ M0.q<java.lang.Object> createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                M0.q r0 = a(r1, r2)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final java.lang.Object[] newArray(int r1) {
                r0 = this;
                M0.q[] r0 = new M0.q[r1]
                return r0
        }
    }

    static {
            M0.q$a r0 = new M0.q$a
            r0.<init>()
            M0.q.CREATOR = r0
            return
    }

    public q() {
            r1 = this;
            D0.l r0 = D0.l.f2486b
            r1.<init>(r0)
            return
    }

    public q(D0.c r5) {
            r4 = this;
            r4.<init>()
            M0.g r0 = M0.n.j()
            M0.v r1 = new M0.v
            long r2 = r0.g()
            r1.<init>(r2, r5)
            boolean r0 = r0 instanceof M0.C1639a
            if (r0 != 0) goto L1d
            M0.v r0 = new M0.v
            r2 = 1
            long r2 = (long) r2
            r0.<init>(r2, r5)
            r1.f11956b = r0
        L1d:
            r4.f11920a = r1
            return
    }

    @Override // M0.w
    public final M0.y L() {
            r0 = this;
            M0.v r0 = r0.f11920a
            return r0
    }

    @Override // java.util.List
    public final void add(int r7, T r8) {
            r6 = this;
        L0:
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            M0.v r1 = r6.f11920a     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r1, r2)     // Catch: java.lang.Throwable -> L48
            M0.y r1 = M0.n.h(r1)     // Catch: java.lang.Throwable -> L48
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L48
            int r2 = r1.f11952d     // Catch: java.lang.Throwable -> L48
            D0.c r1 = r1.f11951c     // Catch: java.lang.Throwable -> L48
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L48
            monitor-exit(r0)
            kotlin.jvm.internal.l.d(r1)
            D0.c r0 = r1.e(r7, r8)
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L25
            goto L44
        L25:
            M0.v r1 = r6.f11920a
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.g r4 = M0.n.j()     // Catch: java.lang.Throwable -> L45
            M0.y r1 = M0.n.w(r1, r6, r4)     // Catch: java.lang.Throwable -> L45
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L45
            r5 = 1
            boolean r0 = M0.r.b(r1, r2, r0, r5)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r3)
            M0.n.n(r4, r6)
            if (r0 == 0) goto L0
        L44:
            return
        L45:
            r6 = move-exception
            monitor-exit(r3)
            throw r6
        L48:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T r7) {
            r6 = this;
        L0:
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            M0.v r1 = r6.f11920a     // Catch: java.lang.Throwable -> L49
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r1, r2)     // Catch: java.lang.Throwable -> L49
            M0.y r1 = M0.n.h(r1)     // Catch: java.lang.Throwable -> L49
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f11952d     // Catch: java.lang.Throwable -> L49
            D0.c r1 = r1.f11951c     // Catch: java.lang.Throwable -> L49
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L49
            monitor-exit(r0)
            kotlin.jvm.internal.l.d(r1)
            D0.c r0 = r1.f(r7)
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L26
            r6 = 0
            return r6
        L26:
            M0.v r1 = r6.f11920a
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.g r4 = M0.n.j()     // Catch: java.lang.Throwable -> L46
            M0.y r1 = M0.n.w(r1, r6, r4)     // Catch: java.lang.Throwable -> L46
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L46
            r5 = 1
            boolean r0 = M0.r.b(r1, r2, r0, r5)     // Catch: java.lang.Throwable -> L46
            monitor-exit(r3)
            M0.n.n(r4, r6)
            if (r0 == 0) goto L0
            return r5
        L46:
            r6 = move-exception
            monitor-exit(r3)
            throw r6
        L49:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // java.util.List
    public final boolean addAll(int r2, java.util.Collection<? extends T> r3) {
            r1 = this;
            M0.p r0 = new M0.p
            r0.<init>(r2, r3)
            boolean r1 = M0.r.e(r1, r0)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends T> r7) {
            r6 = this;
        L0:
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            M0.v r1 = r6.f11920a     // Catch: java.lang.Throwable -> L49
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r1, r2)     // Catch: java.lang.Throwable -> L49
            M0.y r1 = M0.n.h(r1)     // Catch: java.lang.Throwable -> L49
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f11952d     // Catch: java.lang.Throwable -> L49
            D0.c r1 = r1.f11951c     // Catch: java.lang.Throwable -> L49
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L49
            monitor-exit(r0)
            kotlin.jvm.internal.l.d(r1)
            D0.c r0 = r1.g(r7)
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L26
            r6 = 0
            return r6
        L26:
            M0.v r1 = r6.f11920a
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.g r4 = M0.n.j()     // Catch: java.lang.Throwable -> L46
            M0.y r1 = M0.n.w(r1, r6, r4)     // Catch: java.lang.Throwable -> L46
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L46
            r5 = 1
            boolean r0 = M0.r.b(r1, r2, r0, r5)     // Catch: java.lang.Throwable -> L46
            monitor-exit(r3)
            M0.n.n(r4, r6)
            if (r0 == 0) goto L0
            return r5
        L46:
            r6 = move-exception
            monitor-exit(r3)
            throw r6
        L49:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r5 = this;
            M0.v r0 = r5.f11920a
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r0, r1)
            java.lang.Object r1 = M0.n.f11908c
            monitor-enter(r1)
            M0.g r2 = M0.n.j()     // Catch: java.lang.Throwable -> L2d
            M0.y r0 = M0.n.w(r0, r5, r2)     // Catch: java.lang.Throwable -> L2d
            M0.v r0 = (M0.v) r0     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r3 = M0.r.f11921a     // Catch: java.lang.Throwable -> L2d
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L2d
            D0.l r4 = D0.l.f2486b     // Catch: java.lang.Throwable -> L2f
            r0.f11951c = r4     // Catch: java.lang.Throwable -> L2f
            int r4 = r0.f11952d     // Catch: java.lang.Throwable -> L2f
            int r4 = r4 + 1
            r0.f11952d = r4     // Catch: java.lang.Throwable -> L2f
            int r4 = r0.f11953e     // Catch: java.lang.Throwable -> L2f
            int r4 = r4 + 1
            r0.f11953e = r4     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r1)
            M0.n.n(r2, r5)
            return
        L2d:
            r5 = move-exception
            goto L32
        L2f:
            r5 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            throw r5     // Catch: java.lang.Throwable -> L2d
        L32:
            monitor-exit(r1)
            throw r5
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection<?> r1) {
            r0 = this;
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            boolean r0 = r0.containsAll(r1)
            return r0
    }

    @Override // M0.w
    public final void d(M0.y r2) {
            r1 = this;
            M0.v r0 = r1.f11920a
            r2.f11956b = r0
            M0.v r2 = (M0.v) r2
            r1.f11920a = r2
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void f(int r7, int r8) {
            r6 = this;
        L0:
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            M0.v r1 = r6.f11920a     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r1, r2)     // Catch: java.lang.Throwable -> L53
            M0.y r1 = M0.n.h(r1)     // Catch: java.lang.Throwable -> L53
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L53
            int r2 = r1.f11952d     // Catch: java.lang.Throwable -> L53
            D0.c r1 = r1.f11951c     // Catch: java.lang.Throwable -> L53
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L53
            monitor-exit(r0)
            kotlin.jvm.internal.l.d(r1)
            D0.h r0 = r1.q()
            java.util.List r3 = r0.subList(r7, r8)
            r3.clear()
            D0.c r0 = r0.f()
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L52
            M0.v r1 = r6.f11920a
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.g r4 = M0.n.j()     // Catch: java.lang.Throwable -> L4f
            M0.y r1 = M0.n.w(r1, r6, r4)     // Catch: java.lang.Throwable -> L4f
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L4f
            r5 = 1
            boolean r0 = M0.r.b(r1, r2, r0, r5)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r3)
            M0.n.n(r4, r6)
            if (r0 == 0) goto L0
            goto L52
        L4f:
            r6 = move-exception
            monitor-exit(r3)
            throw r6
        L52:
            return
        L53:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // java.util.List
    public final T get(int r1) {
            r0 = this;
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r1) {
            r0 = this;
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            int r0 = r0.indexOf(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<T> iterator() {
            r0 = this;
            java.util.ListIterator r0 = r0.listIterator()
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r1) {
            r0 = this;
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            int r0 = r0.lastIndexOf(r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator<T> listIterator() {
            r2 = this;
            M0.u r0 = new M0.u
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator<T> listIterator(int r2) {
            r1 = this;
            M0.u r0 = new M0.u
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.List
    public final T remove(int r8) {
            r7 = this;
            java.lang.Object r0 = r7.get(r8)
        L4:
            java.lang.Object r1 = M0.r.f11921a
            monitor-enter(r1)
            M0.v r2 = r7.f11920a     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r2, r3)     // Catch: java.lang.Throwable -> L4c
            M0.y r2 = M0.n.h(r2)     // Catch: java.lang.Throwable -> L4c
            M0.v r2 = (M0.v) r2     // Catch: java.lang.Throwable -> L4c
            int r3 = r2.f11952d     // Catch: java.lang.Throwable -> L4c
            D0.c r2 = r2.f11951c     // Catch: java.lang.Throwable -> L4c
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r1)
            kotlin.jvm.internal.l.d(r2)
            D0.c r1 = r2.u(r8)
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L29
            goto L48
        L29:
            M0.v r2 = r7.f11920a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r2, r4)
            java.lang.Object r4 = M0.n.f11908c
            monitor-enter(r4)
            M0.g r5 = M0.n.j()     // Catch: java.lang.Throwable -> L49
            M0.y r2 = M0.n.w(r2, r7, r5)     // Catch: java.lang.Throwable -> L49
            M0.v r2 = (M0.v) r2     // Catch: java.lang.Throwable -> L49
            r6 = 1
            boolean r1 = M0.r.b(r2, r3, r1, r6)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r4)
            M0.n.n(r5, r7)
            if (r1 == 0) goto L4
        L48:
            return r0
        L49:
            r7 = move-exception
            monitor-exit(r4)
            throw r7
        L4c:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r7) {
            r6 = this;
        L0:
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            M0.v r1 = r6.f11920a     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r1, r2)     // Catch: java.lang.Throwable -> L52
            M0.y r1 = M0.n.h(r1)     // Catch: java.lang.Throwable -> L52
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L52
            int r2 = r1.f11952d     // Catch: java.lang.Throwable -> L52
            D0.c r1 = r1.f11951c     // Catch: java.lang.Throwable -> L52
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L52
            monitor-exit(r0)
            kotlin.jvm.internal.l.d(r1)
            int r0 = r1.indexOf(r7)
            r3 = -1
            if (r0 == r3) goto L26
            D0.c r0 = r1.u(r0)
            goto L27
        L26:
            r0 = r1
        L27:
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L2f
            r6 = 0
            return r6
        L2f:
            M0.v r1 = r6.f11920a
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r1, r3)
            java.lang.Object r3 = M0.n.f11908c
            monitor-enter(r3)
            M0.g r4 = M0.n.j()     // Catch: java.lang.Throwable -> L4f
            M0.y r1 = M0.n.w(r1, r6, r4)     // Catch: java.lang.Throwable -> L4f
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L4f
            r5 = 1
            boolean r0 = M0.r.b(r1, r2, r0, r5)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r3)
            M0.n.n(r4, r6)
            if (r0 == 0) goto L0
            return r5
        L4f:
            r6 = move-exception
            monitor-exit(r3)
            throw r6
        L52:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection<?> r8) {
            r7 = this;
            r0 = 0
        L1:
            java.lang.Object r1 = M0.r.f11921a
            monitor-enter(r1)
            M0.v r2 = r7.f11920a     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r2, r3)     // Catch: java.lang.Throwable -> L51
            M0.y r2 = M0.n.h(r2)     // Catch: java.lang.Throwable -> L51
            M0.v r2 = (M0.v) r2     // Catch: java.lang.Throwable -> L51
            int r3 = r2.f11952d     // Catch: java.lang.Throwable -> L51
            D0.c r2 = r2.f11951c     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L51
            monitor-exit(r1)
            kotlin.jvm.internal.l.d(r2)
            r2.getClass()
            D0.b r1 = new D0.b
            r1.<init>(r8, r0)
            D0.c r1 = r2.s(r1)
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L2e
            return r0
        L2e:
            M0.v r2 = r7.f11920a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r2, r4)
            java.lang.Object r4 = M0.n.f11908c
            monitor-enter(r4)
            M0.g r5 = M0.n.j()     // Catch: java.lang.Throwable -> L4e
            M0.y r2 = M0.n.w(r2, r7, r5)     // Catch: java.lang.Throwable -> L4e
            M0.v r2 = (M0.v) r2     // Catch: java.lang.Throwable -> L4e
            r6 = 1
            boolean r1 = M0.r.b(r2, r3, r1, r6)     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r4)
            M0.n.n(r5, r7)
            if (r1 == 0) goto L1
            return r6
        L4e:
            r7 = move-exception
            monitor-exit(r4)
            throw r7
        L51:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection<?> r3) {
            r2 = this;
            Ck.W r0 = new Ck.W
            r1 = 1
            r0.<init>(r3, r1)
            boolean r2 = M0.r.e(r2, r0)
            return r2
    }

    @Override // java.util.List
    public final T set(int r8, T r9) {
            r7 = this;
            java.lang.Object r0 = r7.get(r8)
        L4:
            java.lang.Object r1 = M0.r.f11921a
            monitor-enter(r1)
            M0.v r2 = r7.f11920a     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"
            kotlin.jvm.internal.l.e(r2, r3)     // Catch: java.lang.Throwable -> L4c
            M0.y r2 = M0.n.h(r2)     // Catch: java.lang.Throwable -> L4c
            M0.v r2 = (M0.v) r2     // Catch: java.lang.Throwable -> L4c
            int r3 = r2.f11952d     // Catch: java.lang.Throwable -> L4c
            D0.c r2 = r2.f11951c     // Catch: java.lang.Throwable -> L4c
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r1)
            kotlin.jvm.internal.l.d(r2)
            D0.c r1 = r2.y(r8, r9)
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L29
            goto L48
        L29:
            M0.v r2 = r7.f11920a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"
            kotlin.jvm.internal.l.e(r2, r4)
            java.lang.Object r4 = M0.n.f11908c
            monitor-enter(r4)
            M0.g r5 = M0.n.j()     // Catch: java.lang.Throwable -> L49
            M0.y r2 = M0.n.w(r2, r7, r5)     // Catch: java.lang.Throwable -> L49
            M0.v r2 = (M0.v) r2     // Catch: java.lang.Throwable -> L49
            r6 = 0
            boolean r1 = M0.r.b(r2, r3, r1, r6)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r4)
            M0.n.n(r5, r7)
            if (r1 == 0) goto L4
        L48:
            return r0
        L49:
            r7 = move-exception
            monitor-exit(r4)
            throw r7
        L4c:
            r7 = move-exception
            monitor-exit(r1)
            throw r7
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r0 = this;
            M0.v r0 = M0.r.c(r0)
            D0.c r0 = r0.f11951c
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.List
    public final java.util.List<T> subList(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto Lc
            if (r2 > r3) goto Lc
            int r0 = r1.size()
            if (r3 > r0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L14
            java.lang.String r0 = "fromIndex or toIndex are out of bounds"
            p506z0.K0.a(r0)
        L14:
            M0.z r0 = new M0.z
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] r1) {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.b(r0, r1)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            M0.v r0 = r3.f11920a
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.l.e(r0, r1)
            M0.y r0 = M0.n.h(r0)
            M0.v r0 = (M0.v) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SnapshotStateList(value="
            r1.<init>(r2)
            D0.c r0 = r0.f11951c
            r1.append(r0)
            java.lang.String r0 = ")@"
            r1.append(r0)
            int r3 = r3.hashCode()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            M0.v r2 = M0.r.c(r2)
            D0.c r2 = r2.f11951c
            int r4 = r2.size()
            r3.writeInt(r4)
            r0 = 0
        Le:
            if (r0 >= r4) goto L1a
            java.lang.Object r1 = r2.get(r0)
            r3.writeValue(r1)
            int r0 = r0 + 1
            goto Le
        L1a:
            return
    }
}
