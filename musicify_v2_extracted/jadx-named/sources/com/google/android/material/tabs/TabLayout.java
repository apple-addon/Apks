package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import nf.C20870a;
import p037Bf.C0385g;
import p041Bj.C0433a;
import p124Ff.C1426a;
import p124Ff.C1427b;
import p124Ff.C1428c;
import p186If.C2395a;
import p279N5.C3874b0;
import p472We.C7477a;
import p491Xe.C7829b;
import p532Ze.C8279a;
import p701j.C19253a;
import p742l2.C20117a;
import p821q.C21701b0;
import p855rf.C22957A;
import p855rf.C22984x;
import p922w2.C24288c;
import p922w2.C24289d;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25115b;
import p956xf.C25116c;
import p965y2.C25281j;
import p968y5.AbstractC25286a;
import p977yf.C25397a;
import tf.C23338k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@ViewPager.InterfaceC9519e
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: B0 */
    public static final C24289d f56560B0 = new C24289d(16);

    /* JADX INFO: renamed from: A0 */
    public final C24288c f56561A0;

    /* JADX INFO: renamed from: H */
    public ColorStateList f56562H;

    /* JADX INFO: renamed from: L */
    public Drawable f56563L;

    /* JADX INFO: renamed from: M */
    public int f56564M;

    /* JADX INFO: renamed from: Q */
    public final PorterDuff.Mode f56565Q;

    /* JADX INFO: renamed from: T */
    public final float f56566T;

    /* JADX INFO: renamed from: U */
    public final float f56567U;

    /* JADX INFO: renamed from: V */
    public final int f56568V;

    /* JADX INFO: renamed from: W */
    public int f56569W;

    /* JADX INFO: renamed from: a */
    public int f56570a;

    /* JADX INFO: renamed from: a0 */
    public final int f56571a0;

    /* JADX INFO: renamed from: b */
    public final ArrayList<C17675g> f56572b;

    /* JADX INFO: renamed from: b0 */
    public final int f56573b0;

    /* JADX INFO: renamed from: c */
    public C17675g f56574c;

    /* JADX INFO: renamed from: c0 */
    public final int f56575c0;

    /* JADX INFO: renamed from: d */
    public final C17674f f56576d;

    /* JADX INFO: renamed from: d0 */
    public final int f56577d0;

    /* JADX INFO: renamed from: e */
    public final int f56578e;

    /* JADX INFO: renamed from: e0 */
    public int f56579e0;

    /* JADX INFO: renamed from: f */
    public final int f56580f;

    /* JADX INFO: renamed from: f0 */
    public final int f56581f0;

    /* JADX INFO: renamed from: g */
    public final int f56582g;

    /* JADX INFO: renamed from: g0 */
    public int f56583g0;

    /* JADX INFO: renamed from: h */
    public final int f56584h;

    /* JADX INFO: renamed from: h0 */
    public int f56585h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f56586i0;

    /* JADX INFO: renamed from: j */
    public final int f56587j;

    /* JADX INFO: renamed from: j0 */
    public boolean f56588j0;

    /* JADX INFO: renamed from: k */
    public final int f56589k;

    /* JADX INFO: renamed from: k0 */
    public int f56590k0;

    /* JADX INFO: renamed from: l */
    public final int f56591l;

    /* JADX INFO: renamed from: l0 */
    public int f56592l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f56593m0;

    /* JADX INFO: renamed from: n0 */
    public C17679a f56594n0;

    /* JADX INFO: renamed from: o0 */
    public final TimeInterpolator f56595o0;

    /* JADX INFO: renamed from: p0 */
    public InterfaceC17671c f56596p0;

    /* JADX INFO: renamed from: q0 */
    public final ArrayList<InterfaceC17671c> f56597q0;

    /* JADX INFO: renamed from: r0 */
    public C17678j f56598r0;

    /* JADX INFO: renamed from: s0 */
    public ValueAnimator f56599s0;

    /* JADX INFO: renamed from: t0 */
    public ViewPager f56600t0;

    /* JADX INFO: renamed from: u0 */
    public AbstractC25286a f56601u0;

    /* JADX INFO: renamed from: v0 */
    public C17673e f56602v0;

    /* JADX INFO: renamed from: w0 */
    public C17676h f56603w0;

    /* JADX INFO: renamed from: x */
    public ColorStateList f56604x;

    /* JADX INFO: renamed from: x0 */
    public C17670b f56605x0;

    /* JADX INFO: renamed from: y */
    public ColorStateList f56606y;

    /* JADX INFO: renamed from: y0 */
    public boolean f56607y0;

    /* JADX INFO: renamed from: z0 */
    public int f56608z0;

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17669a implements ValueAnimator.AnimatorUpdateListener {
        public C17669a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17670b implements ViewPager.InterfaceC9523i {

        /* JADX INFO: renamed from: a */
        public boolean f56610a;

        public C17670b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9523i
        /* JADX INFO: renamed from: a */
        public final void mo13899a(ViewPager viewPager, AbstractC25286a abstractC25286a) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f56600t0 == viewPager) {
                tabLayout.m22516m(abstractC25286a, this.f56610a);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface InterfaceC17671c<T extends C17675g> {
        /* JADX INFO: renamed from: a */
        void mo16536a(T t9);

        /* JADX INFO: renamed from: b */
        void mo16537b(T t9);
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC17672d extends InterfaceC17671c<C17675g> {
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C17673e extends DataSetObserver {
        public C17673e() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            TabLayout.this.m22513j();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            TabLayout.this.m22513j();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C17674f extends LinearLayout {

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int f56613c = 0;

        /* JADX INFO: renamed from: a */
        public ValueAnimator f56614a;

        /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ View f56616a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f56617b;

            public a(View view, View view2) {
                this.f56616a = view;
                this.f56617b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C17674f.this.m22522c(this.f56616a, this.f56617b, valueAnimator.getAnimatedFraction());
            }
        }

        public C17674f(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* JADX INFO: renamed from: a */
        public final void m22520a(int i10) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f56608z0 == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i10);
                C17679a c17679a = tabLayout.f56594n0;
                Drawable drawable = tabLayout.f56563L;
                c17679a.getClass();
                RectF rectFM22533a = C17679a.m22533a(tabLayout, childAt);
                drawable.setBounds((int) rectFM22533a.left, drawable.getBounds().top, (int) rectFM22533a.right, drawable.getBounds().bottom);
                tabLayout.f56570a = i10;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m22521b(int i10) {
            TabLayout tabLayout = TabLayout.this;
            Rect bounds = tabLayout.f56563L.getBounds();
            tabLayout.f56563L.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        /* JADX INFO: renamed from: c */
        public final void m22522c(View view, View view2, float f10) {
            TabLayout tabLayout = TabLayout.this;
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = tabLayout.f56563L;
                drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f56563L.getBounds().bottom);
            } else {
                tabLayout.f56594n0.mo2452b(tabLayout, view, view2, f10, tabLayout.f56563L);
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }

        /* JADX INFO: renamed from: d */
        public final void m22523d(int i10, int i11, boolean z10) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f56570a == i10) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                m22520a(tabLayout.getSelectedTabPosition());
                return;
            }
            tabLayout.f56570a = i10;
            a aVar = new a(childAt, childAt2);
            if (!z10) {
                this.f56614a.removeAllUpdateListeners();
                this.f56614a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f56614a = valueAnimator;
            valueAnimator.setInterpolator(tabLayout.f56595o0);
            valueAnimator.setDuration(i11);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        @Override // android.view.View
        public final void draw(Canvas canvas) {
            int height;
            TabLayout tabLayout = TabLayout.this;
            int iHeight = tabLayout.f56563L.getBounds().height();
            if (iHeight < 0) {
                iHeight = tabLayout.f56563L.getIntrinsicHeight();
            }
            int i10 = tabLayout.f56583g0;
            if (i10 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i10 != 1) {
                height = 0;
                if (i10 != 2) {
                    iHeight = i10 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (tabLayout.f56563L.getBounds().width() > 0) {
                Rect bounds = tabLayout.f56563L.getBounds();
                tabLayout.f56563L.setBounds(bounds.left, height, bounds.right, iHeight);
                tabLayout.f56563L.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f56614a;
            TabLayout tabLayout = TabLayout.this;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                m22523d(tabLayout.getSelectedTabPosition(), -1, false);
                return;
            }
            if (tabLayout.f56570a == -1) {
                tabLayout.f56570a = tabLayout.getSelectedTabPosition();
            }
            m22520a(tabLayout.f56570a);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.f56579e0 == 1 || tabLayout.f56585h0 == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) C22957A.m29277c(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    tabLayout.f56579e0 = 0;
                    tabLayout.m22519p(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17675g {

        /* JADX INFO: renamed from: a */
        public Drawable f56619a;

        /* JADX INFO: renamed from: b */
        public CharSequence f56620b;

        /* JADX INFO: renamed from: c */
        public CharSequence f56621c;

        /* JADX INFO: renamed from: d */
        public int f56622d = -1;

        /* JADX INFO: renamed from: e */
        public View f56623e;

        /* JADX INFO: renamed from: f */
        public TabLayout f56624f;

        /* JADX INFO: renamed from: g */
        public C17677i f56625g;

        /* JADX INFO: renamed from: a */
        public final void m22524a(Drawable drawable) {
            this.f56619a = drawable;
            TabLayout tabLayout = this.f56624f;
            if (tabLayout.f56579e0 == 1 || tabLayout.f56585h0 == 2) {
                tabLayout.m22519p(true);
            }
            C17677i c17677i = this.f56625g;
            if (c17677i != null) {
                c17677i.m22529d();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m22525b(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f56621c) && !TextUtils.isEmpty(charSequence)) {
                this.f56625g.setContentDescription(charSequence);
            }
            this.f56620b = charSequence;
            C17677i c17677i = this.f56625g;
            if (c17677i != null) {
                c17677i.m22529d();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17676h implements ViewPager.InterfaceC9524j {

        /* JADX INFO: renamed from: a */
        public final WeakReference<TabLayout> f56626a;

        /* JADX INFO: renamed from: b */
        public int f56627b;

        /* JADX INFO: renamed from: c */
        public int f56628c;

        public C17676h(TabLayout tabLayout) {
            this.f56626a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: a */
        public final void mo13900a(float f10, int i10, int i11) {
            TabLayout tabLayout = this.f56626a.get();
            if (tabLayout != null) {
                int i12 = this.f56628c;
                boolean z10 = true;
                if (i12 == 2 && this.f56627b != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.f56627b == 0) {
                    z10 = false;
                }
                tabLayout.m22517n(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: b */
        public final void mo13901b(int i10) {
            this.f56627b = this.f56628c;
            this.f56628c = i10;
            TabLayout tabLayout = this.f56626a.get();
            if (tabLayout != null) {
                tabLayout.f56608z0 = this.f56628c;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: c */
        public final void mo13902c(int i10) {
            TabLayout tabLayout = this.f56626a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f56628c;
            tabLayout.m22515l(tabLayout.m22511h(i10), i11 == 0 || (i11 == 2 && this.f56627b == 0));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$i */
    /* JADX INFO: compiled from: MusicApp */
    public final class C17677i extends LinearLayout {

        /* JADX INFO: renamed from: x */
        public static final /* synthetic */ int f56629x = 0;

        /* JADX INFO: renamed from: a */
        public C17675g f56630a;

        /* JADX INFO: renamed from: b */
        public TextView f56631b;

        /* JADX INFO: renamed from: c */
        public ImageView f56632c;

        /* JADX INFO: renamed from: d */
        public View f56633d;

        /* JADX INFO: renamed from: e */
        public C8279a f56634e;

        /* JADX INFO: renamed from: f */
        public View f56635f;

        /* JADX INFO: renamed from: g */
        public TextView f56636g;

        /* JADX INFO: renamed from: h */
        public ImageView f56637h;

        /* JADX INFO: renamed from: j */
        public Drawable f56638j;

        /* JADX INFO: renamed from: k */
        public int f56639k;

        public C17677i(Context context) {
            super(context);
            this.f56639k = 2;
            m22530e(context);
            int i10 = TabLayout.this.f56578e;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            setPaddingRelative(i10, TabLayout.this.f56580f, TabLayout.this.f56582g, TabLayout.this.f56584h);
            setGravity(17);
            setOrientation(!TabLayout.this.f56586i0 ? 1 : 0);
            setClickable(true);
            C24861E.f.m30950a(this, PointerIcon.getSystemIcon(getContext(), 1002));
        }

        private C8279a getBadge() {
            return this.f56634e;
        }

        private C8279a getOrCreateBadge() {
            if (this.f56634e == null) {
                this.f56634e = new C8279a(getContext(), null);
            }
            m22527b();
            C8279a c8279a = this.f56634e;
            if (c8279a != null) {
                return c8279a;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* JADX INFO: renamed from: a */
        public final void m22526a() {
            if (this.f56634e != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.f56633d;
                if (view != null) {
                    C8279a c8279a = this.f56634e;
                    if (c8279a != null) {
                        if (c8279a.m10815d() != null) {
                            c8279a.m10815d().setForeground(null);
                        } else {
                            view.getOverlay().remove(c8279a);
                        }
                    }
                    this.f56633d = null;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m22527b() {
            C17675g c17675g;
            if (this.f56634e != null) {
                if (this.f56635f != null) {
                    m22526a();
                    return;
                }
                ImageView imageView = this.f56632c;
                if (imageView != null && (c17675g = this.f56630a) != null && c17675g.f56619a != null) {
                    if (this.f56633d == imageView) {
                        m22528c(imageView);
                        return;
                    }
                    m22526a();
                    ImageView imageView2 = this.f56632c;
                    if (this.f56634e == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    C8279a c8279a = this.f56634e;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    c8279a.setBounds(rect);
                    c8279a.m10820i(imageView2, null);
                    if (c8279a.m10815d() != null) {
                        c8279a.m10815d().setForeground(c8279a);
                    } else {
                        imageView2.getOverlay().add(c8279a);
                    }
                    this.f56633d = imageView2;
                    return;
                }
                TextView textView = this.f56631b;
                if (textView == null || this.f56630a == null) {
                    m22526a();
                    return;
                }
                if (this.f56633d == textView) {
                    m22528c(textView);
                    return;
                }
                m22526a();
                TextView textView2 = this.f56631b;
                if (this.f56634e == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                C8279a c8279a2 = this.f56634e;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                c8279a2.setBounds(rect2);
                c8279a2.m10820i(textView2, null);
                if (c8279a2.m10815d() != null) {
                    c8279a2.m10815d().setForeground(c8279a2);
                } else {
                    textView2.getOverlay().add(c8279a2);
                }
                this.f56633d = textView2;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m22528c(View view) {
            C8279a c8279a = this.f56634e;
            if (c8279a == null || view != this.f56633d) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            c8279a.setBounds(rect);
            c8279a.m10820i(view, null);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0020  */
        /* JADX INFO: renamed from: d */
        public final void m22529d() {
            boolean z10;
            m22531f();
            C17675g c17675g = this.f56630a;
            if (c17675g == null) {
                z10 = false;
            } else {
                TabLayout tabLayout = c17675g.f56624f;
                if (tabLayout == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                if (selectedTabPosition == -1 || selectedTabPosition != c17675g.f56622d) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            setSelected(z10);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f56638j;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f56638j.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m22530e(Context context) {
            TabLayout tabLayout = TabLayout.this;
            int i10 = tabLayout.f56568V;
            if (i10 != 0) {
                Drawable drawableM810f = C0433a.m810f(context, i10);
                this.f56638j = drawableM810f;
                if (drawableM810f != null && drawableM810f.isStateful()) {
                    this.f56638j.setState(getDrawableState());
                }
            } else {
                this.f56638j = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (tabLayout.f56562H != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListM31411a = C25397a.m31411a(tabLayout.f56562H);
                boolean z10 = tabLayout.f56593m0;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z10) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListM31411a, gradientDrawable3, z10 ? null : gradientDrawable2);
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            setBackground(rippleDrawable);
            tabLayout.invalidate();
        }

        /* JADX INFO: renamed from: f */
        public final void m22531f() {
            int i10;
            ViewParent parent;
            C17675g c17675g = this.f56630a;
            View view = c17675g != null ? c17675g.f56623e : null;
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.f56635f;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f56635f);
                    }
                    addView(view);
                }
                this.f56635f = view;
                TextView textView = this.f56631b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f56632c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f56632c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.f56636g = textView2;
                if (textView2 != null) {
                    this.f56639k = textView2.getMaxLines();
                }
                this.f56637h = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view3 = this.f56635f;
                if (view3 != null) {
                    removeView(view3);
                    this.f56635f = null;
                }
                this.f56636g = null;
                this.f56637h = null;
            }
            if (this.f56635f == null) {
                if (this.f56632c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.apple.android.music.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f56632c = imageView2;
                    addView(imageView2, 0);
                }
                if (this.f56631b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.apple.android.music.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f56631b = textView3;
                    addView(textView3);
                    this.f56639k = this.f56631b.getMaxLines();
                }
                TextView textView4 = this.f56631b;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f56587j);
                if (!isSelected() || (i10 = tabLayout.f56591l) == -1) {
                    this.f56631b.setTextAppearance(tabLayout.f56589k);
                } else {
                    this.f56631b.setTextAppearance(i10);
                }
                ColorStateList colorStateList = tabLayout.f56604x;
                if (colorStateList != null) {
                    this.f56631b.setTextColor(colorStateList);
                }
                m22532g(this.f56631b, this.f56632c, true);
                m22527b();
                ImageView imageView3 = this.f56632c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC17680b(this, imageView3));
                }
                TextView textView5 = this.f56631b;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC17680b(this, textView5));
                }
            } else {
                TextView textView6 = this.f56636g;
                if (textView6 != null || this.f56637h != null) {
                    m22532g(textView6, this.f56637h, false);
                }
            }
            if (c17675g == null || TextUtils.isEmpty(c17675g.f56621c)) {
                return;
            }
            setContentDescription(c17675g.f56621c);
        }

        /* JADX INFO: renamed from: g */
        public final void m22532g(TextView textView, ImageView imageView, boolean z10) {
            boolean z11;
            Drawable drawable;
            C17675g c17675g = this.f56630a;
            Drawable drawableMutate = (c17675g == null || (drawable = c17675g.f56619a) == null) ? null : drawable.mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                drawableMutate.setTintList(tabLayout.f56606y);
                PorterDuff.Mode mode = tabLayout.f56565Q;
                if (mode != null) {
                    drawableMutate.setTintMode(mode);
                }
            }
            C17675g c17675g2 = this.f56630a;
            CharSequence charSequence = c17675g2 != null ? c17675g2.f56620b : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (zIsEmpty) {
                    z11 = false;
                } else {
                    this.f56630a.getClass();
                    z11 = true;
                }
                textView.setText(!zIsEmpty ? charSequence : null);
                textView.setVisibility(z11 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z11 = false;
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iM29277c = (z11 && imageView.getVisibility() == 0) ? (int) C22957A.m29277c(getContext(), 8) : 0;
                if (tabLayout.f56586i0) {
                    if (iM29277c != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iM29277c);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iM29277c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iM29277c;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C17675g c17675g3 = this.f56630a;
            CharSequence charSequence2 = c17675g3 != null ? c17675g3.f56621c : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            C21701b0.m28391a(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.f56631b, this.f56632c, this.f56635f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f56631b, this.f56632c, this.f56635f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public C17675g getTab() {
            return this.f56630a;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C8279a c8279a = this.f56634e;
            if (c8279a != null && c8279a.isVisible()) {
                accessibilityNodeInfo.setContentDescription(this.f56634e.m10814c());
            }
            accessibilityNodeInfo.setCollectionItemInfo(C25281j.e.m31356a(0, 1, this.f56630a.f56622d, 1, false, isSelected()).f86705a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C25281j.a.f86688g.f86700a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.apple.android.music.R.string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(tabLayout.f56569W, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f56631b != null) {
                float f10 = tabLayout.f56566T;
                int i12 = this.f56639k;
                ImageView imageView = this.f56632c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f56631b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = tabLayout.f56567U;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f56631b.getTextSize();
                int lineCount = this.f56631b.getLineCount();
                int maxLines = this.f56631b.getMaxLines();
                if (f10 != textSize || (maxLines >= 0 && i12 != maxLines)) {
                    if (tabLayout.f56585h0 == 1 && f10 > textSize && lineCount == 1) {
                        Layout layout = this.f56631b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f10 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f56631b.setTextSize(0, f10);
                    this.f56631b.setMaxLines(i12);
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f56630a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            C17675g c17675g = this.f56630a;
            TabLayout tabLayout = c17675g.f56624f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m22515l(c17675g, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.f56631b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f56632c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f56635f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(C17675g c17675g) {
            if (c17675g != this.f56630a) {
                this.f56630a = c17675g;
                m22529d();
            }
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        ArrayList<C17675g> arrayList = this.f56572b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C17675g c17675g = arrayList.get(i10);
            if (c17675g != null && c17675g.f56619a != null && !TextUtils.isEmpty(c17675g.f56620b)) {
                return !this.f56586i0 ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.f56571a0;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.f56585h0;
        if (i11 == 0 || i11 == 2) {
            return this.f56575c0;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f56576d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i10) {
        C17674f c17674f = this.f56576d;
        int childCount = c17674f.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = c17674f.getChildAt(i11);
                if ((i11 != i10 || childAt.isSelected()) && (i11 == i10 || !childAt.isSelected())) {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                } else {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                    if (childAt instanceof C17677i) {
                        ((C17677i) childAt).m22531f();
                    }
                }
                i11++;
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public final void m22504a(InterfaceC17671c interfaceC17671c) {
        ArrayList<InterfaceC17671c> arrayList = this.f56597q0;
        if (arrayList.contains(interfaceC17671c)) {
            return;
        }
        arrayList.add(interfaceC17671c);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        m22506c(view);
    }

    /* JADX INFO: renamed from: b */
    public final void m22505b(C17675g c17675g, boolean z10) {
        ArrayList<C17675g> arrayList = this.f56572b;
        int size = arrayList.size();
        if (c17675g.f56624f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        c17675g.f56622d = size;
        arrayList.add(size, c17675g);
        int size2 = arrayList.size();
        int i10 = -1;
        for (int i11 = size + 1; i11 < size2; i11++) {
            if (arrayList.get(i11).f56622d == this.f56570a) {
                i10 = i11;
            }
            arrayList.get(i11).f56622d = i11;
        }
        this.f56570a = i10;
        C17677i c17677i = c17675g.f56625g;
        c17677i.setSelected(false);
        c17677i.setActivated(false);
        int i12 = c17675g.f56622d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.f56585h0 == 1 && this.f56579e0 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.f56576d.addView(c17677i, i12, layoutParams);
        if (z10) {
            TabLayout tabLayout = c17675g.f56624f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m22515l(c17675g, true);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m22506c(View view) {
        if (!(view instanceof C1428c)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        C1428c c1428c = (C1428c) view;
        C17675g c17675gM22512i = m22512i();
        CharSequence charSequence = c1428c.f4423a;
        if (charSequence != null) {
            c17675gM22512i.m22525b(charSequence);
        }
        Drawable drawable = c1428c.f4424b;
        if (drawable != null) {
            c17675gM22512i.m22524a(drawable);
        }
        int i10 = c1428c.f4425c;
        if (i10 != 0) {
            c17675gM22512i.f56623e = LayoutInflater.from(c17675gM22512i.f56625g.getContext()).inflate(i10, (ViewGroup) c17675gM22512i.f56625g, false);
            C17677i c17677i = c17675gM22512i.f56625g;
            if (c17677i != null) {
                c17677i.m22529d();
            }
        }
        if (!TextUtils.isEmpty(c1428c.getContentDescription())) {
            c17675gM22512i.f56621c = c1428c.getContentDescription();
            C17677i c17677i2 = c17675gM22512i.f56625g;
            if (c17677i2 != null) {
                c17677i2.m22529d();
            }
        }
        m22505b(c17675gM22512i, this.f56572b.isEmpty());
    }

    /* JADX INFO: renamed from: d */
    public final void m22507d(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (isLaidOut()) {
                C17674f c17674f = this.f56576d;
                int childCount = c17674f.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    if (c17674f.getChildAt(i11).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iM22509f = m22509f(0.0f, i10);
                if (scrollX != iM22509f) {
                    m22510g();
                    this.f56599s0.setIntValues(scrollX, iM22509f);
                    this.f56599s0.start();
                }
                ValueAnimator valueAnimator = c17674f.f56614a;
                if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f56570a != i10) {
                    c17674f.f56614a.cancel();
                }
                c17674f.m22523d(i10, this.f56581f0, true);
                return;
            }
        }
        m22517n(i10, 0.0f, true, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX INFO: renamed from: e */
    public final void m22508e() {
        int i10 = this.f56585h0;
        int iMax = (i10 == 0 || i10 == 2) ? Math.max(0, this.f56577d0 - this.f56578e) : 0;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C17674f c17674f = this.f56576d;
        c17674f.setPaddingRelative(iMax, 0, 0, 0);
        int i11 = this.f56585h0;
        if (i11 == 0) {
            int i12 = this.f56579e0;
            if (i12 == 0) {
                c17674f.setGravity(8388611);
            } else if (i12 == 1) {
                c17674f.setGravity(1);
            } else if (i12 == 2) {
                c17674f.setGravity(8388611);
            }
        } else if (i11 == 1 || i11 == 2) {
            c17674f.setGravity(1);
        }
        m22519p(true);
    }

    /* JADX INFO: renamed from: f */
    public final int m22509f(float f10, int i10) {
        C17674f c17674f;
        View childAt;
        int i11 = this.f56585h0;
        if ((i11 != 0 && i11 != 2) || (childAt = (c17674f = this.f56576d).getChildAt(i10)) == null) {
            return 0;
        }
        int i12 = i10 + 1;
        View childAt2 = i12 < c17674f.getChildCount() ? c17674f.getChildAt(i12) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f10);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return getLayoutDirection() == 0 ? left + i13 : left - i13;
    }

    /* JADX INFO: renamed from: g */
    public final void m22510g() {
        if (this.f56599s0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f56599s0 = valueAnimator;
            valueAnimator.setInterpolator(this.f56595o0);
            this.f56599s0.setDuration(this.f56581f0);
            this.f56599s0.addUpdateListener(new C17669a());
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        C17675g c17675g = this.f56574c;
        if (c17675g != null) {
            return c17675g.f56622d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f56572b.size();
    }

    public int getTabGravity() {
        return this.f56579e0;
    }

    public ColorStateList getTabIconTint() {
        return this.f56606y;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f56592l0;
    }

    public int getTabIndicatorGravity() {
        return this.f56583g0;
    }

    public int getTabMaxWidth() {
        return this.f56569W;
    }

    public int getTabMode() {
        return this.f56585h0;
    }

    public ColorStateList getTabRippleColor() {
        return this.f56562H;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f56563L;
    }

    public ColorStateList getTabTextColors() {
        return this.f56604x;
    }

    /* JADX INFO: renamed from: h */
    public final C17675g m22511h(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return this.f56572b.get(i10);
    }

    /* JADX INFO: renamed from: i */
    public final C17675g m22512i() {
        C17675g c17675g = (C17675g) f56560B0.mo30512a();
        if (c17675g == null) {
            c17675g = new C17675g();
        }
        c17675g.f56624f = this;
        C24288c c24288c = this.f56561A0;
        C17677i c17677i = c24288c != null ? (C17677i) c24288c.mo30512a() : null;
        if (c17677i == null) {
            c17677i = new C17677i(getContext());
        }
        c17677i.setTab(c17675g);
        c17677i.setFocusable(true);
        c17677i.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(c17675g.f56621c)) {
            c17677i.setContentDescription(c17675g.f56620b);
        } else {
            c17677i.setContentDescription(c17675g.f56621c);
        }
        c17675g.f56625g = c17677i;
        return c17675g;
    }

    /* JADX INFO: renamed from: j */
    public final void m22513j() {
        int currentItem;
        m22514k();
        AbstractC25286a abstractC25286a = this.f56601u0;
        if (abstractC25286a != null) {
            int iMo16520c = abstractC25286a.mo16520c();
            for (int i10 = 0; i10 < iMo16520c; i10++) {
                C17675g c17675gM22512i = m22512i();
                c17675gM22512i.m22525b(this.f56601u0.mo16521e(i10));
                m22505b(c17675gM22512i, false);
            }
            ViewPager viewPager = this.f56600t0;
            if (viewPager == null || iMo16520c <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m22515l(m22511h(currentItem), true);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m22514k() {
        C17674f c17674f = this.f56576d;
        int childCount = c17674f.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            C17677i c17677i = (C17677i) c17674f.getChildAt(childCount);
            c17674f.removeViewAt(childCount);
            if (c17677i != null) {
                c17677i.setTab(null);
                c17677i.setSelected(false);
                this.f56561A0.mo30513b(c17677i);
            }
            requestLayout();
        }
        Iterator<C17675g> it = this.f56572b.iterator();
        while (it.hasNext()) {
            C17675g next = it.next();
            it.remove();
            next.f56624f = null;
            next.f56625g = null;
            next.f56619a = null;
            next.f56620b = null;
            next.f56621c = null;
            next.f56622d = -1;
            next.f56623e = null;
            f56560B0.mo30513b(next);
        }
        this.f56574c = null;
    }

    /* JADX INFO: renamed from: l */
    public final void m22515l(C17675g c17675g, boolean z10) {
        TabLayout tabLayout;
        C17675g c17675g2 = this.f56574c;
        ArrayList<InterfaceC17671c> arrayList = this.f56597q0;
        if (c17675g2 == c17675g) {
            if (c17675g2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    arrayList.get(size).mo16537b(c17675g);
                }
                m22507d(c17675g.f56622d);
                return;
            }
            return;
        }
        int i10 = c17675g != null ? c17675g.f56622d : -1;
        if (z10) {
            if ((c17675g2 == null || c17675g2.f56622d == -1) && i10 != -1) {
                tabLayout = this;
                tabLayout.m22517n(i10, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                tabLayout.m22507d(i10);
            }
            if (i10 != -1) {
                tabLayout.setSelectedTabView(i10);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.f56574c = c17675g;
        if (c17675g2 != null && c17675g2.f56624f != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                arrayList.get(size2).getClass();
            }
        }
        if (c17675g != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                arrayList.get(size3).mo16536a(c17675g);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m22516m(AbstractC25286a abstractC25286a, boolean z10) {
        C17673e c17673e;
        AbstractC25286a abstractC25286a2 = this.f56601u0;
        if (abstractC25286a2 != null && (c17673e = this.f56602v0) != null) {
            abstractC25286a2.f86760a.unregisterObserver(c17673e);
        }
        this.f56601u0 = abstractC25286a;
        if (z10 && abstractC25286a != null) {
            if (this.f56602v0 == null) {
                this.f56602v0 = new C17673e();
            }
            abstractC25286a.f86760a.registerObserver(this.f56602v0);
        }
        m22513j();
    }

    /* JADX INFO: renamed from: n */
    public final void m22517n(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        float f11 = i10 + f10;
        int iRound = Math.round(f11);
        if (iRound >= 0) {
            C17674f c17674f = this.f56576d;
            if (iRound >= c17674f.getChildCount()) {
                return;
            }
            if (z11) {
                TabLayout.this.f56570a = Math.round(f11);
                ValueAnimator valueAnimator = c17674f.f56614a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    c17674f.f56614a.cancel();
                }
                c17674f.m22522c(c17674f.getChildAt(i10), c17674f.getChildAt(i10 + 1), f10);
            }
            ValueAnimator valueAnimator2 = this.f56599s0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f56599s0.cancel();
            }
            int iM22509f = m22509f(f10, i10);
            int scrollX = getScrollX();
            boolean z13 = (i10 < getSelectedTabPosition() && iM22509f >= scrollX) || (i10 > getSelectedTabPosition() && iM22509f <= scrollX) || i10 == getSelectedTabPosition();
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (getLayoutDirection() == 1) {
                z13 = (i10 < getSelectedTabPosition() && iM22509f <= scrollX) || (i10 > getSelectedTabPosition() && iM22509f >= scrollX) || i10 == getSelectedTabPosition();
            }
            if (z13 || this.f56608z0 == 1 || z12) {
                if (i10 < 0) {
                    iM22509f = 0;
                }
                scrollTo(iM22509f, 0);
            }
            if (z10) {
                setSelectedTabView(iRound);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m22518o(ViewPager viewPager, boolean z10) {
        TabLayout tabLayout;
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.f56600t0;
        if (viewPager2 != null) {
            C17676h c17676h = this.f56603w0;
            if (c17676h != null && (arrayList2 = viewPager2.f34450w0) != null) {
                arrayList2.remove(c17676h);
            }
            C17670b c17670b = this.f56605x0;
            if (c17670b != null && (arrayList = this.f56600t0.f34454y0) != null) {
                arrayList.remove(c17670b);
            }
        }
        C17678j c17678j = this.f56598r0;
        if (c17678j != null) {
            this.f56597q0.remove(c17678j);
            this.f56598r0 = null;
        }
        if (viewPager != null) {
            this.f56600t0 = viewPager;
            if (this.f56603w0 == null) {
                this.f56603w0 = new C17676h(this);
            }
            C17676h c17676h2 = this.f56603w0;
            c17676h2.f56628c = 0;
            c17676h2.f56627b = 0;
            viewPager.m13877b(c17676h2);
            C17678j c17678j2 = new C17678j(viewPager);
            this.f56598r0 = c17678j2;
            m22504a(c17678j2);
            AbstractC25286a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m22516m(adapter, true);
            }
            if (this.f56605x0 == null) {
                this.f56605x0 = new C17670b();
            }
            C17670b c17670b2 = this.f56605x0;
            c17670b2.f56610a = true;
            if (viewPager.f34454y0 == null) {
                viewPager.f34454y0 = new ArrayList();
            }
            viewPager.f34454y0.add(c17670b2);
            tabLayout = this;
            tabLayout.m22517n(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            tabLayout = this;
            tabLayout.f56600t0 = null;
            tabLayout.m22516m(null, false);
        }
        tabLayout.f56607y0 = z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3874b0.m5967l(this);
        if (this.f56600t0 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m22518o((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f56607y0) {
            setupWithViewPager(null);
            this.f56607y0 = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C17677i c17677i;
        Drawable drawable;
        int i10 = 0;
        while (true) {
            C17674f c17674f = this.f56576d;
            if (i10 >= c17674f.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = c17674f.getChildAt(i10);
            if ((childAt instanceof C17677i) && (drawable = (c17677i = (C17677i) childAt).f56638j) != null) {
                drawable.setBounds(c17677i.getLeft(), c17677i.getTop(), c17677i.getRight(), c17677i.getBottom());
                c17677i.f56638j.draw(canvas);
            }
            i10++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(C25281j.d.m31355a(1, getTabCount(), 1).f86704a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iRound = Math.round(C22957A.m29277c(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, C16311C.BUFFER_FLAG_ENCRYPTED);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int iM29277c = this.f56573b0;
            if (iM29277c <= 0) {
                iM29277c = (int) (size - C22957A.m29277c(getContext(), 56));
            }
            this.f56569W = iM29277c;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i12 = this.f56585h0;
            if (i12 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i12 != 1) {
                if (i12 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m22519p(boolean z10) {
        int i10 = 0;
        while (true) {
            C17674f c17674f = this.f56576d;
            if (i10 >= c17674f.getChildCount()) {
                return;
            }
            View childAt = c17674f.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.f56585h0 == 1 && this.f56579e0 == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z10) {
                childAt.requestLayout();
            }
            i10++;
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C3874b0.m5965j(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.f56586i0 == z10) {
            return;
        }
        this.f56586i0 = z10;
        int i10 = 0;
        while (true) {
            C17674f c17674f = this.f56576d;
            if (i10 >= c17674f.getChildCount()) {
                m22508e();
                return;
            }
            View childAt = c17674f.getChildAt(i10);
            if (childAt instanceof C17677i) {
                C17677i c17677i = (C17677i) childAt;
                c17677i.setOrientation(!TabLayout.this.f56586i0 ? 1 : 0);
                TextView textView = c17677i.f56636g;
                if (textView == null && c17677i.f56637h == null) {
                    c17677i.m22532g(c17677i.f56631b, c17677i.f56632c, true);
                } else {
                    c17677i.m22532g(textView, c17677i.f56637h, false);
                }
            }
            i10++;
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC17672d interfaceC17672d) {
        setOnTabSelectedListener((InterfaceC17671c) interfaceC17672d);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m22510g();
        this.f56599s0.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f56563L = drawableMutate;
        int i10 = this.f56564M;
        if (i10 != 0) {
            drawableMutate.setTint(i10);
        } else {
            drawableMutate.setTintList(null);
        }
        int intrinsicHeight = this.f56590k0;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f56563L.getIntrinsicHeight();
        }
        this.f56576d.m22521b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i10) {
        this.f56564M = i10;
        Drawable drawable = this.f56563L;
        if (i10 != 0) {
            drawable.setTint(i10);
        } else {
            drawable.setTintList(null);
        }
        m22519p(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.f56583g0 != i10) {
            this.f56583g0 = i10;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            this.f56576d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.f56590k0 = i10;
        this.f56576d.m22521b(i10);
    }

    public void setTabGravity(int i10) {
        if (this.f56579e0 != i10) {
            this.f56579e0 = i10;
            m22508e();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f56606y != colorStateList) {
            this.f56606y = colorStateList;
            ArrayList<C17675g> arrayList = this.f56572b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C17677i c17677i = arrayList.get(i10).f56625g;
                if (c17677i != null) {
                    c17677i.m22529d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(C20117a.m26662b(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.f56592l0 = i10;
        if (i10 == 0) {
            this.f56594n0 = new C17679a();
            return;
        }
        if (i10 == 1) {
            this.f56594n0 = new C1426a();
        } else {
            if (i10 == 2) {
                this.f56594n0 = new C1427b();
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.f56588j0 = z10;
        int i10 = C17674f.f56613c;
        C17674f c17674f = this.f56576d;
        c17674f.m22520a(TabLayout.this.getSelectedTabPosition());
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c17674f.postInvalidateOnAnimation();
    }

    public void setTabMode(int i10) {
        if (i10 != this.f56585h0) {
            this.f56585h0 = i10;
            m22508e();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f56562H == colorStateList) {
            return;
        }
        this.f56562H = colorStateList;
        int i10 = 0;
        while (true) {
            C17674f c17674f = this.f56576d;
            if (i10 >= c17674f.getChildCount()) {
                return;
            }
            View childAt = c17674f.getChildAt(i10);
            if (childAt instanceof C17677i) {
                Context context = getContext();
                int i11 = C17677i.f56629x;
                ((C17677i) childAt).m22530e(context);
            }
            i10++;
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(C20117a.m26662b(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f56604x != colorStateList) {
            this.f56604x = colorStateList;
            ArrayList<C17675g> arrayList = this.f56572b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C17677i c17677i = arrayList.get(i10).f56625g;
                if (c17677i != null) {
                    c17677i.m22529d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC25286a abstractC25286a) {
        m22516m(abstractC25286a, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.f56593m0 == z10) {
            return;
        }
        this.f56593m0 = z10;
        int i10 = 0;
        while (true) {
            C17674f c17674f = this.f56576d;
            if (i10 >= c17674f.getChildCount()) {
                return;
            }
            View childAt = c17674f.getChildAt(i10);
            if (childAt instanceof C17677i) {
                Context context = getContext();
                int i11 = C17677i.f56629x;
                ((C17677i) childAt).m22530e(context);
            }
            i10++;
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m22518o(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10) {
        m22506c(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC17671c interfaceC17671c) {
        InterfaceC17671c interfaceC17671c2 = this.f56596p0;
        if (interfaceC17671c2 != null) {
            this.f56597q0.remove(interfaceC17671c2);
        }
        this.f56596p0 = interfaceC17671c;
        if (interfaceC17671c != null) {
            m22504a(interfaceC17671c);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_TabLayout), attributeSet, i10);
        this.f56570a = -1;
        this.f56572b = new ArrayList<>();
        this.f56591l = -1;
        this.f56564M = 0;
        this.f56569W = Log.LOG_LEVEL_OFF;
        this.f56590k0 = -1;
        this.f56597q0 = new ArrayList<>();
        this.f56561A0 = new C24288c(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C17674f c17674f = new C17674f(context2);
        this.f56576d = c17674f;
        super.addView(c17674f, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayM29318d = C22984x.m29318d(context2, attributeSet, C7477a.f25362W, i10, com.apple.android.music.R.style.Widget_Design_TabLayout, 24);
        ColorStateList colorStateListM27437a = C20870a.m27437a(getBackground());
        if (colorStateListM27437a != null) {
            C0385g c0385g = new C0385g();
            c0385g.m667m(colorStateListM27437a);
            c0385g.m665k(context2);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            c0385g.m666l(C24861E.d.m30935d(this));
            setBackground(c0385g);
        }
        setSelectedTabIndicator(C25116c.m31235d(context2, typedArrayM29318d, 5));
        setSelectedTabIndicatorColor(typedArrayM29318d.getColor(8, 0));
        c17674f.m22521b(typedArrayM29318d.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayM29318d.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayM29318d.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayM29318d.getBoolean(9, true));
        int dimensionPixelSize = typedArrayM29318d.getDimensionPixelSize(16, 0);
        this.f56584h = dimensionPixelSize;
        this.f56582g = dimensionPixelSize;
        this.f56580f = dimensionPixelSize;
        this.f56578e = dimensionPixelSize;
        this.f56578e = typedArrayM29318d.getDimensionPixelSize(19, dimensionPixelSize);
        this.f56580f = typedArrayM29318d.getDimensionPixelSize(20, dimensionPixelSize);
        this.f56582g = typedArrayM29318d.getDimensionPixelSize(18, dimensionPixelSize);
        this.f56584h = typedArrayM29318d.getDimensionPixelSize(17, dimensionPixelSize);
        if (C25115b.m31230b(com.apple.android.music.R.attr.isMaterial3Theme, context2, false)) {
            this.f56587j = com.apple.android.music.R.attr.textAppearanceTitleSmall;
        } else {
            this.f56587j = com.apple.android.music.R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayM29318d.getResourceId(24, com.apple.android.music.R.style.TextAppearance_Design_Tab);
        this.f56589k = resourceId;
        int[] iArr = C19253a.f61536y;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f56566T = dimensionPixelSize2;
            this.f56604x = C25116c.m31232a(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayM29318d.hasValue(22)) {
                this.f56591l = typedArrayM29318d.getResourceId(22, resourceId);
            }
            int i11 = this.f56591l;
            int[] iArr2 = HorizontalScrollView.EMPTY_STATE_SET;
            int[] iArr3 = HorizontalScrollView.SELECTED_STATE_SET;
            if (i11 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i11, iArr);
                try {
                    typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListM31232a = C25116c.m31232a(context2, typedArrayObtainStyledAttributes2, 3);
                    if (colorStateListM31232a != null) {
                        this.f56604x = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{colorStateListM31232a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM31232a.getDefaultColor()), this.f56604x.getDefaultColor()});
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            }
            if (typedArrayM29318d.hasValue(25)) {
                this.f56604x = C25116c.m31232a(context2, typedArrayM29318d, 25);
            }
            if (typedArrayM29318d.hasValue(23)) {
                this.f56604x = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{typedArrayM29318d.getColor(23, 0), this.f56604x.getDefaultColor()});
            }
            this.f56606y = C25116c.m31232a(context2, typedArrayM29318d, 3);
            this.f56565Q = C22957A.m29279e(typedArrayM29318d.getInt(4, -1), null);
            this.f56562H = C25116c.m31232a(context2, typedArrayM29318d, 21);
            this.f56581f0 = typedArrayM29318d.getInt(6, C13449BR.negativeOptionDrawable);
            this.f56595o0 = C23338k.m29647d(context2, com.apple.android.music.R.attr.motionEasingEmphasizedInterpolator, C7829b.f26709b);
            this.f56571a0 = typedArrayM29318d.getDimensionPixelSize(14, -1);
            this.f56573b0 = typedArrayM29318d.getDimensionPixelSize(13, -1);
            this.f56568V = typedArrayM29318d.getResourceId(0, 0);
            this.f56577d0 = typedArrayM29318d.getDimensionPixelSize(1, 0);
            this.f56585h0 = typedArrayM29318d.getInt(15, 1);
            this.f56579e0 = typedArrayM29318d.getInt(2, 0);
            this.f56586i0 = typedArrayM29318d.getBoolean(12, false);
            this.f56593m0 = typedArrayM29318d.getBoolean(26, false);
            typedArrayM29318d.recycle();
            Resources resources = getResources();
            this.f56567U = resources.getDimensionPixelSize(com.apple.android.music.R.dimen.design_tab_text_size_2line);
            this.f56575c0 = resources.getDimensionPixelSize(com.apple.android.music.R.dimen.design_tab_scrollable_min_width);
            m22508e();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes.recycle();
            throw th3;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m22506c(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        m22506c(view);
    }

    public void setSelectedTabIndicator(int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(C0433a.m810f(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.TabLayout$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17678j implements InterfaceC17672d {

        /* JADX INFO: renamed from: a */
        public final ViewPager f56641a;

        public C17678j(ViewPager viewPager) {
            this.f56641a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC17671c
        /* JADX INFO: renamed from: a */
        public final void mo16536a(C17675g c17675g) {
            this.f56641a.setCurrentItem(c17675g.f56622d);
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC17671c
        /* JADX INFO: renamed from: b */
        public final void mo16537b(C17675g c17675g) {
        }
    }
}
