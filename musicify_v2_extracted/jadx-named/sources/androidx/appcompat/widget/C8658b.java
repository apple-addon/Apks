package androidx.appcompat.widget;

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
import com.google.android.exoplayer2.C16311C;
import p371Re.RunnableC5209T1;
import p722k.AbstractC19606a;
import p784o.C20922a;
import p821q.C21673A;
import p821q.C21695X;
import p821q.C21701b0;
import p821q.C21717o;
import p821q.C21726x;

/* JADX INFO: renamed from: androidx.appcompat.widget.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8658b extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a */
    public RunnableC5209T1 f30248a;

    /* JADX INFO: renamed from: b */
    public final LinearLayoutCompat f30249b;

    /* JADX INFO: renamed from: c */
    public C21726x f30250c;

    /* JADX INFO: renamed from: d */
    public boolean f30251d;

    /* JADX INFO: renamed from: e */
    public int f30252e;

    /* JADX INFO: renamed from: f */
    public int f30253f;

    /* JADX INFO: renamed from: g */
    public int f30254g;

    /* JADX INFO: renamed from: h */
    public int f30255h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseAdapter {
        public a() {
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return C8658b.this.f30249b.getChildCount();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            return ((b) C8658b.this.f30249b.getChildAt(i10)).f30257a;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view != null) {
                b bVar = (b) view;
                bVar.f30257a = (AbstractC19606a.c) getItem(i10);
                bVar.m11357a();
                return view;
            }
            AbstractC19606a.c cVar = (AbstractC19606a.c) getItem(i10);
            C8658b c8658b = C8658b.this;
            b bVar2 = c8658b.new b(c8658b.getContext(), cVar);
            bVar2.setBackgroundDrawable(null);
            bVar2.setLayoutParams(new AbsListView.LayoutParams(-1, c8658b.f30254g));
            return bVar2;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends LinearLayout {

        /* JADX INFO: renamed from: a */
        public AbstractC19606a.c f30257a;

        /* JADX INFO: renamed from: b */
        public C21673A f30258b;

        /* JADX INFO: renamed from: c */
        public C21717o f30259c;

        /* JADX INFO: renamed from: d */
        public View f30260d;

        public b(Context context, AbstractC19606a.c cVar) {
            super(context, null, R.attr.actionBarTabStyle);
            int[] iArr = {android.R.attr.background};
            this.f30257a = cVar;
            C21695X c21695xM28380f = C21695X.m28380f(context, null, iArr, R.attr.actionBarTabStyle);
            if (c21695xM28380f.f70481b.hasValue(0)) {
                setBackgroundDrawable(c21695xM28380f.m28382b(0));
            }
            c21695xM28380f.m28385g();
            setGravity(8388627);
            m11357a();
        }

        /* JADX INFO: renamed from: a */
        public final void m11357a() {
            AbstractC19606a.c cVar = this.f30257a;
            View viewM26097b = cVar.m26097b();
            if (viewM26097b != null) {
                ViewParent parent = viewM26097b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewM26097b);
                    }
                    addView(viewM26097b);
                }
                this.f30260d = viewM26097b;
                C21673A c21673a = this.f30258b;
                if (c21673a != null) {
                    c21673a.setVisibility(8);
                }
                C21717o c21717o = this.f30259c;
                if (c21717o != null) {
                    c21717o.setVisibility(8);
                    this.f30259c.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f30260d;
            if (view != null) {
                removeView(view);
                this.f30260d = null;
            }
            Drawable drawableM26098c = cVar.m26098c();
            CharSequence charSequenceM26099d = cVar.m26099d();
            if (drawableM26098c != null) {
                if (this.f30259c == null) {
                    C21717o c21717o2 = new C21717o(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    c21717o2.setLayoutParams(layoutParams);
                    addView(c21717o2, 0);
                    this.f30259c = c21717o2;
                }
                this.f30259c.setImageDrawable(drawableM26098c);
                this.f30259c.setVisibility(0);
            } else {
                C21717o c21717o3 = this.f30259c;
                if (c21717o3 != null) {
                    c21717o3.setVisibility(8);
                    this.f30259c.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM26099d);
            if (zIsEmpty) {
                C21673A c21673a2 = this.f30258b;
                if (c21673a2 != null) {
                    c21673a2.setVisibility(8);
                    this.f30258b.setText((CharSequence) null);
                }
            } else {
                if (this.f30258b == null) {
                    C21673A c21673a3 = new C21673A(getContext(), null, R.attr.actionBarTabTextStyle);
                    c21673a3.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    c21673a3.setLayoutParams(layoutParams2);
                    addView(c21673a3);
                    this.f30258b = c21673a3;
                }
                this.f30258b.setText(charSequenceM26099d);
                this.f30258b.setVisibility(0);
            }
            C21717o c21717o4 = this.f30259c;
            if (c21717o4 != null) {
                c21717o4.setContentDescription(cVar.m26096a());
            }
            C21701b0.m28391a(this, zIsEmpty ? cVar.m26096a() : null);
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
            C8658b c8658b = C8658b.this;
            if (c8658b.f30252e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = c8658b.f30252e;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, C16311C.BUFFER_FLAG_ENCRYPTED), i11);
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

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f30262a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f30262a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f30262a) {
                return;
            }
            C8658b.this.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            C8658b.this.setVisibility(0);
            this.f30262a = false;
        }
    }

    static {
        new DecelerateInterpolator();
    }

    public C8658b(Context context) {
        super(context);
        new c();
        setHorizontalScrollBarEnabled(false);
        C20922a c20922aM27501a = C20922a.m27501a(context);
        setContentHeight(c20922aM27501a.m27503c());
        this.f30253f = c20922aM27501a.f67905a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R.attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.C8627a(-2, -1));
        this.f30249b = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    /* JADX INFO: renamed from: a */
    public final void m11356a() {
        C21726x c21726x = this.f30250c;
        if (c21726x != null && c21726x.getParent() == this) {
            removeView(this.f30250c);
            addView(this.f30249b, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.f30250c.getSelectedItemPosition());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        RunnableC5209T1 runnableC5209T1 = this.f30248a;
        if (runnableC5209T1 != null) {
            post(runnableC5209T1);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C20922a c20922aM27501a = C20922a.m27501a(getContext());
        setContentHeight(c20922aM27501a.m27503c());
        this.f30253f = c20922aM27501a.f67905a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RunnableC5209T1 runnableC5209T1 = this.f30248a;
        if (runnableC5209T1 != null) {
            removeCallbacks(runnableC5209T1);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((b) view).f30257a.m26100e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        LinearLayoutCompat linearLayoutCompat = this.f30249b;
        int childCount = linearLayoutCompat.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f30252e = -1;
        } else {
            if (childCount > 2) {
                this.f30252e = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f30252e = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f30252e = Math.min(this.f30252e, this.f30253f);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f30254g, C16311C.BUFFER_FLAG_ENCRYPTED);
        if (z10 || !this.f30251d) {
            m11356a();
        } else {
            linearLayoutCompat.measure(0, iMakeMeasureSpec);
            if (linearLayoutCompat.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                C21726x c21726x = this.f30250c;
                if (c21726x == null || c21726x.getParent() != this) {
                    if (this.f30250c == null) {
                        C21726x c21726x2 = new C21726x(getContext(), null, R.attr.actionDropDownStyle);
                        c21726x2.setLayoutParams(new LinearLayoutCompat.C8627a(-2, -1));
                        c21726x2.setOnItemSelectedListener(this);
                        this.f30250c = c21726x2;
                    }
                    removeView(linearLayoutCompat);
                    addView(this.f30250c, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f30250c.getAdapter() == null) {
                        this.f30250c.setAdapter((SpinnerAdapter) new a());
                    }
                    Runnable runnable = this.f30248a;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f30248a = null;
                    }
                    this.f30250c.setSelection(this.f30255h);
                }
            } else {
                m11356a();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f30255h);
    }

    public void setAllowCollapse(boolean z10) {
        this.f30251d = z10;
    }

    public void setContentHeight(int i10) {
        this.f30254g = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f30255h = i10;
        LinearLayoutCompat linearLayoutCompat = this.f30249b;
        int childCount = linearLayoutCompat.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = linearLayoutCompat.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                View childAt2 = linearLayoutCompat.getChildAt(i10);
                Runnable runnable = this.f30248a;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                RunnableC5209T1 runnableC5209T1 = new RunnableC5209T1(this, 2, childAt2);
                this.f30248a = runnableC5209T1;
                post(runnableC5209T1);
            }
            i11++;
        }
        C21726x c21726x = this.f30250c;
        if (c21726x == null || i10 < 0) {
            return;
        }
        c21726x.setSelection(i10);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
