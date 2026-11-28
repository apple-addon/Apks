package p483xi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final java.lang.reflect.Field a(p445vi.l<?> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            yi.a0 r1 = p503yi.p0.c(r1)
            if (r1 == 0) goto L14
            java.lang.Object r1 = r1.l
            java.lang.Object r1 = r1.getValue()
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public static final java.lang.reflect.Method b(p445vi.g<?> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            yi.p r2 = p503yi.p0.a(r2)
            r0 = 0
            if (r2 == 0) goto L17
            zi.h r2 = r2.n()
            if (r2 == 0) goto L17
            java.lang.reflect.Member r2 = r2.a()
            goto L18
        L17:
            r2 = r0
        L18:
            boolean r1 = r2 instanceof java.lang.reflect.Method
            if (r1 == 0) goto L1f
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2
            return r2
        L1f:
            return r0
    }
}
