package Xi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Wi.u.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f26441i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.HashMap f26442j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f26443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f26444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String[] f26446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String[] f26447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String[] f26448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Xi.a.EnumC0281a f26449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String[] f26450h;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements Wi.u.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f26451a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f26451a = r0
                return
        }

        @Override // Wi.u.b
        public final void a() {
                r2 = this;
                java.util.ArrayList r0 = r2.f26451a
                r1 = 0
                java.lang.String[] r1 = new java.lang.String[r1]
                java.lang.Object[] r0 = r0.toArray(r1)
                java.lang.String[] r0 = (java.lang.String[]) r0
                r2.f(r0)
                return
        }

        @Override // Wi.u.b
        public final void b(p190ij.f r1) {
                r0 = this;
                return
        }

        @Override // Wi.u.b
        public final Wi.u.a c(p087dj.b r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Wi.u.b
        public final void d(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.lang.String
                if (r0 == 0) goto Lb
                java.util.ArrayList r1 = r1.f26451a
                java.lang.String r2 = (java.lang.String) r2
                r1.add(r2)
            Lb:
                return
        }

        @Override // Wi.u.b
        public final void e(p087dj.b r1, p087dj.f r2) {
                r0 = this;
                return
        }

        public abstract void f(java.lang.String[] r1);
    }

    /* JADX INFO: renamed from: Xi.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0283b implements Wi.u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Xi.b f26452a;

        public C0283b(Xi.b r1) {
                r0 = this;
                r0.<init>()
                r0.f26452a = r1
                return
        }

        @Override // Wi.u.a
        public final void a() {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final void b(p087dj.f r1, p190ij.f r2) {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final void c(p087dj.f r2, java.lang.Object r3) {
                r1 = this;
                java.lang.String r2 = r2.e()
                java.lang.String r0 = "k"
                boolean r0 = r0.equals(r2)
                Xi.b r1 = r1.f26452a
                if (r0 == 0) goto L2a
                boolean r2 = r3 instanceof java.lang.Integer
                if (r2 == 0) goto L7e
                java.lang.Integer r3 = (java.lang.Integer) r3
                Xi.a$a$a r2 = Xi.a.EnumC0281a.Companion
                r2.getClass()
                java.util.Map r2 = Xi.a.EnumC0281a.a()
                java.lang.Object r2 = r2.get(r3)
                Xi.a$a r2 = (Xi.a.EnumC0281a) r2
                if (r2 != 0) goto L27
                Xi.a$a r2 = Xi.a.EnumC0281a.UNKNOWN
            L27:
                r1.f26449g = r2
                return
            L2a:
                java.lang.String r0 = "mv"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L3b
                boolean r2 = r3 instanceof int[]
                if (r2 == 0) goto L7e
                int[] r3 = (int[]) r3
                r1.f26443a = r3
                return
            L3b:
                java.lang.String r0 = "xs"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L52
                boolean r2 = r3 instanceof java.lang.String
                if (r2 == 0) goto L7e
                java.lang.String r3 = (java.lang.String) r3
                boolean r2 = r3.isEmpty()
                if (r2 != 0) goto L7e
                r1.f26444b = r3
                return
            L52:
                java.lang.String r0 = "xi"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L67
                boolean r2 = r3 instanceof java.lang.Integer
                if (r2 == 0) goto L7e
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r2 = r3.intValue()
                r1.f26445c = r2
                return
            L67:
                java.lang.String r0 = "pn"
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L7e
                boolean r2 = r3 instanceof java.lang.String
                if (r2 == 0) goto L7e
                java.lang.String r3 = (java.lang.String) r3
                boolean r2 = r3.isEmpty()
                if (r2 != 0) goto L7e
                r1.getClass()
            L7e:
                return
        }

        @Override // Wi.u.a
        public final void d(p087dj.f r1, p087dj.b r2, p087dj.f r3) {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final Wi.u.a e(p087dj.b r1, p087dj.f r2) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Wi.u.a
        public final Wi.u.b f(p087dj.f r2) {
                r1 = this;
                java.lang.String r2 = r2.e()
                java.lang.String r0 = "d1"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L12
                Xi.c r2 = new Xi.c
                r2.<init>(r1)
                return r2
            L12:
                java.lang.String r0 = "d2"
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L20
                Xi.d r2 = new Xi.d
                r2.<init>(r1)
                return r2
            L20:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Wi.u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Xi.b f26453a;

        public c(Xi.b r1) {
                r0 = this;
                r0.<init>()
                r0.f26453a = r1
                return
        }

        @Override // Wi.u.a
        public final void a() {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final void b(p087dj.f r1, p190ij.f r2) {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final void c(p087dj.f r1, java.lang.Object r2) {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final void d(p087dj.f r1, p087dj.b r2, p087dj.f r3) {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final Wi.u.a e(p087dj.b r1, p087dj.f r2) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Wi.u.a
        public final Wi.u.b f(p087dj.f r2) {
                r1 = this;
                java.lang.String r2 = r2.e()
                java.lang.String r0 = "b"
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L12
                Xi.e r2 = new Xi.e
                r2.<init>(r1)
                return r2
            L12:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Wi.u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Xi.b f26454a;

        public d(Xi.b r1) {
                r0 = this;
                r0.<init>()
                r0.f26454a = r1
                return
        }

        @Override // Wi.u.a
        public final void a() {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final void b(p087dj.f r1, p190ij.f r2) {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final void c(p087dj.f r2, java.lang.Object r3) {
                r1 = this;
                java.lang.String r2 = r2.e()
                java.lang.String r0 = "version"
                boolean r0 = r0.equals(r2)
                Xi.b r1 = r1.f26454a
                if (r0 == 0) goto L17
                boolean r2 = r3 instanceof int[]
                if (r2 == 0) goto L29
                int[] r3 = (int[]) r3
                r1.f26443a = r3
                return
            L17:
                java.lang.String r0 = "multifileClassName"
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L29
                boolean r2 = r3 instanceof java.lang.String
                if (r2 == 0) goto L26
                java.lang.String r3 = (java.lang.String) r3
                goto L27
            L26:
                r3 = 0
            L27:
                r1.f26444b = r3
            L29:
                return
        }

        @Override // Wi.u.a
        public final void d(p087dj.f r1, p087dj.b r2, p087dj.f r3) {
                r0 = this;
                return
        }

        @Override // Wi.u.a
        public final Wi.u.a e(p087dj.b r1, p087dj.f r2) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Wi.u.a
        public final Wi.u.b f(p087dj.f r2) {
                r1 = this;
                java.lang.String r2 = r2.e()
                java.lang.String r0 = "data"
                boolean r0 = r0.equals(r2)
                if (r0 != 0) goto L25
                java.lang.String r0 = "filePartClassNames"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L15
                goto L25
            L15:
                java.lang.String r0 = "strings"
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L23
                Xi.g r2 = new Xi.g
                r2.<init>(r1)
                return r2
            L23:
                r1 = 0
                return r1
            L25:
                Xi.f r2 = new Xi.f
                r2.<init>(r1)
                return r2
        }
    }

    static {
            java.lang.String r0 = "true"
            java.lang.String r1 = "kotlin.ignore.old.metadata"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch: java.security.AccessControlException -> Lf
            boolean r0 = r0.equals(r1)     // Catch: java.security.AccessControlException -> Lf
            Xi.b.f26441i = r0     // Catch: java.security.AccessControlException -> Lf
            goto L12
        Lf:
            r0 = 0
            Xi.b.f26441i = r0
        L12:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Xi.b.f26442j = r0
            dj.c r1 = new dj.c
            java.lang.String r2 = "kotlin.jvm.internal.KotlinClass"
            r1.<init>(r2)
            dj.b r1 = dj.b.a.b(r1)
            Xi.a$a r2 = Xi.a.EnumC0281a.CLASS
            r0.put(r1, r2)
            dj.c r1 = new dj.c
            java.lang.String r2 = "kotlin.jvm.internal.KotlinFileFacade"
            r1.<init>(r2)
            dj.b r1 = dj.b.a.b(r1)
            Xi.a$a r2 = Xi.a.EnumC0281a.FILE_FACADE
            r0.put(r1, r2)
            dj.c r1 = new dj.c
            java.lang.String r2 = "kotlin.jvm.internal.KotlinMultifileClass"
            r1.<init>(r2)
            dj.b r1 = dj.b.a.b(r1)
            Xi.a$a r2 = Xi.a.EnumC0281a.MULTIFILE_CLASS
            r0.put(r1, r2)
            dj.c r1 = new dj.c
            java.lang.String r2 = "kotlin.jvm.internal.KotlinMultifileClassPart"
            r1.<init>(r2)
            dj.b r1 = dj.b.a.b(r1)
            Xi.a$a r2 = Xi.a.EnumC0281a.MULTIFILE_CLASS_PART
            r0.put(r1, r2)
            dj.c r1 = new dj.c
            java.lang.String r2 = "kotlin.jvm.internal.KotlinSyntheticClass"
            r1.<init>(r2)
            dj.b r1 = dj.b.a.b(r1)
            Xi.a$a r2 = Xi.a.EnumC0281a.SYNTHETIC_CLASS
            r0.put(r1, r2)
            return
    }

    @Override // Wi.u.c
    public final void a() {
            r0 = this;
            return
    }

    @Override // Wi.u.c
    public final Wi.u.a b(p087dj.b r2, Ji.b r3) {
            r1 = this;
            dj.c r3 = r2.a()
            dj.c r0 = Ni.B.f13453a
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L12
            Xi.b$b r2 = new Xi.b$b
            r2.<init>(r1)
            return r2
        L12:
            dj.c r0 = Ni.B.f13466o
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L20
            Xi.b$c r2 = new Xi.b$c
            r2.<init>(r1)
            return r2
        L20:
            boolean r3 = Xi.b.f26441i
            if (r3 == 0) goto L25
            goto L3c
        L25:
            Xi.a$a r3 = r1.f26449g
            if (r3 == 0) goto L2a
            goto L3c
        L2a:
            java.util.HashMap r3 = Xi.b.f26442j
            java.lang.Object r2 = r3.get(r2)
            Xi.a$a r2 = (Xi.a.EnumC0281a) r2
            if (r2 == 0) goto L3c
            r1.f26449g = r2
            Xi.b$d r2 = new Xi.b$d
            r2.<init>(r1)
            return r2
        L3c:
            r1 = 0
            return r1
    }
}
