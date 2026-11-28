package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O4 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19675a;

    public /* synthetic */ O4(int r1) {
            r0 = this;
            r0.f19675a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f19675a
            switch(r0) {
                case 0: goto L49;
                case 1: goto L3f;
                case 2: goto L3a;
                case 3: goto L33;
                case 4: goto L2c;
                case 5: goto L22;
                case 6: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            D1.n r1 = new D1.n
            r1.<init>(r0)
            return r1
        L16:
            z0.w0$a r1 = (p506z0.C7006w0.a) r1
            androidx.compose.ui.platform.c r0 = r1.f86204a
            if (r0 == 0) goto L1f
            r0.invoke()
        L1f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L22:
            w1.L r1 = (p447w1.L) r1
            java.lang.String r0 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L2c:
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1
            com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r0 = com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.a(r1)
            return r0
        L33:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            kotlin.Unit r0 = com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.f(r1)
            return r0
        L3a:
            U0.c r1 = (U0.c) r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3f:
            w1.L r1 = (p447w1.L) r1
            java.lang.String r0 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L49:
            w1.L r1 = (p447w1.L) r1
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
