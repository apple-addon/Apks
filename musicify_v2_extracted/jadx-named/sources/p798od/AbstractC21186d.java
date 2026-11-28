package p798od;

import p035Bd.C0358g;
import p035Bd.InterfaceC0359h;
import p832qd.AbstractC22801f;

/* JADX INFO: renamed from: od.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21186d {
    /* JADX INFO: renamed from: a */
    public final AbstractC21189g m27934a(Class cls, AbstractC21189g abstractC21189g) {
        return abstractC21189g.f69047b == cls ? abstractC21189g : mo27936c().f75995b.f75983c.m305g(cls, abstractC21189g);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC0359h m27935b(Object obj) throws C21191i {
        if (obj instanceof InterfaceC0359h) {
            return (InterfaceC0359h) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == InterfaceC0359h.a.class || C0358g.m588l(cls)) {
            return null;
        }
        if (InterfaceC0359h.class.isAssignableFrom(cls)) {
            C21203u c21203u = ((AbstractC21205w) this).f69085a;
            c21203u.m29123e();
            return (InterfaceC0359h) C0358g.m581e(cls, c21203u.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    /* JADX INFO: renamed from: c */
    public abstract AbstractC22801f<?> mo27936c();
}
