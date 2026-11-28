package p753lh;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: lh.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20398j {

    /* JADX INFO: renamed from: a */
    public final Method f66163a;

    /* JADX INFO: renamed from: b */
    public final EnumC20401m f66164b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f66165c;

    /* JADX INFO: renamed from: d */
    public String f66166d;

    public C20398j(Method method, EnumC20401m enumC20401m, Class<?> cls) {
        this.f66163a = method;
        this.f66164b = enumC20401m;
        this.f66165c = cls;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m26877a() {
        if (this.f66166d == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f66163a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f66163a.getName());
            sb2.append('(');
            sb2.append(this.f66165c.getName());
            this.f66166d = sb2.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C20398j)) {
            return false;
        }
        m26877a();
        C20398j c20398j = (C20398j) obj;
        c20398j.m26877a();
        return this.f66166d.equals(c20398j.f66166d);
    }

    public final int hashCode() {
        return this.f66163a.hashCode();
    }
}
