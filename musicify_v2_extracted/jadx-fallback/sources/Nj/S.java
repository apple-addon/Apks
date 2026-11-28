package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    public static final p129fi.a a(p150gi.c r4) {
            boolean r0 = r4 instanceof Nj.Q
            if (r0 == 0) goto L13
            r0 = r4
            Nj.Q r0 = (Nj.Q) r0
            int r1 = r0.f13580b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13580b = r1
            goto L18
        L13:
            Nj.Q r0 = new Nj.Q
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f13579a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13580b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2b:
            p020ai.r.b(r4)
            goto L47
        L2f:
            p020ai.r.b(r4)
            r0.f13580b = r3
            Nj.l r4 = new Nj.l
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            r4.<init>(r3, r0)
            r4.s()
            java.lang.Object r4 = r4.r()
            if (r4 != r1) goto L47
            return r1
        L47:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }

    public static final java.lang.Object b(long r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L9
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L9:
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.c(r5)
            r1 = 1
            r0.<init>(r1, r5)
            r0.s()
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 >= 0) goto L28
            ei.e r5 = r0.f13641e
            Nj.P r5 = d(r5)
            r5.n(r3, r0)
        L28:
            java.lang.Object r3 = r0.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L31
            return r3
        L31:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static final java.lang.Object c(long r0, p150gi.i r2) {
            long r0 = e(r0)
            java.lang.Object r0 = b(r0, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Ld
            return r0
        Ld:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final Nj.P d(p108ei.e r1) {
            ei.d$a r0 = ei.d.a.f57340a
            ei.e$a r1 = r1.get(r0)
            boolean r0 = r1 instanceof Nj.P
            if (r0 == 0) goto Ld
            Nj.P r1 = (Nj.P) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 != 0) goto L12
            Nj.P r1 = Nj.M.f13573a
        L12:
            return r1
    }

    public static final long e(long r4) {
            int r0 = Hj.a.f6551d
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r3 = 1
            if (r2 <= 0) goto Lb
            r2 = r3
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != r3) goto L20
            r0 = 999999(0xf423f, double:4.94065E-318)
            Hj.c r2 = Hj.c.NANOSECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            long r4 = Hj.a.s(r4, r0)
            long r4 = Hj.a.n(r4)
            return r4
        L20:
            if (r2 != 0) goto L23
            return r0
        L23:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }
}
