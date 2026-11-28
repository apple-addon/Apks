package p898ud;

import de.AbstractC18125f;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import p035Bd.C0358g;
import p238L4.C3466h;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: ud.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23493h extends AbstractC23497l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e */
    public final transient Method f78524e;

    /* JADX INFO: renamed from: f */
    public Class<?>[] f78525f;

    /* JADX INFO: renamed from: g */
    public final a f78526g;

    /* JADX INFO: renamed from: ud.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public Class<?> f78527a;

        /* JADX INFO: renamed from: b */
        public String f78528b;

        /* JADX INFO: renamed from: c */
        public Class<?>[] f78529c;
    }

    public C23493h(InterfaceC23483D interfaceC23483D, Method method, C3466h c3466h, C3466h[] c3466hArr) {
        super(interfaceC23483D, c3466h, c3466hArr);
        if (method == null) {
            throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
        }
        this.f78524e = method;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: T0 */
    public final Class<?> mo24114T0() {
        return this.f78524e.getReturnType();
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: V0 */
    public final AbstractC21189g mo24115V0() {
        return this.f78522b.mo29750J(this.f78524e.getGenericReturnType());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C0358g.m587k(C23493h.class, obj) && ((C23493h) obj).f78524e == this.f78524e;
    }

    @Override // de.AbstractC18125f
    public final String getName() {
        return this.f78524e.getName();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: h1 */
    public final Class<?> mo29751h1() {
        return this.f78524e.getDeclaringClass();
    }

    public final int hashCode() {
        return this.f78524e.getName().hashCode();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: i1 */
    public final String mo29769i1() {
        return String.format("%s(%d params)", super.mo29769i1(), Integer.valueOf(m29772r1().length));
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: j1 */
    public final Member mo29752j1() {
        return this.f78524e;
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: k1 */
    public final Object mo29753k1(Object obj) throws IllegalArgumentException {
        try {
            return this.f78524e.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new IllegalArgumentException("Failed to getValue() with method " + mo29769i1() + ": " + e10.getMessage(), e10);
        }
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: n1 */
    public final AbstractC18125f mo29754n1(C3466h c3466h) {
        return new C23493h(this.f78522b, this.f78524e, c3466h, this.f78538d);
    }

    @Override // p898ud.AbstractC23497l
    /* JADX INFO: renamed from: q1 */
    public final AbstractC21189g mo29762q1(int i10) {
        Type[] genericParameterTypes = this.f78524e.getGenericParameterTypes();
        if (i10 >= genericParameterTypes.length) {
            return null;
        }
        return this.f78522b.mo29750J(genericParameterTypes[i10]);
    }

    /* JADX INFO: renamed from: r1 */
    public final Class<?>[] m29772r1() {
        if (this.f78525f == null) {
            this.f78525f = this.f78524e.getParameterTypes();
        }
        return this.f78525f;
    }

    public Object readResolve() {
        a aVar = this.f78526g;
        Class<?> cls = aVar.f78527a;
        try {
            Method declaredMethod = cls.getDeclaredMethod(aVar.f78528b, aVar.f78529c);
            if (!declaredMethod.isAccessible()) {
                C0358g.m579c(declaredMethod, false);
            }
            return new C23493h(null, declaredMethod, null, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + aVar.f78528b + "' from Class '" + cls.getName());
        }
    }

    public final String toString() {
        return "[method " + mo29769i1() + "]";
    }

    public Object writeReplace() {
        a aVar = new a();
        Method method = this.f78524e;
        aVar.f78527a = method.getDeclaringClass();
        aVar.f78528b = method.getName();
        aVar.f78529c = method.getParameterTypes();
        return new C23493h(aVar);
    }

    public C23493h(a aVar) {
        super(null, null, null);
        this.f78524e = null;
        this.f78526g = aVar;
    }
}
