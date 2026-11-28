package p291Ni;

import dj.C18163b;
import dj.C18164c;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p149Gj.C1732w;

/* JADX INFO: renamed from: Ni.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4002A {

    /* JADX INFO: renamed from: a */
    public static final C18164c f13621a;

    /* JADX INFO: renamed from: b */
    public static final C18163b f13622b;

    static {
        C18164c c18164c = new C18164c("kotlin.jvm.JvmField");
        f13621a = c18164c;
        C18163b.a.m24167b(c18164c);
        C18163b.a.m24167b(new C18164c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f13622b = C18163b.a.m24166a("kotlin/jvm/internal/RepeatableContainer", false);
    }

    /* JADX INFO: renamed from: a */
    public static final String m6084a(String propertyName) {
        C19981l.m26525g(propertyName, "propertyName");
        if (m6086c(propertyName)) {
            return propertyName;
        }
        return "get" + C0433a.m806b(propertyName);
    }

    /* JADX INFO: renamed from: b */
    public static final String m6085b(String str) {
        String strM806b;
        StringBuilder sb2 = new StringBuilder("set");
        if (m6086c(str)) {
            strM806b = str.substring(2);
            C19981l.m26524f(strM806b, "substring(...)");
        } else {
            strM806b = C0433a.m806b(str);
        }
        sb2.append(strM806b);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m6086c(String name) {
        C19981l.m26525g(name, "name");
        if (C1732w.m2973E(name, "is", false) && name.length() != 2) {
            char cCharAt = name.charAt(2);
            if (C19981l.m26526h(97, cCharAt) > 0 || C19981l.m26526h(cCharAt, 122) > 0) {
                return true;
            }
        }
        return false;
    }
}
