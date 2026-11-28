package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Gj.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.regex.Matcher f5555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.CharSequence f5556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gj.k.b f5557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Gj.k.a f5558d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p042bi.AbstractC3139c<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Gj.k f5559a;

        public a(Gj.k r1) {
                r0 = this;
                r0.<init>()
                r0.f5559a = r1
                return
        }

        @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.lang.String
                if (r0 != 0) goto L6
                r1 = 0
                return r1
            L6:
                java.lang.String r2 = (java.lang.String) r2
                boolean r1 = super.contains(r2)
                return r1
        }

        @Override // p042bi.AbstractC3137a
        public final int d() {
                r0 = this;
                Gj.k r0 = r0.f5559a
                java.util.regex.Matcher r0 = r0.f5555a
                int r0 = r0.groupCount()
                int r0 = r0 + 1
                return r0
        }

        @Override // java.util.List
        public final java.lang.Object get(int r1) {
                r0 = this;
                Gj.k r0 = r0.f5559a
                java.util.regex.Matcher r0 = r0.f5555a
                java.lang.String r0 = r0.group(r1)
                if (r0 != 0) goto Lc
                java.lang.String r0 = ""
            Lc:
                return r0
        }

        @Override // p042bi.AbstractC3139c, java.util.List
        public final /* bridge */ int indexOf(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.lang.String
                if (r0 != 0) goto L6
                r1 = -1
                return r1
            L6:
                java.lang.String r2 = (java.lang.String) r2
                int r1 = super.indexOf(r2)
                return r1
        }

        @Override // p042bi.AbstractC3139c, java.util.List
        public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof java.lang.String
                if (r0 != 0) goto L6
                r1 = -1
                return r1
            L6:
                java.lang.String r2 = (java.lang.String) r2
                int r1 = super.lastIndexOf(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p042bi.AbstractC3137a<Gj.h> implements Gj.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Gj.k f5560a;

        public b(Gj.k r1) {
                r0 = this;
                r0.<init>()
                r0.f5560a = r1
                return
        }

        @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(java.lang.Object r2) {
                r1 = this;
                if (r2 != 0) goto L4
                r0 = 1
                goto L6
            L4:
                boolean r0 = r2 instanceof Gj.h
            L6:
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                Gj.h r2 = (Gj.h) r2
                boolean r1 = super.contains(r2)
                return r1
        }

        @Override // p042bi.AbstractC3137a
        public final int d() {
                r0 = this;
                Gj.k r0 = r0.f5560a
                java.util.regex.Matcher r0 = r0.f5555a
                int r0 = r0.groupCount()
                int r0 = r0 + 1
                return r0
        }

        public final Gj.h e(int r3) {
                r2 = this;
                Gj.k r2 = r2.f5560a
                java.util.regex.Matcher r0 = r2.f5555a
                int r1 = r0.start(r3)
                int r0 = r0.end(r3)
                ui.f r0 = p425ui.j.n(r1, r0)
                int r1 = r0.f76976a
                if (r1 < 0) goto L25
                Gj.h r1 = new Gj.h
                java.util.regex.Matcher r2 = r2.f5555a
                java.lang.String r2 = r2.group(r3)
                java.lang.String r3 = "group(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                r1.<init>(r2, r0)
                return r1
            L25:
                r2 = 0
                return r2
        }

        @Override // p042bi.AbstractC3137a, java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<Gj.h> iterator() {
                r3 = this;
                ui.f r0 = p042bi.o.r(r3)
                bi.u r0 = p042bi.v.Q(r0)
                Gj.l r1 = new Gj.l
                r2 = 0
                r1.<init>(r3, r2)
                Fj.x r3 = Fj.t.H(r0, r1)
                Fj.x$a r0 = new Fj.x$a
                r0.<init>(r3)
                return r0
        }

        @Override // Gj.i
        public final Gj.h v(java.lang.String r5) {
                r4 = this;
                ki.a r0 = p189ii.b.f59901a
                Gj.k r4 = r4.f5560a
                java.util.regex.Matcher r4 = r4.f5555a
                r0.getClass()
                ui.f r0 = new ui.f
                int r1 = r4.start(r5)
                int r2 = r4.end(r5)
                r3 = 1
                int r2 = r2 - r3
                r0.<init>(r1, r2, r3)
                if (r1 < 0) goto L29
                Gj.h r1 = new Gj.h
                java.lang.String r4 = r4.group(r5)
                java.lang.String r5 = "group(...)"
                kotlin.jvm.internal.l.f(r4, r5)
                r1.<init>(r4, r0)
                return r1
            L29:
                r4 = 0
                return r4
        }
    }

    public k(java.util.regex.Matcher r2, java.lang.CharSequence r3) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f5555a = r2
            r1.f5556b = r3
            Gj.k$b r2 = new Gj.k$b
            r2.<init>(r1)
            r1.f5557c = r2
            return
    }

    @Override // Gj.j
    public final p425ui.f a() {
            r1 = this;
            java.util.regex.Matcher r1 = r1.f5555a
            int r0 = r1.start()
            int r1 = r1.end()
            ui.f r1 = p425ui.j.n(r0, r1)
            return r1
    }

    public final java.util.List<java.lang.String> b() {
            r1 = this;
            Gj.k$a r0 = r1.f5558d
            if (r0 != 0) goto Lb
            Gj.k$a r0 = new Gj.k$a
            r0.<init>(r1)
            r1.f5558d = r0
        Lb:
            Gj.k$a r1 = r1.f5558d
            kotlin.jvm.internal.l.d(r1)
            return r1
    }

    @Override // Gj.j
    public final java.lang.String getValue() {
            r1 = this;
            java.util.regex.Matcher r1 = r1.f5555a
            java.lang.String r1 = r1.group()
            java.lang.String r0 = "group(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // Gj.j
    public final Gj.k next() {
            r4 = this;
            java.util.regex.Matcher r0 = r4.f5555a
            int r1 = r0.end()
            int r2 = r0.end()
            int r3 = r0.start()
            if (r2 != r3) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            int r1 = r1 + r2
            java.lang.CharSequence r4 = r4.f5556b
            int r2 = r4.length()
            if (r1 > r2) goto L2e
            java.util.regex.Pattern r0 = r0.pattern()
            java.util.regex.Matcher r0 = r0.matcher(r4)
            java.lang.String r2 = "matcher(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            Gj.k r4 = Gj.p.d(r0, r1, r4)
            return r4
        L2e:
            r4 = 0
            return r4
    }
}
