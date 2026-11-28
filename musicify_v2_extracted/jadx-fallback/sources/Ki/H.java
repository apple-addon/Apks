package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends Ki.x implements Ui.d, Ui.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.TypeVariable<?> f11219a;

    public H(java.lang.reflect.TypeVariable<?> r2) {
            r1 = this;
            java.lang.String r0 = "typeVariable"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11219a = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ki.H
            if (r0 == 0) goto L12
            Ki.H r2 = (Ki.H) r2
            java.lang.reflect.TypeVariable<?> r2 = r2.f11219a
            java.lang.reflect.TypeVariable<?> r1 = r1.f11219a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // Ui.d
    public final java.util.Collection getAnnotations() {
            r1 = this;
            java.lang.reflect.TypeVariable<?> r1 = r1.f11219a
            boolean r0 = r1 instanceof java.lang.reflect.AnnotatedElement
            if (r0 == 0) goto L9
            java.lang.reflect.AnnotatedElement r1 = (java.lang.reflect.AnnotatedElement) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L17
            java.lang.annotation.Annotation[] r1 = r1.getDeclaredAnnotations()
            if (r1 == 0) goto L17
            java.util.ArrayList r1 = B3.h.k(r1)
            goto L19
        L17:
            bi.x r1 = p042bi.x.f36258a
        L19:
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    @Override // Ui.s
    public final p087dj.f getName() {
            r0 = this;
            java.lang.reflect.TypeVariable<?> r0 = r0.f11219a
            java.lang.String r0 = r0.getName()
            dj.f r0 = p087dj.f.o(r0)
            return r0
    }

    @Override // Ui.x
    public final java.util.Collection getUpperBounds() {
            r5 = this;
            java.lang.reflect.TypeVariable<?> r5 = r5.f11219a
            java.lang.reflect.Type[] r5 = r5.getBounds()
            java.lang.String r0 = "getBounds(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.length
            r0.<init>(r1)
            int r1 = r5.length
            r2 = 0
        L13:
            if (r2 >= r1) goto L22
            r3 = r5[r2]
            Ki.v r4 = new Ki.v
            r4.<init>(r3)
            r0.add(r4)
            int r2 = r2 + 1
            goto L13
        L22:
            java.lang.Object r5 = p042bi.v.B0(r0)
            Ki.v r5 = (Ki.v) r5
            if (r5 == 0) goto L2d
            java.lang.reflect.Type r5 = r5.f11262a
            goto L2e
        L2d:
            r5 = 0
        L2e:
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            boolean r5 = kotlin.jvm.internal.l.c(r5, r1)
            if (r5 == 0) goto L38
            bi.x r0 = p042bi.x.f36258a
        L38:
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.TypeVariable<?> r0 = r0.f11219a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Ki.H> r1 = Ki.H.class
            java.lang.String r2 = ": "
            J3.I.b(r1, r0, r2)
            java.lang.reflect.TypeVariable<?> r3 = r3.f11219a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // Ui.d
    public final Ui.InterfaceC2500a x(p087dj.c r3) {
            r2 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.reflect.TypeVariable<?> r2 = r2.f11219a
            boolean r0 = r2 instanceof java.lang.reflect.AnnotatedElement
            r1 = 0
            if (r0 == 0) goto Lf
            java.lang.reflect.AnnotatedElement r2 = (java.lang.reflect.AnnotatedElement) r2
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 == 0) goto L1d
            java.lang.annotation.Annotation[] r2 = r2.getDeclaredAnnotations()
            if (r2 == 0) goto L1d
            Ki.g r2 = B3.h.j(r2, r3)
            return r2
        L1d:
            return r1
    }
}
