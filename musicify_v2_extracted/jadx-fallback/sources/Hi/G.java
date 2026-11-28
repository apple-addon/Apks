package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6386b;

    public /* synthetic */ G(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6385a = r2
            r0.f6386b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 0
            java.lang.Object r1 = r5.f6386b
            int r5 = r5.f6385a
            switch(r5) {
                case 0: goto L8e;
                case 1: goto L35;
                case 2: goto L2e;
                case 3: goto L25;
                default: goto L8;
            }
        L8:
            yi.y r1 = (p503yi.C6951y) r1
            java.lang.Class<T> r5 = r1.f85799b
            boolean r5 = r5.isAnonymousClass()
            if (r5 == 0) goto L13
            goto L24
        L13:
            dj.b r5 = r1.A()
            boolean r1 = r5.f56895c
            if (r1 == 0) goto L1c
            goto L24
        L1c:
            dj.c r5 = r5.a()
            dj.d r5 = r5.f56897a
            java.lang.String r0 = r5.f56900a
        L24:
            return r0
        L25:
            r5 = 1
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            Yb.f.dismissModalBottomSheet$default(r1, r0, r5, r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L2e:
            Ri.L r1 = (Ri.L) r1
            Ri.c r5 = r1.k()
            return r5
        L35:
            java.lang.Object r5 = Oi.f.f15175a
            Oi.k r1 = (Oi.k) r1
            Ui.b r5 = r1.f15168d
            boolean r1 = r5 instanceof Ui.m
            if (r1 == 0) goto L42
            Ui.m r5 = (Ui.m) r5
            goto L43
        L42:
            r5 = r0
        L43:
            if (r5 == 0) goto L7b
            java.lang.Object r1 = Oi.f.f15176b
            dj.f r5 = r5.d()
            java.lang.String r5 = r5.e()
            java.lang.Object r5 = r1.get(r5)
            Fi.p r5 = (Fi.p) r5
            if (r5 == 0) goto L7b
            ij.j r1 = new ij.j
            dj.c r2 = Bi.s.a.f1543v
            java.lang.String r3 = "topLevelFqName"
            kotlin.jvm.internal.l.g(r2, r3)
            dj.b r3 = new dj.b
            dj.c r4 = r2.b()
            dj.d r2 = r2.f56897a
            dj.f r2 = r2.f()
            r3.<init>(r4, r2)
            java.lang.String r5 = r5.name()
            dj.f r5 = p087dj.f.o(r5)
            r1.<init>(r3, r5)
            goto L7c
        L7b:
            r1 = r0
        L7c:
            if (r1 == 0) goto L89
            dj.f r5 = Oi.d.f15172c
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r1)
            java.util.Map r0 = p042bi.G.o(r0)
        L89:
            if (r0 != 0) goto L8d
            bi.y r0 = p042bi.y.f36259a
        L8d:
            return r0
        L8e:
            Hi.H r1 = (Hi.H) r1
            boolean r5 = r1.isEmpty()
            if (r5 == 0) goto L99
            nj.l$b r5 = nj.l.b.f66134b
            goto Led
        L99:
            java.util.List r5 = r1.f0()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r5, r2)
            r0.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        Lae:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto Lc2
            java.lang.Object r2 = r5.next()
            Ei.I r2 = (Ei.I) r2
            nj.l r2 = r2.l()
            r0.add(r2)
            goto Lae
        Lc2:
            Hi.Y r5 = new Hi.Y
            Hi.N r2 = r1.f6388c
            dj.c r1 = r1.f6389d
            r5.<init>(r2, r1)
            java.util.ArrayList r5 = p042bi.v.v0(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "package view scope for "
            r0.<init>(r3)
            r0.append(r1)
            java.lang.String r1 = " in "
            r0.append(r1)
            dj.f r1 = r2.getName()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            nj.l r5 = nj.b.a.a(r0, r5)
        Led:
            return r5
    }
}
