package com.apple.android.music.common.recyclerview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\rR.\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;", "Lc8/f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "", "setArtworkBGColor", "(I)V", "peekPx", "setPeek", "span", "setCarouselSpanCount", "", "value", "A1", "Ljava/lang/String;", "getImpressionId", "()Ljava/lang/String;", "setImpressionId", "(Ljava/lang/String;)V", "impressionId", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AbsolutePeekCarousel extends p054c8.f {

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public java.lang.String f41710A1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public int f41711y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public int f41712z1;

    public AbsolutePeekCarousel(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public AbsolutePeekCarousel(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public AbsolutePeekCarousel(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            r2 = 1
            r1.f41712z1 = r2
            return
    }

    public /* synthetic */ AbsolutePeekCarousel(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public final androidx.recyclerview.widget.LinearLayoutManager B0() {
            r2 = this;
            int r0 = r2.f41712z1
            r1 = 1
            if (r0 > r1) goto La
            androidx.recyclerview.widget.LinearLayoutManager r2 = super.B0()
            return r2
        La:
            androidx.recyclerview.widget.GridLayoutManager r0 = new androidx.recyclerview.widget.GridLayoutManager
            r2.getContext()
            int r2 = r2.f41712z1
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // com.airbnb.epoxy.Carousel, androidx.recyclerview.widget.RecyclerView
    public final void X(android.view.View r6) {
            r5 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r6, r0)
            float r0 = r5.getNumViewsToShowOnScreen()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb8
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            int r1 = r0.width
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2131362660(0x7f0a0364, float:1.8345107E38)
            r6.setTag(r2, r1)
            com.airbnb.epoxy.v r6 = r5.getSpacingDecorator()
            int r6 = r6.f37581a
            r1 = 0
            if (r6 <= 0) goto L2f
            float r6 = (float) r6
            float r2 = r5.getNumViewsToShowOnScreen()
            float r2 = r2 * r6
            int r6 = (int) r2
            goto L30
        L2f:
            r6 = r1
        L30:
            androidx.recyclerview.widget.RecyclerView$n r2 = r5.getLayoutManager()
            kotlin.jvm.internal.l.d(r2)
            boolean r2 = r2.r()
            if (r2 == 0) goto L72
            int r3 = r5.getWidth()
            if (r3 <= 0) goto L48
            int r3 = r5.getWidth()
            goto L61
        L48:
            int r3 = r5.getMeasuredWidth()
            if (r3 <= 0) goto L53
            int r3 = r5.getMeasuredWidth()
            goto L61
        L53:
            android.content.Context r3 = r5.getContext()
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.widthPixels
        L61:
            int r4 = r5.getPaddingLeft()
            int r3 = r3 - r4
            boolean r4 = r5.getClipToPadding()
            if (r4 == 0) goto L70
            int r1 = r5.getPaddingRight()
        L70:
            int r3 = r3 - r1
            goto La6
        L72:
            int r3 = r5.getHeight()
            if (r3 <= 0) goto L7d
            int r3 = r5.getHeight()
            goto L96
        L7d:
            int r3 = r5.getMeasuredHeight()
            if (r3 <= 0) goto L88
            int r3 = r5.getMeasuredHeight()
            goto L96
        L88:
            android.content.Context r3 = r5.getContext()
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.heightPixels
        L96:
            int r4 = r5.getPaddingTop()
            int r3 = r3 - r4
            boolean r4 = r5.getClipToPadding()
            if (r4 == 0) goto L70
            int r1 = r5.getPaddingBottom()
            goto L70
        La6:
            int r3 = r3 - r6
            int r6 = r5.f41711y1
            int r3 = r3 - r6
            float r6 = (float) r3
            float r5 = r5.getNumViewsToShowOnScreen()
            float r6 = r6 / r5
            int r5 = (int) r6
            if (r2 == 0) goto Lb6
            r0.width = r5
            return
        Lb6:
            r0.height = r5
        Lb8:
            return
    }

    public final java.lang.String getImpressionId() {
            r0 = this;
            java.lang.String r0 = r0.f41710A1
            return r0
    }

    public final void setArtworkBGColor(int r1) {
            r0 = this;
            r0.setBackgroundColor(r1)
            return
    }

    public final void setCarouselSpanCount(int r2) {
            r1 = this;
            int r0 = r1.f41712z1
            if (r2 == r0) goto Ld
            r1.f41712z1 = r2
            androidx.recyclerview.widget.LinearLayoutManager r2 = r1.B0()
            r1.setLayoutManager(r2)
        Ld:
            return
    }

    public final void setImpressionId(java.lang.String r1) {
            r0 = this;
            r0.f41710A1 = r1
            return
    }

    public final void setPeek(int r1) {
            r0 = this;
            r0.f41711y1 = r1
            return
    }
}
