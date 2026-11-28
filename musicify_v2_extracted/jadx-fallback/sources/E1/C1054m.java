package E1;

/* JADX INFO: renamed from: E1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1054m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1.C f3137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3141e;

    public C1054m(p507z1.C7015c r3, long r4) {
            r2 = this;
            r2.<init>()
            E1.C r0 = new E1.C
            java.lang.String r1 = r3.f86347b
            r0.<init>()
            r0.f3050a = r1
            r1 = -1
            r0.f3052c = r1
            r0.f3053d = r1
            r2.f3137a = r0
            int r0 = p507z1.W.g(r4)
            r2.f3138b = r0
            int r0 = p507z1.W.f(r4)
            r2.f3139c = r0
            r2.f3140d = r1
            r2.f3141e = r1
            int r2 = p507z1.W.g(r4)
            int r4 = p507z1.W.f(r4)
            java.lang.String r5 = ") offset is outside of text region "
            java.lang.String r3 = r3.f86347b
            if (r2 < 0) goto L67
            int r0 = r3.length()
            if (r2 > r0) goto L67
            if (r4 < 0) goto L50
            int r0 = r3.length()
            if (r4 > r0) goto L50
            if (r2 > r4) goto L42
            return
        L42:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Do not set reversed range: "
            java.lang.String r0 = " > "
            java.lang.String r2 = J3.r.d(r2, r4, r5, r0)
            r3.<init>(r2)
            throw r3
        L50:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "end ("
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r0, r5)
            int r3 = r3.length()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3)
            throw r2
        L67:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "start ("
            java.lang.StringBuilder r2 = J3.C1334e.c(r2, r0, r5)
            int r3 = r3.length()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4.<init>(r2)
            throw r4
    }

    public final void a(int r5, int r6) {
            r4 = this;
            long r0 = Nj.C1727u0.d(r5, r6)
            E1.C r2 = r4.f3137a
            java.lang.String r3 = ""
            r2.b(r5, r6, r3)
            int r5 = r4.f3138b
            int r6 = r4.f3139c
            long r5 = Nj.C1727u0.d(r5, r6)
            long r5 = com.apple.android.music.library3.Q0.I(r5, r0)
            int r2 = p507z1.W.g(r5)
            r4.j(r2)
            int r5 = p507z1.W.f(r5)
            r4.i(r5)
            boolean r5 = r4.e()
            if (r5 == 0) goto L4f
            int r5 = r4.f3140d
            int r6 = r4.f3141e
            long r5 = Nj.C1727u0.d(r5, r6)
            long r5 = com.apple.android.music.library3.Q0.I(r5, r0)
            boolean r0 = p507z1.W.d(r5)
            if (r0 == 0) goto L43
            r5 = -1
            r4.f3140d = r5
            r4.f3141e = r5
            return
        L43:
            int r0 = p507z1.W.g(r5)
            r4.f3140d = r0
            int r5 = p507z1.W.f(r5)
            r4.f3141e = r5
        L4f:
            return
    }

    public final char b(int r5) {
            r4 = this;
            E1.C r4 = r4.f3137a
            E1.o r0 = r4.f3051b
            if (r0 != 0) goto Ld
            java.lang.String r4 = r4.f3050a
            char r4 = r4.charAt(r5)
            return r4
        Ld:
            int r1 = r4.f3052c
            if (r5 >= r1) goto L18
            java.lang.String r4 = r4.f3050a
            char r4 = r4.charAt(r5)
            return r4
        L18:
            int r1 = r0.f3142a
            int r2 = r0.a()
            int r1 = r1 - r2
            int r2 = r4.f3052c
            int r3 = r1 + r2
            if (r5 >= r3) goto L38
            int r5 = r5 - r2
            int r4 = r0.f3144c
            if (r5 >= r4) goto L2f
            char[] r4 = r0.f3143b
            char r4 = r4[r5]
            return r4
        L2f:
            char[] r1 = r0.f3143b
            int r5 = r5 - r4
            int r4 = r0.f3145d
            int r5 = r5 + r4
            char r4 = r1[r5]
            return r4
        L38:
            java.lang.String r0 = r4.f3050a
            int r4 = r4.f3053d
            int r1 = r1 - r4
            int r1 = r1 + r2
            int r5 = r5 - r1
            char r4 = r0.charAt(r5)
            return r4
    }

    public final p507z1.W c() {
            r2 = this;
            boolean r0 = r2.e()
            if (r0 == 0) goto L14
            int r0 = r2.f3140d
            int r2 = r2.f3141e
            long r0 = Nj.C1727u0.d(r0, r2)
            z1.W r2 = new z1.W
            r2.<init>(r0)
            return r2
        L14:
            r2 = 0
            return r2
    }

    public final int d() {
            r1 = this;
            int r0 = r1.f3138b
            int r1 = r1.f3139c
            if (r0 != r1) goto L7
            return r1
        L7:
            r1 = -1
            return r1
    }

    public final boolean e() {
            r1 = this;
            int r1 = r1.f3140d
            r0 = -1
            if (r1 == r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final void f(int r4, int r5, java.lang.String r6) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            E1.C r1 = r3.f3137a
            if (r4 < 0) goto L54
            int r2 = r1.a()
            if (r4 > r2) goto L54
            if (r5 < 0) goto L3d
            int r2 = r1.a()
            if (r5 > r2) goto L3d
            if (r4 > r5) goto L2f
            r1.b(r4, r5, r6)
            int r5 = r6.length()
            int r5 = r5 + r4
            r3.j(r5)
            int r5 = r6.length()
            int r5 = r5 + r4
            r3.i(r5)
            r4 = -1
            r3.f3140d = r4
            r3.f3141e = r4
            return
        L2f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Do not set reversed range: "
            java.lang.String r0 = " > "
            java.lang.String r4 = J3.r.d(r4, r5, r6, r0)
            r3.<init>(r4)
            throw r3
        L3d:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "end ("
            java.lang.StringBuilder r4 = J3.C1334e.c(r5, r4, r0)
            int r5 = r1.a()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L54:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "start ("
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r5, r0)
            int r5 = r1.a()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final void g(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            E1.C r1 = r3.f3137a
            if (r4 < 0) goto L40
            int r2 = r1.a()
            if (r4 > r2) goto L40
            if (r5 < 0) goto L29
            int r2 = r1.a()
            if (r5 > r2) goto L29
            if (r4 >= r5) goto L1b
            r3.f3140d = r4
            r3.f3141e = r5
            return
        L1b:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Do not set reversed or empty range: "
            java.lang.String r1 = " > "
            java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
            r3.<init>(r4)
            throw r3
        L29:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "end ("
            java.lang.StringBuilder r4 = J3.C1334e.c(r5, r4, r0)
            int r5 = r1.a()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L40:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "start ("
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r5, r0)
            int r5 = r1.a()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final void h(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            E1.C r1 = r3.f3137a
            if (r4 < 0) goto L42
            int r2 = r1.a()
            if (r4 > r2) goto L42
            if (r5 < 0) goto L2b
            int r2 = r1.a()
            if (r5 > r2) goto L2b
            if (r4 > r5) goto L1d
            r3.j(r4)
            r3.i(r5)
            return
        L1d:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Do not set reversed range: "
            java.lang.String r1 = " > "
            java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
            r3.<init>(r4)
            throw r3
        L2b:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "end ("
            java.lang.StringBuilder r4 = J3.C1334e.c(r5, r4, r0)
            int r5 = r1.a()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L42:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "start ("
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r5, r0)
            int r5 = r1.a()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final void i(int r3) {
            r2 = this;
            if (r3 < 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            if (r0 != 0) goto L18
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot set selectionEnd to a negative value: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            F1.a.a(r0)
        L18:
            r2.f3139c = r3
            return
    }

    public final void j(int r3) {
            r2 = this;
            if (r3 < 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            if (r0 != 0) goto L18
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot set selectionStart to a negative value: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            F1.a.a(r0)
        L18:
            r2.f3138b = r3
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            E1.C r0 = r0.f3137a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
