package p898ud;

import de.AbstractC18125f;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.util.HashMap;
import p238L4.C3466h;

/* JADX INFO: renamed from: ud.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23492g extends AbstractC18125f implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b */
    public final transient InterfaceC23483D f78522b;

    /* JADX INFO: renamed from: c */
    public final transient C3466h f78523c;

    public AbstractC23492g(InterfaceC23483D interfaceC23483D, C3466h c3466h) {
        super(false, 27);
        this.f78522b = interfaceC23483D;
        this.f78523c = c3466h;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: P0 */
    public final <A extends Annotation> A mo24110P0(Class<A> cls) {
        C3466h c3466h = this.f78523c;
        if (c3466h == null) {
            return null;
        }
        return (A) c3466h.mo557a(cls);
    }

    /* JADX INFO: renamed from: h1 */
    public abstract Class<?> mo29751h1();

    /* JADX INFO: renamed from: i1 */
    public String mo29769i1() {
        return mo29751h1().getName() + "#" + getName();
    }

    /* JADX INFO: renamed from: j1 */
    public abstract Member mo29752j1();

    /* JADX INFO: renamed from: k1 */
    public abstract Object mo29753k1(Object obj) throws UnsupportedOperationException, IllegalArgumentException;

    /* JADX INFO: renamed from: l1 */
    public final boolean m29770l1(Class<?> cls) {
        HashMap map;
        C3466h c3466h = this.f78523c;
        if (c3466h == null || (map = (HashMap) c3466h.f11710b) == null) {
            return false;
        }
        return map.containsKey(cls);
    }

    /* JADX INFO: renamed from: m1 */
    public final boolean m29771m1(Class<? extends Annotation>[] clsArr) {
        C3466h c3466h = this.f78523c;
        if (c3466h == null || ((HashMap) c3466h.f11710b) == null) {
            return false;
        }
        for (Class<? extends Annotation> cls : clsArr) {
            if (((HashMap) c3466h.f11710b).containsKey(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n1 */
    public abstract AbstractC18125f mo29754n1(C3466h c3466h);
}
