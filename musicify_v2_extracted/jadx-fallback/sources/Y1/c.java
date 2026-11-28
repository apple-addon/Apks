package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c implements java.lang.Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f26593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f26595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Y1.b f26596d;

    public c(char[] r3) {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f26594b = r0
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2.f26595c = r0
            r2.f26593a = r3
            return
    }

    public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            Y1.c r0 = r0.e()
            return r0
    }

    public Y1.c e() {
            r0 = this;
            java.lang.Object r0 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L7
            Y1.c r0 = (Y1.c) r0     // Catch: java.lang.CloneNotSupportedException -> L7
            return r0
        L7:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L4
            r6 = 1
            return r6
        L4:
            boolean r0 = r7 instanceof Y1.c
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            Y1.c r7 = (Y1.c) r7
            long r2 = r6.f26594b
            long r4 = r7.f26594b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L15
            return r1
        L15:
            long r2 = r6.f26595c
            long r4 = r7.f26595c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1e
            return r1
        L1e:
            char[] r0 = r6.f26593a
            char[] r2 = r7.f26593a
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 != 0) goto L29
            return r1
        L29:
            Y1.b r6 = r6.f26596d
            Y1.b r7 = r7.f26596d
            boolean r6 = java.util.Objects.equals(r6, r7)
            return r6
    }

    public final java.lang.String f() {
            r7 = this;
            java.lang.String r0 = new java.lang.String
            char[] r1 = r7.f26593a
            r0.<init>(r1)
            int r1 = r0.length()
            r2 = 1
            if (r1 >= r2) goto L11
            java.lang.String r7 = ""
            return r7
        L11:
            long r3 = r7.f26595c
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L2b
            long r5 = r7.f26594b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L23
            goto L2b
        L23:
            int r7 = (int) r5
            int r1 = (int) r3
            int r1 = r1 + r2
            java.lang.String r7 = r0.substring(r7, r1)
            return r7
        L2b:
            long r3 = r7.f26594b
            int r7 = (int) r3
            int r1 = (int) r3
            int r1 = r1 + r2
            java.lang.String r7 = r0.substring(r7, r1)
            return r7
    }

    public float g() {
            r1 = this;
            boolean r0 = r1 instanceof Y1.e
            if (r0 == 0) goto Lb
            Y1.e r1 = (Y1.e) r1
            float r1 = r1.g()
            return r1
        Lb:
            r1 = 2143289344(0x7fc00000, float:NaN)
            return r1
    }

    public int hashCode() {
            r6 = this;
            char[] r0 = r6.f26593a
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r6.f26594b
            r3 = 32
            long r4 = r1 >>> r3
            long r1 = r1 ^ r4
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r6.f26595c
            long r3 = r1 >>> r3
            long r1 = r1 ^ r3
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            Y1.b r6 = r6.f26596d
            if (r6 == 0) goto L25
            int r6 = r6.hashCode()
            goto L26
        L25:
            r6 = 0
        L26:
            int r0 = r0 + r6
            int r0 = r0 * 31
            return r0
    }

    public int n() {
            r1 = this;
            boolean r0 = r1 instanceof Y1.e
            if (r0 == 0) goto Lb
            Y1.e r1 = (Y1.e) r1
            int r1 = r1.n()
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public final java.lang.String q() {
            r1 = this;
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.toString()
            r0 = 46
            int r0 = r1.lastIndexOf(r0)
            int r0 = r0 + 1
            java.lang.String r1 = r1.substring(r0)
            return r1
    }

    public final void r(long r5) {
            r4 = this;
            long r0 = r4.f26595c
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lc
            goto L15
        Lc:
            r4.f26595c = r5
            Y1.b r5 = r4.f26596d
            if (r5 == 0) goto L15
            r5.s(r4)
        L15:
            return
    }

    public java.lang.String toString() {
            r4 = this;
            long r0 = r4.f26594b
            long r2 = r4.f26595c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L57
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L12
            goto L57
        L12:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r4.f26593a
            r0.<init>(r1)
            long r1 = r4.f26594b
            int r1 = (int) r1
            long r2 = r4.f26595c
            int r2 = (int) r2
            int r2 = r2 + 1
            java.lang.String r0 = r0.substring(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r4.q()
            r1.append(r2)
            java.lang.String r2 = " ("
            r1.append(r2)
            long r2 = r4.f26594b
            r1.append(r2)
            java.lang.String r2 = " : "
            r1.append(r2)
            long r2 = r4.f26595c
            r1.append(r2)
            java.lang.String r4 = ") <<"
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = ">>"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
        L57:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r4.getClass()
            r0.append(r1)
            java.lang.String r1 = " (INVALID, "
            r0.append(r1)
            long r1 = r4.f26594b
            r0.append(r1)
            java.lang.String r1 = "-"
            r0.append(r1)
            long r1 = r4.f26595c
            java.lang.String r4 = ")"
            java.lang.String r4 = F9.k.b(r1, r4, r0)
            return r4
    }
}
