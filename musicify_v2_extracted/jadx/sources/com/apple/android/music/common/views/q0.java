package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class q0 extends HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f42635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewPager f42640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewPager.j f42641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r0 f42642h;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42643a;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(float f10, int i10, int i11) {
            q0 q0Var = q0.this;
            r0 r0Var = q0Var.f42642h;
            int childCount = r0Var.getChildCount();
            if (childCount == 0 || i10 < 0 || i10 >= childCount) {
                return;
            }
            r0Var.f42654g = i10;
            r0Var.f42655h = f10;
            r0Var.invalidate();
            View childAt = r0Var.getChildAt(i10);
            q0Var.a(i10, childAt != null ? (int) (childAt.getWidth() * f10) : 0);
            q0Var.b(i10);
            ViewPager.j jVar = q0Var.f42641g;
            if (jVar != null) {
                jVar.a(f10, i10, i11);
            }
            for (int i12 = 0; i12 < r0Var.getChildCount(); i12++) {
                if (r0Var.getChildAt(i12) instanceof TextView) {
                    TextView textView = (TextView) r0Var.getChildAt(i12);
                    if (i12 == i10) {
                        textView.setContentDescription(((Object) textView.getText()) + q0Var.getContext().getString(R.string.selected));
                    } else {
                        textView.setContentDescription(((Object) textView.getText()) + q0Var.getContext().getString(R.string.unselected));
                    }
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void b(int i10) {
            this.f42643a = i10;
            ViewPager.j jVar = q0.this.f42641g;
            if (jVar != null) {
                jVar.b(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int i10) {
            int i11 = this.f42643a;
            q0 q0Var = q0.this;
            if (i11 == 0) {
                r0 r0Var = q0Var.f42642h;
                r0Var.f42654g = i10;
                r0Var.f42655h = 0.0f;
                r0Var.invalidate();
                q0Var.a(i10, 0);
            }
            ViewPager.j jVar = q0Var.f42641g;
            if (jVar != null) {
                jVar.c(i10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10 = 0;
            while (true) {
                q0 q0Var = q0.this;
                if (i10 >= q0Var.f42642h.getChildCount()) {
                    return;
                }
                if (view == q0Var.f42642h.getChildAt(i10)) {
                    q0Var.f42640f.setCurrentItem(i10);
                    return;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        int a(int i10);

        int b(int i10);
    }

    public q0(Context context) {
        this(context, null);
    }

    public final void a(int i10, int i11) {
        View childAt;
        r0 r0Var = this.f42642h;
        int childCount = r0Var.getChildCount();
        if (childCount == 0 || i10 < 0 || i10 >= childCount || (childAt = r0Var.getChildAt(i10)) == null) {
            return;
        }
        int left = childAt.getLeft() + i11;
        if (i10 > 0 || i11 > 0) {
            left -= this.f42636b;
        }
        scrollTo(left, 0);
    }

    public final void b(int i10) {
        int i11 = 0;
        while (true) {
            r0 r0Var = this.f42642h;
            if (i11 >= r0Var.getChildCount()) {
                return;
            }
            if (i11 == i10) {
                ((TextView) r0Var.getChildAt(i11)).setTextColor(this.f42637c);
            } else if (this.f42635a) {
                ((TextView) r0Var.getChildAt(i11)).setTextColor(getResources().getColor(R.color.system_gray));
            } else {
                ((TextView) r0Var.getChildAt(i11)).setTextColor(com.apple.android.music.utils.F.e(0.4f, this.f42637c));
            }
            i11++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f42640f;
        if (viewPager != null) {
            a(viewPager.getCurrentItem(), 0);
        }
    }

    public void setCustomTabColorizer(c cVar) {
        r0 r0Var = this.f42642h;
        r0Var.f42656j = cVar;
        r0Var.invalidate();
    }

    public void setDividerColors(int... iArr) {
        r0 r0Var = this.f42642h;
        r0Var.f42656j = null;
        r0Var.f42657k.f42659b = iArr;
        r0Var.invalidate();
    }

    public void setNonAlphaUnselectedTab(boolean z10) {
        this.f42635a = z10;
    }

    public void setOnPageChangeListener(ViewPager.j jVar) {
        this.f42641g = jVar;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        r0 r0Var = this.f42642h;
        r0Var.f42656j = null;
        r0Var.f42657k.f42658a = iArr;
        r0Var.invalidate();
    }

    public void setSlidingTabColor(int i10) {
        this.f42637c = i10;
        b(0);
        this.f42642h.postInvalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        View viewInflate;
        TextView textView;
        this.f42640f = viewPager;
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(new a());
            ViewGroup viewGroup = this.f42642h;
            viewGroup.removeAllViews();
            p491y5.a adapter = this.f42640f.getAdapter();
            b bVar = new b();
            for (int i10 = 0; i10 < adapter.c(); i10++) {
                if (this.f42638d != 0) {
                    viewInflate = LayoutInflater.from(getContext()).inflate(this.f42638d, viewGroup, false);
                    textView = (TextView) viewInflate.findViewById(this.f42639e);
                } else {
                    viewInflate = null;
                    textView = null;
                }
                if (viewInflate == null) {
                    TextView textView2 = new TextView(getContext());
                    textView2.setGravity(17);
                    textView2.setTextSize(2, 12.0f);
                    textView2.setTypeface(Typeface.DEFAULT_BOLD);
                    TypedValue typedValue = new TypedValue();
                    getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
                    textView2.setBackgroundResource(typedValue.resourceId);
                    textView2.setAllCaps(true);
                    int i11 = (int) (getResources().getDisplayMetrics().density * 16.0f);
                    textView2.setPadding(i11, i11, i11, i11);
                    viewInflate = textView2;
                }
                if (textView == null && TextView.class.isInstance(viewInflate)) {
                    textView = (TextView) viewInflate;
                }
                textView.setText(adapter.e(i10));
                viewInflate.setOnClickListener(bVar);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewInflate.getLayoutParams();
                layoutParams.weight = this.f42640f.getAdapter().c();
                layoutParams.height = -1;
                viewGroup.addView(viewInflate, layoutParams);
            }
        }
    }

    public q0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public q0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        this.f42636b = (int) (getResources().getDisplayMetrics().density * 24.0f);
        r0 r0Var = new r0(context, attributeSet);
        this.f42642h = r0Var;
        int id2 = r0Var.getId();
        if (id2 != -1) {
            try {
                getResources().getResourceEntryName(id2);
            } catch (Resources.NotFoundException unused) {
                Integer.toHexString(id2);
            }
        }
        this.f42642h.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 5;
        this.f42637c = getResources().getColor(R.color.color_primary);
        addView(this.f42642h, layoutParams);
    }
}
