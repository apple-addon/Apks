package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\b\u0006*\u0001\u001b\b\u0007\u0018\u0000 \u001e2\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V", "pageTitle", "", "buildTitleModel", "(Ljava/lang/String;)V", "socialProfile", "getButtonText", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "", "enableFollowButton", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "headerTitle", "data", "buildModels", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "com/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b", "baseViewController", "Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollaboratorsEpoxyController extends com.airbnb.epoxy.Typed2EpoxyController<java.lang.String, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>> {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "CollaboratorsEpoxyController";
    private final com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.b baseViewController;
    private final android.content.Context context;
    private final com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p297o7.E {

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController f38697Z;

        public b(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r1, android.content.Context r2) {
                r0 = this;
                r0.f38697Z = r1
                r0.<init>(r2)
                return
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
        public final void o(int r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0 = r0.f38697Z
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.access$getViewModel$p(r0)
                r1 = 8
                r0.postCollabEvent(r1)
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController$a r0 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.Companion = r0
            return
    }

    public CollaboratorsEpoxyController(android.content.Context r2, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.viewModel = r3
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController$b r3 = new com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController$b
            r3.<init>(r1, r2)
            r1.baseViewController = r3
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r1, com.apple.android.music.C4189v0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$6$lambda$5$lambda$4(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel access$getViewModel$p(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0) {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, p338q8.M8 r2, android.view.View r3) {
            buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(r0, r1, r2, r3)
            return
    }

    private static final void buildModels$lambda$10$lambda$9(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, com.apple.android.music.I r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.X0
            if (r2 == 0) goto L9
            q8.X0 r1 = (p338q8.X0) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L17
            com.apple.android.music.collection.mediaapi.fragment.u r2 = new com.apple.android.music.collection.mediaapi.fragment.u
            r3 = 0
            r2.<init>(r0, r3)
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f71474X
            r0.setOnClickListener(r2)
        L17:
            return
    }

    private static final void buildModels$lambda$10$lambda$9$lambda$8$lambda$7(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, android.view.View r1) {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r0.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getCollaboratorItem()
            if (r1 == 0) goto Lb
            r1.getId()
        Lb:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            r1 = 5
            r0.postCollabEvent(r1)
            return
    }

    private static final void buildModels$lambda$14$lambda$13(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, com.apple.android.music.I r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.X0
            if (r2 == 0) goto L9
            q8.X0 r1 = (p338q8.X0) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L17
            D9.h r2 = new D9.h
            r3 = 1
            r2.<init>(r0, r3)
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f71474X
            r0.setOnClickListener(r2)
        L17:
            return
    }

    private static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$11(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, android.view.View r1) {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            r1 = 4
            r0.postCollabEvent(r1)
            return
    }

    private static final void buildModels$lambda$6$lambda$5$lambda$4(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r3, com.apple.android.music.C4189v0 r4, com.airbnb.epoxy.AbstractC3235l.a r5, int r6) {
            androidx.databinding.ViewDataBinding r4 = r5.f37500a
            android.view.View r4 = r4.f30564d
            com.apple.android.music.collection.mediaapi.fragment.v r0 = new com.apple.android.music.collection.mediaapi.fragment.v
            r1 = 0
            r0.<init>(r2, r1)
            r4.setOnClickListener(r0)
            androidx.databinding.ViewDataBinding r4 = r5.f37500a
            android.view.View r4 = r4.f30564d
            X8.S r0 = new X8.S
            r0.<init>(r2, r3, r6)
            r4.setOnLongClickListener(r0)
            androidx.databinding.ViewDataBinding r4 = r5.f37500a
            boolean r5 = r4 instanceof p338q8.M8
            if (r5 == 0) goto L22
            q8.M8 r4 = (p338q8.M8) r4
            goto L23
        L22:
            r4 = 0
        L23:
            if (r4 == 0) goto L2f
            com.apple.android.music.collection.mediaapi.fragment.w r5 = new com.apple.android.music.collection.mediaapi.fragment.w
            r5.<init>(r3, r2, r4)
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r4.f70537Z
            r2.setOnClickListener(r5)
        L2f:
            return
    }

    private static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$0(com.apple.android.music.mediaapi.models.MediaEntity r8, android.view.View r9) {
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r8.getAttributes()
            if (r0 == 0) goto L42
            boolean r0 = r0.isLightSocialProfile()
            if (r0 != 0) goto L42
            java.lang.String r0 = "intent_destination_id"
            r1 = 2131361942(0x7f0a0096, float:1.834365E38)
            android.os.Bundle r4 = F9.f.b(r1, r0)
            java.lang.String r0 = "key_profile_id"
            java.lang.String r1 = r8.getId()
            r4.putString(r0, r1)
            com.apple.android.music.mediaapi.models.SocialProfile r8 = (com.apple.android.music.mediaapi.models.SocialProfile) r8
            java.lang.String r8 = r8.getTitle()
            java.lang.String r0 = "titleOfPage"
            r4.putString(r0, r8)
            M9.p r8 = M9.p.f12358a
            kotlin.jvm.internal.l.d(r9)
            r8.getClass()
            r8 = 0
            O4.w r2 = M9.p.f(r9, r8)
            if (r2 == 0) goto L42
            r5 = 0
            r6 = 0
            r3 = 2131361942(0x7f0a0096, float:1.834365E38)
            r7 = 12
            M9.p.p(r2, r3, r4, r5, r6, r7)
        L42:
            return
    }

    private static final boolean buildModels$lambda$6$lambda$5$lambda$4$lambda$1(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r3, int r4, android.view.View r5) {
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            r1 = 1
            if (r0 == 0) goto L1e
            boolean r0 = r0.isLightSocialProfile()
            if (r0 != r1) goto L1e
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r3.viewModel
            boolean r0 = r0.isCollaboratorDetailPage()
            if (r0 != 0) goto L1e
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController$b r3 = r3.baseViewController
            kotlin.jvm.internal.l.d(r5)
            r0 = 0
            r3.q(r2, r5, r4, r0)
        L1e:
            return r1
    }

    private static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, p338q8.M8 r2, android.view.View r3) {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.viewModel
            r0.actOnProfileButtonClick(r1)
            com.apple.android.music.common.views.CustomTextToggleButton r0 = r2.f70537Z
            r1 = 0
            r0.setChecked(r1)
            return
    }

    private final void buildTitleModel(java.lang.String r4) {
            r3 = this;
            com.apple.android.music.f1 r0 = new com.apple.android.music.f1
            r0.<init>()
            r1 = 1
            java.lang.CharSequence[] r1 = new java.lang.CharSequence[r1]
            r2 = 0
            r1[r2] = r4
            java.lang.String r2 = "pageTitle:"
            r0.q(r2, r1)
            r0.t()
            r0.f43098k = r4
            r3.add(r0)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, com.apple.android.music.I r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$14$lambda$13(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ boolean d(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r1, int r2, android.view.View r3) {
            boolean r0 = buildModels$lambda$6$lambda$5$lambda$4$lambda$1(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void e(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, android.view.View r1) {
            buildModels$lambda$14$lambda$13$lambda$12$lambda$11(r0, r1)
            return
    }

    private final boolean enableFollowButton(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            java.lang.String r2 = r2.getId()
            boolean r1 = r1.isSelfProfile(r2)
            if (r1 != 0) goto L4a
            if (r0 == 0) goto L4a
            boolean r1 = r0.isLightSocialProfile()
            if (r1 != 0) goto L4a
            java.lang.String r1 = r0.getFollowState()
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            java.lang.String r2 = r2.toString()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L48
            java.lang.String r1 = r0.getFollowState()
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            java.lang.String r2 = r2.toString()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L48
            java.lang.String r1 = r0.getFollowState()
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            java.lang.String r2 = r2.toString()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L4a
        L48:
            r1 = 1
            return r1
        L4a:
            r1 = 0
            return r1
    }

    public static /* synthetic */ void f(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, com.apple.android.music.I r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$10$lambda$9(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.mediaapi.models.MediaEntity r0, android.view.View r1) {
            buildModels$lambda$6$lambda$5$lambda$4$lambda$0(r0, r1)
            return
    }

    private final java.lang.String getButtonText(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.viewModel
            java.lang.String r0 = r3.getId()
            boolean r1 = r1.isSelfProfile(r0)
            r0 = 0
            if (r1 != 0) goto L55
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
            if (r1 == 0) goto L18
            java.lang.String r1 = r1.getFollowState()
            goto L19
        L18:
            r1 = r0
        L19:
            com.apple.android.music.model.SocialProfileStatus r3 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            java.lang.String r3 = r3.toString()
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            if (r3 == 0) goto L2d
            r1 = 2132019885(0x7f140aad, float:1.9678118E38)
            java.lang.String r1 = r2.getString(r1)
            return r1
        L2d:
            com.apple.android.music.model.SocialProfileStatus r3 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            java.lang.String r3 = r3.toString()
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            if (r3 == 0) goto L41
            r1 = 2132019888(0x7f140ab0, float:1.9678124E38)
            java.lang.String r1 = r2.getString(r1)
            return r1
        L41:
            com.apple.android.music.model.SocialProfileStatus r3 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            java.lang.String r3 = r3.toString()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L55
            r1 = 2132019886(0x7f140aae, float:1.967812E38)
            java.lang.String r1 = r2.getString(r1)
            return r1
        L55:
            return r0
    }

    public static /* synthetic */ void h(com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0, android.view.View r1) {
            buildModels$lambda$10$lambda$9$lambda$8$lambda$7(r0, r1)
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.lang.String r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            java.util.List r2 = (java.util.List) r2
            r0.buildModels2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.lang.String r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r3 = this;
            if (r4 == 0) goto L5
            r3.buildTitleModel(r4)
        L5:
            if (r5 == 0) goto Lb5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r4 = r5.iterator()
        Ld:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lb5
            java.lang.Object r5 = r4.next()
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            com.apple.android.music.v0 r0 = new com.apple.android.music.v0
            r0.<init>()
            java.lang.String r1 = r5.getId()
            r0.p(r1)
            java.lang.String r1 = r5.getTitle()
            r0.t()
            r0.l = r1
            r1 = r5
            com.apple.android.music.mediaapi.models.SocialProfile r1 = (com.apple.android.music.mediaapi.models.SocialProfile) r1
            java.lang.String r1 = r1.getSubtitle()
            r0.t()
            r0.f51506x = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.t()
            r0.f51498H = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
            r2 = 0
            if (r1 == 0) goto L53
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getArtwork()
            if (r1 == 0) goto L53
            java.lang.String r1 = r1.getUrl()
            goto L54
        L53:
            r1 = r2
        L54:
            if (r1 == 0) goto L5f
            java.lang.String r1 = r5.getImageUrl()
            r0.t()
            r0.f51507y = r1
        L5f:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
            if (r1 == 0) goto L69
            java.lang.String r2 = r1.getFollowState()
        L69:
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            java.lang.String r1 = r1.toString()
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L84
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            java.lang.String r1 = r1.toString()
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L82
            goto L84
        L82:
            r1 = 0
            goto L85
        L84:
            r1 = 1
        L85:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.t()
            r0.f51503U = r1
            android.content.Context r1 = r3.context
            java.lang.String r1 = r3.getButtonText(r1, r5)
            r0.t()
            r0.f51502T = r1
            boolean r1 = r3.enableFollowButton(r5)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.t()
            r0.f51499L = r1
            com.apple.android.music.collection.mediaapi.fragment.x r1 = new com.apple.android.music.collection.mediaapi.fragment.x
            r1.<init>(r5, r3)
            r0.t()
            r0.f51505k = r1
            r3.add(r0)
            goto Ld
        Lb5:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r3.viewModel
            boolean r4 = r4.isCollaboratorDetailPage()
            if (r4 == 0) goto L180
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r3.viewModel
            r4.isHost()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r3.viewModel
            r4.isSelfProfile()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r3.viewModel
            boolean r4 = r4.isHost()
            java.lang.String r5 = "ResetCollabButton"
            r0 = 2131166476(0x7f07050c, float:1.7947198E38)
            if (r4 == 0) goto L134
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r3.viewModel
            boolean r4 = r4.isSelfProfile()
            if (r4 != 0) goto L180
            com.apple.android.music.I r4 = new com.apple.android.music.I
            r4.<init>()
            r4.p(r5)
            android.content.Context r5 = r3.context
            r1 = 2132019316(0x7f140874, float:1.9676963E38)
            java.lang.String r5 = r5.getString(r1)
            r4.t()
            r4.l = r5
            android.content.Context r5 = r3.context
            android.content.res.Resources r5 = r5.getResources()
            float r5 = r5.getDimension(r0)
            int r5 = (int) r5
            r4.t()
            r4.f38018x = r5
            android.content.Context r5 = r3.context
            android.content.res.Resources r5 = r5.getResources()
            float r5 = r5.getDimension(r0)
            int r5 = (int) r5
            r4.t()
            r4.f38019y = r5
            android.content.Context r5 = r3.context
            android.content.res.Resources r5 = r5.getResources()
            r0 = 2131165647(0x7f0701cf, float:1.7945517E38)
            float r5 = r5.getDimension(r0)
            int r5 = (int) r5
            r4.t()
            r4.f38016H = r5
            C2.b r5 = new C2.b
            r0 = 5
            r5.<init>(r3, r0)
            r4.t()
            r4.f38017k = r5
            r3.add(r4)
            return
        L134:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r3.viewModel
            boolean r4 = r4.isSelfProfile()
            if (r4 == 0) goto L180
            com.apple.android.music.I r4 = new com.apple.android.music.I
            r4.<init>()
            r4.p(r5)
            android.content.Context r5 = r3.context
            r1 = 2132019317(0x7f140875, float:1.9676965E38)
            java.lang.String r5 = r5.getString(r1)
            r4.t()
            r4.l = r5
            android.content.Context r5 = r3.context
            android.content.res.Resources r5 = r5.getResources()
            float r5 = r5.getDimension(r0)
            int r5 = (int) r5
            r4.t()
            r4.f38018x = r5
            android.content.Context r5 = r3.context
            android.content.res.Resources r5 = r5.getResources()
            float r5 = r5.getDimension(r0)
            int r5 = (int) r5
            r4.t()
            r4.f38019y = r5
            C2.c r5 = new C2.c
            r0 = 7
            r5.<init>(r3, r0)
            r4.t()
            r4.f38017k = r5
            r3.add(r4)
        L180:
            return
    }
}
