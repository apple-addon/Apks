package com.apple.android.music.collection.mediaapi.controller;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.InterfaceC9131C;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.C10560F0;
import com.apple.android.music.C12564k0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.common.recyclerview.Typed5EpoxyController;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p155H4.C1893a;
import p201J9.InterfaceC2854a;
import p282N8.C3932d;
import p579c8.C10150a;
import p658gc.C18715d;
import p792o7.ViewOnClickListenerC21083a;
import p828q7.AbstractC21860d;
import p828q7.C21861e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 62B\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\u000278B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0016\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"JY\u0010(\u001a\u00020\u00152\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LJ9/a;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "viewCallback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;)V", "items", "", "sectionTitle", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "sectionId", "plEditSession", "", "buildTrackSwoosh", "(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V", LookupType.ITEM, "", "isItemAvailable", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)Z", "addLibraryLinkItemView", "()V", "Lcom/apple/android/music/library/model/LibrarySections;", "section", "title", "addLibrarySectionsLinks", "(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V", "suggestedSongs", "favoriteTracks", "recentlyPlayedTracks", "replayedTracks", "addMusicSession", "buildModels", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LN8/d;", "impressionLogger", "LN8/d;", "", "peek", "I", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AddMusicSuggestionsEpoxyController extends Typed5EpoxyController<List<? extends MediaEntity>, List<? extends MediaEntity>, List<? extends MediaEntity>, List<? extends MediaEntity>, InterfaceC2854a> {
    public static final int $stable = 8;
    private static final String TAG = C19965G.f64588a.mo26494b(AddMusicSuggestionsEpoxyController.class).mo26515i();
    private static final int TRACK_SWOOSH_COLUMNS_ON_SCREEN = 1;
    private static final int TRACK_SWOOSH_ROWS_ON_SCREEN = 4;
    private MediaEntity currentlyPreviewingSuggestedItem;
    private C3932d impressionLogger;
    private final Context mCtx;
    private final AddMusicSuggestionsViewModel mViewModel;
    private final int peek;
    private final InterfaceC10675a viewCallback;
    private final InterfaceC9131C viewLifecycleOwner;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC10675a {
        void addTrackToEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, int i10);

        Boolean isItemInSession(MediaEntity mediaEntity);

        void navigateToUserLibrarySections(int i10, String str);

        void playPausePreview(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName);

        void removeTrackFromEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, int i10);
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10677c extends C10150a {
        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10678d implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {
        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final /* bridge */ /* synthetic */ void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10679e implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {
        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final /* bridge */ /* synthetic */ void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AddMusicSuggestionsEpoxyController(Context mCtx, AddMusicSuggestionsViewModel mViewModel, InterfaceC9131C viewLifecycleOwner, InterfaceC10675a viewCallback) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(mViewModel, "mViewModel");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(viewCallback, "viewCallback");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.viewCallback = viewCallback;
        this.peek = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    private final void addLibraryLinkItemView() {
        if (!this.mViewModel.getIsArtistSectionEmpty() || !this.mViewModel.getIsAlbumsSectionEmpty() || !this.mViewModel.getIsSongsSectionEmpty() || !this.mViewModel.getIsPlaylistSectionEmpty() || !this.mViewModel.getIsRecentlyAddedSectionEmpty()) {
            C10560F0 c10560f0 = new C10560F0();
            c10560f0.m14988p("extra:header:library");
            c10560f0.m15212O(new SpannableString(this.mCtx.getString(R.string.setting_library)));
            c10560f0.m15211N(false);
            Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
            c10560f0.m14991t();
            c10560f0.f38581M = fValueOf;
            add(c10560f0);
        }
        if (!this.mViewModel.getIsArtistSectionEmpty()) {
            LibrarySections librarySections = LibrarySections.ARTISTS;
            String string = this.mCtx.getString(R.string.artists);
            C19981l.m26524f(string, "getString(...)");
            addLibrarySectionsLinks(librarySections, string);
        }
        if (!this.mViewModel.getIsAlbumsSectionEmpty()) {
            LibrarySections librarySections2 = LibrarySections.ALBUMS;
            String string2 = this.mCtx.getString(R.string.albums);
            C19981l.m26524f(string2, "getString(...)");
            addLibrarySectionsLinks(librarySections2, string2);
        }
        if (!this.mViewModel.getIsSongsSectionEmpty()) {
            LibrarySections librarySections3 = LibrarySections.SONGS;
            String string3 = this.mCtx.getString(R.string.songs);
            C19981l.m26524f(string3, "getString(...)");
            addLibrarySectionsLinks(librarySections3, string3);
        }
        if (!this.mViewModel.getIsPlaylistSectionEmpty()) {
            LibrarySections librarySections4 = LibrarySections.PLAYLISTS;
            String string4 = this.mCtx.getString(R.string.playlist);
            C19981l.m26524f(string4, "getString(...)");
            addLibrarySectionsLinks(librarySections4, string4);
        }
        if (this.mViewModel.getIsRecentlyAddedSectionEmpty()) {
            return;
        }
        LibrarySections librarySections5 = LibrarySections.RECENTLY_ADDED;
        String string5 = this.mCtx.getString(R.string.recently_added);
        C19981l.m26524f(string5, "getString(...)");
        addLibrarySectionsLinks(librarySections5, string5);
    }

    private final void addLibrarySectionsLinks(final LibrarySections section, final String title) {
        C12564k0 c12564k0 = new C12564k0();
        c12564k0.m14988p(section.getPosition() + "-" + section.name());
        c12564k0.m14991t();
        c12564k0.f44820l = section;
        c12564k0.m14991t();
        c12564k0.f44822y = false;
        Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
        c12564k0.m14991t();
        c12564k0.f44816L = fValueOf;
        InterfaceC10419e0 interfaceC10419e0 = new InterfaceC10419e0() { // from class: o7.d
            @Override // com.airbnb.epoxy.InterfaceC10419e0
            /* JADX INFO: renamed from: i */
            public final void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
                AddMusicSuggestionsEpoxyController.addLibrarySectionsLinks$lambda$20$lambda$19(this.f68628a, section, title, (C12564k0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
            }
        };
        c12564k0.m14991t();
        c12564k0.f44817M = new ViewOnClickListenerC10448q0(interfaceC10419e0);
        add(c12564k0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLibrarySectionsLinks$lambda$20$lambda$19(AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, LibrarySections librarySections, String str, C12564k0 c12564k0, AbstractC10432l.a aVar, View view, int i10) {
        addMusicSuggestionsEpoxyController.viewCallback.navigateToUserLibrarySections(librarySections.getPosition(), str);
    }

    private final void buildTrackSwoosh(List<? extends MediaEntity> items, String sectionTitle, final PlaylistSuggestionData.SuggestedSongsSourceName sectionId, InterfaceC2854a plEditSession) {
        Float downloadProgress;
        Float previewProgress;
        Long durationInMillis;
        Boolean boolIsPlaying;
        String artistName;
        String name;
        final String lowerCase = sectionId.name().toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) C1710a.m2906t(lowerCase.charAt(0)));
            String strSubstring = lowerCase.substring(1);
            C19981l.m26524f(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            lowerCase = sb2.toString();
        }
        C10560F0 c10560f0 = new C10560F0();
        c10560f0.m14988p("extra:header:" + sectionTitle);
        c10560f0.m15212O(new SpannableString(sectionTitle));
        c10560f0.m15211N(false);
        Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
        c10560f0.m14991t();
        c10560f0.f38581M = fValueOf;
        add(c10560f0);
        C10677c c10677c = new C10677c();
        c10677c.m14988p("element:" + sectionTitle + ":carousel");
        c10677c.m14682D(4);
        c10677c.m14685G(1.0f);
        int dimensionPixelSize = this.mCtx.getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal);
        int dimensionPixelSize2 = this.mCtx.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
        int i10 = dimensionPixelSize - dimensionPixelSize2;
        boolean z10 = this.mCtx.getResources().getBoolean(R.bool.isrtl);
        c10677c.m14690L(this.peek + dimensionPixelSize2);
        c10677c.m14689K(new Carousel.C10380b(i10, 0, !z10 ? dimensionPixelSize : i10, this.mCtx.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
        c10677c.m14686H(new C10678d());
        c10677c.m14688J(new C10679e());
        Object[] array = items.toArray(new MediaEntity[0]);
        ArrayList arrayList = new ArrayList();
        int length = array.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i12 + 1;
            final MediaEntity mediaEntity = (MediaEntity) array[i11];
            InterfaceC9131C interfaceC9131C = this.viewLifecycleOwner;
            C21861e c21861e = new C21861e(mediaEntity);
            c21861e.f37199l = interfaceC9131C;
            c21861e.m14988p(sectionTitle + mediaEntity.getId() + i12);
            Attributes attributes = mediaEntity.getAttributes();
            if (attributes != null && (name = attributes.getName()) != null) {
                c21861e.m14991t();
                c21861e.f71150M = name;
            }
            Attributes attributes2 = mediaEntity.getAttributes();
            if (attributes2 != null && (artistName = attributes2.getArtistName()) != null) {
                c21861e.m14991t();
                c21861e.f71151Q = artistName;
            }
            Attributes attributes3 = mediaEntity.getAttributes();
            String contentRating = attributes3 != null ? attributes3.getContentRating() : null;
            boolean z11 = contentRating == null || contentRating.length() == 0;
            c21861e.m14991t();
            c21861e.f71154V = !z11;
            Attributes attributes4 = mediaEntity.getAttributes();
            if (attributes4 != null && (boolIsPlaying = attributes4.getIsPlaying()) != null) {
                boolean zBooleanValue = boolIsPlaying.booleanValue();
                c21861e.m14991t();
                c21861e.f71153U = zBooleanValue;
            }
            c21861e.m14991t();
            c21861e.f71155W = true;
            boolean zIsItemAvailable = isItemAvailable(mediaEntity, plEditSession);
            c21861e.m14991t();
            c21861e.f71157Y = zIsItemAvailable;
            Attributes attributes5 = mediaEntity.getAttributes();
            if (attributes5 != null && (durationInMillis = attributes5.getDurationInMillis()) != null) {
                String strM15433d = C10746b.c.m15433d(durationInMillis.longValue());
                c21861e.m14991t();
                c21861e.f71152T = strM15433d;
            }
            Boolean boolIsItemInSession = this.viewCallback.isItemInSession(mediaEntity);
            Boolean bool = Boolean.TRUE;
            boolean zM26521c = C19981l.m26521c(boolIsItemInSession, bool);
            c21861e.m14991t();
            c21861e.f71156X = zM26521c;
            c21861e.m28550R(100);
            Attributes attributes6 = mediaEntity.getAttributes();
            boolean zM26521c2 = attributes6 != null ? C19981l.m26521c(attributes6.getIsPreviewPlaying(), bool) : false;
            c21861e.m14991t();
            c21861e.f71162d0 = zM26521c2;
            Attributes attributes7 = mediaEntity.getAttributes();
            if (attributes7 != null && (previewProgress = attributes7.getPreviewProgress()) != null) {
                float fFloatValue = previewProgress.floatValue();
                c21861e.m14991t();
                c21861e.f71163e0 = fFloatValue;
            }
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                Attributes attributes8 = mediaEntity.getAttributes();
                if (attributes8 != null && (downloadProgress = attributes8.getDownloadProgress()) != null) {
                    float fFloatValue2 = downloadProgress.floatValue();
                    c21861e.m14991t();
                    c21861e.f71161c0 = fFloatValue2;
                }
            } else {
                Attributes attributes9 = mediaEntity.getAttributes();
                if (attributes9 != null) {
                    attributes9.setDownloadProgress(Float.valueOf(0.0f));
                }
            }
            PlaylistSuggestionData suggestedSongsImpressionData = this.mViewModel.getSuggestionsDataImpressions();
            if (suggestedSongsImpressionData != null) {
                suggestedSongsImpressionData.addOfferedSuggestion(mediaEntity, true, false, sectionId.getTitle());
            }
            InterfaceC10411b0<C21861e, AbstractC21860d.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: o7.e
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i14) {
                    AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(this.f68634a, mediaEntity, sectionId, lowerCase, (C21861e) abstractC10469w, (AbstractC21860d.a) obj, i14);
                }
            };
            c21861e.m14991t();
            c21861e.f71195m0 = interfaceC10411b0;
            C1893a c1893a = new C1893a();
            c21861e.m14991t();
            c21861e.f71196n0 = c1893a;
            arrayList.add(c21861e);
            i11++;
            i12 = i13;
        }
        c10677c.m14684F(arrayList);
        add(c10677c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(final AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, final MediaEntity mediaEntity, final PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, final String str, C21861e c21861e, AbstractC21860d.a aVar, final int i10) {
        View viewM28549k = aVar.m28549k();
        viewM28549k.setPaddingRelative(0, viewM28549k.getPaddingTop(), viewM28549k.getPaddingEnd(), viewM28549k.getPaddingBottom());
        aVar.m28547i().setOnClickListener(new ViewOnClickListenerC21083a());
        aVar.m28542d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                AddMusicSuggestionsEpoxyController.m15268x18e53c3d(this.f68613a, mediaEntity, suggestedSongsSourceName, i10, str, compoundButton, z10);
            }
        });
        aVar.m28549k().setOnClickListener(new View.OnClickListener() { // from class: o7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMusicSuggestionsEpoxyController.m15266x3c24a9b(this.f68621a, mediaEntity, suggestedSongsSourceName, str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10 */
    public static final void m15266x3c24a9b(AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, String str, View view) {
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = addMusicSuggestionsEpoxyController.mCtx;
        c18715dM24829d.getClass();
        if (C18715d.m24831f(context)) {
            if (!C19981l.m26521c(addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem, mediaEntity)) {
                MediaEntity mediaEntity3 = addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem;
                if (((mediaEntity3 == null || (attributes2 = mediaEntity3.getAttributes()) == null) ? false : C19981l.m26521c(attributes2.getIsPreviewPlaying(), Boolean.TRUE)) && (mediaEntity2 = addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                    attributes.setPreviewPlaying(Boolean.FALSE);
                }
            }
            addMusicSuggestionsEpoxyController.viewCallback.playPausePreview(mediaEntity, suggestedSongsSourceName);
            Context context2 = addMusicSuggestionsEpoxyController.mCtx;
            CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
            Attributes attributes4 = mediaEntity.getAttributes();
            EnumC13331b.m16911R(context2, collectionItemView$default, str, attributes4 != null ? C19981l.m26521c(attributes4.getIsPreviewPlaying(), Boolean.TRUE) : false ? ClickEvent.ClickActionType.PREVIEW : ClickEvent.ClickActionType.PAUSE, null);
            addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem = mediaEntity;
            return;
        }
        addMusicSuggestionsEpoxyController.viewCallback.playPausePreview(mediaEntity, suggestedSongsSourceName);
        Attributes attributes5 = mediaEntity.getAttributes();
        if (attributes5 != null) {
            attributes5.setPreviewPlaying(Boolean.FALSE);
        }
        if (!C19981l.m26521c(addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem, mediaEntity)) {
            MediaEntity mediaEntity4 = addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem;
            if (mediaEntity4 != null && (attributes3 = mediaEntity4.getAttributes()) != null) {
                attributes3.setPreviewPlaying(Boolean.FALSE);
            }
            C18715d c18715dM24829d2 = C18715d.m24829d();
            Context context3 = addMusicSuggestionsEpoxyController.mCtx;
            c18715dM24829d2.getClass();
            C18715d.m24834i(context3);
        }
        addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$9 */
    public static final void m15268x18e53c3d(AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, int i10, String str, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            addMusicSuggestionsEpoxyController.viewCallback.addTrackToEditSession(mediaEntity, suggestedSongsSourceName, i10);
            EnumC13331b.m16911R(addMusicSuggestionsEpoxyController.mCtx, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), str, ClickEvent.ClickActionType.ADD, addMusicSuggestionsEpoxyController.mViewModel.getPlaylistItemId());
        } else {
            addMusicSuggestionsEpoxyController.viewCallback.removeTrackFromEditSession(mediaEntity, suggestedSongsSourceName, i10);
            EnumC13331b.m16911R(addMusicSuggestionsEpoxyController.mCtx, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), str, ClickEvent.ClickActionType.DELETE, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(C21861e c21861e, AbstractC21860d.a aVar) {
        View viewM28549k = aVar.m28549k();
        viewM28549k.setPaddingRelative(aVar.f71174b, viewM28549k.getPaddingTop(), viewM28549k.getPaddingEnd(), viewM28549k.getPaddingBottom());
    }

    private final boolean isItemAvailable(MediaEntity item, InterfaceC2854a plEditSession) {
        Integer endPointType;
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            itemLibraryAttributes.getEndPointType();
        }
        if (plEditSession == null || !plEditSession.mo3665C()) {
            return item.isAvailable();
        }
        if (!item.isAvailable()) {
            return false;
        }
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes2 = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : null;
        return itemLibraryAttributes2 == null || (endPointType = itemLibraryAttributes2.getEndPointType()) == null || endPointType.intValue() != 2;
    }

    @Override // com.apple.android.music.common.recyclerview.Typed5EpoxyController
    public void buildModels(List<? extends MediaEntity> suggestedSongs, List<? extends MediaEntity> favoriteTracks, List<? extends MediaEntity> recentlyPlayedTracks, List<? extends MediaEntity> replayedTracks, InterfaceC2854a addMusicSession) {
        addLibraryLinkItemView();
        List<? extends MediaEntity> list = suggestedSongs;
        if (list != null && !list.isEmpty()) {
            String string = this.mCtx.getString(R.string.suggested_songs_section_title);
            C19981l.m26524f(string, "getString(...)");
            buildTrackSwoosh(suggestedSongs, string, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED, addMusicSession);
        }
        List<? extends MediaEntity> list2 = favoriteTracks;
        if (list2 != null && !list2.isEmpty()) {
            String string2 = this.mCtx.getString(R.string.recently_favoratied_section_title);
            C19981l.m26524f(string2, "getString(...)");
            buildTrackSwoosh(favoriteTracks, string2, PlaylistSuggestionData.SuggestedSongsSourceName.FAVORITED, addMusicSession);
        }
        List<? extends MediaEntity> list3 = replayedTracks;
        if (list3 != null && !list3.isEmpty()) {
            String string3 = this.mCtx.getString(R.string.replay_tracks_songs_section_title);
            C19981l.m26524f(string3, "getString(...)");
            buildTrackSwoosh(replayedTracks, string3, PlaylistSuggestionData.SuggestedSongsSourceName.REPLAY, addMusicSession);
        }
        List<? extends MediaEntity> list4 = recentlyPlayedTracks;
        if (list4 == null || list4.isEmpty()) {
            return;
        }
        if (list2 == null || list2.isEmpty() || list3 == null || list3.isEmpty()) {
            String string4 = this.mCtx.getString(R.string.recently_played);
            C19981l.m26524f(string4, "getString(...)");
            buildTrackSwoosh(recentlyPlayedTracks, string4, PlaylistSuggestionData.SuggestedSongsSourceName.RECENTLY_PLAYED, addMusicSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$8 */
    public static final void m15267x18e53c3c(View view) {
    }
}
