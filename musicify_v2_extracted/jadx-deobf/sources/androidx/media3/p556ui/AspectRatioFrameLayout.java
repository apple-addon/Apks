package androidx.media3.p556ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.C16311C;
import p238L4.C3467i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f32542d = 0;

    /* JADX INFO: renamed from: a */
    public final RunnableC9237b f32543a;

    /* JADX INFO: renamed from: b */
    public float f32544b;

    /* JADX INFO: renamed from: c */
    public int f32545c;

    /* JADX INFO: renamed from: androidx.media3.ui.AspectRatioFrameLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9236a {
    }

    /* JADX INFO: renamed from: androidx.media3.ui.AspectRatioFrameLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class RunnableC9237b implements Runnable {

        /* JADX INFO: renamed from: a */
        public boolean f32546a;

        public RunnableC9237b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f32546a = false;
            int i10 = AspectRatioFrameLayout.f32542d;
            AspectRatioFrameLayout.this.getClass();
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.f32545c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f32544b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = (this.f32544b / (f12 / f13)) - 1.0f;
        float fAbs = Math.abs(f14);
        RunnableC9237b runnableC9237b = this.f32543a;
        if (fAbs <= 0.01f) {
            if (runnableC9237b.f32546a) {
                return;
            }
            runnableC9237b.f32546a = true;
            AspectRatioFrameLayout.this.post(runnableC9237b);
            return;
        }
        int i12 = this.f32545c;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.f32544b;
                } else if (i12 == 4) {
                    if (f14 > 0.0f) {
                        f10 = this.f32544b;
                    } else {
                        f11 = this.f32544b;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f32544b;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f14 > 0.0f) {
            f11 = this.f32544b;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f32544b;
            measuredWidth = (int) (f13 * f10);
        }
        if (!runnableC9237b.f32546a) {
            runnableC9237b.f32546a = true;
            AspectRatioFrameLayout.this.post(runnableC9237b);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(measuredHeight, C16311C.BUFFER_FLAG_ENCRYPTED));
    }

    public void setAspectRatio(float f10) {
        if (this.f32544b != f10) {
            this.f32544b = f10;
            requestLayout();
        }
    }

    public void setResizeMode(int i10) {
        if (this.f32545c != i10) {
            this.f32545c = i10;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32545c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C3467i.f11711a, 0, 0);
            try {
                this.f32545c = typedArrayObtainStyledAttributes.getInt(0, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.f32543a = new RunnableC9237b();
    }

    public void setAspectRatioListener(InterfaceC9236a interfaceC9236a) {
    }
}
