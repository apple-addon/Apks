package Uj;

/* JADX INFO: renamed from: Uj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2503b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uj.y f22920a = null;

    static {
            Uj.y r0 = new Uj.y
            java.lang.String r1 = "CLOSED"
            r0.<init>(r1)
            Uj.C2503b.f22920a = r0
            return
    }

    public static final <S extends Uj.v<S>> java.lang.Object a(S r4, long r5, p308oi.p<? super java.lang.Long, ? super S, ? extends S> r7) {
        L0:
            long r0 = r4.f22962c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto Le
            boolean r0 = r4.d()
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            return r4
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.AbstractC2504c.f22921a
            java.lang.Object r0 = r0.get(r4)
            Uj.y r1 = Uj.C2503b.f22920a
            if (r0 != r1) goto L19
            return r1
        L19:
            Uj.c r0 = (Uj.AbstractC2504c) r0
            Uj.v r0 = (Uj.v) r0
            if (r0 == 0) goto L21
        L1f:
            r4 = r0
            goto L0
        L21:
            long r0 = r4.f22962c
            r2 = 1
            long r0 = r0 + r2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r7.invoke(r0, r4)
            Uj.v r0 = (Uj.v) r0
        L30:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.AbstractC2504c.f22921a
            r2 = 0
            boolean r2 = r1.compareAndSet(r4, r2, r0)
            if (r2 == 0) goto L43
            boolean r1 = r4.d()
            if (r1 == 0) goto L1f
            r4.e()
            goto L1f
        L43:
            java.lang.Object r1 = r1.get(r4)
            if (r1 == 0) goto L30
            goto L0
    }
}
