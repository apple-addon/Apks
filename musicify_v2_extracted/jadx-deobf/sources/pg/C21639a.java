package pg;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p196J4.C2658Y;
import p899ue.C23512a;

/* JADX INFO: renamed from: pg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21639a<T> {

    /* JADX INFO: renamed from: a */
    public final String f70246a;

    /* JADX INFO: renamed from: b */
    public final Set<C21659u<? super T>> f70247b;

    /* JADX INFO: renamed from: c */
    public final Set<C21649k> f70248c;

    /* JADX INFO: renamed from: d */
    public final int f70249d;

    /* JADX INFO: renamed from: e */
    public final int f70250e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21642d<T> f70251f;

    /* JADX INFO: renamed from: g */
    public final Set<Class<?>> f70252g;

    public C21639a(String str, Set<C21659u<? super T>> set, Set<C21649k> set2, int i10, int i11, InterfaceC21642d<T> interfaceC21642d, Set<Class<?>> set3) {
        this.f70246a = str;
        this.f70247b = Collections.unmodifiableSet(set);
        this.f70248c = Collections.unmodifiableSet(set2);
        this.f70249d = i10;
        this.f70250e = i11;
        this.f70251f = interfaceC21642d;
        this.f70252g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: renamed from: a */
    public static <T> a<T> m28296a(Class<T> cls) {
        return new a<>(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: b */
    public static <T> a<T> m28297b(C21659u<T> c21659u) {
        return new a<>(c21659u, new C21659u[0]);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: c */
    public static <T> C21639a<T> m28298c(T t9, Class<T> cls, Class<? super T>... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(C21659u.m28317a(cls));
        for (Class<? super T> cls2 : clsArr) {
            C23512a.m29824d(cls2, "Null interface");
            hashSet.add(C21659u.m28317a(cls2));
        }
        return new C21639a<>(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C2658Y(t9, 9), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f70247b.toArray()) + ">{" + this.f70249d + ", type=" + this.f70250e + ", deps=" + Arrays.toString(this.f70248c.toArray()) + "}";
    }

    /* JADX INFO: renamed from: pg.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> {

        /* JADX INFO: renamed from: a */
        public String f70253a = null;

        /* JADX INFO: renamed from: b */
        public final HashSet f70254b;

        /* JADX INFO: renamed from: c */
        public final HashSet f70255c;

        /* JADX INFO: renamed from: d */
        public int f70256d;

        /* JADX INFO: renamed from: e */
        public int f70257e;

        /* JADX INFO: renamed from: f */
        public InterfaceC21642d<T> f70258f;

        /* JADX INFO: renamed from: g */
        public final HashSet f70259g;

        public a(Class cls, Class[] clsArr) {
            HashSet hashSet = new HashSet();
            this.f70254b = hashSet;
            this.f70255c = new HashSet();
            this.f70256d = 0;
            this.f70257e = 0;
            this.f70259g = new HashSet();
            hashSet.add(C21659u.m28317a(cls));
            for (Class cls2 : clsArr) {
                C23512a.m29824d(cls2, "Null interface");
                this.f70254b.add(C21659u.m28317a(cls2));
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m28299a(C21649k c21649k) {
            if (this.f70254b.contains(c21649k.f70279a)) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            this.f70255c.add(c21649k);
        }

        /* JADX INFO: renamed from: b */
        public final C21639a<T> m28300b() {
            if (this.f70258f != null) {
                return new C21639a<>(this.f70253a, new HashSet(this.f70254b), new HashSet(this.f70255c), this.f70256d, this.f70257e, this.f70258f, this.f70259g);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        /* JADX INFO: renamed from: c */
        public final void m28301c(int i10) {
            if (!(this.f70256d == 0)) {
                throw new IllegalStateException("Instantiation type has already been set.");
            }
            this.f70256d = i10;
        }

        public a(C21659u c21659u, C21659u[] c21659uArr) {
            HashSet hashSet = new HashSet();
            this.f70254b = hashSet;
            this.f70255c = new HashSet();
            this.f70256d = 0;
            this.f70257e = 0;
            this.f70259g = new HashSet();
            hashSet.add(c21659u);
            for (C21659u c21659u2 : c21659uArr) {
                C23512a.m29824d(c21659u2, "Null interface");
            }
            Collections.addAll(this.f70254b, c21659uArr);
        }
    }
}
