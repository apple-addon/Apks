package com.apple.android.music.songcredits;

import Aa.f;
import Ba.A;
import M9.p;
import N8.c;
import N8.d;
import N8.q;
import android.content.Context;
import android.os.Bundle;
import android.text.BidiFormatter;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.fragment.app.ActivityC2871t;
import androidx.navigation.fragment.NavHostFragment;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C3617l1;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.T;
import com.apple.android.music.collection.mediaapi.fragment.C3332x;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.S0;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.r;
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
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p020ai.k;
import p042bi.n;
import p042bi.o;
import p042bi.v;
import p122fb.b;
import p338q8.G2;
import p338q8.K2;
import p338q8.Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 H2\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00030\u0001:\u0001IB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0003H\u0014¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b,\u0010-J/\u00105\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010\u000f2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u0002092\u0006\u00107\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u001b\u0010B\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "Landroid/content/Context;", "context", "LN8/q;", "metricProvider", "<init>", "(Landroid/content/Context;LN8/q;)V", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "createSubtitle", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;", "Lcom/apple/android/music/model/CollectionItemView;", "songCredits", "", "buildLyricsButton", "(Lcom/apple/android/music/model/CollectionItemView;)V", "creditSection", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, "buildCreditArtistSection", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V", "Landroid/view/View;", "view", "sourceItem", "goToStaticLyrics", "(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V", "", "audioTraits", "buildAudioTraitsSection", "(Ljava/lang/Integer;)V", "titleRes", "captionRes", "drawableRes", "Lq8/K2;", "createAudioTraitBinding", "(III)Lq8/K2;", "creditsSections", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "id", "data", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/fragment/app/t;", "activity", LookupType.ITEM, "LF9/a;", "filter", "", "libraryMode", "showActionSheet", "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V", "ctx", "parent", "Lcom/apple/android/music/common/S0;", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "Landroid/content/Context;", "LN8/q;", "mediaEntityController$delegate", "Lai/k;", "getMediaEntityController", "()Lcom/apple/android/music/common/S0;", "mediaEntityController", "Lfb/f;", "metric$delegate", "getMetric", "()Lfb/f;", "metric", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsEpoxyController extends Typed2EpoxyController<MediaEntity, MediaEntity[]> {
    public static final int $stable = 8;
    private static final a Companion = new a();
    private static final String TAG = "SongCreditsEpoxyController";
    private final Context context;

    /* JADX INFO: renamed from: mediaEntityController$delegate, reason: from kotlin metadata */
    private final k mediaEntityController;

    /* JADX INFO: renamed from: metric$delegate, reason: from kotlin metadata */
    private final k metric;
    private final q metricProvider;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public SongCreditsEpoxyController(Context context, q metricProvider) {
        l.g(context, "context");
        l.g(metricProvider, "metricProvider");
        this.context = context;
        this.metricProvider = metricProvider;
        this.mediaEntityController = p020ai.l.b(new f(this, 12));
        this.metric = p020ai.l.b(new A(this, 9));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0073  */
    /* JADX WARN: Code duplicated, block: B:12:0x008d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0095  */
    private final void buildAudioTraitsSection(Integer audioTraits) {
        T t9 = new T();
        t9.p("credit section: audio quality");
        String string = this.context.getString(R.string.audio_quality_section_title);
        t9.t();
        t9.f38208k = string;
        ArrayList arrayList = new ArrayList();
        o.s(arrayList);
        int i10 = 0;
        if (!AudioDeviceCapabilities.a(audioTraits, AudioCapability.DolbyAtmos)) {
            if (AudioDeviceCapabilities.a(audioTraits, AudioCapability.Surround)) {
                K2 k2CreateAudioTraitBinding = createAudioTraitBinding(R.string.product_header_dolby_surround_title, R.string.product_header_dolby_surround_source_message, R.drawable.songcredits_dolby);
                k2CreateAudioTraitBinding.r0(0);
                View view = k2CreateAudioTraitBinding.f30564d;
                l.f(view, "getRoot(...)");
                arrayList.add(view);
            }
            if (AudioDeviceCapabilities.a(audioTraits, AudioCapability.HiResLossless)) {
                K2 k2CreateAudioTraitBinding2 = createAudioTraitBinding(R.string.player_hi_res_lossless_indicator, R.string.product_header_hi_res_lossless_source_message_for_credit, R.drawable.songcredits_lossless);
                k2CreateAudioTraitBinding2.r0(Integer.valueOf(i10));
                View view2 = k2CreateAudioTraitBinding2.f30564d;
                l.f(view2, "getRoot(...)");
                arrayList.add(view2);
            } else if (AudioDeviceCapabilities.a(audioTraits, AudioCapability.Lossless)) {
                K2 k2CreateAudioTraitBinding3 = createAudioTraitBinding(R.string.player_lossless_indicator, R.string.product_header_lossless_source_message_for_credits, R.drawable.songcredits_lossless);
                k2CreateAudioTraitBinding3.r0(Integer.valueOf(i10));
                View view3 = k2CreateAudioTraitBinding3.f30564d;
                l.f(view3, "getRoot(...)");
                arrayList.add(view3);
            }
            t9.t();
            t9.l = arrayList;
            add(t9);
        }
        K2 k2CreateAudioTraitBinding4 = createAudioTraitBinding(R.string.product_header_dolby_atmos_title, R.string.product_header_dolby_atmos_source_message, R.drawable.songcredits_dolby);
        k2CreateAudioTraitBinding4.r0(0);
        View view4 = k2CreateAudioTraitBinding4.f30564d;
        l.f(view4, "getRoot(...)");
        arrayList.add(view4);
        i10 = 1;
        if (AudioDeviceCapabilities.a(audioTraits, AudioCapability.HiResLossless)) {
            K2 k2CreateAudioTraitBinding5 = createAudioTraitBinding(R.string.player_hi_res_lossless_indicator, R.string.product_header_hi_res_lossless_source_message_for_credit, R.drawable.songcredits_lossless);
            k2CreateAudioTraitBinding5.r0(Integer.valueOf(i10));
            View view5 = k2CreateAudioTraitBinding5.f30564d;
            l.f(view5, "getRoot(...)");
            arrayList.add(view5);
        } else if (AudioDeviceCapabilities.a(audioTraits, AudioCapability.Lossless)) {
            K2 k2CreateAudioTraitBinding6 = createAudioTraitBinding(R.string.player_lossless_indicator, R.string.product_header_lossless_source_message_for_credits, R.drawable.songcredits_lossless);
            k2CreateAudioTraitBinding6.r0(Integer.valueOf(i10));
            View view6 = k2CreateAudioTraitBinding6.f30564d;
            l.f(view6, "getRoot(...)");
            arrayList.add(view6);
        }
        t9.t();
        t9.l = arrayList;
        add(t9);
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
        T t9 = new T();
        t9.p("credit-section:" + creditSection.getId());
        String title2 = creditSection.getTitle();
        if (title2 == null) {
            Attributes attributes = creditSection.getAttributes();
            title2 = (attributes == null || (title = attributes.getTitle()) == null) ? null : title.getStringForDisplay();
        }
        t9.t();
        t9.f38208k = title2;
        ArrayList arrayList = new ArrayList();
        int length = entities2.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            final MediaEntity mediaEntity = entities2[i10];
            int i12 = i11 + 1;
            Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
            final MediaEntity mediaEntity2 = (relationships2 == null || (relationship = relationships2.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) n.S(entities);
            boolean z10 = mediaEntity2 != null;
            if (mediaEntity2 != null) {
                mediaEntity2.setAttributes(mediaEntity.getAttributes());
            }
            MediaEntity[] mediaEntityArr = entities2;
            K2 k10 = (K2) g.d(LayoutInflater.from(this.context), R.layout.credits_section_item, null, false, g.f30585b);
            k10.setTitle(mediaEntity.getTitle());
            CreditArtist creditArtist = mediaEntity instanceof CreditArtist ? (CreditArtist) mediaEntity : null;
            k10.setCaption((creditArtist == null || (roleNames = creditArtist.getRoleNames()) == null) ? null : n.b0(roleNames, ", ", null, null, null, 62));
            k10.setImageUrl(mediaEntity.getImageUrl());
            k10.r0(Integer.valueOf(i11));
            k10.o0(EnumC3607i0.CIRCLE);
            k10.p0(z10);
            k10.q0(Integer.valueOf(R.drawable.songcredits_monogram_person));
            View view = k10.f30564d;
            l.f(view, "getRoot(...)");
            if (z10) {
                view.setOnClickListener(new b(this, mediaEntity2, i11, 0));
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: fb.c
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return SongCreditsEpoxyController.buildCreditArtistSection$lambda$19$lambda$18$lambda$15(this.f58075a, mediaEntity2, songId, view2);
                    }
                });
            } else {
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: fb.d
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return SongCreditsEpoxyController.buildCreditArtistSection$lambda$19$lambda$18$lambda$17(this.f58078a, mediaEntity, songId, view2);
                    }
                });
            }
            arrayList.add(view);
            d metricImpressionLogger = this.metricProvider.getF26924a();
            if (metricImpressionLogger != null) {
                p122fb.f metric = getMetric();
                String title3 = creditSection.getTitle();
                metric.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList(1);
                String targetName = ClickEvent.ClickTargetType.shelf.getTargetName();
                c cVar = new c();
                new ArrayList();
                cVar.f13212a = title3;
                cVar.f13213b = 0;
                cVar.f13214c = targetName;
                cVar.f13215d = null;
                cVar.f13216e = 0;
                cVar.f13217f = arrayList2;
                cVar.f13218g = null;
                cVar.f13220i = null;
                cVar.f13221j = null;
                cVar.f13224n = title3;
                cVar.f13225o = null;
                cVar.f13222k = arrayList3;
                cVar.f13226p = null;
                cVar.f13227q = null;
                cVar.f13228r = false;
                cVar.f13229s = false;
                cVar.l = null;
                cVar.f13223m = null;
                cVar.f13219h = null;
                cVar.f13230t = null;
                metricImpressionLogger.h(cVar, "0");
            }
            i10++;
            i11 = i12;
            entities2 = mediaEntityArr;
        }
        t9.t();
        t9.l = arrayList;
        add(t9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCreditArtistSection$lambda$19$lambda$18$lambda$13(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.button);
        songCreditsEpoxyController.getMediaEntityController().z(i10, view, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildCreditArtistSection$lambda$19$lambda$18$lambda$15(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, String str, View view) {
        Context context = songCreditsEpoxyController.context;
        l.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Bundle bundleD = F9.g.d("CREDITS_SONG_ID_KEY", str);
        Unit unit = Unit.f62964a;
        songCreditsEpoxyController.showActionSheet((ActivityC2871t) context, mediaEntity.toCollectionItemView(bundleD), new F9.a(new F9.a.b()), false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildCreditArtistSection$lambda$19$lambda$18$lambda$17(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, String str, View view) {
        Context context = songCreditsEpoxyController.context;
        l.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Bundle bundleD = F9.g.d("CREDITS_SONG_ID_KEY", str);
        Unit unit = Unit.f62964a;
        songCreditsEpoxyController.showActionSheet((ActivityC2871t) context, mediaEntity.toCollectionItemView(bundleD), new F9.a(new F9.a.b()), false);
        return true;
    }

    private final void buildLyricsButton(CollectionItemView songCredits) {
        T t9 = new T();
        t9.p("song-credits-page-lyric");
        ArrayList arrayList = new ArrayList();
        View view = ((G2) g.d(LayoutInflater.from(this.context), R.layout.credits_lyrics_button, null, false, g.f30585b)).f30564d;
        l.f(view, "getRoot(...)");
        view.setOnClickListener(new p122fb.a(this, songCredits, 0));
        arrayList.add(view);
        t9.t();
        t9.l = arrayList;
        add(t9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildLyricsButton$lambda$11$lambda$10(SongCreditsEpoxyController songCreditsEpoxyController, CollectionItemView collectionItemView, View view) {
        l.d(view);
        songCreditsEpoxyController.goToStaticLyrics(view, collectionItemView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(final SongCreditsEpoxyController songCreditsEpoxyController, final MediaEntity mediaEntity, C3617l1 c3617l1, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Xd xd2 = viewDataBinding instanceof Xd ? (Xd) viewDataBinding : null;
        if (xd2 != null) {
            xd2.f71580b0.f30564d.setOnClickListener(new View.OnClickListener() { // from class: fb.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SongCreditsEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$2(this.f58081a, mediaEntity, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity, View view) {
        songCreditsEpoxyController.getMediaEntityController().b(view, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null));
    }

    private final K2 createAudioTraitBinding(int titleRes, int captionRes, int drawableRes) {
        K2 k10 = (K2) g.d(LayoutInflater.from(this.context), R.layout.credits_section_item, null, false, g.f30585b);
        k10.setTitle(this.context.getString(titleRes));
        k10.setCaption(this.context.getString(captionRes));
        k10.q0(Integer.valueOf(drawableRes));
        k10.o0(EnumC3607i0.CIRCLE);
        return k10;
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
            C4153i c4153i = C4153i.f51285a;
            String str = DateFormat.getDateInstance(1, Locale.getDefault()).format(releaseDate);
            l.f(str, "format(...)");
            arrayList.add(str);
        }
        BidiFormatter bidiFormatter = BidiFormatter.getInstance(this.context.getResources().getBoolean(R.bool.isrtl));
        String string = this.context.getString(R.string.center_dot);
        l.f(string, "getString(...)");
        String strUnicodeWrap = bidiFormatter.unicodeWrap(v.j0(arrayList, string, null, null, null, 62));
        l.f(strUnicodeWrap, "unicodeWrap(...)");
        return strUnicodeWrap;
    }

    private final S0 getMediaEntityController() {
        return (S0) this.mediaEntityController.getValue();
    }

    private final p122fb.f getMetric() {
        return (p122fb.f) this.metric.getValue();
    }

    private final void goToStaticLyrics(View view, CollectionItemView sourceItem) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("lyrics_contentitem", sourceItem);
        bundle.putString(StaticLyricsFragment.f45290H, sourceItem != null ? sourceItem.getId() : null);
        bundle.putBoolean(StaticLyricsFragment.f45292M, true);
        Context context = this.context;
        if (context instanceof MainContentActivity) {
            NavHostFragment navHostFragmentB = ((MainContentActivity) context).b();
            bundle.putString(Event.PAGE_CONTEXT, navHostFragmentB != null ? navHostFragmentB.getTag() : null);
        }
        p.p(Hj.d.b(view), R.id.static_lyrics_fragment, bundle, null, null, 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3492t0 mediaEntityController_delegate$lambda$0(SongCreditsEpoxyController songCreditsEpoxyController) {
        return new C3492t0(songCreditsEpoxyController.context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p122fb.f metric_delegate$lambda$1(SongCreditsEpoxyController songCreditsEpoxyController) {
        Context context = songCreditsEpoxyController.context;
        l.g(context, "context");
        return new p122fb.f();
    }

    public final S0 getViewController(Context ctx, MediaEntity parent) {
        l.g(ctx, "ctx");
        C3492t0 c3492t0 = new C3492t0(ctx, null);
        c3492t0.f41771W = parent;
        return c3492t0;
    }

    public final void onOptionSelectedToolbar(int id2, MediaEntity data) {
        if (data == null || id2 != R.id.action_more) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("hide_song_credits", true);
        getViewController(this.context, null).q(data, new View(this.context), 0, bundle);
    }

    public final void showActionSheet(ActivityC2871t activity, CollectionItemView item, F9.a filter, boolean libraryMode) {
        l.g(activity, "activity");
        l.g(filter, "filter");
        ActionSheetDialogFragment.a aVar = new ActionSheetDialogFragment.a(item);
        aVar.f40750b = false;
        aVar.f40751c = filter;
        aVar.f40755g = libraryMode;
        aVar.f40753e = item;
        aVar.f40757i = true;
        aVar.f40758j = true;
        ActionSheetDialogFragment actionSheetDialogFragmentD1 = ActionSheetDialogFragment.d1(aVar);
        R0 mediaEntityController = getMediaEntityController();
        l.e(mediaEntityController, "null cannot be cast to non-null type com.apple.android.music.common.BaseViewController");
        actionSheetDialogFragmentD1.f40740c = (r) mediaEntityController;
        actionSheetDialogFragmentD1.show(activity.M(), "actionsheet");
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(MediaEntity songCredits, MediaEntity[] creditsSections) {
        l.g(songCredits, "songCredits");
        C3617l1 c3617l1 = new C3617l1();
        c3617l1.p("song-credits-page-header");
        String imageUrl = songCredits.getImageUrl();
        c3617l1.t();
        c3617l1.l = imageUrl;
        String artworkBGColor = songCredits.getArtworkBGColor();
        c3617l1.t();
        c3617l1.f43638x = artworkBGColor;
        String title = songCredits.getTitle();
        c3617l1.t();
        c3617l1.f43635H = title;
        String strCreateSubtitle = createSubtitle(songCredits.getAttributes());
        c3617l1.t();
        c3617l1.f43636L = strCreateSubtitle;
        Integer numValueOf = Integer.valueOf(R.drawable.placeholder_music_default_artwork);
        c3617l1.t();
        c3617l1.f43639y = numValueOf;
        C3332x c3332x = new C3332x(this, songCredits);
        c3617l1.t();
        c3617l1.f43637k = c3332x;
        add(c3617l1);
        Attributes attributes = songCredits.getAttributes();
        if (attributes != null ? l.c(attributes.getHasLyrics(), Boolean.TRUE) : false) {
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
