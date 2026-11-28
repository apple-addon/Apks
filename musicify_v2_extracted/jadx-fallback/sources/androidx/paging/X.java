package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class X<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends androidx.paging.X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f32643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32645d;

        public a(int r1, int r2, int r3, java.util.ArrayList r4) {
                r0 = this;
                r0.<init>()
                r0.f32642a = r1
                r0.f32643b = r4
                r0.f32644c = r2
                r0.f32645d = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.paging.X.a
                if (r0 == 0) goto L24
                androidx.paging.X$a r3 = (androidx.paging.X.a) r3
                int r0 = r3.f32642a
                int r1 = r2.f32642a
                if (r1 != r0) goto L24
                java.util.ArrayList r0 = r2.f32643b
                java.util.ArrayList r1 = r3.f32643b
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L24
                int r0 = r2.f32644c
                int r1 = r3.f32644c
                if (r0 != r1) goto L24
                int r2 = r2.f32645d
                int r3 = r3.f32645d
                if (r2 != r3) goto L24
                r2 = 1
                return r2
            L24:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f32642a
                int r0 = java.lang.Integer.hashCode(r0)
                java.util.ArrayList r1 = r2.f32643b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r0 = r2.f32644c
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 + r1
                int r2 = r2.f32645d
                int r2 = java.lang.Integer.hashCode(r2)
                int r2 = r2 + r0
                return r2
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PagingDataEvent.Append loaded "
                r0.<init>(r1)
                java.util.ArrayList r1 = r3.f32643b
                int r2 = r1.size()
                r0.append(r2)
                java.lang.String r2 = " items (\n                    |   startIndex: "
                r0.append(r2)
                int r2 = r3.f32642a
                r0.append(r2)
                java.lang.String r2 = "\n                    |   first item: "
                r0.append(r2)
                java.lang.Object r2 = p042bi.v.d0(r1)
                r0.append(r2)
                java.lang.String r2 = "\n                    |   last item: "
                r0.append(r2)
                java.lang.Object r1 = p042bi.v.m0(r1)
                r0.append(r1)
                java.lang.String r1 = "\n                    |   newPlaceholdersBefore: "
                r0.append(r1)
                int r1 = r3.f32644c
                r0.append(r1)
                java.lang.String r1 = "\n                    |   oldPlaceholdersBefore: "
                r0.append(r1)
                int r3 = r3.f32645d
                r0.append(r3)
                java.lang.String r3 = "\n                    |)\n                    |"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                java.lang.String r3 = Gj.s.m(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends androidx.paging.X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32649d;

        public b(int r1, int r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f32646a = r1
                r0.f32647b = r2
                r0.f32648c = r3
                r0.f32649d = r4
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.paging.X.b
                if (r0 == 0) goto L20
                androidx.paging.X$b r3 = (androidx.paging.X.b) r3
                int r0 = r3.f32646a
                int r1 = r2.f32646a
                if (r1 != r0) goto L20
                int r0 = r2.f32647b
                int r1 = r3.f32647b
                if (r0 != r1) goto L20
                int r0 = r2.f32648c
                int r1 = r3.f32648c
                if (r0 != r1) goto L20
                int r2 = r2.f32649d
                int r3 = r3.f32649d
                if (r2 != r3) goto L20
                r2 = 1
                return r2
            L20:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f32646a
                int r0 = java.lang.Integer.hashCode(r0)
                int r1 = r2.f32647b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                int r0 = r2.f32648c
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 + r1
                int r2 = r2.f32649d
                int r2 = java.lang.Integer.hashCode(r2)
                int r2 = r2 + r0
                return r2
        }

        public final java.lang.String toString() {
                r5 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PagingDataEvent.DropAppend dropped "
                r0.<init>(r1)
                int r1 = r5.f32647b
                r0.append(r1)
                java.lang.String r2 = " items (\n                    |   startIndex: "
                r0.append(r2)
                int r2 = r5.f32646a
                java.lang.String r3 = "\n                    |   dropCount: "
                java.lang.String r4 = "\n                    |   newPlaceholdersBefore: "
                I3.C1283d.f(r0, r2, r3, r1, r4)
                int r1 = r5.f32648c
                r0.append(r1)
                java.lang.String r1 = "\n                    |   oldPlaceholdersBefore: "
                r0.append(r1)
                int r5 = r5.f32649d
                r0.append(r5)
                java.lang.String r5 = "\n                    |)\n                    |"
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                java.lang.String r5 = Gj.s.m(r5)
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends androidx.paging.X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32652c;

        public c(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f32650a = r1
                r0.f32651b = r2
                r0.f32652c = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.paging.X.c
                if (r0 == 0) goto L1a
                androidx.paging.X$c r3 = (androidx.paging.X.c) r3
                int r0 = r3.f32650a
                int r1 = r2.f32650a
                if (r1 != r0) goto L1a
                int r0 = r2.f32651b
                int r1 = r3.f32651b
                if (r0 != r1) goto L1a
                int r2 = r2.f32652c
                int r3 = r3.f32652c
                if (r2 != r3) goto L1a
                r2 = 1
                return r2
            L1a:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f32650a
                int r0 = java.lang.Integer.hashCode(r0)
                int r1 = r2.f32651b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                int r2 = r2.f32652c
                int r2 = java.lang.Integer.hashCode(r2)
                int r2 = r2 + r1
                return r2
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PagingDataEvent.DropPrepend dropped "
                r0.<init>(r1)
                int r1 = r4.f32650a
                java.lang.String r2 = " items (\n                    |   dropCount: "
                java.lang.String r3 = "\n                    |   newPlaceholdersBefore: "
                I3.C1283d.f(r0, r1, r2, r1, r3)
                int r1 = r4.f32651b
                r0.append(r1)
                java.lang.String r1 = "\n                    |   oldPlaceholdersBefore: "
                r0.append(r1)
                int r4 = r4.f32652c
                r0.append(r4)
                java.lang.String r4 = "\n                    |)\n                    |"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                java.lang.String r4 = Gj.s.m(r4)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends androidx.paging.X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f32653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32655c;

        public d(java.util.ArrayList r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f32653a = r1
                r0.f32654b = r2
                r0.f32655c = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.paging.X.d
                if (r0 == 0) goto L1e
                androidx.paging.X$d r3 = (androidx.paging.X.d) r3
                java.util.ArrayList r0 = r3.f32653a
                java.util.ArrayList r1 = r2.f32653a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L1e
                int r0 = r2.f32654b
                int r1 = r3.f32654b
                if (r0 != r1) goto L1e
                int r2 = r2.f32655c
                int r3 = r3.f32655c
                if (r2 != r3) goto L1e
                r2 = 1
                return r2
            L1e:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                java.util.ArrayList r0 = r2.f32653a
                int r0 = r0.hashCode()
                int r1 = r2.f32654b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                int r2 = r2.f32655c
                int r2 = java.lang.Integer.hashCode(r2)
                int r2 = r2 + r1
                return r2
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PagingDataEvent.Prepend loaded "
                r0.<init>(r1)
                java.util.ArrayList r1 = r3.f32653a
                int r2 = r1.size()
                r0.append(r2)
                java.lang.String r2 = " items (\n                    |   first item: "
                r0.append(r2)
                java.lang.Object r2 = p042bi.v.d0(r1)
                r0.append(r2)
                java.lang.String r2 = "\n                    |   last item: "
                r0.append(r2)
                java.lang.Object r1 = p042bi.v.m0(r1)
                r0.append(r1)
                java.lang.String r1 = "\n                    |   newPlaceholdersBefore: "
                r0.append(r1)
                int r1 = r3.f32654b
                r0.append(r1)
                java.lang.String r1 = "\n                    |   oldPlaceholdersBefore: "
                r0.append(r1)
                int r3 = r3.f32655c
                r0.append(r3)
                java.lang.String r3 = "\n                    |)\n                    |"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                java.lang.String r3 = Gj.s.m(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends androidx.paging.X<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.paging.S f32656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T4.g0<T> f32657b;

        public e(androidx.paging.S r2, T4.g0 r3) {
                r1 = this;
                java.lang.String r0 = "previousList"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f32656a = r2
                r1.f32657b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                boolean r0 = r5 instanceof androidx.paging.X.e
                if (r0 == 0) goto L56
                androidx.paging.S r0 = r4.f32656a
                int r1 = r0.f32601c
                androidx.paging.X$e r5 = (androidx.paging.X.e) r5
                androidx.paging.S r2 = r5.f32656a
                int r3 = r2.f32601c
                if (r1 != r3) goto L56
                int r1 = r0.f32602d
                int r2 = r2.f32602d
                if (r1 != r2) goto L56
                int r1 = r0.getSize()
                androidx.paging.S r2 = r5.f32656a
                int r3 = r2.getSize()
                if (r1 != r3) goto L56
                int r0 = r0.f32600b
                int r1 = r2.f32600b
                if (r0 != r1) goto L56
                T4.g0<T> r4 = r4.f32657b
                int r0 = r4.f()
                T4.g0<T> r5 = r5.f32657b
                int r1 = r5.f()
                if (r0 != r1) goto L56
                int r0 = r4.n()
                int r1 = r5.n()
                if (r0 != r1) goto L56
                int r0 = r4.getSize()
                int r1 = r5.getSize()
                if (r0 != r1) goto L56
                int r4 = r4.d()
                int r5 = r5.d()
                if (r4 != r5) goto L56
                r4 = 1
                return r4
            L56:
                r4 = 0
                return r4
        }

        public final int hashCode() {
                r1 = this;
                androidx.paging.S r0 = r1.f32656a
                int r0 = r0.hashCode()
                T4.g0<T> r1 = r1.f32657b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r5 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PagingDataEvent.Refresh loaded newList\n                    |   newList (\n                    |       placeholdersBefore: "
                r0.<init>(r1)
                androidx.paging.S r1 = r5.f32656a
                int r2 = r1.f32601c
                r0.append(r2)
                java.lang.String r2 = "\n                    |       placeholdersAfter: "
                r0.append(r2)
                int r3 = r1.f32602d
                r0.append(r3)
                java.lang.String r3 = "\n                    |       size: "
                r0.append(r3)
                int r4 = r1.getSize()
                r0.append(r4)
                java.lang.String r4 = "\n                    |       dataCount: "
                r0.append(r4)
                int r1 = r1.f32600b
                r0.append(r1)
                java.lang.String r1 = "\n                    |   )\n                    |   previousList (\n                    |       placeholdersBefore: "
                r0.append(r1)
                T4.g0<T> r5 = r5.f32657b
                int r1 = r5.f()
                r0.append(r1)
                r0.append(r2)
                int r1 = r5.n()
                r0.append(r1)
                r0.append(r3)
                int r1 = r5.getSize()
                r0.append(r1)
                r0.append(r4)
                int r5 = r5.d()
                r0.append(r5)
                java.lang.String r5 = "\n                    |   )\n                    |"
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                java.lang.String r5 = Gj.s.m(r5)
                return r5
        }
    }

    public X() {
            r0 = this;
            r0.<init>()
            return
    }
}
