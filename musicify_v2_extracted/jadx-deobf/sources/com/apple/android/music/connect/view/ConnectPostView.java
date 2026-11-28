package com.apple.android.music.connect.view;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.C16311C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ConnectPostView extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public InterfaceC11571R0 f44170a;

    /* JADX INFO: renamed from: b */
    public int f44171b;

    /* JADX INFO: renamed from: c */
    public final ViewDataBinding f44172c;

    /* JADX INFO: renamed from: d */
    public final ViewDataBinding f44173d;

    /* JADX INFO: renamed from: e */
    public final ViewDataBinding f44174e;

    /* JADX INFO: renamed from: f */
    public final ViewDataBinding f44175f;

    /* JADX INFO: renamed from: g */
    public final ViewDataBinding f44176g;

    /* JADX INFO: renamed from: h */
    public final ViewDataBinding f44177h;

    /* JADX INFO: renamed from: j */
    public ConnectPost f44178j;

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
            C15557f1.m19407k(childAt, 0, i14, childAt.getMeasuredWidth(), measuredHeight);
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
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(measuredHeight, C16311C.BUFFER_FLAG_ENCRYPTED));
    }

    public void setController(InterfaceC11571R0 interfaceC11571R0) {
        this.f44170a = interfaceC11571R0;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
            ViewDataBinding viewDataBindingM11676o = ViewDataBinding.m11676o(childAt);
            viewDataBindingM11676o.mo11688j0(95, interfaceC11571R0);
            viewDataBindingM11676o.m11694n();
        }
    }

    public void setPosition(int i10) {
        this.f44171b = i10;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
            ViewDataBinding viewDataBindingM11676o = ViewDataBinding.m11676o(childAt);
            viewDataBindingM11676o.mo11688j0(336, Integer.valueOf(i10));
            viewDataBindingM11676o.m11694n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    public void setPostCollectionItem(CollectionItemView collectionItemView) {
        ViewDataBinding viewDataBinding;
        if (collectionItemView == null || !(collectionItemView instanceof ConnectPost)) {
            return;
        }
        this.f44178j = (ConnectPost) collectionItemView;
        removeAllViews();
        ConnectPost connectPost = this.f44178j;
        if (connectPost.message != null) {
            ViewDataBinding viewDataBinding2 = this.f44172c;
            viewDataBinding2.mo11688j0(92, connectPost);
            viewDataBinding2.mo11688j0(95, this.f44170a);
            viewDataBinding2.mo11688j0(336, Integer.valueOf(this.f44171b));
            viewDataBinding2.m11694n();
            ((TextView) viewDataBinding2.f31017d.findViewById(R.id.msg_view)).setMovementMethod(LinkMovementMethod.getInstance());
            addView(viewDataBinding2.f31017d);
        }
        if (this.f44178j.getTarget() == null) {
            if (this.f44178j.getImageUrl() != null) {
                ConnectPost connectPost2 = this.f44178j;
                ViewDataBinding viewDataBinding3 = this.f44176g;
                viewDataBinding3.mo11688j0(92, connectPost2);
                viewDataBinding3.mo11688j0(95, this.f44170a);
                viewDataBinding3.m11694n();
                addView(viewDataBinding3.f31017d);
                return;
            }
            return;
        }
        int type = this.f44178j.getTarget().getType();
        if (type == 1) {
            viewDataBinding = this.f44173d;
        } else if (type == 4) {
            viewDataBinding = this.f44177h;
        } else if (type == 9) {
            viewDataBinding = this.f44174e;
        } else if (type != 42) {
            viewDataBinding = this.f44175f;
        } else {
            viewDataBinding = this.f44173d;
        }
        viewDataBinding.mo11688j0(92, this.f44178j);
        viewDataBinding.mo11688j0(95, this.f44170a);
        viewDataBinding.mo11688j0(336, Integer.valueOf(this.f44171b));
        viewDataBinding.m11694n();
        addView(viewDataBinding.f31017d);
    }

    public ConnectPostView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ConnectPostView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        C8878g.m11715d(layoutInflaterFrom, R.layout.connect_header, this, false, C8878g.f31039b);
        this.f44172c = C8878g.m11715d(layoutInflaterFrom, R.layout.connect_content_type_h, this, false, C8878g.f31039b);
        this.f44173d = C8878g.m11715d(layoutInflaterFrom, R.layout.connect_content_type_a, this, false, C8878g.f31039b);
        this.f44174e = C8878g.m11715d(layoutInflaterFrom, R.layout.connect_content_type_b, this, false, C8878g.f31039b);
        this.f44175f = C8878g.m11715d(layoutInflaterFrom, R.layout.connect_content_type_c_e, this, false, C8878g.f31039b);
        this.f44176g = C8878g.m11715d(layoutInflaterFrom, R.layout.connect_content_type_f, this, false, C8878g.f31039b);
        this.f44177h = C8878g.m11715d(layoutInflaterFrom, R.layout.connect_content_type_g, this, false, C8878g.f31039b);
        C8878g.m11715d(layoutInflaterFrom, R.layout.connect_list_a, this, false, C8878g.f31039b);
        C8878g.m11715d(layoutInflaterFrom, R.layout.connect_footer_a, this, false, C8878g.f31039b);
    }
}
