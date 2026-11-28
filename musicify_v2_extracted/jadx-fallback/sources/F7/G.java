package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3976c;

    public /* synthetic */ G(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f3974a = r2
            r0.f3975b = r1
            r0.f3976c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f3974a
            switch(r0) {
                case 0: goto L28;
                case 1: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f3975b
            la.d r0 = (p242la.C5328d) r0
            U5.V r0 = r0.f63897f
            java.lang.Object r2 = r2.f3976c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r0.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L15:
            java.lang.Object r0 = r2.f3976c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            java.lang.Object r2 = r2.f3975b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            r2.onBackPressed()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L28:
            java.lang.Object r0 = r2.f3975b
            F7.x r0 = (F7.x) r0
            java.util.concurrent.ConcurrentHashMap$KeySetView<t8.c, java.lang.Boolean> r0 = r0.f4036k
            java.lang.Object r2 = r2.f3976c
            F7.H$a r2 = (F7.H.a) r2
            r0.remove(r2)
            com.apple.android.music.download.controller.a.u(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
