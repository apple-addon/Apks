package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements java.lang.reflect.TypeVariable<java.lang.reflect.GenericDeclaration>, java.lang.reflect.Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.q f77895a;

    public v(p445vi.q r2) {
            r1 = this;
            java.lang.String r0 = "typeParameter"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f77895a = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L1c
            vi.q r0 = r1.f77895a
            java.lang.String r0 = r0.getName()
            java.lang.reflect.TypeVariable r2 = (java.lang.reflect.TypeVariable) r2
            java.lang.String r2 = r2.getName()
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L17
            goto L1c
        L17:
            r1.getGenericDeclaration()
            r1 = 0
            throw r1
        L1c:
            r1 = 0
            return r1
    }

    @Override // java.lang.reflect.TypeVariable
    public final java.lang.reflect.Type[] getBounds() {
            r3 = this;
            vi.q r3 = r3.f77895a
            java.util.List r3 = r3.getUpperBounds()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L17:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r3.next()
            vi.p r1 = (p445vi.p) r1
            r2 = 1
            java.lang.reflect.Type r1 = p445vi.w.b(r1, r2)
            r0.add(r1)
            goto L17
        L2c:
            r3 = 0
            java.lang.reflect.Type[] r3 = new java.lang.reflect.Type[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            java.lang.reflect.Type[] r3 = (java.lang.reflect.Type[]) r3
            return r3
    }

    @Override // java.lang.reflect.TypeVariable
    public final java.lang.reflect.GenericDeclaration getGenericDeclaration() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getGenericDeclaration() is not yet supported for type variables created from KType: "
            r0.<init>(r1)
            vi.q r2 = r2.f77895a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            ai.o r0 = new ai.o
            java.lang.String r1 = "An operation is not implemented: "
            java.lang.String r2 = A.b.e(r1, r2)
            r0.<init>(r2)
            throw r0
    }

    @Override // java.lang.reflect.TypeVariable
    public final java.lang.String getName() {
            r0 = this;
            vi.q r0 = r0.f77895a
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // java.lang.reflect.Type
    public final java.lang.String getTypeName() {
            r0 = this;
            vi.q r0 = r0.f77895a
            java.lang.String r0 = r0.getName()
            return r0
    }

    public final int hashCode() {
            r1 = this;
            vi.q r0 = r1.f77895a
            r0.getName()
            r1.getGenericDeclaration()
            r1 = 0
            throw r1
    }

    public final java.lang.String toString() {
            r0 = this;
            vi.q r0 = r0.f77895a
            java.lang.String r0 = r0.getName()
            return r0
    }
}
