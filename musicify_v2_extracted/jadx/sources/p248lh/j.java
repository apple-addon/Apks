package p248lh;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f64517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f64518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f64519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f64520d;

    public j(Method method, m mVar, Class<?> cls) {
        this.f64517a = method;
        this.f64518b = mVar;
        this.f64519c = cls;
    }

    public final synchronized void a() {
        if (this.f64520d == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f64517a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f64517a.getName());
            sb2.append('(');
            sb2.append(this.f64519c.getName());
            this.f64520d = sb2.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        a();
        j jVar = (j) obj;
        jVar.a();
        return this.f64520d.equals(jVar.f64520d);
    }

    public final int hashCode() {
        return this.f64517a.hashCode();
    }
}
