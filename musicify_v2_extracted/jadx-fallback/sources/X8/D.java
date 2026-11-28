package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25896d;

    public /* synthetic */ D(java.lang.Object r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, int r4) {
            r0 = this;
            r0.f25893a = r4
            r0.f25896d = r1
            r0.f25894b = r2
            r0.f25895c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f25893a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            int r0 = r3.f25895c
            java.lang.Object r1 = r3.f25896d
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f25894b
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.o(r1, r3, r0, r4)
            return
        L11:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r0 = r3.f25896d
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f25894b
            int r3 = r3.f25895c
            r2 = 0
            r0.j(r1, r4, r3, r2)
            return
    }
}
