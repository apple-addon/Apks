package p422ud;

import L4.h;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f76787a = new c();

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f76788b = new a();

        @Override // p422ud.m
        public final m a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            e eVar = new e();
            eVar.f76792b = clsAnnotationType;
            eVar.f76793c = annotation;
            return eVar;
        }

        @Override // p422ud.m
        public final h b() {
            return new h();
        }

        @Override // p422ud.m
        public final Bd.a c() {
            return m.f76787a;
        }

        @Override // p422ud.m
        public final boolean d(Annotation annotation) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap<Class<?>, Annotation> f76789b;

        public b(Class cls, Annotation annotation, Class cls2, Annotation annotation2) {
            HashMap<Class<?>, Annotation> map = new HashMap<>();
            this.f76789b = map;
            map.put(cls, annotation);
            map.put(cls2, annotation2);
        }

        @Override // p422ud.m
        public final m a(Annotation annotation) {
            this.f76789b.put(annotation.annotationType(), annotation);
            return this;
        }

        @Override // p422ud.m
        public final h b() {
            h hVar = new h();
            for (Annotation annotation : this.f76789b.values()) {
                if (((HashMap) hVar.f11578b) == null) {
                    hVar.f11578b = new HashMap();
                }
                Annotation annotation2 = (Annotation) ((HashMap) hVar.f11578b).put(annotation.annotationType(), annotation);
                if (annotation2 != null) {
                    annotation2.equals(annotation);
                }
            }
            return hVar;
        }

        @Override // p422ud.m
        public final Bd.a c() {
            HashMap<Class<?>, Annotation> map = this.f76789b;
            if (map.size() != 2) {
                return new h(map);
            }
            Iterator<Map.Entry<Class<?>, Annotation>> it = map.entrySet().iterator();
            Map.Entry<Class<?>, Annotation> next = it.next();
            Map.Entry<Class<?>, Annotation> next2 = it.next();
            return new f(next.getKey(), next.getValue(), next2.getKey(), next2.getValue());
        }

        @Override // p422ud.m
        public final boolean d(Annotation annotation) {
            return this.f76789b.containsKey(annotation.annotationType());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Bd.a, Serializable {
        private static final long serialVersionUID = 1;

        @Override // Bd.a
        public final <A extends Annotation> A a(Class<A> cls) {
            return null;
        }

        @Override // Bd.a
        public final int size() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Bd.a, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f76790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Annotation f76791b;

        public d(Class<?> cls, Annotation annotation) {
            this.f76790a = cls;
            this.f76791b = annotation;
        }

        @Override // Bd.a
        public final <A extends Annotation> A a(Class<A> cls) {
            if (this.f76790a == cls) {
                return (A) this.f76791b;
            }
            return null;
        }

        @Override // Bd.a
        public final int size() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Class<?> f76792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Annotation f76793c;

        @Override // p422ud.m
        public final m a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            Class<?> cls = this.f76792b;
            if (cls != clsAnnotationType) {
                return new b(cls, this.f76793c, clsAnnotationType, annotation);
            }
            this.f76793c = annotation;
            return this;
        }

        @Override // p422ud.m
        public final h b() {
            Annotation annotation = this.f76793c;
            HashMap map = new HashMap(4);
            map.put(this.f76792b, annotation);
            return new h(map);
        }

        @Override // p422ud.m
        public final Bd.a c() {
            return new d(this.f76792b, this.f76793c);
        }

        @Override // p422ud.m
        public final boolean d(Annotation annotation) {
            return annotation.annotationType() == this.f76792b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements Bd.a, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f76794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<?> f76795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Annotation f76796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Annotation f76797d;

        public f(Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            this.f76794a = cls;
            this.f76796c = annotation;
            this.f76795b = cls2;
            this.f76797d = annotation2;
        }

        @Override // Bd.a
        public final <A extends Annotation> A a(Class<A> cls) {
            if (this.f76794a == cls) {
                return (A) this.f76796c;
            }
            if (this.f76795b == cls) {
                return (A) this.f76797d;
            }
            return null;
        }

        @Override // Bd.a
        public final int size() {
            return 2;
        }
    }

    public abstract m a(Annotation annotation);

    public abstract h b();

    public abstract Bd.a c();

    public abstract boolean d(Annotation annotation);
}
