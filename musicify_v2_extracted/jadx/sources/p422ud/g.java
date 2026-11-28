package p422ud;

import L4.h;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.util.HashMap;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends AbstractC4927f implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient D f76770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient h f76771c;

    public g(D d10, h hVar) {
        super(false, 27);
        this.f76770b = d10;
        this.f76771c = hVar;
    }

    @Override // p082de.AbstractC4927f
    public final <A extends Annotation> A P0(Class<A> cls) {
        h hVar = this.f76771c;
        if (hVar == null) {
            return null;
        }
        return (A) hVar.a(cls);
    }

    public abstract Class<?> h1();

    public String i1() {
        return h1().getName() + "#" + getName();
    }

    public abstract Member j1();

    public abstract Object k1(Object obj) throws UnsupportedOperationException, IllegalArgumentException;

    public final boolean l1(Class<?> cls) {
        HashMap map;
        h hVar = this.f76771c;
        if (hVar == null || (map = (HashMap) hVar.f11578b) == null) {
            return false;
        }
        return map.containsKey(cls);
    }

    public final boolean m1(Class<? extends Annotation>[] clsArr) {
        h hVar = this.f76771c;
        if (hVar == null || ((HashMap) hVar.f11578b) == null) {
            return false;
        }
        for (Class<? extends Annotation> cls : clsArr) {
            if (((HashMap) hVar.f11578b).containsKey(cls)) {
                return true;
            }
        }
        return false;
    }

    public abstract AbstractC4927f n1(h hVar);
}
