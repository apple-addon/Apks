package com.apple.android.music.widget.recommendations;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0094@¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0011\u0010\fR/\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0010R+\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0010R7\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R/\u0010+\u001a\u0004\u0018\u00010%2\b\u0010\u0012\u001a\u0004\u0018\u00010%8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0014\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R7\u00100\u001a\b\u0012\u0004\u0012\u00020,0\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020,0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u0014\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0013\u00108\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b7\u0010\u0016¨\u0006;"}, d2 = {"Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "refreshPreviewContent", "()V", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "canonicalKind", "selectDataSource", "(Ljava/lang/String;)V", "saveSelections", "<set-?>", "dataSourceId$delegate", "Lz0/t0;", "getDataSourceId", "()Ljava/lang/String;", "setDataSourceId", "dataSourceId", "previewTitle$delegate", "getPreviewTitle", "setPreviewTitle", "previewTitle", "", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "LSa/Q;", "dataSourceOptions$delegate", "getDataSourceOptions", "setDataSourceOptions", "dataSourceOptions", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "allRecommendations", "Ljava/util/List;", "getSelectedRecommendation", "()Lcom/apple/android/music/mediaapi/models/Recommendation;", "selectedRecommendation", "getDataSourceTitle", "dataSourceTitle", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendationsWidgetConfigViewModel extends com.apple.android.music.widget.WidgetConfigViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.a Companion = null;
    private static final java.lang.String ENTITIES_SHELF_RELATIONSHIP = "contents";
    private static final int PREVIEW_ITEM_COUNT = 4;
    private java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> allRecommendations;
    private final p506z0.InterfaceC7000t0 dataSourceId$delegate;
    private final p506z0.InterfaceC7000t0 dataSourceOptions$delegate;
    private final p506z0.InterfaceC7000t0 previewErrorReason$delegate;
    private final p506z0.InterfaceC7000t0 previewItems$delegate;
    private final p506z0.InterfaceC7000t0 previewTitle$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel", f = "RecommendationsWidgetConfigViewModel.kt", l = {54, 73}, m = "loadPreview")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel f51664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel f51665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel f51667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51668e;

        public b(com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.b> r2) {
                r0 = this;
                r0.f51667d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51666c = r2
                int r2 = r1.f51668e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51668e = r2
                com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r2 = r1.f51667d
                java.lang.Object r1 = r2.loadPreview(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel", f = "RecommendationsWidgetConfigViewModel.kt", l = {90, 91}, m = "saveSelections")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel f51669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel f51671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51672d;

        public c(com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.c> r2) {
                r0 = this;
                r0.f51671c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51670b = r2
                int r2 = r1.f51672d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51672d = r2
                com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r2 = r1.f51671c
                java.lang.Object r1 = r2.saveSelections(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$a r0 = new com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$a
            r0.<init>()
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.Companion = r0
            return
    }

    public RecommendationsWidgetConfigViewModel(android.app.Application r2, androidx.lifecycle.SavedStateHandle r3) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            r2 = 0
            z0.C0 r3 = C4.f.h(r2)
            r1.dataSourceId$delegate = r3
            java.lang.String r3 = ""
            z0.C0 r3 = C4.f.h(r3)
            r1.previewTitle$delegate = r3
            bi.x r3 = p042bi.x.f36258a
            z0.C0 r0 = C4.f.h(r3)
            r1.previewItems$delegate = r0
            z0.C0 r2 = C4.f.h(r2)
            r1.previewErrorReason$delegate = r2
            z0.C0 r2 = C4.f.h(r3)
            r1.dataSourceOptions$delegate = r2
            r1.allRecommendations = r3
            return
    }

    private final com.apple.android.music.mediaapi.models.Recommendation getSelectedRecommendation() {
            r4 = this;
            java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r0 = r4.allRecommendations
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.apple.android.music.mediaapi.models.Recommendation r3 = (com.apple.android.music.mediaapi.models.Recommendation) r3
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L20
            java.lang.String r2 = r3.getCanonicalKind()
        L20:
            java.lang.String r3 = r4.getDataSourceId()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L8
            r2 = r1
        L2b:
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2
            return r2
    }

    private final void refreshPreviewContent() {
            r3 = this;
            com.apple.android.music.mediaapi.models.Recommendation r0 = r3.getSelectedRecommendation()
            if (r0 != 0) goto L7
            return
        L7:
            r1 = 0
            r3.setPreviewErrorReason(r1)
            java.lang.String r2 = r0.getTitle()
            if (r2 != 0) goto L13
            java.lang.String r2 = ""
        L13:
            r3.setPreviewTitle(r2)
            vc.q r2 = p439vc.q.f77654c
            r2.getClass()
            java.util.ArrayList r0 = p439vc.q.j(r0)
            if (r0 == 0) goto L26
            r1 = 4
            java.util.ArrayList r1 = Ei.k0.k(r1, r0)
        L26:
            if (r1 != 0) goto L2a
            bi.x r1 = p042bi.x.f36258a
        L2a:
            r3.setPreviewItems(r1)
            return
    }

    private final void setDataSourceId(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.dataSourceId$delegate
            r0.setValue(r1)
            return
    }

    private final void setDataSourceOptions(java.util.List<Sa.Q> r1) {
            r0 = this;
            z0.t0 r0 = r0.dataSourceOptions$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewErrorReason(java.lang.Integer r1) {
            r0 = this;
            z0.t0 r0 = r0.previewErrorReason$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewItems(java.util.List<p383sc.k> r1) {
            r0 = this;
            z0.t0 r0 = r0.previewItems$delegate
            r0.setValue(r1)
            return
    }

    private final void setPreviewTitle(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.previewTitle$delegate
            r0.setValue(r1)
            return
    }

    public final java.lang.String getDataSourceId() {
            r0 = this;
            z0.t0 r0 = r0.dataSourceId$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.util.List<Sa.Q> getDataSourceOptions() {
            r0 = this;
            z0.t0 r0 = r0.dataSourceOptions$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final java.lang.String getDataSourceTitle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Recommendation r0 = r0.getSelectedRecommendation()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getTitle()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final java.lang.Integer getPreviewErrorReason() {
            r0 = this;
            z0.t0 r0 = r0.previewErrorReason$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            return r0
    }

    public final java.util.List<p383sc.k> getPreviewItems() {
            r0 = this;
            z0.t0 r0 = r0.previewItems$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final java.lang.String getPreviewTitle() {
            r0 = this;
            z0.t0 r0 = r0.previewTitle$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public java.lang.Object loadPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r10 = this;
            boolean r0 = r11 instanceof com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.b
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$b r0 = (com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.b) r0
            int r1 = r0.f51668e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51668e = r1
            goto L18
        L13:
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$b r0 = new com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$b
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f51666c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51668e
            r3 = 0
            r4 = 2132017654(0x7f1401f6, float:1.9673593E38)
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3b
            if (r2 != r5) goto L33
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r10 = r0.f51665b
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r0 = r0.f51664a
            p020ai.r.b(r11)
            goto L170
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r10 = r0.f51665b
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r2 = r0.f51664a
            p020ai.r.b(r11)
            goto L82
        L43:
            p020ai.r.b(r11)
            mc.O r11 = p263mc.O.f65263a
            r11.getClass()
            Qb.a r11 = Qb.a.f15781a
            r11.getClass()
            boolean r11 = Qb.a.h()
            if (r11 != 0) goto L6c
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r4)
            r10.setPreviewTitleRes(r11)
            java.lang.Integer r11 = new java.lang.Integer
            r0 = 2132017671(0x7f140207, float:1.9673627E38)
            r11.<init>(r0)
            r10.setPreviewErrorReason(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L6c:
            vc.q r11 = p439vc.q.f77654c
            r11.getClass()
            java.util.ArrayList r2 = p439vc.q.f77659h
            r0.f51664a = r10
            r0.f51665b = r10
            r0.f51668e = r6
            java.lang.Object r11 = r11.l(r2, r0)
            if (r11 != r1) goto L81
            goto L16d
        L81:
            r2 = r10
        L82:
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto Lbe
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r11 = r11.iterator()
        L91:
            boolean r7 = r11.hasNext()
            if (r7 == 0) goto Lc0
            java.lang.Object r7 = r11.next()
            r8 = r7
            com.apple.android.music.mediaapi.models.Recommendation r8 = (com.apple.android.music.mediaapi.models.Recommendation) r8
            java.util.Map r8 = r8.getRelationships()
            if (r8 == 0) goto Lb3
            java.lang.String r9 = "contents"
            java.lang.Object r8 = r8.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto Lb3
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            goto Lb4
        Lb3:
            r8 = r3
        Lb4:
            if (r8 == 0) goto L91
            int r8 = r8.length
            if (r8 != 0) goto Lba
            goto L91
        Lba:
            r6.add(r7)
            goto L91
        Lbe:
            bi.x r6 = p042bi.x.f36258a
        Lc0:
            r10.allRecommendations = r6
            java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r10 = r2.allRecommendations
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto Lf1
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r4)
            r2.setPreviewTitleRes(r10)
            gc.d r10 = p144gc.d.d()
            android.app.Application r11 = r2.getApplication()
            r10.getClass()
            boolean r10 = p144gc.d.f(r11)
            if (r10 != 0) goto Leb
            java.lang.Integer r3 = new java.lang.Integer
            r10 = 2132017672(0x7f140208, float:1.967363E38)
            r3.<init>(r10)
        Leb:
            r2.setPreviewErrorReason(r3)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lf1:
            java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r10 = r2.allRecommendations
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r10 = r10.iterator()
        Lfe:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L12b
            java.lang.Object r4 = r10.next()
            com.apple.android.music.mediaapi.models.Recommendation r4 = (com.apple.android.music.mediaapi.models.Recommendation) r4
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r4.getAttributes()
            if (r6 == 0) goto L124
            java.lang.String r6 = r6.getCanonicalKind()
            if (r6 != 0) goto L117
            goto L124
        L117:
            Sa.Q r7 = new Sa.Q
            java.lang.String r4 = r4.getTitle()
            if (r4 != 0) goto L120
            r4 = r6
        L120:
            r7.<init>(r6, r4, r3)
            goto L125
        L124:
            r7 = r3
        L125:
            if (r7 == 0) goto Lfe
            r11.add(r7)
            goto Lfe
        L12b:
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r11 = r11.iterator()
        L139:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L152
            java.lang.Object r6 = r11.next()
            r7 = r6
            Sa.Q r7 = (Sa.Q) r7
            java.io.Serializable r7 = r7.f19232a
            boolean r7 = r10.add(r7)
            if (r7 == 0) goto L139
            r4.add(r6)
            goto L139
        L152:
            r2.setDataSourceOptions(r4)
            java.lang.String r10 = r2.getDataSourceId()
            if (r10 != 0) goto L1da
            vc.q r10 = p439vc.q.f77654c
            int r11 = r2.getAppWidgetId()
            r0.f51664a = r2
            r0.f51665b = r2
            r0.f51668e = r5
            java.lang.Object r11 = r10.b(r11, r0)
            if (r11 != r1) goto L16e
        L16d:
            return r1
        L16e:
            r10 = r2
            r0 = r10
        L170:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L1d6
            com.apple.android.music.mediaapi.repository.RecommendationType r11 = com.apple.android.music.mediaapi.repository.RecommendationType.TOP_PICKS
            java.lang.String r11 = r11.getModuleName()
            java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r1 = r0.allRecommendations
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L18c
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L18c
            goto L1af
        L18c:
            java.util.Iterator r1 = r1.iterator()
        L190:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1af
            java.lang.Object r2 = r1.next()
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L1a7
            java.lang.String r2 = r2.getCanonicalKind()
            goto L1a8
        L1a7:
            r2 = r3
        L1a8:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r11)
            if (r2 == 0) goto L190
            goto L1b0
        L1af:
            r11 = r3
        L1b0:
            if (r11 != 0) goto L1d6
            java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r11 = r0.allRecommendations
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L1ba:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L1d5
            java.lang.Object r1 = r11.next()
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L1d1
            java.lang.String r1 = r1.getCanonicalKind()
            goto L1d2
        L1d1:
            r1 = r3
        L1d2:
            if (r1 == 0) goto L1ba
            r3 = r1
        L1d5:
            r11 = r3
        L1d6:
            r10.setDataSourceId(r11)
            r2 = r0
        L1da:
            r2.refreshPreviewContent()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public java.lang.Object saveSelections(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.c
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$c r0 = (com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.c) r0
            int r1 = r0.f51672d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51672d = r1
            goto L18
        L13:
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$c r0 = new com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$c
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f51670b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51672d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)
            goto L60
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r6 = r0.f51669a
            p020ai.r.b(r7)
            goto L46
        L38:
            p020ai.r.b(r7)
            r0.f51669a = r6
            r0.f51672d = r4
            java.lang.Object r7 = super.saveSelections(r0)
            if (r7 != r1) goto L46
            goto L5f
        L46:
            vc.q r7 = p439vc.q.f77654c
            int r2 = r6.getAppWidgetId()
            java.lang.String r4 = r6.getDataSourceId()
            com.apple.android.music.mediaapi.models.Recommendation r6 = r6.getSelectedRecommendation()
            r5 = 0
            r0.f51669a = r5
            r0.f51672d = r3
            java.lang.Object r6 = r7.i(r2, r4, r6, r0)
            if (r6 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final void selectDataSource(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "canonicalKind"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r1.getDataSourceId()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L10
            return
        L10:
            r1.setDataSourceId(r2)
            r1.refreshPreviewContent()
            return
    }
}
