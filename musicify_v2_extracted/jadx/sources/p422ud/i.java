package p422ud;

import Bd.g;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p342qd.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f76778d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D f76779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f76780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m f76781c;

        public a(D d10, Method method, m mVar) {
            this.f76779a = d10;
            this.f76780b = method;
            this.f76781c = mVar;
        }
    }

    public i(p303od.a aVar, f fVar) {
        super(aVar);
        this.f76778d = aVar == null ? null : fVar;
    }

    public static boolean f(Method method) {
        return (Modifier.isStatic(method.getModifiers()) || method.isSynthetic() || method.isBridge() || method.getParameterTypes().length > 2) ? false : true;
    }

    public final void e(D d10, Class cls, LinkedHashMap linkedHashMap, Class cls2) {
        List list;
        p303od.a aVar = this.f76815a;
        if (cls2 != null && aVar != null) {
            Annotation[] annotationArr = g.f1245a;
            if (cls2 == null || cls2 == cls || cls2 == Object.class) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList = new ArrayList(8);
                g.a(cls2, cls, arrayList);
                list = arrayList;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                    if (f(method)) {
                        t tVar = new t(method);
                        a aVar2 = (a) linkedHashMap.get(tVar);
                        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                        if (aVar2 == null) {
                            linkedHashMap.put(tVar, new a(d10, null, b(declaredAnnotations)));
                        } else {
                            aVar2.f76781c = c(aVar2.f76781c, declaredAnnotations);
                        }
                    }
                }
            }
        }
        if (cls == null) {
            return;
        }
        for (Method method2 : g.h(cls)) {
            if (f(method2)) {
                t tVar2 = new t(method2);
                a aVar3 = (a) linkedHashMap.get(tVar2);
                if (aVar3 == null) {
                    linkedHashMap.put(tVar2, new a(d10, method2, aVar == null ? m.a.f76788b : b(method2.getDeclaredAnnotations())));
                } else {
                    if (aVar != null) {
                        aVar3.f76781c = c(aVar3.f76781c, method2.getDeclaredAnnotations());
                    }
                    Method method3 = aVar3.f76780b;
                    if (method3 == null) {
                        aVar3.f76780b = method2;
                    } else if (Modifier.isAbstract(method3.getModifiers()) && !Modifier.isAbstract(method2.getModifiers())) {
                        aVar3.f76780b = method2;
                        aVar3.f76779a = d10;
                    }
                }
            }
        }
    }
}
