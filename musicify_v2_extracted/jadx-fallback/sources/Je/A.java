package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f9322a = null;

    static {
            java.lang.String r0 = "0123456789abcdef"
            char[] r0 = r0.toCharArray()
            Je.A.f9322a = r0
            return
    }

    public A() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int a();

    public abstract int b();

    public abstract boolean c(Je.A r1);

    public byte[] d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Je.A
            if (r0 == 0) goto L18
            Je.A r3 = (Je.A) r3
            int r0 = r2.b()
            int r1 = r3.b()
            if (r0 != r1) goto L18
            boolean r2 = r2.c(r3)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.b()
            r1 = 32
            if (r0 < r1) goto Ld
            int r4 = r4.a()
            return r4
        Ld:
            byte[] r4 = r4.d()
            r0 = 0
            r0 = r4[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
        L17:
            int r2 = r4.length
            if (r1 >= r2) goto L25
            r2 = r4[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r1 * 8
            int r2 = r2 << r3
            r0 = r0 | r2
            int r1 = r1 + 1
            goto L17
        L25:
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            byte[] r6 = r6.d()
            int r0 = r6.length
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r0 + r0
            r1.<init>(r2)
            r2 = 0
        Ld:
            if (r2 >= r0) goto L26
            r3 = r6[r2]
            int r4 = r3 >> 4
            r4 = r4 & 15
            char[] r5 = Je.A.f9322a
            char r4 = r5[r4]
            r1.append(r4)
            r3 = r3 & 15
            char r3 = r5[r3]
            r1.append(r3)
            int r2 = r2 + 1
            goto Ld
        L26:
            java.lang.String r6 = r1.toString()
            return r6
    }
}
