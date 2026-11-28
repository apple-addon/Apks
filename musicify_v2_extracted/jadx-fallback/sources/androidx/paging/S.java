package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S<T> implements T4.g0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.paging.S<java.lang.Object> f32598e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f32599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32602d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32603a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.S.a.f32603a = r0
                return
        }
    }

    static {
            androidx.paging.S r0 = new androidx.paging.S
            androidx.paging.C$b<java.lang.Object> r1 = androidx.paging.C.b.f32458g
            r0.<init>(r1)
            androidx.paging.S.f32598e = r0
            return
    }

    public S(androidx.paging.C.b<T> r3) {
            r2 = this;
            java.lang.String r0 = "insertEvent"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.List<androidx.paging.n0<T>> r0 = r3.f32460b
            int r1 = r3.f32461c
            int r3 = r3.f32462d
            r2.<init>(r0, r1, r3)
            return
    }

    public S(java.util.List<androidx.paging.n0<T>> r3, int r4, int r5) {
            r2 = this;
            java.lang.String r0 = "pages"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.ArrayList r0 = p042bi.v.O0(r0)
            r2.f32599a = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L18:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r3.next()
            androidx.paging.n0 r1 = (androidx.paging.n0) r1
            java.util.List<T> r1 = r1.f32827b
            int r1 = r1.size()
            int r0 = r0 + r1
            goto L18
        L2c:
            r2.f32600b = r0
            r2.f32601c = r4
            r2.f32602d = r5
            return
    }

    public final androidx.paging.o0.a a(int r11) {
            r10 = this;
            int r0 = r10.f32601c
            int r0 = r11 - r0
            r1 = 0
        L5:
            java.util.ArrayList r2 = r10.f32599a
            java.lang.Object r3 = r2.get(r1)
            androidx.paging.n0 r3 = (androidx.paging.n0) r3
            java.util.List<T> r3 = r3.f32827b
            int r3 = r3.size()
            if (r0 < r3) goto L2b
            int r3 = p042bi.o.s(r2)
            if (r1 >= r3) goto L2b
            java.lang.Object r2 = r2.get(r1)
            androidx.paging.n0 r2 = (androidx.paging.n0) r2
            java.util.List<T> r2 = r2.f32827b
            int r2 = r2.size()
            int r0 = r0 - r2
            int r1 = r1 + 1
            goto L5
        L2b:
            java.lang.Object r1 = r2.get(r1)
            androidx.paging.n0 r1 = (androidx.paging.n0) r1
            int r2 = r10.f32601c
            int r6 = r11 - r2
            int r2 = r10.getSize()
            int r2 = r2 - r11
            int r11 = r10.f32602d
            int r2 = r2 - r11
            r11 = 1
            int r7 = r2 + (-1)
            int r8 = r10.b()
            int r9 = r10.c()
            androidx.paging.o0$a r3 = new androidx.paging.o0$a
            java.util.List<java.lang.Integer> r10 = r1.f32829d
            if (r10 == 0) goto L65
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            ui.f r2 = p042bi.o.r(r2)
            boolean r2 = r2.g(r0)
            if (r2 != r11) goto L65
            java.lang.Object r10 = r10.get(r0)
            java.lang.Number r10 = (java.lang.Number) r10
            int r0 = r10.intValue()
        L65:
            r5 = r0
            int r4 = r1.f32828c
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
    }

    public final int b() {
            r4 = this;
            java.util.ArrayList r4 = r4.f32599a
            java.lang.Object r4 = p042bi.v.b0(r4)
            androidx.paging.n0 r4 = (androidx.paging.n0) r4
            int[] r4 = r4.f32826a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            if (r0 != 0) goto L14
            r4 = 0
            goto L2a
        L14:
            r0 = 0
            r0 = r4[r0]
            int r1 = r4.length
            r2 = 1
            int r1 = r1 - r2
            if (r2 > r1) goto L26
        L1c:
            r3 = r4[r2]
            if (r0 <= r3) goto L21
            r0 = r3
        L21:
            if (r2 == r1) goto L26
            int r2 = r2 + 1
            goto L1c
        L26:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L2a:
            kotlin.jvm.internal.l.d(r4)
            int r4 = r4.intValue()
            return r4
    }

    public final int c() {
            r4 = this;
            java.util.ArrayList r4 = r4.f32599a
            java.lang.Object r4 = p042bi.v.l0(r4)
            androidx.paging.n0 r4 = (androidx.paging.n0) r4
            int[] r4 = r4.f32826a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length
            if (r0 != 0) goto L14
            r4 = 0
            goto L2a
        L14:
            r0 = 0
            r0 = r4[r0]
            int r1 = r4.length
            r2 = 1
            int r1 = r1 - r2
            if (r2 > r1) goto L26
        L1c:
            r3 = r4[r2]
            if (r0 >= r3) goto L21
            r0 = r3
        L21:
            if (r2 == r1) goto L26
            int r2 = r2 + 1
            goto L1c
        L26:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L2a:
            kotlin.jvm.internal.l.d(r4)
            int r4 = r4.intValue()
            return r4
    }

    @Override // T4.g0
    public final int d() {
            r0 = this;
            int r0 = r0.f32600b
            return r0
    }

    public final androidx.paging.X<T> e(androidx.paging.C<T> r10) {
            r9 = this;
            java.lang.String r0 = "pageEvent"
            kotlin.jvm.internal.l.g(r10, r0)
            boolean r0 = r10 instanceof androidx.paging.C.b
            java.util.ArrayList r1 = r9.f32599a
            r2 = 0
            r3 = 1
            if (r0 == 0) goto Lc0
            androidx.paging.C$b r10 = (androidx.paging.C.b) r10
            java.util.List<androidx.paging.n0<T>> r0 = r10.f32460b
            r4 = r0
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r5 = r4.iterator()
            r6 = r2
        L19:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L2d
            java.lang.Object r7 = r5.next()
            androidx.paging.n0 r7 = (androidx.paging.n0) r7
            java.util.List<T> r7 = r7.f32827b
            int r7 = r7.size()
            int r6 = r6 + r7
            goto L19
        L2d:
            int[] r5 = androidx.paging.S.a.f32603a
            T4.D r7 = r10.f32459a
            int r7 = r7.ordinal()
            r5 = r5[r7]
            if (r5 == r3) goto Lb8
            r3 = 2
            if (r5 == r3) goto L83
            r2 = 3
            if (r5 != r2) goto L7d
            int r2 = r9.f32602d
            int r3 = r9.f32600b
            int r5 = r1.size()
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r5, r0)
            int r0 = r9.f32600b
            int r0 = r0 + r6
            r9.f32600b = r0
            int r10 = r10.f32462d
            r9.f32602d = r10
            int r10 = r9.f32601c
            int r10 = r10 + r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r4.iterator()
        L61:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L75
            java.lang.Object r3 = r1.next()
            androidx.paging.n0 r3 = (androidx.paging.n0) r3
            java.util.List<T> r3 = r3.f32827b
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            p042bi.s.D(r3, r0)
            goto L61
        L75:
            int r9 = r9.f32602d
            androidx.paging.X$a r1 = new androidx.paging.X$a
            r1.<init>(r10, r9, r2, r0)
            return r1
        L7d:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L83:
            int r3 = r9.f32601c
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r2, r0)
            int r0 = r9.f32600b
            int r0 = r0 + r6
            r9.f32600b = r0
            int r10 = r10.f32461c
            r9.f32601c = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r0 = r4.iterator()
        L9c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb0
            java.lang.Object r1 = r0.next()
            androidx.paging.n0 r1 = (androidx.paging.n0) r1
            java.util.List<T> r1 = r1.f32827b
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            p042bi.s.D(r1, r10)
            goto L9c
        Lb0:
            int r9 = r9.f32601c
            androidx.paging.X$d r0 = new androidx.paging.X$d
            r0.<init>(r10, r9, r3)
            return r0
        Lb8:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106"
            r9.<init>(r10)
            throw r9
        Lc0:
            boolean r0 = r10 instanceof androidx.paging.C.a
            if (r0 == 0) goto L120
            androidx.paging.C$a r10 = (androidx.paging.C.a) r10
            ui.f r0 = new ui.f
            int r4 = r10.f32455c
            int r5 = r10.f32454b
            r0.<init>(r5, r4, r3)
            java.util.Iterator r1 = r1.iterator()
            r3 = r2
        Ld4:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lfc
            java.lang.Object r4 = r1.next()
            androidx.paging.n0 r4 = (androidx.paging.n0) r4
            int[] r5 = r4.f32826a
            int r6 = r5.length
            r7 = r2
        Le4:
            if (r7 >= r6) goto Ld4
            r8 = r5[r7]
            boolean r8 = r0.g(r8)
            if (r8 == 0) goto Lf9
            java.util.List<T> r4 = r4.f32827b
            int r4 = r4.size()
            int r3 = r3 + r4
            r1.remove()
            goto Ld4
        Lf9:
            int r7 = r7 + 1
            goto Le4
        Lfc:
            int r0 = r9.f32600b
            int r0 = r0 - r3
            r9.f32600b = r0
            T4.D r1 = T4.D.PREPEND
            T4.D r2 = r10.f32453a
            int r10 = r10.f32456d
            if (r2 != r1) goto L113
            int r0 = r9.f32601c
            r9.f32601c = r10
            androidx.paging.X$c r9 = new androidx.paging.X$c
            r9.<init>(r3, r10, r0)
            return r9
        L113:
            int r1 = r9.f32602d
            r9.f32602d = r10
            androidx.paging.X$b r2 = new androidx.paging.X$b
            int r9 = r9.f32601c
            int r9 = r9 + r0
            r2.<init>(r9, r3, r10, r1)
            return r2
        L120:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106"
            r9.<init>(r10)
            throw r9
    }

    @Override // T4.g0
    public final int f() {
            r0 = this;
            int r0 = r0.f32601c
            return r0
    }

    @Override // T4.g0
    public final T getItem(int r4) {
            r3 = this;
            java.util.ArrayList r3 = r3.f32599a
            int r0 = r3.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            java.lang.Object r2 = r3.get(r1)
            androidx.paging.n0 r2 = (androidx.paging.n0) r2
            java.util.List<T> r2 = r2.f32827b
            int r2 = r2.size()
            if (r2 <= r4) goto L18
            goto L1c
        L18:
            int r4 = r4 - r2
            int r1 = r1 + 1
            goto L7
        L1c:
            java.lang.Object r3 = r3.get(r1)
            androidx.paging.n0 r3 = (androidx.paging.n0) r3
            java.util.List<T> r3 = r3.f32827b
            java.lang.Object r3 = r3.get(r4)
            return r3
    }

    @Override // T4.g0
    public final int getSize() {
            r2 = this;
            int r0 = r2.f32601c
            int r1 = r2.f32600b
            int r0 = r0 + r1
            int r2 = r2.f32602d
            int r0 = r0 + r2
            return r0
    }

    @Override // T4.g0
    public final int n() {
            r0 = this;
            int r0 = r0.f32602d
            return r0
    }

    public final java.lang.String toString() {
            r7 = this;
            int r0 = r7.f32600b
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L8:
            if (r2 >= r0) goto L14
            java.lang.Object r3 = r7.getItem(r2)
            r1.add(r3)
            int r2 = r2 + 1
            goto L8
        L14:
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[("
            r1.<init>(r2)
            int r2 = r7.f32601c
            r1.append(r2)
            java.lang.String r2 = " placeholders), "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = ", ("
            r1.append(r0)
            int r7 = r7.f32602d
            java.lang.String r0 = " placeholders)]"
            java.lang.String r7 = G8.m.b(r7, r0, r1)
            return r7
    }
}
