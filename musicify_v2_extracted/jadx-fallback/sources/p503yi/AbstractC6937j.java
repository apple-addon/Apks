package p503yi;

/* JADX INFO: renamed from: yi.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6937j {

    /* JADX INFO: renamed from: yi.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p503yi.AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<java.lang.reflect.Method> f85742a;

        /* JADX INFO: renamed from: yi.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0911a<T> implements java.util.Comparator {
            @Override // java.util.Comparator
            public final int compare(T r1, T r2) {
                    r0 = this;
                    java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
                    java.lang.String r0 = r1.getName()
                    java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2
                    java.lang.String r1 = r2.getName()
                    int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                    return r0
            }
        }

        public a(java.lang.Class<?> r3) {
                r2 = this;
                java.lang.String r0 = "jClass"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                java.lang.reflect.Method[] r3 = r3.getDeclaredMethods()
                java.lang.String r0 = "getDeclaredMethods(...)"
                kotlin.jvm.internal.l.f(r3, r0)
                yi.j$a$a r0 = new yi.j$a$a
                r0.<init>()
                int r1 = r3.length
                if (r1 != 0) goto L1a
                goto L27
            L1a:
                int r1 = r3.length
                java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
                java.lang.String r1 = "copyOf(...)"
                kotlin.jvm.internal.l.f(r3, r1)
                p242la.C5335f0.H(r3, r0)
            L27:
                java.util.List r3 = p242la.C5335f0.d(r3)
                r2.f85742a = r3
                return
        }

        @Override // p503yi.AbstractC6937j
        public final java.lang.String a() {
                r6 = this;
                java.util.List<java.lang.reflect.Method> r6 = r6.f85742a
                r0 = r6
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                yi.i r4 = p503yi.C6936i.f85740a
                java.lang.String r2 = "<init>("
                java.lang.String r3 = ")V"
                java.lang.String r1 = ""
                r5 = 24
                java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
                return r6
        }
    }

    /* JADX INFO: renamed from: yi.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p503yi.AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Constructor<?> f85743a;

        public b(java.lang.reflect.Constructor<?> r2) {
                r1 = this;
                java.lang.String r0 = "constructor"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85743a = r2
                return
        }

        @Override // p503yi.AbstractC6937j
        public final java.lang.String a() {
                r6 = this;
                java.lang.reflect.Constructor<?> r6 = r6.f85743a
                java.lang.Class[] r0 = r6.getParameterTypes()
                java.lang.String r6 = "getParameterTypes(...)"
                kotlin.jvm.internal.l.f(r0, r6)
                yi.k r4 = p503yi.C6938k.f85752b
                java.lang.String r2 = "<init>("
                java.lang.String r3 = ")V"
                java.lang.String r1 = ""
                r5 = 24
                java.lang.String r6 = p042bi.n.b0(r0, r1, r2, r3, r4, r5)
                return r6
        }
    }

    /* JADX INFO: renamed from: yi.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p503yi.AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f85744a;

        public c(java.lang.reflect.Method r2) {
                r1 = this;
                java.lang.String r0 = "method"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f85744a = r2
                return
        }

        @Override // p503yi.AbstractC6937j
        public final java.lang.String a() {
                r0 = this;
                java.lang.reflect.Method r0 = r0.f85744a
                java.lang.String r0 = D0.n.b(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: yi.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p503yi.AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final cj.d.b f85745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f85746b;

        public d(cj.d.b r1) {
                r0 = this;
                r0.<init>()
                r0.f85745a = r1
                java.lang.String r1 = r1.a()
                r0.f85746b = r1
                return
        }

        @Override // p503yi.AbstractC6937j
        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.f85746b
                return r0
        }
    }

    /* JADX INFO: renamed from: yi.j$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p503yi.AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final cj.d.b f85747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f85748b;

        public e(cj.d.b r1) {
                r0 = this;
                r0.<init>()
                r0.f85747a = r1
                java.lang.String r1 = r1.a()
                r0.f85748b = r1
                return
        }

        @Override // p503yi.AbstractC6937j
        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.f85748b
                return r0
        }
    }

    public AbstractC6937j() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.lang.String a();
}
