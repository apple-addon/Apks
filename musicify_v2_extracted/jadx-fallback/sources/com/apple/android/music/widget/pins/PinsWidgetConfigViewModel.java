package com.apple.android.music.widget.pins;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R7\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/apple/android/music/widget/pins/PinsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "<set-?>", "previewTitle$delegate", "Lz0/t0;", "getPreviewTitle", "()Ljava/lang/String;", "setPreviewTitle", "(Ljava/lang/String;)V", "previewTitle", "", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PinsWidgetConfigViewModel extends com.apple.android.music.widget.WidgetConfigViewModel {
    public static final int $stable = 0;
    public static final com.apple.android.music.widget.pins.PinsWidgetConfigViewModel.a Companion = null;
    private static final int PREVIEW_ITEM_COUNT = 6;
    private final p506z0.InterfaceC7000t0 previewErrorReason$delegate;
    private final p506z0.InterfaceC7000t0 previewItems$delegate;
    private final p506z0.InterfaceC7000t0 previewTitle$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.pins.PinsWidgetConfigViewModel", f = "PinsWidgetConfigViewModel.kt", l = {35}, m = "loadPreview")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.pins.PinsWidgetConfigViewModel f51647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p362rc.k f51648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.pins.PinsWidgetConfigViewModel f51650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51651e;

        public b(com.apple.android.music.widget.pins.PinsWidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.pins.PinsWidgetConfigViewModel.b> r2) {
                r0 = this;
                r0.f51650d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f51649c = r2
                int r2 = r1.f51651e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f51651e = r2
                com.apple.android.music.widget.pins.PinsWidgetConfigViewModel r2 = r1.f51650d
                java.lang.Object r1 = r2.loadPreview(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.widget.pins.PinsWidgetConfigViewModel$a r0 = new com.apple.android.music.widget.pins.PinsWidgetConfigViewModel$a
            r0.<init>()
            com.apple.android.music.widget.pins.PinsWidgetConfigViewModel.Companion = r0
            return
    }

    public PinsWidgetConfigViewModel(android.app.Application r2, androidx.lifecycle.SavedStateHandle r3) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            java.lang.String r2 = ""
            z0.C0 r2 = C4.f.h(r2)
            r1.previewTitle$delegate = r2
            bi.x r2 = p042bi.x.f36258a
            z0.C0 r2 = C4.f.h(r2)
            r1.previewItems$delegate = r2
            r2 = 0
            z0.C0 r2 = C4.f.h(r2)
            r1.previewErrorReason$delegate = r2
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
    public java.lang.Object loadPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.widget.pins.PinsWidgetConfigViewModel.b
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.widget.pins.PinsWidgetConfigViewModel$b r0 = (com.apple.android.music.widget.pins.PinsWidgetConfigViewModel.b) r0
            int r1 = r0.f51651e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51651e = r1
            goto L18
        L13:
            com.apple.android.music.widget.pins.PinsWidgetConfigViewModel$b r0 = new com.apple.android.music.widget.pins.PinsWidgetConfigViewModel$b
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f51649c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51651e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            rc.k r5 = r0.f51648b
            com.apple.android.music.widget.pins.PinsWidgetConfigViewModel r0 = r0.f51647a
            p020ai.r.b(r6)
            goto L72
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r6)
            java.lang.Integer r6 = new java.lang.Integer
            r2 = 2132017651(0x7f1401f3, float:1.9673586E38)
            r6.<init>(r2)
            r5.setPreviewTitleRes(r6)
            mc.O r6 = p263mc.O.f65263a
            r6.getClass()
            Qb.a r6 = Qb.a.f15781a
            r6.getClass()
            boolean r6 = Qb.a.h()
            if (r6 != 0) goto L5f
            java.lang.Integer r6 = new java.lang.Integer
            r0 = 2132017671(0x7f140207, float:1.9673627E38)
            r6.<init>(r0)
            r5.setPreviewErrorReason(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L5f:
            rc.k r6 = p362rc.k.f74939c
            r0.f51647a = r5
            r0.f51648b = r6
            r0.f51651e = r3
            java.io.Serializable r0 = r6.l(r0)
            if (r0 != r1) goto L6e
            return r1
        L6e:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L72:
            java.util.List r6 = (java.util.List) r6
            java.util.ArrayList r5 = r5.j(r6)
            if (r5 != 0) goto L7c
            bi.x r5 = p042bi.x.f36258a
        L7c:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L90
            java.lang.Integer r5 = new java.lang.Integer
            r6 = 2132017669(0x7f140205, float:1.9673623E38)
            r5.<init>(r6)
            r0.setPreviewErrorReason(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L90:
            r6 = 0
            r0.setPreviewErrorReason(r6)
            r6 = 6
            java.util.ArrayList r5 = Ei.k0.k(r6, r5)
            r0.setPreviewItems(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
