package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00132\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/common/actionsheet/V;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/R0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "data", "buildModels", "(Lcom/apple/android/music/common/actionsheet/V;)V", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharePlatformEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<com.apple.android.music.common.actionsheet.V> {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.actionsheet.SharePlatformEpoxyController.a Companion = null;
    public static final float DEFAULT_NUM_DESTINATIONS_ON_SCREEN = 4.5f;
    private static final java.lang.String DIVIDER_ID = "divider";
    private static final java.lang.String SHARE_DESTINATIONS_CAROUSEL_ID = "share destinations carousel";
    private final android.content.Context mCtx;
    private final com.apple.android.music.common.R0 mViewCtrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.b0<com.apple.android.music.C3593g1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.SharePlatformEpoxyController f40870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f40871b;

        public b(com.apple.android.music.common.actionsheet.SharePlatformEpoxyController r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                r0.<init>()
                r0.f40870a = r1
                r0.f40871b = r2
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
                r1 = this;
                com.apple.android.music.g1 r2 = (com.apple.android.music.C3593g1) r2
                com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
                r2 = 0
                if (r3 == 0) goto La
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                goto Lb
            La:
                r3 = r2
            Lb:
                boolean r0 = r3 instanceof p338q8.Zc
                if (r0 == 0) goto L12
                r2 = r3
                q8.Zc r2 = (p338q8.Zc) r2
            L12:
                if (r2 == 0) goto L22
                com.apple.android.music.common.actionsheet.X r3 = new com.apple.android.music.common.actionsheet.X
                com.apple.android.music.common.actionsheet.SharePlatformEpoxyController r0 = r1.f40870a
                com.apple.android.music.model.CollectionItemView r1 = r1.f40871b
                r3.<init>(r0, r1, r4)
                androidx.constraintlayout.widget.ConstraintLayout r1 = r2.f71765X
                r1.setOnClickListener(r3)
            L22:
                return
        }
    }

    static {
            com.apple.android.music.common.actionsheet.SharePlatformEpoxyController$a r0 = new com.apple.android.music.common.actionsheet.SharePlatformEpoxyController$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.SharePlatformEpoxyController.Companion = r0
            return
    }

    public SharePlatformEpoxyController(android.content.Context r2, com.apple.android.music.common.R0 r3) {
            r1 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "mViewCtrl"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.mCtx = r2
            r1.mViewCtrl = r3
            return
    }

    public static final /* synthetic */ com.apple.android.music.common.R0 access$getMViewCtrl$p(com.apple.android.music.common.actionsheet.SharePlatformEpoxyController r0) {
            com.apple.android.music.common.R0 r0 = r0.mViewCtrl
            return r0
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.common.actionsheet.V r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L144
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = r1.f40897a
            int r7 = r7.size()
            r8 = r3
        L1a:
            if (r8 >= r7) goto L56
            com.apple.android.music.model.CollectionItemView r9 = r1.getItemAtIndex(r8)
            java.lang.String r10 = r9.getId()
            java.lang.String r11 = com.apple.android.music.utils.G.f51105b
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L45
            com.apple.android.music.a1 r10 = new com.apple.android.music.a1
            r10.<init>()
            java.lang.String r11 = r9.getId()
            r10.p(r11)
            java.lang.String r9 = r9.getTitle()
            r10.t()
            r10.f38290k = r9
            r0.add(r10)
            goto L54
        L45:
            int r10 = r9.getContentType()
            r11 = 17
            if (r10 != r11) goto L51
            r5.add(r9)
            goto L54
        L51:
            r6.add(r9)
        L54:
            int r8 = r8 + r4
            goto L1a
        L56:
            boolean r7 = r6.isEmpty()
            java.lang.String r8 = "share destinations carousel"
            java.lang.String r9 = "divider"
            if (r7 != 0) goto Lf6
            com.apple.android.music.V r7 = new com.apple.android.music.V
            r7.<init>()
            java.lang.CharSequence[] r10 = new java.lang.CharSequence[r2]
            r10[r3] = r9
            java.lang.String r11 = "top"
            r10[r4] = r11
            r7.q(r8, r10)
            r0.add(r7)
            c8.a r7 = new c8.a
            r7.<init>()
            r7.p(r8)
            r10 = 1083179008(0x40900000, float:4.5)
            r7.G(r10)
            android.content.Context r10 = r0.mCtx
            android.content.res.Resources r10 = r10.getResources()
            r11 = 2131165277(0x7f07005d, float:1.7944767E38)
            int r13 = r10.getDimensionPixelSize(r11)
            android.content.Context r10 = r0.mCtx
            android.content.res.Resources r10 = r10.getResources()
            r11 = 2131166635(0x7f0705ab, float:1.794752E38)
            int r14 = r10.getDimensionPixelSize(r11)
            boolean r10 = r5.isEmpty()
            if (r10 != 0) goto La3
            r16 = r3
            goto La5
        La3:
            r16 = r14
        La5:
            com.airbnb.epoxy.Carousel$b r12 = new com.airbnb.epoxy.Carousel$b
            r15 = r13
            r17 = r14
            r12.<init>(r13, r14, r15, r16, r17)
            r7.K(r12)
            com.apple.android.music.model.CollectionItemView[] r10 = new com.apple.android.music.model.CollectionItemView[r3]
            java.lang.Object[] r6 = r6.toArray(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            int r11 = r6.length
            r12 = r3
        Lbd:
            if (r12 >= r11) goto Lf0
            r13 = r6[r12]
            com.apple.android.music.model.CollectionItemView r13 = (com.apple.android.music.model.CollectionItemView) r13
            com.apple.android.music.g1 r14 = new com.apple.android.music.g1
            r14.<init>()
            java.lang.String r15 = r13.getId()
            r14.p(r15)
            android.graphics.drawable.Drawable r15 = r13.getIconDrawable()
            r14.t()
            r14.l = r15
            java.lang.String r15 = r13.getTitle()
            r14.t()
            r14.f43134x = r15
            com.apple.android.music.common.actionsheet.SharePlatformEpoxyController$b r15 = new com.apple.android.music.common.actionsheet.SharePlatformEpoxyController$b
            r15.<init>(r0, r13)
            r14.t()
            r14.f43133k = r15
            r10.add(r14)
            int r12 = r12 + r4
            goto Lbd
        Lf0:
            r7.F(r10)
            r0.add(r7)
        Lf6:
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L144
            com.apple.android.music.J1 r6 = new com.apple.android.music.J1
            r6.<init>()
            java.lang.CharSequence[] r2 = new java.lang.CharSequence[r2]
            r2[r3] = r9
            java.lang.String r3 = "bottom"
            r2[r4] = r3
            r6.q(r8, r2)
            r0.add(r6)
            java.util.Iterator r2 = r5.iterator()
        L113:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L144
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            com.apple.android.music.j1 r4 = new com.apple.android.music.j1
            r4.<init>()
            java.lang.String r5 = r3.getId()
            r4.p(r5)
            r4.t()
            r4.f43593k = r3
            com.apple.android.music.common.R0 r5 = r0.mViewCtrl
            r4.t()
            r4.l = r5
            int r3 = r1.getItemPosition(r3)
            r4.t()
            r4.f43594x = r3
            r0.add(r4)
            goto L113
        L144:
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.common.actionsheet.V r1) {
            r0 = this;
            com.apple.android.music.common.actionsheet.V r1 = (com.apple.android.music.common.actionsheet.V) r1
            r0.buildModels2(r1)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onAttachedToRecyclerView(r2)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L13
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L19
            r2 = 1
            r1.f33095b0 = r2
        L19:
            return
    }
}
