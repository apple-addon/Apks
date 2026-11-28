package androidx.media3.ui;

import L4.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f32062d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f32063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f32064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32065c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f32066a;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f32066a = false;
            int i10 = AspectRatioFrameLayout.f32062d;
            AspectRatioFrameLayout.this.getClass();
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public int getResizeMode() {
        return this.f32065c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        float f10;
        float f11;
        super.onMeasure(i10, i11);
        if (this.f32064b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = (this.f32064b / (f12 / f13)) - 1.0f;
        float fAbs = Math.abs(f14);
        b bVar = this.f32063a;
        if (fAbs <= 0.01f) {
            if (bVar.f32066a) {
                return;
            }
            bVar.f32066a = true;
            AspectRatioFrameLayout.this.post(bVar);
            return;
        }
        int i12 = this.f32065c;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f10 = this.f32064b;
                } else if (i12 == 4) {
                    if (f14 > 0.0f) {
                        f10 = this.f32064b;
                    } else {
                        f11 = this.f32064b;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f32064b;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f14 > 0.0f) {
            f11 = this.f32064b;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f32064b;
            measuredWidth = (int) (f13 * f10);
        }
        if (!bVar.f32066a) {
            bVar.f32066a = true;
            AspectRatioFrameLayout.this.post(bVar);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(measuredHeight, C.BUFFER_FLAG_ENCRYPTED));
    }

    public void setAspectRatio(float f10) {
        if (this.f32064b != f10) {
            this.f32064b = f10;
            requestLayout();
        }
    }

    public void setResizeMode(int i10) {
        if (this.f32065c != i10) {
            this.f32065c = i10;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32065c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, i.f11579a, 0, 0);
            try {
                this.f32065c = typedArrayObtainStyledAttributes.getInt(0, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.f32063a = new b();
    }

    public void setAspectRatioListener(a aVar) {
    }
}
