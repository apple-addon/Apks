package M8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.PlayerSeekBar f12321a;

    public a(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public a(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public a(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            com.apple.android.music.common.PlayerSeekBar r0 = new com.apple.android.music.common.PlayerSeekBar
            r0.<init>(r2, r3, r4)
            r1.f12321a = r0
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2131165303(0x7f070077, float:1.794482E38)
            int r2 = r2.getDimensionPixelSize(r3)
            int r3 = r2 / 2
            r0.setPadding(r3, r2, r3, r2)
            r1.addView(r0)
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            com.apple.android.music.common.PlayerSeekBar r0 = r0.f12321a
            r1 = 0
            r0.setPivotX(r1)
            r0.setPivotY(r1)
            r1 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r0.setRotation(r1)
            int r5 = r5 - r3
            int r4 = r4 - r2
            r1 = 0
            int r4 = r4 + r5
            r0.layout(r1, r5, r5, r4)
            return
    }

    @Override // android.view.View
    public final synchronized void onMeasure(int r2, int r3) {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.common.PlayerSeekBar r0 = r1.f12321a     // Catch: java.lang.Throwable -> L17
            r1.measureChild(r0, r3, r2)     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.common.PlayerSeekBar r2 = r1.f12321a     // Catch: java.lang.Throwable -> L17
            int r2 = r2.getMeasuredHeightAndState()     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.common.PlayerSeekBar r3 = r1.f12321a     // Catch: java.lang.Throwable -> L17
            int r3 = r3.getMeasuredWidthAndState()     // Catch: java.lang.Throwable -> L17
            r1.setMeasuredDimension(r2, r3)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            return
        L17:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r2
    }

    public void setOnSeekBarChangeListener(android.widget.SeekBar.OnSeekBarChangeListener r1) {
            r0 = this;
            com.apple.android.music.common.PlayerSeekBar r0 = r0.f12321a
            r0.setOnSeekBarChangeListener(r1)
            return
    }

    public void setProgress(int r1) {
            r0 = this;
            com.apple.android.music.common.PlayerSeekBar r0 = r0.f12321a
            r0.setProgress(r1)
            return
    }
}
