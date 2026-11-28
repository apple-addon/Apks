package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.c f13451a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.b f13452b = null;

    static {
            dj.c r0 = new dj.c
            java.lang.String r1 = "kotlin.jvm.JvmField"
            r0.<init>(r1)
            Ni.A.f13451a = r0
            dj.b.a.b(r0)
            dj.c r0 = new dj.c
            java.lang.String r1 = "kotlin.reflect.jvm.internal.ReflectionFactoryImpl"
            r0.<init>(r1)
            dj.b.a.b(r0)
            r0 = 0
            java.lang.String r1 = "kotlin/jvm/internal/RepeatableContainer"
            dj.b r0 = dj.b.a.a(r1, r0)
            Ni.A.f13452b = r0
            return
    }

    public static final java.lang.String a(java.lang.String r2) {
            java.lang.String r0 = "propertyName"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = c(r2)
            if (r0 == 0) goto Lc
            return r2
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "get"
            r0.<init>(r1)
            java.lang.String r2 = Bj.a.b(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public static final java.lang.String b(java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "set"
            r0.<init>(r1)
            boolean r1 = c(r2)
            if (r1 == 0) goto L18
            r1 = 2
            java.lang.String r2 = r2.substring(r1)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            goto L1c
        L18:
            java.lang.String r2 = Bj.a.b(r2)
        L1c:
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public static final boolean c(java.lang.String r3) {
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "is"
            r1 = 0
            boolean r0 = Gj.w.E(r3, r0, r1)
            if (r0 != 0) goto Lf
            goto L2c
        Lf:
            int r0 = r3.length()
            r2 = 2
            if (r0 != r2) goto L17
            goto L2c
        L17:
            char r3 = r3.charAt(r2)
            r0 = 97
            int r0 = kotlin.jvm.internal.l.h(r0, r3)
            if (r0 > 0) goto L2d
            r0 = 122(0x7a, float:1.71E-43)
            int r3 = kotlin.jvm.internal.l.h(r3, r0)
            if (r3 <= 0) goto L2c
            goto L2d
        L2c:
            return r1
        L2d:
            r3 = 1
            return r3
    }
}
