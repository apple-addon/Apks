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
import com.apple.android.music.utils.C15493F;
import p968y5.AbstractC25286a;

/* JADX INFO: renamed from: com.apple.android.music.common.views.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12154q0 extends HorizontalScrollView {

    /* JADX INFO: renamed from: a */
    public boolean f43841a;

    /* JADX INFO: renamed from: b */
    public final int f43842b;

    /* JADX INFO: renamed from: c */
    public int f43843c;

    /* JADX INFO: renamed from: d */
    public int f43844d;

    /* JADX INFO: renamed from: e */
    public int f43845e;

    /* JADX INFO: renamed from: f */
    public ViewPager f43846f;

    /* JADX INFO: renamed from: g */
    public ViewPager.InterfaceC9524j f43847g;

    /* JADX INFO: renamed from: h */
    public final C12156r0 f43848h;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewPager.InterfaceC9524j {

        /* JADX INFO: renamed from: a */
        public int f43849a;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: a */
        public final void mo13900a(float f10, int i10, int i11) {
            C12154q0 c12154q0 = C12154q0.this;
            C12156r0 c12156r0 = c12154q0.f43848h;
            int childCount = c12156r0.getChildCount();
            if (childCount == 0 || i10 < 0 || i10 >= childCount) {
                return;
            }
            c12156r0.f43860g = i10;
            c12156r0.f43861h = f10;
            c12156r0.invalidate();
            View childAt = c12156r0.getChildAt(i10);
            c12154q0.m16200a(i10, childAt != null ? (int) (childAt.getWidth() * f10) : 0);
            c12154q0.m16201b(i10);
            ViewPager.InterfaceC9524j interfaceC9524j = c12154q0.f43847g;
            if (interfaceC9524j != null) {
                interfaceC9524j.mo13900a(f10, i10, i11);
            }
            for (int i12 = 0; i12 < c12156r0.getChildCount(); i12++) {
                if (c12156r0.getChildAt(i12) instanceof TextView) {
                    TextView textView = (TextView) c12156r0.getChildAt(i12);
                    if (i12 == i10) {
                        textView.setContentDescription(((Object) textView.getText()) + c12154q0.getContext().getString(R.string.selected));
                    } else {
                        textView.setContentDescription(((Object) textView.getText()) + c12154q0.getContext().getString(R.string.unselected));
                    }
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: b */
        public final void mo13901b(int i10) {
            this.f43849a = i10;
            ViewPager.InterfaceC9524j interfaceC9524j = C12154q0.this.f43847g;
            if (interfaceC9524j != null) {
                interfaceC9524j.mo13901b(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: c */
        public final void mo13902c(int i10) {
            int i11 = this.f43849a;
            C12154q0 c12154q0 = C12154q0.this;
            if (i11 == 0) {
                C12156r0 c12156r0 = c12154q0.f43848h;
                c12156r0.f43860g = i10;
                c12156r0.f43861h = 0.0f;
                c12156r0.invalidate();
                c12154q0.m16200a(i10, 0);
            }
            ViewPager.InterfaceC9524j interfaceC9524j = c12154q0.f43847g;
            if (interfaceC9524j != null) {
                interfaceC9524j.mo13902c(i10);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.q0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10 = 0;
            while (true) {
                C12154q0 c12154q0 = C12154q0.this;
                if (i10 >= c12154q0.f43848h.getChildCount()) {
                    return;
                }
                if (view == c12154q0.f43848h.getChildAt(i10)) {
                    c12154q0.f43846f.setCurrentItem(i10);
                    return;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.q0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        int mo16202a(int i10);

        /* JADX INFO: renamed from: b */
        int mo16203b(int i10);
    }

    public C12154q0(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m16200a(int i10, int i11) {
        View childAt;
        C12156r0 c12156r0 = this.f43848h;
        int childCount = c12156r0.getChildCount();
        if (childCount == 0 || i10 < 0 || i10 >= childCount || (childAt = c12156r0.getChildAt(i10)) == null) {
            return;
        }
        int left = childAt.getLeft() + i11;
        if (i10 > 0 || i11 > 0) {
            left -= this.f43842b;
        }
        scrollTo(left, 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m16201b(int i10) {
        int i11 = 0;
        while (true) {
            C12156r0 c12156r0 = this.f43848h;
            if (i11 >= c12156r0.getChildCount()) {
                return;
            }
            if (i11 == i10) {
                ((TextView) c12156r0.getChildAt(i11)).setTextColor(this.f43843c);
            } else if (this.f43841a) {
                ((TextView) c12156r0.getChildAt(i11)).setTextColor(getResources().getColor(R.color.system_gray));
            } else {
                ((TextView) c12156r0.getChildAt(i11)).setTextColor(C15493F.m19325e(0.4f, this.f43843c));
            }
            i11++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f43846f;
        if (viewPager != null) {
            m16200a(viewPager.getCurrentItem(), 0);
        }
    }

    public void setCustomTabColorizer(c cVar) {
        C12156r0 c12156r0 = this.f43848h;
        c12156r0.f43862j = cVar;
        c12156r0.invalidate();
    }

    public void setDividerColors(int... iArr) {
        C12156r0 c12156r0 = this.f43848h;
        c12156r0.f43862j = null;
        c12156r0.f43863k.f43865b = iArr;
        c12156r0.invalidate();
    }

    public void setNonAlphaUnselectedTab(boolean z10) {
        this.f43841a = z10;
    }

    public void setOnPageChangeListener(ViewPager.InterfaceC9524j interfaceC9524j) {
        this.f43847g = interfaceC9524j;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        C12156r0 c12156r0 = this.f43848h;
        c12156r0.f43862j = null;
        c12156r0.f43863k.f43864a = iArr;
        c12156r0.invalidate();
    }

    public void setSlidingTabColor(int i10) {
        this.f43843c = i10;
        m16201b(0);
        this.f43848h.postInvalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        View viewInflate;
        TextView textView;
        this.f43846f = viewPager;
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(new a());
            ViewGroup viewGroup = this.f43848h;
            viewGroup.removeAllViews();
            AbstractC25286a adapter = this.f43846f.getAdapter();
            b bVar = new b();
            for (int i10 = 0; i10 < adapter.mo16520c(); i10++) {
                if (this.f43844d != 0) {
                    viewInflate = LayoutInflater.from(getContext()).inflate(this.f43844d, viewGroup, false);
                    textView = (TextView) viewInflate.findViewById(this.f43845e);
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
                textView.setText(adapter.mo16521e(i10));
                viewInflate.setOnClickListener(bVar);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewInflate.getLayoutParams();
                layoutParams.weight = this.f43846f.getAdapter().mo16520c();
                layoutParams.height = -1;
                viewGroup.addView(viewInflate, layoutParams);
            }
        }
    }

    public C12154q0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C12154q0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        this.f43842b = (int) (getResources().getDisplayMetrics().density * 24.0f);
        C12156r0 c12156r0 = new C12156r0(context, attributeSet);
        this.f43848h = c12156r0;
        int id2 = c12156r0.getId();
        if (id2 != -1) {
            try {
                getResources().getResourceEntryName(id2);
            } catch (Resources.NotFoundException unused) {
                Integer.toHexString(id2);
            }
        }
        this.f43848h.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 5;
        this.f43843c = getResources().getColor(R.color.color_primary);
        addView(this.f43848h, layoutParams);
    }
}
