package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.apple.android.music.R;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/common/views/m0;", "Lcom/apple/android/music/common/views/p0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getLayoutRes", "()I", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C12146m0 extends C12152p0 {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12146m0(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    @Override // com.apple.android.music.common.views.C12152p0
    /* JADX INFO: renamed from: a */
    public final void mo16198a() {
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        measure(View.MeasureSpec.makeMeasureSpec(getContext().getResources().getDimensionPixelSize(R.dimen.share_lyrics_sticker_width), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        getHeight();
        getMeasuredHeight();
        getWidth();
        getMeasuredWidth();
    }

    @Override // com.apple.android.music.common.views.C12152p0
    public int getLayoutRes() {
        return R.layout.instagram_lyrics_sticker;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12146m0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    public /* synthetic */ C12146m0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12146m0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
    }
}
