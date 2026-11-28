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
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p330q.b0;
import p365rf.A;
import p365rf.x;
import p404tf.k;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@ViewPager.e
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final p448w2.d f55092B0 = new p448w2.d(16);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final p448w2.c f55093A0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ColorStateList f55094H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Drawable f55095L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f55096M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final PorterDuff.Mode f55097Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final float f55098T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final float f55099U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f55100V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f55101W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55102a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f55103a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<g> f55104b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f55105b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f55106c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f55107c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f55108d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f55109d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55110e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f55111e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55112f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f55113f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55114g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f55115g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f55116h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f55117h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f55118i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f55119j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f55120j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f55121k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f55122k0;
    public final int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f55123l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f55124m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public com.google.android.material.tabs.a f55125n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final TimeInterpolator f55126o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public c f55127p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final ArrayList<c> f55128q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public j f55129r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public ValueAnimator f55130s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public ViewPager f55131t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public p491y5.a f55132u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public e f55133v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public h f55134w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ColorStateList f55135x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public b f55136x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f55137y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f55138y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f55139z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55141a;

        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(ViewPager viewPager, p491y5.a aVar) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f55131t0 == viewPager) {
                tabLayout.m(aVar, this.f55141a);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface c<T extends g> {
        void a(T t9);

        void b(T t9);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d extends c<g> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends DataSetObserver {
        public e() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            TabLayout.this.j();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            TabLayout.this.j();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends LinearLayout {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f55144c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ValueAnimator f55145a;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f55147a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f55148b;

            public a(View view, View view2) {
                this.f55147a = view;
                this.f55148b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.this.c(this.f55147a, this.f55148b, valueAnimator.getAnimatedFraction());
            }
        }

        public f(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        public final void a(int i10) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f55139z0 == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i10);
                com.google.android.material.tabs.a aVar = tabLayout.f55125n0;
                Drawable drawable = tabLayout.f55095L;
                aVar.getClass();
                RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, childAt);
                drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
                tabLayout.f55102a = i10;
            }
        }

        public final void b(int i10) {
            TabLayout tabLayout = TabLayout.this;
            Rect bounds = tabLayout.f55095L.getBounds();
            tabLayout.f55095L.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        public final void c(View view, View view2, float f10) {
            TabLayout tabLayout = TabLayout.this;
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = tabLayout.f55095L;
                drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f55095L.getBounds().bottom);
            } else {
                tabLayout.f55125n0.b(tabLayout, view, view2, f10, tabLayout.f55095L);
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            postInvalidateOnAnimation();
        }

        public final void d(int i10, int i11, boolean z10) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f55102a == i10) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                a(tabLayout.getSelectedTabPosition());
                return;
            }
            tabLayout.f55102a = i10;
            a aVar = new a(childAt, childAt2);
            if (!z10) {
                this.f55145a.removeAllUpdateListeners();
                this.f55145a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f55145a = valueAnimator;
            valueAnimator.setInterpolator(tabLayout.f55126o0);
            valueAnimator.setDuration(i11);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        @Override // android.view.View
        public final void draw(Canvas canvas) {
            int height;
            TabLayout tabLayout = TabLayout.this;
            int iHeight = tabLayout.f55095L.getBounds().height();
            if (iHeight < 0) {
                iHeight = tabLayout.f55095L.getIntrinsicHeight();
            }
            int i10 = tabLayout.f55115g0;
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
            if (tabLayout.f55095L.getBounds().width() > 0) {
                Rect bounds = tabLayout.f55095L.getBounds();
                tabLayout.f55095L.setBounds(bounds.left, height, bounds.right, iHeight);
                tabLayout.f55095L.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f55145a;
            TabLayout tabLayout = TabLayout.this;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                d(tabLayout.getSelectedTabPosition(), -1, false);
                return;
            }
            if (tabLayout.f55102a == -1) {
                tabLayout.f55102a = tabLayout.getSelectedTabPosition();
            }
            a(tabLayout.f55102a);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.f55111e0 == 1 || tabLayout.f55117h0 == 2) {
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
                if (iMax * childCount <= getMeasuredWidth() - (((int) A.c(getContext(), 16)) * 2)) {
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
                    tabLayout.f55111e0 = 0;
                    tabLayout.p(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f55150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f55151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f55152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f55153d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f55154e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public TabLayout f55155f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public i f55156g;

        public final void a(Drawable drawable) {
            this.f55150a = drawable;
            TabLayout tabLayout = this.f55155f;
            if (tabLayout.f55111e0 == 1 || tabLayout.f55117h0 == 2) {
                tabLayout.p(true);
            }
            i iVar = this.f55156g;
            if (iVar != null) {
                iVar.d();
            }
        }

        public final void b(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f55152c) && !TextUtils.isEmpty(charSequence)) {
                this.f55156g.setContentDescription(charSequence);
            }
            this.f55151b = charSequence;
            i iVar = this.f55156g;
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h implements ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f55157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55159c;

        public h(TabLayout tabLayout) {
            this.f55157a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(float f10, int i10, int i11) {
            TabLayout tabLayout = this.f55157a.get();
            if (tabLayout != null) {
                int i12 = this.f55159c;
                boolean z10 = true;
                if (i12 == 2 && this.f55158b != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.f55158b == 0) {
                    z10 = false;
                }
                tabLayout.n(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void b(int i10) {
            this.f55158b = this.f55159c;
            this.f55159c = i10;
            TabLayout tabLayout = this.f55157a.get();
            if (tabLayout != null) {
                tabLayout.f55139z0 = this.f55159c;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int i10) {
            TabLayout tabLayout = this.f55157a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f55159c;
            tabLayout.l(tabLayout.h(i10), i11 == 0 || (i11 == 2 && this.f55158b == 0));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class i extends LinearLayout {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final /* synthetic */ int f55160x = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f55161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f55162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f55163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f55164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ze.a f55165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f55166f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TextView f55167g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView f55168h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f55169j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55170k;

        public i(Context context) {
            super(context);
            this.f55170k = 2;
            e(context);
            int i10 = TabLayout.this.f55110e;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            setPaddingRelative(i10, TabLayout.this.f55112f, TabLayout.this.f55114g, TabLayout.this.f55116h);
            setGravity(17);
            setOrientation(!TabLayout.this.f55118i0 ? 1 : 0);
            setClickable(true);
            E.f.a(this, PointerIcon.getSystemIcon(getContext(), 1002));
        }

        private Ze.a getBadge() {
            return this.f55165e;
        }

        private Ze.a getOrCreateBadge() {
            if (this.f55165e == null) {
                this.f55165e = new Ze.a(getContext(), null);
            }
            b();
            Ze.a aVar = this.f55165e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void a() {
            if (this.f55165e != null) {
                setClipChildren(true);
                setClipToPadding(true);
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(true);
                    viewGroup.setClipToPadding(true);
                }
                View view = this.f55164d;
                if (view != null) {
                    Ze.a aVar = this.f55165e;
                    if (aVar != null) {
                        if (aVar.d() != null) {
                            aVar.d().setForeground(null);
                        } else {
                            view.getOverlay().remove(aVar);
                        }
                    }
                    this.f55164d = null;
                }
            }
        }

        public final void b() {
            g gVar;
            if (this.f55165e != null) {
                if (this.f55166f != null) {
                    a();
                    return;
                }
                ImageView imageView = this.f55163c;
                if (imageView != null && (gVar = this.f55161a) != null && gVar.f55150a != null) {
                    if (this.f55164d == imageView) {
                        c(imageView);
                        return;
                    }
                    a();
                    ImageView imageView2 = this.f55163c;
                    if (this.f55165e == null || imageView2 == null) {
                        return;
                    }
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    Ze.a aVar = this.f55165e;
                    Rect rect = new Rect();
                    imageView2.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.i(imageView2, null);
                    if (aVar.d() != null) {
                        aVar.d().setForeground(aVar);
                    } else {
                        imageView2.getOverlay().add(aVar);
                    }
                    this.f55164d = imageView2;
                    return;
                }
                TextView textView = this.f55162b;
                if (textView == null || this.f55161a == null) {
                    a();
                    return;
                }
                if (this.f55164d == textView) {
                    c(textView);
                    return;
                }
                a();
                TextView textView2 = this.f55162b;
                if (this.f55165e == null || textView2 == null) {
                    return;
                }
                setClipChildren(false);
                setClipToPadding(false);
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                Ze.a aVar2 = this.f55165e;
                Rect rect2 = new Rect();
                textView2.getDrawingRect(rect2);
                aVar2.setBounds(rect2);
                aVar2.i(textView2, null);
                if (aVar2.d() != null) {
                    aVar2.d().setForeground(aVar2);
                } else {
                    textView2.getOverlay().add(aVar2);
                }
                this.f55164d = textView2;
            }
        }

        public final void c(View view) {
            Ze.a aVar = this.f55165e;
            if (aVar == null || view != this.f55164d) {
                return;
            }
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.i(view, null);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0020  */
        public final void d() {
            boolean z10;
            f();
            g gVar = this.f55161a;
            if (gVar == null) {
                z10 = false;
            } else {
                TabLayout tabLayout = gVar.f55155f;
                if (tabLayout == null) {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
                int selectedTabPosition = tabLayout.getSelectedTabPosition();
                if (selectedTabPosition == -1 || selectedTabPosition != gVar.f55153d) {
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
            Drawable drawable = this.f55169j;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f55169j.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e(Context context) {
            TabLayout tabLayout = TabLayout.this;
            int i10 = tabLayout.f55100V;
            if (i10 != 0) {
                Drawable drawableF = Bj.a.f(context, i10);
                this.f55169j = drawableF;
                if (drawableF != null && drawableF.isStateful()) {
                    this.f55169j.setState(getDrawableState());
                }
            } else {
                this.f55169j = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (tabLayout.f55094H != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = p500yf.a.a(tabLayout.f55094H);
                boolean z10 = tabLayout.f55124m0;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z10) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable3, z10 ? null : gradientDrawable2);
            }
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            setBackground(rippleDrawable);
            tabLayout.invalidate();
        }

        public final void f() {
            int i10;
            ViewParent parent;
            g gVar = this.f55161a;
            View view = gVar != null ? gVar.f55154e : null;
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.f55166f;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f55166f);
                    }
                    addView(view);
                }
                this.f55166f = view;
                TextView textView = this.f55162b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f55163c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f55163c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.f55167g = textView2;
                if (textView2 != null) {
                    this.f55170k = textView2.getMaxLines();
                }
                this.f55168h = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view3 = this.f55166f;
                if (view3 != null) {
                    removeView(view3);
                    this.f55166f = null;
                }
                this.f55167g = null;
                this.f55168h = null;
            }
            if (this.f55166f == null) {
                if (this.f55163c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.apple.android.music.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f55163c = imageView2;
                    addView(imageView2, 0);
                }
                if (this.f55162b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.apple.android.music.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f55162b = textView3;
                    addView(textView3);
                    this.f55170k = this.f55162b.getMaxLines();
                }
                TextView textView4 = this.f55162b;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f55119j);
                if (!isSelected() || (i10 = tabLayout.l) == -1) {
                    this.f55162b.setTextAppearance(tabLayout.f55121k);
                } else {
                    this.f55162b.setTextAppearance(i10);
                }
                ColorStateList colorStateList = tabLayout.f55135x;
                if (colorStateList != null) {
                    this.f55162b.setTextColor(colorStateList);
                }
                g(this.f55162b, this.f55163c, true);
                b();
                ImageView imageView3 = this.f55163c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new com.google.android.material.tabs.b(this, imageView3));
                }
                TextView textView5 = this.f55162b;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new com.google.android.material.tabs.b(this, textView5));
                }
            } else {
                TextView textView6 = this.f55167g;
                if (textView6 != null || this.f55168h != null) {
                    g(textView6, this.f55168h, false);
                }
            }
            if (gVar == null || TextUtils.isEmpty(gVar.f55152c)) {
                return;
            }
            setContentDescription(gVar.f55152c);
        }

        public final void g(TextView textView, ImageView imageView, boolean z10) {
            boolean z11;
            Drawable drawable;
            g gVar = this.f55161a;
            Drawable drawableMutate = (gVar == null || (drawable = gVar.f55150a) == null) ? null : drawable.mutate();
            TabLayout tabLayout = TabLayout.this;
            if (drawableMutate != null) {
                drawableMutate.setTintList(tabLayout.f55137y);
                PorterDuff.Mode mode = tabLayout.f55097Q;
                if (mode != null) {
                    drawableMutate.setTintMode(mode);
                }
            }
            g gVar2 = this.f55161a;
            CharSequence charSequence = gVar2 != null ? gVar2.f55151b : null;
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
                    this.f55161a.getClass();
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
                int iC = (z11 && imageView.getVisibility() == 0) ? (int) A.c(getContext(), 8) : 0;
                if (tabLayout.f55118i0) {
                    if (iC != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iC);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iC != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iC;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f55161a;
            CharSequence charSequence2 = gVar3 != null ? gVar3.f55152c : null;
            if (zIsEmpty) {
                charSequence = charSequence2;
            }
            b0.a(this, charSequence);
        }

        public int getContentHeight() {
            View[] viewArr = {this.f55162b, this.f55163c, this.f55166f};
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
            View[] viewArr = {this.f55162b, this.f55163c, this.f55166f};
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

        public g getTab() {
            return this.f55161a;
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            Ze.a aVar = this.f55165e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(this.f55165e.c());
            }
            accessibilityNodeInfo.setCollectionItemInfo(y2.j.e.a(0, 1, this.f55161a.f55153d, 1, false, isSelected()).f84819a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) y2.j.a.f84803g.f84814a);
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
                i10 = View.MeasureSpec.makeMeasureSpec(tabLayout.f55101W, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f55162b != null) {
                float f10 = tabLayout.f55098T;
                int i12 = this.f55170k;
                ImageView imageView = this.f55163c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f55162b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = tabLayout.f55099U;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f55162b.getTextSize();
                int lineCount = this.f55162b.getLineCount();
                int maxLines = this.f55162b.getMaxLines();
                if (f10 != textSize || (maxLines >= 0 && i12 != maxLines)) {
                    if (tabLayout.f55117h0 == 1 && f10 > textSize && lineCount == 1) {
                        Layout layout = this.f55162b.getLayout();
                        if (layout == null) {
                            return;
                        }
                        if ((f10 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                            return;
                        }
                    }
                    this.f55162b.setTextSize(0, f10);
                    this.f55162b.setMaxLines(i12);
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f55161a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            g gVar = this.f55161a;
            TabLayout tabLayout = gVar.f55155f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.l(gVar, true);
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.f55162b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f55163c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f55166f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(g gVar) {
            if (gVar != this.f55161a) {
                this.f55161a = gVar;
                d();
            }
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        ArrayList<g> arrayList = this.f55104b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = arrayList.get(i10);
            if (gVar != null && gVar.f55150a != null && !TextUtils.isEmpty(gVar.f55151b)) {
                return !this.f55118i0 ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.f55103a0;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.f55117h0;
        if (i11 == 0 || i11 == 2) {
            return this.f55107c0;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f55108d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i10) {
        f fVar = this.f55108d;
        int childCount = fVar.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = fVar.getChildAt(i11);
                if ((i11 != i10 || childAt.isSelected()) && (i11 == i10 || !childAt.isSelected())) {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                } else {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                    if (childAt instanceof i) {
                        ((i) childAt).f();
                    }
                }
                i11++;
            }
        }
    }

    @Deprecated
    public final void a(c cVar) {
        ArrayList<c> arrayList = this.f55128q0;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        c(view);
    }

    public final void b(g gVar, boolean z10) {
        ArrayList<g> arrayList = this.f55104b;
        int size = arrayList.size();
        if (gVar.f55155f != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        gVar.f55153d = size;
        arrayList.add(size, gVar);
        int size2 = arrayList.size();
        int i10 = -1;
        for (int i11 = size + 1; i11 < size2; i11++) {
            if (arrayList.get(i11).f55153d == this.f55102a) {
                i10 = i11;
            }
            arrayList.get(i11).f55153d = i11;
        }
        this.f55102a = i10;
        i iVar = gVar.f55156g;
        iVar.setSelected(false);
        iVar.setActivated(false);
        int i12 = gVar.f55153d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (this.f55117h0 == 1 && this.f55111e0 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        this.f55108d.addView(iVar, i12, layoutParams);
        if (z10) {
            TabLayout tabLayout = gVar.f55155f;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.l(gVar, true);
        }
    }

    public final void c(View view) {
        if (!(view instanceof Ff.c)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        Ff.c cVar = (Ff.c) view;
        g gVarI = i();
        CharSequence charSequence = cVar.f4403a;
        if (charSequence != null) {
            gVarI.b(charSequence);
        }
        Drawable drawable = cVar.f4404b;
        if (drawable != null) {
            gVarI.a(drawable);
        }
        int i10 = cVar.f4405c;
        if (i10 != 0) {
            gVarI.f55154e = LayoutInflater.from(gVarI.f55156g.getContext()).inflate(i10, (ViewGroup) gVarI.f55156g, false);
            i iVar = gVarI.f55156g;
            if (iVar != null) {
                iVar.d();
            }
        }
        if (!TextUtils.isEmpty(cVar.getContentDescription())) {
            gVarI.f55152c = cVar.getContentDescription();
            i iVar2 = gVarI.f55156g;
            if (iVar2 != null) {
                iVar2.d();
            }
        }
        b(gVarI, this.f55104b.isEmpty());
    }

    public final void d(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (isLaidOut()) {
                f fVar = this.f55108d;
                int childCount = fVar.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    if (fVar.getChildAt(i11).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iF = f(0.0f, i10);
                if (scrollX != iF) {
                    g();
                    this.f55130s0.setIntValues(scrollX, iF);
                    this.f55130s0.start();
                }
                ValueAnimator valueAnimator = fVar.f55145a;
                if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f55102a != i10) {
                    fVar.f55145a.cancel();
                }
                fVar.d(i10, this.f55113f0, true);
                return;
            }
        }
        n(i10, 0.0f, true, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    public final void e() {
        int i10 = this.f55117h0;
        int iMax = (i10 == 0 || i10 == 2) ? Math.max(0, this.f55109d0 - this.f55110e) : 0;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        f fVar = this.f55108d;
        fVar.setPaddingRelative(iMax, 0, 0, 0);
        int i11 = this.f55117h0;
        if (i11 == 0) {
            int i12 = this.f55111e0;
            if (i12 == 0) {
                fVar.setGravity(8388611);
            } else if (i12 == 1) {
                fVar.setGravity(1);
            } else if (i12 == 2) {
                fVar.setGravity(8388611);
            }
        } else if (i11 == 1 || i11 == 2) {
            fVar.setGravity(1);
        }
        p(true);
    }

    public final int f(float f10, int i10) {
        f fVar;
        View childAt;
        int i11 = this.f55117h0;
        if ((i11 != 0 && i11 != 2) || (childAt = (fVar = this.f55108d).getChildAt(i10)) == null) {
            return 0;
        }
        int i12 = i10 + 1;
        View childAt2 = i12 < fVar.getChildCount() ? fVar.getChildAt(i12) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f10);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return getLayoutDirection() == 0 ? left + i13 : left - i13;
    }

    public final void g() {
        if (this.f55130s0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f55130s0 = valueAnimator;
            valueAnimator.setInterpolator(this.f55126o0);
            this.f55130s0.setDuration(this.f55113f0);
            this.f55130s0.addUpdateListener(new a());
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        g gVar = this.f55106c;
        if (gVar != null) {
            return gVar.f55153d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f55104b.size();
    }

    public int getTabGravity() {
        return this.f55111e0;
    }

    public ColorStateList getTabIconTint() {
        return this.f55137y;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f55123l0;
    }

    public int getTabIndicatorGravity() {
        return this.f55115g0;
    }

    public int getTabMaxWidth() {
        return this.f55101W;
    }

    public int getTabMode() {
        return this.f55117h0;
    }

    public ColorStateList getTabRippleColor() {
        return this.f55094H;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f55095L;
    }

    public ColorStateList getTabTextColors() {
        return this.f55135x;
    }

    public final g h(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return this.f55104b.get(i10);
    }

    public final g i() {
        g gVar = (g) f55092B0.a();
        if (gVar == null) {
            gVar = new g();
        }
        gVar.f55155f = this;
        p448w2.c cVar = this.f55093A0;
        i iVar = cVar != null ? (i) cVar.a() : null;
        if (iVar == null) {
            iVar = new i(getContext());
        }
        iVar.setTab(gVar);
        iVar.setFocusable(true);
        iVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(gVar.f55152c)) {
            iVar.setContentDescription(gVar.f55151b);
        } else {
            iVar.setContentDescription(gVar.f55152c);
        }
        gVar.f55156g = iVar;
        return gVar;
    }

    public final void j() {
        int currentItem;
        k();
        p491y5.a aVar = this.f55132u0;
        if (aVar != null) {
            int iC = aVar.c();
            for (int i10 = 0; i10 < iC; i10++) {
                g gVarI = i();
                gVarI.b(this.f55132u0.e(i10));
                b(gVarI, false);
            }
            ViewPager viewPager = this.f55131t0;
            if (viewPager == null || iC <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            l(h(currentItem), true);
        }
    }

    public final void k() {
        f fVar = this.f55108d;
        int childCount = fVar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            i iVar = (i) fVar.getChildAt(childCount);
            fVar.removeViewAt(childCount);
            if (iVar != null) {
                iVar.setTab(null);
                iVar.setSelected(false);
                this.f55093A0.b(iVar);
            }
            requestLayout();
        }
        Iterator<g> it = this.f55104b.iterator();
        while (it.hasNext()) {
            g next = it.next();
            it.remove();
            next.f55155f = null;
            next.f55156g = null;
            next.f55150a = null;
            next.f55151b = null;
            next.f55152c = null;
            next.f55153d = -1;
            next.f55154e = null;
            f55092B0.b(next);
        }
        this.f55106c = null;
    }

    public final void l(g gVar, boolean z10) {
        TabLayout tabLayout;
        g gVar2 = this.f55106c;
        ArrayList<c> arrayList = this.f55128q0;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    arrayList.get(size).b(gVar);
                }
                d(gVar.f55153d);
                return;
            }
            return;
        }
        int i10 = gVar != null ? gVar.f55153d : -1;
        if (z10) {
            if ((gVar2 == null || gVar2.f55153d == -1) && i10 != -1) {
                tabLayout = this;
                tabLayout.n(i10, 0.0f, true, true, true);
            } else {
                tabLayout = this;
                tabLayout.d(i10);
            }
            if (i10 != -1) {
                tabLayout.setSelectedTabView(i10);
            }
        } else {
            tabLayout = this;
        }
        tabLayout.f55106c = gVar;
        if (gVar2 != null && gVar2.f55155f != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                arrayList.get(size2).getClass();
            }
        }
        if (gVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                arrayList.get(size3).a(gVar);
            }
        }
    }

    public final void m(p491y5.a aVar, boolean z10) {
        e eVar;
        p491y5.a aVar2 = this.f55132u0;
        if (aVar2 != null && (eVar = this.f55133v0) != null) {
            aVar2.f84874a.unregisterObserver(eVar);
        }
        this.f55132u0 = aVar;
        if (z10 && aVar != null) {
            if (this.f55133v0 == null) {
                this.f55133v0 = new e();
            }
            aVar.f84874a.registerObserver(this.f55133v0);
        }
        j();
    }

    public final void n(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        float f11 = i10 + f10;
        int iRound = Math.round(f11);
        if (iRound >= 0) {
            f fVar = this.f55108d;
            if (iRound >= fVar.getChildCount()) {
                return;
            }
            if (z11) {
                TabLayout.this.f55102a = Math.round(f11);
                ValueAnimator valueAnimator = fVar.f55145a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    fVar.f55145a.cancel();
                }
                fVar.c(fVar.getChildAt(i10), fVar.getChildAt(i10 + 1), f10);
            }
            ValueAnimator valueAnimator2 = this.f55130s0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f55130s0.cancel();
            }
            int iF = f(f10, i10);
            int scrollX = getScrollX();
            boolean z13 = (i10 < getSelectedTabPosition() && iF >= scrollX) || (i10 > getSelectedTabPosition() && iF <= scrollX) || i10 == getSelectedTabPosition();
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (getLayoutDirection() == 1) {
                z13 = (i10 < getSelectedTabPosition() && iF <= scrollX) || (i10 > getSelectedTabPosition() && iF >= scrollX) || i10 == getSelectedTabPosition();
            }
            if (z13 || this.f55139z0 == 1 || z12) {
                if (i10 < 0) {
                    iF = 0;
                }
                scrollTo(iF, 0);
            }
            if (z10) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void o(ViewPager viewPager, boolean z10) {
        TabLayout tabLayout;
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.f55131t0;
        if (viewPager2 != null) {
            h hVar = this.f55134w0;
            if (hVar != null && (arrayList2 = viewPager2.f33932w0) != null) {
                arrayList2.remove(hVar);
            }
            b bVar = this.f55136x0;
            if (bVar != null && (arrayList = this.f55131t0.f33936y0) != null) {
                arrayList.remove(bVar);
            }
        }
        j jVar = this.f55129r0;
        if (jVar != null) {
            this.f55128q0.remove(jVar);
            this.f55129r0 = null;
        }
        if (viewPager != null) {
            this.f55131t0 = viewPager;
            if (this.f55134w0 == null) {
                this.f55134w0 = new h(this);
            }
            h hVar2 = this.f55134w0;
            hVar2.f55159c = 0;
            hVar2.f55158b = 0;
            viewPager.b(hVar2);
            j jVar2 = new j(viewPager);
            this.f55129r0 = jVar2;
            a(jVar2);
            p491y5.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m(adapter, true);
            }
            if (this.f55136x0 == null) {
                this.f55136x0 = new b();
            }
            b bVar2 = this.f55136x0;
            bVar2.f55141a = true;
            if (viewPager.f33936y0 == null) {
                viewPager.f33936y0 = new ArrayList();
            }
            viewPager.f33936y0.add(bVar2);
            tabLayout = this;
            tabLayout.n(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            tabLayout = this;
            tabLayout.f55131t0 = null;
            tabLayout.m(null, false);
        }
        tabLayout.f55138y0 = z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        N5.b0.l(this);
        if (this.f55131t0 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                o((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f55138y0) {
            setupWithViewPager(null);
            this.f55138y0 = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        i iVar;
        Drawable drawable;
        int i10 = 0;
        while (true) {
            f fVar = this.f55108d;
            if (i10 >= fVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if ((childAt instanceof i) && (drawable = (iVar = (i) childAt).f55169j) != null) {
                drawable.setBounds(iVar.getLeft(), iVar.getTop(), iVar.getRight(), iVar.getBottom());
                iVar.f55169j.draw(canvas);
            }
            i10++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(y2.j.d.a(1, getTabCount(), 1).f84818a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iRound = Math.round(A.c(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, C.BUFFER_FLAG_ENCRYPTED);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int iC = this.f55105b0;
            if (iC <= 0) {
                iC = (int) (size - A.c(getContext(), 56));
            }
            this.f55101W = iC;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i12 = this.f55117h0;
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
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), C.BUFFER_FLAG_ENCRYPTED), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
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

    public final void p(boolean z10) {
        int i10 = 0;
        while (true) {
            f fVar = this.f55108d;
            if (i10 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.f55117h0 == 1 && this.f55111e0 == 0) {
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
        N5.b0.j(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.f55118i0 == z10) {
            return;
        }
        this.f55118i0 = z10;
        int i10 = 0;
        while (true) {
            f fVar = this.f55108d;
            if (i10 >= fVar.getChildCount()) {
                e();
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if (childAt instanceof i) {
                i iVar = (i) childAt;
                iVar.setOrientation(!TabLayout.this.f55118i0 ? 1 : 0);
                TextView textView = iVar.f55167g;
                if (textView == null && iVar.f55168h == null) {
                    iVar.g(iVar.f55162b, iVar.f55163c, true);
                } else {
                    iVar.g(textView, iVar.f55168h, false);
                }
            }
            i10++;
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.f55130s0.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f55095L = drawableMutate;
        int i10 = this.f55096M;
        if (i10 != 0) {
            drawableMutate.setTint(i10);
        } else {
            drawableMutate.setTintList(null);
        }
        int intrinsicHeight = this.f55122k0;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f55095L.getIntrinsicHeight();
        }
        this.f55108d.b(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i10) {
        this.f55096M = i10;
        Drawable drawable = this.f55095L;
        if (i10 != 0) {
            drawable.setTint(i10);
        } else {
            drawable.setTintList(null);
        }
        p(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.f55115g0 != i10) {
            this.f55115g0 = i10;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            this.f55108d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.f55122k0 = i10;
        this.f55108d.b(i10);
    }

    public void setTabGravity(int i10) {
        if (this.f55111e0 != i10) {
            this.f55111e0 = i10;
            e();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f55137y != colorStateList) {
            this.f55137y = colorStateList;
            ArrayList<g> arrayList = this.f55104b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = arrayList.get(i10).f55156g;
                if (iVar != null) {
                    iVar.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(p235l2.a.b(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.f55123l0 = i10;
        if (i10 == 0) {
            this.f55125n0 = new com.google.android.material.tabs.a();
            return;
        }
        if (i10 == 1) {
            this.f55125n0 = new Ff.a();
        } else {
            if (i10 == 2) {
                this.f55125n0 = new Ff.b();
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.f55120j0 = z10;
        int i10 = f.f55144c;
        f fVar = this.f55108d;
        fVar.a(TabLayout.this.getSelectedTabPosition());
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        fVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i10) {
        if (i10 != this.f55117h0) {
            this.f55117h0 = i10;
            e();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f55094H == colorStateList) {
            return;
        }
        this.f55094H = colorStateList;
        int i10 = 0;
        while (true) {
            f fVar = this.f55108d;
            if (i10 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if (childAt instanceof i) {
                Context context = getContext();
                int i11 = i.f55160x;
                ((i) childAt).e(context);
            }
            i10++;
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(p235l2.a.b(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f55135x != colorStateList) {
            this.f55135x = colorStateList;
            ArrayList<g> arrayList = this.f55104b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = arrayList.get(i10).f55156g;
                if (iVar != null) {
                    iVar.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(p491y5.a aVar) {
        m(aVar, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.f55124m0 == z10) {
            return;
        }
        this.f55124m0 = z10;
        int i10 = 0;
        while (true) {
            f fVar = this.f55108d;
            if (i10 >= fVar.getChildCount()) {
                return;
            }
            View childAt = fVar.getChildAt(i10);
            if (childAt instanceof i) {
                Context context = getContext();
                int i11 = i.f55160x;
                ((i) childAt).e(context);
            }
            i10++;
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        o(viewPager, false);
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
        c(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.f55127p0;
        if (cVar2 != null) {
            this.f55128q0.remove(cVar2);
        }
        this.f55127p0 = cVar;
        if (cVar != null) {
            a(cVar);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, com.apple.android.music.R.style.Widget_Design_TabLayout), attributeSet, i10);
        this.f55102a = -1;
        this.f55104b = new ArrayList<>();
        this.l = -1;
        this.f55096M = 0;
        this.f55101W = Log.LOG_LEVEL_OFF;
        this.f55122k0 = -1;
        this.f55128q0 = new ArrayList<>();
        this.f55093A0 = new p448w2.c(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(context2);
        this.f55108d = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayD = x.d(context2, attributeSet, We.a.f25027W, i10, com.apple.android.music.R.style.Widget_Design_TabLayout, 24);
        ColorStateList colorStateListA = p284nf.a.a(getBackground());
        if (colorStateListA != null) {
            Bf.g gVar = new Bf.g();
            gVar.m(colorStateListA);
            gVar.k(context2);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            gVar.l(E.d.d(this));
            setBackground(gVar);
        }
        setSelectedTabIndicator(p480xf.c.d(context2, typedArrayD, 5));
        setSelectedTabIndicatorColor(typedArrayD.getColor(8, 0));
        fVar.b(typedArrayD.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayD.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayD.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayD.getBoolean(9, true));
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(16, 0);
        this.f55116h = dimensionPixelSize;
        this.f55114g = dimensionPixelSize;
        this.f55112f = dimensionPixelSize;
        this.f55110e = dimensionPixelSize;
        this.f55110e = typedArrayD.getDimensionPixelSize(19, dimensionPixelSize);
        this.f55112f = typedArrayD.getDimensionPixelSize(20, dimensionPixelSize);
        this.f55114g = typedArrayD.getDimensionPixelSize(18, dimensionPixelSize);
        this.f55116h = typedArrayD.getDimensionPixelSize(17, dimensionPixelSize);
        if (p480xf.b.b(com.apple.android.music.R.attr.isMaterial3Theme, context2, false)) {
            this.f55119j = com.apple.android.music.R.attr.textAppearanceTitleSmall;
        } else {
            this.f55119j = com.apple.android.music.R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayD.getResourceId(24, com.apple.android.music.R.style.TextAppearance_Design_Tab);
        this.f55121k = resourceId;
        int[] iArr = p191j.a.f59966y;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f55098T = dimensionPixelSize2;
            this.f55135x = p480xf.c.a(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayD.hasValue(22)) {
                this.l = typedArrayD.getResourceId(22, resourceId);
            }
            int i11 = this.l;
            int[] iArr2 = HorizontalScrollView.EMPTY_STATE_SET;
            int[] iArr3 = HorizontalScrollView.SELECTED_STATE_SET;
            if (i11 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i11, iArr);
                try {
                    typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList colorStateListA2 = p480xf.c.a(context2, typedArrayObtainStyledAttributes2, 3);
                    if (colorStateListA2 != null) {
                        this.f55135x = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{colorStateListA2.getColorForState(new int[]{R.attr.state_selected}, colorStateListA2.getDefaultColor()), this.f55135x.getDefaultColor()});
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            }
            if (typedArrayD.hasValue(25)) {
                this.f55135x = p480xf.c.a(context2, typedArrayD, 25);
            }
            if (typedArrayD.hasValue(23)) {
                this.f55135x = new ColorStateList(new int[][]{iArr3, iArr2}, new int[]{typedArrayD.getColor(23, 0), this.f55135x.getDefaultColor()});
            }
            this.f55137y = p480xf.c.a(context2, typedArrayD, 3);
            this.f55097Q = A.e(typedArrayD.getInt(4, -1), null);
            this.f55094H = p480xf.c.a(context2, typedArrayD, 21);
            this.f55113f0 = typedArrayD.getInt(6, BR.negativeOptionDrawable);
            this.f55126o0 = k.d(context2, com.apple.android.music.R.attr.motionEasingEmphasizedInterpolator, Xe.b.f26356b);
            this.f55103a0 = typedArrayD.getDimensionPixelSize(14, -1);
            this.f55105b0 = typedArrayD.getDimensionPixelSize(13, -1);
            this.f55100V = typedArrayD.getResourceId(0, 0);
            this.f55109d0 = typedArrayD.getDimensionPixelSize(1, 0);
            this.f55117h0 = typedArrayD.getInt(15, 1);
            this.f55111e0 = typedArrayD.getInt(2, 0);
            this.f55118i0 = typedArrayD.getBoolean(12, false);
            this.f55124m0 = typedArrayD.getBoolean(26, false);
            typedArrayD.recycle();
            Resources resources = getResources();
            this.f55099U = resources.getDimensionPixelSize(com.apple.android.music.R.dimen.design_tab_text_size_2line);
            this.f55107c0 = resources.getDimensionPixelSize(com.apple.android.music.R.dimen.design_tab_scrollable_min_width);
            e();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes.recycle();
            throw th3;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        c(view);
    }

    public void setSelectedTabIndicator(int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(Bj.a.f(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager f55171a;

        public j(ViewPager viewPager) {
            this.f55171a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a(g gVar) {
            this.f55171a.setCurrentItem(gVar.f55153d);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(g gVar) {
        }
    }
}
