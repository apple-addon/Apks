package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.C16311C;
import p494Xh.C7847c;

/* JADX INFO: renamed from: com.apple.android.music.common.views.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12152p0 extends ViewGroup implements InterfaceC12132f0.a {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f43835d = 0;

    /* JADX INFO: renamed from: a */
    public final ViewDataBinding f43836a;

    /* JADX INFO: renamed from: b */
    public final View f43837b;

    /* JADX INFO: renamed from: c */
    public final C7847c<Boolean> f43838c;

    public C12152p0(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public void mo16198a() {
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        measure(iMakeMeasureSpec, iMakeMeasureSpec);
        layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        getHeight();
        getMeasuredHeight();
    }

    @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
    /* JADX INFO: renamed from: c */
    public final void mo15763c() {
        this.f43838c.mo1744c(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: d */
    public void mo15764d(Bitmap bitmap) {
        this.f43838c.mo1744c(Boolean.TRUE);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(measuredHeight, C16311C.BUFFER_FLAG_ENCRYPTED));
    }

    public void setItem(CollectionItemView collectionItemView) {
        ViewDataBinding viewDataBinding = this.f43836a;
        viewDataBinding.mo11688j0(92, collectionItemView);
        viewDataBinding.m11694n();
    }

    public C12152p0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C12152p0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C13012j.m16724i(1, "capacityHint");
        this.f43838c = new C7847c<>(new C7847c.e());
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(LayoutInflater.from(getContext()), getLayoutRes(), this, true, C8878g.f31039b);
        this.f43836a = viewDataBindingM11715d;
        View view = viewDataBindingM11715d.f31017d;
        this.f43837b = view;
        ((CustomImageView) view.findViewById(R.id.artwork)).setExtraImageLoadCallback(this);
        mo16198a();
    }
}
