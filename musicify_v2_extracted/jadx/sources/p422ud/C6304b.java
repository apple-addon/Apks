package p422ud;

import Ad.m;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p303od.a;
import p303od.g;
import p303od.n;
import p342qd.f;

/* JADX INFO: renamed from: ud.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6304b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f76750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f76751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f76752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class<?> f76753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<?> f76754e;

    public C6304b(f fVar, g gVar, f fVar2) {
        this.f76753d = gVar.f67370b;
        this.f76751b = fVar2;
        this.f76752c = gVar.k1();
        fVar.getClass();
        this.f76750a = fVar.g(n.USE_ANNOTATIONS) ? fVar.c() : null;
        ((p342qd.g) fVar).f74286d.getClass();
        this.f76754e = null;
    }

    public static C6303a d(f<?> fVar, Class<?> cls) {
        if (cls.isArray()) {
            if (fVar != null) {
                ((p342qd.g) fVar).f74286d.getClass();
            }
            return new C6303a(cls);
        }
        C6304b c6304b = new C6304b(fVar, cls, fVar);
        List<g> list = Collections.EMPTY_LIST;
        Bd.a aVarC = c6304b.c(list);
        Ad.n nVar = fVar.f74283b.f74271c;
        return new C6303a(null, cls, list, c6304b.f76754e, aVarC, c6304b.f76752c, c6304b.f76750a, fVar, nVar);
    }

    public final m a(m mVar, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!mVar.d(annotation)) {
                    mVar = mVar.a(annotation);
                    if (this.f76750a.X(annotation)) {
                        mVar = b(mVar, annotation);
                    }
                }
            }
        }
        return mVar;
    }

    public final m b(m mVar, Annotation annotation) {
        for (Annotation annotation2 : Bd.g.g(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !mVar.d(annotation2)) {
                mVar = mVar.a(annotation2);
                if (this.f76750a.X(annotation2)) {
                    mVar = b(mVar, annotation2);
                }
            }
        }
        return mVar;
    }

    public final Bd.a c(List<g> list) {
        f fVar;
        if (this.f76750a == null) {
            return m.f76787a;
        }
        m mVarA = m.a.f76788b;
        Class<?> cls = this.f76753d;
        Class<?> superclass = this.f76754e;
        if (superclass != null && superclass != null) {
            mVarA = a(mVarA, Bd.g.g(superclass));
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
                mVarA = a(mVarA, Bd.g.g((Class) it.next()));
            }
        }
        m mVarA2 = a(mVarA, Bd.g.g(cls));
        Iterator<g> it2 = list.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            fVar = this.f76751b;
            if (!zHasNext) {
                break;
            }
            g next = it2.next();
            if (fVar != null) {
                Class<?> cls2 = next.f67370b;
                ((p342qd.g) fVar).f74286d.getClass();
            }
            mVarA2 = a(mVarA2, Bd.g.g(next.f67370b));
        }
        if (fVar != null) {
            ((p342qd.g) fVar).f74286d.getClass();
        }
        return mVarA2.c();
    }

    public C6304b(f fVar, Class cls, f fVar2) {
        this.f76753d = cls;
        this.f76751b = fVar2;
        this.f76752c = m.f439g;
        if (fVar == null) {
            this.f76750a = null;
            this.f76754e = null;
        } else {
            this.f76750a = fVar.g(n.USE_ANNOTATIONS) ? fVar.c() : null;
            ((p342qd.g) fVar).f74286d.getClass();
            this.f76754e = null;
        }
    }
}
