package p898ud;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p035Bd.C0358g;
import p798od.AbstractC21183a;
import p832qd.AbstractC22801f;

/* JADX INFO: renamed from: ud.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23494i extends C23502q {

    /* JADX INFO: renamed from: d */
    public final AbstractC22801f f78530d;

    /* JADX INFO: renamed from: ud.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC23483D f78531a;

        /* JADX INFO: renamed from: b */
        public Method f78532b;

        /* JADX INFO: renamed from: c */
        public AbstractC23498m f78533c;

        public a(InterfaceC23483D interfaceC23483D, Method method, AbstractC23498m abstractC23498m) {
            this.f78531a = interfaceC23483D;
            this.f78532b = method;
            this.f78533c = abstractC23498m;
        }
    }

    public C23494i(AbstractC21183a abstractC21183a, AbstractC22801f abstractC22801f) {
        super(abstractC21183a);
        this.f78530d = abstractC21183a == null ? null : abstractC22801f;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m29773f(Method method) {
        return (Modifier.isStatic(method.getModifiers()) || method.isSynthetic() || method.isBridge() || method.getParameterTypes().length > 2) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public final void m29774e(InterfaceC23483D interfaceC23483D, Class cls, LinkedHashMap linkedHashMap, Class cls2) {
        List list;
        AbstractC21183a abstractC21183a = this.f78567a;
        if (cls2 != null && abstractC21183a != null) {
            Annotation[] annotationArr = C0358g.f1227a;
            if (cls2 == null || cls2 == cls || cls2 == Object.class) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList = new ArrayList(8);
                C0358g.m577a(cls2, cls, arrayList);
                list = arrayList;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                    if (m29773f(method)) {
                        C23505t c23505t = new C23505t(method);
                        a aVar = (a) linkedHashMap.get(c23505t);
                        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                        if (aVar == null) {
                            linkedHashMap.put(c23505t, new a(interfaceC23483D, null, m29792b(declaredAnnotations)));
                        } else {
                            aVar.f78533c = m29793c(aVar.f78533c, declaredAnnotations);
                        }
                    }
                }
            }
        }
        if (cls == null) {
            return;
        }
        for (Method method2 : C0358g.m584h(cls)) {
            if (m29773f(method2)) {
                C23505t c23505t2 = new C23505t(method2);
                a aVar2 = (a) linkedHashMap.get(c23505t2);
                if (aVar2 == null) {
                    linkedHashMap.put(c23505t2, new a(interfaceC23483D, method2, abstractC21183a == null ? AbstractC23498m.a.f78540b : m29792b(method2.getDeclaredAnnotations())));
                } else {
                    if (abstractC21183a != null) {
                        aVar2.f78533c = m29793c(aVar2.f78533c, method2.getDeclaredAnnotations());
                    }
                    Method method3 = aVar2.f78532b;
                    if (method3 == null) {
                        aVar2.f78532b = method2;
                    } else if (Modifier.isAbstract(method3.getModifiers()) && !Modifier.isAbstract(method2.getModifiers())) {
                        aVar2.f78532b = method2;
                        aVar2.f78531a = interfaceC23483D;
                    }
                }
            }
        }
    }
}
