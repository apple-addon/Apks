package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends Ki.B implements Ui.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Constructor<?> f11264a;

    public w(java.lang.reflect.Constructor<?> r2) {
            r1 = this;
            java.lang.String r0 = "member"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11264a = r2
            return
    }

    @Override // Ki.B
    public final java.lang.reflect.Member H() {
            r0 = this;
            java.lang.reflect.Constructor<?> r0 = r0.f11264a
            return r0
    }

    @Override // Ui.k
    public final java.util.List<Ui.z> g() {
            r5 = this;
            java.lang.reflect.Constructor<?> r0 = r5.f11264a
            java.lang.reflect.Type[] r1 = r0.getGenericParameterTypes()
            kotlin.jvm.internal.l.d(r1)
            int r2 = r1.length
            if (r2 != 0) goto Lf
            bi.x r5 = p042bi.x.f36258a
            return r5
        Lf:
            java.lang.Class r2 = r0.getDeclaringClass()
            java.lang.Class r3 = r2.getDeclaringClass()
            if (r3 == 0) goto L2b
            int r2 = r2.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 != 0) goto L2b
            r2 = 1
            int r3 = r1.length
            java.lang.Object[] r1 = p242la.C5335f0.n(r1, r2, r3)
            java.lang.reflect.Type[] r1 = (java.lang.reflect.Type[]) r1
        L2b:
            java.lang.annotation.Annotation[][] r2 = r0.getParameterAnnotations()
            int r3 = r2.length
            int r4 = r1.length
            if (r3 < r4) goto L4a
            int r3 = r2.length
            int r4 = r1.length
            if (r3 <= r4) goto L41
            int r3 = r2.length
            int r4 = r1.length
            int r3 = r3 - r4
            int r4 = r2.length
            java.lang.Object[] r2 = p242la.C5335f0.n(r2, r3, r4)
            java.lang.annotation.Annotation[][] r2 = (java.lang.annotation.Annotation[][]) r2
        L41:
            boolean r0 = r0.isVarArgs()
            java.util.ArrayList r5 = r5.I(r1, r2, r0)
            return r5
        L4a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal generic signature: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.<init>(r0)
            throw r5
    }

    @Override // Ui.y
    public final java.util.ArrayList getTypeParameters() {
            r5 = this;
            java.lang.reflect.Constructor<?> r5 = r5.f11264a
            java.lang.reflect.TypeVariable[] r5 = r5.getTypeParameters()
            java.lang.String r0 = "getTypeParameters(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.length
            r0.<init>(r1)
            int r1 = r5.length
            r2 = 0
        L13:
            if (r2 >= r1) goto L22
            r3 = r5[r2]
            Ki.H r4 = new Ki.H
            r4.<init>(r3)
            r0.add(r4)
            int r2 = r2 + 1
            goto L13
        L22:
            return r0
    }
}
