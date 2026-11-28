package Ri;

/* JADX INFO: renamed from: Ri.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2023b implements Ri.InterfaceC2024c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ui.g f18367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<Ui.p, java.lang.Boolean> f18368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ri.C2022a f18369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f18370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f18371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashMap f18372f;

    public C2023b(Ui.g r5, p308oi.l<? super Ui.p, java.lang.Boolean> r6) {
            r4 = this;
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            r4.f18367a = r5
            r4.f18368b = r6
            Ri.a r6 = new Ri.a
            r6.<init>(r4)
            r4.f18369c = r6
            java.util.Collection r5 = r5.v()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            bi.u r5 = p042bi.v.Q(r5)
            Fj.e r0 = new Fj.e
            r1 = 1
            r0.<init>(r5, r1, r6)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            Fj.e$a r6 = new Fj.e$a
            r6.<init>(r0)
        L2d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r6.next()
            r2 = r0
            Ui.q r2 = (Ui.q) r2
            dj.f r2 = r2.getName()
            java.lang.Object r3 = r5.get(r2)
            if (r3 != 0) goto L4c
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5.put(r2, r3)
        L4c:
            java.util.List r3 = (java.util.List) r3
            r3.add(r0)
            goto L2d
        L52:
            r4.f18370d = r5
            Ui.g r5 = r4.f18367a
            java.util.Collection r5 = r5.q()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            bi.u r5 = p042bi.v.Q(r5)
            oi.l<Ui.p, java.lang.Boolean> r6 = r4.f18368b
            Fj.e r0 = new Fj.e
            r0.<init>(r5, r1, r6)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            Fj.e$a r6 = new Fj.e$a
            r6.<init>(r0)
        L71:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r0 = r6.next()
            r1 = r0
            Ui.n r1 = (Ui.n) r1
            dj.f r1 = r1.getName()
            r5.put(r1, r0)
            goto L71
        L86:
            r4.f18371e = r5
            Ui.g r5 = r4.f18367a
            java.util.ArrayList r5 = r5.h()
            oi.l<Ui.p, java.lang.Boolean> r6 = r4.f18368b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L99:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lb3
            java.lang.Object r1 = r5.next()
            java.lang.Object r2 = r6.invoke(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L99
            r0.add(r1)
            goto L99
        Lb3:
            r5 = 10
            int r5 = p042bi.p.A(r0, r5)
            int r5 = p042bi.G.n(r5)
            r6 = 16
            if (r5 >= r6) goto Lc2
            r5 = r6
        Lc2:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r5)
            java.util.Iterator r5 = r0.iterator()
        Lcb:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r0 = r5.next()
            r1 = r0
            Ui.v r1 = (Ui.v) r1
            dj.f r1 = r1.getName()
            r6.put(r1, r0)
            goto Lcb
        Le0:
            r4.f18372f = r6
            return
    }

    @Override // Ri.InterfaceC2024c
    public final java.util.Set<p087dj.f> a() {
            r3 = this;
            Ui.g r0 = r3.f18367a
            java.util.Collection r0 = r0.v()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            bi.u r0 = p042bi.v.Q(r0)
            Ri.a r3 = r3.f18369c
            Fj.e r1 = new Fj.e
            r2 = 1
            r1.<init>(r0, r2, r3)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            Fj.e$a r0 = new Fj.e$a
            r0.<init>(r1)
        L1e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            Ui.q r1 = (Ui.q) r1
            dj.f r1 = r1.getName()
            r3.add(r1)
            goto L1e
        L32:
            return r3
    }

    @Override // Ri.InterfaceC2024c
    public final java.util.Set<p087dj.f> b() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f18372f
            java.util.Set r0 = r0.keySet()
            return r0
    }

    @Override // Ri.InterfaceC2024c
    public final java.util.Set<p087dj.f> c() {
            r3 = this;
            Ui.g r0 = r3.f18367a
            java.util.Collection r0 = r0.q()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            bi.u r0 = p042bi.v.Q(r0)
            oi.l<Ui.p, java.lang.Boolean> r3 = r3.f18368b
            Fj.e r1 = new Fj.e
            r2 = 1
            r1.<init>(r0, r2, r3)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            Fj.e$a r0 = new Fj.e$a
            r0.<init>(r1)
        L1e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            Ui.n r1 = (Ui.n) r1
            dj.f r1 = r1.getName()
            r3.add(r1)
            goto L1e
        L32:
            return r3
    }

    @Override // Ri.InterfaceC2024c
    public final Ui.n d(p087dj.f r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f18371e
            java.lang.Object r1 = r1.get(r2)
            Ui.n r1 = (Ui.n) r1
            return r1
    }

    @Override // Ri.InterfaceC2024c
    public final java.util.Collection<Ui.q> e(p087dj.f r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f18370d
            java.lang.Object r1 = r1.get(r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L12
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
        L12:
            bi.x r1 = p042bi.x.f36258a
            return r1
    }

    @Override // Ri.InterfaceC2024c
    public final Ui.v f(p087dj.f r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f18372f
            java.lang.Object r1 = r1.get(r2)
            Ui.v r1 = (Ui.v) r1
            return r1
    }
}
