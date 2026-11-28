package p312p1;

/* JADX INFO: renamed from: p1.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5689w extends kotlin.jvm.internal.n implements p308oi.l<p291o1.E, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p312p1.C5689w f68046a = null;

    static {
            p1.w r0 = new p1.w
            r1 = 1
            r0.<init>(r1)
            p312p1.C5689w.f68046a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p291o1.E r2) {
            r1 = this;
            o1.E r2 = (p291o1.E) r2
            w1.q r1 = r2.u()
            if (r1 == 0) goto L18
            boolean r2 = r1.f80180c
            r0 = 1
            if (r2 != r0) goto L18
            w1.K<z1.c> r2 = p447w1.D.f80055F
            F.K<w1.K<?>, java.lang.Object> r1 = r1.f80178a
            boolean r1 = r1.b(r2)
            if (r1 == 0) goto L18
            goto L19
        L18:
            r0 = 0
        L19:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            return r1
    }
}
