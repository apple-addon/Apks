package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0007\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00015B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0013J!\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0014¢\u0006\u0004\b#\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r01008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/model/Playlist;", "Lr9/c;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "viewModel", "Landroidx/lifecycle/C;", "owner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/C;)V", "collabResponse", "", "getSubtext", "(Lr9/c;)Ljava/lang/String;", "playlistCollectionItemView", "", "showShareLink", "(Lcom/apple/android/music/model/Playlist;)Z", "", "collaborationInviteExpiry", "", "getDaysUntilExpiration", "(Ljava/lang/Long;)I", "Landroid/text/SpannableString;", "getExpiryString", "(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;", "getExpiryStringWithResetLink", "playlist", "isInviteExpired", "", "buildModels", "(Lcom/apple/android/music/model/Playlist;Lr9/c;)V", "position", "putBackSwipedItem", "(I)V", "modelId", "(J)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "getViewModel", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "Landroidx/lifecycle/C;", "getOwner", "()Landroidx/lifecycle/C;", "Landroidx/lifecycle/MutableLiveData;", "", "headerLiveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManageCollabEpoxyController extends com.airbnb.epoxy.Typed2EpoxyController<com.apple.android.music.model.Playlist, p359r9.c> {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "ManageCollabEpoxyController";
    private final android.content.Context context;
    private final androidx.lifecycle.MutableLiveData<java.lang.String[]> headerLiveImageUrls;
    private final androidx.lifecycle.C owner;
    private final com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.text.style.ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController f38788a;

        public b(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1) {
                r0 = this;
                r0.f38788a = r1
                r0.<init>()
                return
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "widget"
                kotlin.jvm.internal.l.g(r2, r0)
                android.view.ViewParent r2 = r2.getParent()
                java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
                kotlin.jvm.internal.l.e(r2, r0)
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                r0 = 2131363568(0x7f0a06f0, float:1.8346948E38)
                android.view.View r2 = r2.findViewById(r0)
                android.widget.ProgressBar r2 = (android.widget.ProgressBar) r2
                r0 = 0
                r2.setVisibility(r0)
                com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1 = r1.f38788a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.getViewModel()
                r1.resetCollabLinkAndShowShareLink()
                r1 = 8
                r2.setVisibility(r1)
                return
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(android.text.TextPaint r2) {
                r1 = this;
                java.lang.String r0 = "ds"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r2.setUnderlineText(r0)
                com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1 = r1.f38788a
                android.content.Context r1 = r1.getContext()
                r0 = 2131099915(0x7f06010b, float:1.7812197E38)
                int r1 = r1.getColor(r0)
                r2.setColor(r1)
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController$a r0 = new com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.Companion = r0
            return
    }

    public ManageCollabEpoxyController(android.content.Context r2, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r3, androidx.lifecycle.C r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.context = r2
            r1.viewModel = r3
            r1.owner = r4
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.headerLiveImageUrls = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.n1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$9$lambda$8(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, android.view.View r1) {
            buildModels$lambda$9$lambda$8$lambda$7(r0, r1)
            return
    }

    private static final void buildModels$lambda$20$lambda$19$lambda$18$lambda$17(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.InterfaceC4085u0 r2, com.apple.android.music.C4189v0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            androidx.databinding.ViewDataBinding r3 = r4.f37500a
            boolean r4 = r3 instanceof p338q8.M8
            if (r4 == 0) goto L9
            q8.M8 r3 = (p338q8.M8) r3
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L20
            com.apple.android.music.collection.mediaapi.fragment.L r4 = new com.apple.android.music.collection.mediaapi.fragment.L
            r4.<init>(r0, r1, r2)
            android.widget.ImageButton r5 = r3.f70535X
            r5.setOnClickListener(r4)
            com.apple.android.music.collection.mediaapi.fragment.M r4 = new com.apple.android.music.collection.mediaapi.fragment.M
            r4.<init>(r0, r1, r2)
            android.widget.ImageButton r0 = r3.f70536Y
            r0.setOnClickListener(r4)
        L20:
            return
    }

    private static final void buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.InterfaceC4085u0 r3, android.view.View r4) {
            gc.d r3 = p144gc.d.d()
            android.content.Context r4 = r1.context
            r3.getClass()
            boolean r3 = p144gc.d.f(r4)
            if (r3 != 0) goto L17
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            r2 = 11
            r1.postCollabEvent(r2)
            return
        L17:
            java.lang.String r2 = r2.getId()
            if (r2 == 0) goto L33
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r3 = r1.viewModel
            java.util.List r3 = r3.getActOnRequestList()
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.<init>(r2, r0)
            r3.add(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            r3 = 1
            r1.actOnCollabRequest(r2, r3)
        L33:
            return
    }

    private static final void buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.InterfaceC4085u0 r3, android.view.View r4) {
            gc.d r3 = p144gc.d.d()
            android.content.Context r4 = r1.context
            r3.getClass()
            boolean r3 = p144gc.d.f(r4)
            if (r3 != 0) goto L17
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            r2 = 11
            r1.postCollabEvent(r2)
            return
        L17:
            java.lang.String r2 = r2.getId()
            if (r2 == 0) goto L33
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r3 = r1.viewModel
            java.util.List r3 = r3.getActOnRequestList()
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.<init>(r2, r0)
            r3.add(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            r3 = 0
            r1.actOnCollabRequest(r2, r3)
        L33:
            return
    }

    private static final void buildModels$lambda$25$lambda$24$lambda$23(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C4189v0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            android.view.View r2 = r2.f30564d
            com.apple.android.music.collection.mediaapi.fragment.N r3 = new com.apple.android.music.collection.mediaapi.fragment.N
            r3.<init>(r0, r1)
            r2.setOnClickListener(r3)
            return
    }

    private static final void buildModels$lambda$25$lambda$24$lambda$23$lambda$22(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            com.apple.android.music.mediaapi.models.SocialProfile r1 = (com.apple.android.music.mediaapi.models.SocialProfile) r1
            r0.onCollaboratorSelected(r1)
            return
    }

    private static final void buildModels$lambda$35$lambda$32(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.C3614k1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            r1 = 0
            if (r2 == 0) goto L6
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            goto L7
        L6:
            r2 = r1
        L7:
            boolean r3 = r2 instanceof p338q8.Pd
            if (r3 == 0) goto Le
            r1 = r2
            q8.Pd r1 = (p338q8.Pd) r1
        Le:
            if (r1 == 0) goto L1a
            com.apple.android.music.collection.mediaapi.fragment.S r2 = new com.apple.android.music.collection.mediaapi.fragment.S
            r2.<init>(r0)
            androidx.appcompat.widget.SwitchCompat r0 = r1.f70846Z
            r0.setOnCheckedChangeListener(r2)
        L1a:
            return
    }

    private static final void buildModels$lambda$35$lambda$32$lambda$31$lambda$30(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "buttonView"
            kotlin.jvm.internal.l.g(r3, r0)
            gc.d r0 = p144gc.d.d()
            android.content.Context r1 = r2.context
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            if (r0 != 0) goto L21
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r2.viewModel
            r0 = 11
            r2.postCollabEvent(r0)
            r2 = r4 ^ 1
            r3.setChecked(r2)
            return
        L21:
            r0 = 0
            r3.setEnabled(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r2.viewModel
            r4 = r4 ^ 1
            Nj.r0 r2 = r2.changeInvitationType(r4)
            Ba.a0 r4 = new Ba.a0
            r0 = 3
            r4.<init>(r3, r0)
            r2.G(r4)
            return
    }

    private static final kotlin.Unit buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29(android.widget.CompoundButton r2, java.lang.Throwable r3) {
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r3.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.K r0 = new com.apple.android.music.collection.mediaapi.fragment.K
            r1 = 0
            r0.<init>(r2, r1)
            r3.post(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final void buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(android.widget.CompoundButton r1) {
            r0 = 1
            r1.setEnabled(r0)
            return
    }

    private static final void buildModels$lambda$35$lambda$34(com.apple.android.music.C3614k1 r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = 0
            if (r2 == 0) goto L6
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            goto L7
        L6:
            r2 = r1
        L7:
            boolean r0 = r2 instanceof p338q8.Pd
            if (r0 == 0) goto Le
            r1 = r2
            q8.Pd r1 = (p338q8.Pd) r1
        Le:
            if (r1 == 0) goto L16
            androidx.appcompat.widget.SwitchCompat r1 = r1.f70846Z
            r2 = 1
            r1.setEnabled(r2)
        L16:
            return
    }

    private static final void buildModels$lambda$5$lambda$4(com.apple.android.music.model.Playlist r0, com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1, com.apple.android.music.A0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            boolean r3 = r2 instanceof p338q8.M9
            if (r3 == 0) goto L9
            q8.M9 r2 = (p338q8.M9) r2
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L3d
            com.apple.android.music.common.views.CustomTextView r3 = r2.f70553a0
            android.text.method.MovementMethod r4 = android.text.method.LinkMovementMethod.getInstance()
            r3.setMovementMethod(r4)
            com.apple.android.music.collection.mediaapi.fragment.O r3 = new com.apple.android.music.collection.mediaapi.fragment.O
            r4 = 0
            r3.<init>(r1, r4)
            com.apple.android.music.common.views.CustomTextButton r4 = r2.f70551Y
            r4.setOnClickListener(r3)
            com.apple.android.music.collection.mediaapi.fragment.P r3 = new com.apple.android.music.collection.mediaapi.fragment.P
            r4 = 0
            r3.<init>(r1, r4)
            com.apple.android.music.common.views.CustomTextButton r4 = r2.f70552Z
            r4.setOnClickListener(r3)
            androidx.lifecycle.C r3 = r1.owner
            r2.g0(r3)
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r2 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r1.headerLiveImageUrls
            r3 = 1
            r2.<init>(r0, r1, r3)
            com.apple.android.music.common.N r1 = com.apple.android.music.common.N.INSTANCE
            r1.w(r2)
        L3d:
            r0.getCollaborationInviteUrl()
            return
    }

    private static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$1(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, android.view.View r1) {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            r0.showQRCode()
            return
    }

    private static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, android.view.View r1) {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            r0.showShareLink()
            return
    }

    private static final void buildModels$lambda$9$lambda$8(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.n1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            android.view.View r1 = r1.f30564d
            com.apple.android.music.collection.mediaapi.fragment.Q r2 = new com.apple.android.music.collection.mediaapi.fragment.Q
            r3 = 0
            r2.<init>(r0, r3)
            r1.setOnClickListener(r2)
            return
    }

    private static final void buildModels$lambda$9$lambda$8$lambda$7(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1, android.view.View r2) {
            gc.d r2 = p144gc.d.d()
            android.content.Context r0 = r1.context
            r2.getClass()
            boolean r2 = p144gc.d.f(r0)
            if (r2 != 0) goto L17
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            r2 = 11
            r1.postCollabEvent(r2)
            return
        L17:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r1.viewModel
            boolean r2 = r2.isHost()
            if (r2 == 0) goto L26
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            r2 = 6
            r1.postCollabEvent(r2)
            return
        L26:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            r2 = 4
            r1.postCollabEvent(r2)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.model.Playlist r0, com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1, com.apple.android.music.A0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$5$lambda$4(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.InterfaceC4085u0 r2, android.view.View r3) {
            buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, android.view.View r1) {
            buildModels$lambda$5$lambda$4$lambda$3$lambda$2(r0, r1)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C4189v0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$25$lambda$24$lambda$23(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void g(android.widget.CompoundButton r0) {
            buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(r0)
            return
    }

    private final int getDaysUntilExpiration(java.lang.Long r5) {
            r4 = this;
            r4 = 0
            if (r5 == 0) goto L17
            long r0 = r5.longValue()
            r5 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r5
            long r0 = r0 * r2
            long r2 = java.lang.System.currentTimeMillis()
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L17
            int r4 = com.apple.android.music.utils.O0.a(r0)
        L17:
            return r4
    }

    private final android.text.SpannableString getExpiryString(com.apple.android.music.model.Playlist r4) {
            r3 = this;
            boolean r0 = r3.isInviteExpired(r4)
            if (r0 == 0) goto L19
            android.text.SpannableString r4 = new android.text.SpannableString
            android.content.Context r3 = r3.context
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2132017969(0x7f140331, float:1.9674231E38)
            java.lang.String r3 = r3.getString(r0)
            r4.<init>(r3)
            return r4
        L19:
            long r0 = r4.getCollaborationInviteExpiry()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            int r4 = r3.getDaysUntilExpiration(r4)
            android.text.SpannableString r0 = new android.text.SpannableString
            android.content.Context r3 = r3.context
            android.content.res.Resources r3 = r3.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131886092(0x7f12000c, float:1.9406753E38)
            java.lang.String r3 = r3.getQuantityString(r2, r4, r1)
            r0.<init>(r3)
            return r0
    }

    private final android.text.SpannableString getExpiryStringWithResetLink(com.apple.android.music.model.Playlist r6) {
            r5 = this;
            android.text.SpannableString r0 = r5.getExpiryString(r6)
            android.content.Context r1 = r5.context
            r2 = 2132019384(0x7f1408b8, float:1.9677101E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            boolean r6 = r5.isInviteExpired(r6)
            if (r6 == 0) goto L26
            android.content.Context r6 = r5.context
            r4 = 2132019385(0x7f1408b9, float:1.9677103E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r6 = r6.getString(r4, r1)
            goto L33
        L26:
            android.content.Context r6 = r5.context
            r4 = 2132019386(0x7f1408ba, float:1.9677105E38)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r6 = r6.getString(r4, r1)
        L33:
            kotlin.jvm.internal.l.d(r6)
            android.text.SpannableString r1 = new android.text.SpannableString
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r0 = " "
            r4.append(r0)
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            r1.<init>(r6)
            android.content.Context r6 = r5.context
            java.lang.String r6 = r6.getString(r2)
            kotlin.jvm.internal.l.f(r6, r3)
            r0 = 6
            r3 = 0
            int r6 = Gj.A.O(r1, r6, r3, r3, r0)
            android.content.Context r0 = r5.context
            java.lang.String r0 = r0.getString(r2)
            int r0 = r0.length()
            int r0 = r0 + r6
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController$b r2 = new com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController$b
            r2.<init>(r5)
            r5 = 33
            r1.setSpan(r2, r6, r0, r5)
            return r1
    }

    private final java.lang.String getSubtext(p359r9.c r5) {
            r4 = this;
            if (r5 != 0) goto L4
            goto La5
        L4:
            java.util.ArrayList r0 = r5.f74876a
            r1 = 0
            if (r0 == 0) goto Le
            int r0 = r0.size()
            goto Lf
        Le:
            r0 = r1
        Lf:
            java.util.ArrayList r5 = r5.f74877b
            if (r5 == 0) goto L17
            int r1 = r5.size()
        L17:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r5 = r4.viewModel
            com.apple.android.music.model.Playlist r5 = r5.getPlaylistCollectionItemView()
            int r5 = r5.containerCollaboratorStatus()
            B6.a r2 = B6.a.PendingApproval
            int r2 = r2.a()
            if (r5 != r2) goto L3f
            android.content.Context r4 = r4.context
            android.content.res.Resources r4 = r4.getResources()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r1 = 2131886132(0x7f120034, float:1.9406834E38)
            java.lang.String r4 = r4.getQuantityString(r1, r0, r5)
            return r4
        L3f:
            B6.a r2 = B6.a.ActiveCollaborator
            int r2 = r2.a()
            r3 = 2132019980(0x7f140b0c, float:1.967831E38)
            if (r5 != r2) goto L5d
            android.content.Context r4 = r4.context
            android.content.res.Resources r4 = r4.getResources()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r4 = r4.getString(r3, r5)
            return r4
        L5d:
            B6.a r2 = B6.a.Host
            int r2 = r2.a()
            if (r5 != r2) goto La5
            if (r0 == 0) goto La5
            r5 = 1
            if (r0 == r5) goto L91
            if (r1 <= 0) goto L82
            android.content.Context r4 = r4.context
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r0}
            r0 = 2132019982(0x7f140b0e, float:1.9678314E38)
            java.lang.String r4 = r4.getString(r0, r5)
            return r4
        L82:
            android.content.Context r4 = r4.context
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r4 = r4.getString(r3, r5)
            return r4
        L91:
            if (r1 <= 0) goto La5
            android.content.Context r4 = r4.context
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r0 = 2132019981(0x7f140b0d, float:1.9678312E38)
            java.lang.String r4 = r4.getString(r0, r5)
            return r4
        La5:
            r4 = 0
            return r4
    }

    public static /* synthetic */ void h(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, android.widget.CompoundButton r1, boolean r2) {
            buildModels$lambda$35$lambda$32$lambda$31$lambda$30(r0, r1, r2)
            return
    }

    public static /* synthetic */ void i(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.InterfaceC4085u0 r2, android.view.View r3) {
            buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(r0, r1, r2, r3)
            return
    }

    private final boolean isInviteExpired(com.apple.android.music.model.Playlist r3) {
            r2 = this;
            long r0 = r3.getCollaborationInviteExpiry()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            int r2 = r2.getDaysUntilExpiration(r3)
            if (r2 > 0) goto L10
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
    }

    public static /* synthetic */ kotlin.Unit j(android.widget.CompoundButton r0, java.lang.Throwable r1) {
            kotlin.Unit r0 = buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29(r0, r1)
            return r0
    }

    public static /* synthetic */ void k(com.apple.android.music.C3614k1 r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            buildModels$lambda$35$lambda$34(r0, r1)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, android.view.View r1) {
            buildModels$lambda$5$lambda$4$lambda$3$lambda$1(r0, r1)
            return
    }

    public static /* synthetic */ void m(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.C3614k1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$35$lambda$32(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void n(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C4189v0 r2, com.apple.android.music.C4189v0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildModels$lambda$20$lambda$19$lambda$18$lambda$17(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void o(com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            buildModels$lambda$25$lambda$24$lambda$23$lambda$22(r0, r1, r2)
            return
    }

    private final boolean showShareLink(com.apple.android.music.model.Playlist r1) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            boolean r0 = r0.isHost()
            if (r0 != 0) goto L17
            int r0 = r1.getCollaborationInviteType()
            q9.m r1 = p339q9.m.AnyoneWithLink
            int r1 = r1.a()
            if (r0 != r1) goto L15
            goto L17
        L15:
            r0 = 0
            return r0
        L17:
            r0 = 1
            return r0
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.model.Playlist r13, p359r9.c r14) {
            r12 = this;
            java.lang.String r0 = "playlistCollectionItemView"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.A0 r0 = new com.apple.android.music.A0
            r0.<init>()
            java.lang.String r1 = "artwork"
            r0.p(r1)
            r1 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.t()
            r0.f37846y = r1
            java.lang.String r1 = r13.getCloudId()
            r0.t()
            r0.f37840H = r1
            java.lang.String r1 = r13.getTitle()
            r0.t()
            r0.f37845x = r1
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r12.headerLiveImageUrls
            r0.t()
            r0.l = r1
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r12.viewModel
            boolean r1 = r1.isHost()
            r2 = 0
            if (r1 == 0) goto L45
            android.text.SpannableString r1 = r12.getExpiryStringWithResetLink(r13)
            r0.t()
            r0.f37841L = r1
            goto L5a
        L45:
            boolean r1 = r12.showShareLink(r13)
            if (r1 == 0) goto L55
            android.text.SpannableString r1 = r12.getExpiryString(r13)
            r0.t()
            r0.f37841L = r1
            goto L5a
        L55:
            r0.t()
            r0.f37841L = r2
        L5a:
            java.lang.String r1 = r13.getCollaborationInviteUrl()
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L71
            int r1 = r1.length()
            if (r1 != 0) goto L69
            goto L71
        L69:
            boolean r1 = r12.isInviteExpired(r13)
            if (r1 != 0) goto L71
            r1 = r3
            goto L72
        L71:
            r1 = r4
        L72:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.t()
            r0.f37842M = r1
            boolean r1 = r12.showShareLink(r13)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.t()
            r0.f37843Q = r1
            java.lang.String r1 = r13.getImageUrl()
            if (r1 == 0) goto L97
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r5 = r12.headerLiveImageUrls
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r5.setValue(r1)
        L97:
            J4.M r1 = new J4.M
            r5 = 1
            r1.<init>(r13, r5, r12)
            r0.t()
            r0.f37844k = r1
            r12.add(r0)
            com.apple.android.music.V r0 = new com.apple.android.music.V
            r0.<init>()
            java.lang.String r1 = "header_divider"
            r0.p(r1)
            r12.add(r0)
            if (r14 == 0) goto Lb7
            java.util.ArrayList r0 = r14.f74876a
            goto Lb8
        Lb7:
            r0 = r2
        Lb8:
            com.apple.android.music.n1 r1 = new com.apple.android.music.n1
            r1.<init>()
            java.lang.String r5 = "collabHeader"
            r1.p(r5)
            android.content.Context r5 = r12.context
            r6 = 2132017990(0x7f140346, float:1.9674274E38)
            java.lang.String r5 = r5.getString(r6)
            r1.t()
            r1.l = r5
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r5 = r12.viewModel
            boolean r5 = r5.isHost()
            if (r5 == 0) goto Le7
            android.content.Context r5 = r12.context
            r6 = 2132017991(0x7f140347, float:1.9674276E38)
            java.lang.String r5 = r5.getString(r6)
            r1.t()
            r1.f45555y = r5
            goto Lfd
        Le7:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r5 = r12.viewModel
            boolean r5 = r5.isSelfProfile()
            if (r5 == 0) goto Lfd
            android.content.Context r5 = r12.context
            r6 = 2132017992(0x7f140348, float:1.9674278E38)
            java.lang.String r5 = r5.getString(r6)
            r1.t()
            r1.f45555y = r5
        Lfd:
            java.lang.String r5 = r12.getSubtext(r14)
            r1.t()
            r1.f45554x = r5
            J4.L0 r5 = new J4.L0
            r5.<init>(r12)
            r1.t()
            r1.f45553k = r5
            r12.add(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r12.viewModel
            boolean r1 = r1.isHost()
            if (r1 == 0) goto L1aa
            if (r14 == 0) goto L1aa
            java.util.ArrayList r1 = r14.f74877b
            if (r1 == 0) goto L1aa
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L1aa
            int r5 = r1.size()
            java.util.Iterator r1 = r1.iterator()
            r6 = r4
        L130:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L1aa
            java.lang.Object r7 = r1.next()
            int r8 = r6 + 1
            if (r6 < 0) goto L1a6
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            com.apple.android.music.v0 r9 = new com.apple.android.music.v0
            r9.<init>()
            java.lang.String r10 = r7.getId()
            r9.p(r10)
            java.lang.String r10 = r7.getTitle()
            r9.t()
            r9.l = r10
            android.content.Context r10 = r12.context
            r11 = 2132019128(0x7f1407b8, float:1.9676582E38)
            java.lang.String r10 = r10.getString(r11)
            r9.t()
            r9.f51506x = r10
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r9.t()
            r9.f51498H = r10
            int r10 = r5 + (-1)
            if (r6 == r10) goto L170
            r6 = r3
            goto L171
        L170:
            r6 = r4
        L171:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r9.t()
            r9.f51500M = r6
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
            if (r6 == 0) goto L18b
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = r6.getArtwork()
            if (r6 == 0) goto L18b
            java.lang.String r6 = r6.getUrl()
            goto L18c
        L18b:
            r6 = r2
        L18c:
            if (r6 == 0) goto L197
            java.lang.String r6 = r7.getImageUrl()
            r9.t()
            r9.f51507y = r6
        L197:
            com.apple.android.music.collection.mediaapi.fragment.T r6 = new com.apple.android.music.collection.mediaapi.fragment.T
            r6.<init>(r12, r7, r9)
            r9.t()
            r9.f51505k = r6
            r12.add(r9)
            r6 = r8
            goto L130
        L1a6:
            p042bi.o.z()
            throw r2
        L1aa:
            if (r0 == 0) goto L1b1
            int r1 = r0.size()
            goto L1b2
        L1b1:
            r1 = r4
        L1b2:
            if (r1 <= 0) goto L1c1
            com.apple.android.music.V r5 = new com.apple.android.music.V
            r5.<init>()
            java.lang.String r6 = "pending_header_divider"
            r5.p(r6)
            r12.add(r5)
        L1c1:
            if (r0 == 0) goto L287
            java.util.Iterator r0 = r0.iterator()
            r5 = r4
        L1c8:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L287
            java.lang.Object r6 = r0.next()
            int r7 = r5 + 1
            if (r5 < 0) goto L283
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            com.apple.android.music.v0 r8 = new com.apple.android.music.v0
            r8.<init>()
            java.lang.String r9 = r6.getId()
            r8.p(r9)
            r8.t()
            r8.f51504V = r5
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r6.getMeta()
            if (r9 == 0) goto L1f4
            java.lang.String r9 = r9.getRole()
            goto L1f5
        L1f4:
            r9 = r2
        L1f5:
            java.lang.String r10 = "Host"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L221
            android.content.Context r9 = r12.context
            r10 = 2132018863(0x7f1406af, float:1.9676045E38)
            java.lang.String r9 = r9.getString(r10)
            java.lang.String r10 = "getString(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            java.lang.String r10 = r6.getTitle()
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r3)
            java.lang.String r9 = java.lang.String.format(r9, r10)
            r8.t()
            r8.l = r9
            goto L22a
        L221:
            java.lang.String r9 = r6.getTitle()
            r8.t()
            r8.l = r9
        L22a:
            r9 = r6
            com.apple.android.music.mediaapi.models.SocialProfile r9 = (com.apple.android.music.mediaapi.models.SocialProfile) r9
            java.lang.String r9 = r9.getSubtitle()
            r8.t()
            r8.f51506x = r9
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r8.t()
            r8.f51498H = r9
            java.lang.String r9 = r6.getId()
            r8.t()
            r8.f51501Q = r9
            int r9 = r1 + (-1)
            if (r5 == r9) goto L24c
            r5 = r3
            goto L24d
        L24c:
            r5 = r4
        L24d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r8.t()
            r8.f51500M = r5
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto L267
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = r5.getArtwork()
            if (r5 == 0) goto L267
            java.lang.String r5 = r5.getUrl()
            goto L268
        L267:
            r5 = r2
        L268:
            if (r5 == 0) goto L273
            java.lang.String r5 = r6.getImageUrl()
            r8.t()
            r8.f51507y = r5
        L273:
            J4.P r5 = new J4.P
            r5.<init>(r12, r6)
            r8.t()
            r8.f51505k = r5
            r12.add(r8)
            r5 = r7
            goto L1c8
        L283:
            p042bi.o.z()
            throw r2
        L287:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r12.viewModel
            boolean r0 = r0.isHost()
            if (r0 == 0) goto L340
            com.apple.android.music.V r0 = new com.apple.android.music.V
            r0.<init>()
            java.lang.String r1 = "switch_divider"
            r0.p(r1)
            r12.add(r0)
            com.apple.android.music.B0 r0 = new com.apple.android.music.B0
            r0.<init>()
            java.lang.String r1 = "sharing_options_divider"
            r0.p(r1)
            android.content.Context r1 = r12.context
            r5 = 2132019665(0x7f1409d1, float:1.9677671E38)
            java.lang.String r1 = r1.getString(r5)
            r0.t()
            r0.f37901k = r1
            r12.add(r0)
            com.apple.android.music.k1 r0 = new com.apple.android.music.k1
            r0.<init>()
            java.lang.String r1 = "approve_collab_switch"
            r0.p(r1)
            int r1 = r13.getCollaborationInviteType()
            q9.m r5 = p339q9.m.InviteOnly
            int r5 = r5.a()
            if (r1 != r5) goto L2ce
            r4 = r3
        L2ce:
            r13.getCollaborationInviteType()
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r4)
            r0.t()
            r0.f43602H = r13
            android.content.Context r13 = r12.context
            r1 = 2132017636(0x7f1401e4, float:1.9673556E38)
            java.lang.String r13 = r13.getString(r1)
            r0.t()
            r0.f43606x = r13
            if (r4 == 0) goto L315
            if (r14 == 0) goto L2ee
            java.util.ArrayList r2 = r14.f74877b
        L2ee:
            if (r2 == 0) goto L306
            boolean r13 = r2.isEmpty()
            if (r13 == 0) goto L2f7
            goto L306
        L2f7:
            android.content.Context r13 = r12.context
            r14 = 2132018862(0x7f1406ae, float:1.9676043E38)
            java.lang.String r13 = r13.getString(r14)
            r0.t()
            r0.f43607y = r13
            goto L323
        L306:
            android.content.Context r13 = r12.context
            r14 = 2132018860(0x7f1406ac, float:1.9676039E38)
            java.lang.String r13 = r13.getString(r14)
            r0.t()
            r0.f43607y = r13
            goto L323
        L315:
            android.content.Context r13 = r12.context
            r14 = 2132018861(0x7f1406ad, float:1.967604E38)
            java.lang.String r13 = r13.getString(r14)
            r0.t()
            r0.f43607y = r13
        L323:
            r0.t()
            r0.f43603L = r3
            I3.W r13 = new I3.W
            r14 = 3
            r13.<init>(r12, r14)
            r0.t()
            r0.f43605k = r13
            C3.k r13 = new C3.k
            r13.<init>()
            r0.t()
            r0.l = r13
            r12.add(r0)
        L340:
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.model.Playlist r1, p359r9.c r2) {
            r0 = this;
            com.apple.android.music.model.Playlist r1 = (com.apple.android.music.model.Playlist) r1
            r9.c r2 = (p359r9.c) r2
            r0.buildModels2(r1, r2)
            return
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    public final androidx.lifecycle.C getOwner() {
            r0 = this;
            androidx.lifecycle.C r0 = r0.owner
            return r0
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel getViewModel() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            return r0
    }

    public final void putBackSwipedItem(int r2) {
            r1 = this;
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto Lf
            r1.notifyModelChanged(r2)
        Lf:
            return
    }

    public final void putBackSwipedItem(long r6) {
            r5 = this;
            com.airbnb.epoxy.s r0 = r5.getAdapter()
            int r0 = r0.l
            boolean r0 = r5.isBuildingModels()
            if (r0 != 0) goto L3e
            com.airbnb.epoxy.s r0 = r5.getAdapter()
            com.airbnb.epoxy.s r1 = r5.getAdapter()
            com.airbnb.epoxy.e r1 = r1.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r1 = r1.f37479f
            java.util.Iterator r1 = r1.iterator()
        L1c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r1.next()
            com.airbnb.epoxy.w r2 = (com.airbnb.epoxy.AbstractC3245w) r2
            long r3 = r2.f37592a
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L1c
            goto L30
        L2f:
            r2 = 0
        L30:
            java.lang.String r6 = "null cannot be cast to non-null type com.apple.android.music.ListItemCollabInviteeBindingModel_"
            kotlin.jvm.internal.l.e(r2, r6)
            com.apple.android.music.v0 r2 = (com.apple.android.music.C4189v0) r2
            int r6 = r0.I(r2)
            r5.notifyModelChanged(r6)
        L3e:
            return
    }
}
