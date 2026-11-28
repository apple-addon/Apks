package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.utils.f1;
import java.util.List;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SwipingGridViewExpanded extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutInflater f40683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R0 f40684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC6171w0 f40685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<CollectionItemView> f40686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40687f;

    public SwipingGridViewExpanded(Context context) {
        this(context, null, 0);
    }

    public final void a() {
        int i10;
        ViewDataBinding viewDataBindingO;
        List<CollectionItemView> list = this.f40686e;
        if (list == null || list.isEmpty() || this.f40685d == null) {
            return;
        }
        this.f40687f = Math.min(4, this.f40686e.size());
        int i11 = 0;
        while (true) {
            i10 = this.f40687f;
            if (i11 >= i10) {
                break;
            }
            if (getChildCount() <= i11) {
                InterfaceC6171w0 interfaceC6171w0 = this.f40685d;
                LayoutInflater layoutInflater = this.f40683b;
                viewDataBindingO = interfaceC6171w0 != null ? androidx.databinding.g.d(layoutInflater, R.layout.grid_a_c, this, false, interfaceC6171w0) : androidx.databinding.g.d(layoutInflater, R.layout.grid_a_c, this, false, androidx.databinding.g.f30585b);
                addView(viewDataBindingO.f30564d, i11);
            } else {
                View childAt = getChildAt(i11);
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                viewDataBindingO = ViewDataBinding.o(childAt);
            }
            viewDataBindingO.j0(92, this.f40686e.get(i11));
            viewDataBindingO.j0(95, this.f40684c);
            viewDataBindingO.n();
            i11++;
        }
        if (i10 < getChildCount()) {
            removeViews(this.f40687f, getChildCount() - this.f40687f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i15 = 0;
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(1);
        View childAt3 = getChildAt(2);
        View childAt4 = getChildAt(3);
        if (childAt != null) {
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth = childAt.getMeasuredWidth();
            f1.k(childAt, paddingLeft, paddingTop, measuredWidth, measuredHeight);
            i14 = measuredHeight;
            i15 = measuredWidth;
        } else {
            i14 = 0;
        }
        int i16 = this.f40682a;
        if (childAt2 != null) {
            f1.k(childAt2, paddingLeft + i15 + i16, paddingTop, i15, i14);
        }
        if (childAt3 != null) {
            f1.k(childAt3, paddingLeft, paddingTop + i14 + i16, i15, i14);
        }
        if (childAt4 != null) {
            f1.k(childAt4, paddingLeft + i15 + i16, paddingTop + i14 + i16, i15, i14);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int i12 = this.f40682a;
        measureChildren(View.MeasureSpec.makeMeasureSpec((int) ((size - i12) / 2.0f), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), i11);
        if (getChildCount() > 0) {
            int i13 = 0;
            int measuredHeight = getChildAt(0).getMeasuredHeight();
            int i14 = this.f40687f;
            if (i14 != 0) {
                i13 = 1;
                if (i14 != 1 && i14 != 2) {
                    i13 = 2;
                }
            }
            i11 = View.MeasureSpec.makeMeasureSpec((i12 * 2) + (i13 * measuredHeight), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    public void setBindingComponent(InterfaceC6171w0 interfaceC6171w0) {
        this.f40685d = interfaceC6171w0;
        a();
    }

    public void setController(R0 r10) {
        this.f40684c = r10;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
            ViewDataBinding viewDataBindingO = ViewDataBinding.o(childAt);
            viewDataBindingO.j0(95, r10);
            viewDataBindingO.n();
        }
    }

    public void setGroupItem(CollectionItemView collectionItemView) {
        if (collectionItemView == null || !(collectionItemView instanceof PageModule)) {
            return;
        }
        this.f40686e = ((PageModule) collectionItemView).getContentItems();
        a();
    }

    public void setGroupItemList(List<CollectionItemView> list) {
        this.f40686e = list;
        a();
    }

    public SwipingGridViewExpanded(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipingGridViewExpanded(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40683b = LayoutInflater.from(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.middleMargin);
        this.f40682a = dimensionPixelSize;
        if (f1.j(context)) {
            return;
        }
        this.f40682a = dimensionPixelSize / 2;
    }
}
