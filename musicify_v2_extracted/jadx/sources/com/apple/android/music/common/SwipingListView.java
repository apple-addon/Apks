package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.CoroutineLiveData;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.utils.f1;
import java.util.List;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SwipingListView extends ViewGroup {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CoroutineLiveData f40688j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutInflater f40691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R0 f40692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC6171w0 f40693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<CollectionItemView> f40694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3882a f40695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H0 f40696h;

    static {
        Qj.l0 l0Var = C3890e.f46365g;
        kotlin.jvm.internal.l.g(l0Var, "<this>");
        f40688j = C2916n.b(l0Var, null, 3);
    }

    public SwipingListView(Context context) {
        this(context, null, 0);
    }

    public final void a() {
        int i10;
        ViewDataBinding viewDataBindingO;
        List<CollectionItemView> list = this.f40694f;
        if (list == null || list.isEmpty() || this.f40693e == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            i10 = this.f40689a;
            if (i11 >= i10) {
                break;
            }
            if (getChildCount() <= i11) {
                InterfaceC6171w0 interfaceC6171w0 = this.f40693e;
                LayoutInflater layoutInflater = this.f40691c;
                viewDataBindingO = interfaceC6171w0 != null ? androidx.databinding.g.d(layoutInflater, this.f40690b, this, true, interfaceC6171w0) : androidx.databinding.g.d(layoutInflater, this.f40690b, this, true, androidx.databinding.g.f30585b);
            } else {
                View childAt = getChildAt(i11);
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                viewDataBindingO = ViewDataBinding.o(childAt);
            }
            viewDataBindingO.j0(92, this.f40694f.get(i11));
            viewDataBindingO.j0(95, this.f40692d);
            viewDataBindingO.j0(BR.isUsedInSwipingLists, Boolean.TRUE);
            viewDataBindingO.j0(336, Integer.valueOf(i11));
            CollectionItemView collectionItemView = this.f40694f.get(i11);
            viewDataBindingO.j0(240, Boolean.valueOf(collectionItemView != null && this.f40695g.d(collectionItemView)));
            viewDataBindingO.n();
            i11++;
        }
        if (i10 < getChildCount()) {
            removeViews(this.f40689a, getChildCount() - this.f40689a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.lifecycle.C cB = Jc.a.b(this);
        if (cB != null) {
            f40688j.observe(cB, this.f40696h);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f40688j.removeObserver(this.f40696h);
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
        for (int i15 = 0; i15 < this.f40689a; i15++) {
            View childAt = getChildAt(i15);
            if (childAt != null) {
                f1.k(childAt, 0, iMax * i15, iMax2, iMax);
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
            i11 = View.MeasureSpec.makeMeasureSpec((this.f40689a * iMax) + (f1.j(getContext()) ? (int) getContext().getResources().getDimension(R.dimen.top_chart_bottom_margin) : 0), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    public void setBindingComponent(InterfaceC6171w0 interfaceC6171w0) {
        this.f40693e = interfaceC6171w0;
        a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public void setChartGroupItem(List<CollectionItemView> list) {
        int i10;
        if (list == null || list.isEmpty()) {
            return;
        }
        int contentType = list.get(0).getContentType();
        if (contentType == 1) {
            this.f40690b = R.layout.swiping_chart_item_a2;
        } else if (contentType == 9) {
            this.f40690b = R.layout.large_list_d2_station;
        } else if (contentType == 36 || contentType == 42) {
            this.f40690b = R.layout.swiping_chart_item_a2;
        } else {
            this.f40690b = R.layout.large_list_item;
        }
        if (contentType == 1 || contentType == 42 || contentType == 36) {
            this.f40693e.getClass();
            i10 = 4;
        } else {
            i10 = 3;
        }
        this.f40689a = Math.min(i10, list.size());
        this.f40694f = list;
        a();
    }

    public void setController(R0 r10) {
        this.f40692d = r10;
        a();
    }

    public SwipingListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.android.music.common.H0] */
    public SwipingListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40695g = C3882a.f46318g;
        this.f40696h = new androidx.lifecycle.K() { // from class: com.apple.android.music.common.H0
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                C3882a c3882a = (C3882a) obj;
                SwipingListView swipingListView = this.f40466a;
                C3882a c3882a2 = swipingListView.f40695g;
                swipingListView.f40695g = c3882a;
                if (!c3882a.e(c3882a2) || swipingListView.f40694f == null) {
                    return;
                }
                int iMin = Math.min(swipingListView.f40689a, swipingListView.getChildCount());
                for (int i11 = 0; i11 < iMin; i11++) {
                    View childAt = swipingListView.getChildAt(i11);
                    DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                    ViewDataBinding viewDataBindingO = ViewDataBinding.o(childAt);
                    if (viewDataBindingO != null) {
                        CollectionItemView collectionItemView = swipingListView.f40694f.get(i11);
                        viewDataBindingO.j0(240, Boolean.valueOf(collectionItemView != null && swipingListView.f40695g.d(collectionItemView)));
                        viewDataBindingO.n();
                    }
                }
            }
        };
        this.f40691c = LayoutInflater.from(context);
    }
}
