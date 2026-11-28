package li;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Fj.i<java.io.File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f64527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final li.c f64528b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends li.b.c {
    }

    /* JADX INFO: renamed from: li.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0762b extends p042bi.AbstractC3138b<java.io.File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayDeque<li.b.c> f64529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ li.b f64530d;

        /* JADX INFO: renamed from: li.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a extends li.b.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f64531b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public java.io.File[] f64532c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f64533d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f64534e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ li.b.C0762b f64535f;

            public a(li.b.C0762b r2, java.io.File r3) {
                    r1 = this;
                    java.lang.String r0 = "rootDir"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r1.f64535f = r2
                    r1.<init>(r3)
                    return
            }

            @Override // li.b.c
            public final java.io.File a() {
                    r6 = this;
                    boolean r0 = r6.f64534e
                    java.io.File r1 = r6.f64542a
                    r2 = 1
                    li.b$b r3 = r6.f64535f
                    if (r0 != 0) goto L21
                    java.io.File[] r0 = r6.f64532c
                    if (r0 != 0) goto L21
                    li.b r0 = r3.f64530d
                    r0.getClass()
                    java.io.File[] r0 = r1.listFiles()
                    r6.f64532c = r0
                    if (r0 != 0) goto L21
                    li.b r0 = r3.f64530d
                    r0.getClass()
                    r6.f64534e = r2
                L21:
                    java.io.File[] r0 = r6.f64532c
                    if (r0 == 0) goto L36
                    int r4 = r6.f64533d
                    int r5 = r0.length
                    if (r4 >= r5) goto L36
                    kotlin.jvm.internal.l.d(r0)
                    int r1 = r6.f64533d
                    int r2 = r1 + 1
                    r6.f64533d = r2
                    r6 = r0[r1]
                    return r6
                L36:
                    boolean r0 = r6.f64531b
                    if (r0 != 0) goto L3d
                    r6.f64531b = r2
                    return r1
                L3d:
                    li.b r6 = r3.f64530d
                    r6.getClass()
                    r6 = 0
                    return r6
            }
        }

        /* JADX INFO: renamed from: li.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0763b extends li.b.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f64536b;

            @Override // li.b.c
            public final java.io.File a() {
                    r1 = this;
                    boolean r0 = r1.f64536b
                    if (r0 == 0) goto L6
                    r1 = 0
                    return r1
                L6:
                    r0 = 1
                    r1.f64536b = r0
                    java.io.File r1 = r1.f64542a
                    return r1
            }
        }

        /* JADX INFO: renamed from: li.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public final class c extends li.b.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f64537b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public java.io.File[] f64538c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f64539d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ li.b.C0762b f64540e;

            public c(li.b.C0762b r2, java.io.File r3) {
                    r1 = this;
                    java.lang.String r0 = "rootDir"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r1.f64540e = r2
                    r1.<init>(r3)
                    return
            }

            @Override // li.b.c
            public final java.io.File a() {
                    r6 = this;
                    boolean r0 = r6.f64537b
                    java.io.File r1 = r6.f64542a
                    li.b$b r2 = r6.f64540e
                    if (r0 != 0) goto L11
                    li.b r0 = r2.f64530d
                    r0.getClass()
                    r0 = 1
                    r6.f64537b = r0
                    return r1
                L11:
                    java.io.File[] r0 = r6.f64538c
                    r3 = 0
                    if (r0 == 0) goto L22
                    int r4 = r6.f64539d
                    int r5 = r0.length
                    if (r4 >= r5) goto L1c
                    goto L22
                L1c:
                    li.b r6 = r2.f64530d
                    r6.getClass()
                    return r3
                L22:
                    if (r0 != 0) goto L3e
                    java.io.File[] r0 = r1.listFiles()
                    r6.f64538c = r0
                    if (r0 != 0) goto L31
                    li.b r0 = r2.f64530d
                    r0.getClass()
                L31:
                    java.io.File[] r0 = r6.f64538c
                    if (r0 == 0) goto L38
                    int r0 = r0.length
                    if (r0 != 0) goto L3e
                L38:
                    li.b r6 = r2.f64530d
                    r6.getClass()
                    return r3
                L3e:
                    java.io.File[] r0 = r6.f64538c
                    kotlin.jvm.internal.l.d(r0)
                    int r1 = r6.f64539d
                    int r2 = r1 + 1
                    r6.f64539d = r2
                    r6 = r0[r1]
                    return r6
            }
        }

        /* JADX INFO: renamed from: li.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f64541a = null;

            static {
                    li.c[] r0 = li.c.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    li.c r1 = li.c.TOP_DOWN     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    li.c r1 = li.c.BOTTOM_UP     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    li.b.C0762b.d.f64541a = r0
                    return
            }
        }

        public C0762b(li.b r3) {
                r2 = this;
                r2.<init>()
                r2.f64530d = r3
                java.util.ArrayDeque r0 = new java.util.ArrayDeque
                r0.<init>()
                r2.f64529c = r0
                java.io.File r1 = r3.f64527a
                boolean r1 = r1.isDirectory()
                if (r1 == 0) goto L1e
                java.io.File r3 = r3.f64527a
                li.b$a r2 = r2.b(r3)
                r0.push(r2)
                return
            L1e:
                java.io.File r1 = r3.f64527a
                boolean r1 = r1.isFile()
                if (r1 == 0) goto L36
                li.b$b$b r2 = new li.b$b$b
                java.io.File r3 = r3.f64527a
                java.lang.String r1 = "rootFile"
                kotlin.jvm.internal.l.g(r3, r1)
                r2.<init>(r3)
                r0.push(r2)
                return
            L36:
                r3 = 2
                r2.f36235a = r3
                return
        }

        @Override // p042bi.AbstractC3138b
        public final void a() {
                r4 = this;
            L0:
                java.util.ArrayDeque<li.b$c> r0 = r4.f64529c
                java.lang.Object r1 = r0.peek()
                li.b$c r1 = (li.b.c) r1
                if (r1 != 0) goto Lc
                r0 = 0
                goto L3c
            Lc:
                java.io.File r2 = r1.a()
                if (r2 != 0) goto L16
                r0.pop()
                goto L0
            L16:
                java.io.File r1 = r1.f64542a
                boolean r1 = r2.equals(r1)
                if (r1 != 0) goto L3b
                boolean r1 = r2.isDirectory()
                if (r1 == 0) goto L3b
                int r1 = r0.size()
                li.b r3 = r4.f64530d
                r3.getClass()
                r3 = 2147483647(0x7fffffff, float:NaN)
                if (r1 < r3) goto L33
                goto L3b
            L33:
                li.b$a r1 = r4.b(r2)
                r0.push(r1)
                goto L0
            L3b:
                r0 = r2
            L3c:
                if (r0 == 0) goto L44
                r4.f36236b = r0
                r0 = 1
                r4.f36235a = r0
                return
            L44:
                r0 = 2
                r4.f36235a = r0
                return
        }

        public final li.b.a b(java.io.File r3) {
                r2 = this;
                li.b r0 = r2.f64530d
                li.c r0 = r0.f64528b
                int[] r1 = li.b.C0762b.d.f64541a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 1
                if (r0 == r1) goto L1e
                r1 = 2
                if (r0 != r1) goto L18
                li.b$b$a r0 = new li.b$b$a
                r0.<init>(r2, r3)
                return r0
            L18:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
            L1e:
                li.b$b$c r0 = new li.b$b$c
                r0.<init>(r2, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.File f64542a;

        public c(java.io.File r2) {
                r1 = this;
                java.lang.String r0 = "root"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f64542a = r2
                return
        }

        public abstract java.io.File a();
    }

    public b(java.io.File r2, li.c r3) {
            r1 = this;
            java.lang.String r0 = "start"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f64527a = r2
            r1.f64528b = r3
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<java.io.File> iterator() {
            r1 = this;
            li.b$b r0 = new li.b$b
            r0.<init>(r1)
            return r0
    }
}
