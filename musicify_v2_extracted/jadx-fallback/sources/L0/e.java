package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> implements L0.w, p506z0.InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L0.s<T, java.lang.Object> f11317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L0.n f11318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f11319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f11320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Object[] f11321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L0.n.a f11322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G5.e f11323g;

    public e(L0.s<T, java.lang.Object> r1, L0.n r2, java.lang.String r3, T r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>()
            r0.f11317a = r1
            r0.f11318b = r2
            r0.f11319c = r3
            r0.f11320d = r4
            r0.f11321e = r5
            G5.e r1 = new G5.e
            r2 = 1
            r1.<init>(r0, r2)
            r0.f11323g = r1
            return
    }

    @Override // L0.w
    public final boolean a(java.lang.Object r1) {
            r0 = this;
            L0.n r0 = r0.f11318b
            if (r0 == 0) goto Ld
            boolean r0 = r0.a(r1)
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    public final void b() {
            r4 = this;
            L0.n r0 = r4.f11318b
            L0.n$a r1 = r4.f11322f
            if (r1 != 0) goto L62
            if (r0 == 0) goto L61
            G5.e r1 = r4.f11323g
            java.lang.Object r2 = r1.invoke()
            if (r2 == 0) goto L59
            boolean r3 = r0.a(r2)
            if (r3 != 0) goto L59
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            boolean r0 = r2 instanceof M0.o
            if (r0 == 0) goto L51
            M0.o r2 = (M0.o) r2
            z0.t1 r0 = r2.b()
            z0.v0 r1 = p506z0.C7004v0.f86196a
            if (r0 == r1) goto L39
            z0.t1 r0 = r2.b()
            z0.G1 r1 = p506z0.G1.f85886a
            if (r0 == r1) goto L39
            z0.t1 r0 = r2.b()
            z0.a1 r1 = p506z0.C6955a1.f85997a
            if (r0 == r1) goto L39
            java.lang.String r0 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver"
            goto L55
        L39:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MutableState containing "
            r0.<init>(r1)
            java.lang.Object r1 = r2.getValue()
            r0.append(r1)
            java.lang.String r1 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable()."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L55
        L51:
            java.lang.String r0 = L0.d.a(r2)
        L55:
            r4.<init>(r0)
            throw r4
        L59:
            java.lang.String r2 = r4.f11319c
            L0.n$a r0 = r0.b(r2, r1)
            r4.f11322f = r0
        L61:
            return
        L62:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "entry("
            r0.<init>(r1)
            L0.n$a r4 = r4.f11322f
            r0.append(r4)
            java.lang.String r4 = ") is not null"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r0 = this;
            r0.b()
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r0 = this;
            L0.n$a r0 = r0.f11322f
            if (r0 == 0) goto L7
            r0.a()
        L7:
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r0 = this;
            L0.n$a r0 = r0.f11322f
            if (r0 == 0) goto L7
            r0.a()
        L7:
            return
    }
}
