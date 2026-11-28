package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements p252m1.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U1.C2424g f21808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<U1.C2423f, kotlin.Unit> f21809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f21810c;

    public m(U1.C2424g r1, p308oi.l<? super U1.C2423f, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f21808a = r1
            r0.f21809b = r2
            java.lang.Object r1 = r1.f21792c
            r0.f21810c = r1
            return
    }

    @Override // p252m1.F
    public final java.lang.Object Y0() {
            r0 = this;
            java.lang.Object r0 = r0.f21810c
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof U1.m
            if (r0 == 0) goto L1c
            U1.g r0 = r2.f21808a
            java.lang.Object r0 = r0.f21792c
            U1.m r3 = (U1.m) r3
            U1.g r1 = r3.f21808a
            java.lang.Object r1 = r1.f21792c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1c
            oi.l<U1.f, kotlin.Unit> r2 = r2.f21809b
            oi.l<U1.f, kotlin.Unit> r3 = r3.f21809b
            if (r2 != r3) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            U1.g r0 = r1.f21808a
            java.lang.Object r0 = r0.f21792c
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.l<U1.f, kotlin.Unit> r1 = r1.f21809b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }
}
