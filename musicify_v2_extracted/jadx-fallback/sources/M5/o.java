package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements T1.c.InterfaceC0208c, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f12275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12276c;

    public /* synthetic */ o(java.io.Serializable r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.f12274a = r2
            r0.f12275b = r1
            r0.f12276c = r3
            r0.<init>()
            return
    }

    @Override // T1.c.InterfaceC0208c
    public java.lang.Object g(T1.c.a r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            F6.f r1 = new F6.f
            r2 = 1
            r1.<init>(r0, r2)
            M5.h r2 = M5.EnumC1648h.INSTANCE
            T1.f<java.lang.Void> r3 = r5.f20783c
            if (r3 == 0) goto L15
            r3.o(r1, r2)
        L15:
            J4.N1 r1 = new J4.N1
            java.lang.Object r2 = r4.f12276c
            oi.a r2 = (p308oi.a) r2
            r3 = 3
            r1.<init>(r0, r5, r2, r3)
            java.lang.Object r5 = r4.f12274a
            V5.a r5 = (V5.a) r5
            androidx.work.impl.utils.m r5 = (androidx.work.impl.utils.m) r5
            r5.execute(r1)
            java.io.Serializable r4 = r4.f12275b
            java.lang.String r4 = (java.lang.String) r4
            return r4
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            com.apple.android.music.L r3 = (com.apple.android.music.L) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            java.lang.Object r7 = r6.f12274a
            r0 = r7
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            java.io.Serializable r7 = r6.f12275b
            r1 = r7
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            java.lang.Object r6 = r6.f12276c
            r2 = r6
            java.lang.Integer r2 = (java.lang.Integer) r2
            r5 = r9
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.L(r0, r1, r2, r3, r4, r5)
            return
    }
}
