package p898ud;

import de.AbstractC18125f;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p013Ad.C0115a;
import p013Ad.C0125k;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p035Bd.C0361j;
import p035Bd.InterfaceC0352a;
import p798od.AbstractC21189g;
import p832qd.AbstractC22801f;
import p832qd.AbstractC22802g;

/* JADX INFO: renamed from: ud.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23500o extends AbstractC18125f implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final C23499n f78559c = C23499n.m29780d(null, C0125k.m283J1(String.class), new C23486a(String.class));

    /* JADX INFO: renamed from: d */
    public static final C23499n f78560d;

    /* JADX INFO: renamed from: e */
    public static final C23499n f78561e;

    /* JADX INFO: renamed from: f */
    public static final C23499n f78562f;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b */
    public final C0361j<AbstractC21189g, C23499n> f78563b;

    static {
        Class cls = Boolean.TYPE;
        f78560d = C23499n.m29780d(null, C0125k.m283J1(cls), new C23486a(cls));
        Class cls2 = Integer.TYPE;
        f78561e = C23499n.m29780d(null, C0125k.m283J1(cls2), new C23486a(cls2));
        Class cls3 = Long.TYPE;
        f78562f = C23499n.m29780d(null, C0125k.m283J1(cls3), new C23486a(cls3));
    }

    public C23500o() {
        super(false, 28);
        this.f78563b = new C0361j<>(16, 64);
    }

    /* JADX INFO: renamed from: h1 */
    public static C23499n m29784h1(AbstractC21189g abstractC21189g) {
        Class<?> cls = abstractC21189g.f69047b;
        if (!cls.isPrimitive()) {
            if (cls == String.class) {
                return f78559c;
            }
            return null;
        }
        if (cls == Boolean.TYPE) {
            return f78560d;
        }
        if (cls == Integer.TYPE) {
            return f78561e;
        }
        if (cls == Long.TYPE) {
            return f78562f;
        }
        return null;
    }

    /* JADX INFO: renamed from: i1 */
    public static C23486a m29785i1(AbstractC22801f abstractC22801f, AbstractC21189g abstractC21189g, AbstractC22801f abstractC22801f2) {
        List<AbstractC21189g> list;
        abstractC21189g.getClass();
        if (abstractC21189g instanceof C0115a) {
            if (abstractC22801f != null) {
                ((AbstractC22802g) abstractC22801f).f75999d.getClass();
            }
            return new C23486a(abstractC21189g.f69047b);
        }
        C23487b c23487b = new C23487b(abstractC22801f, abstractC21189g, abstractC22801f2);
        Annotation[] annotationArr = C0358g.f1227a;
        if (abstractC21189g.m27939v1(null) || abstractC21189g.m27939v1(Object.class)) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList = new ArrayList(8);
            C0358g.m578b(abstractC21189g, arrayList, false);
            list = arrayList;
        }
        List<AbstractC21189g> list2 = list;
        InterfaceC0352a interfaceC0352aM29761c = c23487b.m29761c(list2);
        C0128n c0128n = abstractC22801f.f75995b.f75983c;
        return new C23486a(abstractC21189g, c23487b.f78505d, list2, null, interfaceC0352aM29761c, c23487b.f78504c, c23487b.f78502a, abstractC22801f2, c0128n);
    }
}
