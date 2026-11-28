package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16881b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16880a = r2
            r0.f16881b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r7.f16881b
            int r7 = r7.f16880a
            switch(r7) {
                case 0: goto L12b;
                case 1: goto L121;
                case 2: goto L108;
                case 3: goto Le4;
                case 4: goto Ldb;
                case 5: goto Lc6;
                case 6: goto L78;
                case 7: goto L25;
                case 8: goto L1b;
                default: goto La;
            }
        La:
            b0.R0 r8 = (p024b0.R0) r8
            java.lang.String r7 = "$this$KeyboardActions"
            kotlin.jvm.internal.l.g(r8, r7)
            p1.a1 r3 = (p312p1.InterfaceC5645a1) r3
            if (r3 == 0) goto L18
            r3.b()
        L18:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1b:
            U0.c r8 = (U0.c) r8
            T0.o r3 = (T0.InterfaceC2347o) r3
            r3.x(r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L25:
            java.util.List r8 = (java.util.List) r8
            java.util.Objects.toString(r8)
            r7 = r8
            java.util.Collection r7 = (java.util.Collection) r7
            M0.q r3 = (M0.q) r3
            if (r7 == 0) goto L72
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L38
            goto L72
        L38:
            r3.clear()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            if (r8 == 0) goto L66
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L48:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r8.next()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            r0.getTitle()
            w7.p0 r1 = new w7.p0
            G5.f r2 = new G5.f
            r4 = 7
            r2.<init>(r0, r4)
            r1.<init>(r0, r2)
            r7.add(r1)
            goto L48
        L66:
            M0.q r8 = new M0.q
            r8.<init>()
            r8.addAll(r7)
            r3.addAll(r8)
            goto L75
        L72:
            r3.clear()
        L75:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L78:
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r8 = (com.apple.android.music.commerce.model.RedeemCodeDetailsResponse) r8
            java.util.Objects.toString(r8)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r3 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r3
            java.util.Objects.toString(r8)
            r3.e1(r2)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r1)
            androidx.fragment.app.t r8 = r3.getActivity()
            boolean r1 = r8 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto L95
            com.apple.android.music.common.activity.BaseActivity r8 = (com.apple.android.music.common.activity.BaseActivity) r8
            goto L96
        L95:
            r8 = r0
        L96:
            r1 = 2132019587(0x7f140983, float:1.9677513E38)
            java.lang.String r1 = r3.getString(r1)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r5 = r3.getString(r5)
            com.apple.android.music.settings.fragment.d r6 = new com.apple.android.music.settings.fragment.d
            r6.<init>(r3)
            r4.<init>(r5, r6)
            r7.add(r4)
            if (r8 == 0) goto Lc3
            com.apple.android.music.commerce.fragments.b$c r3 = new com.apple.android.music.commerce.fragments.b$c
            r3.<init>()
            r3.f40223a = r0
            r3.f40224b = r1
            r3.f40225c = r7
            r3.f40226d = r2
            r8.l0(r3)
        Lc3:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lc6:
            com.apple.android.music.storeapi.model.BagConfig r8 = (com.apple.android.music.storeapi.model.BagConfig) r8
            java.lang.String r7 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
            com.apple.android.music.player.fragment.PlayerMainFragment r3 = (com.apple.android.music.player.fragment.PlayerMainFragment) r3
            boolean r7 = r3.isStateSaved()
            if (r7 != 0) goto Ld6
            r3.j1(r8)
            goto Ld8
        Ld6:
            r3.f46647b = r1
        Ld8:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Ldb:
            com.apple.android.music.common.fragment.MusicContentFragment r3 = (com.apple.android.music.common.fragment.MusicContentFragment) r3
            java.lang.Integer r8 = (java.lang.Integer) r8
            kotlin.Unit r7 = com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1.b(r3, r8)
            return r7
        Le4:
            X.U r3 = (X.U) r3
            W.A0 r8 = (W.A0) r8
            M0.g r7 = M0.g.a.a()
            if (r7 == 0) goto Lf2
            oi.l r0 = r7.e()
        Lf2:
            M0.g r1 = M0.g.a.b(r7)
            int r2 = r3.f25236e     // Catch: java.lang.Throwable -> L103
            r8.a(r2)     // Catch: java.lang.Throwable -> L103
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L103
            M0.g.a.d(r7, r1, r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L103:
            r8 = move-exception
            M0.g.a.d(r7, r1, r0)
            throw r8
        L108:
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = r8.intValue()
            Wb.A r3 = (Wb.A) r3
            float r8 = r3.d()
            int r8 = p347qi.a.b(r8)
            int r7 = p425ui.j.h(r8, r2, r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            return r7
        L121:
            m1.y0$a r8 = (m1.y0.a) r8
            m1.y0 r3 = (p252m1.y0) r3
            m1.y0.a.k(r8, r3, r2, r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L12b:
            O4.G r8 = (O4.G) r8
            java.lang.String r7 = "destination"
            kotlin.jvm.internal.l.g(r8, r7)
            R4.m r3 = (R4.m) r3
            java.util.LinkedHashMap r7 = r3.l
            R4.o r8 = r8.f14633b
            int r8 = r8.f16919e
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r7 = r7.containsKey(r8)
            r7 = r7 ^ r1
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
    }
}
