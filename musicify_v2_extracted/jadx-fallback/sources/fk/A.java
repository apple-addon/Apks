package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends fk.f0<java.lang.Float, float[], fk.C4982z> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.A f58257c = null;

    static {
            fk.A r0 = new fk.A
            fk.B r1 = fk.B.f58260a
            r0.<init>(r1)
            fk.A.f58257c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            float[] r1 = (float[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r2, int r3, java.lang.Object r4) {
            r1 = this;
            fk.z r4 = (fk.C4982z) r4
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r4, r0)
            fk.e0 r1 = r1.f58313b
            float r1 = r2.r0(r1, r3)
            fk.d0.c(r4)
            float[] r2 = r4.f58380a
            int r3 = r4.f58381b
            int r0 = r3 + 1
            r4.f58381b = r0
            r2[r3] = r1
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            float[] r1 = (float[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.z r0 = new fk.z
            r0.<init>()
            r0.f58380a = r1
            int r1 = r1.length
            r0.f58381b = r1
            r1 = 10
            r0.b(r1)
            return r0
    }

    @Override // fk.f0
    public final float[] j() {
            r0 = this;
            r0 = 0
            float[] r0 = new float[r0]
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r4, float[] r5, int r6) {
            r3 = this;
            float[] r5 = (float[]) r5
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
        Ld:
            if (r0 >= r6) goto L19
            r1 = r5[r0]
            fk.e0 r2 = r3.f58313b
            r4.D(r2, r0, r1)
            int r0 = r0 + 1
            goto Ld
        L19:
            return
    }
}
