package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2886i implements java.lang.Iterable<java.lang.Byte>, java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.AbstractC2886i.f f31288b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.AbstractC2886i.d f31289c = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31290a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements java.util.Iterator {
        @Override // java.util.Iterator
        public final java.lang.Object next() {
                r2 = this;
                androidx.glance.appwidget.protobuf.h r2 = (androidx.glance.appwidget.protobuf.C2885h) r2
                int r0 = r2.f31282a
                int r1 = r2.f31283b
                if (r0 >= r1) goto L17
                int r1 = r0 + 1
                r2.f31282a = r1
                androidx.glance.appwidget.protobuf.i r2 = r2.f31284c
                byte r2 = r2.n(r0)
                java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
                return r2
            L17:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.glance.appwidget.protobuf.AbstractC2886i.d {
        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.d
        public final byte[] a(byte[] r1, int r2, int r3) {
                r0 = this;
                int r3 = r3 + r2
                byte[] r0 = java.util.Arrays.copyOfRange(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends androidx.glance.appwidget.protobuf.AbstractC2886i.f {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f31291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f31292f;

        public c(byte[] r2, int r3, int r4) {
                r1 = this;
                r1.<init>(r2)
                int r0 = r3 + r4
                int r2 = r2.length
                androidx.glance.appwidget.protobuf.AbstractC2886i.e(r3, r0, r2)
                r1.f31291e = r3
                r1.f31292f = r4
                return
        }

        private void readObject(java.io.ObjectInputStream r1) throws java.io.IOException {
                r0 = this;
                java.io.InvalidObjectException r0 = new java.io.InvalidObjectException
                java.lang.String r1 = "BoundedByteStream instances are not to be serialized directly"
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final byte d(int r4) {
                r3 = this;
                int r0 = r4 + 1
                int r1 = r3.f31292f
                int r0 = r1 - r0
                r0 = r0 | r4
                if (r0 >= 0) goto L25
                if (r4 >= 0) goto L17
                java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
                java.lang.String r0 = "Index < 0: "
                java.lang.String r4 = F9.c.a(r4, r0)
                r3.<init>(r4)
                throw r3
            L17:
                java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
                java.lang.String r0 = "Index > length: "
                java.lang.String r2 = ", "
                java.lang.String r4 = J3.r.d(r4, r1, r0, r2)
                r3.<init>(r4)
                throw r3
            L25:
                int r0 = r3.f31291e
                int r0 = r0 + r4
                byte[] r3 = r3.f31293d
                r3 = r3[r0]
                return r3
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final void g(int r3, byte[] r4) {
                r2 = this;
                int r0 = r2.f31291e
                byte[] r2 = r2.f31293d
                r1 = 0
                java.lang.System.arraycopy(r2, r0, r4, r1, r3)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final byte n(int r2) {
                r1 = this;
                int r0 = r1.f31291e
                int r0 = r0 + r2
                byte[] r1 = r1.f31293d
                r1 = r1[r0]
                return r1
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final int size() {
                r0 = this;
                int r0 = r0.f31292f
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f
        public final int u() {
                r0 = this;
                int r0 = r0.f31291e
                return r0
        }

        public java.lang.Object writeReplace() {
                r2 = this;
                int r0 = r2.size()
                if (r0 != 0) goto L9
                byte[] r2 = androidx.glance.appwidget.protobuf.C2902z.f31390b
                goto Lf
            L9:
                byte[] r1 = new byte[r0]
                r2.g(r0, r1)
                r2 = r1
            Lf:
                androidx.glance.appwidget.protobuf.i$f r0 = new androidx.glance.appwidget.protobuf.i$f
                r0.<init>(r2)
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        byte[] a(byte[] r1, int r2, int r3);
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends androidx.glance.appwidget.protobuf.AbstractC2886i {
        private static final long serialVersionUID = 1;

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i, java.lang.Iterable
        public final java.util.Iterator<java.lang.Byte> iterator() {
                r1 = this;
                androidx.glance.appwidget.protobuf.h r0 = new androidx.glance.appwidget.protobuf.h
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends androidx.glance.appwidget.protobuf.AbstractC2886i.e {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f31293d;

        public f(byte[] r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f31293d = r1
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public byte d(int r1) {
                r0 = this;
                byte[] r0 = r0.f31293d
                r0 = r0[r1]
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                if (r6 != r5) goto L3
                goto L5e
            L3:
                boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
                if (r0 != 0) goto L8
                goto L57
            L8:
                int r0 = r5.size()
                r1 = r6
                androidx.glance.appwidget.protobuf.i r1 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r1
                int r1 = r1.size()
                if (r0 == r1) goto L16
                goto L57
            L16:
                int r0 = r5.size()
                if (r0 != 0) goto L1d
                goto L5e
            L1d:
                boolean r0 = r6 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i.f
                if (r0 == 0) goto L94
                androidx.glance.appwidget.protobuf.i$f r6 = (androidx.glance.appwidget.protobuf.AbstractC2886i.f) r6
                int r0 = r5.f31290a
                int r1 = r6.f31290a
                if (r0 == 0) goto L2e
                if (r1 == 0) goto L2e
                if (r0 == r1) goto L2e
                goto L57
            L2e:
                int r0 = r5.size()
                int r1 = r6.size()
                if (r0 > r1) goto L79
                int r1 = r6.size()
                if (r0 > r1) goto L60
                int r1 = r5.u()
                int r1 = r1 + r0
                int r0 = r5.u()
                int r2 = r6.u()
            L4b:
                if (r0 >= r1) goto L5e
                byte[] r3 = r5.f31293d
                r3 = r3[r0]
                byte[] r4 = r6.f31293d
                r4 = r4[r2]
                if (r3 == r4) goto L59
            L57:
                r5 = 0
                return r5
            L59:
                int r0 = r0 + 1
                int r2 = r2 + 1
                goto L4b
            L5e:
                r5 = 1
                return r5
            L60:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Ran off end of other: 0, "
                java.lang.String r2 = ", "
                java.lang.StringBuilder r0 = J3.C1334e.c(r0, r1, r2)
                int r6 = r6.size()
                r0.append(r6)
                java.lang.String r6 = r0.toString()
                r5.<init>(r6)
                throw r5
            L79:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Length too large: "
                r1.<init>(r2)
                r1.append(r0)
                int r5 = r5.size()
                r1.append(r5)
                java.lang.String r5 = r1.toString()
                r6.<init>(r5)
                throw r6
            L94:
                boolean r5 = r6.equals(r5)
                return r5
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public void g(int r2, byte[] r3) {
                r1 = this;
                r0 = 0
                byte[] r1 = r1.f31293d
                java.lang.System.arraycopy(r1, r0, r3, r0, r2)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public byte n(int r1) {
                r0 = this;
                byte[] r0 = r0.f31293d
                r0 = r0[r1]
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final int q(int r4, int r5) {
                r3 = this;
                int r0 = r3.u()
                java.nio.charset.Charset r1 = androidx.glance.appwidget.protobuf.C2902z.f31389a
                r1 = r0
            L7:
                int r2 = r0 + r5
                if (r1 >= r2) goto L15
                int r4 = r4 * 31
                byte[] r2 = r3.f31293d
                r2 = r2[r1]
                int r4 = r4 + r2
                int r1 = r1 + 1
                goto L7
            L15:
                return r4
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final androidx.glance.appwidget.protobuf.AbstractC2886i.f r(int r3) {
                r2 = this;
                r0 = 0
                int r1 = r2.size()
                int r3 = androidx.glance.appwidget.protobuf.AbstractC2886i.e(r0, r3, r1)
                if (r3 != 0) goto Le
                androidx.glance.appwidget.protobuf.i$f r2 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
                return r2
            Le:
                androidx.glance.appwidget.protobuf.i$c r0 = new androidx.glance.appwidget.protobuf.i$c
                int r1 = r2.u()
                byte[] r2 = r2.f31293d
                r0.<init>(r2, r1, r3)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final void s(androidx.glance.appwidget.protobuf.AbstractC2889l r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.u()
                int r1 = r2.size()
                byte[] r2 = r2.f31293d
                r3.a(r2, r0, r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public int size() {
                r0 = this;
                byte[] r0 = r0.f31293d
                int r0 = r0.length
                return r0
        }

        public int u() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements androidx.glance.appwidget.protobuf.AbstractC2886i.d {
        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.d
        public final byte[] a(byte[] r2, int r3, int r4) {
                r1 = this;
                byte[] r1 = new byte[r4]
                r0 = 0
                java.lang.System.arraycopy(r2, r3, r1, r0, r4)
                return r1
        }
    }

    static {
            androidx.glance.appwidget.protobuf.i$f r0 = new androidx.glance.appwidget.protobuf.i$f
            byte[] r1 = androidx.glance.appwidget.protobuf.C2902z.f31390b
            r0.<init>(r1)
            androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b = r0
            boolean r0 = androidx.glance.appwidget.protobuf.C2881d.a()
            if (r0 == 0) goto L15
            androidx.glance.appwidget.protobuf.i$g r0 = new androidx.glance.appwidget.protobuf.i$g
            r0.<init>()
            goto L1a
        L15:
            androidx.glance.appwidget.protobuf.i$b r0 = new androidx.glance.appwidget.protobuf.i$b
            r0.<init>()
        L1a:
            androidx.glance.appwidget.protobuf.AbstractC2886i.f31289c = r0
            return
    }

    public AbstractC2886i() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f31290a = r0
            return
    }

    public static int e(int r3, int r4, int r5) {
            int r0 = r4 - r3
            r1 = r3 | r4
            r1 = r1 | r0
            int r2 = r5 - r4
            r1 = r1 | r2
            if (r1 >= 0) goto L38
            if (r3 < 0) goto L2a
            if (r4 >= r3) goto L1c
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Beginning index larger than ending index: "
            java.lang.String r1 = ", "
            java.lang.String r3 = J3.r.d(r3, r4, r0, r1)
            r5.<init>(r3)
            throw r5
        L1c:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "End index: "
            java.lang.String r1 = " >= "
            java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
            r3.<init>(r4)
            throw r3
        L2a:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "Beginning index: "
            java.lang.String r0 = " < 0"
            java.lang.String r3 = J3.C1358q.d(r3, r5, r0)
            r4.<init>(r3)
            throw r4
        L38:
            return r0
    }

    public static androidx.glance.appwidget.protobuf.AbstractC2886i.f f(byte[] r2, int r3, int r4) {
            int r0 = r3 + r4
            int r1 = r2.length
            e(r3, r0, r1)
            androidx.glance.appwidget.protobuf.i$f r0 = new androidx.glance.appwidget.protobuf.i$f
            androidx.glance.appwidget.protobuf.i$d r1 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31289c
            byte[] r2 = r1.a(r2, r3, r4)
            r0.<init>(r2)
            return r0
    }

    public abstract byte d(int r1);

    public abstract boolean equals(java.lang.Object r1);

    public abstract void g(int r1, byte[] r2);

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f31290a
            if (r0 != 0) goto L11
            int r0 = r1.size()
            int r0 = r1.q(r0, r0)
            if (r0 != 0) goto Lf
            r0 = 1
        Lf:
            r1.f31290a = r0
        L11:
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<java.lang.Byte> iterator() {
            r1 = this;
            androidx.glance.appwidget.protobuf.h r0 = new androidx.glance.appwidget.protobuf.h
            r0.<init>(r1)
            return r0
    }

    public abstract byte n(int r1);

    public abstract int q(int r1, int r2);

    public abstract androidx.glance.appwidget.protobuf.AbstractC2886i.f r(int r1);

    public abstract void s(androidx.glance.appwidget.protobuf.AbstractC2889l r1) throws java.io.IOException;

    public abstract int size();

    public final java.lang.String toString() {
            r5 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            int r0 = java.lang.System.identityHashCode(r5)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            int r1 = r5.size()
            int r2 = r5.size()
            r3 = 50
            if (r2 > r3) goto L1b
            java.lang.String r5 = p229kg.b.b(r5)
            goto L36
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 47
            androidx.glance.appwidget.protobuf.i$f r5 = r5.r(r3)
            java.lang.String r5 = p229kg.b.b(r5)
            r2.append(r5)
            java.lang.String r5 = "..."
            r2.append(r5)
            java.lang.String r5 = r2.toString()
        L36:
            java.lang.String r2 = "<ByteString@"
            java.lang.String r3 = " size="
            java.lang.String r4 = " contents=\""
            java.lang.StringBuilder r0 = J3.G.c(r2, r1, r0, r3, r4)
            java.lang.String r1 = "\">"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
