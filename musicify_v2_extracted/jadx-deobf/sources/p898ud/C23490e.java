package p898ud;

import de.AbstractC18125f;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import p035Bd.C0358g;
import p238L4.C3466h;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: ud.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23490e extends AbstractC23492g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d */
    public final transient Field f78513d;

    /* JADX INFO: renamed from: e */
    public final a f78514e;

    /* JADX INFO: renamed from: ud.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public Class<?> f78515a;

        /* JADX INFO: renamed from: b */
        public String f78516b;
    }

    public C23490e(InterfaceC23483D interfaceC23483D, Field field, C3466h c3466h) {
        super(interfaceC23483D, c3466h);
        this.f78513d = field;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: T0 */
    public final Class<?> mo24114T0() {
        return this.f78513d.getType();
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: V0 */
    public final AbstractC21189g mo24115V0() {
        return this.f78522b.mo29750J(this.f78513d.getGenericType());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C0358g.m587k(C23490e.class, obj) && ((C23490e) obj).f78513d == this.f78513d;
    }

    @Override // de.AbstractC18125f
    public final String getName() {
        return this.f78513d.getName();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: h1 */
    public final Class<?> mo29751h1() {
        return this.f78513d.getDeclaringClass();
    }

    public final int hashCode() {
        return this.f78513d.getName().hashCode();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: j1 */
    public final Member mo29752j1() {
        return this.f78513d;
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: k1 */
    public final Object mo29753k1(Object obj) throws IllegalArgumentException {
        try {
            return this.f78513d.get(obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Failed to getValue() for field " + mo29769i1() + ": " + e10.getMessage(), e10);
        }
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: n1 */
    public final AbstractC18125f mo29754n1(C3466h c3466h) {
        return new C23490e(this.f78522b, this.f78513d, c3466h);
    }

    public Object readResolve() {
        a aVar = this.f78514e;
        Class<?> cls = aVar.f78515a;
        try {
            Field declaredField = cls.getDeclaredField(aVar.f78516b);
            if (!declaredField.isAccessible()) {
                C0358g.m579c(declaredField, false);
            }
            return new C23490e(null, declaredField, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + aVar.f78516b + "' from Class '" + cls.getName());
        }
    }

    public final String toString() {
        return "[field " + mo29769i1() + "]";
    }

    public Object writeReplace() {
        a aVar = new a();
        Field field = this.f78513d;
        aVar.f78515a = field.getDeclaringClass();
        aVar.f78516b = field.getName();
        return new C23490e(aVar);
    }

    public C23490e(a aVar) {
        super(null, null);
        this.f78513d = null;
        this.f78514e = aVar;
    }
}
