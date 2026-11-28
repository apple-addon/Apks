package p297o7;

/* JADX INFO: renamed from: o7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5604n implements com.airbnb.epoxy.b0, Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f66996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f66997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f66998c;

    public /* synthetic */ C5604n(java.io.Serializable r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.f66996a = r2
            r0.f66997b = r1
            r0.f66998c = r3
            r0.<init>()
            return
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r3) {
            r2 = this;
            boolean r0 = r3.o()
            java.lang.Object r1 = r2.f66996a
            Ve.l r1 = (Ve.l) r1
            if (r0 == 0) goto L12
            java.lang.Object r2 = r3.k()
            r1.d(r2)
            goto L32
        L12:
            java.lang.Exception r0 = r3.j()
            if (r0 == 0) goto L20
            java.lang.Exception r2 = r3.j()
            r1.c(r2)
            goto L32
        L20:
            java.io.Serializable r3 = r2.f66997b
            java.util.concurrent.atomic.AtomicBoolean r3 = (java.util.concurrent.atomic.AtomicBoolean) r3
            r0 = 1
            boolean r3 = r3.getAndSet(r0)
            if (r3 == 0) goto L32
            java.lang.Object r2 = r2.f66998c
            Ve.a r2 = (Ve.C2598a) r2
            r2.a()
        L32:
            r2 = 0
            Ve.F r2 = Ve.n.e(r2)
            return r2
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            com.apple.android.music.p r3 = (com.apple.android.music.C3843p) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            java.lang.Object r7 = r6.f66996a
            r0 = r7
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            java.lang.Object r7 = r6.f66998c
            r2 = r7
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            java.io.Serializable r6 = r6.f66997b
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1
            r5 = r9
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.e(r0, r1, r2, r3, r4, r5)
            return
    }
}
