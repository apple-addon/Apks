package com.apple.android.music.widget.nowplaying;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewTitle$delegate", "Lz0/t0;", "getPreviewTitle", "()Ljava/lang/String;", "setPreviewTitle", "(Ljava/lang/String;)V", "previewTitle", "previewSubtitle$delegate", "getPreviewSubtitle", "setPreviewSubtitle", "previewSubtitle", "previewArtworkUrl$delegate", "getPreviewArtworkUrl", "setPreviewArtworkUrl", "previewArtworkUrl", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleMusicWidgetConfigViewModel extends com.apple.android.music.widget.WidgetConfigViewModel {
    public static final int $stable = 0;
    private final p506z0.InterfaceC7000t0 previewArtworkUrl$delegate;
    private final p506z0.InterfaceC7000t0 previewSubtitle$delegate;
    private final p506z0.InterfaceC7000t0 previewTitle$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel f51645a;

        public a(com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f51645a = r1
                return
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(J4.C1483x r4) {
                r3 = this;
                java.lang.String r0 = "mediaBrowser"
                kotlin.jvm.internal.l.g(r4, r0)
                z3.w r4 = r4.c()
                if (r4 == 0) goto L4c
                z3.y r4 = r4.f86992d
                if (r4 != 0) goto L10
                goto L4c
            L10:
                r0 = 0
                java.lang.CharSequence r1 = r4.f87170b
                if (r1 == 0) goto L1a
                java.lang.String r1 = r1.toString()
                goto L1b
            L1a:
                r1 = r0
            L1b:
                java.lang.CharSequence r2 = r4.f87169a
                if (r2 == 0) goto L25
                java.lang.String r2 = r2.toString()
                if (r2 != 0) goto L27
            L25:
                java.lang.String r2 = ""
            L27:
                com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r3 = r3.f51645a
                com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel.access$setPreviewTitle(r3, r2)
                if (r1 == 0) goto L34
                int r2 = r1.length()
                if (r2 != 0) goto L3e
            L34:
                java.lang.CharSequence r1 = r4.f87174f
                if (r1 == 0) goto L3d
                java.lang.String r1 = r1.toString()
                goto L3e
            L3d:
                r1 = r0
            L3e:
                com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel.access$setPreviewSubtitle(r3, r1)
                android.net.Uri r4 = r4.f87181n
                if (r4 == 0) goto L49
                java.lang.String r0 = r4.toString()
            L49:
                com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel.access$setPreviewArtworkUrl(r3, r0)
            L4c:
                return
        }
    }

    public AppleMusicWidgetConfigViewModel(android.app.Application r2, androidx.lifecycle.SavedStateHandle r3) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            java.lang.String r2 = ""
            z0.C0 r2 = C4.f.h(r2)
            r1.previewTitle$delegate = r2
            r2 = 0
            z0.C0 r3 = C4.f.h(r2)
            r1.previewSubtitle$delegate = r3
            z0.C0 r2 = C4.f.h(r2)
            r1.previewArtworkUrl$delegate = r2
            return
    }

    public static final /* synthetic */ void access$setPreviewArtworkUrl(com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r0, java.lang.String r1) {
            r0.setPreviewArtworkUrl(r1)
            return
    }

    public static final /* synthetic */ void access$setPreviewSubtitle(com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r0, java.lang.String r1) {
            r0.setPreviewSubtitle(r1)
            return
    }

    public static final /* synthetic */ void access$setPreviewTitle(com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r0, java.lang.String r1) {
            r0.setPreviewTitle(r1)
            return
    }

    private final void setPreviewArtworkUrl(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewArtworkUrl$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewSubtitle(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewSubtitle$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewTitle(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewTitle$delegate
            r0.setValue(r1)
            return
    }

    public final java.lang.String getPreviewArtworkUrl() {
            r0 = this;
            z0.t0 r0 = r0.previewArtworkUrl$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.lang.String getPreviewSubtitle() {
            r0 = this;
            z0.t0 r0 = r0.previewSubtitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.lang.String getPreviewTitle() {
            r0 = this;
            z0.t0 r0 = r0.previewTitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public java.lang.Object loadPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            r2 = 1
            r1.setPreviewReady(r2)
            ia.a r2 = p182ia.a.f59741a
            com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel$a r0 = new com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel$a
            r0.<init>(r1)
            r2.getClass()
            p182ia.a.c(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
