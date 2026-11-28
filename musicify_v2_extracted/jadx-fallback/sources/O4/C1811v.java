package O4;

/* JADX INFO: renamed from: O4.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1811v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14733c;

    public /* synthetic */ C1811v(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f14731a = r2
            r0.f14732b = r1
            r0.f14733c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r7.f14732b
            java.lang.Object r3 = r7.f14733c
            int r7 = r7.f14731a
            switch(r7) {
                case 0: goto L96;
                case 1: goto L1e;
                default: goto Lb;
            }
        Lb:
            S.t1 r8 = (S.t1) r8
            S.H r7 = new S.H
            S.K r3 = (S.K) r3
            r7.<init>(r3, r8)
            q0.k0 r2 = (p331q0.C5768k0) r2
            z0.C0 r8 = r2.f69215a
            r8.setValue(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1e:
            Ba.l0 r8 = (Ba.l0) r8
            com.apple.android.music.common.fragment.MusicContentFragment r2 = (com.apple.android.music.common.fragment.MusicContentFragment) r2
            android.graphics.drawable.LayerDrawable r7 = r2.f41443b
            if (r7 == 0) goto L2c
            kotlin.jvm.internal.l.d(r8)
            Ba.j0.c(r7, r8)
        L2c:
            android.view.View r3 = (android.view.View) r3
            android.content.Context r7 = r3.getContext()
            r0 = 2131099724(0x7f06004c, float:1.781181E38)
            int r7 = r7.getColor(r0)
            q8.Q4 r0 = r2.f41442a
            java.lang.String r4 = "binding"
            if (r0 == 0) goto L92
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r0.f70867Z
            if (r0 == 0) goto L65
            Ba.l0 r5 = Ba.l0.f1160c
            boolean r5 = kotlin.jvm.internal.l.c(r8, r5)
            if (r5 == 0) goto L4c
            goto L5e
        L4c:
            oi.a<java.lang.Integer> r5 = r8.f1162b
            java.lang.Object r5 = r5.invoke()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            boolean r6 = r8.f1161a
            int r7 = com.apple.android.music.utils.F.a(r7, r5, r6)
        L5e:
            android.content.res.ColorStateList r7 = android.content.res.ColorStateList.valueOf(r7)
            r0.setItemActiveIndicatorColor(r7)
        L65:
            q8.Q4 r7 = r2.f41442a
            if (r7 == 0) goto L8e
            android.content.Context r0 = r3.getContext()
            Ba.l0 r1 = Ba.l0.f1160c
            boolean r1 = kotlin.jvm.internal.l.c(r8, r1)
            if (r1 == 0) goto L79
            r8 = 2131100672(0x7f060400, float:1.7813732E38)
            goto L84
        L79:
            boolean r8 = r8.f1161a
            if (r8 == 0) goto L81
            r8 = 2131100673(0x7f060401, float:1.7813734E38)
            goto L84
        L81:
            r8 = 2131100674(0x7f060402, float:1.7813736E38)
        L84:
            android.content.res.ColorStateList r8 = p235l2.a.b(r0, r8)
            r7.o0(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L8e:
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L92:
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L96:
            O4.M r8 = (O4.M) r8
            java.lang.String r7 = "$this$navOptions"
            kotlin.jvm.internal.l.g(r8, r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            O4.L$a r7 = r8.f14667a
            r4 = 0
            r7.f14663f = r4
            r7.f14664g = r4
            r4 = -1
            r7.f14665h = r4
            r7.f14666i = r4
            O4.G r2 = (O4.G) r2
            boolean r7 = r2 instanceof O4.H
            if (r7 == 0) goto Lf8
            int r7 = O4.G.f14631f
            Fj.i r7 = O4.G.a.b(r2)
            java.util.Iterator r7 = r7.iterator()
        Lbb:
            boolean r2 = r7.hasNext()
            r4 = r3
            O4.w r4 = (O4.C1812w) r4
            if (r2 == 0) goto Ldd
            java.lang.Object r2 = r7.next()
            O4.G r2 = (O4.G) r2
            R4.m r4 = r4.f14735b
            O4.G r4 = r4.f()
            if (r4 == 0) goto Ld5
            O4.H r4 = r4.f14634c
            goto Ld6
        Ld5:
            r4 = r1
        Ld6:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto Lbb
            goto Lf8
        Ldd:
            int r7 = O4.H.f14643h
            R4.m r7 = r4.f14735b
            O4.H r7 = r7.g()
            O4.G r7 = O4.H.a.a(r7)
            R4.o r7 = r7.f14633b
            int r7 = r7.f16919e
            r8.f14670d = r7
            O1.q r7 = new O1.q
            r7.<init>(r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r8.f14671e = r0
        Lf8:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
