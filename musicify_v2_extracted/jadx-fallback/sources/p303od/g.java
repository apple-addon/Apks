package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends p082de.AbstractC4927f implements java.io.Serializable, java.lang.reflect.Type {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<?> f67370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f67372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Object f67373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f67374f;

    public g(java.lang.Class<?> r3, int r4, java.lang.Object r5, java.lang.Object r6, boolean r7) {
            r2 = this;
            r0 = 0
            r1 = 21
            r2.<init>(r0, r1)
            r2.f67370b = r3
            java.lang.String r3 = r3.getName()
            int r3 = r3.hashCode()
            int r3 = r3 + r4
            r2.f67371c = r3
            r2.f67372d = r5
            r2.f67373e = r6
            r2.f67374f = r7
            return
    }

    public abstract p303od.g A1(java.lang.Class<?> r1, Ad.m r2, p303od.g r3, p303od.g[] r4);

    public abstract p303od.g B1(p303od.g r1);

    public abstract p303od.g C1(p440vd.d r1);

    public p303od.g D1(p303od.g r3) {
            r2 = this;
            java.lang.Object r0 = r3.f67373e
            java.lang.Object r1 = r2.f67373e
            if (r0 == r1) goto Lb
            od.g r0 = r2.F1(r0)
            goto Lc
        Lb:
            r0 = r2
        Lc:
            java.lang.Object r2 = r2.f67372d
            java.lang.Object r3 = r3.f67372d
            if (r3 == r2) goto L17
            od.g r2 = r0.G1(r3)
            return r2
        L17:
            return r0
    }

    public abstract p303od.g E1();

    public abstract p303od.g F1(java.lang.Object r1);

    public abstract p303od.g G1(java.lang.Object r1);

    @Override // p082de.AbstractC4927f
    public /* bridge */ /* synthetic */ p303od.g U0() {
            r0 = this;
            od.g r0 = r0.q1()
            return r0
    }

    public abstract boolean equals(java.lang.Object r1);

    public abstract p303od.g h1(int r1);

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f67371c
            return r0
    }

    public abstract int i1();

    public abstract p303od.g j1(java.lang.Class<?> r1);

    public abstract Ad.m k1();

    public p303od.g l1() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract java.lang.StringBuilder m1(java.lang.StringBuilder r1);

    public abstract java.util.List<p303od.g> n1();

    public p303od.g o1() {
            r0 = this;
            r0 = 0
            return r0
    }

    public p303od.g q1() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract p303od.g r1();

    public boolean t1() {
            r0 = this;
            int r0 = r0.i1()
            if (r0 <= 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public boolean u1() {
            r1 = this;
            java.lang.Object r0 = r1.f67373e
            if (r0 != 0) goto Lb
            java.lang.Object r1 = r1.f67372d
            if (r1 == 0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    public final boolean v1(java.lang.Class<?> r1) {
            r0 = this;
            java.lang.Class<?> r0 = r0.f67370b
            if (r0 != r1) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public boolean w1() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract boolean x1();

    public final boolean y1() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f67370b
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public boolean z1() {
            r0 = this;
            r0 = 0
            return r0
    }
}
