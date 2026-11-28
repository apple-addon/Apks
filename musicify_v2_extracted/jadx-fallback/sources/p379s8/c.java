package p379s8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.BaseContentItem f75461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f75462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f75463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f75464d;

    public /* synthetic */ c(com.apple.android.music.model.BaseContentItem r1, android.content.Context r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f75461a = r1
            r0.f75462b = r2
            r0.f75463c = r3
            r0.f75464d = r4
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            com.apple.android.music.model.BaseContentItem r0 = r4.f75461a
            android.content.Context r1 = r4.f75462b
            boolean r2 = r4.f75463c
            boolean r4 = r4.f75464d
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.getName()
            boolean r3 = r0.isAvailable()
            if (r3 != 0) goto L27
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.common.event.ShowSongRevokedDialogEvent r1 = new com.apple.android.music.common.event.ShowSongRevokedDialogEvent
            r0.getTitle()
            r1.<init>()
            r4.f(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L27:
            boolean r3 = p202ja.U.c()
            if (r3 != 0) goto L42
            boolean r3 = r0.isExplicit()
            if (r3 == 0) goto L42
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.download.events.ShowDownloadExplicitDialog r0 = new com.apple.android.music.download.events.ShowDownloadExplicitDialog
            r0.<init>()
            r4.f(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L42:
            com.apple.android.music.download.controller.a r3 = com.apple.android.music.download.controller.a.f43025a
            r3.getClass()
            boolean r3 = r1 instanceof B8.b
            if (r3 == 0) goto L5a
            B8.b r1 = (B8.b) r1
            com.apple.android.music.download.controller.DownloadService$d r3 = com.apple.android.music.download.controller.a.f43027c
            if (r3 == 0) goto L55
            r3.c(r1)
            goto L5a
        L55:
            java.util.concurrent.ConcurrentLinkedQueue r3 = com.apple.android.music.download.controller.a.f43029e
            r3.add(r1)
        L5a:
            zh.m r1 = F9.o.x(r0)
            s8.d r3 = new s8.d
            r3.<init>(r2, r0, r4)
            Dh.e r4 = F9.o.e()
            r1.j(r3, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
