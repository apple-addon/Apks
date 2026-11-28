package p422ud;

import Ad.a;
import Ad.k;
import Ad.n;
import Bd.j;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p082de.AbstractC4927f;
import p303od.g;
import p342qd.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC4927f implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f76807c = n.d(null, k.J1(String.class), new C6303a(String.class));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f76808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f76809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f76810f;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j<g, n> f76811b;

    static {
        Class cls = Boolean.TYPE;
        f76808d = n.d(null, k.J1(cls), new C6303a(cls));
        Class cls2 = Integer.TYPE;
        f76809e = n.d(null, k.J1(cls2), new C6303a(cls2));
        Class cls3 = Long.TYPE;
        f76810f = n.d(null, k.J1(cls3), new C6303a(cls3));
    }

    public o() {
        super(false, 28);
        this.f76811b = new j<>(16, 64);
    }

    public static n h1(g gVar) {
        Class<?> cls = gVar.f67370b;
        if (!cls.isPrimitive()) {
            if (cls == String.class) {
                return f76807c;
            }
            return null;
        }
        if (cls == Boolean.TYPE) {
            return f76808d;
        }
        if (cls == Integer.TYPE) {
            return f76809e;
        }
        if (cls == Long.TYPE) {
            return f76810f;
        }
        return null;
    }

    public static C6303a i1(f fVar, g gVar, f fVar2) {
        List<g> list;
        gVar.getClass();
        if (gVar instanceof a) {
            if (fVar != null) {
                ((p342qd.g) fVar).f74286d.getClass();
            }
            return new C6303a(gVar.f67370b);
        }
        C6304b c6304b = new C6304b(fVar, gVar, fVar2);
        Annotation[] annotationArr = Bd.g.f1245a;
        if (gVar.v1(null) || gVar.v1(Object.class)) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList = new ArrayList(8);
            Bd.g.b(gVar, arrayList, false);
            list = arrayList;
        }
        List<g> list2 = list;
        Bd.a aVarC = c6304b.c(list2);
        n nVar = fVar.f74283b.f74271c;
        return new C6303a(gVar, c6304b.f76753d, list2, null, aVarC, c6304b.f76752c, c6304b.f76750a, fVar2, nVar);
    }
}
