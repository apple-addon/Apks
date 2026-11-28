package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\u0004*\u0001\u0012\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;", "Lcom/airbnb/epoxy/r;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lkotlin/Function0;", "", "canLoadContent", "", "showNetworkErrorPage", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/viewmodel/c;Loi/a;Loi/a;)V", "buildModels", "()V", "Landroid/content/Context;", "Lcom/apple/android/music/viewmodel/c;", "Loi/a;", "com/apple/android/music/library2/LibraryUpsellEpoxyController$a", "upsellItem", "Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryUpsellEpoxyController extends com.airbnb.epoxy.r {
    public static final int $stable = 8;
    private final p308oi.a<java.lang.Boolean> canLoadContent;
    private final android.content.Context context;
    private final com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    private final p308oi.a<kotlin.Unit> showNetworkErrorPage;
    private final com.apple.android.music.library2.LibraryUpsellEpoxyController.a upsellItem;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.model.BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryUpsellEpoxyController f44169a;

        public a(com.apple.android.music.library2.LibraryUpsellEpoxyController r1) {
                r0 = this;
                r0.f44169a = r1
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getDescription() {
                r2 = this;
                com.apple.android.music.library2.LibraryUpsellEpoxyController r2 = r2.f44169a
                android.content.Context r2 = com.apple.android.music.library2.LibraryUpsellEpoxyController.access$getContext$p(r2)
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r0 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_US
                java.lang.String r0 = r0.getStoreFrontId()
                lb.b r1 = D1.v.e()
                java.lang.String r1 = r1.k()
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L1e
                r0 = 2132018721(0x7f140621, float:1.9675757E38)
                goto L21
            L1e:
                r0 = 2132018720(0x7f140620, float:1.9675755E38)
            L21:
                java.lang.String r2 = r2.getString(r0)
                java.lang.String r0 = "getString(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getLabel() {
                r4 = this;
                Qj.y0 r0 = p202ja.a1.f60657H
                java.lang.Object r1 = r0.getValue()
                O2.e r1 = (O2.e) r1
                java.lang.String r2 = ""
                if (r1 == 0) goto L16
                O2.e$a<java.lang.String> r3 = p202ja.a1.f60672o
                java.lang.Object r1 = r1.c(r3)
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L17
            L16:
                r1 = r2
            L17:
                int r3 = r1.length()
                com.apple.android.music.library2.LibraryUpsellEpoxyController r4 = r4.f44169a
                if (r3 != 0) goto L2a
                android.content.Context r1 = com.apple.android.music.library2.LibraryUpsellEpoxyController.access$getContext$p(r4)
                r3 = 2132018190(0x7f14040e, float:1.967468E38)
                java.lang.String r1 = r1.getString(r3)
            L2a:
                boolean r3 = p202ja.a1.d()
                if (r3 == 0) goto L57
                java.lang.Object r0 = r0.getValue()
                O2.e r0 = (O2.e) r0
                if (r0 == 0) goto L44
                O2.e$a<java.lang.String> r1 = p202ja.a1.f60673p
                java.lang.Object r0 = r0.c(r1)
                java.lang.String r0 = (java.lang.String) r0
                if (r0 != 0) goto L43
                goto L44
            L43:
                r2 = r0
            L44:
                int r0 = r2.length()
                if (r0 != 0) goto L56
                android.content.Context r0 = com.apple.android.music.library2.LibraryUpsellEpoxyController.access$getContext$p(r4)
                r1 = 2132018189(0x7f14040d, float:1.9674678E38)
                java.lang.String r1 = r0.getString(r1)
                goto L57
            L56:
                r1 = r2
            L57:
                Qb.a r0 = Qb.a.f15781a
                r0.getClass()
                boolean r0 = Qb.a.k()
                if (r0 == 0) goto L71
                android.content.Context r4 = com.apple.android.music.library2.LibraryUpsellEpoxyController.access$getContext$p(r4)
                r0 = 2132019733(0x7f140a15, float:1.967781E38)
                java.lang.String r4 = r4.getString(r0)
                kotlin.jvm.internal.l.d(r4)
                return r4
            L71:
                return r1
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getTitle() {
                r1 = this;
                com.apple.android.music.library2.LibraryUpsellEpoxyController r1 = r1.f44169a
                android.content.Context r1 = com.apple.android.music.library2.LibraryUpsellEpoxyController.access$getContext$p(r1)
                r0 = 2132018722(0x7f140622, float:1.9675759E38)
                java.lang.String r1 = r1.getString(r0)
                java.lang.String r0 = "getString(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public LibraryUpsellEpoxyController(android.content.Context r2, com.apple.android.music.viewmodel.c r3, p308oi.a<java.lang.Boolean> r4, p308oi.a<kotlin.Unit> r5) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "canLoadContent"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.context = r2
            r1.notifyActivityOfChanges = r3
            r1.canLoadContent = r4
            r1.showNetworkErrorPage = r5
            com.apple.android.music.library2.LibraryUpsellEpoxyController$a r2 = new com.apple.android.music.library2.LibraryUpsellEpoxyController$a
            r2.<init>(r1)
            r1.upsellItem = r2
            return
    }

    public static /* synthetic */ int a(int r0, int r1, int r2) {
            int r0 = buildModels$lambda$1$lambda$0(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getContext$p(com.apple.android.music.library2.LibraryUpsellEpoxyController r0) {
            android.content.Context r0 = r0.context
            return r0
    }

    public static /* synthetic */ int b(int r0, int r1, int r2) {
            int r0 = buildModels$lambda$6$lambda$2(r0, r1, r2)
            return r0
    }

    private static final int buildModels$lambda$1$lambda$0(int r0, int r1, int r2) {
            return r0
    }

    private static final int buildModels$lambda$6$lambda$2(int r0, int r1, int r2) {
            return r0
    }

    private static final void buildModels$lambda$6$lambda$5(com.apple.android.music.library2.LibraryUpsellEpoxyController r1, com.apple.android.music.C3844p0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            boolean r3 = r2 instanceof p338q8.AbstractC5959j8
            if (r3 == 0) goto L9
            q8.j8 r2 = (p338q8.AbstractC5959j8) r2
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L28
            q8.V0 r2 = r2.f72717X
            com.apple.android.music.common.views.CustomTextButton r3 = r2.f71294X
            com.apple.android.music.utils.x r4 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.NOT_CIP_ELIGIBLE
            if (r4 != r0) goto L1a
            r4 = 1
            goto L1b
        L1a:
            r4 = 0
        L1b:
            r3.setEnabled(r4)
            com.apple.android.music.library2.T r3 = new com.apple.android.music.library2.T
            r3.<init>(r1)
            com.apple.android.music.common.views.CustomTextButton r1 = r2.f71294X
            r1.setOnClickListener(r3)
        L28:
            return
    }

    private static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$3(com.apple.android.music.library2.LibraryUpsellEpoxyController r3, android.view.View r4) {
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.k()
            r0 = 0
            if (r4 == 0) goto L15
            com.apple.android.music.utils.StoreListener$c r3 = new com.apple.android.music.utils.StoreListener$c
            r3.<init>(r0)
            com.apple.android.music.utils.StoreListener.c(r3)
            return
        L15:
            oi.a<java.lang.Boolean> r4 = r3.canLoadContent
            java.lang.Object r4 = r4.invoke()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L47
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r4 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            android.content.Context r1 = r3.context
            boolean r2 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r2 == 0) goto L2e
            r0 = r1
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
        L2e:
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.x0()
            if (r0 != 0) goto L38
        L36:
            java.lang.String r0 = "library"
        L38:
            java.lang.String r1 = "LibraryCTA"
            java.lang.String r2 = "subscriptionoffers"
            r4.<init>(r2, r0, r1)
            com.apple.android.music.viewmodel.c r3 = r3.notifyActivityOfChanges
            r0 = 15
            r3.notifyEvent(r0, r4)
            return
        L47:
            oi.a<kotlin.Unit> r3 = r3.showNetworkErrorPage
            if (r3 == 0) goto L4e
            r3.invoke()
        L4e:
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.library2.LibraryUpsellEpoxyController r0, com.apple.android.music.C3844p0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$6$lambda$5(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.library2.LibraryUpsellEpoxyController r0, android.view.View r1) {
            buildModels$lambda$6$lambda$5$lambda$4$lambda$3(r0, r1)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
            r3 = this;
            android.content.Context r0 = r3.context
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r0 = r0.getBoolean(r1)
            if (r0 != 0) goto L31
            com.apple.android.music.x0 r0 = new com.apple.android.music.x0
            r0.<init>()
            java.lang.String r1 = "header"
            r0.p(r1)
            android.content.Context r1 = r3.context
            r2 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r1 = r1.getString(r2)
            r0.t()
            r0.f51687y = r1
            A.c r1 = new A.c
            r1.<init>()
            r0.f37599h = r1
            r3.add(r0)
        L31:
            com.apple.android.music.p0 r0 = new com.apple.android.music.p0
            r0.<init>()
            java.lang.String r1 = "library_upsell"
            r0.p(r1)
            com.apple.android.music.library2.LibraryUpsellEpoxyController$a r1 = r3.upsellItem
            r0.t()
            r0.l = r1
            A.e r1 = new A.e
            r2 = 6
            r1.<init>(r2)
            r0.f37599h = r1
            Fd.b r1 = new Fd.b
            r2 = 6
            r1.<init>(r3, r2)
            r0.t()
            r0.f45699k = r1
            r3.add(r0)
            return
    }
}
