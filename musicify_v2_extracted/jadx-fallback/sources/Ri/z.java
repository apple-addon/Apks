package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends Hi.P {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f18447H = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ui.t f18448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qi.i f18449h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p065cj.e f18450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.i f18451k;
    public final Ri.C2026e l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p408tj.i<java.util.List<p087dj.c>> f18452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Fi.g f18453y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18454a = null;

        static {
                Xi.a$a[] r0 = Xi.a.EnumC0281a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Xi.a$a r1 = Xi.a.EnumC0281a.MULTIFILE_CLASS_PART     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Xi.a$a r1 = Xi.a.EnumC0281a.FILE_FACADE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ri.z.a.f18454a = r0
                return
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Ri.z> r1 = Ri.z.class
            java.lang.String r2 = "binaryClasses"
            java.lang.String r3 = "getBinaryClasses$descriptors_jvm()Ljava/util/Map;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "partToFacade"
            java.lang.String r5 = "getPartToFacade()Ljava/util/HashMap;"
            vi.n r1 = H4.a.c(r1, r3, r5, r4, r2)
            r2 = 2
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r1
            Ri.z.f18447H = r2
            return
    }

    public z(Qi.i r5, Ui.t r6) {
            r4 = this;
            java.lang.String r0 = "outerContext"
            kotlin.jvm.internal.l.g(r5, r0)
            Qi.c r0 = r5.f15907a
            dj.c r1 = r6.c()
            Hi.N r2 = r0.f15887o
            r4.<init>(r2, r1)
            r4.f18448g = r6
            r1 = 6
            r2 = 0
            Qi.i r5 = D1.c.e(r5, r4, r2, r1)
            r4.f18449h = r5
            Wi.m r0 = r0.f15877d
            qj.l r0 = r0.c()
            qj.m r0 = r0.f74443c
            cj.e r0 = Bf.d.d(r0)
            r4.f18450j = r0
            Qi.c r0 = r5.f15907a
            tj.c r1 = r0.f15874a
            Ri.w r2 = new Ri.w
            r3 = 0
            r2.<init>(r4, r3)
            r1.getClass()
            tj.c$h r3 = new tj.c$h
            r3.<init>(r1, r2)
            r4.f18451k = r3
            Ri.e r2 = new Ri.e
            r2.<init>(r5, r6, r4)
            r4.l = r2
            Ri.x r2 = new Ri.x
            r3 = 0
            r2.<init>(r4, r3)
            r1.getClass()
            tj.d r3 = new tj.d
            r3.<init>(r1, r2)
            r4.f18452x = r3
            Ni.w r0 = r0.f15894v
            boolean r0 = r0.f13548c
            if (r0 == 0) goto L5c
            Fi.g$a$a r5 = Fi.g.a.f4448a
            goto L60
        L5c:
            Qi.f r5 = D1.v.i(r5, r6)
        L60:
            r4.f18453y = r5
            Ri.y r5 = new Ri.y
            r6 = 0
            r5.<init>(r4, r6)
            r1.c(r5)
            return
    }

    @Override // Ck.b0, Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            Fi.g r0 = r0.f18453y
            return r0
    }

    @Override // Hi.P, Hi.AbstractC1220t, Ei.InterfaceC1081n
    public final Ei.b0 h() {
            r1 = this;
            Wi.v r0 = new Wi.v
            r0.<init>(r1)
            return r0
    }

    @Override // Ei.I
    public final p288nj.l l() {
            r0 = this;
            Ri.e r0 = r0.l
            return r0
    }

    @Override // Hi.P, Hi.AbstractC1219s
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Lazy Java package fragment: "
            r0.<init>(r1)
            dj.c r1 = r2.f6418e
            r0.append(r1)
            java.lang.String r1 = " of module "
            r0.append(r1)
            Qi.i r2 = r2.f18449h
            Qi.c r2 = r2.f15907a
            Hi.N r2 = r2.f15887o
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
