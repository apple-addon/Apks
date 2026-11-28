package p898ud;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p013Ad.C0127m;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p035Bd.InterfaceC0352a;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.EnumC21196n;
import p832qd.AbstractC22801f;
import p832qd.AbstractC22802g;

/* JADX INFO: renamed from: ud.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23487b {

    /* JADX INFO: renamed from: a */
    public final AbstractC21183a f78502a;

    /* JADX INFO: renamed from: b */
    public final AbstractC22801f f78503b;

    /* JADX INFO: renamed from: c */
    public final C0127m f78504c;

    /* JADX INFO: renamed from: d */
    public final Class<?> f78505d;

    /* JADX INFO: renamed from: e */
    public final Class<?> f78506e;

    public C23487b(AbstractC22801f abstractC22801f, AbstractC21189g abstractC21189g, AbstractC22801f abstractC22801f2) {
        this.f78505d = abstractC21189g.f69047b;
        this.f78503b = abstractC22801f2;
        this.f78504c = abstractC21189g.mo281k1();
        abstractC22801f.getClass();
        this.f78502a = abstractC22801f.m29125g(EnumC21196n.USE_ANNOTATIONS) ? abstractC22801f.m29121c() : null;
        ((AbstractC22802g) abstractC22801f).f75999d.getClass();
        this.f78506e = null;
    }

    /* JADX INFO: renamed from: d */
    public static C23486a m29758d(AbstractC22801f<?> abstractC22801f, Class<?> cls) {
        if (cls.isArray()) {
            if (abstractC22801f != null) {
                ((AbstractC22802g) abstractC22801f).f75999d.getClass();
            }
            return new C23486a(cls);
        }
        C23487b c23487b = new C23487b(abstractC22801f, cls, abstractC22801f);
        List<AbstractC21189g> list = Collections.EMPTY_LIST;
        InterfaceC0352a interfaceC0352aM29761c = c23487b.m29761c(list);
        C0128n c0128n = abstractC22801f.f75995b.f75983c;
        return new C23486a(null, cls, list, c23487b.f78506e, interfaceC0352aM29761c, c23487b.f78504c, c23487b.f78502a, abstractC22801f, c0128n);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC23498m m29759a(AbstractC23498m abstractC23498m, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!abstractC23498m.mo29779d(annotation)) {
                    abstractC23498m = abstractC23498m.mo29776a(annotation);
                    if (this.f78502a.mo27900X(annotation)) {
                        abstractC23498m = m29760b(abstractC23498m, annotation);
                    }
                }
            }
        }
        return abstractC23498m;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC23498m m29760b(AbstractC23498m abstractC23498m, Annotation annotation) {
        for (Annotation annotation2 : C0358g.m583g(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !abstractC23498m.mo29779d(annotation2)) {
                abstractC23498m = abstractC23498m.mo29776a(annotation2);
                if (this.f78502a.mo27900X(annotation2)) {
                    abstractC23498m = m29760b(abstractC23498m, annotation2);
                }
            }
        }
        return abstractC23498m;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC0352a m29761c(List<AbstractC21189g> list) {
        AbstractC22801f abstractC22801f;
        if (this.f78502a == null) {
            return AbstractC23498m.f78539a;
        }
        AbstractC23498m abstractC23498mM29759a = AbstractC23498m.a.f78540b;
        Class<?> cls = this.f78505d;
        Class<?> superclass = this.f78506e;
        if (superclass != null && superclass != null) {
            abstractC23498mM29759a = m29759a(abstractC23498mM29759a, C0358g.m583g(superclass));
            LinkedList linkedList = new LinkedList();
            if (superclass != null && superclass != cls) {
                while (true) {
                    superclass = superclass.getSuperclass();
                    if (superclass == null || superclass == cls) {
                        break;
                    }
                    linkedList.add(superclass);
                }
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                abstractC23498mM29759a = m29759a(abstractC23498mM29759a, C0358g.m583g((Class) it.next()));
            }
        }
        AbstractC23498m abstractC23498mM29759a2 = m29759a(abstractC23498mM29759a, C0358g.m583g(cls));
        Iterator<AbstractC21189g> it2 = list.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            abstractC22801f = this.f78503b;
            if (!zHasNext) {
                break;
            }
            AbstractC21189g next = it2.next();
            if (abstractC22801f != null) {
                Class<?> cls2 = next.f69047b;
                ((AbstractC22802g) abstractC22801f).f75999d.getClass();
            }
            abstractC23498mM29759a2 = m29759a(abstractC23498mM29759a2, C0358g.m583g(next.f69047b));
        }
        if (abstractC22801f != null) {
            ((AbstractC22802g) abstractC22801f).f75999d.getClass();
        }
        return abstractC23498mM29759a2.mo29778c();
    }

    public C23487b(AbstractC22801f abstractC22801f, Class cls, AbstractC22801f abstractC22801f2) {
        this.f78505d = cls;
        this.f78503b = abstractC22801f2;
        this.f78504c = C0127m.f409g;
        if (abstractC22801f == null) {
            this.f78502a = null;
            this.f78506e = null;
        } else {
            this.f78502a = abstractC22801f.m29125g(EnumC21196n.USE_ANNOTATIONS) ? abstractC22801f.m29121c() : null;
            ((AbstractC22802g) abstractC22801f).f75999d.getClass();
            this.f78506e = null;
        }
    }
}
