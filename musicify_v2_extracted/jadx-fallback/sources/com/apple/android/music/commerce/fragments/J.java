package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40083b;

    public /* synthetic */ J(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f40082a = r2
            r0.f40083b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            r0 = 3
            r1 = 1
            java.lang.Object r2 = r10.f40083b
            r3 = 2
            int r10 = r10.f40082a
            switch(r10) {
                case 0: goto L9c;
                default: goto La;
            }
        La:
            O1.l r11 = (O1.l) r11
            O1.a r12 = (O1.a) r12
            long r4 = r12.f14391a
            int r10 = O1.a.g(r4)
            float r10 = (float) r10
            x0.f0 r12 = new x0.f0
            Wi.v r4 = new Wi.v
            r4.<init>(r3)
            w0.o4 r5 = p446w0.EnumC6468o4.Hidden
            r4.b(r5, r10)
            long r6 = r11.f14406a
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            int r6 = (int) r6
            float r6 = (float) r6
            float r7 = (float) r3
            float r7 = r10 / r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            w0.n4 r2 = (p446w0.C6461n4) r2
            if (r6 <= 0) goto L41
            boolean r6 = r2.f79429a
            if (r6 != 0) goto L41
            w0.o4 r6 = p446w0.EnumC6468o4.PartiallyExpanded
            r7 = 1073741824(0x40000000, float:2.0)
            float r7 = r10 / r7
            r4.b(r6, r7)
        L41:
            long r6 = r11.f14406a
            long r6 = r6 & r8
            int r11 = (int) r6
            if (r11 == 0) goto L53
            w0.o4 r6 = p446w0.EnumC6468o4.Expanded
            float r11 = (float) r11
            float r10 = r10 - r11
            r11 = 0
            float r10 = java.lang.Math.max(r11, r10)
            r4.b(r6, r10)
        L53:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            java.lang.Object r10 = r4.f25150c
            java.util.LinkedHashMap r10 = (java.util.LinkedHashMap) r10
            r12.<init>(r10)
            x0.v<w0.o4> r11 = r2.f79432d
            z0.M r11 = r11.f82716h
            java.lang.Object r11 = r11.getValue()
            w0.o4 r11 = (p446w0.EnumC6468o4) r11
            int[] r2 = w0.N2.b.f78433a
            int r11 = r11.ordinal()
            r11 = r2[r11]
            if (r11 == r1) goto L96
            if (r11 == r3) goto L84
            if (r11 != r0) goto L7e
            w0.o4 r11 = p446w0.EnumC6468o4.Expanded
            boolean r10 = r10.containsKey(r11)
            if (r10 == 0) goto L96
        L7c:
            r5 = r11
            goto L96
        L7e:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        L84:
            w0.o4 r11 = p446w0.EnumC6468o4.PartiallyExpanded
            boolean r0 = r10.containsKey(r11)
            if (r0 == 0) goto L8d
            goto L7c
        L8d:
            w0.o4 r11 = p446w0.EnumC6468o4.Expanded
            boolean r10 = r10.containsKey(r11)
            if (r10 == 0) goto L96
            goto L7c
        L96:
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r12, r5)
            return r10
        L9c:
            xb.d r11 = (p476xb.d) r11
            xb.d$a r12 = (xb.d.a) r12
            java.lang.String r10 = "action"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = "result"
            kotlin.jvm.internal.l.g(r12, r10)
            xb.d$a r10 = xb.d.a.Success
            com.apple.android.music.commerce.fragments.StorePageFragment r2 = (com.apple.android.music.commerce.fragments.StorePageFragment) r2
            r3 = 0
            if (r12 != r10) goto L122
            r2.toString()
            xb.d$c r10 = r11.type()
            java.util.Objects.toString(r10)
            xb.d$c r12 = xb.d.c.Purchase
            r4 = 0
            if (r10 != r12) goto Lde
            wb.u r11 = (p457wb.u) r11
            com.apple.android.music.commerce.WebViewModel r10 = r2.A1()
            java.lang.String r11 = r11.f82284a
            r10.setBuyParams(r11)
            r2.L1()
            r2.showLoader(r3)
            androidx.lifecycle.x r10 = E.a.g(r2)
            com.apple.android.music.commerce.fragments.Q r12 = new com.apple.android.music.commerce.fragments.Q
            r12.<init>(r11, r2, r4)
            Nj.C1699g.c(r10, r4, r4, r12, r0)
            goto L128
        Lde:
            xb.d$c r11 = xb.d.c.CreateAccount
            if (r10 != r11) goto L128
            r2.G1()
            com.apple.android.music.commerce.WebViewModel r10 = r2.A1()
            r10.setAccountCreated(r1)
            com.apple.android.music.commerce.WebViewModel r10 = r2.A1()
            r10.getPageType()
            com.apple.android.music.commerce.WebViewModel r10 = r2.A1()
            r10.getUrl()
            r2.toString()
            androidx.lifecycle.x r10 = E.a.g(r2)
            com.apple.android.music.commerce.fragments.S r11 = new com.apple.android.music.commerce.fragments.S
            r11.<init>(r2, r4)
            Nj.C1699g.c(r10, r4, r4, r11, r0)
            boolean r10 = r2.isAdded()
            if (r10 == 0) goto L128
            Pj.c r10 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.O r10 = com.apple.android.music.utils.O.f51156a
            com.apple.android.music.utils.W.a(r10)
            androidx.lifecycle.d0 r10 = r2.f40145x
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.account.DialogConnectorViewModel r10 = (com.apple.android.music.account.DialogConnectorViewModel) r10
            r10.cancelAction()
            goto L128
        L122:
            r2.K1()
            r2.showLoader(r3)
        L128:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
