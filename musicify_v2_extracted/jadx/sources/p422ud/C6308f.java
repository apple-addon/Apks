package p422ud;

import Ad.n;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.Map;
import p303od.g;
import p342qd.f;

/* JADX INFO: renamed from: ud.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6308f extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f76765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f76766e;

    /* JADX INFO: renamed from: ud.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D f76767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Field f76768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m f76769c = m.a.f76788b;

        public a(D d10, Field field) {
            this.f76767a = d10;
            this.f76768b = field;
        }
    }

    public C6308f(p303od.a aVar, n nVar, f fVar) {
        super(aVar);
        this.f76765d = nVar;
        this.f76766e = aVar == null ? null : fVar;
    }

    public final Map e(D d10, g gVar) {
        g gVarR1 = gVar.r1();
        if (gVarR1 == null) {
            return null;
        }
        Map mapE = e(new D.a(this.f76765d, gVarR1.k1()), gVarR1);
        Annotation[] annotationArr = Bd.g.f1245a;
        for (Field field : gVar.f67370b.getDeclaredFields()) {
            if (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers())) {
                if (mapE == null) {
                    mapE = new LinkedHashMap();
                }
                a aVar = new a(d10, field);
                if (this.f76815a != null) {
                    aVar.f76769c = a(m.a.f76788b, field.getDeclaredAnnotations());
                }
                mapE.put(field.getName(), aVar);
            }
        }
        f fVar = this.f76766e;
        if (fVar != null) {
            ((p342qd.g) fVar).f74286d.getClass();
        }
        return mapE;
    }
}
