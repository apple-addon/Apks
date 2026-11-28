package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p109ej.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f57407h = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p109ej.c f57409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p109ej.c f57410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57413g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Stack<p109ej.c> f57414a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.Stack r0 = new java.util.Stack
                r0.<init>()
                r1.f57414a = r0
                return
        }

        public final void a(p109ej.c r5) {
                r4 = this;
                boolean r0 = r5.q()
                if (r0 == 0) goto L96
                int r0 = r5.size()
                int[] r1 = p109ej.s.f57407h
                int r0 = java.util.Arrays.binarySearch(r1, r0)
                if (r0 >= 0) goto L17
                int r0 = r0 + 1
                int r0 = -r0
                int r0 = r0 + (-1)
            L17:
                int r2 = r0 + 1
                r2 = r1[r2]
                java.util.Stack<ej.c> r4 = r4.f57414a
                boolean r3 = r4.isEmpty()
                if (r3 != 0) goto L92
                java.lang.Object r3 = r4.peek()
                ej.c r3 = (p109ej.c) r3
                int r3 = r3.size()
                if (r3 < r2) goto L30
                goto L92
            L30:
                r0 = r1[r0]
                java.lang.Object r1 = r4.pop()
                ej.c r1 = (p109ej.c) r1
            L38:
                boolean r2 = r4.isEmpty()
                if (r2 != 0) goto L57
                java.lang.Object r2 = r4.peek()
                ej.c r2 = (p109ej.c) r2
                int r2 = r2.size()
                if (r2 >= r0) goto L57
                java.lang.Object r2 = r4.pop()
                ej.c r2 = (p109ej.c) r2
                ej.s r3 = new ej.s
                r3.<init>(r2, r1)
                r1 = r3
                goto L38
            L57:
                ej.s r0 = new ej.s
                r0.<init>(r1, r5)
            L5c:
                boolean r5 = r4.isEmpty()
                if (r5 != 0) goto L8e
                int[] r5 = p109ej.s.f57407h
                int r1 = r0.f57408b
                int r1 = java.util.Arrays.binarySearch(r5, r1)
                if (r1 >= 0) goto L71
                int r1 = r1 + 1
                int r1 = -r1
                int r1 = r1 + (-1)
            L71:
                int r1 = r1 + 1
                r5 = r5[r1]
                java.lang.Object r1 = r4.peek()
                ej.c r1 = (p109ej.c) r1
                int r1 = r1.size()
                if (r1 >= r5) goto L8e
                java.lang.Object r5 = r4.pop()
                ej.c r5 = (p109ej.c) r5
                ej.s r1 = new ej.s
                r1.<init>(r5, r0)
                r0 = r1
                goto L5c
            L8e:
                r4.push(r0)
                return
            L92:
                r4.push(r5)
                return
            L96:
                boolean r0 = r5 instanceof p109ej.s
                if (r0 == 0) goto La7
                ej.s r5 = (p109ej.s) r5
                ej.c r0 = r5.f57409c
                r4.a(r0)
                ej.c r5 = r5.f57410d
                r4.a(r5)
                return
            La7:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.Class r5 = r5.getClass()
                java.lang.String r5 = java.lang.String.valueOf(r5)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                int r1 = r5.length()
                int r1 = r1 + 49
                r0.<init>(r1)
                java.lang.String r1 = "Has a new type of ByteString been created? Found "
                java.lang.String r5 = J3.B.a(r0, r1, r5)
                r4.<init>(r5)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.util.Iterator<p109ej.o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Stack<p109ej.s> f57415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p109ej.o f57416b;

        public b(p109ej.c r2) {
                r1 = this;
                r1.<init>()
                java.util.Stack r0 = new java.util.Stack
                r0.<init>()
                r1.f57415a = r0
            La:
                boolean r0 = r2 instanceof p109ej.s
                if (r0 == 0) goto L18
                ej.s r2 = (p109ej.s) r2
                java.util.Stack<ej.s> r0 = r1.f57415a
                r0.push(r2)
                ej.c r2 = r2.f57409c
                goto La
            L18:
                ej.o r2 = (p109ej.o) r2
                r1.f57416b = r2
                return
        }

        public final p109ej.o a() {
                r4 = this;
                ej.o r0 = r4.f57416b
                if (r0 == 0) goto L2e
            L4:
                java.util.Stack<ej.s> r1 = r4.f57415a
                boolean r2 = r1.isEmpty()
                if (r2 == 0) goto Le
                r1 = 0
                goto L2b
            Le:
                java.lang.Object r2 = r1.pop()
                ej.s r2 = (p109ej.s) r2
                ej.c r2 = r2.f57410d
            L16:
                boolean r3 = r2 instanceof p109ej.s
                if (r3 == 0) goto L22
                ej.s r2 = (p109ej.s) r2
                r1.push(r2)
                ej.c r2 = r2.f57409c
                goto L16
            L22:
                r1 = r2
                ej.o r1 = (p109ej.o) r1
                byte[] r2 = r1.f57402b
                int r2 = r2.length
                if (r2 != 0) goto L2b
                goto L4
            L2b:
                r4.f57416b = r1
                return r0
            L2e:
                java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
                r4.<init>()
                throw r4
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                ej.o r0 = r0.f57416b
                if (r0 == 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final /* bridge */ /* synthetic */ p109ej.o next() {
                r0 = this;
                ej.o r0 = r0.a()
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

    /* JADX INFO: compiled from: MusicApp */
    public class c implements ej.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ej.s.b f57417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ej.o.a f57418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57419c;

        public c(p109ej.s r3) {
                r2 = this;
                r2.<init>()
                ej.s$b r0 = new ej.s$b
                r0.<init>(r3)
                r2.f57417a = r0
                ej.o r0 = r0.a()
                ej.o$a r1 = new ej.o$a
                r1.<init>(r0)
                r2.f57418b = r1
                int r3 = r3.f57408b
                r2.f57419c = r3
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                int r0 = r0.f57419c
                if (r0 <= 0) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.Byte next() {
                r2 = this;
                ej.o$a r0 = r2.f57418b
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L15
                ej.s$b r0 = r2.f57417a
                ej.o r0 = r0.a()
                ej.o$a r1 = new ej.o$a
                r1.<init>(r0)
                r2.f57418b = r1
            L15:
                int r0 = r2.f57419c
                int r0 = r0 + (-1)
                r2.f57419c = r0
                ej.o$a r2 = r2.f57418b
                byte r2 = r2.e()
                java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
                return r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 1
            r2 = r1
        L7:
            if (r1 <= 0) goto L15
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r0.add(r3)
            int r2 = r2 + r1
            r4 = r2
            r2 = r1
            r1 = r4
            goto L7
        L15:
            r1 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            int r1 = r0.size()
            int[] r1 = new int[r1]
            p109ej.s.f57407h = r1
            r1 = 0
        L28:
            int[] r2 = p109ej.s.f57407h
            int r3 = r2.length
            if (r1 >= r3) goto L3c
            java.lang.Object r3 = r0.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L28
        L3c:
            return
    }

    public s(p109ej.c r3, p109ej.c r4) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f57413g = r0
            r2.f57409c = r3
            r2.f57410d = r4
            int r0 = r3.size()
            r2.f57411e = r0
            int r1 = r4.size()
            int r1 = r1 + r0
            r2.f57408b = r1
            int r3 = r3.n()
            int r4 = r4.n()
            int r3 = java.lang.Math.max(r3, r4)
            int r3 = r3 + 1
            r2.f57412f = r3
            return
    }

    @Override // p109ej.c
    public final int A(int r4, int r5, int r6) {
            r3 = this;
            int r0 = r5 + r6
            ej.c r1 = r3.f57409c
            int r2 = r3.f57411e
            if (r0 > r2) goto Ld
            int r3 = r1.A(r4, r5, r6)
            return r3
        Ld:
            ej.c r3 = r3.f57410d
            if (r5 < r2) goto L17
            int r5 = r5 - r2
            int r3 = r3.A(r4, r5, r6)
            return r3
        L17:
            int r2 = r2 - r5
            int r4 = r1.A(r4, r5, r2)
            r5 = 0
            int r6 = r6 - r2
            int r3 = r3.A(r4, r5, r6)
            return r3
    }

    @Override // p109ej.c
    public final int B() {
            r0 = this;
            int r0 = r0.f57413g
            return r0
    }

    @Override // p109ej.c
    public final java.lang.String D() throws java.io.UnsupportedEncodingException {
            r4 = this;
            java.lang.String r0 = new java.lang.String
            int r1 = r4.f57408b
            if (r1 != 0) goto L9
            byte[] r4 = p109ej.i.f57395a
            goto L10
        L9:
            byte[] r2 = new byte[r1]
            r3 = 0
            r4.g(r3, r3, r1, r2)
            r4 = r2
        L10:
            java.lang.String r1 = "UTF-8"
            r0.<init>(r4, r1)
            return r0
    }

    @Override // p109ej.c
    public final void F(java.io.OutputStream r4, int r5, int r6) throws java.io.IOException {
            r3 = this;
            int r0 = r5 + r6
            ej.c r1 = r3.f57409c
            int r2 = r3.f57411e
            if (r0 > r2) goto Lc
            r1.F(r4, r5, r6)
            return
        Lc:
            ej.c r3 = r3.f57410d
            if (r5 < r2) goto L15
            int r5 = r5 - r2
            r3.F(r4, r5, r6)
            return
        L15:
            int r2 = r2 - r5
            r1.F(r4, r5, r2)
            r5 = 0
            int r6 = r6 - r2
            r3.F(r4, r5, r6)
            return
    }

    public final boolean equals(java.lang.Object r12) {
            r11 = this;
            if (r12 != r11) goto L3
            goto L5a
        L3:
            boolean r0 = r12 instanceof p109ej.c
            r1 = 0
            if (r0 != 0) goto L9
            goto L54
        L9:
            ej.c r12 = (p109ej.c) r12
            int r0 = r12.size()
            int r2 = r11.f57408b
            if (r2 == r0) goto L14
            goto L54
        L14:
            if (r2 != 0) goto L17
            goto L5a
        L17:
            int r0 = r11.f57413g
            if (r0 == 0) goto L26
            int r0 = r12.B()
            if (r0 == 0) goto L26
            int r3 = r11.f57413g
            if (r3 == r0) goto L26
            goto L54
        L26:
            ej.s$b r0 = new ej.s$b
            r0.<init>(r11)
            ej.o r11 = r0.a()
            ej.s$b r3 = new ej.s$b
            r3.<init>(r12)
            ej.o r12 = r3.a()
            r4 = r1
            r5 = r4
            r6 = r5
        L3b:
            byte[] r7 = r11.f57402b
            int r7 = r7.length
            int r7 = r7 - r4
            byte[] r8 = r12.f57402b
            int r8 = r8.length
            int r8 = r8 - r5
            int r9 = java.lang.Math.min(r7, r8)
            if (r4 != 0) goto L4e
            boolean r10 = r11.H(r12, r5, r9)
            goto L52
        L4e:
            boolean r10 = r12.H(r11, r4, r9)
        L52:
            if (r10 != 0) goto L55
        L54:
            return r1
        L55:
            int r6 = r6 + r9
            if (r6 < r2) goto L62
            if (r6 != r2) goto L5c
        L5a:
            r11 = 1
            return r11
        L5c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>()
            throw r11
        L62:
            if (r9 != r7) goto L6a
            ej.o r11 = r0.a()
            r4 = r1
            goto L6b
        L6a:
            int r4 = r4 + r9
        L6b:
            if (r9 != r8) goto L73
            ej.o r12 = r3.a()
            r5 = r1
            goto L3b
        L73:
            int r5 = r5 + r9
            goto L3b
    }

    @Override // p109ej.c
    public final void g(int r4, int r5, int r6, byte[] r7) {
            r3 = this;
            int r0 = r4 + r6
            ej.c r1 = r3.f57409c
            int r2 = r3.f57411e
            if (r0 > r2) goto Lc
            r1.g(r4, r5, r6, r7)
            return
        Lc:
            ej.c r3 = r3.f57410d
            if (r4 < r2) goto L15
            int r4 = r4 - r2
            r3.g(r4, r5, r6, r7)
            return
        L15:
            int r2 = r2 - r4
            r1.g(r4, r5, r2, r7)
            int r5 = r5 + r2
            int r6 = r6 - r2
            r4 = 0
            r3.g(r4, r5, r6, r7)
            return
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f57413g
            if (r0 != 0) goto L10
            int r0 = r2.f57408b
            r1 = 0
            int r0 = r2.y(r0, r1, r0)
            if (r0 != 0) goto Le
            r0 = 1
        Le:
            r2.f57413g = r0
        L10:
            return r0
    }

    @Override // p109ej.c, java.lang.Iterable
    public final java.util.Iterator<java.lang.Byte> iterator() {
            r1 = this;
            ej.s$c r0 = new ej.s$c
            r0.<init>(r1)
            return r0
    }

    @Override // p109ej.c
    public final int n() {
            r0 = this;
            int r0 = r0.f57412f
            return r0
    }

    @Override // p109ej.c
    public final boolean q() {
            r2 = this;
            int[] r0 = p109ej.s.f57407h
            int r1 = r2.f57412f
            r0 = r0[r1]
            int r2 = r2.f57408b
            if (r2 < r0) goto Lc
            r2 = 1
            return r2
        Lc:
            r2 = 0
            return r2
    }

    @Override // p109ej.c
    public final boolean r() {
            r3 = this;
            int r0 = r3.f57411e
            ej.c r1 = r3.f57409c
            r2 = 0
            int r0 = r1.A(r2, r2, r0)
            ej.c r3 = r3.f57410d
            int r1 = r3.size()
            int r3 = r3.A(r0, r2, r1)
            if (r3 != 0) goto L17
            r3 = 1
            return r3
        L17:
            return r2
    }

    @Override // p109ej.c
    public final ej.c.a s() {
            r1 = this;
            ej.s$c r0 = new ej.s$c
            r0.<init>(r1)
            return r0
    }

    @Override // p109ej.c
    public final int size() {
            r0 = this;
            int r0 = r0.f57408b
            return r0
    }

    @Override // p109ej.c
    public final int y(int r4, int r5, int r6) {
            r3 = this;
            int r0 = r5 + r6
            ej.c r1 = r3.f57409c
            int r2 = r3.f57411e
            if (r0 > r2) goto Ld
            int r3 = r1.y(r4, r5, r6)
            return r3
        Ld:
            ej.c r3 = r3.f57410d
            if (r5 < r2) goto L17
            int r5 = r5 - r2
            int r3 = r3.y(r4, r5, r6)
            return r3
        L17:
            int r2 = r2 - r5
            int r4 = r1.y(r4, r5, r2)
            r5 = 0
            int r6 = r6 - r2
            int r3 = r3.y(r4, r5, r6)
            return r3
    }
}
