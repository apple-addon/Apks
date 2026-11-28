package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a2 implements E1.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1.B f34467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34469c;

    public a2(E1.B r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f34467a = r1
            r0.f34468b = r2
            r0.f34469c = r3
            return
    }

    @Override // E1.B
    public final int a(int r3) {
            r2 = this;
            E1.B r0 = r2.f34467a
            int r0 = r0.a(r3)
            if (r3 < 0) goto L11
            int r1 = r2.f34469c
            if (r3 > r1) goto L11
            int r2 = r2.f34468b
            p024b0.b2.c(r0, r2, r3)
        L11:
            return r0
    }

    @Override // E1.B
    public final int b(int r3) {
            r2 = this;
            E1.B r0 = r2.f34467a
            int r0 = r0.b(r3)
            if (r3 < 0) goto L11
            int r1 = r2.f34468b
            if (r3 > r1) goto L11
            int r2 = r2.f34469c
            p024b0.b2.b(r0, r2, r3)
        L11:
            return r0
    }
}
