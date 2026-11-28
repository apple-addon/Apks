package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class I8 extends p338q8.G0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f70159b = 0;

    public static android.graphics.drawable.Drawable H(android.content.Context r2, com.apple.android.music.model.CollectionItemView r3) {
            boolean r3 = J(r3)
            if (r3 != 0) goto Lc
            boolean r3 = r2 instanceof com.apple.android.music.settings.activity.ManageDownloadedContentActivity
            if (r3 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            android.content.res.Resources$Theme r3 = r2.getTheme()
            r0 = 2130969811(0x7f0404d3, float:1.7548314E38)
            int[] r0 = new int[]{r0}
            r1 = 2132082706(0x7f150012, float:1.9805534E38)
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r1, r0)
            r0 = 0
            int r0 = r3.getResourceId(r0, r0)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r0)
            r3.recycle()
            return r2
    }

    public static int I(com.apple.android.music.model.CollectionItemView r0) {
            if (r0 == 0) goto La
            java.lang.String r0 = r0.getSubTitle()
            if (r0 != 0) goto La
            r0 = 2
            return r0
        La:
            r0 = 1
            return r0
    }

    public static boolean J(com.apple.android.music.model.CollectionItemView r3) {
            int r0 = r3.getContentType()
            r1 = 1
            if (r0 == r1) goto L2e
            int r0 = r3.getContentType()
            r2 = 27
            if (r0 == r2) goto L2e
            int r0 = r3.getContentType()
            r2 = 30
            if (r0 == r2) goto L2e
            int r0 = r3.getContentType()
            r2 = 2
            if (r0 == r2) goto L2e
            int r0 = r3.getContentType()
            r2 = 31
            if (r0 == r2) goto L2e
            int r3 = r3.getContentType()
            if (r3 != 0) goto L2d
            goto L2e
        L2d:
            return r1
        L2e:
            r3 = 0
            return r3
    }

    public static void y(android.view.View r1, float r2) {
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r2 = (int) r2
            r0.setMarginEnd(r2)
            r1.setLayoutParams(r0)
            return
    }

    public static void z(android.view.View r1, float r2) {
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r2 = (int) r2
            r0.setMarginStart(r2)
            r1.setLayoutParams(r0)
            return
    }
}
