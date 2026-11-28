package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ni.w f13545d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ni.z f13546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ni.w.a f13547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13548c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.l<p087dj.c, Ni.F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ni.w.a f13549a = null;

        static {
                Ni.w$a r0 = new Ni.w$a
                java.lang.String r4 = "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;"
                r5 = 1
                r1 = 1
                java.lang.Class<Ni.u> r2 = Ni.u.class
                java.lang.String r3 = "getDefaultReportLevelForAnnotation"
                r0.<init>(r1, r2, r3, r4, r5)
                Ni.w.a.f13549a = r0
                return
        }

        @Override // p308oi.l
        public final Ni.F invoke(p087dj.c r5) {
                r4 = this;
                dj.c r5 = (p087dj.c) r5
                java.lang.String r4 = "p0"
                kotlin.jvm.internal.l.g(r5, r4)
                dj.c r4 = Ni.u.f13537a
                Ni.D$a r4 = Ni.D.f13485a
                r4.getClass()
                Ni.E r4 = Ni.D.a.f13487b
                ai.j r0 = new ai.j
                r1 = 20
                r2 = 1
                r3 = 7
                r0.<init>(r2, r3, r1)
                java.lang.String r1 = "configuredReportLevels"
                kotlin.jvm.internal.l.g(r4, r1)
                java.lang.Object r4 = r4.f13489c
                tj.c$j r4 = (tj.c.j) r4
                java.lang.Object r4 = r4.invoke(r5)
                Ni.F r4 = (Ni.F) r4
                if (r4 == 0) goto L2b
                return r4
            L2b:
                Ni.E r4 = Ni.u.f13539c
                r4.getClass()
                java.lang.Object r4 = r4.f13489c
                tj.c$j r4 = (tj.c.j) r4
                java.lang.Object r4 = r4.invoke(r5)
                Ni.v r4 = (Ni.v) r4
                if (r4 != 0) goto L3f
                Ni.F r4 = Ni.F.IGNORE
                return r4
            L3f:
                ai.j r5 = r4.f13543b
                if (r5 == 0) goto L4d
                int r5 = r5.f29109d
                int r0 = r0.f29109d
                int r5 = r5 - r0
                if (r5 > 0) goto L4d
                Ni.F r4 = r4.f13544c
                return r4
            L4d:
                Ni.F r4 = r4.f13542a
                return r4
        }
    }

    static {
            Ni.w r0 = new Ni.w
            dj.c r1 = Ni.u.f13537a
            ai.j r1 = p020ai.j.f29105e
            java.lang.String r2 = "configuredKotlinVersion"
            kotlin.jvm.internal.l.g(r1, r2)
            Ni.v r2 = Ni.u.f13540d
            ai.j r3 = r2.f13543b
            if (r3 == 0) goto L1b
            int r3 = r3.f29109d
            int r1 = r1.f29109d
            int r3 = r3 - r1
            if (r3 > 0) goto L1b
            Ni.F r1 = r2.f13544c
            goto L1d
        L1b:
            Ni.F r1 = r2.f13542a
        L1d:
            java.lang.String r2 = "globalReportLevel"
            kotlin.jvm.internal.l.g(r1, r2)
            Ni.F r2 = Ni.F.WARN
            if (r1 != r2) goto L28
            r2 = 0
            goto L29
        L28:
            r2 = r1
        L29:
            Ni.z r3 = new Ni.z
            r3.<init>(r1, r2)
            Ni.w$a r1 = Ni.w.a.f13549a
            r0.<init>(r3, r1)
            Ni.w.f13545d = r0
            return
    }

    public w(Ni.z r2, Ni.w.a r3) {
            r1 = this;
            java.lang.String r0 = "getReportLevelForAnnotation"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f13546a = r2
            r1.f13547b = r3
            boolean r2 = r2.f13556d
            if (r2 != 0) goto L1d
            dj.c r2 = Ni.u.f13537a
            java.lang.Object r2 = r3.invoke(r2)
            Ni.F r3 = Ni.F.IGNORE
            if (r2 != r3) goto L1b
            goto L1d
        L1b:
            r2 = 0
            goto L1e
        L1d:
            r2 = 1
        L1e:
            r1.f13548c = r2
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JavaTypeEnhancementState(jsr305="
            r0.<init>(r1)
            Ni.z r1 = r2.f13546a
            r0.append(r1)
            java.lang.String r1 = ", getReportLevelForAnnotation="
            r0.append(r1)
            Ni.w$a r2 = r2.f13547b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
