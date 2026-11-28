package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p021aj.c f74392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p021aj.g f74393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.b0 f74394c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p348qj.H {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Yi.b f74395d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final qj.H.a f74396e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p087dj.b f74397f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Yi.b.c f74398g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f74399h;

        public a(Yi.b r2, p021aj.c r3, p021aj.g r4, Ei.b0 r5, qj.H.a r6) {
                r1 = this;
                java.lang.String r0 = "classProto"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "nameResolver"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>(r3, r4, r5)
                r1.f74395d = r2
                r1.f74396e = r6
                int r4 = r2.f27056e
                dj.b r3 = p348qj.F.a(r3, r4)
                r1.f74397f = r3
                aj.b$b r3 = p021aj.b.f29155f
                int r4 = r2.f27054d
                java.lang.Object r3 = r3.c(r4)
                Yi.b$c r3 = (Yi.b.c) r3
                if (r3 != 0) goto L27
                Yi.b$c r3 = Yi.b.c.CLASS
            L27:
                r1.f74398g = r3
                aj.b$a r3 = p021aj.b.f29156g
                int r2 = r2.f27054d
                java.lang.Boolean r2 = r3.c(r2)
                boolean r2 = r2.booleanValue()
                r1.f74399h = r2
                aj.b$a r1 = p021aj.b.f29157h
                r1.getClass()
                return
        }

        @Override // p348qj.H
        public final p087dj.c a() {
                r0 = this;
                dj.b r0 = r0.f74397f
                dj.c r0 = r0.a()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p348qj.H {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p087dj.c f74400d;

        public b(p087dj.c r2, p021aj.c r3, p021aj.g r4, Wi.p r5) {
                r1 = this;
                java.lang.String r0 = "fqName"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "nameResolver"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>(r3, r4, r5)
                r1.f74400d = r2
                return
        }

        @Override // p348qj.H
        public final p087dj.c a() {
                r0 = this;
                dj.c r0 = r0.f74400d
                return r0
        }
    }

    public H(p021aj.c r1, p021aj.g r2, Ei.b0 r3) {
            r0 = this;
            r0.<init>()
            r0.f74392a = r1
            r0.f74393b = r2
            r0.f74394c = r3
            return
    }

    public abstract p087dj.c a();

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            dj.c r2 = r2.a()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
