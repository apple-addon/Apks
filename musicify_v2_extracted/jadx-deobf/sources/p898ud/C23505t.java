package p898ud;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import p138G8.C1592m;

/* JADX INFO: renamed from: ud.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23505t {

    /* JADX INFO: renamed from: c */
    public static final Class<?>[] f78576c = new Class[0];

    /* JADX INFO: renamed from: a */
    public final String f78577a;

    /* JADX INFO: renamed from: b */
    public final Class<?>[] f78578b;

    public C23505t(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C23505t.class) {
            return false;
        }
        C23505t c23505t = (C23505t) obj;
        if (!this.f78577a.equals(c23505t.f78577a)) {
            return false;
        }
        Class<?>[] clsArr = this.f78578b;
        int length = clsArr.length;
        Class<?>[] clsArr2 = c23505t.f78578b;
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
        return this.f78577a.hashCode() + this.f78578b.length;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f78577a);
        sb2.append("(");
        return C1592m.m2677b(this.f78578b.length, "-args)", sb2);
    }

    public C23505t(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public C23505t(String str, Class<?>[] clsArr) {
        this.f78577a = str;
        this.f78578b = clsArr == null ? f78576c : clsArr;
    }
}
