package androidx.appcompat.widget;

import Re.T1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import p330q.A;
import p330q.C5736o;
import p330q.C5744x;
import p330q.X;
import p330q.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T1 f29812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayoutCompat f29813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C5744x f29814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29819h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseAdapter {
        public a() {
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return b.this.f29813b.getChildCount();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            return ((C0346b) b.this.f29813b.getChildAt(i10)).f29821a;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view != null) {
                C0346b c0346b = (C0346b) view;
                c0346b.f29821a = (k.a.c) getItem(i10);
                c0346b.a();
                return view;
            }
            k.a.c cVar = (k.a.c) getItem(i10);
            b bVar = b.this;
            C0346b c0346b2 = bVar.new C0346b(bVar.getContext(), cVar);
            c0346b2.setBackgroundDrawable(null);
            c0346b2.setLayoutParams(new AbsListView.LayoutParams(-1, bVar.f29818g));
            return c0346b2;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0346b extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k.a.c f29821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public A f29822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C5736o f29823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f29824d;

        public C0346b(Context context, k.a.c cVar) {
            super(context, null, R.attr.actionBarTabStyle);
            int[] iArr = {android.R.attr.background};
            this.f29821a = cVar;
            X xF = X.f(context, null, iArr, R.attr.actionBarTabStyle);
            if (xF.f68786b.hasValue(0)) {
                setBackgroundDrawable(xF.b(0));
            }
            xF.g();
            setGravity(8388627);
            a();
        }

        public final void a() {
            k.a.c cVar = this.f29821a;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f29824d = viewB;
                A a10 = this.f29822b;
                if (a10 != null) {
                    a10.setVisibility(8);
                }
                C5736o c5736o = this.f29823c;
                if (c5736o != null) {
                    c5736o.setVisibility(8);
                    this.f29823c.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f29824d;
            if (view != null) {
                removeView(view);
                this.f29824d = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f29823c == null) {
                    C5736o c5736o2 = new C5736o(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    c5736o2.setLayoutParams(layoutParams);
                    addView(c5736o2, 0);
                    this.f29823c = c5736o2;
                }
                this.f29823c.setImageDrawable(drawableC);
                this.f29823c.setVisibility(0);
            } else {
                C5736o c5736o3 = this.f29823c;
                if (c5736o3 != null) {
                    c5736o3.setVisibility(8);
                    this.f29823c.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                A a11 = this.f29822b;
                if (a11 != null) {
                    a11.setVisibility(8);
                    this.f29822b.setText((CharSequence) null);
                }
            } else {
                if (this.f29822b == null) {
                    A a12 = new A(getContext(), null, R.attr.actionBarTabTextStyle);
                    a12.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    a12.setLayoutParams(layoutParams2);
                    addView(a12);
                    this.f29822b = a12;
                }
                this.f29822b.setText(charSequenceD);
                this.f29822b.setVisibility(0);
            }
            C5736o c5736o4 = this.f29823c;
            if (c5736o4 != null) {
                c5736o4.setContentDescription(cVar.a());
            }
            b0.a(this, zIsEmpty ? cVar.a() : null);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            b bVar = b.this;
            if (bVar.f29816e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = bVar.f29816e;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, C.BUFFER_FLAG_ENCRYPTED), i11);
                }
            }
        }

        @Override // android.view.View
        public final void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f29826a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f29826a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f29826a) {
                return;
            }
            b.this.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            b.this.setVisibility(0);
            this.f29826a = false;
        }
    }

    static {
        new DecelerateInterpolator();
    }

    public b(Context context) {
        super(context);
        new c();
        setHorizontalScrollBarEnabled(false);
        p289o.a aVarA = p289o.a.a(context);
        setContentHeight(aVarA.c());
        this.f29817f = aVarA.f66242a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        this.f29813b = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    public final void a() {
        C5744x c5744x = this.f29814c;
        if (c5744x != null && c5744x.getParent() == this) {
            removeView(this.f29814c);
            addView(this.f29813b, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.f29814c.getSelectedItemPosition());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        T1 t9 = this.f29812a;
        if (t9 != null) {
            post(t9);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p289o.a aVarA = p289o.a.a(getContext());
        setContentHeight(aVarA.c());
        this.f29817f = aVarA.f66242a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        T1 t9 = this.f29812a;
        if (t9 != null) {
            removeCallbacks(t9);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((C0346b) view).f29821a.e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        LinearLayoutCompat linearLayoutCompat = this.f29813b;
        int childCount = linearLayoutCompat.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f29816e = -1;
        } else {
            if (childCount > 2) {
                this.f29816e = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f29816e = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f29816e = Math.min(this.f29816e, this.f29817f);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f29818g, C.BUFFER_FLAG_ENCRYPTED);
        if (z10 || !this.f29815d) {
            a();
        } else {
            linearLayoutCompat.measure(0, iMakeMeasureSpec);
            if (linearLayoutCompat.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                C5744x c5744x = this.f29814c;
                if (c5744x == null || c5744x.getParent() != this) {
                    if (this.f29814c == null) {
                        C5744x c5744x2 = new C5744x(getContext(), null, R.attr.actionDropDownStyle);
                        c5744x2.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
                        c5744x2.setOnItemSelectedListener(this);
                        this.f29814c = c5744x2;
                    }
                    removeView(linearLayoutCompat);
                    addView(this.f29814c, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f29814c.getAdapter() == null) {
                        this.f29814c.setAdapter((SpinnerAdapter) new a());
                    }
                    Runnable runnable = this.f29812a;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f29812a = null;
                    }
                    this.f29814c.setSelection(this.f29819h);
                }
            } else {
                a();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f29819h);
    }

    public void setAllowCollapse(boolean z10) {
        this.f29815d = z10;
    }

    public void setContentHeight(int i10) {
        this.f29818g = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f29819h = i10;
        LinearLayoutCompat linearLayoutCompat = this.f29813b;
        int childCount = linearLayoutCompat.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = linearLayoutCompat.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                View childAt2 = linearLayoutCompat.getChildAt(i10);
                Runnable runnable = this.f29812a;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                T1 t9 = new T1(this, 2, childAt2);
                this.f29812a = t9;
                post(t9);
            }
            i11++;
        }
        C5744x c5744x = this.f29814c;
        if (c5744x == null || i10 < 0) {
            return;
        }
        c5744x.setSelection(i10);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
