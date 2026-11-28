package p821q;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21723u extends SeekBar {

    /* JADX INFO: renamed from: a */
    public final C21724v f70567a;

    public C21723u(Context context) {
        this(context, null);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C21724v c21724v = this.f70567a;
        Drawable drawable = c21724v.f70569e;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        C21723u c21723u = c21724v.f70568d;
        if (drawable.setState(c21723u.getDrawableState())) {
            c21723u.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f70567a.f70569e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f70567a.m28429d(canvas);
    }

    public C21723u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
    }

    public C21723u(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21690S.m28373a(this, getContext());
        C21724v c21724v = new C21724v(this);
        this.f70567a = c21724v;
        c21724v.mo28424a(attributeSet, i10);
    }
}
