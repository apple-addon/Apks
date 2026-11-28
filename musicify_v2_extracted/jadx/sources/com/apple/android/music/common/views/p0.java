package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class p0 extends ViewGroup implements InterfaceC3539f0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f42629d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewDataBinding f42630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f42631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Xh.c<Boolean> f42632c;

    public p0(Context context) {
        this(context, null, 0);
    }

    public void a() {
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        measure(iMakeMeasureSpec, iMakeMeasureSpec);
        layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        getHeight();
        getMeasuredHeight();
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void c() {
        this.f42632c.c(Boolean.FALSE);
    }

    public void d(Bitmap bitmap) {
        this.f42632c.c(Boolean.TRUE);
    }

    public String getBitmapName() {
        return "sticker.png";
    }

    public int getLayoutRes() {
        return R.layout.instagram_sticker;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            getChildAt(i14).layout(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChildren(i10, i11);
        int childCount = getChildCount();
        int measuredHeight = 0;
        int measuredWidth = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            measuredHeight += childAt.getMeasuredHeight();
            measuredWidth += childAt.getMeasuredWidth();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(measuredHeight, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED));
    }

    public void setItem(CollectionItemView collectionItemView) {
        ViewDataBinding viewDataBinding = this.f42630a;
        viewDataBinding.j0(92, collectionItemView);
        viewDataBinding.n();
    }

    public p0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public p0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        com.apple.android.music.library3.librarypin.j.i(1, "capacityHint");
        this.f42632c = new Xh.c<>(new Xh.c.e());
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(LayoutInflater.from(getContext()), getLayoutRes(), this, true, androidx.databinding.g.f30585b);
        this.f42630a = viewDataBindingD;
        View view = viewDataBindingD.f30564d;
        this.f42631b = view;
        ((CustomImageView) view.findViewById(R.id.artwork)).setExtraImageLoadCallback(this);
        a();
    }
}
