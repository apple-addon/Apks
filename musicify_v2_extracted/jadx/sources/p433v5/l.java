package p433v5;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class l extends ViewGroup {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f77319g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f77320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f77321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f77322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f77323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Matrix f77324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f77325f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view;
            l lVar = l.this;
            lVar.postInvalidateOnAnimation();
            ViewGroup viewGroup = lVar.f77320a;
            if (viewGroup == null || (view = lVar.f77321b) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            lVar.f77320a.postInvalidateOnAnimation();
            lVar.f77320a = null;
            lVar.f77321b = null;
            return true;
        }
    }

    public l(View view) {
        super(view.getContext());
        this.f77325f = new a();
        this.f77322c = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.f77322c;
        view.setTag(R.id.ghost_view, this);
        view.getViewTreeObserver().addOnPreDrawListener(this.f77325f);
        x.a aVar = x.f77392a;
        view.setTransitionVisibility(4);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view = this.f77322c;
        view.getViewTreeObserver().removeOnPreDrawListener(this.f77325f);
        x.a aVar = x.f77392a;
        view.setTransitionVisibility(0);
        view.setTag(R.id.ghost_view, null);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.enableZ();
        canvas.setMatrix(this.f77324e);
        x.a aVar = x.f77392a;
        View view = this.f77322c;
        view.setTransitionVisibility(0);
        view.invalidate();
        view.setTransitionVisibility(4);
        drawChild(canvas, view, getDrawingTime());
        canvas.disableZ();
    }

    @Override // android.view.View
    public final void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f77322c;
        if (((l) view.getTag(R.id.ghost_view)) == this) {
            int i11 = i10 == 0 ? 4 : 0;
            x.a aVar = x.f77392a;
            view.setTransitionVisibility(i11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
