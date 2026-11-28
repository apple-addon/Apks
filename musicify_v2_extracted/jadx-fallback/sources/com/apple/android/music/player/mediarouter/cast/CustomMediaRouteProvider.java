package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomMediaRouteProvider extends androidx.mediarouter.app.b {

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouteControllerDialogFragment extends androidx.mediarouter.app.l {
        public ThemeableMediaRouteControllerDialogFragment() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.mediarouter.app.l
        public androidx.mediarouter.app.i onCreateControllerDialog(android.content.Context r1, android.os.Bundle r2) {
                r0 = this;
                androidx.mediarouter.app.i r0 = new androidx.mediarouter.app.i
                r2 = 2132082713(0x7f150019, float:1.9805548E38)
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouteDialogFactory extends androidx.mediarouter.app.m {
        public ThemeableMediaRouteDialogFactory() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.mediarouter.app.m
        public androidx.mediarouter.app.e onCreateChooserDialogFragment() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CustomMediaRouteProvider$ThemeableMediaRouterChooserDialogFragment r0 = new com.apple.android.music.player.mediarouter.cast.CustomMediaRouteProvider$ThemeableMediaRouterChooserDialogFragment
                r0.<init>()
                return r0
        }

        @Override // androidx.mediarouter.app.m
        public androidx.mediarouter.app.l onCreateControllerDialogFragment() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CustomMediaRouteProvider$ThemeableMediaRouteControllerDialogFragment r0 = new com.apple.android.music.player.mediarouter.cast.CustomMediaRouteProvider$ThemeableMediaRouteControllerDialogFragment
                r0.<init>()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouterChooserDialogFragment extends androidx.mediarouter.app.e {
        public ThemeableMediaRouterChooserDialogFragment() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.mediarouter.app.e
        public androidx.mediarouter.app.d onCreateChooserDialog(android.content.Context r1, android.os.Bundle r2) {
                r0 = this;
                androidx.mediarouter.app.d r0 = new androidx.mediarouter.app.d
                r2 = 2132082713(0x7f150019, float:1.9805548E38)
                r0.<init>(r1, r2)
                return r0
        }
    }

    public CustomMediaRouteProvider(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteProvider$ThemeableMediaRouteDialogFactory r1 = new com.apple.android.music.player.mediarouter.cast.CustomMediaRouteProvider$ThemeableMediaRouteDialogFactory
            r1.<init>()
            r0.setDialogFactory(r1)
            return
    }

    @Override // androidx.mediarouter.app.b, p468x2.AbstractC6758b
    public android.view.View onCreateActionView() {
            r0 = this;
            android.view.View r0 = super.onCreateActionView()
            return r0
    }

    @Override // androidx.mediarouter.app.b
    public androidx.mediarouter.app.c onCreateMediaRouteButton() {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r0 = new com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton
            android.content.Context r2 = r2.getContext()
            r0.<init>(r2)
            android.content.res.Resources r2 = r0.getResources()
            r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r2 = r2.getDimensionPixelSize(r1)
            r0.setPadding(r2, r2, r2, r2)
            return r0
    }
}
