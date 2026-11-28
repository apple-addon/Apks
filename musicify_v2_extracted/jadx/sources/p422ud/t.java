package p422ud;

import G8.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?>[] f76824c = new Class[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?>[] f76826b;

    public t(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != t.class) {
            return false;
        }
        t tVar = (t) obj;
        if (!this.f76825a.equals(tVar.f76825a)) {
            return false;
        }
        Class<?>[] clsArr = this.f76826b;
        int length = clsArr.length;
        Class<?>[] clsArr2 = tVar.f76826b;
        if (clsArr2.length != length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (clsArr2[i10] != clsArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f76825a.hashCode() + this.f76826b.length;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f76825a);
        sb2.append("(");
        return m.b(this.f76826b.length, "-args)", sb2);
    }

    public t(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public t(String str, Class<?>[] clsArr) {
        this.f76825a = str;
        this.f76826b = clsArr == null ? f76824c : clsArr;
    }
}
