package com.apple.android.music.applecurator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u0011J]\u0010%\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2(\u0010$\u001a$\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010#0\"0\u001d\u0018\u00010!H\u0014¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b'\u0010(J[\u0010,\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00122(\u0010$\u001a$\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010#0\"0\u001d\u0018\u00010!2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0014H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00162\u0006\u0010.\u001a\u00020)2\b\u0010\u001e\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u00103\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00106\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u0014\u0010;\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00104¨\u0006>"}, d2 = {"Lcom/apple/android/music/applecurator/AppleCuratorEpoxyController;", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "Landroid/content/Context;", "context", "LXa/b;", "socialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "getHeaderArtwork", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;", "", "shouldShowSingleColumnExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Z", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "element", "Lcom/apple/android/music/common/S0;", "viewController", "", "buildSingleColumnExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V", "paragraph", "addAboutSection", "(Ljava/lang/String;)V", "shouldShowArtworkCover", "", "data", "LX8/o0;", "extras", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V", "addHeader", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V", "", "index", "viewCtrl", "buildExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "id", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/content/Context;", "expandedSwooshRowsThree", "I", "expandedSwooshColumnOne", "numberOfColumnWideForAboutSection", "", "widthRatio", "F", "endSpacing", "peek", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleCuratorEpoxyController extends com.apple.android.music.groupings.EditorialGroupingEpoxyController {
    public static final int $stable = 8;
    private static final com.apple.android.music.applecurator.AppleCuratorEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "AppleCuratorEpoxyController";
    private final android.content.Context context;
    private final int endSpacing;
    private final int expandedSwooshColumnOne;
    private final int expandedSwooshRowsThree;
    private final int numberOfColumnWideForAboutSection;
    private final int peek;
    private final float widthRatio;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.applecurator.AppleCuratorEpoxyController$a r0 = new com.apple.android.music.applecurator.AppleCuratorEpoxyController$a
            r0.<init>()
            com.apple.android.music.applecurator.AppleCuratorEpoxyController.Companion = r0
            return
    }

    public AppleCuratorEpoxyController(android.content.Context r2, Xa.b r3, androidx.lifecycle.C r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "socialBadging"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2, r3, r4)
            r1.context = r2
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131427351(0x7f0b0017, float:1.8476316E38)
            int r3 = r3.getInteger(r4)
            r1.expandedSwooshRowsThree = r3
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131427358(0x7f0b001e, float:1.847633E38)
            int r3 = r3.getInteger(r4)
            r1.expandedSwooshColumnOne = r3
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131427437(0x7f0b006d, float:1.847649E38)
            int r3 = r3.getInteger(r4)
            r1.numberOfColumnWideForAboutSection = r3
            float r3 = (float) r3
            int r4 = r1.getSTANDARD_SWOOSH_ITEMS_ON_SCREEN()
            float r4 = (float) r4
            float r3 = r3 / r4
            r1.widthRatio = r3
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r1.endSpacing = r3
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165486(0x7f07012e, float:1.794519E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r1.peek = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.S0 r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$5(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.applecurator.AppleCuratorEpoxyController.TAG
            return r0
    }

    private final void addAboutSection(java.lang.String r4) {
            r3 = this;
            float r0 = r3.widthRatio
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            java.lang.String r1 = "about_section"
            r2 = 2132017420(0x7f14010c, float:1.9673118E38)
            if (r0 >= 0) goto L30
            com.apple.android.music.l r0 = new com.apple.android.music.l
            r0.<init>()
            r0.p(r1)
            r0.t()
            r0.f43615x = r4
            android.content.Context r4 = r3.context
            java.lang.String r4 = r4.getString(r2)
            r0.t()
            r0.l = r4
            float r4 = r3.widthRatio
            r0.t()
            r0.f43611Q = r4
            r3.add(r0)
            return
        L30:
            com.apple.android.music.m r0 = new com.apple.android.music.m
            r0.<init>()
            r0.p(r1)
            r0.t()
            r0.f45329x = r4
            android.content.Context r4 = r3.context
            java.lang.String r4 = r4.getString(r2)
            r0.t()
            r0.l = r4
            r3.add(r0)
            return
    }

    public static /* synthetic */ boolean b(com.apple.android.music.common.S0 r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            boolean r0 = buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6(r0, r1, r2, r3)
            return r0
    }

    private final void buildSingleColumnExpandedSwoosh(com.apple.android.music.mediaapi.models.EditorialElement r20, com.apple.android.music.common.S0 r21) {
            r19 = this;
            r0 = r19
            r1 = r21
            int r2 = r0.expandedSwooshRowsThree
            int r3 = r0.expandedSwooshColumnOne
            int r2 = r2 * r3
            r3 = r20
            r0.addSectionHeader(r3, r1, r2)
            java.util.Map r2 = r3.getRelationships()
            if (r2 == 0) goto L1c9
            java.lang.String r4 = "contents"
            java.lang.Object r2 = r2.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L1c9
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L1c9
            c8.a r4 = new c8.a
            r4.<init>()
            java.lang.String r5 = r3.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "element:"
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = ":carousel"
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.p(r5)
            int r5 = r0.expandedSwooshRowsThree
            int r6 = r2.length
            r8 = 0
            r9 = r8
            r10 = r9
        L49:
            if (r9 >= r6) goto L58
            r11 = r2[r9]
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto L55
            int r10 = r10 + 1
        L55:
            int r9 = r9 + 1
            goto L49
        L58:
            int r5 = java.lang.Math.min(r5, r10)
            r6 = 1
            int r5 = java.lang.Math.max(r6, r5)
            r4.D(r5)
            int r5 = r0.expandedSwooshColumnOne
            float r5 = (float) r5
            r4.G(r5)
            int r5 = r0.peek
            r4.L(r5)
            com.airbnb.epoxy.Carousel$b r9 = new com.airbnb.epoxy.Carousel$b
            int r10 = r0.endSpacing
            android.content.Context r5 = r0.context
            android.content.res.Resources r5 = r5.getResources()
            r11 = 2131165488(0x7f070130, float:1.7945195E38)
            int r13 = r5.getDimensionPixelSize(r11)
            r14 = 0
            r11 = 0
            r12 = r10
            r9.<init>(r10, r11, r12, r13, r14)
            r4.K(r9)
            r3.getId()
            r3.getTitle()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r9 = r2.length
            r10 = r8
            r11 = r10
            r12 = r11
        L98:
            if (r10 >= r9) goto L1c3
            r13 = r2[r10]
            int r14 = r11 + 1
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r13.getAttributes()
            if (r15 == 0) goto L1a7
            androidx.lifecycle.MutableLiveData r15 = new androidx.lifecycle.MutableLiveData
            r15.<init>()
            java.lang.String r16 = r13.getImageUrl()
            if (r16 == 0) goto Lb6
            java.lang.String[] r6 = new java.lang.String[]{r16}
            r15.setValue(r6)
        Lb6:
            r6 = 0
            com.apple.android.music.model.CollectionItemView r6 = r13.toCollectionItemView(r6, r8)
            com.apple.android.music.l0 r8 = new com.apple.android.music.l0
            r8.<init>()
            r17 = r2
            java.lang.String r2 = r3.getId()
            java.lang.String r3 = r13.getId()
            r18 = r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r7)
            r9.append(r2)
            java.lang.String r2 = ":relationship:"
            r9.append(r2)
            r9.append(r3)
            java.lang.String r2 = r9.toString()
            r8.p(r2)
            java.lang.String r2 = r13.getArtworkBGColor()
            r8.t()
            r8.f43619M = r2
            int r2 = r13.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f43629b0 = r2
            com.apple.android.music.i0 r2 = com.apple.android.music.EnumC3607i0.SQUARE
            r8.t()
            r8.f43621T = r2
            r8.t()
            r8.f43634y = r15
            q8.W2 r2 = r0.getDefaultBindingComponent()
            int r2 = r2.b(r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f43620Q = r2
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.a(r13)
            r8.t()
            r8.f43617H = r2
            java.lang.String r2 = r13.getUniversalCloudLibraryId()
            if (r2 == 0) goto L127
            r2 = 1
            goto L128
        L127:
            r2 = 0
        L128:
            r8.t()
            r8.f43618L = r2
            android.content.Context r2 = r0.context
            java.lang.String r2 = p338q8.H7.M(r2, r6)
            r8.t()
            r8.f43622U = r2
            android.content.Context r2 = r0.context
            int r2 = p338q8.H7.N(r2, r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f43623V = r2
            java.lang.String r2 = r13.getTitle()
            r8.t()
            r8.f43624W = r2
            boolean r2 = r13.isExplicit()
            r8.t()
            r8.f43630c0 = r2
            java.lang.String r2 = p338q8.H7.O(r6)
            r8.t()
            r8.f43625X = r2
            int r2 = p338q8.H7.L(r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f43626Y = r2
            android.content.Context r2 = r0.context
            java.lang.String r3 = p338q8.W2.B(r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r9 = 2132019921(0x7f140ad1, float:1.967819E38)
            java.lang.String r2 = r2.getString(r9, r3)
            r8.t()
            r8.f43627Z = r2
            int r2 = p338q8.H7.K(r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.t()
            r8.f43628a0 = r2
            int r11 = r11 - r12
            int r2 = r0.expandedSwooshRowsThree
            int r11 = r11 % r2
            r8.t()
            r8.f43633x = r11
            J4.N3 r2 = new J4.N3
            r2.<init>(r1, r13)
            r8.t()
            r8.f43632k = r2
            r6 = r8
            goto L1b1
        L1a7:
            r17 = r2
            r18 = r9
            r6 = 0
            r13.getTitle()
            int r12 = r12 + 1
        L1b1:
            if (r6 == 0) goto L1b6
            r5.add(r6)
        L1b6:
            int r10 = r10 + 1
            r3 = r20
            r11 = r14
            r2 = r17
            r9 = r18
            r6 = 1
            r8 = 0
            goto L98
        L1c3:
            r4.F(r5)
            r0.add(r4)
        L1c9:
            return
    }

    private static final void buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C3616l0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.O7
            if (r0 == 0) goto Le
            r3 = r4
            q8.O7 r3 = (p338q8.O7) r3
        Le:
            if (r3 == 0) goto L2e
            c7.a r4 = new c7.a
            r4.<init>(r1, r2, r5)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.f70732a0
            r0.setOnClickListener(r4)
            c7.b r4 = new c7.b
            r4.<init>(r1, r2, r5)
            r0.setOnLongClickListener(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            android.view.View r2 = r3.f30564d
            r3 = 2131363718(0x7f0a0786, float:1.8347253E38)
            r2.setTag(r3, r1)
        L2e:
            return
    }

    private static final void buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$5(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.j(r2, r4, r3, r0)
            return
    }

    private static final boolean buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            boolean r1 = r1.q(r2, r4, r3, r0)
            return r1
    }

    public static /* synthetic */ void c(com.apple.android.music.common.S0 r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C3616l0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8(r0, r1, r2, r3, r4)
            return
    }

    private final java.lang.String getHeaderArtwork(com.apple.android.music.mediaapi.models.internals.Attributes r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L1c
            java.util.Map r0 = r3.getEditorialArtwork()
            if (r0 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BANNER_UBER
            java.lang.String r1 = r1.getTitle()
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = (com.apple.android.music.mediaapi.models.internals.Artwork) r0
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getUrl()
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto L38
            java.util.Map r3 = r3.getEditorialArtwork()
            if (r3 == 0) goto L37
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BANNER_UBER
            java.lang.String r0 = r0.getTitle()
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = (com.apple.android.music.mediaapi.models.internals.Artwork) r3
            if (r3 == 0) goto L37
            java.lang.String r2 = r3.getUrl()
        L37:
            return r2
        L38:
            if (r3 == 0) goto L53
            java.util.Map r0 = r3.getEditorialArtwork()
            if (r0 == 0) goto L53
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
            java.lang.String r1 = r1.getTitle()
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = (com.apple.android.music.mediaapi.models.internals.Artwork) r0
            if (r0 == 0) goto L53
            java.lang.String r0 = r0.getUrl()
            goto L54
        L53:
            r0 = r2
        L54:
            if (r0 == 0) goto L6f
            java.util.Map r3 = r3.getEditorialArtwork()
            if (r3 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
            java.lang.String r0 = r0.getTitle()
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = (com.apple.android.music.mediaapi.models.internals.Artwork) r3
            if (r3 == 0) goto L6e
            java.lang.String r2 = r3.getUrl()
        L6e:
            return r2
        L6f:
            if (r3 == 0) goto L8a
            java.util.Map r0 = r3.getEditorialArtwork()
            if (r0 == 0) goto L8a
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
            java.lang.String r1 = r1.getTitle()
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = (com.apple.android.music.mediaapi.models.internals.Artwork) r0
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getUrl()
            goto L8b
        L8a:
            r0 = r2
        L8b:
            if (r0 == 0) goto La6
            java.util.Map r3 = r3.getEditorialArtwork()
            if (r3 == 0) goto La5
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
            java.lang.String r0 = r0.getTitle()
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = (com.apple.android.music.mediaapi.models.internals.Artwork) r3
            if (r3 == 0) goto La5
            java.lang.String r2 = r3.getUrl()
        La5:
            return r2
        La6:
            if (r3 == 0) goto Lb2
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r3.getArtwork()
            if (r3 == 0) goto Lb2
            java.lang.String r2 = r3.getUrl()
        Lb2:
            return r2
    }

    private final boolean shouldShowSingleColumnExpandedSwoosh(com.apple.android.music.mediaapi.models.internals.Attributes r1) {
            r0 = this;
            if (r1 == 0) goto L7
            java.lang.String r0 = r1.getKind()
            goto L8
        L7:
            r0 = 0
        L8:
            com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.SHOW
            java.lang.String r1 = r1.toString()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void addHeader(com.apple.android.music.mediaapi.models.internals.Attributes r4, X8.o0 r5) {
            r3 = this;
            if (r4 == 0) goto L7
            java.lang.String r5 = r4.getShortName()
            goto L8
        L7:
            r5 = 0
        L8:
            r0 = 1
            java.lang.String r1 = "header"
            if (r4 == 0) goto L38
            boolean r2 = r3.shouldShowArtworkCover(r4)
            if (r2 == 0) goto L38
            com.apple.android.music.c0 r2 = new com.apple.android.music.c0
            r2.<init>()
            r2.p(r1)
            java.lang.String r4 = r3.getHeaderArtwork(r4)
            j7.a r1 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r4 = p179i7.e.j(r4, r1)
            r2.t()
            r2.l = r4
            r2.t()
            r2.f38402y = r5
            r2.t()
            r2.f38401x = r0
            r3.add(r2)
            return
        L38:
            com.apple.android.music.d0 r4 = new com.apple.android.music.d0
            r4.<init>()
            r4.p(r1)
            r4.t()
            r4.l = r5
            r4.t()
            r4.f42976k = r0
            r3.add(r4)
            return
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void buildExpandedSwoosh(com.apple.android.music.mediaapi.models.internals.Attributes r2, com.apple.android.music.mediaapi.models.EditorialElement r3, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r4, int r5, com.apple.android.music.common.S0 r6) {
            r1 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewCtrl"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r1.shouldShowSingleColumnExpandedSwoosh(r2)
            if (r0 == 0) goto L14
            r1.buildSingleColumnExpandedSwoosh(r3, r6)
            return
        L14:
            super.buildExpandedSwoosh(r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void buildModels(com.apple.android.music.mediaapi.models.internals.Attributes r1, java.util.List<? extends com.apple.android.music.mediaapi.models.EditorialElement> r2, X8.o0 r3, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r4) {
            r0 = this;
            super.buildModels(r1, r2, r3, r4)
            if (r1 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r1 = r1.getEditorialNotes()
            if (r1 == 0) goto L14
            java.lang.String r1 = r1.getStandard()
            if (r1 == 0) goto L14
            r0.addAboutSection(r1)
        L14:
            return
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController, com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.internals.Attributes r1, java.util.List<? extends com.apple.android.music.mediaapi.models.EditorialElement> r2, X8.o0 r3, java.util.Map<java.lang.String, ? extends java.util.List<? extends com.apple.android.music.utils.C4175t0<? extends java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r4) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = (com.apple.android.music.mediaapi.models.internals.Attributes) r1
            java.util.List r2 = (java.util.List) r2
            X8.o0 r3 = (X8.o0) r3
            java.util.Map r4 = (java.util.Map) r4
            r0.buildModels(r1, r2, r3, r4)
            return
    }

    public final void onOptionSelectedToolbar(int r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r2 = this;
            if (r4 == 0) goto L19
            r0 = 2131361921(0x7f0a0081, float:1.8343608E38)
            if (r3 != r0) goto L19
            android.content.Context r3 = r2.context
            r0 = 0
            com.apple.android.music.common.S0 r3 = r2.getViewController(r3, r0)
            android.view.View r1 = new android.view.View
            android.content.Context r2 = r2.context
            r1.<init>(r2)
            r2 = 0
            r3.q(r4, r1, r2, r0)
        L19:
            return
    }

    public final boolean shouldShowArtworkCover(com.apple.android.music.mediaapi.models.internals.Attributes r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L8
            java.lang.String r0 = r3.getKind()
            goto L9
        L8:
            r0 = r2
        L9:
            com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.SHOW
            java.lang.String r1 = r1.toString()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2a
            if (r3 == 0) goto L1b
            java.lang.String r2 = r3.getKind()
        L1b:
            com.apple.android.music.model.Editor$BrandType r3 = com.apple.android.music.model.Editor.BrandType.CURATOR
            java.lang.String r3 = r3.toString()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L28
            goto L2a
        L28:
            r2 = 0
            return r2
        L2a:
            r2 = 1
            return r2
    }
}
