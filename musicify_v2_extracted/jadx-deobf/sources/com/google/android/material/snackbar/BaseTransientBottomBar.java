package com.google.android.material.snackbar;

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
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p081Df.C0850a;
import p081Df.C0852c;
import p081Df.C0853d;
import p081Df.C0854e;
import p111F2.C1236a;
import p118F9.C1357c;
import p186If.C2395a;
import p472We.C7477a;
import p491Xe.C7829b;
import p788o3.C21044b;
import p788o3.C21045c;
import p855rf.C22957A;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a */
    public final int f56496a;

    /* JADX INFO: renamed from: b */
    public final int f56497b;

    /* JADX INFO: renamed from: c */
    public final int f56498c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f56499d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f56500e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f56501f;

    /* JADX INFO: renamed from: g */
    public final ViewGroup f56502g;

    /* JADX INFO: renamed from: h */
    public final Context f56503h;

    /* JADX INFO: renamed from: i */
    public final C17659g f56504i;

    /* JADX INFO: renamed from: j */
    public final SnackbarContentLayout f56505j;

    /* JADX INFO: renamed from: k */
    public int f56506k;

    /* JADX INFO: renamed from: l */
    public ViewOnAttachStateChangeListenerC17656d f56507l;

    /* JADX INFO: renamed from: n */
    public int f56509n;

    /* JADX INFO: renamed from: o */
    public int f56510o;

    /* JADX INFO: renamed from: p */
    public int f56511p;

    /* JADX INFO: renamed from: q */
    public int f56512q;

    /* JADX INFO: renamed from: r */
    public int f56513r;

    /* JADX INFO: renamed from: s */
    public int f56514s;

    /* JADX INFO: renamed from: t */
    public boolean f56515t;

    /* JADX INFO: renamed from: u */
    public ArrayList f56516u;

    /* JADX INFO: renamed from: v */
    public final AccessibilityManager f56517v;

    /* JADX INFO: renamed from: x */
    public static final C21044b f56493x = C7829b.f26709b;

    /* JADX INFO: renamed from: y */
    public static final LinearInterpolator f56494y = C7829b.f26708a;

    /* JADX INFO: renamed from: z */
    public static final C21045c f56495z = C7829b.f26711d;

    /* JADX INFO: renamed from: B */
    public static final int[] f56492B = {R.attr.snackbarStyle};

    /* JADX INFO: renamed from: A */
    public static final Handler f56491A = new Handler(Looper.getMainLooper(), new C17653a());

    /* JADX INFO: renamed from: m */
    public final RunnableC17654b f56508m = new RunnableC17654b();

    /* JADX INFO: renamed from: w */
    public final C17655c f56518w = new C17655c();

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k */
        public final C17658f f56519k;

        public Behavior() {
            C17658f c17658f = new C17658f();
            this.f55769g = Math.min(Math.max(0.0f, 0.1f), 1.0f);
            this.f55770h = Math.min(Math.max(0.0f, 0.6f), 1.0f);
            this.f55767e = 0;
            this.f56519k = c17658f;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
        /* JADX INFO: renamed from: l */
        public final boolean mo10434l(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            C17658f c17658f = this.f56519k;
            c17658f.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    C17668h.m22498b().m22502e(c17658f.f56524a);
                }
            } else if (coordinatorLayout.m11603l(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                C17668h.m22498b().m22501d(c17658f.f56524a);
            }
            return super.mo10434l(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* JADX INFO: renamed from: x */
        public final boolean mo22211x(View view) {
            this.f56519k.getClass();
            return view instanceof C17659g;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17653a implements Handler.Callback {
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
                AccessibilityManager accessibilityManager = baseTransientBottomBar.f56517v;
                if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
                    C17659g c17659g = baseTransientBottomBar.f56504i;
                    if (c17659g.getVisibility() == 0) {
                        if (c17659g.getAnimationMode() == 1) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat.setInterpolator(baseTransientBottomBar.f56499d);
                            valueAnimatorOfFloat.addUpdateListener(new C17661a(baseTransientBottomBar));
                            valueAnimatorOfFloat.setDuration(baseTransientBottomBar.f56497b);
                            valueAnimatorOfFloat.addListener(new C0850a(baseTransientBottomBar, i11));
                            valueAnimatorOfFloat.start();
                            return true;
                        }
                        ValueAnimator valueAnimator = new ValueAnimator();
                        int height2 = c17659g.getHeight();
                        ViewGroup.LayoutParams layoutParams = c17659g.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        valueAnimator.setIntValues(0, height2);
                        valueAnimator.setInterpolator(baseTransientBottomBar.f56500e);
                        valueAnimator.setDuration(baseTransientBottomBar.f56498c);
                        valueAnimator.addListener(new C0852c(baseTransientBottomBar, i11));
                        valueAnimator.addUpdateListener(new C17664d(baseTransientBottomBar));
                        valueAnimator.start();
                        return true;
                    }
                }
                baseTransientBottomBar.m22484e(i11);
                return true;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            C17659g c17659g2 = baseTransientBottomBar2.f56504i;
            if (c17659g2.getParent() == null) {
                ViewGroup.LayoutParams layoutParams2 = c17659g2.getLayoutParams();
                if (layoutParams2 instanceof CoordinatorLayout.C8847f) {
                    CoordinatorLayout.C8847f c8847f = (CoordinatorLayout.C8847f) layoutParams2;
                    Behavior behavior = new Behavior();
                    C17658f c17658f = behavior.f56519k;
                    c17658f.getClass();
                    c17658f.f56524a = baseTransientBottomBar2.f56518w;
                    behavior.f55764b = new C17666f(baseTransientBottomBar2);
                    c8847f.m11628b(behavior);
                    if (baseTransientBottomBar2.m22483d() == null) {
                        c8847f.f30916g = 80;
                    }
                }
                c17659g2.f56536l = true;
                ViewGroup viewGroup = baseTransientBottomBar2.f56502g;
                viewGroup.addView(c17659g2);
                c17659g2.f56536l = false;
                if (baseTransientBottomBar2.m22483d() != null) {
                    int[] iArr = new int[2];
                    baseTransientBottomBar2.m22483d().getLocationOnScreen(iArr);
                    int i12 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    height = (viewGroup.getHeight() + iArr2[1]) - i12;
                }
                baseTransientBottomBar2.f56512q = height;
                baseTransientBottomBar2.m22489j();
                c17659g2.setVisibility(4);
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (c17659g2.isLaidOut()) {
                baseTransientBottomBar2.m22488i();
                return true;
            }
            baseTransientBottomBar2.f56515t = true;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC17654b implements Runnable {
        public RunnableC17654b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f56504i != null) {
                int iHeight = ((WindowManager) baseTransientBottomBar.f56503h.getSystemService("window")).getCurrentWindowMetrics().getBounds().height();
                int[] iArr = new int[2];
                C17659g c17659g = baseTransientBottomBar.f56504i;
                c17659g.getLocationInWindow(iArr);
                int height = (iHeight - (c17659g.getHeight() + iArr[1])) + ((int) c17659g.getTranslationY());
                int i10 = baseTransientBottomBar.f56513r;
                if (height >= i10) {
                    baseTransientBottomBar.f56514s = i10;
                    return;
                }
                ViewGroup.LayoutParams layoutParams = c17659g.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    C21044b c21044b = BaseTransientBottomBar.f56493x;
                    return;
                }
                int i11 = baseTransientBottomBar.f56513r;
                baseTransientBottomBar.f56514s = i11;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (i11 - height) + marginLayoutParams.bottomMargin;
                c17659g.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C17655c implements C17668h.b {
        public C17655c() {
        }

        @Override // com.google.android.material.snackbar.C17668h.b
        /* JADX INFO: renamed from: a */
        public final void mo22490a() {
            Handler handler = BaseTransientBottomBar.f56491A;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C17668h.b
        /* JADX INFO: renamed from: b */
        public final void mo22491b(int i10) {
            Handler handler = BaseTransientBottomBar.f56491A;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class ViewOnAttachStateChangeListenerC17656d implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final WeakReference<BaseTransientBottomBar> f56522a;

        /* JADX INFO: renamed from: b */
        public final WeakReference<View> f56523b;

        public ViewOnAttachStateChangeListenerC17656d(BaseTransientBottomBar baseTransientBottomBar, View view) {
            this.f56522a = new WeakReference<>(baseTransientBottomBar);
            this.f56523b = new WeakReference<>(view);
        }

        /* JADX INFO: renamed from: a */
        public final void m22492a() {
            WeakReference<View> weakReference = this.f56523b;
            if (weakReference.get() != null) {
                weakReference.get().removeOnAttachStateChangeListener(this);
                View view = weakReference.get();
                if (view != null) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
            weakReference.clear();
            this.f56522a.clear();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            WeakReference<BaseTransientBottomBar> weakReference = this.f56522a;
            if (weakReference.get() == null) {
                m22492a();
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar = weakReference.get();
            C21044b c21044b = BaseTransientBottomBar.f56493x;
            baseTransientBottomBar.getClass();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (this.f56522a.get() == null) {
                m22492a();
            } else if (view != null) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(this);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (this.f56522a.get() == null) {
                m22492a();
            } else if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17658f {

        /* JADX INFO: renamed from: a */
        public C17655c f56524a;
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17659g extends FrameLayout {

        /* JADX INFO: renamed from: x */
        public static final a f56525x = new a();

        /* JADX INFO: renamed from: a */
        public BaseTransientBottomBar<?> f56526a;

        /* JADX INFO: renamed from: b */
        public final C0388j f56527b;

        /* JADX INFO: renamed from: c */
        public int f56528c;

        /* JADX INFO: renamed from: d */
        public final float f56529d;

        /* JADX INFO: renamed from: e */
        public final float f56530e;

        /* JADX INFO: renamed from: f */
        public final int f56531f;

        /* JADX INFO: renamed from: g */
        public final int f56532g;

        /* JADX INFO: renamed from: h */
        public ColorStateList f56533h;

        /* JADX INFO: renamed from: j */
        public PorterDuff.Mode f56534j;

        /* JADX INFO: renamed from: k */
        public Rect f56535k;

        /* JADX INFO: renamed from: l */
        public boolean f56536l;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public C17659g(Context context, AttributeSet attributeSet) {
            Drawable drawable;
            super(C2395a.m3770a(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C7477a.f25360U);
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.d.m30942k(this, dimensionPixelSize);
            }
            this.f56528c = typedArrayObtainStyledAttributes.getInt(2, 0);
            if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
                this.f56527b = C0388j.m678c(context2, attributeSet, 0, 0).m684a();
            }
            this.f56529d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            setBackgroundTintList(C25116c.m31232a(context2, typedArrayObtainStyledAttributes, 4));
            setBackgroundTintMode(C22957A.m29279e(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.f56530e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
            this.f56531f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
            this.f56532g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f56525x);
            setFocusable(true);
            if (getBackground() == null) {
                int iM2158j = C1236a.m2158j(getBackgroundOverlayColorAlpha(), C1236a.m2155g(this, R.attr.colorSurface), C1236a.m2155g(this, R.attr.colorOnSurface));
                C0388j c0388j = this.f56527b;
                if (c0388j != null) {
                    C21044b c21044b = BaseTransientBottomBar.f56493x;
                    C0385g c0385g = new C0385g(c0388j);
                    c0385g.m667m(ColorStateList.valueOf(iM2158j));
                    drawable = c0385g;
                } else {
                    Resources resources = getResources();
                    C21044b c21044b2 = BaseTransientBottomBar.f56493x;
                    float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(dimension);
                    gradientDrawable.setColor(iM2158j);
                    drawable = gradientDrawable;
                }
                ColorStateList colorStateList = this.f56533h;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                setBackground(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f56526a = baseTransientBottomBar;
        }

        public float getActionTextColorAlpha() {
            return this.f56530e;
        }

        public int getAnimationMode() {
            return this.f56528c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f56529d;
        }

        public int getMaxInlineActionWidth() {
            return this.f56532g;
        }

        public int getMaxWidth() {
            return this.f56531f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            WindowInsets rootWindowInsets;
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f56526a;
            if (baseTransientBottomBar != null && (rootWindowInsets = baseTransientBottomBar.f56504i.getRootWindowInsets()) != null) {
                baseTransientBottomBar.f56513r = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                baseTransientBottomBar.m22489j();
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.c.m30931b(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            boolean z10;
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f56526a;
            if (baseTransientBottomBar != null) {
                C17668h c17668hM22498b = C17668h.m22498b();
                C17655c c17655c = baseTransientBottomBar.f56518w;
                synchronized (c17668hM22498b.f56552a) {
                    z10 = true;
                    if (!c17668hM22498b.m22500c(c17655c)) {
                        C17668h.c cVar = c17668hM22498b.f56555d;
                        if (!(cVar != null && cVar.f56557a.get() == c17655c)) {
                            z10 = false;
                        }
                    }
                }
                if (z10) {
                    BaseTransientBottomBar.f56491A.post(new RunnableC17665e(baseTransientBottomBar));
                }
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f56526a;
            if (baseTransientBottomBar == null || !baseTransientBottomBar.f56515t) {
                return;
            }
            baseTransientBottomBar.m22488i();
            baseTransientBottomBar.f56515t = false;
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int i12 = this.f56531f;
            if (i12 <= 0 || getMeasuredWidth() <= i12) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, C16311C.BUFFER_FLAG_ENCRYPTED), i11);
        }

        public void setAnimationMode(int i10) {
            this.f56528c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f56533h != null) {
                drawable = drawable.mutate();
                drawable.setTintList(this.f56533h);
                drawable.setTintMode(this.f56534j);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f56533h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                drawableMutate.setTintList(colorStateList);
                drawableMutate.setTintMode(this.f56534j);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f56534j = mode;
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
            if (this.f56536l || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.f56535k = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f56526a;
            if (baseTransientBottomBar != null) {
                C21044b c21044b = BaseTransientBottomBar.f56493x;
                baseTransientBottomBar.m22489j();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f56525x);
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
        this.f56502g = viewGroup;
        this.f56505j = snackbarContentLayout2;
        this.f56503h = context;
        C22984x.m29317c(context, C22984x.f76854a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f56492B);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        C17659g c17659g = (C17659g) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f56504i = c17659g;
        c17659g.setBaseTransientBottomBar(this);
        float actionTextColorAlpha = c17659g.getActionTextColorAlpha();
        if (actionTextColorAlpha != 1.0f) {
            snackbarContentLayout.f56541b.setTextColor(C1236a.m2158j(actionTextColorAlpha, C1236a.m2155g(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.f56541b.getCurrentTextColor()));
        }
        snackbarContentLayout.setMaxInlineActionWidth(c17659g.getMaxInlineActionWidth());
        c17659g.addView(snackbarContentLayout);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c17659g.setAccessibilityLiveRegion(1);
        c17659g.setImportantForAccessibility(1);
        c17659g.setFitsSystemWindows(true);
        C24861E.d.m30944m(c17659g, new C0853d(this));
        C24861E.m30926k(c17659g, new C0854e(this));
        this.f56517v = (AccessibilityManager) context.getSystemService("accessibility");
        this.f56498c = C23338k.m29646c(context, R.attr.motionDurationLong2, C13449BR.isSeeAllInvisible);
        this.f56496a = C23338k.m29646c(context, R.attr.motionDurationLong2, C13449BR.friendsSetting);
        this.f56497b = C23338k.m29646c(context, R.attr.motionDurationMedium1, 75);
        this.f56499d = C23338k.m29647d(context, R.attr.motionEasingEmphasizedInterpolator, f56494y);
        this.f56501f = C23338k.m29647d(context, R.attr.motionEasingEmphasizedInterpolator, f56495z);
        this.f56500e = C23338k.m29647d(context, R.attr.motionEasingEmphasizedInterpolator, f56493x);
    }

    /* JADX INFO: renamed from: a */
    public final void m22480a(Snackbar.C17660a c17660a) {
        if (c17660a == null) {
            return;
        }
        if (this.f56516u == null) {
            this.f56516u = new ArrayList();
        }
        this.f56516u.add(c17660a);
    }

    /* JADX INFO: renamed from: b */
    public void mo22481b() {
        m22482c(3);
    }

    /* JADX INFO: renamed from: c */
    public final void m22482c(int i10) {
        C17668h c17668hM22498b = C17668h.m22498b();
        C17655c c17655c = this.f56518w;
        synchronized (c17668hM22498b.f56552a) {
            try {
                if (c17668hM22498b.m22500c(c17655c)) {
                    c17668hM22498b.m22499a(c17668hM22498b.f56554c, i10);
                } else {
                    C17668h.c cVar = c17668hM22498b.f56555d;
                    if (cVar != null && cVar.f56557a.get() == c17655c) {
                        c17668hM22498b.m22499a(c17668hM22498b.f56555d, i10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final View m22483d() {
        ViewOnAttachStateChangeListenerC17656d viewOnAttachStateChangeListenerC17656d = this.f56507l;
        if (viewOnAttachStateChangeListenerC17656d == null) {
            return null;
        }
        return viewOnAttachStateChangeListenerC17656d.f56523b.get();
    }

    /* JADX INFO: renamed from: e */
    public final void m22484e(int i10) {
        C17668h c17668hM22498b = C17668h.m22498b();
        C17655c c17655c = this.f56518w;
        synchronized (c17668hM22498b.f56552a) {
            try {
                if (c17668hM22498b.m22500c(c17655c)) {
                    c17668hM22498b.f56554c = null;
                    C17668h.c cVar = c17668hM22498b.f56555d;
                    if (cVar != null && cVar != null) {
                        c17668hM22498b.f56554c = cVar;
                        c17668hM22498b.f56555d = null;
                        C17668h.b bVar = cVar.f56557a.get();
                        if (bVar != null) {
                            bVar.mo22490a();
                        } else {
                            c17668hM22498b.f56554c = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList = this.f56516u;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC17657e) this.f56516u.get(size)).mo1473a(this, i10);
            }
        }
        ViewParent parent = this.f56504i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f56504i);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22485f() {
        C17668h c17668hM22498b = C17668h.m22498b();
        C17655c c17655c = this.f56518w;
        synchronized (c17668hM22498b.f56552a) {
            try {
                if (c17668hM22498b.m22500c(c17655c)) {
                    c17668hM22498b.m22503f(c17668hM22498b.f56554c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList = this.f56516u;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC17657e) this.f56516u.get(size)).mo1474b(this);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m22486g(int i10) {
        View viewFindViewById = this.f56502g.findViewById(i10);
        if (viewFindViewById == null) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Unable to find anchor view with id: "));
        }
        m22487h(viewFindViewById);
    }

    /* JADX INFO: renamed from: h */
    public final void m22487h(View view) {
        ViewOnAttachStateChangeListenerC17656d viewOnAttachStateChangeListenerC17656d;
        ViewOnAttachStateChangeListenerC17656d viewOnAttachStateChangeListenerC17656d2 = this.f56507l;
        if (viewOnAttachStateChangeListenerC17656d2 != null) {
            viewOnAttachStateChangeListenerC17656d2.m22492a();
        }
        if (view == null) {
            viewOnAttachStateChangeListenerC17656d = null;
        } else {
            ViewOnAttachStateChangeListenerC17656d viewOnAttachStateChangeListenerC17656d3 = new ViewOnAttachStateChangeListenerC17656d(this, view);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewOnAttachStateChangeListenerC17656d3);
            }
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC17656d3);
            viewOnAttachStateChangeListenerC17656d = viewOnAttachStateChangeListenerC17656d3;
        }
        this.f56507l = viewOnAttachStateChangeListenerC17656d;
    }

    /* JADX INFO: renamed from: i */
    public final void m22488i() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z10 = true;
        AccessibilityManager accessibilityManager = this.f56517v;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z10 = false;
        }
        C17659g c17659g = this.f56504i;
        if (z10) {
            c17659g.post(new RunnableC17667g(this));
            return;
        }
        if (c17659g.getParent() != null) {
            c17659g.setVisibility(0);
        }
        m22485f();
    }

    /* JADX INFO: renamed from: j */
    public final void m22489j() {
        C17659g c17659g = this.f56504i;
        ViewGroup.LayoutParams layoutParams = c17659g.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || c17659g.f56535k == null || c17659g.getParent() == null) {
            return;
        }
        int i10 = m22483d() != null ? this.f56512q : this.f56509n;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = c17659g.f56535k;
        int i11 = rect.bottom + i10;
        int i12 = rect.left + this.f56510o;
        int i13 = rect.right + this.f56511p;
        int i14 = rect.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13 && marginLayoutParams.topMargin == i14) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i11;
            marginLayoutParams.leftMargin = i12;
            marginLayoutParams.rightMargin = i13;
            marginLayoutParams.topMargin = i14;
            c17659g.requestLayout();
        }
        if ((z10 || this.f56514s != this.f56513r) && this.f56513r > 0) {
            ViewGroup.LayoutParams layoutParams2 = c17659g.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.C8847f) && (((CoordinatorLayout.C8847f) layoutParams2).f30910a instanceof SwipeDismissBehavior)) {
                RunnableC17654b runnableC17654b = this.f56508m;
                c17659g.removeCallbacks(runnableC17654b);
                c17659g.post(runnableC17654b);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC17657e<B> {
        /* JADX INFO: renamed from: b */
        public void mo1474b(BaseTransientBottomBar baseTransientBottomBar) {
        }

        /* JADX INFO: renamed from: a */
        public void mo1473a(BaseTransientBottomBar baseTransientBottomBar, int i10) {
        }
    }
}
