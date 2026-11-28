package F7;

/* JADX INFO: renamed from: F7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1129h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4000a;

    public /* synthetic */ C1129h(int r1) {
            r0 = this;
            r0.f4000a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            r0 = 0
            int r10 = r10.f4000a
            switch(r10) {
                case 0: goto Lf7;
                case 1: goto Le7;
                case 2: goto L7a;
                default: goto L6;
            }
        L6:
            L0.w r11 = (L0.w) r11
            z1.y r12 = (p507z1.C7036y) r12
            int r10 = r12.f86420a
            K1.h r0 = new K1.h
            r0.<init>(r10)
            z1.I r10 = p507z1.H.f86264s
            java.lang.Object r1 = p507z1.H.a(r0, r10, r11)
            K1.j r10 = new K1.j
            int r0 = r12.f86421b
            r10.<init>(r0)
            z1.I r0 = p507z1.H.f86265t
            java.lang.Object r2 = p507z1.H.a(r10, r0, r11)
            O1.p r10 = new O1.p
            long r3 = r12.f86422c
            r10.<init>(r3)
            z1.I r0 = p507z1.H.f86268x
            java.lang.Object r3 = p507z1.H.a(r10, r0, r11)
            K1.m r10 = K1.m.f9884c
            L0.u r10 = p507z1.H.f86258m
            K1.m r0 = r12.f86423d
            java.lang.Object r4 = p507z1.H.a(r0, r10, r11)
            z1.B r10 = p507z1.B.f86235c
            L0.u r10 = p507z1.K.f86276a
            z1.B r0 = r12.f86424e
            java.lang.Object r5 = p507z1.H.a(r0, r10, r11)
            K1.f r10 = K1.f.f9864d
            L0.u r10 = p507z1.H.f86243C
            K1.f r0 = r12.f86425f
            java.lang.Object r6 = p507z1.H.a(r0, r10, r11)
            K1.e r10 = new K1.e
            int r0 = r12.f86426g
            r10.<init>(r0)
            L0.u r0 = p507z1.K.f86278c
            java.lang.Object r7 = p507z1.H.a(r10, r0, r11)
            K1.d r10 = new K1.d
            int r0 = r12.f86427h
            r10.<init>(r0)
            z1.I r0 = p507z1.H.f86266u
            java.lang.Object r8 = p507z1.H.a(r10, r0, r11)
            L0.u r10 = p507z1.K.f86279d
            K1.n r12 = r12.f86428i
            java.lang.Object r9 = p507z1.H.a(r12, r10, r11)
            java.lang.Object[] r10 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9}
            java.util.ArrayList r10 = p042bi.o.p(r10)
            return r10
        L7a:
            android.net.Uri r11 = (android.net.Uri) r11
            androidx.fragment.app.t r12 = (androidx.fragment.app.ActivityC2871t) r12
            java.lang.String r10 = "<unused var>"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = "activity"
            kotlin.jvm.internal.l.g(r12, r10)
            androidx.fragment.app.H r10 = r12.M()
            boolean r10 = r10.Q()
            if (r10 == 0) goto L95
            int r10 = com.apple.android.music.navigation.deeplink.C3835d.f45606a
            goto Le4
        L95:
            androidx.fragment.app.H r10 = r12.M()
            java.lang.String r11 = "b"
            androidx.fragment.app.o r10 = r10.E(r11)
            boolean r1 = r10 instanceof com.apple.android.music.commerce.fragments.C3368b
            if (r1 == 0) goto La6
            com.apple.android.music.commerce.fragments.b r10 = (com.apple.android.music.commerce.fragments.C3368b) r10
            goto La7
        La6:
            r10 = r0
        La7:
            if (r10 == 0) goto Lac
            r10.dismissAllowingStateLoss()
        Lac:
            com.apple.android.music.commerce.fragments.b$c r10 = new com.apple.android.music.commerce.fragments.b$c
            r10.<init>()
            r1 = 2132019131(0x7f1407bb, float:1.9676588E38)
            java.lang.String r1 = r12.getString(r1)
            r10.f40223a = r1
            r1 = 2132019098(0x7f14079a, float:1.9676521E38)
            java.lang.String r1 = r12.getString(r1)
            r10.f40224b = r1
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r2 = r12.getString(r2)
            r1.<init>(r2, r0)
            com.apple.android.music.commerce.fragments.b$d[] r0 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r1}
            java.util.ArrayList r0 = p042bi.o.p(r0)
            r10.f40225c = r0
            com.apple.android.music.commerce.fragments.b r10 = com.apple.android.music.commerce.fragments.C3368b.e1(r10)
            androidx.fragment.app.H r12 = r12.M()
            r10.show(r12, r11)
        Le4:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Le7:
            Nj.M0 r11 = (Nj.M0) r11
            ei.e$a r12 = (ei.e.a) r12
            if (r11 == 0) goto Lef
            r0 = r11
            goto Lf6
        Lef:
            boolean r10 = r12 instanceof Nj.M0
            if (r10 == 0) goto Lf6
            r0 = r12
            Nj.M0 r0 = (Nj.M0) r0
        Lf6:
            return r0
        Lf7:
            kotlin.Pair r11 = (kotlin.Pair) r11
            kotlin.Pair r12 = (kotlin.Pair) r12
            boolean r10 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.i(r11, r12)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
    }
}
