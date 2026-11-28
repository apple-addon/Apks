package S;

/* JADX INFO: renamed from: S.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2079m0 implements S.R0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.t1 f18811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O1.c f18812c;

    public C2079m0(S.t1 r1, O1.c r2) {
            r0 = this;
            r0.<init>()
            r0.f18811b = r1
            r0.f18812c = r2
            return
    }

    @Override // S.R0
    public final float a() {
            r1 = this;
            S.t1 r0 = r1.f18811b
            O1.c r1 = r1.f18812c
            int r0 = r0.a(r1)
            float r1 = r1.q1(r0)
            return r1
    }

    @Override // S.R0
    public final float b(O1.n r2) {
            r1 = this;
            S.t1 r0 = r1.f18811b
            O1.c r1 = r1.f18812c
            int r2 = r0.b(r1, r2)
            float r1 = r1.q1(r2)
            return r1
    }

    @Override // S.R0
    public final float c(O1.n r2) {
            r1 = this;
            S.t1 r0 = r1.f18811b
            O1.c r1 = r1.f18812c
            int r2 = r0.c(r1, r2)
            float r1 = r1.q1(r2)
            return r1
    }

    @Override // S.R0
    public final float d() {
            r1 = this;
            S.t1 r0 = r1.f18811b
            O1.c r1 = r1.f18812c
            int r0 = r0.d(r1)
            float r1 = r1.q1(r0)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.C2079m0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.m0 r5 = (S.C2079m0) r5
            S.t1 r1 = r5.f18811b
            S.t1 r3 = r4.f18811b
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 == 0) goto L21
            O1.c r4 = r4.f18812c
            O1.c r5 = r5.f18812c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            S.t1 r0 = r1.f18811b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            O1.c r1 = r1.f18812c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InsetsPaddingValues(insets="
            r0.<init>(r1)
            S.t1 r1 = r2.f18811b
            r0.append(r1)
            java.lang.String r1 = ", density="
            r0.append(r1)
            O1.c r2 = r2.f18812c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
