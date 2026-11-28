package p821q;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21721s extends RatingBar {

    /* JADX INFO: renamed from: a */
    public final C21720r f70566a;

    public C21721s(Context context) {
        this(context, null);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        Bitmap bitmap = this.f70566a.f70565b;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i10, 0), getMeasuredHeight());
        }
    }

    public C21721s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.ratingBarStyle);
    }

    public C21721s(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21690S.m28373a(this, getContext());
        C21720r c21720r = new C21720r(this);
        this.f70566a = c21720r;
        c21720r.mo28424a(attributeSet, i10);
    }
}
