package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.c f13451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.b f13452b;

    static {
        p087dj.c cVar = new p087dj.c("kotlin.jvm.JvmField");
        f13451a = cVar;
        dj.b.a.b(cVar);
        dj.b.a.b(new p087dj.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f13452b = dj.b.a.a("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String propertyName) {
        kotlin.jvm.internal.l.g(propertyName, "propertyName");
        if (c(propertyName)) {
            return propertyName;
        }
        return "get" + Bj.a.b(propertyName);
    }

    public static final String b(String str) {
        String strB;
        StringBuilder sb2 = new StringBuilder("set");
        if (c(str)) {
            strB = str.substring(2);
            kotlin.jvm.internal.l.f(strB, "substring(...)");
        } else {
            strB = Bj.a.b(str);
        }
        sb2.append(strB);
        return sb2.toString();
    }

    public static final boolean c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        if (Gj.w.E(name, "is", false) && name.length() != 2) {
            char cCharAt = name.charAt(2);
            if (kotlin.jvm.internal.l.h(97, cCharAt) > 0 || kotlin.jvm.internal.l.h(cCharAt, 122) > 0) {
                return true;
            }
        }
        return false;
    }
}
