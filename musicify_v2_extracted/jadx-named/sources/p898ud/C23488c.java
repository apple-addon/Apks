package p898ud;

import de.AbstractC18125f;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import p035Bd.C0358g;
import p238L4.C3466h;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: ud.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23488c extends AbstractC23497l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e */
    public final Constructor<?> f78507e;

    /* JADX INFO: renamed from: f */
    public final a f78508f;

    /* JADX INFO: renamed from: ud.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public Class<?> f78509a;

        /* JADX INFO: renamed from: b */
        public Class<?>[] f78510b;
    }

    public C23488c(InterfaceC23483D interfaceC23483D, Constructor<?> constructor, C3466h c3466h, C3466h[] c3466hArr) {
        super(interfaceC23483D, c3466h, c3466hArr);
        if (constructor == null) {
            throw new IllegalArgumentException("Null constructor not allowed");
        }
        this.f78507e = constructor;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: T0 */
    public final Class<?> mo24114T0() {
        return this.f78507e.getDeclaringClass();
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: V0 */
    public final AbstractC21189g mo24115V0() {
        return this.f78522b.mo29750J(this.f78507e.getDeclaringClass());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C0358g.m587k(C23488c.class, obj) && ((C23488c) obj).f78507e == this.f78507e;
    }

    @Override // de.AbstractC18125f
    public final String getName() {
        return this.f78507e.getName();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: h1 */
    public final Class<?> mo29751h1() {
        return this.f78507e.getDeclaringClass();
    }

    public final int hashCode() {
        return this.f78507e.getName().hashCode();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: j1 */
    public final Member mo29752j1() {
        return this.f78507e;
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: k1 */
    public final Object mo29753k1(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of ".concat(this.f78507e.getDeclaringClass().getName()));
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: n1 */
    public final AbstractC18125f mo29754n1(C3466h c3466h) {
        return new C23488c(this.f78522b, this.f78507e, c3466h, this.f78538d);
    }

    @Override // p898ud.AbstractC23497l
    /* JADX INFO: renamed from: q1 */
    public final AbstractC21189g mo29762q1(int i10) {
        Type[] genericParameterTypes = this.f78507e.getGenericParameterTypes();
        if (i10 >= genericParameterTypes.length) {
            return null;
        }
        return this.f78522b.mo29750J(genericParameterTypes[i10]);
    }

    public Object readResolve() {
        a aVar = this.f78508f;
        Class<?> cls = aVar.f78509a;
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(aVar.f78510b);
            if (!declaredConstructor.isAccessible()) {
                C0358g.m579c(declaredConstructor, false);
            }
            return new C23488c(null, declaredConstructor, null, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find constructor with " + aVar.f78510b.length + " args from Class '" + cls.getName());
        }
    }

    public final String toString() {
        return "[constructor for " + this.f78507e.getName() + ", annotations: " + this.f78523c + "]";
    }

    public Object writeReplace() {
        a aVar = new a();
        Constructor<?> constructor = this.f78507e;
        aVar.f78509a = constructor.getDeclaringClass();
        aVar.f78510b = constructor.getParameterTypes();
        return new C23488c(aVar);
    }

    public C23488c(a aVar) {
        super(null, null, null);
        this.f78507e = null;
        this.f78508f = aVar;
    }
}
