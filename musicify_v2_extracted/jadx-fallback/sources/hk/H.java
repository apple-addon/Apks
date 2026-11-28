package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f59272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59273b;

    public final void a(int r3, int r4) {
            r2 = this;
            int r4 = r4 + r3
            char[] r0 = r2.f59272a
            int r1 = r0.length
            if (r1 > r4) goto L16
            int r3 = r3 * 2
            if (r4 >= r3) goto Lb
            r4 = r3
        Lb:
            char[] r3 = java.util.Arrays.copyOf(r0, r4)
            java.lang.String r4 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r2.f59272a = r3
        L16:
            return
    }

    public final void b(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r6.length()
            if (r0 != 0) goto Lc
            return
        Lc:
            int r1 = r5.f59273b
            r5.a(r1, r0)
            char[] r1 = r5.f59272a
            int r2 = r5.f59273b
            r3 = 0
            int r4 = r6.length()
            r6.getChars(r3, r4, r1, r2)
            int r6 = r5.f59273b
            int r6 = r6 + r0
            r5.f59273b = r6
            return
    }

    public final void c(long r1) {
            r0 = this;
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.b(r1)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = new java.lang.String
            char[] r1 = r3.f59272a
            r2 = 0
            int r3 = r3.f59273b
            r0.<init>(r1, r2, r3)
            return r0
    }
}
