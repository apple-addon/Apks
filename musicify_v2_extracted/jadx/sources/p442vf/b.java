package p442vf;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import p365rf.x;
import p442vf.c;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<S extends p442vf.c> extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f77665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f77667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f77669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p442vf.a f77670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f77672h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f77673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RunnableC0856b f77674k;
    public final c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f77675x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinearProgressIndicator f77676a;

        public a(LinearProgressIndicator linearProgressIndicator) {
            this.f77676a = linearProgressIndicator;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinearProgressIndicator linearProgressIndicator = this.f77676a;
            if (linearProgressIndicator.f77669e > 0) {
                SystemClock.uptimeMillis();
            }
            linearProgressIndicator.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: vf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0856b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinearProgressIndicator f77677a;

        public RunnableC0856b(LinearProgressIndicator linearProgressIndicator) {
            this.f77677a = linearProgressIndicator;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinearProgressIndicator linearProgressIndicator = this.f77677a;
            ((g) linearProgressIndicator.getCurrentDrawable()).c(false, false, true);
            if (linearProgressIndicator.getProgressDrawable() == null || !linearProgressIndicator.getProgressDrawable().isVisible()) {
                if (linearProgressIndicator.getIndeterminateDrawable() == null || !linearProgressIndicator.getIndeterminateDrawable().isVisible()) {
                    linearProgressIndicator.setVisibility(4);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p451w5.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LinearProgressIndicator f77678b;

        public c(LinearProgressIndicator linearProgressIndicator) {
            this.f77678b = linearProgressIndicator;
        }

        @Override // p451w5.c
        public final void a(Drawable drawable) {
            LinearProgressIndicator linearProgressIndicator = this.f77678b;
            linearProgressIndicator.setIndeterminate(false);
            linearProgressIndicator.a(linearProgressIndicator.f77666b, linearProgressIndicator.f77667c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends p451w5.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LinearProgressIndicator f77679b;

        public d(LinearProgressIndicator linearProgressIndicator) {
            this.f77679b = linearProgressIndicator;
        }

        @Override // p451w5.c
        public final void a(Drawable drawable) {
            LinearProgressIndicator linearProgressIndicator = this.f77679b;
            if (linearProgressIndicator.f77671g) {
                return;
            }
            linearProgressIndicator.setVisibility(linearProgressIndicator.f77672h);
        }
    }

    public b(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, i10);
        this.f77671g = false;
        this.f77672h = 4;
        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) this;
        this.f77673j = new a(linearProgressIndicator);
        this.f77674k = new RunnableC0856b(linearProgressIndicator);
        this.l = new c(linearProgressIndicator);
        this.f77675x = new d(linearProgressIndicator);
        Context context2 = getContext();
        q qVar = new q();
        qVar.f77682c = new int[0];
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        int[] iArr = We.a.f25035d;
        x.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        x.b(context2, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        qVar.f77680a = p480xf.c.c(context2, typedArrayObtainStyledAttributes, 9, dimensionPixelSize);
        qVar.f77681b = Math.min(p480xf.c.c(context2, typedArrayObtainStyledAttributes, 8, 0), qVar.f77680a / 2);
        qVar.f77684e = typedArrayObtainStyledAttributes.getInt(5, 0);
        qVar.f77685f = typedArrayObtainStyledAttributes.getInt(1, 0);
        qVar.f77686g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            qVar.f77682c = new int[]{F2.a.f(context2, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            qVar.f77682c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context2.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            qVar.f77682c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            qVar.f77683d = typedArrayObtainStyledAttributes.getColor(7, -1);
        } else {
            qVar.f77683d = qVar.f77682c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f10 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            qVar.f77683d = F2.a.d(qVar.f77683d, (int) (f10 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        int[] iArr2 = We.a.w;
        x.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        x.b(context2, attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        qVar.f77739h = typedArrayObtainStyledAttributes3.getInt(0, 1);
        qVar.f77740i = typedArrayObtainStyledAttributes3.getInt(1, 0);
        qVar.f77742k = Math.min(typedArrayObtainStyledAttributes3.getDimensionPixelSize(2, 0), qVar.f77680a);
        typedArrayObtainStyledAttributes3.recycle();
        qVar.a();
        qVar.f77741j = qVar.f77740i == 1;
        this.f77665a = qVar;
        x.a(context2, attributeSet, i10, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        x.b(context2, attributeSet, iArr, i10, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, i10, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        typedArrayObtainStyledAttributes4.getInt(6, -1);
        this.f77669e = Math.min(typedArrayObtainStyledAttributes4.getInt(4, -1), ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        typedArrayObtainStyledAttributes4.recycle();
        this.f77670f = new p442vf.a();
        this.f77668d = true;
    }

    private h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f77712x;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f77691x;
    }

    public void a(int i10, boolean z10) {
        if (!isIndeterminate()) {
            super.setProgress(i10);
            if (getProgressDrawable() == null || z10) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f77666b = i10;
            this.f77667c = z10;
            this.f77671g = true;
            if (getIndeterminateDrawable().isVisible()) {
                p442vf.a aVar = this.f77670f;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().f77713y.d();
                    return;
                }
            }
            this.l.a(getIndeterminateDrawable());
        }
    }

    public final boolean b() {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f77665a.f77685f;
    }

    public int[] getIndicatorColor() {
        return this.f77665a.f77682c;
    }

    public int getIndicatorTrackGapSize() {
        return this.f77665a.f77686g;
    }

    public int getShowAnimationBehavior() {
        return this.f77665a.f77684e;
    }

    public int getTrackColor() {
        return this.f77665a.f77683d;
    }

    public int getTrackCornerRadius() {
        return this.f77665a.f77681b;
    }

    public int getTrackThickness() {
        return this.f77665a.f77680a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f77713y.c(this.l);
        }
        p442vf.d<S> progressDrawable = getProgressDrawable();
        d dVar = this.f77675x;
        if (progressDrawable != null) {
            p442vf.d<S> progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f77700f == null) {
                progressDrawable2.f77700f = new ArrayList();
            }
            if (!progressDrawable2.f77700f.contains(dVar)) {
                progressDrawable2.f77700f.add(dVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            j<S> indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f77700f == null) {
                indeterminateDrawable.f77700f = new ArrayList();
            }
            if (!indeterminateDrawable.f77700f.contains(dVar)) {
                indeterminateDrawable.f77700f.add(dVar);
            }
        }
        if (b()) {
            if (this.f77669e > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f77674k);
        removeCallbacks(this.f77673j);
        ((g) getCurrentDrawable()).c(false, false, false);
        j<S> indeterminateDrawable = getIndeterminateDrawable();
        d dVar = this.f77675x;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().e(dVar);
            getIndeterminateDrawable().f77713y.f();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().e(dVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i10, int i11) {
        try {
            h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i10), ((q) ((k) currentDrawingDelegate).f77705a).f77680a < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i11) : ((q) ((k) currentDrawingDelegate).f77705a).f77680a + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        boolean z10 = i10 == 0;
        if (this.f77668d) {
            ((g) getCurrentDrawable()).c(b(), false, z10);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (this.f77668d) {
            ((g) getCurrentDrawable()).c(b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(p442vf.a aVar) {
        this.f77670f = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f77697c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f77697c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i10) {
        this.f77665a.f77685f = i10;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            g gVar = (g) getCurrentDrawable();
            if (gVar != null) {
                gVar.c(false, false, false);
            }
            super.setIndeterminate(z10);
            g gVar2 = (g) getCurrentDrawable();
            if (gVar2 != null) {
                gVar2.c(b(), false, false);
            }
            if ((gVar2 instanceof j) && b()) {
                ((j) gVar2).f77713y.e();
            }
            this.f77671g = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof j)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((g) drawable).c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{F2.a.f(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f77665a.f77682c = iArr;
        getIndeterminateDrawable().f77713y.b();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i10) {
        S s10 = this.f77665a;
        if (s10.f77686g != i10) {
            s10.f77686g = i10;
            s10.a();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        if (isIndeterminate()) {
            return;
        }
        a(i10, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof p442vf.d)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            p442vf.d dVar = (p442vf.d) drawable;
            dVar.c(false, false, false);
            super.setProgressDrawable(dVar);
            dVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i10) {
        this.f77665a.f77684e = i10;
        invalidate();
    }

    public void setTrackColor(int i10) {
        S s10 = this.f77665a;
        if (s10.f77683d != i10) {
            s10.f77683d = i10;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i10) {
        S s10 = this.f77665a;
        if (s10.f77681b != i10) {
            s10.f77681b = Math.min(i10, s10.f77680a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i10) {
        S s10 = this.f77665a;
        if (s10.f77680a != i10) {
            s10.f77680a = i10;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i10) {
        if (i10 != 0 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f77672h = i10;
    }

    @Override // android.widget.ProgressBar
    public j<S> getIndeterminateDrawable() {
        return (j) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public p442vf.d<S> getProgressDrawable() {
        return (p442vf.d) super.getProgressDrawable();
    }
}
