package p326pg;

import J4.Y;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<u<? super T>> f68556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<k> f68557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f68559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d<T> f68560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<Class<?>> f68561g;

    public a(String str, Set<u<? super T>> set, Set<k> set2, int i10, int i11, d<T> dVar, Set<Class<?>> set3) {
        this.f68555a = str;
        this.f68556b = Collections.unmodifiableSet(set);
        this.f68557c = Collections.unmodifiableSet(set2);
        this.f68558d = i10;
        this.f68559e = i11;
        this.f68560f = dVar;
        this.f68561g = Collections.unmodifiableSet(set3);
    }

    public static <T> C0805a<T> a(Class<T> cls) {
        return new C0805a<>(cls, new Class[0]);
    }

    public static <T> C0805a<T> b(u<T> uVar) {
        return new C0805a<>(uVar, new u[0]);
    }

    @SafeVarargs
    public static <T> a<T> c(T t9, Class<T> cls, Class<? super T>... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(u.a(cls));
        for (Class<? super T> cls2 : clsArr) {
            p423ue.a.d(cls2, "Null interface");
            hashSet.add(u.a(cls2));
        }
        return new a<>(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new Y(t9, 9), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f68556b.toArray()) + ">{" + this.f68558d + ", type=" + this.f68559e + ", deps=" + Arrays.toString(this.f68557c.toArray()) + "}";
    }

    /* JADX INFO: renamed from: pg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0805a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f68562a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f68563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f68564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f68565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f68566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d<T> f68567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashSet f68568g;

        public C0805a(Class cls, Class[] clsArr) {
            HashSet hashSet = new HashSet();
            this.f68563b = hashSet;
            this.f68564c = new HashSet();
            this.f68565d = 0;
            this.f68566e = 0;
            this.f68568g = new HashSet();
            hashSet.add(u.a(cls));
            for (Class cls2 : clsArr) {
                p423ue.a.d(cls2, "Null interface");
                this.f68563b.add(u.a(cls2));
            }
        }

        public final void a(k kVar) {
            if (this.f68563b.contains(kVar.f68588a)) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            this.f68564c.add(kVar);
        }

        public final a<T> b() {
            if (this.f68567f != null) {
                return new a<>(this.f68562a, new HashSet(this.f68563b), new HashSet(this.f68564c), this.f68565d, this.f68566e, this.f68567f, this.f68568g);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        public final void c(int i10) {
            if (!(this.f68565d == 0)) {
                throw new IllegalStateException("Instantiation type has already been set.");
            }
            this.f68565d = i10;
        }

        public C0805a(u uVar, u[] uVarArr) {
            HashSet hashSet = new HashSet();
            this.f68563b = hashSet;
            this.f68564c = new HashSet();
            this.f68565d = 0;
            this.f68566e = 0;
            this.f68568g = new HashSet();
            hashSet.add(uVar);
            for (u uVar2 : uVarArr) {
                p423ue.a.d(uVar2, "Null interface");
            }
            Collections.addAll(this.f68563b, uVarArr);
        }
    }
}
