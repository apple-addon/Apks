package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import p829q8.InterfaceC22696w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SwipingGridViewExpanded extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final int f41870a;

    /* JADX INFO: renamed from: b */
    public final LayoutInflater f41871b;

    /* JADX INFO: renamed from: c */
    public InterfaceC11571R0 f41872c;

    /* JADX INFO: renamed from: d */
    public InterfaceC22696w0 f41873d;

    /* JADX INFO: renamed from: e */
    public List<CollectionItemView> f41874e;

    /* JADX INFO: renamed from: f */
    public int f41875f;

    public SwipingGridViewExpanded(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m15873a() {
        int i10;
        ViewDataBinding viewDataBindingM11676o;
        List<CollectionItemView> list = this.f41874e;
        if (list == null || list.isEmpty() || this.f41873d == null) {
            return;
        }
        this.f41875f = Math.min(4, this.f41874e.size());
        int i11 = 0;
        while (true) {
            i10 = this.f41875f;
            if (i11 >= i10) {
                break;
            }
            if (getChildCount() <= i11) {
                InterfaceC22696w0 interfaceC22696w0 = this.f41873d;
                LayoutInflater layoutInflater = this.f41871b;
                viewDataBindingM11676o = interfaceC22696w0 != null ? C8878g.m11715d(layoutInflater, R.layout.grid_a_c, this, false, interfaceC22696w0) : C8878g.m11715d(layoutInflater, R.layout.grid_a_c, this, false, C8878g.f31039b);
                addView(viewDataBindingM11676o.f31017d, i11);
            } else {
                View childAt = getChildAt(i11);
                DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                viewDataBindingM11676o = ViewDataBinding.m11676o(childAt);
            }
            viewDataBindingM11676o.mo11688j0(92, this.f41874e.get(i11));
            viewDataBindingM11676o.mo11688j0(95, this.f41872c);
            viewDataBindingM11676o.m11694n();
            i11++;
        }
        if (i10 < getChildCount()) {
            removeViews(this.f41875f, getChildCount() - this.f41875f);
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
            C15557f1.m19407k(childAt, paddingLeft, paddingTop, measuredWidth, measuredHeight);
            i14 = measuredHeight;
            i15 = measuredWidth;
        } else {
            i14 = 0;
        }
        int i16 = this.f41870a;
        if (childAt2 != null) {
            C15557f1.m19407k(childAt2, paddingLeft + i15 + i16, paddingTop, i15, i14);
        }
        if (childAt3 != null) {
            C15557f1.m19407k(childAt3, paddingLeft, paddingTop + i14 + i16, i15, i14);
        }
        if (childAt4 != null) {
            C15557f1.m19407k(childAt4, paddingLeft + i15 + i16, paddingTop + i14 + i16, i15, i14);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int i12 = this.f41870a;
        measureChildren(View.MeasureSpec.makeMeasureSpec((int) ((size - i12) / 2.0f), C16311C.BUFFER_FLAG_ENCRYPTED), i11);
        if (getChildCount() > 0) {
            int i13 = 0;
            int measuredHeight = getChildAt(0).getMeasuredHeight();
            int i14 = this.f41875f;
            if (i14 != 0) {
                i13 = 1;
                if (i14 != 1 && i14 != 2) {
                    i13 = 2;
                }
            }
            i11 = View.MeasureSpec.makeMeasureSpec((i12 * 2) + (i13 * measuredHeight), C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        super.onMeasure(i10, i11);
    }

    public void setBindingComponent(InterfaceC22696w0 interfaceC22696w0) {
        this.f41873d = interfaceC22696w0;
        m15873a();
    }

    public void setController(InterfaceC11571R0 interfaceC11571R0) {
        this.f41872c = interfaceC11571R0;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
            ViewDataBinding viewDataBindingM11676o = ViewDataBinding.m11676o(childAt);
            viewDataBindingM11676o.mo11688j0(95, interfaceC11571R0);
            viewDataBindingM11676o.m11694n();
        }
    }

    public void setGroupItem(CollectionItemView collectionItemView) {
        if (collectionItemView == null || !(collectionItemView instanceof PageModule)) {
            return;
        }
        this.f41874e = ((PageModule) collectionItemView).getContentItems();
        m15873a();
    }

    public void setGroupItemList(List<CollectionItemView> list) {
        this.f41874e = list;
        m15873a();
    }

    public SwipingGridViewExpanded(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipingGridViewExpanded(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41871b = LayoutInflater.from(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.middleMargin);
        this.f41870a = dimensionPixelSize;
        if (C15557f1.m19406j(context)) {
            return;
        }
        this.f41870a = dimensionPixelSize / 2;
    }
}
