package I;

/* JADX INFO: renamed from: I.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1250l0<T> implements I.E<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f6795c;

    public C1250l0() {
            r2 = this;
            r0 = 7
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public C1250l0(float r1, float r2, T r3) {
            r0 = this;
            r0.<init>()
            r0.f6793a = r1
            r0.f6794b = r2
            r0.f6795c = r3
            return
    }

    public /* synthetic */ C1250l0(java.lang.Object r2, int r3) {
            r1 = this;
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 1065353216(0x3f800000, float:1.0)
            r0 = 1153138688(0x44bb8000, float:1500.0)
            r1.<init>(r3, r0, r2)
            return
    }

    @Override // I.InterfaceC1249l
    public final I.j1 a(I.S0 r3) {
            r2 = this;
            Df.d r0 = new Df.d
            T r1 = r2.f6795c
            if (r1 != 0) goto L8
            r3 = 0
            goto L12
        L8:
            oi.l r3 = r3.a()
            java.lang.Object r3 = r3.invoke(r1)
            I.s r3 = (I.AbstractC1262s) r3
        L12:
            float r1 = r2.f6793a
            float r2 = r2.f6794b
            r0.<init>(r1, r2, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof I.C1250l0
            r1 = 0
            if (r0 == 0) goto L23
            I.l0 r4 = (I.C1250l0) r4
            float r0 = r4.f6793a
            float r2 = r3.f6793a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L23
            float r0 = r4.f6794b
            float r2 = r3.f6794b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L23
            T r4 = r4.f6795c
            T r3 = r3.f6795c
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 == 0) goto L23
            r3 = 1
            return r3
        L23:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            T r0 = r3.f6795c
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f6793a
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f6794b
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
