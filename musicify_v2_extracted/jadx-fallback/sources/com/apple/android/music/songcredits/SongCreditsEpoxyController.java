package com.apple.android.music.songcredits;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 H2\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00030\u0001:\u0001IB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003H\u0014¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b,\u0010-J/\u00105\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010\u000f2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u0002092\u0006\u00107\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u001b\u0010B\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "Landroid/content/Context;", "context", "LN8/q;", "metricProvider", "<init>", "(Landroid/content/Context;LN8/q;)V", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "createSubtitle", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;", "Lcom/apple/android/music/model/CollectionItemView;", "songCredits", "", "buildLyricsButton", "(Lcom/apple/android/music/model/CollectionItemView;)V", "creditSection", "songId", "buildCreditArtistSection", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V", "Landroid/view/View;", "view", "sourceItem", "goToStaticLyrics", "(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V", "", "audioTraits", "buildAudioTraitsSection", "(Ljava/lang/Integer;)V", "titleRes", "captionRes", "drawableRes", "Lq8/K2;", "createAudioTraitBinding", "(III)Lq8/K2;", "creditsSections", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "id", "data", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/fragment/app/t;", "activity", "item", "LF9/a;", "filter", "", "libraryMode", "showActionSheet", "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V", "ctx", "parent", "Lcom/apple/android/music/common/S0;", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "Landroid/content/Context;", "LN8/q;", "mediaEntityController$delegate", "Lai/k;", "getMediaEntityController", "()Lcom/apple/android/music/common/S0;", "mediaEntityController", "Lfb/f;", "metric$delegate", "getMetric", "()Lfb/f;", "metric", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsEpoxyController extends com.airbnb.epoxy.Typed2EpoxyController<com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.mediaapi.models.MediaEntity[]> {
    public static final int $stable = 8;
    private static final com.apple.android.music.songcredits.SongCreditsEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "SongCreditsEpoxyController";
    private final android.content.Context context;
    private final p020ai.k mediaEntityController$delegate;
    private final p020ai.k metric$delegate;
    private final N8.q metricProvider;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.songcredits.SongCreditsEpoxyController$a r0 = new com.apple.android.music.songcredits.SongCreditsEpoxyController$a
            r0.<init>()
            com.apple.android.music.songcredits.SongCreditsEpoxyController.Companion = r0
            return
    }

    public SongCreditsEpoxyController(android.content.Context r2, N8.q r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "metricProvider"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.metricProvider = r3
            Aa.f r2 = new Aa.f
            r3 = 12
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mediaEntityController$delegate = r2
            Ba.A r2 = new Ba.A
            r3 = 9
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.metric$delegate = r2
            return
    }

    public static /* synthetic */ p122fb.f a(com.apple.android.music.songcredits.SongCreditsEpoxyController r0) {
            fb.f r0 = metric_delegate$lambda$1(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.songcredits.SongCreditsEpoxyController.TAG
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.model.CollectionItemView r1, android.view.View r2) {
            buildLyricsButton$lambda$11$lambda$10(r0, r1, r2)
            return
    }

    private final void buildAudioTraitsSection(java.lang.Integer r9) {
            r8 = this;
            com.apple.android.music.T r0 = new com.apple.android.music.T
            r0.<init>()
            java.lang.String r1 = "credit section: audio quality"
            r0.p(r1)
            android.content.Context r1 = r8.context
            r2 = 2132017690(0x7f14021a, float:1.9673666E38)
            java.lang.String r1 = r1.getString(r2)
            r0.t()
            r0.f38208k = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            p042bi.o.s(r1)
            com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.DolbyAtmos
            boolean r2 = com.apple.android.music.util.AudioDeviceCapabilities.a(r9, r2)
            r3 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5 = 1
            r6 = 2131232830(0x7f08083e, float:1.808178E38)
            java.lang.String r7 = "getRoot(...)"
            if (r2 == 0) goto L4a
            r2 = 2132019242(0x7f14082a, float:1.9676813E38)
            r3 = 2132019241(0x7f140829, float:1.9676811E38)
            q8.K2 r2 = r8.createAudioTraitBinding(r2, r3, r6)
            r2.r0(r4)
            android.view.View r2 = r2.f30564d
            kotlin.jvm.internal.l.f(r2, r7)
            r1.add(r2)
        L48:
            r3 = r5
            goto L68
        L4a:
            com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.Surround
            boolean r2 = com.apple.android.music.util.AudioDeviceCapabilities.a(r9, r2)
            if (r2 == 0) goto L68
            r2 = 2132019244(0x7f14082c, float:1.9676817E38)
            r3 = 2132019243(0x7f14082b, float:1.9676815E38)
            q8.K2 r2 = r8.createAudioTraitBinding(r2, r3, r6)
            r2.r0(r4)
            android.view.View r2 = r2.f30564d
            kotlin.jvm.internal.l.f(r2, r7)
            r1.add(r2)
            goto L48
        L68:
            com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.HiResLossless
            boolean r2 = com.apple.android.music.util.AudioDeviceCapabilities.a(r9, r2)
            r4 = 2131232831(0x7f08083f, float:1.8081782E38)
            if (r2 == 0) goto L8d
            r9 = 2132019176(0x7f1407e8, float:1.967668E38)
            r2 = 2132019246(0x7f14082e, float:1.9676821E38)
            q8.K2 r9 = r8.createAudioTraitBinding(r9, r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r9.r0(r2)
            android.view.View r9 = r9.f30564d
            kotlin.jvm.internal.l.f(r9, r7)
            r1.add(r9)
            goto Lae
        L8d:
            com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.Lossless
            boolean r9 = com.apple.android.music.util.AudioDeviceCapabilities.a(r9, r2)
            if (r9 == 0) goto Lae
            r9 = 2132019177(0x7f1407e9, float:1.9676682E38)
            r2 = 2132019248(0x7f140830, float:1.9676826E38)
            q8.K2 r9 = r8.createAudioTraitBinding(r9, r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r9.r0(r2)
            android.view.View r9 = r9.f30564d
            kotlin.jvm.internal.l.f(r9, r7)
            r1.add(r9)
        Lae:
            r0.t()
            r0.l = r1
            r8.add(r0)
            return
    }

    private final void buildCreditArtistSection(com.apple.android.music.mediaapi.models.MediaEntity r24, java.lang.String r25) {
            r23 = this;
            r0 = r23
            r1 = r25
            java.util.Map r2 = r24.getRelationships()
            r3 = 0
            if (r2 == 0) goto L1a
            java.lang.String r4 = "credit-artists"
            java.lang.Object r2 = r2.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L1a
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            goto L1b
        L1a:
            r2 = r3
        L1b:
            if (r2 == 0) goto L182
            int r4 = r2.length
            if (r4 != 0) goto L22
            goto L182
        L22:
            com.apple.android.music.T r4 = new com.apple.android.music.T
            r4.<init>()
            java.lang.String r5 = r24.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "credit-section:"
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.p(r5)
            java.lang.String r5 = r24.getTitle()
            if (r5 != 0) goto L54
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r24.getAttributes()
            if (r5 == 0) goto L53
            com.apple.android.music.mediaapi.models.internals.Title r5 = r5.getTitle()
            if (r5 == 0) goto L53
            java.lang.String r5 = r5.getStringForDisplay()
            goto L54
        L53:
            r5 = r3
        L54:
            r4.t()
            r4.f38208k = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r2.length
            r7 = 0
            r8 = r7
            r9 = r8
        L62:
            if (r8 >= r6) goto L17a
            r10 = r2[r8]
            int r11 = r9 + 1
            java.util.Map r12 = r10.getRelationships()
            if (r12 == 0) goto L85
            java.lang.String r13 = "artists"
            java.lang.Object r12 = r12.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto L85
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getEntities()
            if (r12 == 0) goto L85
            java.lang.Object r12 = p042bi.n.S(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            goto L86
        L85:
            r12 = r3
        L86:
            if (r12 == 0) goto L8a
            r14 = 1
            goto L8b
        L8a:
            r14 = r7
        L8b:
            if (r12 == 0) goto L94
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r10.getAttributes()
            r12.setAttributes(r15)
        L94:
            android.content.Context r15 = r0.context
            android.view.LayoutInflater r15 = android.view.LayoutInflater.from(r15)
            q8.W2 r13 = androidx.databinding.g.f30585b
            r16 = r2
            r2 = 2131558890(0x7f0d01ea, float:1.8743109E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r15, r2, r3, r7, r13)
            q8.K2 r2 = (p338q8.K2) r2
            java.lang.String r13 = r10.getTitle()
            r2.setTitle(r13)
            boolean r13 = r10 instanceof com.apple.android.music.mediaapi.models.CreditArtist
            if (r13 == 0) goto Lb6
            r13 = r10
            com.apple.android.music.mediaapi.models.CreditArtist r13 = (com.apple.android.music.mediaapi.models.CreditArtist) r13
            goto Lb7
        Lb6:
            r13 = r3
        Lb7:
            if (r13 == 0) goto Lce
            java.lang.String[] r17 = r13.getRoleNames()
            if (r17 == 0) goto Lce
            r20 = 0
            r21 = 0
            java.lang.String r18 = ", "
            r19 = 0
            r22 = 62
            java.lang.String r13 = p042bi.n.b0(r17, r18, r19, r20, r21, r22)
            goto Lcf
        Lce:
            r13 = r3
        Lcf:
            r2.setCaption(r13)
            java.lang.String r13 = r10.getImageUrl()
            r2.setImageUrl(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            r2.r0(r13)
            com.apple.android.music.i0 r13 = com.apple.android.music.EnumC3607i0.CIRCLE
            r2.o0(r13)
            r2.p0(r14)
            r13 = 2131232833(0x7f080841, float:1.8081786E38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r2.q0(r13)
            java.lang.String r13 = "getRoot(...)"
            android.view.View r2 = r2.f30564d
            kotlin.jvm.internal.l.f(r2, r13)
            if (r14 == 0) goto L10d
            fb.b r10 = new fb.b
            r13 = 0
            r10.<init>(r0, r12, r9, r13)
            r2.setOnClickListener(r10)
            fb.c r9 = new fb.c
            r9.<init>(r0, r12, r1)
            r2.setOnLongClickListener(r9)
            goto L115
        L10d:
            fb.d r9 = new fb.d
            r9.<init>(r0, r10, r1)
            r2.setOnLongClickListener(r9)
        L115:
            r5.add(r2)
            N8.q r2 = r0.metricProvider
            N8.d r2 = r2.getMetricImpressionLogger()
            if (r2 == 0) goto L173
            fb.f r9 = r0.getMetric()
            java.lang.String r10 = r24.getTitle()
            r9.getClass()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r13 = 1
            r12.<init>(r13)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelf
            java.lang.String r13 = r13.getTargetName()
            N8.c r14 = new N8.c
            r14.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r14.f13212a = r10
            r14.f13213b = r7
            r14.f13214c = r13
            r14.f13215d = r3
            r14.f13216e = r7
            r14.f13217f = r9
            r14.f13218g = r3
            r14.f13220i = r3
            r14.f13221j = r3
            r14.f13224n = r10
            r14.f13225o = r3
            r14.f13222k = r12
            r14.f13226p = r3
            r14.f13227q = r3
            r14.f13228r = r7
            r14.f13229s = r7
            r14.l = r3
            r14.f13223m = r3
            r14.f13219h = r3
            r14.f13230t = r3
            java.lang.String r9 = "0"
            r2.h(r14, r9)
        L173:
            int r8 = r8 + 1
            r9 = r11
            r2 = r16
            goto L62
        L17a:
            r4.t()
            r4.l = r5
            r0.add(r4)
        L182:
            return
    }

    private static final void buildCreditArtistSection$lambda$19$lambda$18$lambda$13(com.apple.android.music.songcredits.SongCreditsEpoxyController r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4, android.view.View r5) {
            r0 = 2131363720(0x7f0a0788, float:1.8347257E38)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r5.setTag(r0, r1)
            com.apple.android.music.common.S0 r2 = r2.getMediaEntityController()
            r0 = 0
            r1 = 1
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r3, r0, r1, r0)
            r2.z(r4, r5, r3)
            return
    }

    private static final boolean buildCreditArtistSection$lambda$19$lambda$18$lambda$15(com.apple.android.music.songcredits.SongCreditsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, android.view.View r4) {
            android.content.Context r4 = r1.context
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.l.e(r4, r0)
            androidx.fragment.app.t r4 = (androidx.fragment.app.ActivityC2871t) r4
            java.lang.String r0 = "CREDITS_SONG_ID_KEY"
            android.os.Bundle r3 = F9.g.d(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r3)
            F9.a$b r3 = new F9.a$b
            r3.<init>()
            F9.a r0 = new F9.a
            r0.<init>(r3)
            r3 = 0
            r1.showActionSheet(r4, r2, r0, r3)
            r1 = 1
            return r1
    }

    private static final boolean buildCreditArtistSection$lambda$19$lambda$18$lambda$17(com.apple.android.music.songcredits.SongCreditsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, android.view.View r4) {
            android.content.Context r4 = r1.context
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.l.e(r4, r0)
            androidx.fragment.app.t r4 = (androidx.fragment.app.ActivityC2871t) r4
            java.lang.String r0 = "CREDITS_SONG_ID_KEY"
            android.os.Bundle r3 = F9.g.d(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r3)
            F9.a$b r3 = new F9.a$b
            r3.<init>()
            F9.a r0 = new F9.a
            r0.<init>(r3)
            r3 = 0
            r1.showActionSheet(r4, r2, r0, r3)
            r1 = 1
            return r1
    }

    private final void buildLyricsButton(com.apple.android.music.model.CollectionItemView r8) {
            r7 = this;
            com.apple.android.music.T r0 = new com.apple.android.music.T
            r0.<init>()
            java.lang.String r1 = "song-credits-page-lyric"
            r0.p(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.content.Context r2 = r7.context
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 0
            r5 = 0
            r6 = 2131558888(0x7f0d01e8, float:1.8743105E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r6, r4, r5, r3)
            q8.G2 r2 = (p338q8.G2) r2
            android.view.View r2 = r2.f30564d
            java.lang.String r3 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            fb.a r3 = new fb.a
            r4 = 0
            r3.<init>(r7, r8, r4)
            r2.setOnClickListener(r3)
            r1.add(r2)
            r0.t()
            r0.l = r1
            r7.add(r0)
            return
    }

    private static final void buildLyricsButton$lambda$11$lambda$10(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.model.CollectionItemView r1, android.view.View r2) {
            kotlin.jvm.internal.l.d(r2)
            r0.goToStaticLyrics(r2, r1)
            return
    }

    private static final void buildModels$lambda$5$lambda$4(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C3617l1 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            r2 = 0
            if (r3 == 0) goto L6
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto L7
        L6:
            r3 = r2
        L7:
            boolean r4 = r3 instanceof p338q8.Xd
            if (r4 == 0) goto Le
            r2 = r3
            q8.Xd r2 = (p338q8.Xd) r2
        Le:
            if (r2 == 0) goto L1c
            q8.f1 r2 = r2.f71580b0
            android.view.View r2 = r2.f30564d
            fb.e r3 = new fb.e
            r3.<init>(r0, r1)
            r2.setOnClickListener(r3)
        L1c:
            return
    }

    private static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(com.apple.android.music.songcredits.SongCreditsEpoxyController r2, com.apple.android.music.mediaapi.models.MediaEntity r3, android.view.View r4) {
            com.apple.android.music.common.S0 r2 = r2.getMediaEntityController()
            r0 = 0
            r1 = 1
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r3, r0, r1, r0)
            r2.b(r4, r3)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            buildModels$lambda$5$lambda$4$lambda$3$lambda$2(r0, r1, r2)
            return
    }

    private final p338q8.K2 createAudioTraitBinding(int r6, int r7, int r8) {
            r5 = this;
            android.content.Context r0 = r5.context
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            q8.W2 r1 = androidx.databinding.g.f30585b
            r2 = 0
            r3 = 0
            r4 = 2131558890(0x7f0d01ea, float:1.8743109E38)
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r0, r4, r2, r3, r1)
            q8.K2 r0 = (p338q8.K2) r0
            android.content.Context r1 = r5.context
            java.lang.String r6 = r1.getString(r6)
            r0.setTitle(r6)
            android.content.Context r5 = r5.context
            java.lang.String r5 = r5.getString(r7)
            r0.setCaption(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r0.q0(r5)
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.CIRCLE
            r0.o0(r5)
            return r0
    }

    private final java.lang.String createSubtitle(com.apple.android.music.mediaapi.models.internals.Attributes r7) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r7 == 0) goto L10
            java.lang.String r1 = r7.getArtistName()
            if (r1 == 0) goto L10
            r0.add(r1)
        L10:
            if (r7 == 0) goto L1b
            java.lang.String r1 = r7.getAlbumName()
            if (r1 == 0) goto L1b
            r0.add(r1)
        L1b:
            if (r7 == 0) goto L3a
            java.util.Date r7 = r7.getReleaseDate()
            if (r7 == 0) goto L3a
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            r1 = 1
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.text.DateFormat r1 = java.text.DateFormat.getDateInstance(r1, r2)
            java.lang.String r7 = r1.format(r7)
            java.lang.String r1 = "format(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            r0.add(r7)
        L3a:
            android.content.Context r7 = r6.context
            android.content.res.Resources r7 = r7.getResources()
            r1 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r7 = r7.getBoolean(r1)
            android.text.BidiFormatter r7 = android.text.BidiFormatter.getInstance(r7)
            android.content.Context r6 = r6.context
            r1 = 2132017898(0x7f1402ea, float:1.9674087E38)
            java.lang.String r1 = r6.getString(r1)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r6)
            r3 = 0
            r4 = 0
            r2 = 0
            r5 = 62
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            java.lang.String r6 = r7.unicodeWrap(r6)
            java.lang.String r7 = "unicodeWrap(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
    }

    public static /* synthetic */ boolean d(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.String r2, android.view.View r3) {
            boolean r0 = buildCreditArtistSection$lambda$19$lambda$18$lambda$17(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ boolean e(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.String r2, android.view.View r3) {
            boolean r0 = buildCreditArtistSection$lambda$19$lambda$18$lambda$15(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ com.apple.android.music.common.C3492t0 f(com.apple.android.music.songcredits.SongCreditsEpoxyController r0) {
            com.apple.android.music.common.t0 r0 = mediaEntityController_delegate$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ void g(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C3617l1 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$5$lambda$4(r0, r1, r2, r3, r4)
            return
    }

    private final com.apple.android.music.common.S0 getMediaEntityController() {
            r0 = this;
            ai.k r0 = r0.mediaEntityController$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.S0 r0 = (com.apple.android.music.common.S0) r0
            return r0
    }

    private final p122fb.f getMetric() {
            r0 = this;
            ai.k r0 = r0.metric$delegate
            java.lang.Object r0 = r0.getValue()
            fb.f r0 = (p122fb.f) r0
            return r0
    }

    private final void goToStaticLyrics(android.view.View r7, com.apple.android.music.model.CollectionItemView r8) {
            r6 = this;
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r0 = "lyrics_contentitem"
            r2.putSerializable(r0, r8)
            java.lang.String r0 = com.apple.android.music.lyrics.StaticLyricsFragment.f45290H
            r1 = 0
            if (r8 == 0) goto L14
            java.lang.String r8 = r8.getId()
            goto L15
        L14:
            r8 = r1
        L15:
            r2.putString(r0, r8)
            java.lang.String r8 = com.apple.android.music.lyrics.StaticLyricsFragment.f45292M
            r0 = 1
            r2.putBoolean(r8, r0)
            android.content.Context r6 = r6.context
            boolean r8 = r6 instanceof com.apple.android.music.common.MainContentActivity
            if (r8 == 0) goto L35
            com.apple.android.music.common.MainContentActivity r6 = (com.apple.android.music.common.MainContentActivity) r6
            androidx.navigation.fragment.NavHostFragment r6 = r6.b()
            if (r6 == 0) goto L30
            java.lang.String r1 = r6.getTag()
        L30:
            java.lang.String r6 = "pageContext"
            r2.putString(r6, r1)
        L35:
            O4.w r0 = Hj.d.b(r7)
            r3 = 0
            r4 = 0
            r1 = 2131364430(0x7f0a0a4e, float:1.8348697E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void h(com.apple.android.music.songcredits.SongCreditsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildCreditArtistSection$lambda$19$lambda$18$lambda$13(r0, r1, r2, r3)
            return
    }

    private static final com.apple.android.music.common.C3492t0 mediaEntityController_delegate$lambda$0(com.apple.android.music.songcredits.SongCreditsEpoxyController r2) {
            com.apple.android.music.common.t0 r0 = new com.apple.android.music.common.t0
            android.content.Context r2 = r2.context
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    private static final p122fb.f metric_delegate$lambda$1(com.apple.android.music.songcredits.SongCreditsEpoxyController r2) {
            fb.f r0 = new fb.f
            android.content.Context r2 = r2.context
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r2, r1)
            r0.<init>()
            return r0
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.mediaapi.models.MediaEntity r6, com.apple.android.music.mediaapi.models.MediaEntity[] r7) {
            r5 = this;
            java.lang.String r0 = "songCredits"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.l1 r0 = new com.apple.android.music.l1
            r0.<init>()
            java.lang.String r1 = "song-credits-page-header"
            r0.p(r1)
            java.lang.String r1 = r6.getImageUrl()
            r0.t()
            r0.l = r1
            java.lang.String r1 = r6.getArtworkBGColor()
            r0.t()
            r0.f43638x = r1
            java.lang.String r1 = r6.getTitle()
            r0.t()
            r0.f43635H = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r6.getAttributes()
            java.lang.String r1 = r5.createSubtitle(r1)
            r0.t()
            r0.f43636L = r1
            r1 = 2131232650(0x7f08078a, float:1.8081415E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.t()
            r0.f43639y = r1
            com.apple.android.music.collection.mediaapi.fragment.x r1 = new com.apple.android.music.collection.mediaapi.fragment.x
            r1.<init>(r5, r6)
            r0.t()
            r0.f43637k = r1
            r5.add(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            r1 = 0
            if (r0 == 0) goto L62
            java.lang.Boolean r0 = r0.getHasLyrics()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            goto L63
        L62:
            r0 = r1
        L63:
            r2 = 0
            if (r0 == 0) goto L73
            com.apple.android.music.model.CollectionItemView r0 = r6.toCollectionItemView(r2)
            if (r0 == 0) goto L70
            r5.buildLyricsButton(r0)
            goto L73
        L70:
            r6.toString()
        L73:
            if (r7 == 0) goto L84
            int r0 = r7.length
        L76:
            if (r1 >= r0) goto L84
            r3 = r7[r1]
            java.lang.String r4 = r6.getId()
            r5.buildCreditArtistSection(r3, r4)
            int r1 = r1 + 1
            goto L76
        L84:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L8e
            java.lang.Integer r2 = r6.getAudioTraits()
        L8e:
            r5.buildAudioTraitsSection(r2)
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            r0.buildModels2(r1, r2)
            return
    }

    public final com.apple.android.music.common.S0 getViewController(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r1 = this;
            java.lang.String r1 = "ctx"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.music.common.t0 r1 = new com.apple.android.music.common.t0
            r0 = 0
            r1.<init>(r2, r0)
            r1.f41771W = r3
            return r1
    }

    public final void onOptionSelectedToolbar(int r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r2 = this;
            if (r4 == 0) goto L24
            r0 = 2131361917(0x7f0a007d, float:1.83436E38)
            if (r3 != r0) goto L24
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "hide_song_credits"
            r1 = 1
            r3.putBoolean(r0, r1)
            android.content.Context r0 = r2.context
            r1 = 0
            com.apple.android.music.common.S0 r0 = r2.getViewController(r0, r1)
            android.view.View r1 = new android.view.View
            android.content.Context r2 = r2.context
            r1.<init>(r2)
            r2 = 0
            r0.q(r4, r1, r2, r3)
        L24:
            return
    }

    public final void showActionSheet(androidx.fragment.app.ActivityC2871t r3, com.apple.android.music.model.CollectionItemView r4, F9.a r5, boolean r6) {
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "filter"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a
            r0.<init>(r4)
            r1 = 0
            r0.f40750b = r1
            r0.f40751c = r5
            r0.f40755g = r6
            r0.f40753e = r4
            r4 = 1
            r0.f40757i = r4
            r0.f40758j = r4
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r4 = com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.d1(r0)
            com.apple.android.music.common.S0 r2 = r2.getMediaEntityController()
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.android.music.common.BaseViewController"
            kotlin.jvm.internal.l.e(r2, r5)
            com.apple.android.music.common.r r2 = (com.apple.android.music.common.r) r2
            r4.f40740c = r2
            androidx.fragment.app.H r2 = r3.M()
            java.lang.String r3 = "actionsheet"
            r4.show(r2, r3)
            return
    }
}
