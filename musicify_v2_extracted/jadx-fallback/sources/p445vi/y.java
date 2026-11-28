package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements java.lang.reflect.WildcardType, java.lang.reflect.Type {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p445vi.y f77898c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Type f77899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.reflect.Type f77900b;

    static {
            vi.y r0 = new vi.y
            r1 = 0
            r0.<init>(r1, r1)
            p445vi.y.f77898c = r0
            return
    }

    public y(java.lang.reflect.Type r1, java.lang.reflect.Type r2) {
            r0 = this;
            r0.<init>()
            r0.f77899a = r1
            r0.f77900b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L24
            java.lang.reflect.Type[] r0 = r2.getUpperBounds()
            java.lang.reflect.WildcardType r3 = (java.lang.reflect.WildcardType) r3
            java.lang.reflect.Type[] r1 = r3.getUpperBounds()
            boolean r0 = java.util.Arrays.equals(r0, r1)
            if (r0 == 0) goto L24
            java.lang.reflect.Type[] r2 = r2.getLowerBounds()
            java.lang.reflect.Type[] r3 = r3.getLowerBounds()
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L24
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // java.lang.reflect.WildcardType
    public final java.lang.reflect.Type[] getLowerBounds() {
            r2 = this;
            r0 = 0
            java.lang.reflect.Type r2 = r2.f77900b
            if (r2 != 0) goto L8
            java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r0]
            return r2
        L8:
            r1 = 1
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            r1[r0] = r2
            return r1
    }

    @Override // java.lang.reflect.Type
    public final java.lang.String getTypeName() {
            r2 = this;
            java.lang.reflect.Type r0 = r2.f77900b
            if (r0 == 0) goto L17
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r1 = "? super "
            r2.<init>(r1)
            java.lang.String r0 = p445vi.w.a(r0)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
        L17:
            java.lang.reflect.Type r2 = r2.f77899a
            if (r2 == 0) goto L36
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 != 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "? extends "
            r0.<init>(r1)
            java.lang.String r2 = p445vi.w.a(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L36:
            java.lang.String r2 = "?"
            return r2
    }

    @Override // java.lang.reflect.WildcardType
    public final java.lang.reflect.Type[] getUpperBounds() {
            r2 = this;
            java.lang.reflect.Type r2 = r2.f77899a
            if (r2 != 0) goto L6
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
        L6:
            r0 = 1
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.reflect.Type[] r0 = r1.getUpperBounds()
            int r0 = java.util.Arrays.hashCode(r0)
            java.lang.reflect.Type[] r1 = r1.getLowerBounds()
            int r1 = java.util.Arrays.hashCode(r1)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.getTypeName()
            return r0
    }
}
