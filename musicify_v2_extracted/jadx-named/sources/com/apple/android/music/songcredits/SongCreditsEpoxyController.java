package com.apple.android.music.songcredits;

import ai.C8535l;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.text.BidiFormatter;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.navigation.fragment.NavHostFragment;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C10593T;
import com.apple.android.music.C12568l1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C11035x;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import com.apple.android.music.mediaapi.models.CreditArtist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0100f;
import p032Ba.C0278A;
import p118F9.C1355a;
import p118F9.C1361g;
import p169Hj.C2038d;
import p262M9.C3671p;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p640fb.C18443f;
import p640fb.ViewOnClickListenerC18438a;
import p640fb.ViewOnClickListenerC18439b;
import p829q8.AbstractC21974G2;
import p829q8.AbstractC22042K2;
import p829q8.AbstractC22273Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 H2\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00030\u0001:\u0001IB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003H\u0014¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b,\u0010-J/\u00105\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010\u000f2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u0002092\u0006\u00107\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u001b\u0010B\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010F¨\u0006J"}, m26487d2 = {"Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "Landroid/content/Context;", "context", "LN8/q;", "metricProvider", "<init>", "(Landroid/content/Context;LN8/q;)V", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "createSubtitle", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;", "Lcom/apple/android/music/model/CollectionItemView;", "songCredits", "", "buildLyricsButton", "(Lcom/apple/android/music/model/CollectionItemView;)V", "creditSection", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, "buildCreditArtistSection", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V", "Landroid/view/View;", "view", "sourceItem", "goToStaticLyrics", "(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V", "", "audioTraits", "buildAudioTraitsSection", "(Ljava/lang/Integer;)V", "titleRes", "captionRes", "drawableRes", "Lq8/K2;", "createAudioTraitBinding", "(III)Lq8/K2;", "creditsSections", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "id", "data", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/fragment/app/t;", "activity", LookupType.ITEM, "LF9/a;", "filter", "", "libraryMode", "showActionSheet", "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V", "ctx", "parent", "Lcom/apple/android/music/common/S0;", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "Landroid/content/Context;", "LN8/q;", "mediaEntityController$delegate", "Lai/k;", "getMediaEntityController", "()Lcom/apple/android/music/common/S0;", "mediaEntityController", "Lfb/f;", "metric$delegate", "getMetric", "()Lfb/f;", "metric", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SongCreditsEpoxyController extends Typed2EpoxyController<MediaEntity, MediaEntity[]> {
    public static final int $stable = 8;
    private static final C15305a Companion = new C15305a();
    private static final String TAG = "SongCreditsEpoxyController";
    private final Context context;

    /* JADX INFO: renamed from: mediaEntityController$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaEntityController;

    /* JADX INFO: renamed from: metric$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k metric;
    private final InterfaceC3945q metricProvider;

    /* JADX INFO: renamed from: com.apple.android.music.songcredits.SongCreditsEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15305a {
    }

    public SongCreditsEpoxyController(Context context, InterfaceC3945q metricProvider) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(metricProvider, "metricProvider");
        this.context = context;
        this.metricProvider = metricProvider;
        this.mediaEntityController = C8535l.m11031b(new C0100f(this, 12));
        this.metric = C8535l.m11031b(new C0278A(this, 9));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0073  */
    /* JADX WARN: Code duplicated, block: B:12:0x008d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0095  */
    private final void buildAudioTraitsSection(Integer audioTraits) {
        C10593T c10593t = new C10593T();
        c10593t.m14988p("credit section: audio quality");
        String string = this.context.getString(R.string.audio_quality_section_title);
        c10593t.m14991t();
        c10593t.f39362k = string;
        ArrayList arrayList = new ArrayList();
        C10076o.m14389s(arrayList);
        int i10 = 0;
        if (!AudioDeviceCapabilities.m19267a(audioTraits, AudioCapability.DolbyAtmos)) {
            if (AudioDeviceCapabilities.m19267a(audioTraits, AudioCapability.Surround)) {
                AbstractC22042K2 abstractC22042K2CreateAudioTraitBinding = createAudioTraitBinding(R.string.product_header_dolby_surround_title, R.string.product_header_dolby_surround_source_message, R.drawable.songcredits_dolby);
                abstractC22042K2CreateAudioTraitBinding.mo28666r0(0);
                View view = abstractC22042K2CreateAudioTraitBinding.f31017d;
                C19981l.m26524f(view, "getRoot(...)");
                arrayList.add(view);
            }
            if (AudioDeviceCapabilities.m19267a(audioTraits, AudioCapability.HiResLossless)) {
                AbstractC22042K2 abstractC22042K2CreateAudioTraitBinding2 = createAudioTraitBinding(R.string.player_hi_res_lossless_indicator, R.string.product_header_hi_res_lossless_source_message_for_credit, R.drawable.songcredits_lossless);
                abstractC22042K2CreateAudioTraitBinding2.mo28666r0(Integer.valueOf(i10));
                View view2 = abstractC22042K2CreateAudioTraitBinding2.f31017d;
                C19981l.m26524f(view2, "getRoot(...)");
                arrayList.add(view2);
            } else if (AudioDeviceCapabilities.m19267a(audioTraits, AudioCapability.Lossless)) {
                AbstractC22042K2 abstractC22042K2CreateAudioTraitBinding3 = createAudioTraitBinding(R.string.player_lossless_indicator, R.string.product_header_lossless_source_message_for_credits, R.drawable.songcredits_lossless);
                abstractC22042K2CreateAudioTraitBinding3.mo28666r0(Integer.valueOf(i10));
                View view3 = abstractC22042K2CreateAudioTraitBinding3.f31017d;
                C19981l.m26524f(view3, "getRoot(...)");
                arrayList.add(view3);
            }
            c10593t.m14991t();
            c10593t.f39363l = arrayList;
            add(c10593t);
        }
        AbstractC22042K2 abstractC22042K2CreateAudioTraitBinding4 = createAudioTraitBinding(R.string.product_header_dolby_atmos_title, R.string.product_header_dolby_atmos_source_message, R.drawable.songcredits_dolby);
        abstractC22042K2CreateAudioTraitBinding4.mo28666r0(0);
        View view4 = abstractC22042K2CreateAudioTraitBinding4.f31017d;
        C19981l.m26524f(view4, "getRoot(...)");
        arrayList.add(view4);
        i10 = 1;
        if (AudioDeviceCapabilities.m19267a(audioTraits, AudioCapability.HiResLossless)) {
            AbstractC22042K2 abstractC22042K2CreateAudioTraitBinding5 = createAudioTraitBinding(R.string.player_hi_res_lossless_indicator, R.string.product_header_hi_res_lossless_source_message_for_credit, R.drawable.songcredits_lossless);
            abstractC22042K2CreateAudioTraitBinding5.mo28666r0(Integer.valueOf(i10));
            View view5 = abstractC22042K2CreateAudioTraitBinding5.f31017d;
            C19981l.m26524f(view5, "getRoot(...)");
            arrayList.add(view5);
        } else if (AudioDeviceCapabilities.m19267a(audioTraits, AudioCapability.Lossless)) {
            AbstractC22042K2 abstractC22042K2CreateAudioTraitBinding6 = createAudioTraitBinding(R.string.player_lossless_indicator, R.string.product_header_lossless_source_message_for_credits, R.drawable.songcredits_lossless);
            abstractC22042K2CreateAudioTraitBinding6.mo28666r0(Integer.valueOf(i10));
            View view6 = abstractC22042K2CreateAudioTraitBinding6.f31017d;
            C19981l.m26524f(view6, "getRoot(...)");
            arrayList.add(view6);
        }
        c10593t.m14991t();
        c10593t.f39363l = arrayList;
        add(c10593t);
    }

    private final void buildCreditArtistSection(MediaEntity creditSection, final String songId) {
        String[] roleNames;
        Relationship relationship;
        MediaEntity[] entities;
        Title title;
        Relationship relationship2;
        Map<String, Relationship> relationships = creditSection.getRelationships();
        MediaEntity[] entities2 = (relationships == null || (relationship2 = relationships.get(Relationship.CREDIT_ARTISTS_RELATIONSHIP_KEY)) == null) ? null : relationship2.getEntities();
        if (entities2 == null || entities2.length == 0) {
            return;
        }
        C10593T c10593t = new C10593T();
        c10593t.m14988p("credit-section:" + creditSection.getId());
        String title2 = creditSection.getTitle();
        if (title2 == null) {
            Attributes attributes = creditSection.getAttributes();
            title2 = (attributes == null || (title = attributes.getTitle()) == null) ? null : title.getStringForDisplay();
        }
        c10593t.m14991t();
        c10593t.f39362k = title2;
        ArrayList arrayList = new ArrayList();
        int length = entities2.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            final MediaEntity mediaEntity = entities2[i10];
            int i12 = i11 + 1;
            Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
            final MediaEntity mediaEntity2 = (relationships2 == null || (relationship = relationships2.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
            boolean z10 = mediaEntity2 != null;
            if (mediaEntity2 != null) {
                mediaEntity2.setAttributes(mediaEntity.getAttributes());
            }
            MediaEntity[] mediaEntityArr = entities2;
            AbstractC22042K2 abstractC22042K2 = (AbstractC22042K2) C8878g.m11715d(LayoutInflater.from(this.context), R.layout.credits_section_item, null, false, C8878g.f31039b);
            abstractC22042K2.setTitle(mediaEntity.getTitle());
            CreditArtist creditArtist = mediaEntity instanceof CreditArtist ? (CreditArtist) mediaEntity : null;
            abstractC22042K2.setCaption((creditArtist == null || (roleNames = creditArtist.getRoleNames()) == null) ? null : C10075n.m14368b0(roleNames, ", ", null, null, null, 62));
            abstractC22042K2.setImageUrl(mediaEntity.getImageUrl());
            abstractC22042K2.mo28666r0(Integer.valueOf(i11));
            abstractC22042K2.mo28663o0(EnumC12444i0.CIRCLE);
            abstractC22042K2.mo28664p0(z10);
            abstractC22042K2.mo28665q0(Integer.valueOf(R.drawable.songcredits_monogram_person));
            View view = abstractC22042K2.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            if (z10) {
                view.setOnClickListener(new ViewOnClickListenerC18439b(this, mediaEntity2, i11, 0));
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: fb.c
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return SongCreditsEpoxyController.buildCreditArtistSection$lambda$19$lambda$18$lambda$15(this.f59620a, mediaEntity2, songId, view2);
                    }
                });
            } else {
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: fb.d
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return SongCreditsEpoxyController.buildCreditArtistSection$lambda$19$lambda$18$lambda$17(this.f59623a, mediaEntity, songId, view2);
                    }
                });
            }
            arrayList.add(view);
            C3932d metricImpressionLogger = this.metricProvider.getF27290a();
            if (metricImpressionLogger != null) {
                C18443f metric = getMetric();
                String title3 = creditSection.getTitle();
                metric.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList(1);
                String targetName = ClickEvent.ClickTargetType.shelf.getTargetName();
                C3931c c3931c = new C3931c();
                new ArrayList();
                c3931c.f13379a = title3;
                c3931c.f13380b = 0;
                c3931c.f13381c = targetName;
                c3931c.f13382d = null;
                c3931c.f13383e = 0;
                c3931c.f13384f = arrayList2;
                c3931c.f13385g = null;
                c3931c.f13387i = null;
                c3931c.f13388j = null;
                c3931c.f13392n = title3;
                c3931c.f13393o = null;
                c3931c.f13389k = arrayList3;
                c3931c.f13394p = null;
                c3931c.f13395q = null;
                c3931c.f13396r = false;
                c3931c.f13397s = false;
                c3931c.f13390l = null;
                c3931c.f13391m = null;
                c3931c.f13386h = null;
                c3931c.f13398t = null;
                metricImpressionLogger.m6035h(c3931c, "0");
            }
            i10++;
            i11 = i12;
            entities2 = mediaEntityArr;
        }
        c10593t.m14991t();
        c10593t.f39363l = arrayList;
        add(c10593t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCreditArtistSection$lambda$19$lambda$18$lambda$13(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.button);
        songCreditsEpoxyController.getMediaEntityController().mo2737z(i10, view, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildCreditArtistSection$lambda$19$lambda$18$lambda$15(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, String str, View view) {
        Context context = songCreditsEpoxyController.context;
        C19981l.m26523e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Bundle bundleM2291d = C1361g.m2291d("CREDITS_SONG_ID_KEY", str);
        Unit unit = Unit.f64582a;
        songCreditsEpoxyController.showActionSheet((ActivityC9033t) context, mediaEntity.toCollectionItemView(bundleM2291d), new C1355a(new C1355a.b()), false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildCreditArtistSection$lambda$19$lambda$18$lambda$17(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, String str, View view) {
        Context context = songCreditsEpoxyController.context;
        C19981l.m26523e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Bundle bundleM2291d = C1361g.m2291d("CREDITS_SONG_ID_KEY", str);
        Unit unit = Unit.f64582a;
        songCreditsEpoxyController.showActionSheet((ActivityC9033t) context, mediaEntity.toCollectionItemView(bundleM2291d), new C1355a(new C1355a.b()), false);
        return true;
    }

    private final void buildLyricsButton(CollectionItemView songCredits) {
        C10593T c10593t = new C10593T();
        c10593t.m14988p("song-credits-page-lyric");
        ArrayList arrayList = new ArrayList();
        View view = ((AbstractC21974G2) C8878g.m11715d(LayoutInflater.from(this.context), R.layout.credits_lyrics_button, null, false, C8878g.f31039b)).f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        view.setOnClickListener(new ViewOnClickListenerC18438a(this, songCredits, 0));
        arrayList.add(view);
        c10593t.m14991t();
        c10593t.f39363l = arrayList;
        add(c10593t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildLyricsButton$lambda$11$lambda$10(SongCreditsEpoxyController songCreditsEpoxyController, CollectionItemView collectionItemView, View view) {
        C19981l.m26522d(view);
        songCreditsEpoxyController.goToStaticLyrics(view, collectionItemView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(final SongCreditsEpoxyController songCreditsEpoxyController, final MediaEntity mediaEntity, C12568l1 c12568l1, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22273Xd abstractC22273Xd = viewDataBinding instanceof AbstractC22273Xd ? (AbstractC22273Xd) viewDataBinding : null;
        if (abstractC22273Xd != null) {
            abstractC22273Xd.f73288b0.f31017d.setOnClickListener(new View.OnClickListener() { // from class: fb.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SongCreditsEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$2(this.f59626a, mediaEntity, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, View view) {
        songCreditsEpoxyController.getMediaEntityController().mo15840b(view, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null));
    }

    private final AbstractC22042K2 createAudioTraitBinding(int titleRes, int captionRes, int drawableRes) {
        AbstractC22042K2 abstractC22042K2 = (AbstractC22042K2) C8878g.m11715d(LayoutInflater.from(this.context), R.layout.credits_section_item, null, false, C8878g.f31039b);
        abstractC22042K2.setTitle(this.context.getString(titleRes));
        abstractC22042K2.setCaption(this.context.getString(captionRes));
        abstractC22042K2.mo28665q0(Integer.valueOf(drawableRes));
        abstractC22042K2.mo28663o0(EnumC12444i0.CIRCLE);
        return abstractC22042K2;
    }

    private final String createSubtitle(Attributes attributes) {
        Date releaseDate;
        String albumName;
        String artistName;
        ArrayList arrayList = new ArrayList();
        if (attributes != null && (artistName = attributes.getArtistName()) != null) {
            arrayList.add(artistName);
        }
        if (attributes != null && (albumName = attributes.getAlbumName()) != null) {
            arrayList.add(albumName);
        }
        if (attributes != null && (releaseDate = attributes.getReleaseDate()) != null) {
            C15564i c15564i = C15564i.f52666a;
            String str = DateFormat.getDateInstance(1, Locale.getDefault()).format(releaseDate);
            C19981l.m26524f(str, "format(...)");
            arrayList.add(str);
        }
        BidiFormatter bidiFormatter = BidiFormatter.getInstance(this.context.getResources().getBoolean(R.bool.isrtl));
        String string = this.context.getString(R.string.center_dot);
        C19981l.m26524f(string, "getString(...)");
        String strUnicodeWrap = bidiFormatter.unicodeWrap(C10083v.m14454j0(arrayList, string, null, null, null, 62));
        C19981l.m26524f(strUnicodeWrap, "unicodeWrap(...)");
        return strUnicodeWrap;
    }

    private final InterfaceC11585S0 getMediaEntityController() {
        return (InterfaceC11585S0) this.mediaEntityController.getValue();
    }

    private final C18443f getMetric() {
        return (C18443f) this.metric.getValue();
    }

    private final void goToStaticLyrics(View view, CollectionItemView sourceItem) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("lyrics_contentitem", sourceItem);
        bundle.putString(StaticLyricsFragment.f46524H, sourceItem != null ? sourceItem.getId() : null);
        bundle.putBoolean(StaticLyricsFragment.f46526M, true);
        Context context = this.context;
        if (context instanceof MainContentActivity) {
            NavHostFragment navHostFragmentMo5700b = ((MainContentActivity) context).mo5700b();
            bundle.putString(Event.PAGE_CONTEXT, navHostFragmentMo5700b != null ? navHostFragmentMo5700b.getTag() : null);
        }
        C3671p.m5699p(C2038d.m3383b(view), R.id.static_lyrics_fragment, bundle, null, null, 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C11950t0 mediaEntityController_delegate$lambda$0(SongCreditsEpoxyController songCreditsEpoxyController) {
        return new C11950t0(songCreditsEpoxyController.context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C18443f metric_delegate$lambda$1(SongCreditsEpoxyController songCreditsEpoxyController) {
        Context context = songCreditsEpoxyController.context;
        C19981l.m26525g(context, "context");
        return new C18443f();
    }

    public final InterfaceC11585S0 getViewController(Context ctx, MediaEntity parent) {
        C19981l.m26525g(ctx, "ctx");
        C11950t0 c11950t0 = new C11950t0(ctx, null);
        c11950t0.f42965W = parent;
        return c11950t0;
    }

    public final void onOptionSelectedToolbar(int id2, MediaEntity data) {
        if (data == null || id2 != R.id.action_more) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("hide_song_credits", true);
        getViewController(this.context, null).mo2721q(data, new View(this.context), 0, bundle);
    }

    public final void showActionSheet(ActivityC9033t activity, CollectionItemView item, C1355a filter, boolean libraryMode) {
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(filter, "filter");
        ActionSheetDialogFragment.C11604a c11604a = new ActionSheetDialogFragment.C11604a(item);
        c11604a.f41940b = false;
        c11604a.f41941c = filter;
        c11604a.f41945g = libraryMode;
        c11604a.f41943e = item;
        c11604a.f41947i = true;
        c11604a.f41948j = true;
        ActionSheetDialogFragment actionSheetDialogFragmentM15886d1 = ActionSheetDialogFragment.m15886d1(c11604a);
        InterfaceC11571R0 mediaEntityController = getMediaEntityController();
        C19981l.m26523e(mediaEntityController, "null cannot be cast to non-null type com.apple.android.music.common.BaseViewController");
        actionSheetDialogFragmentM15886d1.f41929c = (C11931r) mediaEntityController;
        actionSheetDialogFragmentM15886d1.show(activity.m12337M(), "actionsheet");
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(MediaEntity songCredits, MediaEntity[] creditsSections) {
        C19981l.m26525g(songCredits, "songCredits");
        C12568l1 c12568l1 = new C12568l1();
        c12568l1.m14988p("song-credits-page-header");
        String imageUrl = songCredits.getImageUrl();
        c12568l1.m14991t();
        c12568l1.f44862l = imageUrl;
        String artworkBGColor = songCredits.getArtworkBGColor();
        c12568l1.m14991t();
        c12568l1.f44863x = artworkBGColor;
        String title = songCredits.getTitle();
        c12568l1.m14991t();
        c12568l1.f44859H = title;
        String strCreateSubtitle = createSubtitle(songCredits.getAttributes());
        c12568l1.m14991t();
        c12568l1.f44860L = strCreateSubtitle;
        Integer numValueOf = Integer.valueOf(R.drawable.placeholder_music_default_artwork);
        c12568l1.m14991t();
        c12568l1.f44864y = numValueOf;
        C11035x c11035x = new C11035x(this, songCredits);
        c12568l1.m14991t();
        c12568l1.f44861k = c11035x;
        add(c12568l1);
        Attributes attributes = songCredits.getAttributes();
        if (attributes != null ? C19981l.m26521c(attributes.getHasLyrics(), Boolean.TRUE) : false) {
            CollectionItemView collectionItemView = songCredits.toCollectionItemView(null);
            if (collectionItemView != null) {
                buildLyricsButton(collectionItemView);
            } else {
                songCredits.toString();
            }
        }
        if (creditsSections != null) {
            for (MediaEntity mediaEntity : creditsSections) {
                buildCreditArtistSection(mediaEntity, songCredits.getId());
            }
        }
        Attributes attributes2 = songCredits.getAttributes();
        buildAudioTraitsSection(attributes2 != null ? attributes2.getAudioTraits() : null);
    }
}
