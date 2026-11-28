package com.google.android.material.snackbar;

import Bf.j;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p365rf.A;
import p365rf.x;
import p404tf.k;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f55034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f55035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f55036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewGroup f55037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f55038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f55039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SnackbarContentLayout f55040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f55041k;
    public d l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f55043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f55044o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f55045p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f55046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f55047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f55048s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f55049t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f55050u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AccessibilityManager f55051v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p293o3.b f55028x = Xe.b.f26356b;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final LinearInterpolator f55029y = Xe.b.f26355a;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p293o3.c f55030z = Xe.b.f26358d;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f55027B = {R.attr.snackbarStyle};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Handler f55026A = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f55042m = new b();
    public final c w = new c();

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final f f55052k;

        public Behavior() {
            f fVar = new f();
            this.f54321g = Math.min(Math.max(0.0f, 0.1f), 1.0f);
            this.f54322h = Math.min(Math.max(0.0f, 0.6f), 1.0f);
            this.f54319e = 0;
            this.f55052k = fVar;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            f fVar = this.f55052k;
            fVar.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    h.b().e(fVar.f55057a);
                }
            } else if (coordinatorLayout.l(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                h.b().d(fVar.f55057a);
            }
            return super.l(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public final boolean x(View view) {
            this.f55052k.getClass();
            return view instanceof g;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
            int i10 = message.what;
            int height = 0;
            if (i10 != 0) {
                if (i10 != 1) {
                    return false;
                }
                BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
                int i11 = message.arg1;
                AccessibilityManager accessibilityManager = baseTransientBottomBar.f55051v;
                if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
                    g gVar = baseTransientBottomBar.f55039i;
                    if (gVar.getVisibility() == 0) {
                        if (gVar.getAnimationMode() == 1) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat.setInterpolator(baseTransientBottomBar.f55034d);
                            valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.snackbar.a(baseTransientBottomBar));
                            valueAnimatorOfFloat.setDuration(baseTransientBottomBar.f55032b);
                            valueAnimatorOfFloat.addListener(new Df.a(baseTransientBottomBar, i11));
                            valueAnimatorOfFloat.start();
                            return true;
                        }
                        ValueAnimator valueAnimator = new ValueAnimator();
                        int height2 = gVar.getHeight();
                        ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        valueAnimator.setIntValues(0, height2);
                        valueAnimator.setInterpolator(baseTransientBottomBar.f55035e);
                        valueAnimator.setDuration(baseTransientBottomBar.f55033c);
                        valueAnimator.addListener(new Df.c(baseTransientBottomBar, i11));
                        valueAnimator.addUpdateListener(new com.google.android.material.snackbar.d(baseTransientBottomBar));
                        valueAnimator.start();
                        return true;
                    }
                }
                baseTransientBottomBar.e(i11);
                return true;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            g gVar2 = baseTransientBottomBar2.f55039i;
            if (gVar2.getParent() == null) {
                ViewGroup.LayoutParams layoutParams2 = gVar2.getLayoutParams();
                if (layoutParams2 instanceof CoordinatorLayout.f) {
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams2;
                    Behavior behavior = new Behavior();
                    f fVar2 = behavior.f55052k;
                    fVar2.getClass();
                    fVar2.f55057a = baseTransientBottomBar2.w;
                    behavior.f54316b = new com.google.android.material.snackbar.f(baseTransientBottomBar2);
                    fVar.b(behavior);
                    if (baseTransientBottomBar2.d() == null) {
                        fVar.f30465g = 80;
                    }
                }
                gVar2.l = true;
                ViewGroup viewGroup = baseTransientBottomBar2.f55037g;
                viewGroup.addView(gVar2);
                gVar2.l = false;
                if (baseTransientBottomBar2.d() != null) {
                    int[] iArr = new int[2];
                    baseTransientBottomBar2.d().getLocationOnScreen(iArr);
                    int i12 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    height = (viewGroup.getHeight() + iArr2[1]) - i12;
                }
                baseTransientBottomBar2.f55046q = height;
                baseTransientBottomBar2.j();
                gVar2.setVisibility(4);
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (gVar2.isLaidOut()) {
                baseTransientBottomBar2.i();
                return true;
            }
            baseTransientBottomBar2.f55049t = true;
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f55039i != null) {
                int iHeight = ((WindowManager) baseTransientBottomBar.f55038h.getSystemService("window")).getCurrentWindowMetrics().getBounds().height();
                int[] iArr = new int[2];
                g gVar = baseTransientBottomBar.f55039i;
                gVar.getLocationInWindow(iArr);
                int height = (iHeight - (gVar.getHeight() + iArr[1])) + ((int) gVar.getTranslationY());
                int i10 = baseTransientBottomBar.f55047r;
                if (height >= i10) {
                    baseTransientBottomBar.f55048s = i10;
                    return;
                }
                ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    p293o3.b bVar = BaseTransientBottomBar.f55028x;
                    return;
                }
                int i11 = baseTransientBottomBar.f55047r;
                baseTransientBottomBar.f55048s = i11;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (i11 - height) + marginLayoutParams.bottomMargin;
                gVar.requestLayout();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements h.b {
        public c() {
        }

        @Override // com.google.android.material.snackbar.h.b
        public final void a() {
            Handler handler = BaseTransientBottomBar.f55026A;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.h.b
        public final void b(int i10) {
            Handler handler = BaseTransientBottomBar.f55026A;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<BaseTransientBottomBar> f55055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<View> f55056b;

        public d(BaseTransientBottomBar baseTransientBottomBar, View view) {
            this.f55055a = new WeakReference<>(baseTransientBottomBar);
            this.f55056b = new WeakReference<>(view);
        }

        public final void a() {
            WeakReference<View> weakReference = this.f55056b;
            if (weakReference.get() != null) {
                weakReference.get().removeOnAttachStateChangeListener(this);
                View view = weakReference.get();
                if (view != null) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
            weakReference.clear();
            this.f55055a.clear();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            WeakReference<BaseTransientBottomBar> weakReference = this.f55055a;
            if (weakReference.get() == null) {
                a();
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar = weakReference.get();
            p293o3.b bVar = BaseTransientBottomBar.f55028x;
            baseTransientBottomBar.getClass();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (this.f55055a.get() == null) {
                a();
            } else if (view != null) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(this);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (this.f55055a.get() == null) {
                a();
            } else if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f55057a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends FrameLayout {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f55058x = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BaseTransientBottomBar<?> f55059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f55060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f55062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f55063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55064f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f55065g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ColorStateList f55066h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public PorterDuff.Mode f55067j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Rect f55068k;
        public boolean l;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public g(Context context, AttributeSet attributeSet) {
            Drawable drawable;
            super(If.a.a(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, We.a.f25025U);
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                E.d.k(this, dimensionPixelSize);
            }
            this.f55061c = typedArrayObtainStyledAttributes.getInt(2, 0);
            if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
                this.f55060b = j.c(context2, attributeSet, 0, 0).a();
            }
            this.f55062d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            setBackgroundTintList(p480xf.c.a(context2, typedArrayObtainStyledAttributes, 4));
            setBackgroundTintMode(A.e(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.f55063e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
            this.f55064f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
            this.f55065g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f55058x);
            setFocusable(true);
            if (getBackground() == null) {
                int iJ = F2.a.j(getBackgroundOverlayColorAlpha(), F2.a.g(this, R.attr.colorSurface), F2.a.g(this, R.attr.colorOnSurface));
                j jVar = this.f55060b;
                if (jVar != null) {
                    p293o3.b bVar = BaseTransientBottomBar.f55028x;
                    Bf.g gVar = new Bf.g(jVar);
                    gVar.m(ColorStateList.valueOf(iJ));
                    drawable = gVar;
                } else {
                    Resources resources = getResources();
                    p293o3.b bVar2 = BaseTransientBottomBar.f55028x;
                    float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(dimension);
                    gradientDrawable.setColor(iJ);
                    drawable = gradientDrawable;
                }
                ColorStateList colorStateList = this.f55066h;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                setBackground(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f55059a = baseTransientBottomBar;
        }

        public float getActionTextColorAlpha() {
            return this.f55063e;
        }

        public int getAnimationMode() {
            return this.f55061c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f55062d;
        }

        public int getMaxInlineActionWidth() {
            return this.f55065g;
        }

        public int getMaxWidth() {
            return this.f55064f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            WindowInsets rootWindowInsets;
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f55059a;
            if (baseTransientBottomBar != null && (rootWindowInsets = baseTransientBottomBar.f55039i.getRootWindowInsets()) != null) {
                baseTransientBottomBar.f55047r = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                baseTransientBottomBar.j();
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.c.b(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            boolean z10;
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f55059a;
            if (baseTransientBottomBar != null) {
                h hVarB = h.b();
                c cVar = baseTransientBottomBar.w;
                synchronized (hVarB.f55084a) {
                    z10 = true;
                    if (!hVarB.c(cVar)) {
                        h.c cVar2 = hVarB.f55087d;
                        if (!(cVar2 != null && cVar2.f55089a.get() == cVar)) {
                            z10 = false;
                        }
                    }
                }
                if (z10) {
                    BaseTransientBottomBar.f55026A.post(new com.google.android.material.snackbar.e(baseTransientBottomBar));
                }
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f55059a;
            if (baseTransientBottomBar == null || !baseTransientBottomBar.f55049t) {
                return;
            }
            baseTransientBottomBar.i();
            baseTransientBottomBar.f55049t = false;
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int i12 = this.f55064f;
            if (i12 <= 0 || getMeasuredWidth() <= i12) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, C.BUFFER_FLAG_ENCRYPTED), i11);
        }

        public void setAnimationMode(int i10) {
            this.f55061c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f55066h != null) {
                drawable = drawable.mutate();
                drawable.setTintList(this.f55066h);
                drawable.setTintMode(this.f55067j);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f55066h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                drawableMutate.setTintList(colorStateList);
                drawableMutate.setTintMode(this.f55067j);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f55067j = mode;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                drawableMutate.setTintMode(mode);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.l || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.f55068k = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f55059a;
            if (baseTransientBottomBar != null) {
                p293o3.b bVar = BaseTransientBottomBar.f55028x;
                baseTransientBottomBar.j();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f55058x);
            super.setOnClickListener(onClickListener);
        }
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        if (snackbarContentLayout == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (snackbarContentLayout2 == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f55037g = viewGroup;
        this.f55040j = snackbarContentLayout2;
        this.f55038h = context;
        x.c(context, x.f75128a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f55027B);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        g gVar = (g) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f55039i = gVar;
        gVar.setBaseTransientBottomBar(this);
        float actionTextColorAlpha = gVar.getActionTextColorAlpha();
        if (actionTextColorAlpha != 1.0f) {
            snackbarContentLayout.f55073b.setTextColor(F2.a.j(actionTextColorAlpha, F2.a.g(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.f55073b.getCurrentTextColor()));
        }
        snackbarContentLayout.setMaxInlineActionWidth(gVar.getMaxInlineActionWidth());
        gVar.addView(snackbarContentLayout);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        gVar.setAccessibilityLiveRegion(1);
        gVar.setImportantForAccessibility(1);
        gVar.setFitsSystemWindows(true);
        E.d.m(gVar, new Df.d(this));
        E.k(gVar, new Df.e(this));
        this.f55051v = (AccessibilityManager) context.getSystemService("accessibility");
        this.f55033c = k.c(context, R.attr.motionDurationLong2, BR.isSeeAllInvisible);
        this.f55031a = k.c(context, R.attr.motionDurationLong2, BR.friendsSetting);
        this.f55032b = k.c(context, R.attr.motionDurationMedium1, 75);
        this.f55034d = k.d(context, R.attr.motionEasingEmphasizedInterpolator, f55029y);
        this.f55036f = k.d(context, R.attr.motionEasingEmphasizedInterpolator, f55030z);
        this.f55035e = k.d(context, R.attr.motionEasingEmphasizedInterpolator, f55028x);
    }

    public final void a(Snackbar.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f55050u == null) {
            this.f55050u = new ArrayList();
        }
        this.f55050u.add(aVar);
    }

    public void b() {
        c(3);
    }

    public final void c(int i10) {
        h hVarB = h.b();
        c cVar = this.w;
        synchronized (hVarB.f55084a) {
            try {
                if (hVarB.c(cVar)) {
                    hVarB.a(hVarB.f55086c, i10);
                } else {
                    h.c cVar2 = hVarB.f55087d;
                    if (cVar2 != null && cVar2.f55089a.get() == cVar) {
                        hVarB.a(hVarB.f55087d, i10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final View d() {
        d dVar = this.l;
        if (dVar == null) {
            return null;
        }
        return dVar.f55056b.get();
    }

    public final void e(int i10) {
        h hVarB = h.b();
        c cVar = this.w;
        synchronized (hVarB.f55084a) {
            try {
                if (hVarB.c(cVar)) {
                    hVarB.f55086c = null;
                    h.c cVar2 = hVarB.f55087d;
                    if (cVar2 != null && cVar2 != null) {
                        hVarB.f55086c = cVar2;
                        hVarB.f55087d = null;
                        h.b bVar = cVar2.f55089a.get();
                        if (bVar != null) {
                            bVar.a();
                        } else {
                            hVarB.f55086c = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList = this.f55050u;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((e) this.f55050u.get(size)).a(this, i10);
            }
        }
        ViewParent parent = this.f55039i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f55039i);
        }
    }

    public final void f() {
        h hVarB = h.b();
        c cVar = this.w;
        synchronized (hVarB.f55084a) {
            try {
                if (hVarB.c(cVar)) {
                    hVarB.f(hVarB.f55086c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList = this.f55050u;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((e) this.f55050u.get(size)).b(this);
            }
        }
    }

    public final void g(int i10) {
        View viewFindViewById = this.f55037g.findViewById(i10);
        if (viewFindViewById == null) {
            throw new IllegalArgumentException(F9.c.a(i10, "Unable to find anchor view with id: "));
        }
        h(viewFindViewById);
    }

    public final void h(View view) {
        d dVar;
        d dVar2 = this.l;
        if (dVar2 != null) {
            dVar2.a();
        }
        if (view == null) {
            dVar = null;
        } else {
            d dVar3 = new d(this, view);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(dVar3);
            }
            view.addOnAttachStateChangeListener(dVar3);
            dVar = dVar3;
        }
        this.l = dVar;
    }

    public final void i() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z10 = true;
        AccessibilityManager accessibilityManager = this.f55051v;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z10 = false;
        }
        g gVar = this.f55039i;
        if (z10) {
            gVar.post(new com.google.android.material.snackbar.g(this));
            return;
        }
        if (gVar.getParent() != null) {
            gVar.setVisibility(0);
        }
        f();
    }

    public final void j() {
        g gVar = this.f55039i;
        ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || gVar.f55068k == null || gVar.getParent() == null) {
            return;
        }
        int i10 = d() != null ? this.f55046q : this.f55043n;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = gVar.f55068k;
        int i11 = rect.bottom + i10;
        int i12 = rect.left + this.f55044o;
        int i13 = rect.right + this.f55045p;
        int i14 = rect.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13 && marginLayoutParams.topMargin == i14) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i11;
            marginLayoutParams.leftMargin = i12;
            marginLayoutParams.rightMargin = i13;
            marginLayoutParams.topMargin = i14;
            gVar.requestLayout();
        }
        if ((z10 || this.f55048s != this.f55047r) && this.f55047r > 0) {
            ViewGroup.LayoutParams layoutParams2 = gVar.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams2).f30459a instanceof SwipeDismissBehavior)) {
                b bVar = this.f55042m;
                gVar.removeCallbacks(bVar);
                gVar.post(bVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<B> {
        public void b(BaseTransientBottomBar baseTransientBottomBar) {
        }

        public void a(BaseTransientBottomBar baseTransientBottomBar, int i10) {
        }
    }
}
