package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4890h implements java.lang.Iterable<java.lang.Byte>, java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.protobuf.AbstractC4890h.C0647h f55854b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.protobuf.AbstractC4890h.e f55855c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55856a;

    /* JADX INFO: renamed from: com.google.protobuf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends com.google.protobuf.AbstractC4890h.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.google.protobuf.AbstractC4890h f55859c;

        public a(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r1.<init>()
                r1.f55859c = r2
                r0 = 0
                r1.f55857a = r0
                int r2 = r2.size()
                r1.f55858b = r2
                return
        }

        @Override // com.google.protobuf.AbstractC4890h.f
        public final byte e() {
                r2 = this;
                int r0 = r2.f55857a
                int r1 = r2.f55858b
                if (r0 >= r1) goto L11
                int r1 = r0 + 1
                r2.f55857a = r1
                com.google.protobuf.h r2 = r2.f55859c
                byte r2 = r2.q(r0)
                return r2
            L11:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f55857a
                int r1 = r1.f55858b
                if (r0 >= r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b implements com.google.protobuf.AbstractC4890h.f {
        @Override // java.util.Iterator
        public final java.lang.Byte next() {
                r0 = this;
                byte r0 = r0.e()
                java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
                return r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.google.protobuf.AbstractC4890h.e {
        @Override // com.google.protobuf.AbstractC4890h.e
        public final byte[] a(byte[] r1, int r2, int r3) {
                r0 = this;
                int r3 = r3 + r2
                byte[] r0 = java.util.Arrays.copyOfRange(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.google.protobuf.AbstractC4890h.C0647h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55860e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55861f;

        public d(byte[] r2, int r3, int r4) {
                r1 = this;
                r1.<init>(r2)
                int r0 = r3 + r4
                int r2 = r2.length
                com.google.protobuf.AbstractC4890h.e(r3, r0, r2)
                r1.f55860e = r3
                r1.f55861f = r4
                return
        }

        private void readObject(java.io.ObjectInputStream r1) throws java.io.IOException {
                r0 = this;
                java.io.InvalidObjectException r0 = new java.io.InvalidObjectException
                java.lang.String r1 = "BoundedByteStream instances are not to be serialized directly"
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h
        public final int F() {
                r0 = this;
                int r0 = r0.f55860e
                return r0
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final byte d(int r4) {
                r3 = this;
                int r0 = r3.f55861f
                int r1 = r4 + 1
                int r1 = r0 - r1
                r1 = r1 | r4
                if (r1 >= 0) goto L25
                if (r4 >= 0) goto L17
                java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
                java.lang.String r0 = "Index < 0: "
                java.lang.String r4 = F9.c.a(r4, r0)
                r3.<init>(r4)
                throw r3
            L17:
                java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
                java.lang.String r1 = "Index > length: "
                java.lang.String r2 = ", "
                java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
                r3.<init>(r4)
                throw r3
            L25:
                int r0 = r3.f55860e
                int r0 = r0 + r4
                byte[] r3 = r3.f55862d
                r3 = r3[r0]
                return r3
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final void n(int r2, int r3, int r4, byte[] r5) {
                r1 = this;
                int r0 = r1.f55860e
                int r0 = r0 + r2
                byte[] r1 = r1.f55862d
                java.lang.System.arraycopy(r1, r0, r5, r3, r4)
                return
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final byte q(int r2) {
                r1 = this;
                int r0 = r1.f55860e
                int r0 = r0 + r2
                byte[] r1 = r1.f55862d
                r1 = r1[r0]
                return r1
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final int size() {
                r0 = this;
                int r0 = r0.f55861f
                return r0
        }

        public java.lang.Object writeReplace() {
                r1 = this;
                byte[] r1 = r1.A()
                com.google.protobuf.h$h r0 = new com.google.protobuf.h$h
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        byte[] a(byte[] r1, int r2, int r3);
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends java.util.Iterator<java.lang.Byte> {
        byte e();
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g extends com.google.protobuf.AbstractC4890h {
        @Override // com.google.protobuf.AbstractC4890h, java.lang.Iterable
        public final java.util.Iterator<java.lang.Byte> iterator() {
                r1 = this;
                com.google.protobuf.h$a r0 = new com.google.protobuf.h$a
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0647h extends com.google.protobuf.AbstractC4890h.g {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55862d;

        public C0647h(byte[] r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f55862d = r1
                return
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final java.lang.String D(java.nio.charset.Charset r4) {
                r3 = this;
                java.lang.String r0 = new java.lang.String
                int r1 = r3.F()
                int r2 = r3.size()
                byte[] r3 = r3.f55862d
                r0.<init>(r3, r1, r2, r4)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final void E(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.F()
                int r1 = r2.size()
                byte[] r2 = r2.f55862d
                r3.a(r2, r0, r1)
                return
        }

        public int F() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4890h
        public byte d(int r1) {
                r0 = this;
                byte[] r0 = r0.f55862d
                r0 = r0[r1]
                return r0
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final boolean equals(java.lang.Object r7) {
                r6 = this;
                if (r7 != r6) goto L3
                goto L1d
            L3:
                boolean r0 = r7 instanceof com.google.protobuf.AbstractC4890h
                r1 = 0
                if (r0 != 0) goto L9
                goto L2f
            L9:
                int r0 = r6.size()
                r2 = r7
                com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
                int r2 = r2.size()
                if (r0 == r2) goto L17
                goto L2f
            L17:
                int r0 = r6.size()
                if (r0 != 0) goto L1f
            L1d:
                r6 = 1
                return r6
            L1f:
                boolean r0 = r7 instanceof com.google.protobuf.AbstractC4890h.C0647h
                if (r0 == 0) goto Laa
                com.google.protobuf.h$h r7 = (com.google.protobuf.AbstractC4890h.C0647h) r7
                int r0 = r6.f55856a
                int r2 = r7.f55856a
                if (r0 == 0) goto L30
                if (r2 == 0) goto L30
                if (r0 == r2) goto L30
            L2f:
                return r1
            L30:
                int r0 = r6.size()
                int r2 = r7.size()
                if (r0 > r2) goto L8f
                int r2 = r1 + r0
                int r3 = r7.size()
                if (r2 > r3) goto L76
                boolean r3 = r7 instanceof com.google.protobuf.AbstractC4890h.C0647h
                r4 = 0
                if (r3 == 0) goto L69
                int r2 = r6.F()
                int r2 = r2 + r0
                int r0 = r6.F()
                int r3 = r7.F()
                int r3 = r3 + r1
            L55:
                if (r0 >= r2) goto L67
                byte[] r1 = r6.f55862d
                r1 = r1[r0]
                byte[] r5 = r7.f55862d
                r5 = r5[r3]
                if (r1 == r5) goto L62
                goto L75
            L62:
                int r0 = r0 + 1
                int r3 = r3 + 1
                goto L55
            L67:
                r4 = 1
                goto L75
            L69:
                com.google.protobuf.h r7 = r7.y(r1, r2)
                com.google.protobuf.h r6 = r6.y(r4, r0)
                boolean r4 = r7.equals(r6)
            L75:
                return r4
            L76:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Ran off end of other: "
                java.lang.String r3 = ", "
                java.lang.StringBuilder r0 = A.e.d(r2, r1, r3, r0, r3)
                int r7 = r7.size()
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                r6.<init>(r7)
                throw r6
            L8f:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Length too large: "
                r1.<init>(r2)
                r1.append(r0)
                int r6 = r6.size()
                r1.append(r6)
                java.lang.String r6 = r1.toString()
                r7.<init>(r6)
                throw r7
            Laa:
                boolean r6 = r7.equals(r6)
                return r6
        }

        @Override // com.google.protobuf.AbstractC4890h
        public void n(int r1, int r2, int r3, byte[] r4) {
                r0 = this;
                byte[] r0 = r0.f55862d
                java.lang.System.arraycopy(r0, r1, r4, r2, r3)
                return
        }

        @Override // com.google.protobuf.AbstractC4890h
        public byte q(int r1) {
                r0 = this;
                byte[] r0 = r0.f55862d
                r0 = r0[r1]
                return r0
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final boolean r() {
                r3 = this;
                int r0 = r3.F()
                int r1 = r3.size()
                int r1 = r1 + r0
                com.google.protobuf.S0$b r2 = com.google.protobuf.S0.f55818a
                byte[] r3 = r3.f55862d
                boolean r3 = r2.e(r3, r0, r1)
                return r3
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final com.google.protobuf.AbstractC4892i s() {
                r3 = this;
                int r0 = r3.F()
                int r1 = r3.size()
                r2 = 1
                byte[] r3 = r3.f55862d
                com.google.protobuf.i$a r3 = com.google.protobuf.AbstractC4892i.h(r3, r0, r1, r2)
                return r3
        }

        @Override // com.google.protobuf.AbstractC4890h
        public int size() {
                r0 = this;
                byte[] r0 = r0.f55862d
                int r0 = r0.length
                return r0
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final int u(int r3, int r4, int r5) {
                r2 = this;
                int r0 = r2.F()
                int r0 = r0 + r4
                java.nio.charset.Charset r4 = com.google.protobuf.K.f55772a
                r4 = r0
            L8:
                int r1 = r0 + r5
                if (r4 >= r1) goto L16
                int r3 = r3 * 31
                byte[] r1 = r2.f55862d
                r1 = r1[r4]
                int r3 = r3 + r1
                int r4 = r4 + 1
                goto L8
            L16:
                return r3
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final com.google.protobuf.AbstractC4890h y(int r3, int r4) {
                r2 = this;
                int r0 = r2.size()
                int r4 = com.google.protobuf.AbstractC4890h.e(r3, r4, r0)
                if (r4 != 0) goto Ld
                com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f55854b
                return r2
            Ld:
                com.google.protobuf.h$d r0 = new com.google.protobuf.h$d
                int r1 = r2.F()
                int r1 = r1 + r3
                byte[] r2 = r2.f55862d
                r0.<init>(r2, r1, r4)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements com.google.protobuf.AbstractC4890h.e {
        @Override // com.google.protobuf.AbstractC4890h.e
        public final byte[] a(byte[] r2, int r3, int r4) {
                r1 = this;
                byte[] r1 = new byte[r4]
                r0 = 0
                java.lang.System.arraycopy(r2, r3, r1, r0, r4)
                return r1
        }
    }

    static {
            com.google.protobuf.h$h r0 = new com.google.protobuf.h$h
            byte[] r1 = com.google.protobuf.K.f55774c
            r0.<init>(r1)
            com.google.protobuf.AbstractC4890h.f55854b = r0
            boolean r0 = com.google.protobuf.C4884e.a()
            if (r0 == 0) goto L15
            com.google.protobuf.h$i r0 = new com.google.protobuf.h$i
            r0.<init>()
            goto L1a
        L15:
            com.google.protobuf.h$c r0 = new com.google.protobuf.h$c
            r0.<init>()
        L1a:
            com.google.protobuf.AbstractC4890h.f55855c = r0
            return
    }

    public AbstractC4890h() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f55856a = r0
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

    public static com.google.protobuf.AbstractC4890h.C0647h f(byte[] r2, int r3, int r4) {
            int r0 = r3 + r4
            int r1 = r2.length
            e(r3, r0, r1)
            com.google.protobuf.h$h r0 = new com.google.protobuf.h$h
            com.google.protobuf.h$e r1 = com.google.protobuf.AbstractC4890h.f55855c
            byte[] r2 = r1.a(r2, r3, r4)
            r0.<init>(r2)
            return r0
    }

    public static com.google.protobuf.AbstractC4890h.C0647h g(java.lang.String r2) {
            com.google.protobuf.h$h r0 = new com.google.protobuf.h$h
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            byte[] r2 = r2.getBytes(r1)
            r0.<init>(r2)
            return r0
    }

    public final byte[] A() {
            r3 = this;
            int r0 = r3.size()
            if (r0 != 0) goto L9
            byte[] r3 = com.google.protobuf.K.f55774c
            return r3
        L9:
            byte[] r1 = new byte[r0]
            r2 = 0
            r3.n(r2, r2, r0, r1)
            return r1
    }

    public final java.lang.String B(java.nio.charset.Charset r2) {
            r1 = this;
            int r0 = r1.size()
            if (r0 != 0) goto L9
            java.lang.String r1 = ""
            return r1
        L9:
            java.lang.String r1 = r1.D(r2)
            return r1
    }

    public abstract java.lang.String D(java.nio.charset.Charset r1);

    public abstract void E(com.google.protobuf.AbstractC4896k r1) throws java.io.IOException;

    public abstract byte d(int r1);

    public abstract boolean equals(java.lang.Object r1);

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f55856a
            if (r0 != 0) goto L12
            int r0 = r2.size()
            r1 = 0
            int r0 = r2.u(r0, r1, r0)
            if (r0 != 0) goto L10
            r0 = 1
        L10:
            r2.f55856a = r0
        L12:
            return r0
    }

    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.size()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<java.lang.Byte> iterator() {
            r1 = this;
            com.google.protobuf.h$a r0 = new com.google.protobuf.h$a
            r0.<init>(r1)
            return r0
    }

    public abstract void n(int r1, int r2, int r3, byte[] r4);

    public abstract byte q(int r1);

    public abstract boolean r();

    public abstract com.google.protobuf.AbstractC4892i s();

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
            java.lang.String r5 = com.google.protobuf.H0.a(r5)
            goto L37
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            r4 = 47
            com.google.protobuf.h r5 = r5.y(r3, r4)
            java.lang.String r5 = com.google.protobuf.H0.a(r5)
            r2.append(r5)
            java.lang.String r5 = "..."
            r2.append(r5)
            java.lang.String r5 = r2.toString()
        L37:
            java.lang.String r2 = "<ByteString@"
            java.lang.String r3 = " size="
            java.lang.String r4 = " contents=\""
            java.lang.StringBuilder r0 = J3.G.c(r2, r1, r0, r3, r4)
            java.lang.String r1 = "\">"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }

    public abstract int u(int r1, int r2, int r3);

    public abstract com.google.protobuf.AbstractC4890h y(int r1, int r2);
}
