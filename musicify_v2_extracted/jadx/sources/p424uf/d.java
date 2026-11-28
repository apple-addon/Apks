package p424uf;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import java.util.WeakHashMap;
import p330q.b0;
import p468x2.E;
import p468x2.Q;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends FrameLayout implements k.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f76884l0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final c f76885m0 = new c();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final C0839d f76886n0 = new C0839d();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final ImageView f76887H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ViewGroup f76888L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final TextView f76889M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final TextView f76890Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f76891T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f76892U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public h f76893V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ColorStateList f76894W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f76895a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Drawable f76896a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f76897b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Drawable f76898b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f76899c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ValueAnimator f76900c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76901d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public c f76902d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76903e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f76904e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f76905f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f76906f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f76907g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f76908g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f76909h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f76910h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f76911i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f76912j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f76913j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f76914k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Ze.a f76915k0;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout f76916x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f76917y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Ze.a aVar;
            d dVar = d.this;
            ImageView imageView = dVar.f76887H;
            if (imageView.getVisibility() != 0 || (aVar = dVar.f76915k0) == null) {
                return;
            }
            Rect rect = new Rect();
            imageView.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.i(imageView, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f76919a;

        public b(int i10) {
            this.f76919a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int[] iArr = d.f76884l0;
            d.this.i(this.f76919a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public float a(float f10, float f11) {
            return 1.0f;
        }
    }

    /* JADX INFO: renamed from: uf.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0839d extends c {
        @Override // uf.d.c
        public final float a(float f10, float f11) {
            return Xe.b.a(0.4f, 1.0f, f10);
        }
    }

    public d(Context context) {
        super(context);
        this.f76895a = false;
        this.f76891T = -1;
        this.f76892U = 0;
        this.f76902d0 = f76885m0;
        this.f76904e0 = 0.0f;
        this.f76906f0 = false;
        this.f76908g0 = 0;
        this.f76910h0 = 0;
        this.f76911i0 = false;
        this.f76913j0 = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f76916x = (FrameLayout) findViewById(com.apple.android.music.R.id.navigation_bar_item_icon_container);
        this.f76917y = findViewById(com.apple.android.music.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.apple.android.music.R.id.navigation_bar_item_icon_view);
        this.f76887H = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.apple.android.music.R.id.navigation_bar_item_labels_group);
        this.f76888L = viewGroup;
        TextView textView = (TextView) findViewById(com.apple.android.music.R.id.navigation_bar_item_small_label_view);
        this.f76889M = textView;
        TextView textView2 = (TextView) findViewById(com.apple.android.music.R.id.navigation_bar_item_large_label_view);
        this.f76890Q = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f76901d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f76903e = viewGroup.getPaddingBottom();
        this.f76905f = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.m3_navigation_item_active_indicator_label_padding);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public static void f(TextView textView, int i10) {
        int iRound;
        textView.setTextAppearance(i10);
        Context context = textView.getContext();
        if (i10 == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, We.a.f25028X);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                iRound = typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public static void g(View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f76916x;
        return frameLayout != null ? frameLayout : this.f76887H;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof d) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        Ze.a aVar = this.f76915k0;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f76915k0.f28336e.f28345b.f28364Y.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f76887H.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void h(View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    public static void j(View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    public final void a(float f10, float f11) {
        this.f76907g = f10 - f11;
        this.f76909h = (f11 * 1.0f) / f10;
        this.f76912j = (f10 * 1.0f) / f11;
    }

    public final void b() {
        h hVar = this.f76893V;
        if (hVar != null) {
            setChecked(hVar.isChecked());
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(h hVar) {
        this.f76893V = hVar;
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setIcon(hVar.getIcon());
        setTitle(hVar.f29461e);
        setId(hVar.f29457a);
        if (!TextUtils.isEmpty(hVar.f29472q)) {
            setContentDescription(hVar.f29472q);
        }
        b0.a(this, !TextUtils.isEmpty(hVar.f29473r) ? hVar.f29473r : hVar.f29461e);
        setVisibility(hVar.isVisible() ? 0 : 8);
        this.f76895a = true;
    }

    public final void d() {
        Drawable rippleDrawable = this.f76899c;
        ColorStateList colorStateList = this.f76897b;
        FrameLayout frameLayout = this.f76916x;
        RippleDrawable rippleDrawable2 = null;
        boolean z10 = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f76906f0 && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(p500yf.a.c(this.f76897b), null, activeIndicatorDrawable);
                z10 = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(p500yf.a.a(this.f76897b), null, null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable2);
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setBackground(rippleDrawable);
        setDefaultFocusHighlightEnabled(z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f76916x;
        if (frameLayout != null && this.f76906f0) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(float f10, float f11) {
        View view = this.f76917y;
        if (view != null) {
            c cVar = this.f76902d0;
            cVar.getClass();
            view.setScaleX(Xe.b.a(0.4f, 1.0f, f10));
            view.setScaleY(cVar.a(f10, f11));
            view.setAlpha(Xe.b.b(0.0f, 1.0f, f11 == 0.0f ? 0.8f : 0.0f, f11 == 0.0f ? 1.0f : 0.2f, f10));
        }
        this.f76904e0 = f10;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f76917y;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public Ze.a getBadge() {
        return this.f76915k0;
    }

    public int getItemBackgroundResId() {
        return com.apple.android.music.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f76893V;
    }

    public int getItemDefaultMarginResId() {
        return com.apple.android.music.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f76891T;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f76888L;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + (viewGroup.getVisibility() == 0 ? this.f76905f : 0) + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f76888L;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    public final void i(int i10) {
        View view = this.f76917y;
        if (view == null || i10 <= 0) {
            return;
        }
        int iMin = Math.min(this.f76908g0, i10 - (this.f76913j0 * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.f76911i0 && this.f76914k == 2) ? iMin : this.f76910h0;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        h hVar = this.f76893V;
        if (hVar != null && hVar.isCheckable() && this.f76893V.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f76884l0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Ze.a aVar = this.f76915k0;
        if (aVar != null && aVar.isVisible()) {
            h hVar = this.f76893V;
            CharSequence charSequence = hVar.f29461e;
            if (!TextUtils.isEmpty(hVar.f29472q)) {
                charSequence = this.f76893V.f29472q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f76915k0.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo(j.e.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()).f84819a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) j.a.f84803g.f84814a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.apple.android.music.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new b(i10));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f76917y;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        d();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f76906f0 = z10;
        d();
        View view = this.f76917y;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.f76910h0 = i10;
        i(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.f76905f != i10) {
            this.f76905f = i10;
            b();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        this.f76913j0 = i10;
        i(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f76911i0 = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f76908g0 = i10;
        i(getWidth());
    }

    public void setBadge(Ze.a aVar) {
        Ze.a aVar2 = this.f76915k0;
        if (aVar2 == aVar) {
            return;
        }
        boolean z10 = aVar2 != null;
        ImageView imageView = this.f76887H;
        if (z10 && imageView != null && aVar2 != null) {
            setClipChildren(true);
            setClipToPadding(true);
            Ze.a aVar3 = this.f76915k0;
            if (aVar3 != null) {
                if (aVar3.d() != null) {
                    aVar3.d().setForeground(null);
                } else {
                    imageView.getOverlay().remove(aVar3);
                }
            }
            this.f76915k0 = null;
        }
        this.f76915k0 = aVar;
        if (imageView == null || aVar == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        Ze.a aVar4 = this.f76915k0;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar4.setBounds(rect);
        aVar4.i(imageView, null);
        if (aVar4.d() != null) {
            aVar4.d().setForeground(aVar4);
        } else {
            imageView.getOverlay().add(aVar4);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    public void setChecked(boolean z10) {
        TextView textView = this.f76890Q;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f76889M;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f10 = z10 ? 1.0f : 0.0f;
        if (this.f76906f0 && this.f76895a) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (isAttachedToWindow()) {
                ValueAnimator valueAnimator = this.f76900c0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.f76900c0 = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f76904e0, f10);
                this.f76900c0 = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new e(this, f10));
                this.f76900c0.setInterpolator(p404tf.k.d(getContext(), com.apple.android.music.R.attr.motionEasingEmphasizedInterpolator, Xe.b.f26356b));
                this.f76900c0.setDuration(p404tf.k.c(getContext(), com.apple.android.music.R.attr.motionDurationLong2, getResources().getInteger(com.apple.android.music.R.integer.material_motion_duration_long_1)));
                this.f76900c0.start();
            } else {
                e(f10, f10);
            }
        } else {
            e(f10, f10);
        }
        int i10 = this.f76914k;
        ViewGroup viewGroup = this.f76888L;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    h(getIconOrContainer(), this.f76901d, 49);
                    j(viewGroup, this.f76903e);
                    textView.setVisibility(0);
                } else {
                    h(getIconOrContainer(), this.f76901d, 17);
                    j(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i10 == 1) {
                j(viewGroup, this.f76903e);
                if (z10) {
                    h(getIconOrContainer(), (int) (this.f76901d + this.f76907g), 49);
                    g(textView, 1.0f, 1.0f, 0);
                    float f11 = this.f76909h;
                    g(textView2, f11, f11, 4);
                } else {
                    h(getIconOrContainer(), this.f76901d, 49);
                    float f12 = this.f76912j;
                    g(textView, f12, f12, 4);
                    g(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                h(getIconOrContainer(), this.f76901d, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.l) {
            if (z10) {
                h(getIconOrContainer(), this.f76901d, 49);
                j(viewGroup, this.f76903e);
                textView.setVisibility(0);
            } else {
                h(getIconOrContainer(), this.f76901d, 17);
                j(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            j(viewGroup, this.f76903e);
            if (z10) {
                h(getIconOrContainer(), (int) (this.f76901d + this.f76907g), 49);
                g(textView, 1.0f, 1.0f, 0);
                float f13 = this.f76909h;
                g(textView2, f13, f13, 4);
            } else {
                h(getIconOrContainer(), this.f76901d, 49);
                float f14 = this.f76912j;
                g(textView, f14, f14, 4);
                g(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f76889M.setEnabled(z10);
        this.f76890Q.setEnabled(z10);
        this.f76887H.setEnabled(z10);
        if (!z10) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.f.a(this, null);
        } else {
            PointerIcon systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            E.f.a(this, systemIcon);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f76896a0) {
            return;
        }
        this.f76896a0 = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f76898b0 = drawable;
            ColorStateList colorStateList = this.f76894W;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f76887H.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        ImageView imageView = this.f76887H;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f76894W = colorStateList;
        if (this.f76893V == null || (drawable = this.f76898b0) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.f76898b0.invalidateSelf();
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : getContext().getDrawable(i10));
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f76903e != i10) {
            this.f76903e = i10;
            b();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f76901d != i10) {
            this.f76901d = i10;
            b();
        }
    }

    public void setItemPosition(int i10) {
        this.f76891T = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f76897b = colorStateList;
        d();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f76914k != i10) {
            this.f76914k = i10;
            if (this.f76911i0 && i10 == 2) {
                this.f76902d0 = f76886n0;
            } else {
                this.f76902d0 = f76885m0;
            }
            i(getWidth());
            b();
        }
    }

    public void setShifting(boolean z10) {
        if (this.l != z10) {
            this.l = z10;
            b();
        }
    }

    public void setTextAppearanceActive(int i10) {
        this.f76892U = i10;
        TextView textView = this.f76890Q;
        f(textView, i10);
        a(this.f76889M.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.f76892U);
        TextView textView = this.f76890Q;
        textView.setTypeface(textView.getTypeface(), z10 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i10) {
        TextView textView = this.f76889M;
        f(textView, i10);
        a(textView.getTextSize(), this.f76890Q.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f76889M.setTextColor(colorStateList);
            this.f76890Q.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f76889M.setText(charSequence);
        this.f76890Q.setText(charSequence);
        h hVar = this.f76893V;
        if (hVar == null || TextUtils.isEmpty(hVar.f29472q)) {
            setContentDescription(charSequence);
        }
        h hVar2 = this.f76893V;
        if (hVar2 != null && !TextUtils.isEmpty(hVar2.f29473r)) {
            charSequence = this.f76893V.f29473r;
        }
        b0.a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f76899c = drawable;
        d();
    }
}
