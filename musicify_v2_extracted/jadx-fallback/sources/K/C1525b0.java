package K;

/* JADX INFO: renamed from: K.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1525b0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9581b;

    public /* synthetic */ C1525b0(com.apple.android.music.model.BaseContentItem r1, long r2) {
            r0 = this;
            r2 = 1
            r0.f9580a = r2
            r0.<init>()
            r0.f9581b = r1
            return
    }

    public /* synthetic */ C1525b0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9580a = r2
            r0.f9581b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            r3 = 0
            java.lang.Object r4 = r11.f9581b
            int r11 = r11.f9580a
            switch(r11) {
                case 0: goto L14a;
                case 1: goto L13a;
                case 2: goto L132;
                case 3: goto L128;
                case 4: goto Ld3;
                case 5: goto Lca;
                case 6: goto La8;
                case 7: goto L97;
                case 8: goto L82;
                case 9: goto L63;
                case 10: goto L4f;
                case 11: goto L27;
                default: goto Lb;
            }
        Lb:
            V0.M r12 = (V0.M) r12
            java.lang.String r11 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r12, r11)
            r12.P(r2)
            z0.D1 r4 = (p506z0.D1) r4
            java.lang.Object r11 = r4.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            r12.r(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L27:
            w0.y1 r12 = (p446w0.C6534y1) r12
            int r11 = r12.f79991a
            w0.p1 r4 = (p446w0.C6472p1) r4
            java.lang.Long r12 = r4.d()
            if (r12 == 0) goto L42
            long r0 = r12.longValue()
            x0.N r12 = r4.f79583c
            x0.P r12 = r12.f(r0)
            long r0 = r12.f82556e
            r4.e(r0)
        L42:
            z0.C0 r12 = r4.f79588h
            w0.y1 r0 = new w0.y1
            r0.<init>(r11)
            r12.setValue(r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L4f:
            V0.M r12 = (V0.M) r12
            oi.a r4 = (p308oi.a) r4
            java.lang.Object r11 = r4.invoke()
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            r12.r(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L63:
            r0 = r12
            X0.c r0 = (X0.c) r0
            java.lang.String r11 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r0, r11)
            r0.Z1()
            la.D1 r4 = (p242la.D1) r4
            V0.v r1 = r4.f63513a
            r8 = 0
            r9 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = 126(0x7e, float:1.77E-43)
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L82:
            b0.N0 r12 = (p024b0.N0) r12
            l0.b1 r4 = (p233l0.b1) r4
            Nj.G r11 = r4.f2()
            Nj.I r0 = Nj.I.UNDISPATCHED
            l0.c1 r1 = new l0.c1
            r1.<init>(r12, r4, r3)
            Nj.C1699g.c(r11, r3, r0, r1, r2)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L97:
            androidx.databinding.ViewDataBinding r12 = (androidx.databinding.ViewDataBinding) r12
            java.lang.String r11 = "$this$splitIntoCharacters"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.player.A r4 = (com.apple.android.music.player.A) r4
            r4.getClass()
            com.apple.android.music.common.views.CustomTextView r11 = com.apple.android.music.player.A.w0(r12)
            return r11
        La8:
            w6.c r12 = (p452w6.c) r12
            int r11 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            if (r12 == 0) goto Lb0
            w6.c$a r3 = r12.f80338a
        Lb0:
            w6.c$a r11 = w6.c.a.REVISION_NUMBER_UPDATE
            if (r3 != r11) goto Lc7
            boolean r11 = r12 instanceof p452w6.a
            if (r11 == 0) goto Lc7
            w6.a r12 = (p452w6.a) r12
            long r2 = r12.f80334b
            long r11 = r12.f80335c
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 <= 0) goto Lc7
            com.apple.android.music.library2.LibraryRecyclerContentFragment r4 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r4
            r4.l(r1)
        Lc7:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lca:
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment) r4
            kotlin.Pair r12 = (kotlin.Pair) r12
            kotlin.Unit r11 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.s1(r4, r12)
            return r11
        Ld3:
            e.t r12 = (p089e.t) r12
            int r11 = p033b9.AbstractC3088b.f35476d
            java.lang.String r11 = "$this$addCallback"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.ui.modal.V r5 = new com.apple.android.music.ui.modal.V
            b9.b r4 = (p033b9.AbstractC3088b) r4
            r11 = 2132017516(0x7f14016c, float:1.9673313E38)
            java.lang.String r6 = r4.getString(r11)
            r11 = 2132017515(0x7f14016b, float:1.967331E38)
            java.lang.String r7 = r4.getString(r11)
            com.apple.android.music.ui.modal.V$b r11 = new com.apple.android.music.ui.modal.V$b
            r12 = 2132019095(0x7f140797, float:1.9676515E38)
            java.lang.String r12 = r4.getString(r12)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r12, r1)
            r2 = 6
            r11.<init>(r12, r3, r2)
            com.apple.android.music.ui.modal.V$b r12 = new com.apple.android.music.ui.modal.V$b
            r2 = 2132020211(0x7f140bf3, float:1.9678779E38)
            java.lang.String r2 = r4.getString(r2)
            kotlin.jvm.internal.l.f(r2, r1)
            I.s0 r1 = new I.s0
            r1.<init>(r4, r0)
            r12.<init>(r2, r1, r0)
            com.apple.android.music.ui.modal.V$b[] r11 = new com.apple.android.music.ui.modal.V.b[]{r11, r12}
            java.util.List r8 = p042bi.o.t(r11)
            r10 = 56
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r4.showAlertDialog(r5)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L128:
            z0.S r12 = (p506z0.S) r12
            W.G r11 = new W.G
            W.H$a r4 = (W.H.a) r4
            r11.<init>(r4, r1)
            return r11
        L132:
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L13a:
            java.lang.Throwable r12 = (java.lang.Throwable) r12
            java.lang.String r11 = "e"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            r4.getId()
            r12.getMessage()
            return r3
        L14a:
            U0.c r12 = (U0.c) r12
            K.Z r4 = (K.Z) r4
            boolean r11 = r4.f9588X
            if (r11 == 0) goto L157
            oi.a<kotlin.Unit> r11 = r4.f9589Y
            r11.invoke()
        L157:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
