package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3245w<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f37591j = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f37592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.airbnb.epoxy.r f37594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.airbnb.epoxy.r f37595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.airbnb.epoxy.AbstractC3245w.b f37599h;

    /* JADX INFO: renamed from: com.airbnb.epoxy.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.airbnb.epoxy.r.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.AbstractC3245w f37600a;

        public a(com.airbnb.epoxy.AbstractC3245w r1) {
                r0 = this;
                r0.<init>()
                r0.f37600a = r1
                return
        }

        @Override // com.airbnb.epoxy.r.f
        public final void a() {
                r1 = this;
                com.airbnb.epoxy.w r1 = r1.f37600a
                int r0 = r1.hashCode()
                r1.f37597f = r0
                r0 = 0
                r1.f37596e = r0
                return
        }

        @Override // com.airbnb.epoxy.r.f
        public final void b() {
                r1 = this;
                com.airbnb.epoxy.w r1 = r1.f37600a
                r0 = 1
                r1.f37596e = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        int b(int r1, int r2, int r3);
    }

    public AbstractC3245w() {
            r4 = this;
            long r0 = com.airbnb.epoxy.AbstractC3245w.f37591j
            r2 = 1
            long r2 = r0 - r2
            com.airbnb.epoxy.AbstractC3245w.f37591j = r2
            r4.<init>()
            r4.o(r0)
            r0 = 1
            r4.f37598g = r0
            return
    }

    public void A(T r1) {
            r0 = this;
            return
    }

    public final void B(int r3, java.lang.String r4) {
            r2 = this;
            com.airbnb.epoxy.r r0 = r2.f37594c
            if (r0 == 0) goto L17
            boolean r0 = r2.f37596e
            if (r0 != 0) goto L17
            int r0 = r2.f37597f
            int r1 = r2.hashCode()
            if (r0 != r1) goto L11
            goto L17
        L11:
            com.airbnb.epoxy.T r0 = new com.airbnb.epoxy.T
            r0.<init>(r2, r4, r3)
            throw r0
        L17:
            return
    }

    public void d(com.airbnb.epoxy.r r1) {
            r0 = this;
            r1.addInternal(r0)
            return
    }

    public final void e(com.airbnb.epoxy.r r4) {
            r3 = this;
            if (r4 == 0) goto L35
            boolean r0 = r4.isModelAddedMultipleTimes(r3)
            if (r0 != 0) goto L1d
            com.airbnb.epoxy.r r0 = r3.f37594c
            if (r0 != 0) goto L1c
            r3.f37594c = r4
            int r0 = r3.hashCode()
            r3.f37597f = r0
            com.airbnb.epoxy.w$a r0 = new com.airbnb.epoxy.w$a
            r0.<init>(r3)
            r4.addAfterInterceptorCallback(r0)
        L1c:
            return
        L1d:
            com.airbnb.epoxy.S r0 = new com.airbnb.epoxy.S
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This model was already added to the controller at position "
            r1.<init>(r2)
            int r3 = r4.getFirstIndexOfModelInBuildingList(r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L35:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Controller cannot be null"
            r3.<init>(r4)
            throw r3
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.airbnb.epoxy.AbstractC3245w
            if (r1 != 0) goto L9
            goto L1e
        L9:
            com.airbnb.epoxy.w r6 = (com.airbnb.epoxy.AbstractC3245w) r6
            long r1 = r5.f37592a
            long r3 = r6.f37592a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L14
            goto L1e
        L14:
            int r5 = r5.n()
            int r6 = r6.n()
            if (r5 == r6) goto L20
        L1e:
            r5 = 0
            return r5
        L20:
            return r0
    }

    /* JADX WARN: Incorrect types in method signature: (TT;Lcom/airbnb/epoxy/w<*>;)V */
    public void f(com.airbnb.epoxy.AbstractC3243u r1, com.airbnb.epoxy.AbstractC3245w r2) {
            r0 = this;
            r0.i(r1)
            return
    }

    /* JADX WARN: Incorrect types in method signature: (TT;Ljava/util/List<Ljava/lang/Object;>;)V */
    public void g(com.airbnb.epoxy.AbstractC3243u r1, java.util.List r2) {
            r0 = this;
            r0.i(r1)
            return
    }

    public void h(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            r0.i(r2)
            return
    }

    public int hashCode() {
            r4 = this;
            long r0 = r4.f37592a
            r2 = 32
            long r2 = r0 >>> r2
            long r0 = r0 ^ r2
            int r0 = (int) r0
            int r0 = r0 * 31
            int r4 = r4.n()
            int r4 = r4 + r0
            int r4 = r4 * 31
            int r4 = r4 + 1
            return r4
    }

    public void i(T r1) {
            r0 = this;
            return
    }

    public void j(java.util.List r1, java.lang.Object r2) {
            r0 = this;
            r0.i(r2)
            return
    }

    public android.view.View k(android.view.ViewGroup r3) {
            r2 = this;
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r2.f37593b
            if (r1 != 0) goto L10
            int r1 = r2.l()
        L10:
            r2 = 0
            android.view.View r2 = r0.inflate(r1, r3, r2)
            return r2
    }

    public abstract int l();

    public int m(int r1, int r2, int r3) {
            r0 = this;
            r0 = 1
            return r0
    }

    public int n() {
            r1 = this;
            int r0 = r1.f37593b
            if (r0 != 0) goto L9
            int r1 = r1.l()
            return r1
        L9:
            return r0
    }

    public com.airbnb.epoxy.AbstractC3245w<T> o(long r3) {
            r2 = this;
            com.airbnb.epoxy.r r0 = r2.f37594c
            if (r0 == 0) goto L13
            long r0 = r2.f37592a
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L13
        Lb:
            com.airbnb.epoxy.S r2 = new com.airbnb.epoxy.S
            java.lang.String r3 = "Cannot change a model's id after it has been added to the adapter."
            r2.<init>(r3)
            throw r2
        L13:
            r0 = 0
            r2.f37598g = r0
            r2.f37592a = r3
            return r2
    }

    public final void p(java.lang.CharSequence r3) {
            r2 = this;
            long r0 = Fd.d.k(r3)
            r2.o(r0)
            return
    }

    public final void q(java.lang.CharSequence r7, java.lang.CharSequence... r8) {
            r6 = this;
            long r0 = Fd.d.k(r7)
            if (r8 == 0) goto L17
            int r7 = r8.length
            r2 = 0
        L8:
            if (r2 >= r7) goto L17
            r3 = r8[r2]
            r4 = 31
            long r0 = r0 * r4
            long r3 = Fd.d.k(r3)
            long r0 = r0 + r3
            int r2 = r2 + 1
            goto L8
        L17:
            r6.o(r0)
            return
    }

    public final void r(java.lang.Number... r11) {
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L2a
            int r2 = r11.length
            r3 = 0
            r4 = r0
        L7:
            if (r3 >= r2) goto L29
            r6 = r11[r3]
            r7 = 31
            long r4 = r4 * r7
            if (r6 != 0) goto L12
            r6 = r0
            goto L17
        L12:
            int r6 = r6.hashCode()
            long r6 = (long) r6
        L17:
            r8 = 21
            long r8 = r6 << r8
            long r6 = r6 ^ r8
            r8 = 35
            long r8 = r6 >>> r8
            long r6 = r6 ^ r8
            r8 = 4
            long r8 = r6 << r8
            long r6 = r6 ^ r8
            long r4 = r4 + r6
            int r3 = r3 + 1
            goto L7
        L29:
            r0 = r4
        L2a:
            r10.o(r0)
            return
    }

    public void s(java.lang.Object r1) {
            r0 = this;
            return
    }

    public final void t() {
            r3 = this;
            com.airbnb.epoxy.r r0 = r3.f37594c
            if (r0 == 0) goto L25
            boolean r0 = r3.f37596e
            if (r0 != 0) goto L25
            com.airbnb.epoxy.T r0 = new com.airbnb.epoxy.T
            com.airbnb.epoxy.r r1 = r3.f37594c
            boolean r2 = r1.isBuildingModels()
            if (r2 == 0) goto L17
            int r1 = r1.getFirstIndexOfModelInBuildingList(r3)
            goto L1f
        L17:
            com.airbnb.epoxy.s r1 = r1.getAdapter()
            int r1 = r1.I(r3)
        L1f:
            java.lang.String r2 = ""
            r0.<init>(r3, r2, r1)
            throw r0
        L25:
            com.airbnb.epoxy.r r0 = r3.f37595d
            if (r0 == 0) goto L2c
            r0.setStagedModel(r3)
        L2c:
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "{id="
            r0.append(r1)
            long r1 = r3.f37592a
            r0.append(r1)
            java.lang.String r1 = ", viewType="
            r0.append(r1)
            int r3 = r3.n()
            r0.append(r3)
            java.lang.String r3 = ", shown=true, addedToAdapter=false}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public void u(T r1) {
            r0 = this;
            return
    }

    public void v(T r1) {
            r0 = this;
            return
    }

    public void w(float r1, float r2, int r3, int r4, T r5) {
            r0 = this;
            return
    }

    public void x(int r1, T r2) {
            r0 = this;
            return
    }

    public boolean y() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final int z(int r2, int r3, int r4) {
            r1 = this;
            com.airbnb.epoxy.w$b r0 = r1.f37599h
            if (r0 == 0) goto L9
            int r1 = r0.b(r2, r3, r4)
            return r1
        L9:
            int r1 = r1.m(r2, r3, r4)
            return r1
    }
}
