package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W2 implements J4.C1373a3.g, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8326b;

    public /* synthetic */ W2(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8325a = r1
            r0.f8326b = r2
            r0.<init>()
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r6) {
            r5 = this;
            java.lang.Object r6 = r5.f8325a
            J4.a3 r6 = (J4.C1373a3) r6
            r6.getClass()
            java.lang.Object r5 = r5.f8326b
            K4.y r5 = (K4.y) r5
            java.lang.String r5 = r5.f10672a
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L19
            java.lang.String r5 = "onRemoveQueueItem(): Media ID shouldn't be null"
            C3.C1005x.g(r5)
            return
        L19:
            J4.G2 r6 = r6.f8389f
            J4.n4 r6 = r6.f8095t
            r0 = 17
            boolean r0 = r6.h(r0)
            if (r0 != 0) goto L2b
            java.lang.String r5 = "Can't remove item by ID without COMMAND_GET_TIMELINE being available"
            C3.C1005x.g(r5)
            return
        L2b:
            z3.M r0 = r6.getCurrentTimeline()
            z3.M$d r1 = new z3.M$d
            r1.<init>()
            r2 = 0
        L35:
            int r3 = r0.o()
            if (r2 >= r3) goto L52
            r3 = 0
            z3.M$d r3 = r0.m(r2, r1, r3)
            z3.w r3 = r3.f86534c
            java.lang.String r3 = r3.f86989a
            boolean r3 = android.text.TextUtils.equals(r3, r5)
            if (r3 == 0) goto L4f
            r6.t(r2)
            return
        L4f:
            int r2 = r2 + 1
            goto L35
        L52:
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.Y r2 = (com.apple.android.music.Y) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            r2 = 0
            if (r3 == 0) goto La
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto Lb
        La:
            r3 = r2
        Lb:
            boolean r4 = r3 instanceof p338q8.Q3
            if (r4 == 0) goto L12
            r2 = r3
            q8.Q3 r2 = (p338q8.Q3) r2
        L12:
            if (r2 == 0) goto L27
            X8.F r3 = new X8.F
            java.lang.Object r4 = r1.f8325a
            com.apple.android.music.mediaapi.models.Link r4 = (com.apple.android.music.mediaapi.models.Link) r4
            java.lang.Object r1 = r1.f8326b
            X8.m0 r1 = (X8.m0) r1
            r0 = 0
            r3.<init>(r4, r0, r1)
            android.view.View r1 = r2.f30564d
            r1.setOnClickListener(r3)
        L27:
            return
    }
}
