package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f67819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p468x2.C6769m f67820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f67821c;

    public M0(android.view.View r3) {
            r2 = this;
            r2.<init>()
            r2.f67819a = r3
            x2.m r0 = new x2.m
            r0.<init>(r3)
            r1 = 1
            r0.g(r1)
            r2.f67820b = r0
            r0 = 2
            int[] r0 = new int[r0]
            r2.f67821c = r0
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.E.d.l(r3, r1)
            return
    }

    @Override // p154h1.a
    public final java.lang.Object F1(long r3, kotlin.coroutines.Continuation<? super O1.s> r5) {
            r2 = this;
            float r5 = O1.s.b(r3)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r5 * r0
            float r1 = O1.s.c(r3)
            float r1 = r1 * r0
            x2.m r2 = r2.f67820b
            boolean r5 = r2.b(r5, r1)
            if (r5 != 0) goto L28
            float r5 = O1.s.b(r3)
            float r5 = r5 * r0
            float r1 = O1.s.c(r3)
            float r1 = r1 * r0
            r0 = 1
            boolean r2 = r2.a(r5, r1, r0)
            if (r2 == 0) goto L26
            goto L28
        L26:
            r3 = 0
        L28:
            O1.s r2 = new O1.s
            r2.<init>(r3)
            return r2
    }

    @Override // p154h1.a
    public final long V(int r11, long r12) {
            r10 = this;
            int r0 = com.apple.android.music.library3.librarypin.q.b(r12)
            r1 = 1
            r2 = 0
            if (r11 != r1) goto La
            r3 = r1
            goto Lb
        La:
            r3 = r2
        Lb:
            r3 = r3 ^ r1
            x2.m r4 = r10.f67820b
            boolean r0 = r4.h(r0, r3)
            if (r0 == 0) goto L47
            int[] r0 = r10.f67821c
            p242la.C5335f0.w(r2, r0)
            r3 = 32
            long r3 = r12 >> r3
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r5 = com.apple.android.music.library3.librarypin.q.h(r3)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r12
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r6 = com.apple.android.music.library3.librarypin.q.h(r3)
            if (r11 != r1) goto L38
            r2 = r1
        L38:
            r7 = r2 ^ 1
            x2.m r4 = r10.f67820b
            int[] r8 = r10.f67821c
            r9 = 0
            r4.c(r5, r6, r7, r8, r9)
            long r10 = com.apple.android.music.library3.librarypin.q.c(r12, r0, r5, r6)
            return r10
        L47:
            r10 = 0
            return r10
    }

    @Override // p154h1.a
    public final long w0(int r18, long r19, long r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r21
            int r4 = com.apple.android.music.library3.librarypin.q.b(r2)
            r5 = 1
            r6 = 0
            if (r1 != r5) goto L10
            r7 = r5
            goto L11
        L10:
            r7 = r6
        L11:
            r7 = r7 ^ r5
            x2.m r8 = r0.f67820b
            boolean r4 = r8.h(r4, r7)
            if (r4 == 0) goto L66
            int[] r4 = r0.f67821c
            p242la.C5335f0.w(r6, r4)
            r7 = 32
            long r8 = r2 >> r7
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            int r12 = com.apple.android.music.library3.librarypin.q.h(r8)
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r2 & r8
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r13 = com.apple.android.music.library3.librarypin.q.h(r10)
            long r10 = r19 >> r7
            int r7 = (int) r10
            float r7 = java.lang.Float.intBitsToFloat(r7)
            int r10 = com.apple.android.music.library3.librarypin.q.h(r7)
            long r7 = r19 & r8
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            int r11 = com.apple.android.music.library3.librarypin.q.h(r7)
            if (r1 != r5) goto L55
            r6 = r5
        L55:
            r15 = r6 ^ 1
            r14 = 0
            x2.m r9 = r0.f67820b
            int[] r0 = r0.f67821c
            r16 = r0
            r9.d(r10, r11, r12, r13, r14, r15, r16)
            long r0 = com.apple.android.music.library3.librarypin.q.c(r2, r4, r12, r13)
            return r0
        L66:
            r0 = 0
            return r0
    }

    @Override // p154h1.a
    public final java.lang.Object z(long r1, long r3, kotlin.coroutines.Continuation<? super O1.s> r5) {
            r0 = this;
            x2.m r0 = r0.f67820b
            r1 = 0
            boolean r2 = r0.f(r1)
            if (r2 == 0) goto Lc
            r0.i(r1)
        Lc:
            r1 = 1
            boolean r2 = r0.f(r1)
            if (r2 == 0) goto L16
            r0.i(r1)
        L16:
            O1.s r0 = new O1.s
            r1 = 0
            r0.<init>(r1)
            return r0
    }
}
