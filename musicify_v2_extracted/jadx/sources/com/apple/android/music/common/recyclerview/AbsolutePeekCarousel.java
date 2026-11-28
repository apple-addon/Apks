package com.apple.android.music.common.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p054c8.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\rR.\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;", "Lc8/f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TtmlNode.ATTR_TTS_COLOR, "", "setArtworkBGColor", "(I)V", "peekPx", "setPeek", TtmlNode.TAG_SPAN, "setCarouselSpanCount", "", "value", "A1", "Ljava/lang/String;", "getImpressionId", "()Ljava/lang/String;", "setImpressionId", "(Ljava/lang/String;)V", "impressionId", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AbsolutePeekCarousel extends f {

    /* JADX INFO: renamed from: A1, reason: collision with root package name and from kotlin metadata */
    public String impressionId;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public int f41711y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public int f41712z1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsolutePeekCarousel(Context context) {
        this(context, null, 6, 0);
        l.g(context, "context");
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public final LinearLayoutManager B0() {
        if (this.f41712z1 <= 1) {
            return super.B0();
        }
        getContext();
        return new GridLayoutManager(this.f41712z1, 0);
    }

    @Override // com.airbnb.epoxy.Carousel, androidx.recyclerview.widget.RecyclerView
    public final void X(View child) {
        int numViewsToShowOnScreen;
        int measuredHeight;
        int paddingTop;
        int measuredWidth;
        l.g(child, "child");
        if (getNumViewsToShowOnScreen() > 0.0f) {
            ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
            child.setTag(R.id.epoxy_recycler_view_child_initial_size_id, Integer.valueOf(layoutParams.width));
            int i10 = getSpacingDecorator().f37581a;
            int paddingBottom = 0;
            if (i10 > 0) {
                numViewsToShowOnScreen = (int) (getNumViewsToShowOnScreen() * i10);
            } else {
                numViewsToShowOnScreen = 0;
            }
            RecyclerView.n layoutManager = getLayoutManager();
            l.d(layoutManager);
            boolean zR = layoutManager.r();
            if (zR) {
                if (getWidth() > 0) {
                    measuredWidth = getWidth();
                } else {
                    measuredWidth = getMeasuredWidth() > 0 ? getMeasuredWidth() : getContext().getResources().getDisplayMetrics().widthPixels;
                }
                paddingTop = measuredWidth - getPaddingLeft();
                if (getClipToPadding()) {
                    paddingBottom = getPaddingRight();
                }
            } else {
                if (getHeight() > 0) {
                    measuredHeight = getHeight();
                } else {
                    measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : getContext().getResources().getDisplayMetrics().heightPixels;
                }
                paddingTop = measuredHeight - getPaddingTop();
                if (getClipToPadding()) {
                    paddingBottom = getPaddingBottom();
                }
            }
            int numViewsToShowOnScreen2 = (int) ((((paddingTop - paddingBottom) - numViewsToShowOnScreen) - this.f41711y1) / getNumViewsToShowOnScreen());
            if (zR) {
                layoutParams.width = numViewsToShowOnScreen2;
            } else {
                layoutParams.height = numViewsToShowOnScreen2;
            }
        }
    }

    public final String getImpressionId() {
        return this.impressionId;
    }

    public final void setArtworkBGColor(int color) {
        setBackgroundColor(color);
    }

    public final void setCarouselSpanCount(int span) {
        if (span != this.f41712z1) {
            this.f41712z1 = span;
            setLayoutManager(B0());
        }
    }

    public final void setImpressionId(String str) {
        this.impressionId = str;
    }

    public final void setPeek(int peekPx) {
        this.f41711y1 = peekPx;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsolutePeekCarousel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        l.g(context, "context");
    }

    public /* synthetic */ AbsolutePeekCarousel(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsolutePeekCarousel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l.g(context, "context");
        this.f41712z1 = 1;
    }
}
