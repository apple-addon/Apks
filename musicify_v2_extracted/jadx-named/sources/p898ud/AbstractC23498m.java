package p898ud;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p035Bd.InterfaceC0352a;
import p238L4.C3466h;

/* JADX INFO: renamed from: ud.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23498m {

    /* JADX INFO: renamed from: a */
    public static final c f78539a = new c();

    /* JADX INFO: renamed from: ud.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC23498m {

        /* JADX INFO: renamed from: b */
        public static final a f78540b = new a();

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: a */
        public final AbstractC23498m mo29776a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            e eVar = new e();
            eVar.f78544b = clsAnnotationType;
            eVar.f78545c = annotation;
            return eVar;
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: b */
        public final C3466h mo29777b() {
            return new C3466h();
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: c */
        public final InterfaceC0352a mo29778c() {
            return AbstractC23498m.f78539a;
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: d */
        public final boolean mo29779d(Annotation annotation) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ud.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC23498m {

        /* JADX INFO: renamed from: b */
        public final HashMap<Class<?>, Annotation> f78541b;

        public b(Class cls, Annotation annotation, Class cls2, Annotation annotation2) {
            HashMap<Class<?>, Annotation> map = new HashMap<>();
            this.f78541b = map;
            map.put(cls, annotation);
            map.put(cls2, annotation2);
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: a */
        public final AbstractC23498m mo29776a(Annotation annotation) {
            this.f78541b.put(annotation.annotationType(), annotation);
            return this;
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: b */
        public final C3466h mo29777b() {
            C3466h c3466h = new C3466h();
            for (Annotation annotation : this.f78541b.values()) {
                if (((HashMap) c3466h.f11710b) == null) {
                    c3466h.f11710b = new HashMap();
                }
                Annotation annotation2 = (Annotation) ((HashMap) c3466h.f11710b).put(annotation.annotationType(), annotation);
                if (annotation2 != null) {
                    annotation2.equals(annotation);
                }
            }
            return c3466h;
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: c */
        public final InterfaceC0352a mo29778c() {
            HashMap<Class<?>, Annotation> map = this.f78541b;
            if (map.size() != 2) {
                return new C3466h(map);
            }
            Iterator<Map.Entry<Class<?>, Annotation>> it = map.entrySet().iterator();
            Map.Entry<Class<?>, Annotation> next = it.next();
            Map.Entry<Class<?>, Annotation> next2 = it.next();
            return new f(next.getKey(), next.getValue(), next2.getKey(), next2.getValue());
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: d */
        public final boolean mo29779d(Annotation annotation) {
            return this.f78541b.containsKey(annotation.annotationType());
        }
    }

    /* JADX INFO: renamed from: ud.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC0352a, Serializable {
        private static final long serialVersionUID = 1;

        @Override // p035Bd.InterfaceC0352a
        /* JADX INFO: renamed from: a */
        public final <A extends Annotation> A mo557a(Class<A> cls) {
            return null;
        }

        @Override // p035Bd.InterfaceC0352a
        public final int size() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ud.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements InterfaceC0352a, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final Class<?> f78542a;

        /* JADX INFO: renamed from: b */
        public final Annotation f78543b;

        public d(Class<?> cls, Annotation annotation) {
            this.f78542a = cls;
            this.f78543b = annotation;
        }

        @Override // p035Bd.InterfaceC0352a
        /* JADX INFO: renamed from: a */
        public final <A extends Annotation> A mo557a(Class<A> cls) {
            if (this.f78542a == cls) {
                return (A) this.f78543b;
            }
            return null;
        }

        @Override // p035Bd.InterfaceC0352a
        public final int size() {
            return 1;
        }
    }

    /* JADX INFO: renamed from: ud.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC23498m {

        /* JADX INFO: renamed from: b */
        public Class<?> f78544b;

        /* JADX INFO: renamed from: c */
        public Annotation f78545c;

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: a */
        public final AbstractC23498m mo29776a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            Class<?> cls = this.f78544b;
            if (cls != clsAnnotationType) {
                return new b(cls, this.f78545c, clsAnnotationType, annotation);
            }
            this.f78545c = annotation;
            return this;
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: b */
        public final C3466h mo29777b() {
            Annotation annotation = this.f78545c;
            HashMap map = new HashMap(4);
            map.put(this.f78544b, annotation);
            return new C3466h(map);
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: c */
        public final InterfaceC0352a mo29778c() {
            return new d(this.f78544b, this.f78545c);
        }

        @Override // p898ud.AbstractC23498m
        /* JADX INFO: renamed from: d */
        public final boolean mo29779d(Annotation annotation) {
            return annotation.annotationType() == this.f78544b;
        }
    }

    /* JADX INFO: renamed from: ud.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f implements InterfaceC0352a, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final Class<?> f78546a;

        /* JADX INFO: renamed from: b */
        public final Class<?> f78547b;

        /* JADX INFO: renamed from: c */
        public final Annotation f78548c;

        /* JADX INFO: renamed from: d */
        public final Annotation f78549d;

        public f(Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            this.f78546a = cls;
            this.f78548c = annotation;
            this.f78547b = cls2;
            this.f78549d = annotation2;
        }

        @Override // p035Bd.InterfaceC0352a
        /* JADX INFO: renamed from: a */
        public final <A extends Annotation> A mo557a(Class<A> cls) {
            if (this.f78546a == cls) {
                return (A) this.f78548c;
            }
            if (this.f78547b == cls) {
                return (A) this.f78549d;
            }
            return null;
        }

        @Override // p035Bd.InterfaceC0352a
        public final int size() {
            return 2;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC23498m mo29776a(Annotation annotation);

    /* JADX INFO: renamed from: b */
    public abstract C3466h mo29777b();

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC0352a mo29778c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo29779d(Annotation annotation);
}
