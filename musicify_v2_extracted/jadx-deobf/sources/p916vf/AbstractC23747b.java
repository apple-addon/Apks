package p916vf;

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
import p111F2.C1236a;
import p186If.C2395a;
import p472We.C7477a;
import p855rf.C22984x;
import p916vf.AbstractC23748c;
import p925w5.AbstractC24314c;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;

/* JADX INFO: renamed from: vf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23747b<S extends AbstractC23748c> extends ProgressBar {

    /* JADX INFO: renamed from: a */
    public final S f79424a;

    /* JADX INFO: renamed from: b */
    public int f79425b;

    /* JADX INFO: renamed from: c */
    public boolean f79426c;

    /* JADX INFO: renamed from: d */
    public final boolean f79427d;

    /* JADX INFO: renamed from: e */
    public final int f79428e;

    /* JADX INFO: renamed from: f */
    public C23746a f79429f;

    /* JADX INFO: renamed from: g */
    public boolean f79430g;

    /* JADX INFO: renamed from: h */
    public int f79431h;

    /* JADX INFO: renamed from: j */
    public final a f79432j;

    /* JADX INFO: renamed from: k */
    public final b f79433k;

    /* JADX INFO: renamed from: l */
    public final c f79434l;

    /* JADX INFO: renamed from: x */
    public final d f79435x;

    /* JADX INFO: renamed from: vf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LinearProgressIndicator f79436a;

        public a(LinearProgressIndicator linearProgressIndicator) {
            this.f79436a = linearProgressIndicator;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinearProgressIndicator linearProgressIndicator = this.f79436a;
            if (linearProgressIndicator.f79428e > 0) {
                SystemClock.uptimeMillis();
            }
            linearProgressIndicator.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: vf.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LinearProgressIndicator f79437a;

        public b(LinearProgressIndicator linearProgressIndicator) {
            this.f79437a = linearProgressIndicator;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinearProgressIndicator linearProgressIndicator = this.f79437a;
            ((AbstractC23752g) linearProgressIndicator.getCurrentDrawable()).m30104c(false, false, true);
            if (linearProgressIndicator.getProgressDrawable() == null || !linearProgressIndicator.getProgressDrawable().isVisible()) {
                if (linearProgressIndicator.getIndeterminateDrawable() == null || !linearProgressIndicator.getIndeterminateDrawable().isVisible()) {
                    linearProgressIndicator.setVisibility(4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractC24314c {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LinearProgressIndicator f79438b;

        public c(LinearProgressIndicator linearProgressIndicator) {
            this.f79438b = linearProgressIndicator;
        }

        @Override // p925w5.AbstractC24314c
        /* JADX INFO: renamed from: a */
        public final void mo15404a(Drawable drawable) {
            LinearProgressIndicator linearProgressIndicator = this.f79438b;
            linearProgressIndicator.setIndeterminate(false);
            linearProgressIndicator.mo22450a(linearProgressIndicator.f79425b, linearProgressIndicator.f79426c);
        }
    }

    /* JADX INFO: renamed from: vf.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AbstractC24314c {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LinearProgressIndicator f79439b;

        public d(LinearProgressIndicator linearProgressIndicator) {
            this.f79439b = linearProgressIndicator;
        }

        @Override // p925w5.AbstractC24314c
        /* JADX INFO: renamed from: a */
        public final void mo15404a(Drawable drawable) {
            LinearProgressIndicator linearProgressIndicator = this.f79439b;
            if (linearProgressIndicator.f79430g) {
                return;
            }
            linearProgressIndicator.setVisibility(linearProgressIndicator.f79431h);
        }
    }

    public AbstractC23747b(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, i10);
        this.f79430g = false;
        this.f79431h = 4;
        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) this;
        this.f79432j = new a(linearProgressIndicator);
        this.f79433k = new b(linearProgressIndicator);
        this.f79434l = new c(linearProgressIndicator);
        this.f79435x = new d(linearProgressIndicator);
        Context context2 = getContext();
        C23762q c23762q = new C23762q();
        c23762q.f79442c = new int[0];
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        int[] iArr = C7477a.f25370d;
        C22984x.m29315a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        C22984x.m29316b(context2, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        c23762q.f79440a = C25116c.m31234c(context2, typedArrayObtainStyledAttributes, 9, dimensionPixelSize);
        c23762q.f79441b = Math.min(C25116c.m31234c(context2, typedArrayObtainStyledAttributes, 8, 0), c23762q.f79440a / 2);
        c23762q.f79444e = typedArrayObtainStyledAttributes.getInt(5, 0);
        c23762q.f79445f = typedArrayObtainStyledAttributes.getInt(1, 0);
        c23762q.f79446g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            c23762q.f79442c = new int[]{C1236a.m2154f(context2, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            c23762q.f79442c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context2.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            c23762q.f79442c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            c23762q.f79443d = typedArrayObtainStyledAttributes.getColor(7, -1);
        } else {
            c23762q.f79443d = c23762q.f79442c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f10 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            c23762q.f79443d = C1236a.m2152d(c23762q.f79443d, (int) (f10 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        int[] iArr2 = C7477a.f25389w;
        C22984x.m29315a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        C22984x.m29316b(context2, attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        c23762q.f79501h = typedArrayObtainStyledAttributes3.getInt(0, 1);
        c23762q.f79502i = typedArrayObtainStyledAttributes3.getInt(1, 0);
        c23762q.f79504k = Math.min(typedArrayObtainStyledAttributes3.getDimensionPixelSize(2, 0), c23762q.f79440a);
        typedArrayObtainStyledAttributes3.recycle();
        c23762q.mo30100a();
        c23762q.f79503j = c23762q.f79502i == 1;
        this.f79424a = c23762q;
        C22984x.m29315a(context2, attributeSet, i10, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        C22984x.m29316b(context2, attributeSet, iArr, i10, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, i10, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        typedArrayObtainStyledAttributes4.getInt(6, -1);
        this.f79428e = Math.min(typedArrayObtainStyledAttributes4.getInt(4, -1), ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        typedArrayObtainStyledAttributes4.recycle();
        this.f79429f = new C23746a();
        this.f79427d = true;
    }

    private AbstractC23753h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f79473x;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f79451x;
    }

    /* JADX INFO: renamed from: a */
    public void mo22450a(int i10, boolean z10) {
        if (!isIndeterminate()) {
            super.setProgress(i10);
            if (getProgressDrawable() == null || z10) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f79425b = i10;
            this.f79426c = z10;
            this.f79430g = true;
            if (getIndeterminateDrawable().isVisible()) {
                C23746a c23746a = this.f79429f;
                ContentResolver contentResolver = getContext().getContentResolver();
                c23746a.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().f79474y.mo30110d();
                    return;
                }
            }
            this.f79434l.mo15404a(getIndeterminateDrawable());
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m30099b() {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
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
        return this.f79424a.f79445f;
    }

    public int[] getIndicatorColor() {
        return this.f79424a.f79442c;
    }

    public int getIndicatorTrackGapSize() {
        return this.f79424a.f79446g;
    }

    public int getShowAnimationBehavior() {
        return this.f79424a.f79444e;
    }

    public int getTrackColor() {
        return this.f79424a.f79443d;
    }

    public int getTrackCornerRadius() {
        return this.f79424a.f79441b;
    }

    public int getTrackThickness() {
        return this.f79424a.f79440a;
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
            getIndeterminateDrawable().f79474y.mo30109c(this.f79434l);
        }
        C23749d<S> progressDrawable = getProgressDrawable();
        d dVar = this.f79435x;
        if (progressDrawable != null) {
            C23749d<S> progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f79461f == null) {
                progressDrawable2.f79461f = new ArrayList();
            }
            if (!progressDrawable2.f79461f.contains(dVar)) {
                progressDrawable2.f79461f.add(dVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            C23755j<S> indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f79461f == null) {
                indeterminateDrawable.f79461f = new ArrayList();
            }
            if (!indeterminateDrawable.f79461f.contains(dVar)) {
                indeterminateDrawable.f79461f.add(dVar);
            }
        }
        if (m30099b()) {
            if (this.f79428e > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f79433k);
        removeCallbacks(this.f79432j);
        ((AbstractC23752g) getCurrentDrawable()).m30104c(false, false, false);
        C23755j<S> indeterminateDrawable = getIndeterminateDrawable();
        d dVar = this.f79435x;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().m30105e(dVar);
            getIndeterminateDrawable().f79474y.mo30112f();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m30105e(dVar);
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
            AbstractC23753h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i10), ((C23762q) ((C23756k) currentDrawingDelegate).f79466a).f79440a < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i11) : ((C23762q) ((C23756k) currentDrawingDelegate).f79466a).f79440a + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        boolean z10 = i10 == 0;
        if (this.f79427d) {
            ((AbstractC23752g) getCurrentDrawable()).m30104c(m30099b(), false, z10);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (this.f79427d) {
            ((AbstractC23752g) getCurrentDrawable()).m30104c(m30099b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(C23746a c23746a) {
        this.f79429f = c23746a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f79458c = c23746a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f79458c = c23746a;
        }
    }

    public void setHideAnimationBehavior(int i10) {
        this.f79424a.f79445f = i10;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            AbstractC23752g abstractC23752g = (AbstractC23752g) getCurrentDrawable();
            if (abstractC23752g != null) {
                abstractC23752g.m30104c(false, false, false);
            }
            super.setIndeterminate(z10);
            AbstractC23752g abstractC23752g2 = (AbstractC23752g) getCurrentDrawable();
            if (abstractC23752g2 != null) {
                abstractC23752g2.m30104c(m30099b(), false, false);
            }
            if ((abstractC23752g2 instanceof C23755j) && m30099b()) {
                ((C23755j) abstractC23752g2).f79474y.mo30111e();
            }
            this.f79430g = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof C23755j)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((AbstractC23752g) drawable).m30104c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C1236a.m2154f(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f79424a.f79442c = iArr;
        getIndeterminateDrawable().f79474y.mo30108b();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i10) {
        S s10 = this.f79424a;
        if (s10.f79446g != i10) {
            s10.f79446g = i10;
            s10.mo30100a();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        if (isIndeterminate()) {
            return;
        }
        mo22450a(i10, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof C23749d)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            C23749d c23749d = (C23749d) drawable;
            c23749d.m30104c(false, false, false);
            super.setProgressDrawable(c23749d);
            c23749d.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i10) {
        this.f79424a.f79444e = i10;
        invalidate();
    }

    public void setTrackColor(int i10) {
        S s10 = this.f79424a;
        if (s10.f79443d != i10) {
            s10.f79443d = i10;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i10) {
        S s10 = this.f79424a;
        if (s10.f79441b != i10) {
            s10.f79441b = Math.min(i10, s10.f79440a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i10) {
        S s10 = this.f79424a;
        if (s10.f79440a != i10) {
            s10.f79440a = i10;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i10) {
        if (i10 != 0 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f79431h = i10;
    }

    @Override // android.widget.ProgressBar
    public C23755j<S> getIndeterminateDrawable() {
        return (C23755j) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public C23749d<S> getProgressDrawable() {
        return (C23749d) super.getProgressDrawable();
    }
}
