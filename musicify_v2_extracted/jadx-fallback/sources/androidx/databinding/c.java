package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c<C, T, A> implements java.lang.Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList f30579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f30580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f30581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.databinding.c.a<C, T, A> f30583e;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<C, T, A> {
        public abstract void a(java.lang.Object r1, androidx.databinding.a r2, int r3);
    }

    public c(androidx.databinding.c.a<C, T, A> r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f30579a = r0
            r0 = 0
            r2.f30580b = r0
            r2.f30583e = r3
            return
    }

    public final synchronized void a(C r2) {
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L1b
            java.util.ArrayList r0 = r1.f30579a     // Catch: java.lang.Throwable -> L12
            int r0 = r0.lastIndexOf(r2)     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L14
            boolean r0 = r1.b(r0)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L19
            goto L14
        L12:
            r2 = move-exception
            goto L23
        L14:
            java.util.ArrayList r0 = r1.f30579a     // Catch: java.lang.Throwable -> L12
            r0.add(r2)     // Catch: java.lang.Throwable -> L12
        L19:
            monitor-exit(r1)
            return
        L1b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = "callback cannot be null"
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r2     // Catch: java.lang.Throwable -> L12
        L23:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
    }

    public final boolean b(int r10) {
            r9 = this;
            r0 = 0
            r2 = 1
            r4 = 1
            r5 = 0
            r6 = 64
            if (r10 >= r6) goto L14
            long r2 = r2 << r10
            long r9 = r9.f30580b
            long r9 = r9 & r2
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 == 0) goto L13
            return r4
        L13:
            return r5
        L14:
            long[] r9 = r9.f30581c
            if (r9 != 0) goto L19
            return r5
        L19:
            int r7 = r10 / 64
            int r7 = r7 - r4
            int r8 = r9.length
            if (r7 < r8) goto L20
            return r5
        L20:
            r7 = r9[r7]
            int r10 = r10 % r6
            long r9 = r2 << r10
            long r9 = r9 & r7
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 == 0) goto L2b
            return r4
        L2b:
            return r5
    }

    public final synchronized void c(androidx.databinding.a r9, int r10) {
            r8 = this;
            monitor-enter(r8)
            int r0 = r8.f30582d     // Catch: java.lang.Throwable -> L60
            int r0 = r0 + 1
            r8.f30582d = r0     // Catch: java.lang.Throwable -> L60
            java.util.ArrayList r0 = r8.f30579a     // Catch: java.lang.Throwable -> L60
            int r5 = r0.size()     // Catch: java.lang.Throwable -> L60
            long[] r0 = r8.f30581c     // Catch: java.lang.Throwable -> L60
            if (r0 != 0) goto L13
            r0 = -1
            goto L16
        L13:
            int r0 = r0.length     // Catch: java.lang.Throwable -> L60
            int r0 = r0 + (-1)
        L16:
            r8.f(r9, r10, r0)     // Catch: java.lang.Throwable -> L60
            int r0 = r0 + 2
            int r4 = r0 * 64
            r6 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4c
            int r8 = r1.f30582d     // Catch: java.lang.Throwable -> L4c
            int r8 = r8 + (-1)
            r1.f30582d = r8     // Catch: java.lang.Throwable -> L4c
            if (r8 != 0) goto L5e
            long[] r8 = r1.f30581c     // Catch: java.lang.Throwable -> L4c
            r9 = 0
            if (r8 == 0) goto L52
            int r8 = r8.length     // Catch: java.lang.Throwable -> L4c
            int r8 = r8 + (-1)
        L36:
            if (r8 < 0) goto L52
            long[] r0 = r1.f30581c     // Catch: java.lang.Throwable -> L4c
            r2 = r0[r8]     // Catch: java.lang.Throwable -> L4c
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 == 0) goto L4f
            int r0 = r8 + 1
            int r0 = r0 * 64
            r1.h(r0, r2)     // Catch: java.lang.Throwable -> L4c
            long[] r0 = r1.f30581c     // Catch: java.lang.Throwable -> L4c
            r0[r8] = r9     // Catch: java.lang.Throwable -> L4c
            goto L4f
        L4c:
            r0 = move-exception
        L4d:
            r8 = r0
            goto L63
        L4f:
            int r8 = r8 + (-1)
            goto L36
        L52:
            long r2 = r1.f30580b     // Catch: java.lang.Throwable -> L4c
            int r8 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r8 == 0) goto L5e
            r8 = 0
            r1.h(r8, r2)     // Catch: java.lang.Throwable -> L4c
            r1.f30580b = r9     // Catch: java.lang.Throwable -> L4c
        L5e:
            monitor-exit(r1)
            return
        L60:
            r0 = move-exception
            r1 = r8
            goto L4d
        L63:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4c
            throw r8
    }

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r6 = this;
            monitor-enter(r6)
            r0 = 0
            java.lang.Object r1 = super.clone()     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L39
            androidx.databinding.c r1 = (androidx.databinding.c) r1     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L39
            r2 = 0
            r1.f30580b = r2     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            r1.f30581c = r0     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            r0 = 0
            r1.f30582d = r0     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            r2.<init>()     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            r1.f30579a = r2     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            java.util.ArrayList r2 = r6.f30579a     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
        L1e:
            if (r0 >= r2) goto L40
            boolean r3 = r6.b(r0)     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            if (r3 != 0) goto L36
            java.util.ArrayList r3 = r1.f30579a     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            java.util.ArrayList r4 = r6.f30579a     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            java.lang.Object r4 = r4.get(r0)     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            r3.add(r4)     // Catch: java.lang.Throwable -> L32 java.lang.CloneNotSupportedException -> L34
            goto L36
        L32:
            r0 = move-exception
            goto L42
        L34:
            r0 = move-exception
            goto L3d
        L36:
            int r0 = r0 + 1
            goto L1e
        L39:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L3d:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L32
        L40:
            monitor-exit(r6)
            return r1
        L42:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L32
            throw r0
    }

    public final void e(androidx.databinding.a r7, int r8, int r9, int r10, long r11) {
            r6 = this;
            r0 = 1
        L2:
            if (r9 >= r10) goto L1c
            long r2 = r11 & r0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L17
            java.util.ArrayList r2 = r6.f30579a
            java.lang.Object r2 = r2.get(r9)
            androidx.databinding.c$a<C, T, A> r3 = r6.f30583e
            r3.a(r2, r7, r8)
        L17:
            r2 = 1
            long r0 = r0 << r2
            int r9 = r9 + 1
            goto L2
        L1c:
            return
    }

    public final void f(androidx.databinding.a r8, int r9, int r10) {
            r7 = this;
            r1 = 64
            if (r10 >= 0) goto L18
            java.util.ArrayList r2 = r7.f30579a
            int r2 = r2.size()
            int r4 = java.lang.Math.min(r1, r2)
            r3 = 0
            long r5 = r7.f30580b
            r0 = r7
            r1 = r8
            r2 = r9
            r0.e(r1, r2, r3, r4, r5)
            return
        L18:
            long[] r2 = r7.f30581c
            r5 = r2[r10]
            int r2 = r10 + 1
            int r3 = r2 * 64
            java.util.ArrayList r1 = r7.f30579a
            int r1 = r1.size()
            int r2 = r3 + 64
            int r4 = java.lang.Math.min(r1, r2)
            int r1 = r10 + (-1)
            r7.f(r8, r9, r1)
            r0 = r7
            r1 = r8
            r2 = r9
            r0.e(r1, r2, r3, r4, r5)
            return
    }

    public final synchronized void g(C r2) {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f30582d     // Catch: java.lang.Throwable -> Lb
            if (r0 != 0) goto Ld
            java.util.ArrayList r0 = r1.f30579a     // Catch: java.lang.Throwable -> Lb
            r0.remove(r2)     // Catch: java.lang.Throwable -> Lb
            goto L18
        Lb:
            r2 = move-exception
            goto L1a
        Ld:
            java.util.ArrayList r0 = r1.f30579a     // Catch: java.lang.Throwable -> Lb
            int r2 = r0.lastIndexOf(r2)     // Catch: java.lang.Throwable -> Lb
            if (r2 < 0) goto L18
            r1.i(r2)     // Catch: java.lang.Throwable -> Lb
        L18:
            monitor-exit(r1)
            return
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r2
    }

    public final void h(int r8, long r9) {
            r7 = this;
            int r0 = r8 + 63
            r1 = -9223372036854775808
        L4:
            if (r0 < r8) goto L18
            long r3 = r9 & r1
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L13
            java.util.ArrayList r3 = r7.f30579a
            r3.remove(r0)
        L13:
            r3 = 1
            long r1 = r1 >>> r3
            int r0 = r0 + (-1)
            goto L4
        L18:
            return
    }

    public final void i(int r9) {
            r8 = this;
            r0 = 1
            r2 = 64
            if (r9 >= r2) goto Ld
            long r0 = r0 << r9
            long r2 = r8.f30580b
            long r0 = r0 | r2
            r8.f30580b = r0
            return
        Ld:
            int r3 = r9 / 64
            int r3 = r3 + (-1)
            long[] r4 = r8.f30581c
            if (r4 != 0) goto L21
            java.util.ArrayList r4 = r8.f30579a
            int r4 = r4.size()
            int r4 = r4 / r2
            long[] r4 = new long[r4]
            r8.f30581c = r4
            goto L36
        L21:
            int r4 = r4.length
            if (r4 > r3) goto L36
            java.util.ArrayList r4 = r8.f30579a
            int r4 = r4.size()
            int r4 = r4 / r2
            long[] r4 = new long[r4]
            long[] r5 = r8.f30581c
            int r6 = r5.length
            r7 = 0
            java.lang.System.arraycopy(r5, r7, r4, r7, r6)
            r8.f30581c = r4
        L36:
            int r9 = r9 % r2
            long r0 = r0 << r9
            long[] r8 = r8.f30581c
            r4 = r8[r3]
            long r0 = r0 | r4
            r8[r3] = r0
            return
    }
}
