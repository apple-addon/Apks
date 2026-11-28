package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomMediaRouteButton extends androidx.mediarouter.app.c {
    private static final java.lang.String TAG = "CustomMediaRouteButton";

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

    public CustomMediaRouteButton(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public CustomMediaRouteButton(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public CustomMediaRouteButton(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    private void showCastControllerDialog(p212k.d r1) {
            r0 = this;
            r0 = 2131362259(0x7f0a01d3, float:1.8344294E38)
            M9.p.a(r1, r0)
            return
    }

    private void showDevicePickerDialog(p212k.d r2) {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton$ThemeableMediaRouterChooserDialogFragment r0 = new com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton$ThemeableMediaRouterChooserDialogFragment
            r0.<init>()
            N4.l r1 = r1.getRouteSelector()
            r0.setRouteSelector(r1)
            androidx.fragment.app.H r1 = r2.M()
            java.lang.String r2 = "MediaRouteChooserDialog"
            r0.show(r1, r2)
            return
    }

    @Override // androidx.mediarouter.app.c
    public boolean showDialog() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            boolean r1 = r0 instanceof android.view.ContextThemeWrapper
            if (r1 == 0) goto Le
            android.view.ContextThemeWrapper r0 = (android.view.ContextThemeWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
        Le:
            boolean r1 = r0 instanceof p289o.d
            if (r1 == 0) goto L18
            o.d r0 = (p289o.d) r0
            android.content.Context r0 = r0.getBaseContext()
        L18:
            boolean r1 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto L31
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            boolean r1 = r0.tryConnectToCast()
            if (r1 == 0) goto L31
            boolean r1 = r0.f41172x0
            if (r1 == 0) goto L2c
            r2.showCastControllerDialog(r0)
            goto L2f
        L2c:
            r2.showDevicePickerDialog(r0)
        L2f:
            r2 = 1
            return r2
        L31:
            r2 = 0
            return r2
    }
}
