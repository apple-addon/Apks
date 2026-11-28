package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00162\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/common/actionsheet/V;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "", "mSpreadItems", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/R0;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "data", "buildModels", "(Lcom/apple/android/music/common/actionsheet/V;)V", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "Z", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleShareDestinationEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<com.apple.android.music.common.actionsheet.V> {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController.a Companion = null;
    private static final java.lang.String LAST_ID = "last";
    private static final java.lang.String SPACER_ID = "spacer";
    private final android.content.Context mCtx;
    private final boolean mSpreadItems;
    private final com.apple.android.music.common.R0 mViewCtrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.b0<com.apple.android.music.C3593g1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController f40874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f40875b;

        public b(com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                r0.<init>()
                r0.f40874a = r1
                r0.f40875b = r2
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
                com.apple.android.music.common.actionsheet.Y r3 = new com.apple.android.music.common.actionsheet.Y
                com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController r0 = r1.f40874a
                com.apple.android.music.model.CollectionItemView r1 = r1.f40875b
                r3.<init>(r0, r1, r4)
                androidx.constraintlayout.widget.ConstraintLayout r1 = r2.f71765X
                r1.setOnClickListener(r3)
            L22:
                return
        }
    }

    static {
            com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController$a r0 = new com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController.Companion = r0
            return
    }

    public SimpleShareDestinationEpoxyController(android.content.Context r2, com.apple.android.music.common.R0 r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "mViewCtrl"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.mCtx = r2
            r1.mViewCtrl = r3
            r1.mSpreadItems = r4
            return
    }

    public static final /* synthetic */ com.apple.android.music.common.R0 access$getMViewCtrl$p(com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController r0) {
            com.apple.android.music.common.R0 r0 = r0.mViewCtrl
            return r0
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.common.actionsheet.V r10) {
            r9 = this;
            r0 = 1
            r1 = 0
            if (r10 == 0) goto Lbb
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = r10.f40897a
            int r4 = r4.size()
            r5 = r1
        L15:
            if (r5 >= r4) goto L51
            com.apple.android.music.model.CollectionItemView r6 = r10.getItemAtIndex(r5)
            java.lang.String r7 = r6.getId()
            java.lang.String r8 = com.apple.android.music.utils.G.f51105b
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L40
            com.apple.android.music.a1 r7 = new com.apple.android.music.a1
            r7.<init>()
            java.lang.String r8 = r6.getId()
            r7.p(r8)
            java.lang.String r6 = r6.getTitle()
            r7.t()
            r7.f38290k = r6
            r9.add(r7)
            goto L4f
        L40:
            int r7 = r6.getContentType()
            r8 = 17
            if (r7 != r8) goto L4c
            r2.add(r6)
            goto L4f
        L4c:
            r3.add(r6)
        L4f:
            int r5 = r5 + r0
            goto L15
        L51:
            java.util.Iterator r10 = r3.iterator()
        L55:
            boolean r2 = r10.hasNext()
            java.lang.String r3 = "spacer"
            if (r2 == 0) goto La6
            java.lang.Object r2 = r10.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            boolean r4 = r9.mSpreadItems
            if (r4 == 0) goto L7a
            com.apple.android.music.h1 r4 = new com.apple.android.music.h1
            r4.<init>()
            java.lang.String r5 = r2.getId()
            java.lang.CharSequence[] r6 = new java.lang.CharSequence[r0]
            r6[r1] = r3
            r4.q(r5, r6)
            r9.add(r4)
        L7a:
            com.apple.android.music.g1 r3 = new com.apple.android.music.g1
            r3.<init>()
            java.lang.String r4 = r2.getId()
            r3.p(r4)
            android.graphics.drawable.Drawable r4 = r2.getIconDrawable()
            r3.t()
            r3.l = r4
            java.lang.String r4 = r2.getTitle()
            r3.t()
            r3.f43134x = r4
            com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController$b r4 = new com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController$b
            r4.<init>(r9, r2)
            r3.t()
            r3.f43133k = r4
            r9.add(r3)
            goto L55
        La6:
            boolean r10 = r9.mSpreadItems
            if (r10 == 0) goto Lbb
            com.apple.android.music.h1 r10 = new com.apple.android.music.h1
            r10.<init>()
            java.lang.CharSequence[] r0 = new java.lang.CharSequence[r0]
            r0[r1] = r3
            java.lang.String r1 = "last"
            r10.q(r1, r0)
            r9.add(r10)
        Lbb:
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
