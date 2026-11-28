package hk;

/* JADX INFO: renamed from: hk.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5033o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hk.H f59365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59366b;

    public C5033o(hk.H r1) {
            r0 = this;
            r0.<init>()
            r0.f59365a = r1
            r1 = 1
            r0.f59366b = r1
            return
    }

    public void a() {
            r1 = this;
            r0 = 1
            r1.f59366b = r0
            return
    }

    public void b() {
            r1 = this;
            r0 = 0
            r1.f59366b = r0
            return
    }

    public void c() {
            r1 = this;
            r0 = 0
            r1.f59366b = r0
            return
    }

    public void d(byte r3) {
            r2 = this;
            hk.H r2 = r2.f59365a
            long r0 = (long) r3
            r2.c(r0)
            return
    }

    public final void e(char r4) {
            r3 = this;
            hk.H r3 = r3.f59365a
            int r0 = r3.f59273b
            r1 = 1
            r3.a(r0, r1)
            char[] r0 = r3.f59272a
            int r1 = r3.f59273b
            int r2 = r1 + 1
            r3.f59273b = r2
            r0[r1] = r4
            return
    }

    public void f(int r3) {
            r2 = this;
            hk.H r2 = r2.f59365a
            long r0 = (long) r3
            r2.c(r0)
            return
    }

    public void g(long r1) {
            r0 = this;
            hk.H r0 = r0.f59365a
            r0.c(r1)
            return
    }

    public final void h(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r2, r0)
            hk.H r1 = r1.f59365a
            r1.b(r2)
            return
    }

    public void i(short r3) {
            r2 = this;
            hk.H r2 = r2.f59365a
            long r0 = (long) r3
            r2.c(r0)
            return
    }

    public void j(java.lang.String r11) {
            r10 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r11, r0)
            hk.H r10 = r10.f59365a
            int r0 = r11.length()
            r1 = 2
            int r0 = r0 + r1
            int r2 = r10.f59273b
            r10.a(r2, r0)
            char[] r0 = r10.f59272a
            int r2 = r10.f59273b
            int r3 = r2 + 1
            r4 = 34
            r0[r2] = r4
            int r2 = r11.length()
            r5 = 0
            r11.getChars(r5, r2, r0, r3)
            int r2 = r2 + r3
            r6 = r3
        L26:
            if (r6 >= r2) goto La1
            char r7 = r0[r6]
            byte[] r8 = hk.Y.f59329b
            int r9 = r8.length
            if (r7 >= r9) goto L9e
            r7 = r8[r7]
            if (r7 == 0) goto L9e
            int r0 = r6 - r3
            int r2 = r11.length()
        L39:
            r3 = 1
            if (r0 >= r2) goto L92
            r10.a(r6, r1)
            char r7 = r11.charAt(r0)
            byte[] r8 = hk.Y.f59329b
            int r9 = r8.length
            if (r7 >= r9) goto L87
            r8 = r8[r7]
            if (r8 != 0) goto L55
            char[] r3 = r10.f59272a
            int r8 = r6 + 1
            char r7 = (char) r7
            r3[r6] = r7
        L53:
            r6 = r8
            goto L8f
        L55:
            if (r8 != r3) goto L77
            java.lang.String[] r3 = hk.Y.f59328a
            r3 = r3[r7]
            kotlin.jvm.internal.l.d(r3)
            int r7 = r3.length()
            r10.a(r6, r7)
            char[] r7 = r10.f59272a
            int r8 = r3.length()
            r3.getChars(r5, r8, r7, r6)
            int r3 = r3.length()
            int r3 = r3 + r6
            r10.f59273b = r3
            r6 = r3
            goto L8f
        L77:
            char[] r3 = r10.f59272a
            r7 = 92
            r3[r6] = r7
            int r7 = r6 + 1
            char r8 = (char) r8
            r3[r7] = r8
            int r6 = r6 + 2
            r10.f59273b = r6
            goto L8f
        L87:
            char[] r3 = r10.f59272a
            int r8 = r6 + 1
            char r7 = (char) r7
            r3[r6] = r7
            goto L53
        L8f:
            int r0 = r0 + 1
            goto L39
        L92:
            r10.a(r6, r3)
            char[] r11 = r10.f59272a
            int r0 = r6 + 1
            r11[r6] = r4
            r10.f59273b = r0
            return
        L9e:
            int r6 = r6 + 1
            goto L26
        La1:
            int r11 = r2 + 1
            r0[r2] = r4
            r10.f59273b = r11
            return
    }

    public void k() {
            r0 = this;
            return
    }

    public void l() {
            r0 = this;
            return
    }
}
