package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements C3.C1004w.a, C3.InterfaceC0997o, Tf.e, Dh.g, v5.p.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6225a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f6225a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ a(J3.InterfaceC1328b.a r1, R3.C1867q r2, R3.C1869t r3) {
            r0 = this;
            r1 = 1
            r0.f6225a = r1
            r0.<init>()
            return
    }

    public static int a(int r0, int r1, int r2, int r3) {
            int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r0)
            int r0 = r0 + r1
            int r0 = r0 + r2
            int r0 = r0 + r3
            return r0
    }

    public static com.google.gson.Gson b(p400tb.f r0, java.lang.String r1) {
            kotlin.jvm.internal.l.g(r0, r1)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            return r0
    }

    public static java.lang.String c(java.lang.Class r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.util.ArrayList d(com.google.gson.stream.JsonReader r1) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.beginArray()
            return r0
    }

    public static java.util.HashMap f(java.lang.Class r1, Lg.a.C0103a r2) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r0.put(r1, r2)
            return r0
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.g0()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            int r5 = r5.f6225a
            switch(r5) {
                case 3: goto Ld;
                default: goto L6;
            }
        L6:
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Boolean r5 = com.apple.android.music.library.LibraryPrimaryViewModel.s(r6)
            return r5
        Ld:
            java.util.Collection r6 = (java.util.Collection) r6
            int r5 = Uf.J.f22695d
            boolean r5 = r6 instanceof Uf.J
            if (r5 == 0) goto L20
            r5 = r6
            Uf.J r5 = (Uf.J) r5
            boolean r1 = r5.q()
            if (r1 != 0) goto L20
            goto Lec
        L20:
            Uf.J$b r5 = new Uf.J$b
            boolean r1 = r6 instanceof Uf.f0
            if (r1 == 0) goto L32
            r2 = r6
            Uf.f0 r2 = (Uf.f0) r2
            java.util.Set r2 = r2.e0()
            int r2 = r2.size()
            goto L34
        L32:
            r2 = 11
        L34:
            r5.<init>()
            r3 = 0
            r5.f22702b = r3
            Uf.i0 r4 = new Uf.i0
            r4.<init>()
            r4.e(r2)
            r5.f22701a = r4
            java.util.Objects.requireNonNull(r4)
            if (r1 == 0) goto Lc0
            Uf.f0 r6 = (Uf.f0) r6
            boolean r1 = r6 instanceof Uf.n0
            if (r1 == 0) goto L55
            r1 = r6
            Uf.n0 r1 = (Uf.n0) r1
            Uf.i0<E> r1 = r1.f22840e
            goto L60
        L55:
            boolean r1 = r6 instanceof Uf.AbstractC2482h
            if (r1 == 0) goto L5f
            r1 = r6
            Uf.h r1 = (Uf.AbstractC2482h) r1
            Uf.i0<E> r1 = r1.f22786c
            goto L60
        L5f:
            r1 = 0
        L60:
            if (r1 == 0) goto L8d
            Uf.i0<E> r6 = r5.f22701a
            int r2 = r6.f22795c
            int r4 = r1.f22795c
            int r2 = java.lang.Math.max(r2, r4)
            r6.a(r2)
            int r6 = r1.f22795c
            r2 = -1
            if (r6 != 0) goto L75
        L74:
            r3 = r2
        L75:
            if (r3 < 0) goto Ld2
            int r6 = r1.f22795c
            F3.m.s(r3, r6)
            java.lang.Object[] r6 = r1.f22793a
            r6 = r6[r3]
            int r4 = r1.c(r3)
            r5.c(r4, r6)
            int r3 = r3 + r0
            int r6 = r1.f22795c
            if (r3 >= r6) goto L74
            goto L75
        L8d:
            java.util.Set r1 = r6.entrySet()
            Uf.i0<E> r2 = r5.f22701a
            int r3 = r2.f22795c
            int r1 = r1.size()
            int r1 = java.lang.Math.max(r3, r1)
            r2.a(r1)
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        La8:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Ld2
            java.lang.Object r1 = r6.next()
            Uf.f0$a r1 = (Uf.f0.a) r1
            java.lang.Object r2 = r1.a()
            int r1 = r1.getCount()
            r5.c(r1, r2)
            goto La8
        Lc0:
            java.util.Iterator r6 = r6.iterator()
        Lc4:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Ld2
            java.lang.Object r1 = r6.next()
            r5.a(r1)
            goto Lc4
        Ld2:
            Uf.i0<E> r6 = r5.f22701a
            java.util.Objects.requireNonNull(r6)
            Uf.i0<E> r6 = r5.f22701a
            int r6 = r6.f22795c
            if (r6 != 0) goto Le2
            int r5 = Uf.J.f22695d
            Uf.n0<java.lang.Object> r5 = Uf.n0.f22839h
            goto Lec
        Le2:
            r5.f22702b = r0
            Uf.n0 r6 = new Uf.n0
            Uf.i0<E> r5 = r5.f22701a
            r6.<init>(r5)
            r5 = r6
        Lec:
            return r5
    }

    @Override // v5.p.e
    public void e(v5.p.d r1, p433v5.p r2) {
            r0 = this;
            r1.d()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
