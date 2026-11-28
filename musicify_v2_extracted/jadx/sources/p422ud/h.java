package p422ud;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import p082de.AbstractC4927f;
import p303od.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Method f76772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Class<?>[] f76773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f76774g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Class<?> f76775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f76776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Class<?>[] f76777c;
    }

    public h(D d10, Method method, L4.h hVar, L4.h[] hVarArr) {
        super(d10, hVar, hVarArr);
        if (method == null) {
            throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
        }
        this.f76772e = method;
    }

    @Override // p082de.AbstractC4927f
    public final Class<?> T0() {
        return this.f76772e.getReturnType();
    }

    @Override // p082de.AbstractC4927f
    public final g V0() {
        return this.f76770b.J(this.f76772e.getGenericReturnType());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return Bd.g.k(h.class, obj) && ((h) obj).f76772e == this.f76772e;
    }

    @Override // p082de.AbstractC4927f
    public final String getName() {
        return this.f76772e.getName();
    }

    @Override // p422ud.g
    public final Class<?> h1() {
        return this.f76772e.getDeclaringClass();
    }

    public final int hashCode() {
        return this.f76772e.getName().hashCode();
    }

    @Override // p422ud.g
    public final String i1() {
        return String.format("%s(%d params)", super.i1(), Integer.valueOf(r1().length));
    }

    @Override // p422ud.g
    public final Member j1() {
        return this.f76772e;
    }

    @Override // p422ud.g
    public final Object k1(Object obj) throws IllegalArgumentException {
        try {
            return this.f76772e.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new IllegalArgumentException("Failed to getValue() with method " + i1() + ": " + e10.getMessage(), e10);
        }
    }

    @Override // p422ud.g
    public final AbstractC4927f n1(L4.h hVar) {
        return new h(this.f76770b, this.f76772e, hVar, this.f76786d);
    }

    @Override // p422ud.l
    public final g q1(int i10) {
        Type[] genericParameterTypes = this.f76772e.getGenericParameterTypes();
        if (i10 >= genericParameterTypes.length) {
            return null;
        }
        return this.f76770b.J(genericParameterTypes[i10]);
    }

    public final Class<?>[] r1() {
        if (this.f76773f == null) {
            this.f76773f = this.f76772e.getParameterTypes();
        }
        return this.f76773f;
    }

    public Object readResolve() {
        a aVar = this.f76774g;
        Class<?> cls = aVar.f76775a;
        try {
            Method declaredMethod = cls.getDeclaredMethod(aVar.f76776b, aVar.f76777c);
            if (!declaredMethod.isAccessible()) {
                Bd.g.c(declaredMethod, false);
            }
            return new h(null, declaredMethod, null, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + aVar.f76776b + "' from Class '" + cls.getName());
        }
    }

    public final String toString() {
        return "[method " + i1() + "]";
    }

    public Object writeReplace() {
        a aVar = new a();
        Method method = this.f76772e;
        aVar.f76775a = method.getDeclaringClass();
        aVar.f76776b = method.getName();
        aVar.f76777c = method.getParameterTypes();
        return new h(aVar);
    }

    public h(a aVar) {
        super(null, null, null);
        this.f76772e = null;
        this.f76774g = aVar;
    }
}
