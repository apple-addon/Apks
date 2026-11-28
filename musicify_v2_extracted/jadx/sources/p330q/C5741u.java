package p330q;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5741u extends SeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5742v f68872a;

    public C5741u(Context context) {
        this(context, null);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C5742v c5742v = this.f68872a;
        Drawable drawable = c5742v.f68874e;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        C5741u c5741u = c5742v.f68873d;
        if (drawable.setState(c5741u.getDrawableState())) {
            c5741u.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f68872a.f68874e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f68872a.d(canvas);
    }

    public C5741u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
    }

    public C5741u(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        S.a(this, getContext());
        C5742v c5742v = new C5742v(this);
        this.f68872a = c5742v;
        c5742v.a(attributeSet, i10);
    }
}
