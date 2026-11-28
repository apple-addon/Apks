package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends Ki.B implements Ui.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Field f11266a;

    public z(java.lang.reflect.Field r2) {
            r1 = this;
            java.lang.String r0 = "member"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11266a = r2
            return
    }

    @Override // Ui.n
    public final boolean C() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.f11266a
            boolean r0 = r0.isEnumConstant()
            return r0
    }

    @Override // Ki.B
    public final java.lang.reflect.Member H() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.f11266a
            return r0
    }

    @Override // Ui.n
    public final Ui.w getType() {
            r3 = this;
            java.lang.reflect.Field r3 = r3.f11266a
            java.lang.reflect.Type r3 = r3.getGenericType()
            java.lang.String r0 = "getGenericType(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L1e
            r1 = r3
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r2 = r1.isPrimitive()
            if (r2 == 0) goto L1e
            Ki.E r3 = new Ki.E
            r3.<init>(r1)
            return r3
        L1e:
            boolean r1 = r3 instanceof java.lang.reflect.GenericArrayType
            if (r1 != 0) goto L40
            if (r0 == 0) goto L2e
            r0 = r3
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L2e
            goto L40
        L2e:
            boolean r0 = r3 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L3a
            Ki.J r0 = new Ki.J
            java.lang.reflect.WildcardType r3 = (java.lang.reflect.WildcardType) r3
            r0.<init>(r3)
            return r0
        L3a:
            Ki.v r0 = new Ki.v
            r0.<init>(r3)
            return r0
        L40:
            Ki.k r0 = new Ki.k
            r0.<init>(r3)
            return r0
    }
}
