package p900uf;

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
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8611k;
import java.util.WeakHashMap;
import p472We.C7477a;
import p491Xe.C7829b;
import p532Ze.C8279a;
import p821q.C21701b0;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;
import p977yf.C25397a;
import tf.C23338k;

/* JADX INFO: renamed from: uf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23518d extends FrameLayout implements InterfaceC8611k.a {

    /* JADX INFO: renamed from: l0 */
    public static final int[] f78638l0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: m0 */
    public static final c f78639m0 = new c();

    /* JADX INFO: renamed from: n0 */
    public static final d f78640n0 = new d();

    /* JADX INFO: renamed from: H */
    public final ImageView f78641H;

    /* JADX INFO: renamed from: L */
    public final ViewGroup f78642L;

    /* JADX INFO: renamed from: M */
    public final TextView f78643M;

    /* JADX INFO: renamed from: Q */
    public final TextView f78644Q;

    /* JADX INFO: renamed from: T */
    public int f78645T;

    /* JADX INFO: renamed from: U */
    public int f78646U;

    /* JADX INFO: renamed from: V */
    public C8608h f78647V;

    /* JADX INFO: renamed from: W */
    public ColorStateList f78648W;

    /* JADX INFO: renamed from: a */
    public boolean f78649a;

    /* JADX INFO: renamed from: a0 */
    public Drawable f78650a0;

    /* JADX INFO: renamed from: b */
    public ColorStateList f78651b;

    /* JADX INFO: renamed from: b0 */
    public Drawable f78652b0;

    /* JADX INFO: renamed from: c */
    public Drawable f78653c;

    /* JADX INFO: renamed from: c0 */
    public ValueAnimator f78654c0;

    /* JADX INFO: renamed from: d */
    public int f78655d;

    /* JADX INFO: renamed from: d0 */
    public c f78656d0;

    /* JADX INFO: renamed from: e */
    public int f78657e;

    /* JADX INFO: renamed from: e0 */
    public float f78658e0;

    /* JADX INFO: renamed from: f */
    public int f78659f;

    /* JADX INFO: renamed from: f0 */
    public boolean f78660f0;

    /* JADX INFO: renamed from: g */
    public float f78661g;

    /* JADX INFO: renamed from: g0 */
    public int f78662g0;

    /* JADX INFO: renamed from: h */
    public float f78663h;

    /* JADX INFO: renamed from: h0 */
    public int f78664h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f78665i0;

    /* JADX INFO: renamed from: j */
    public float f78666j;

    /* JADX INFO: renamed from: j0 */
    public int f78667j0;

    /* JADX INFO: renamed from: k */
    public int f78668k;

    /* JADX INFO: renamed from: k0 */
    public C8279a f78669k0;

    /* JADX INFO: renamed from: l */
    public boolean f78670l;

    /* JADX INFO: renamed from: x */
    public final FrameLayout f78671x;

    /* JADX INFO: renamed from: y */
    public final View f78672y;

    /* JADX INFO: renamed from: uf.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            C8279a c8279a;
            AbstractC23518d abstractC23518d = AbstractC23518d.this;
            ImageView imageView = abstractC23518d.f78641H;
            if (imageView.getVisibility() != 0 || (c8279a = abstractC23518d.f78669k0) == null) {
                return;
            }
            Rect rect = new Rect();
            imageView.getDrawingRect(rect);
            c8279a.setBounds(rect);
            c8279a.m10820i(imageView, null);
        }
    }

    /* JADX INFO: renamed from: uf.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f78674a;

        public b(int i10) {
            this.f78674a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int[] iArr = AbstractC23518d.f78638l0;
            AbstractC23518d.this.m29847i(this.f78674a);
        }
    }

    /* JADX INFO: renamed from: uf.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        /* JADX INFO: renamed from: a */
        public float mo29848a(float f10, float f11) {
            return 1.0f;
        }
    }

    /* JADX INFO: renamed from: uf.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends c {
        @Override // p900uf.AbstractC23518d.c
        /* JADX INFO: renamed from: a */
        public final float mo29848a(float f10, float f11) {
            return C7829b.m10265a(0.4f, 1.0f, f10);
        }
    }

    public AbstractC23518d(Context context) {
        super(context);
        this.f78649a = false;
        this.f78645T = -1;
        this.f78646U = 0;
        this.f78656d0 = f78639m0;
        this.f78658e0 = 0.0f;
        this.f78660f0 = false;
        this.f78662g0 = 0;
        this.f78664h0 = 0;
        this.f78665i0 = false;
        this.f78667j0 = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f78671x = (FrameLayout) findViewById(com.apple.android.music.R.id.navigation_bar_item_icon_container);
        this.f78672y = findViewById(com.apple.android.music.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.apple.android.music.R.id.navigation_bar_item_icon_view);
        this.f78641H = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.apple.android.music.R.id.navigation_bar_item_labels_group);
        this.f78642L = viewGroup;
        TextView textView = (TextView) findViewById(com.apple.android.music.R.id.navigation_bar_item_small_label_view);
        this.f78643M = textView;
        TextView textView2 = (TextView) findViewById(com.apple.android.music.R.id.navigation_bar_item_large_label_view);
        this.f78644Q = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f78655d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f78657e = viewGroup.getPaddingBottom();
        this.f78659f = getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.m3_navigation_item_active_indicator_label_padding);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        m29843a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX INFO: renamed from: f */
    public static void m29839f(TextView textView, int i10) {
        int iRound;
        textView.setTextAppearance(i10);
        Context context = textView.getContext();
        if (i10 == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, C7477a.f25363X);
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

    /* JADX INFO: renamed from: g */
    public static void m29840g(View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f78671x;
        return frameLayout != null ? frameLayout : this.f78641H;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof AbstractC23518d) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        C8279a c8279a = this.f78669k0;
        int minimumWidth = c8279a == null ? 0 : c8279a.getMinimumWidth() - this.f78669k0.f28740e.f28750b.f28769Y.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f78641H.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    /* JADX INFO: renamed from: h */
    public static void m29841h(View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: j */
    public static void m29842j(View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m29843a(float f10, float f11) {
        this.f78661g = f10 - f11;
        this.f78663h = (f11 * 1.0f) / f10;
        this.f78666j = (f10 * 1.0f) / f11;
    }

    /* JADX INFO: renamed from: b */
    public final void m29844b() {
        C8608h c8608h = this.f78647V;
        if (c8608h != null) {
            setChecked(c8608h.isChecked());
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    /* JADX INFO: renamed from: c */
    public final void mo11198c(C8608h c8608h) {
        this.f78647V = c8608h;
        setCheckable(c8608h.isCheckable());
        setChecked(c8608h.isChecked());
        setEnabled(c8608h.isEnabled());
        setIcon(c8608h.getIcon());
        setTitle(c8608h.f29886e);
        setId(c8608h.f29882a);
        if (!TextUtils.isEmpty(c8608h.f29898q)) {
            setContentDescription(c8608h.f29898q);
        }
        C21701b0.m28391a(this, !TextUtils.isEmpty(c8608h.f29899r) ? c8608h.f29899r : c8608h.f29886e);
        setVisibility(c8608h.isVisible() ? 0 : 8);
        this.f78649a = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m29845d() {
        Drawable rippleDrawable = this.f78653c;
        ColorStateList colorStateList = this.f78651b;
        FrameLayout frameLayout = this.f78671x;
        RippleDrawable rippleDrawable2 = null;
        boolean z10 = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f78660f0 && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(C25397a.m31413c(this.f78651b), null, activeIndicatorDrawable);
                z10 = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(C25397a.m31411a(this.f78651b), null, null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable2);
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setBackground(rippleDrawable);
        setDefaultFocusHighlightEnabled(z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f78671x;
        if (frameLayout != null && this.f78660f0) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public final void m29846e(float f10, float f11) {
        View view = this.f78672y;
        if (view != null) {
            c cVar = this.f78656d0;
            cVar.getClass();
            view.setScaleX(C7829b.m10265a(0.4f, 1.0f, f10));
            view.setScaleY(cVar.mo29848a(f10, f11));
            view.setAlpha(C7829b.m10266b(0.0f, 1.0f, f11 == 0.0f ? 0.8f : 0.0f, f11 == 0.0f ? 1.0f : 0.2f, f10));
        }
        this.f78658e0 = f10;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f78672y;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public C8279a getBadge() {
        return this.f78669k0;
    }

    public int getItemBackgroundResId() {
        return com.apple.android.music.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k.a
    public C8608h getItemData() {
        return this.f78647V;
    }

    public int getItemDefaultMarginResId() {
        return com.apple.android.music.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f78645T;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f78642L;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + (viewGroup.getVisibility() == 0 ? this.f78659f : 0) + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f78642L;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    /* JADX INFO: renamed from: i */
    public final void m29847i(int i10) {
        View view = this.f78672y;
        if (view == null || i10 <= 0) {
            return;
        }
        int iMin = Math.min(this.f78662g0, i10 - (this.f78667j0 * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.f78665i0 && this.f78668k == 2) ? iMin : this.f78664h0;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        C8608h c8608h = this.f78647V;
        if (c8608h != null && c8608h.isCheckable() && this.f78647V.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f78638l0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C8279a c8279a = this.f78669k0;
        if (c8279a != null && c8279a.isVisible()) {
            C8608h c8608h = this.f78647V;
            CharSequence charSequence = c8608h.f29886e;
            if (!TextUtils.isEmpty(c8608h.f29898q)) {
                charSequence = this.f78647V.f29898q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f78669k0.m10814c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo(C25281j.e.m31356a(0, 1, getItemVisiblePosition(), 1, false, isSelected()).f86705a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C25281j.a.f86688g.f86700a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.apple.android.music.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new b(i10));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f78672y;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        m29845d();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f78660f0 = z10;
        m29845d();
        View view = this.f78672y;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.f78664h0 = i10;
        m29847i(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.f78659f != i10) {
            this.f78659f = i10;
            m29844b();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        this.f78667j0 = i10;
        m29847i(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f78665i0 = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f78662g0 = i10;
        m29847i(getWidth());
    }

    public void setBadge(C8279a c8279a) {
        C8279a c8279a2 = this.f78669k0;
        if (c8279a2 == c8279a) {
            return;
        }
        boolean z10 = c8279a2 != null;
        ImageView imageView = this.f78641H;
        if (z10 && imageView != null && c8279a2 != null) {
            setClipChildren(true);
            setClipToPadding(true);
            C8279a c8279a3 = this.f78669k0;
            if (c8279a3 != null) {
                if (c8279a3.m10815d() != null) {
                    c8279a3.m10815d().setForeground(null);
                } else {
                    imageView.getOverlay().remove(c8279a3);
                }
            }
            this.f78669k0 = null;
        }
        this.f78669k0 = c8279a;
        if (imageView == null || c8279a == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        C8279a c8279a4 = this.f78669k0;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        c8279a4.setBounds(rect);
        c8279a4.m10820i(imageView, null);
        if (c8279a4.m10815d() != null) {
            c8279a4.m10815d().setForeground(c8279a4);
        } else {
            imageView.getOverlay().add(c8279a4);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    public void setChecked(boolean z10) {
        TextView textView = this.f78644Q;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f78643M;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f10 = z10 ? 1.0f : 0.0f;
        if (this.f78660f0 && this.f78649a) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (isAttachedToWindow()) {
                ValueAnimator valueAnimator = this.f78654c0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.f78654c0 = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f78658e0, f10);
                this.f78654c0 = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new C23519e(this, f10));
                this.f78654c0.setInterpolator(C23338k.m29647d(getContext(), com.apple.android.music.R.attr.motionEasingEmphasizedInterpolator, C7829b.f26709b));
                this.f78654c0.setDuration(C23338k.m29646c(getContext(), com.apple.android.music.R.attr.motionDurationLong2, getResources().getInteger(com.apple.android.music.R.integer.material_motion_duration_long_1)));
                this.f78654c0.start();
            } else {
                m29846e(f10, f10);
            }
        } else {
            m29846e(f10, f10);
        }
        int i10 = this.f78668k;
        ViewGroup viewGroup = this.f78642L;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    m29841h(getIconOrContainer(), this.f78655d, 49);
                    m29842j(viewGroup, this.f78657e);
                    textView.setVisibility(0);
                } else {
                    m29841h(getIconOrContainer(), this.f78655d, 17);
                    m29842j(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i10 == 1) {
                m29842j(viewGroup, this.f78657e);
                if (z10) {
                    m29841h(getIconOrContainer(), (int) (this.f78655d + this.f78661g), 49);
                    m29840g(textView, 1.0f, 1.0f, 0);
                    float f11 = this.f78663h;
                    m29840g(textView2, f11, f11, 4);
                } else {
                    m29841h(getIconOrContainer(), this.f78655d, 49);
                    float f12 = this.f78666j;
                    m29840g(textView, f12, f12, 4);
                    m29840g(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                m29841h(getIconOrContainer(), this.f78655d, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.f78670l) {
            if (z10) {
                m29841h(getIconOrContainer(), this.f78655d, 49);
                m29842j(viewGroup, this.f78657e);
                textView.setVisibility(0);
            } else {
                m29841h(getIconOrContainer(), this.f78655d, 17);
                m29842j(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            m29842j(viewGroup, this.f78657e);
            if (z10) {
                m29841h(getIconOrContainer(), (int) (this.f78655d + this.f78661g), 49);
                m29840g(textView, 1.0f, 1.0f, 0);
                float f13 = this.f78663h;
                m29840g(textView2, f13, f13, 4);
            } else {
                m29841h(getIconOrContainer(), this.f78655d, 49);
                float f14 = this.f78666j;
                m29840g(textView, f14, f14, 4);
                m29840g(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f78643M.setEnabled(z10);
        this.f78644Q.setEnabled(z10);
        this.f78641H.setEnabled(z10);
        if (!z10) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.f.m30950a(this, null);
        } else {
            PointerIcon systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            C24861E.f.m30950a(this, systemIcon);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f78650a0) {
            return;
        }
        this.f78650a0 = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f78652b0 = drawable;
            ColorStateList colorStateList = this.f78648W;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f78641H.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        ImageView imageView = this.f78641H;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f78648W = colorStateList;
        if (this.f78647V == null || (drawable = this.f78652b0) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.f78652b0.invalidateSelf();
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : getContext().getDrawable(i10));
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f78657e != i10) {
            this.f78657e = i10;
            m29844b();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f78655d != i10) {
            this.f78655d = i10;
            m29844b();
        }
    }

    public void setItemPosition(int i10) {
        this.f78645T = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f78651b = colorStateList;
        m29845d();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f78668k != i10) {
            this.f78668k = i10;
            if (this.f78665i0 && i10 == 2) {
                this.f78656d0 = f78640n0;
            } else {
                this.f78656d0 = f78639m0;
            }
            m29847i(getWidth());
            m29844b();
        }
    }

    public void setShifting(boolean z10) {
        if (this.f78670l != z10) {
            this.f78670l = z10;
            m29844b();
        }
    }

    public void setTextAppearanceActive(int i10) {
        this.f78646U = i10;
        TextView textView = this.f78644Q;
        m29839f(textView, i10);
        m29843a(this.f78643M.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.f78646U);
        TextView textView = this.f78644Q;
        textView.setTypeface(textView.getTypeface(), z10 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i10) {
        TextView textView = this.f78643M;
        m29839f(textView, i10);
        m29843a(textView.getTextSize(), this.f78644Q.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f78643M.setTextColor(colorStateList);
            this.f78644Q.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f78643M.setText(charSequence);
        this.f78644Q.setText(charSequence);
        C8608h c8608h = this.f78647V;
        if (c8608h == null || TextUtils.isEmpty(c8608h.f29898q)) {
            setContentDescription(charSequence);
        }
        C8608h c8608h2 = this.f78647V;
        if (c8608h2 != null && !TextUtils.isEmpty(c8608h2.f29899r)) {
            charSequence = this.f78647V.f29899r;
        }
        C21701b0.m28391a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f78653c = drawable;
        m29845d();
    }
}
