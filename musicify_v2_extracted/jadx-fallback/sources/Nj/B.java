package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13558a;

    public /* synthetic */ B(int r1) {
            r0 = this;
            r0.f13558a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r24) {
            r23 = this;
            r0 = r23
            int r0 = r0.f13558a
            switch(r0) {
                case 0: goto L13f;
                case 1: goto Lc9;
                case 2: goto La9;
                case 3: goto L36;
                case 4: goto L2d;
                case 5: goto L24;
                case 6: goto L1b;
                case 7: goto L12;
                default: goto L7;
            }
        L7:
            r0 = r24
            w1.L r0 = (p447w1.L) r0
            r1 = 1
            p447w1.H.n(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L12:
            r0 = r24
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult) r0
            kotlin.Unit r0 = com.apple.mediaservices.amsuikit.pageview.PageViewState.c(r0)
            return r0
        L1b:
            boolean r0 = com.apple.android.music.player.viewmodel.ConsumableEventObserver.a(r24)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L24:
            r0 = r24
            java.lang.String r0 = (java.lang.String) r0
            java.lang.CharSequence r0 = com.apple.android.music.listennow.ListenNowEpoxyController.i(r0)
            return r0
        L2d:
            r0 = r24
            java.lang.String r0 = (java.lang.String) r0
            java.lang.CharSequence r0 = com.apple.android.music.data.emoji.db.dao.EmojiDao.a(r0)
            return r0
        L36:
            r0 = r24
            z1.c$d r0 = (p507z1.C7015c.d) r0
            T r1 = r0.f86357a
            boolean r2 = r1 instanceof p507z1.AbstractC7027o
            if (r2 == 0) goto La0
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation"
            kotlin.jvm.internal.l.e(r1, r2)
            z1.o r1 = (p507z1.AbstractC7027o) r1
            z1.S r1 = r1.b()
            if (r1 == 0) goto La0
            z1.L r3 = r1.f86319a
            if (r3 != 0) goto L5e
            z1.L r3 = r1.f86320b
            if (r3 != 0) goto L5e
            z1.L r3 = r1.f86321c
            if (r3 != 0) goto L5e
            z1.L r1 = r1.f86322d
            if (r1 != 0) goto L5e
            goto La0
        L5e:
            z1.c$d r1 = new z1.c$d
            T r3 = r0.f86357a
            kotlin.jvm.internal.l.e(r3, r2)
            z1.o r3 = (p507z1.AbstractC7027o) r3
            z1.S r2 = r3.b()
            if (r2 == 0) goto L71
            z1.L r2 = r2.f86319a
            if (r2 != 0) goto L90
        L71:
            z1.L r3 = new z1.L
            r20 = 0
            r21 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r22 = 65535(0xffff, float:9.1834E-41)
            r3.<init>(r4, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22)
            r2 = r3
        L90:
            int r3 = r0.f86358b
            int r4 = r0.f86359c
            r1.<init>(r3, r4, r2)
            z1.c$d[] r0 = new p507z1.C7015c.d[]{r0, r1}
            java.util.ArrayList r0 = p042bi.o.p(r0)
            goto La8
        La0:
            z1.c$d[] r0 = new p507z1.C7015c.d[]{r0}
            java.util.ArrayList r0 = p042bi.o.p(r0)
        La8:
            return r0
        La9:
            r0 = r24
            java.util.List r0 = (java.util.List) r0
            U.L r1 = new U.L
            r2 = 0
            java.lang.Object r2 = r0.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = 1
            java.lang.Object r0 = r0.get(r3)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.<init>(r2, r0)
            return r1
        Lc9:
            r0 = r24
            com.apple.mediaservices.amsfacade.ErrorCode r0 = (com.apple.mediaservices.amsfacade.ErrorCode) r0
            java.lang.String r1 = "errorCode"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.mediaservices.amsfacade.Error r1 = r0.getValue()
            java.util.Objects.toString(r1)
            com.apple.mediaservices.amsfacade.Error r1 = r0.getValue()
            com.apple.mediaservices.amsfacade.Error r2 = com.apple.mediaservices.amsfacade.Error.Success
            if (r1 != r2) goto L103
            X6.e r0 = X6.e.f25863a
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.Success
            r0.getClass()
            Qj.y0 r0 = X6.e.f25865c
            r0.setValue(r1)
            Qj.o0 r2 = X6.e.f25872j
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.a(r3)
            P9.a r2 = new P9.a
            com.apple.android.music.viewmodel.e r3 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
            r4 = 0
            r2.<init>(r3, r4)
            P9.f.a(r2)
            r0.setValue(r1)
            goto L13c
        L103:
            com.apple.mediaservices.amsfacade.Error r1 = r0.getValue()
            r0.getServerCode()
            java.util.Objects.toString(r1)
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            boolean r1 = r1.isLoggedIn()
            if (r1 == 0) goto L130
            com.apple.mediaservices.amsfacade.Error r0 = r0.getValue()
            com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.UserCancelled
            if (r0 != r1) goto L130
            X6.e r0 = X6.e.f25863a
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.ReAuthCancelled
            r0.getClass()
            Qj.y0 r0 = X6.e.f25867e
            r0.setValue(r1)
            goto L13c
        L130:
            X6.e r0 = X6.e.f25863a
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.AuthCancelled
            r0.getClass()
            Qj.y0 r0 = X6.e.f25865c
            r0.setValue(r1)
        L13c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L13f:
            r0 = r24
            ei.e$a r0 = (ei.e.a) r0
            boolean r1 = r0 instanceof Nj.C
            if (r1 == 0) goto L14a
            Nj.C r0 = (Nj.C) r0
            goto L14b
        L14a:
            r0 = 0
        L14b:
            return r0
    }
}
