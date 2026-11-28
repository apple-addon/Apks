package M8;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.apple.android.music.R;
import com.apple.android.music.common.PlayerSeekBar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PlayerSeekBar f12321a;

    public a(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        PlayerSeekBar playerSeekBar = this.f12321a;
        playerSeekBar.setPivotX(0.0f);
        playerSeekBar.setPivotY(0.0f);
        playerSeekBar.setRotation(-90.0f);
        int i14 = i13 - i11;
        playerSeekBar.layout(0, i14, i14, (i12 - i10) + i14);
    }

    @Override // android.view.View
    public final synchronized void onMeasure(int i10, int i11) {
        measureChild(this.f12321a, i11, i10);
        setMeasuredDimension(this.f12321a.getMeasuredHeightAndState(), this.f12321a.getMeasuredWidthAndState());
    }

    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.f12321a.setOnSeekBarChangeListener(onSeekBarChangeListener);
    }

    public void setProgress(int i10) {
        this.f12321a.setProgress(i10);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        PlayerSeekBar playerSeekBar = new PlayerSeekBar(context, attributeSet, i10);
        this.f12321a = playerSeekBar;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.band_level_seek_bar_padding);
        int i11 = dimensionPixelSize / 2;
        playerSeekBar.setPadding(i11, dimensionPixelSize, i11, dimensionPixelSize);
        addView(playerSeekBar);
    }
}
