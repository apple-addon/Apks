package p422ud;

import L4.h;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import p082de.AbstractC4927f;
import p303od.g;

/* JADX INFO: renamed from: ud.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6307e extends g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Field f76761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f76762e;

    /* JADX INFO: renamed from: ud.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Class<?> f76763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f76764b;
    }

    public C6307e(D d10, Field field, h hVar) {
        super(d10, hVar);
        this.f76761d = field;
    }

    @Override // p082de.AbstractC4927f
    public final Class<?> T0() {
        return this.f76761d.getType();
    }

    @Override // p082de.AbstractC4927f
    public final g V0() {
        return this.f76770b.J(this.f76761d.getGenericType());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return Bd.g.k(C6307e.class, obj) && ((C6307e) obj).f76761d == this.f76761d;
    }

    @Override // p082de.AbstractC4927f
    public final String getName() {
        return this.f76761d.getName();
    }

    @Override // p422ud.g
    public final Class<?> h1() {
        return this.f76761d.getDeclaringClass();
    }

    public final int hashCode() {
        return this.f76761d.getName().hashCode();
    }

    @Override // p422ud.g
    public final Member j1() {
        return this.f76761d;
    }

    @Override // p422ud.g
    public final Object k1(Object obj) throws IllegalArgumentException {
        try {
            return this.f76761d.get(obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Failed to getValue() for field " + i1() + ": " + e10.getMessage(), e10);
        }
    }

    @Override // p422ud.g
    public final AbstractC4927f n1(h hVar) {
        return new C6307e(this.f76770b, this.f76761d, hVar);
    }

    public Object readResolve() {
        a aVar = this.f76762e;
        Class<?> cls = aVar.f76763a;
        try {
            Field declaredField = cls.getDeclaredField(aVar.f76764b);
            if (!declaredField.isAccessible()) {
                Bd.g.c(declaredField, false);
            }
            return new C6307e(null, declaredField, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + aVar.f76764b + "' from Class '" + cls.getName());
        }
    }

    public final String toString() {
        return "[field " + i1() + "]";
    }

    public Object writeReplace() {
        a aVar = new a();
        Field field = this.f76761d;
        aVar.f76763a = field.getDeclaringClass();
        aVar.f76764b = field.getName();
        return new C6307e(aVar);
    }

    public C6307e(a aVar) {
        super(null, null);
        this.f76761d = null;
        this.f76762e = aVar;
    }
}
