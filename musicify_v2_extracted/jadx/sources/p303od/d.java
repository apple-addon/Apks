package p303od;

import Bd.g;
import Bd.h;
import p342qd.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public final g a(Class cls, g gVar) {
        return gVar.f67370b == cls ? gVar : c().f74283b.f74271c.g(cls, gVar);
    }

    public final h b(Object obj) throws i {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == h.a.class || g.l(cls)) {
            return null;
        }
        if (h.class.isAssignableFrom(cls)) {
            u uVar = ((w) this).f67407a;
            uVar.e();
            return (h) g.e(cls, uVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    public abstract f<?> c();
}
