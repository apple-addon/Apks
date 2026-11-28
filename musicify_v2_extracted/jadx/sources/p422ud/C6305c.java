package p422ud;

import L4.h;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import p082de.AbstractC4927f;
import p303od.g;

/* JADX INFO: renamed from: ud.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6305c extends l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Constructor<?> f76755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f76756f;

    /* JADX INFO: renamed from: ud.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Class<?> f76757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Class<?>[] f76758b;
    }

    public C6305c(D d10, Constructor<?> constructor, h hVar, h[] hVarArr) {
        super(d10, hVar, hVarArr);
        if (constructor == null) {
            throw new IllegalArgumentException("Null constructor not allowed");
        }
        this.f76755e = constructor;
    }

    @Override // p082de.AbstractC4927f
    public final Class<?> T0() {
        return this.f76755e.getDeclaringClass();
    }

    @Override // p082de.AbstractC4927f
    public final g V0() {
        return this.f76770b.J(this.f76755e.getDeclaringClass());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return Bd.g.k(C6305c.class, obj) && ((C6305c) obj).f76755e == this.f76755e;
    }

    @Override // p082de.AbstractC4927f
    public final String getName() {
        return this.f76755e.getName();
    }

    @Override // p422ud.g
    public final Class<?> h1() {
        return this.f76755e.getDeclaringClass();
    }

    public final int hashCode() {
        return this.f76755e.getName().hashCode();
    }

    @Override // p422ud.g
    public final Member j1() {
        return this.f76755e;
    }

    @Override // p422ud.g
    public final Object k1(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of ".concat(this.f76755e.getDeclaringClass().getName()));
    }

    @Override // p422ud.g
    public final AbstractC4927f n1(h hVar) {
        return new C6305c(this.f76770b, this.f76755e, hVar, this.f76786d);
    }

    @Override // p422ud.l
    public final g q1(int i10) {
        Type[] genericParameterTypes = this.f76755e.getGenericParameterTypes();
        if (i10 >= genericParameterTypes.length) {
            return null;
        }
        return this.f76770b.J(genericParameterTypes[i10]);
    }

    public Object readResolve() {
        a aVar = this.f76756f;
        Class<?> cls = aVar.f76757a;
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(aVar.f76758b);
            if (!declaredConstructor.isAccessible()) {
                Bd.g.c(declaredConstructor, false);
            }
            return new C6305c(null, declaredConstructor, null, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find constructor with " + aVar.f76758b.length + " args from Class '" + cls.getName());
        }
    }

    public final String toString() {
        return "[constructor for " + this.f76755e.getName() + ", annotations: " + this.f76771c + "]";
    }

    public Object writeReplace() {
        a aVar = new a();
        Constructor<?> constructor = this.f76755e;
        aVar.f76757a = constructor.getDeclaringClass();
        aVar.f76758b = constructor.getParameterTypes();
        return new C6305c(aVar);
    }

    public C6305c(a aVar) {
        super(null, null, null);
        this.f76755e = null;
        this.f76756f = aVar;
    }
}
