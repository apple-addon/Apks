package androidx.browser.browseractions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public class BrowserActionsFallbackMenuView extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29862b;

    public BrowserActionsFallbackMenuView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131165312(0x7f070080, float:1.7944838E38)
            int r1 = r1.getDimensionPixelOffset(r2)
            r0.f29861a = r1
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131165311(0x7f07007f, float:1.7944836E38)
            int r1 = r1.getDimensionPixelOffset(r2)
            r0.f29862b = r1
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            android.content.res.Resources r2 = r1.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            int r0 = r1.f29861a
            int r0 = r0 * 2
            int r2 = r2 - r0
            int r0 = r1.f29862b
            int r2 = java.lang.Math.min(r2, r0)
            r0 = 1073741824(0x40000000, float:2.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            super.onMeasure(r2, r3)
            return
    }
}
