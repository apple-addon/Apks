package com.apple.android.music.connect.view;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.utils.f1;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ConnectPostView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public R0 f42962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewDataBinding f42964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewDataBinding f42965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewDataBinding f42966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewDataBinding f42967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewDataBinding f42968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewDataBinding f42969h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ConnectPost f42970j;

    public ConnectPostView(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            int measuredHeight = childAt.getMeasuredHeight();
            f1.k(childAt, 0, i14, childAt.getMeasuredWidth(), measuredHeight);
            i14 += measuredHeight;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChildren(i10, i11);
        int childCount = getChildCount();
        int measuredHeight = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            measuredHeight += getChildAt(i12).getMeasuredHeight();
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(measuredHeight, C.BUFFER_FLAG_ENCRYPTED));
    }

    public void setController(R0 r10) {
        this.f42962a = r10;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            DataBinderMapperImpl dataBinderMapperImpl = g.f30584a;
            ViewDataBinding viewDataBindingO = ViewDataBinding.o(childAt);
            viewDataBindingO.j0(95, r10);
            viewDataBindingO.n();
        }
    }

    public void setPosition(int i10) {
        this.f42963b = i10;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            DataBinderMapperImpl dataBinderMapperImpl = g.f30584a;
            ViewDataBinding viewDataBindingO = ViewDataBinding.o(childAt);
            viewDataBindingO.j0(336, Integer.valueOf(i10));
            viewDataBindingO.n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    public void setPostCollectionItem(CollectionItemView collectionItemView) {
        ViewDataBinding viewDataBinding;
        if (collectionItemView == null || !(collectionItemView instanceof ConnectPost)) {
            return;
        }
        this.f42970j = (ConnectPost) collectionItemView;
        removeAllViews();
        ConnectPost connectPost = this.f42970j;
        if (connectPost.message != null) {
            ViewDataBinding viewDataBinding2 = this.f42964c;
            viewDataBinding2.j0(92, connectPost);
            viewDataBinding2.j0(95, this.f42962a);
            viewDataBinding2.j0(336, Integer.valueOf(this.f42963b));
            viewDataBinding2.n();
            ((TextView) viewDataBinding2.f30564d.findViewById(R.id.msg_view)).setMovementMethod(LinkMovementMethod.getInstance());
            addView(viewDataBinding2.f30564d);
        }
        if (this.f42970j.getTarget() == null) {
            if (this.f42970j.getImageUrl() != null) {
                ConnectPost connectPost2 = this.f42970j;
                ViewDataBinding viewDataBinding3 = this.f42968g;
                viewDataBinding3.j0(92, connectPost2);
                viewDataBinding3.j0(95, this.f42962a);
                viewDataBinding3.n();
                addView(viewDataBinding3.f30564d);
                return;
            }
            return;
        }
        int type = this.f42970j.getTarget().getType();
        if (type == 1) {
            viewDataBinding = this.f42965d;
        } else if (type == 4) {
            viewDataBinding = this.f42969h;
        } else if (type == 9) {
            viewDataBinding = this.f42966e;
        } else if (type != 42) {
            viewDataBinding = this.f42967f;
        } else {
            viewDataBinding = this.f42965d;
        }
        viewDataBinding.j0(92, this.f42970j);
        viewDataBinding.j0(95, this.f42962a);
        viewDataBinding.j0(336, Integer.valueOf(this.f42963b));
        viewDataBinding.n();
        addView(viewDataBinding.f30564d);
    }

    public ConnectPostView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ConnectPostView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        g.d(layoutInflaterFrom, R.layout.connect_header, this, false, g.f30585b);
        this.f42964c = g.d(layoutInflaterFrom, R.layout.connect_content_type_h, this, false, g.f30585b);
        this.f42965d = g.d(layoutInflaterFrom, R.layout.connect_content_type_a, this, false, g.f30585b);
        this.f42966e = g.d(layoutInflaterFrom, R.layout.connect_content_type_b, this, false, g.f30585b);
        this.f42967f = g.d(layoutInflaterFrom, R.layout.connect_content_type_c_e, this, false, g.f30585b);
        this.f42968g = g.d(layoutInflaterFrom, R.layout.connect_content_type_f, this, false, g.f30585b);
        this.f42969h = g.d(layoutInflaterFrom, R.layout.connect_content_type_g, this, false, g.f30585b);
        g.d(layoutInflaterFrom, R.layout.connect_list_a, this, false, g.f30585b);
        g.d(layoutInflaterFrom, R.layout.connect_footer_a, this, false, g.f30585b);
    }
}
