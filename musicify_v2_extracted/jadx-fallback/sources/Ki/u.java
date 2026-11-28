package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends Ki.AbstractC1635h implements Ui.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<?> f11261b;

    public u(p087dj.f r1, java.lang.Class<?> r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f11261b = r2
            return
    }

    @Override // Ui.h
    public final Ki.G a() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f11261b
            boolean r0 = r1.isPrimitive()
            if (r0 == 0) goto Le
            Ki.E r0 = new Ki.E
            r0.<init>(r1)
            return r0
        Le:
            boolean r0 = r1 instanceof java.lang.reflect.GenericArrayType
            if (r0 != 0) goto L2b
            boolean r0 = r1.isArray()
            if (r0 == 0) goto L19
            goto L2b
        L19:
            boolean r0 = r1 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L25
            Ki.J r0 = new Ki.J
            java.lang.reflect.WildcardType r1 = (java.lang.reflect.WildcardType) r1
            r0.<init>(r1)
            return r0
        L25:
            Ki.v r0 = new Ki.v
            r0.<init>(r1)
            return r0
        L2b:
            Ki.k r0 = new Ki.k
            r0.<init>(r1)
            return r0
    }
}
