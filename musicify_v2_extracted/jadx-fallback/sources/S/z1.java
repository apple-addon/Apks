package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18904a;

    public /* synthetic */ z1(int r1) {
            r0 = this;
            r0.f18904a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f18904a
            switch(r0) {
                case 0: goto L54;
                case 1: goto L49;
                case 2: goto L3b;
                case 3: goto L36;
                case 4: goto L2f;
                case 5: goto L28;
                case 6: goto L21;
                case 7: goto Lf;
                default: goto L5;
            }
        L5:
            w1.L r1 = (p447w1.L) r1
            java.lang.String r0 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lf:
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            android.widget.ImageView r0 = new android.widget.ImageView
            r0.<init>(r1)
            android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER
            r0.setScaleType(r1)
            return r0
        L21:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.CharSequence r0 = com.apple.android.music.storeapi.modelprivate.Headers.d(r1)
            return r0
        L28:
            java.lang.String r1 = (java.lang.String) r1
            kotlin.Pair r0 = com.apple.mediaservices.amsuikit.utils.HTTPResourceTypeKt.a(r1)
            return r0
        L2f:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            v6.a r0 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.c(r1)
            return r0
        L36:
            E1.L r1 = (E1.L) r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3b:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r0 = r1.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L49:
            X2.s$b r1 = (X2.s.b) r1
            boolean r0 = r1 instanceof Z2.C2756h
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L54:
            S.w1 r1 = (S.w1) r1
            S.b r0 = r1.f18871e
            return r0
    }
}
