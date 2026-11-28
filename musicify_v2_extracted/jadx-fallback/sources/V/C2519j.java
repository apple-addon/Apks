package V;

/* JADX INFO: renamed from: V.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2519j implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23142b;

    public /* synthetic */ C2519j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f23141a = r2
            r0.f23142b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f23141a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            com.apple.android.music.playback.player.mediasource.PurchaseAsset r2 = (com.apple.android.music.playback.player.mediasource.PurchaseAsset) r2
            boolean[] r3 = (boolean[]) r3
            java.lang.Object r1 = r1.f23142b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            kotlin.Unit r1 = com.apple.android.music.playback.player.mediasource.PurchaseItem.b(r1, r2, r3)
            return r1
        L12:
            V.x r2 = (V.InterfaceC2532x) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.intValue()
            java.lang.Object r1 = r1.f23142b
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r1 = r1.invoke(r2)
            V.c r1 = (V.C2512c) r1
            return r1
    }
}
