package Aj;

/* JADX INFO: renamed from: Aj.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0946d<T> extends Aj.AbstractC0945c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object[] f507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f508b;

    /* JADX INFO: renamed from: Aj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p042bi.AbstractC3138b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Aj.C0946d<T> f510d;

        public a(Aj.C0946d<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f510d = r1
                r1 = -1
                r0.f509c = r1
                return
        }

        @Override // p042bi.AbstractC3138b
        public final void a() {
                r4 = this;
            L0:
                int r0 = r4.f509c
                r1 = 1
                int r0 = r0 + r1
                r4.f509c = r0
                Aj.d<T> r2 = r4.f510d
                java.lang.Object[] r2 = r2.f507a
                int r3 = r2.length
                if (r0 >= r3) goto L11
                r3 = r2[r0]
                if (r3 == 0) goto L0
            L11:
                int r3 = r2.length
                if (r0 < r3) goto L18
                r0 = 2
                r4.f36235a = r0
                return
            L18:
                r0 = r2[r0]
                java.lang.String r2 = "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl"
                kotlin.jvm.internal.l.e(r0, r2)
                r4.f36236b = r0
                r4.f36235a = r1
                return
        }
    }

    @Override // Aj.AbstractC0945c
    public final int d() {
            r0 = this;
            int r0 = r0.f508b
            return r0
    }

    @Override // Aj.AbstractC0945c
    public final void e(int r3, p426uj.U r4) {
            r2 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object[] r0 = r2.f507a
            int r1 = r0.length
            if (r1 <= r3) goto Lb
            goto L1d
        Lb:
            int r0 = r0.length
        Lc:
            int r0 = r0 * 2
            if (r0 <= r3) goto Lc
            java.lang.Object[] r1 = r2.f507a
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.f507a = r0
        L1d:
            java.lang.Object[] r0 = r2.f507a
            r1 = r0[r3]
            if (r1 != 0) goto L29
            int r1 = r2.f508b
            int r1 = r1 + 1
            r2.f508b = r1
        L29:
            r0[r3] = r4
            return
    }

    @Override // Aj.AbstractC0945c
    public final T get(int r1) {
            r0 = this;
            java.lang.Object[] r0 = r0.f507a
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            return r0
    }

    @Override // Aj.AbstractC0945c, java.lang.Iterable
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            Aj.d$a r0 = new Aj.d$a
            r0.<init>(r1)
            return r0
    }
}
