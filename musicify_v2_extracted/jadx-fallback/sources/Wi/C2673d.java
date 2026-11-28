package Wi;

/* JADX INFO: renamed from: Wi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2673d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Wi.e<java.lang.Object, java.lang.Object> f25085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap<Wi.x, java.util.List<java.lang.Object>> f25086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Wi.u f25087c;

    /* JADX INFO: renamed from: Wi.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Wi.C2673d.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Wi.C2673d f25088d;

        public a(Wi.C2673d r1, Wi.x r2) {
                r0 = this;
                r0.f25088d = r1
                r0.<init>(r1, r2)
                return
        }

        public final Wi.k c(int r4, p087dj.b r5, Ji.b r6) {
                r3 = this;
                Wi.x r0 = r3.f25089a
                Wi.x r1 = new Wi.x
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r0 = r0.f25152a
                r2.append(r0)
                r0 = 64
                r2.append(r0)
                r2.append(r4)
                java.lang.String r4 = r2.toString()
                r1.<init>(r4)
                Wi.d r3 = r3.f25088d
                java.util.HashMap<Wi.x, java.util.List<java.lang.Object>> r4 = r3.f25086b
                java.lang.Object r4 = r4.get(r1)
                java.util.List r4 = (java.util.List) r4
                if (r4 != 0) goto L33
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.HashMap<Wi.x, java.util.List<java.lang.Object>> r0 = r3.f25086b
                r0.put(r1, r4)
            L33:
                Wi.e<java.lang.Object, java.lang.Object> r3 = r3.f25085a
                Wi.k r3 = r3.q(r5, r6, r4)
                return r3
        }
    }

    /* JADX INFO: renamed from: Wi.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Wi.u.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Wi.x f25089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList<java.lang.Object> f25090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Wi.C2673d f25091c;

        public b(Wi.C2673d r1, Wi.x r2) {
                r0 = this;
                r0.<init>()
                r0.f25091c = r1
                r0.f25089a = r2
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f25090b = r1
                return
        }

        @Override // Wi.u.c
        public final void a() {
                r2 = this;
                java.util.ArrayList<java.lang.Object> r0 = r2.f25090b
                boolean r1 = r0.isEmpty()
                if (r1 != 0) goto L11
                Wi.d r1 = r2.f25091c
                java.util.HashMap<Wi.x, java.util.List<java.lang.Object>> r1 = r1.f25086b
                Wi.x r2 = r2.f25089a
                r1.put(r2, r0)
            L11:
                return
        }

        @Override // Wi.u.c
        public final Wi.u.a b(p087dj.b r2, Ji.b r3) {
                r1 = this;
                Wi.d r0 = r1.f25091c
                Wi.e<java.lang.Object, java.lang.Object> r0 = r0.f25085a
                java.util.ArrayList<java.lang.Object> r1 = r1.f25090b
                Wi.k r1 = r0.q(r2, r3, r1)
                return r1
        }
    }

    public C2673d(Wi.e r1, java.util.HashMap r2, Wi.u r3, java.util.HashMap r4) {
            r0 = this;
            r0.<init>()
            r0.f25085a = r1
            r0.f25086b = r2
            r0.f25087c = r3
            return
    }

    public final Wi.C2673d.a a(p087dj.f r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            Wi.d$a r0 = new Wi.d$a
            java.lang.String r3 = r3.e()
            java.lang.String r1 = "asString(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            Wi.x r1 = new Wi.x
            java.lang.String r3 = r3.concat(r4)
            r1.<init>(r3)
            r0.<init>(r2, r1)
            return r0
    }
}
