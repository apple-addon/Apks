package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.CoroutineLiveData;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p204Jc.C2859a;
import p355Qj.C4875l0;
import p829q8.InterfaceC22696w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SwipingListView extends ViewGroup {

    /* JADX INFO: renamed from: j */
    public static final CoroutineLiveData f41876j;

    /* JADX INFO: renamed from: a */
    public int f41877a;

    /* JADX INFO: renamed from: b */
    public int f41878b;

    /* JADX INFO: renamed from: c */
    public final LayoutInflater f41879c;

    /* JADX INFO: renamed from: d */
    public InterfaceC11571R0 f41880d;

    /* JADX INFO: renamed from: e */
    public InterfaceC22696w0 f41881e;

    /* JADX INFO: renamed from: f */
    public List<CollectionItemView> f41882f;

    /* JADX INFO: renamed from: g */
    public C13641a f41883g;

    /* JADX INFO: renamed from: h */
    public final C11505H0 f41884h;

    static {
        C4875l0 c4875l0 = C13653e.f47636g;
        C19981l.m26525g(c4875l0, "<this>");
        f41876j = C9180n.m12819b(c4875l0, null, 3);
    }

    public SwipingListView(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m15874a() {
        int i10;
        ViewDataBinding viewDataBindingM11676o;
        List<CollectionItemView> list = this.f41882f;
        if (list == null || list.isEmpty() || this.f41881e == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            i10 = this.f41877a;
            if (i11 >= i10) {
                break;
            }
            if (getChildCount() <= i11) {
                InterfaceC22696w0 interfaceC22696w0 = this.f41881e;
                LayoutInflater layoutInflater = this.f41879c;
                viewDataBindingM11676o = interfaceC22696w0 != null ? C8878g.m11715d(layoutInflater, this.f41878b, this, true, interfaceC22696w0) : C8878g.m11715d(layoutInflater, this.f41878b, this, true, C8878g.f31039b);
            } else {
                View childAt = getChildAt(i11);
                DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                viewDataBindingM11676o = ViewDataBinding.m11676o(childAt);
            }
            viewDataBindingM11676o.mo11688j0(92, this.f41882f.get(i11));
            viewDataBindingM11676o.mo11688j0(95, this.f41880d);
            viewDataBindingM11676o.mo11688j0(C13449BR.isUsedInSwipingLists, Boolean.TRUE);
            viewDataBindingM11676o.mo11688j0(336, Integer.valueOf(i11));
            CollectionItemView collectionItemView = this.f41882f.get(i11);
            viewDataBindingM11676o.mo11688j0(240, Boolean.valueOf(collectionItemView != null && this.f41883g.m17280d(collectionItemView)));
            viewDataBindingM11676o.m11694n();
            i11++;
        }
        if (i10 < getChildCount()) {
            removeViews(this.f41877a, getChildCount() - this.f41877a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC9131C interfaceC9131CM4704b = C2859a.m4704b(this);
        if (interfaceC9131CM4704b != null) {
            f41876j.observe(interfaceC9131CM4704b, this.f41884h);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f41876j.removeObserver(this.f41884h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (getChildCount() == 0) {
            return;
        }
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            iMax = Math.max(getChildAt(i14).getMeasuredHeight(), iMax);
            iMax2 = Math.max(getChildAt(i14).getMeasuredWidth(), iMax2);
        }
        for (int i15 = 0; i15 < this.f41877a; i15++) {
            View childAt = getChildAt(i15);
            if (childAt != null) {
                C15557f1.m19407k(childAt, 0, iMax * i15, iMax2, iMax);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChildren(i10, i11);
        if (getChildCount() > 0) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                iMax = Math.max(getChildAt(i12).getMeasuredHeight(), iMax);
            }
            i11 = View.MeasureSpec.makeMeasureSpec((this.f41877a * iMax) + (C15557f1.m19406j(getContext()) ? (int) getContext().getResources().getDimension(R.dimen.top_chart_bottom_margin) : 0), C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    public void setBindingComponent(InterfaceC22696w0 interfaceC22696w0) {
        this.f41881e = interfaceC22696w0;
        m15874a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public void setChartGroupItem(List<CollectionItemView> list) {
        int i10;
        if (list == null || list.isEmpty()) {
            return;
        }
        int contentType = list.get(0).getContentType();
        if (contentType == 1) {
            this.f41878b = R.layout.swiping_chart_item_a2;
        } else if (contentType == 9) {
            this.f41878b = R.layout.large_list_d2_station;
        } else if (contentType == 36 || contentType == 42) {
            this.f41878b = R.layout.swiping_chart_item_a2;
        } else {
            this.f41878b = R.layout.large_list_item;
        }
        if (contentType == 1 || contentType == 42 || contentType == 36) {
            this.f41881e.getClass();
            i10 = 4;
        } else {
            i10 = 3;
        }
        this.f41877a = Math.min(i10, list.size());
        this.f41882f = list;
        m15874a();
    }

    public void setController(InterfaceC11571R0 interfaceC11571R0) {
        this.f41880d = interfaceC11571R0;
        m15874a();
    }

    public SwipingListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.android.music.common.H0] */
    public SwipingListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41883g = C13641a.f47589g;
        this.f41884h = new InterfaceC9141K() { // from class: com.apple.android.music.common.H0
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                C13641a c13641a = (C13641a) obj;
                SwipingListView swipingListView = this.f41651a;
                C13641a c13641a2 = swipingListView.f41883g;
                swipingListView.f41883g = c13641a;
                if (!c13641a.m17281e(c13641a2) || swipingListView.f41882f == null) {
                    return;
                }
                int iMin = Math.min(swipingListView.f41877a, swipingListView.getChildCount());
                for (int i11 = 0; i11 < iMin; i11++) {
                    View childAt = swipingListView.getChildAt(i11);
                    DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                    ViewDataBinding viewDataBindingM11676o = ViewDataBinding.m11676o(childAt);
                    if (viewDataBindingM11676o != null) {
                        CollectionItemView collectionItemView = swipingListView.f41882f.get(i11);
                        viewDataBindingM11676o.mo11688j0(240, Boolean.valueOf(collectionItemView != null && swipingListView.f41883g.m17280d(collectionItemView)));
                        viewDataBindingM11676o.m11694n();
                    }
                }
            }
        };
        this.f41879c = LayoutInflater.from(context);
    }
}
