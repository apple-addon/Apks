package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.lang.reflect.GenericArrayType, java.lang.reflect.Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Type f77886a;

    public a(java.lang.reflect.Type r2) {
            r1 = this;
            java.lang.String r0 = "elementType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f77886a = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.reflect.GenericArrayType
            if (r0 == 0) goto L14
            java.lang.reflect.GenericArrayType r2 = (java.lang.reflect.GenericArrayType) r2
            java.lang.reflect.Type r2 = r2.getGenericComponentType()
            java.lang.reflect.Type r1 = r1.f77886a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // java.lang.reflect.GenericArrayType
    public final java.lang.reflect.Type getGenericComponentType() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f77886a
            return r0
    }

    @Override // java.lang.reflect.Type
    public final java.lang.String getTypeName() {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.reflect.Type r1 = r1.f77886a
            java.lang.String r1 = p445vi.w.a(r1)
            r0.append(r1)
            java.lang.String r1 = "[]"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f77886a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.getTypeName()
            return r0
    }
}
