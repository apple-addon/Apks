package p910v5;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.R;

/* JADX INFO: renamed from: v5.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class C23655l extends ViewGroup {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f79075g = 0;

    /* JADX INFO: renamed from: a */
    public ViewGroup f79076a;

    /* JADX INFO: renamed from: b */
    public View f79077b;

    /* JADX INFO: renamed from: c */
    public final View f79078c;

    /* JADX INFO: renamed from: d */
    public int f79079d;

    /* JADX INFO: renamed from: e */
    public Matrix f79080e;

    /* JADX INFO: renamed from: f */
    public final a f79081f;

    /* JADX INFO: renamed from: v5.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view;
            C23655l c23655l = C23655l.this;
            c23655l.postInvalidateOnAnimation();
            ViewGroup viewGroup = c23655l.f79076a;
            if (viewGroup == null || (view = c23655l.f79077b) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            c23655l.f79076a.postInvalidateOnAnimation();
            c23655l.f79076a = null;
            c23655l.f79077b = null;
            return true;
        }
    }

    public C23655l(View view) {
        super(view.getContext());
        this.f79081f = new a();
        this.f79078c = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.f79078c;
        view.setTag(R.id.ghost_view, this);
        view.getViewTreeObserver().addOnPreDrawListener(this.f79081f);
        C23667x.a aVar = C23667x.f79149a;
        view.setTransitionVisibility(4);
        if (view.getParent() != null) {
            ((View) view.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view = this.f79078c;
        view.getViewTreeObserver().removeOnPreDrawListener(this.f79081f);
        C23667x.a aVar = C23667x.f79149a;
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
        canvas.setMatrix(this.f79080e);
        C23667x.a aVar = C23667x.f79149a;
        View view = this.f79078c;
        view.setTransitionVisibility(0);
        view.invalidate();
        view.setTransitionVisibility(4);
        drawChild(canvas, view, getDrawingTime());
        canvas.disableZ();
    }

    @Override // android.view.View
    public final void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f79078c;
        if (((C23655l) view.getTag(R.id.ghost_view)) == this) {
            int i11 = i10 == 0 ? 4 : 0;
            C23667x.a aVar = C23667x.f79149a;
            view.setTransitionVisibility(i11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
