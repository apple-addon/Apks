package com.apple.android.music.collection.mediaapi.controller;

import Gj.C1149a;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.C;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.e0;
import com.airbnb.epoxy.i0;
import com.airbnb.epoxy.q0;
import com.apple.android.music.C3613k0;
import com.apple.android.music.F0;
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
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p297o7.ViewOnClickListenerC5591a;
import p337q7.d;
import p337q7.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 62B\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\u000278B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0016\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"JY\u0010(\u001a\u00020\u00152\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LJ9/a;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "viewCallback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;)V", "items", "", "sectionTitle", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "sectionId", "plEditSession", "", "buildTrackSwoosh", "(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V", LookupType.ITEM, "", "isItemAvailable", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)Z", "addLibraryLinkItemView", "()V", "Lcom/apple/android/music/library/model/LibrarySections;", "section", "title", "addLibrarySectionsLinks", "(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V", "suggestedSongs", "favoriteTracks", "recentlyPlayedTracks", "replayedTracks", "addMusicSession", "buildModels", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LN8/d;", "impressionLogger", "LN8/d;", "", "peek", "I", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMusicSuggestionsEpoxyController extends Typed5EpoxyController<List<? extends MediaEntity>, List<? extends MediaEntity>, List<? extends MediaEntity>, List<? extends MediaEntity>, J9.a> {
    public static final int $stable = 8;
    private static final String TAG = G.f62970a.b(AddMusicSuggestionsEpoxyController.class).i();
    private static final int TRACK_SWOOSH_COLUMNS_ON_SCREEN = 1;
    private static final int TRACK_SWOOSH_ROWS_ON_SCREEN = 4;
    private MediaEntity currentlyPreviewingSuggestedItem;
    private N8.d impressionLogger;
    private final Context mCtx;
    private final AddMusicSuggestionsViewModel mViewModel;
    private final int peek;
    private final a viewCallback;
    private final C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void addTrackToEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, int i10);

        Boolean isItemInSession(MediaEntity mediaEntity);

        void navigateToUserLibrarySections(int i10, String str);

        void playPausePreview(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName);

        void removeTrackFromEditSession(MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p054c8.a {
        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            l.g(view, "view");
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            l.g(view, "view");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements b0<p054c8.a, AbsolutePeekCarousel> {
        @Override // com.airbnb.epoxy.b0
        public final /* bridge */ /* synthetic */ void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements i0<p054c8.a, AbsolutePeekCarousel> {
        @Override // com.airbnb.epoxy.i0
        public final /* bridge */ /* synthetic */ void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AddMusicSuggestionsEpoxyController(Context mCtx, AddMusicSuggestionsViewModel mViewModel, C viewLifecycleOwner, a viewCallback) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        l.g(mCtx, "mCtx");
        l.g(mViewModel, "mViewModel");
        l.g(viewLifecycleOwner, "viewLifecycleOwner");
        l.g(viewCallback, "viewCallback");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.viewCallback = viewCallback;
        this.peek = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    private final void addLibraryLinkItemView() {
        if (!this.mViewModel.getIsArtistSectionEmpty() || !this.mViewModel.getIsAlbumsSectionEmpty() || !this.mViewModel.getIsSongsSectionEmpty() || !this.mViewModel.getIsPlaylistSectionEmpty() || !this.mViewModel.getIsRecentlyAddedSectionEmpty()) {
            F0 f10 = new F0();
            f10.p("extra:header:library");
            f10.O(new SpannableString(this.mCtx.getString(R.string.setting_library)));
            f10.N(false);
            Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
            f10.t();
            f10.f37976M = fValueOf;
            add(f10);
        }
        if (!this.mViewModel.getIsArtistSectionEmpty()) {
            LibrarySections librarySections = LibrarySections.ARTISTS;
            String string = this.mCtx.getString(R.string.artists);
            l.f(string, "getString(...)");
            addLibrarySectionsLinks(librarySections, string);
        }
        if (!this.mViewModel.getIsAlbumsSectionEmpty()) {
            LibrarySections librarySections2 = LibrarySections.ALBUMS;
            String string2 = this.mCtx.getString(R.string.albums);
            l.f(string2, "getString(...)");
            addLibrarySectionsLinks(librarySections2, string2);
        }
        if (!this.mViewModel.getIsSongsSectionEmpty()) {
            LibrarySections librarySections3 = LibrarySections.SONGS;
            String string3 = this.mCtx.getString(R.string.songs);
            l.f(string3, "getString(...)");
            addLibrarySectionsLinks(librarySections3, string3);
        }
        if (!this.mViewModel.getIsPlaylistSectionEmpty()) {
            LibrarySections librarySections4 = LibrarySections.PLAYLISTS;
            String string4 = this.mCtx.getString(R.string.playlist);
            l.f(string4, "getString(...)");
            addLibrarySectionsLinks(librarySections4, string4);
        }
        if (this.mViewModel.getIsRecentlyAddedSectionEmpty()) {
            return;
        }
        LibrarySections librarySections5 = LibrarySections.RECENTLY_ADDED;
        String string5 = this.mCtx.getString(R.string.recently_added);
        l.f(string5, "getString(...)");
        addLibrarySectionsLinks(librarySections5, string5);
    }

    private final void addLibrarySectionsLinks(final LibrarySections section, final String title) {
        C3613k0 c3613k0 = new C3613k0();
        c3613k0.p(section.getPosition() + "-" + section.name());
        c3613k0.t();
        c3613k0.l = section;
        c3613k0.t();
        c3613k0.f43601y = false;
        Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
        c3613k0.t();
        c3613k0.f43596L = fValueOf;
        e0 e0Var = new e0() { // from class: o7.d
            @Override // com.airbnb.epoxy.e0
            public final void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
                AddMusicSuggestionsEpoxyController.addLibrarySectionsLinks$lambda$20$lambda$19(this.f66954a, section, title, (C3613k0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
            }
        };
        c3613k0.t();
        c3613k0.f43597M = new q0(e0Var);
        add(c3613k0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLibrarySectionsLinks$lambda$20$lambda$19(AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, LibrarySections librarySections, String str, C3613k0 c3613k0, AbstractC3235l.a aVar, View view, int i10) {
        addMusicSuggestionsEpoxyController.viewCallback.navigateToUserLibrarySections(librarySections.getPosition(), str);
    }

    private final void buildTrackSwoosh(List<? extends MediaEntity> items, String sectionTitle, final PlaylistSuggestionData.SuggestedSongsSourceName sectionId, J9.a plEditSession) {
        Float downloadProgress;
        Float previewProgress;
        Long durationInMillis;
        Boolean boolIsPlaying;
        String artistName;
        String name;
        final String lowerCase = sectionId.name().toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) C1149a.t(lowerCase.charAt(0)));
            String strSubstring = lowerCase.substring(1);
            l.f(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            lowerCase = sb2.toString();
        }
        F0 f10 = new F0();
        f10.p("extra:header:" + sectionTitle);
        f10.O(new SpannableString(sectionTitle));
        f10.N(false);
        Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
        f10.t();
        f10.f37976M = fValueOf;
        add(f10);
        c cVar = new c();
        cVar.p("element:" + sectionTitle + ":carousel");
        cVar.D(4);
        cVar.G(1.0f);
        int dimensionPixelSize = this.mCtx.getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal);
        int dimensionPixelSize2 = this.mCtx.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
        int i10 = dimensionPixelSize - dimensionPixelSize2;
        boolean z10 = this.mCtx.getResources().getBoolean(R.bool.isrtl);
        cVar.L(this.peek + dimensionPixelSize2);
        cVar.K(new Carousel.b(i10, 0, !z10 ? dimensionPixelSize : i10, this.mCtx.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
        cVar.H(new d());
        cVar.J(new e());
        Object[] array = items.toArray(new MediaEntity[0]);
        ArrayList arrayList = new ArrayList();
        int length = array.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i12 + 1;
            final MediaEntity mediaEntity = (MediaEntity) array[i11];
            C c10 = this.viewLifecycleOwner;
            p337q7.e eVar = new p337q7.e(mediaEntity);
            eVar.l = c10;
            eVar.p(sectionTitle + mediaEntity.getId() + i12);
            Attributes attributes = mediaEntity.getAttributes();
            if (attributes != null && (name = attributes.getName()) != null) {
                eVar.t();
                eVar.f69443M = name;
            }
            Attributes attributes2 = mediaEntity.getAttributes();
            if (attributes2 != null && (artistName = attributes2.getArtistName()) != null) {
                eVar.t();
                eVar.f69444Q = artistName;
            }
            Attributes attributes3 = mediaEntity.getAttributes();
            String contentRating = attributes3 != null ? attributes3.getContentRating() : null;
            boolean z11 = contentRating == null || contentRating.length() == 0;
            eVar.t();
            eVar.f69447V = !z11;
            Attributes attributes4 = mediaEntity.getAttributes();
            if (attributes4 != null && (boolIsPlaying = attributes4.getIsPlaying()) != null) {
                boolean zBooleanValue = boolIsPlaying.booleanValue();
                eVar.t();
                eVar.f69446U = zBooleanValue;
            }
            eVar.t();
            eVar.f69448W = true;
            boolean zIsItemAvailable = isItemAvailable(mediaEntity, plEditSession);
            eVar.t();
            eVar.f69450Y = zIsItemAvailable;
            Attributes attributes5 = mediaEntity.getAttributes();
            if (attributes5 != null && (durationInMillis = attributes5.getDurationInMillis()) != null) {
                String strD = b.c.d(durationInMillis.longValue());
                eVar.t();
                eVar.f69445T = strD;
            }
            Boolean boolIsItemInSession = this.viewCallback.isItemInSession(mediaEntity);
            Boolean bool = Boolean.TRUE;
            boolean zC = l.c(boolIsItemInSession, bool);
            eVar.t();
            eVar.f69449X = zC;
            eVar.R(100);
            Attributes attributes6 = mediaEntity.getAttributes();
            boolean zC2 = attributes6 != null ? l.c(attributes6.getIsPreviewPlaying(), bool) : false;
            eVar.t();
            eVar.f69455d0 = zC2;
            Attributes attributes7 = mediaEntity.getAttributes();
            if (attributes7 != null && (previewProgress = attributes7.getPreviewProgress()) != null) {
                float fFloatValue = previewProgress.floatValue();
                eVar.t();
                eVar.f69456e0 = fFloatValue;
            }
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                Attributes attributes8 = mediaEntity.getAttributes();
                if (attributes8 != null && (downloadProgress = attributes8.getDownloadProgress()) != null) {
                    float fFloatValue2 = downloadProgress.floatValue();
                    eVar.t();
                    eVar.f69454c0 = fFloatValue2;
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
            b0<p337q7.e, q7.d.a> b0Var = new b0() { // from class: o7.e
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i14) {
                    AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(this.f66960a, mediaEntity, sectionId, lowerCase, (e) abstractC3245w, (d.a) obj, i14);
                }
            };
            eVar.t();
            eVar.f69487m0 = b0Var;
            H4.a aVar = new H4.a();
            eVar.t();
            eVar.f69488n0 = aVar;
            arrayList.add(eVar);
            i11++;
            i12 = i13;
        }
        cVar.F(arrayList);
        add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(final AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, final MediaEntity mediaEntity, final PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, final String str, p337q7.e eVar, q7.d.a aVar, final int i10) {
        View viewK = aVar.k();
        viewK.setPaddingRelative(0, viewK.getPaddingTop(), viewK.getPaddingEnd(), viewK.getPaddingBottom());
        aVar.i().setOnClickListener(new ViewOnClickListenerC5591a());
        aVar.d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$9(this.f66939a, mediaEntity, suggestedSongsSourceName, i10, str, compoundButton, z10);
            }
        });
        aVar.k().setOnClickListener(new View.OnClickListener() { // from class: o7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMusicSuggestionsEpoxyController.buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10(this.f66947a, mediaEntity, suggestedSongsSourceName, str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10(AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, String str, View view) {
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        p144gc.d dVarD = p144gc.d.d();
        Context context = addMusicSuggestionsEpoxyController.mCtx;
        dVarD.getClass();
        if (p144gc.d.f(context)) {
            if (!l.c(addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem, mediaEntity)) {
                MediaEntity mediaEntity3 = addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem;
                if (((mediaEntity3 == null || (attributes2 = mediaEntity3.getAttributes()) == null) ? false : l.c(attributes2.getIsPreviewPlaying(), Boolean.TRUE)) && (mediaEntity2 = addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                    attributes.setPreviewPlaying(Boolean.FALSE);
                }
            }
            addMusicSuggestionsEpoxyController.viewCallback.playPausePreview(mediaEntity, suggestedSongsSourceName);
            Context context2 = addMusicSuggestionsEpoxyController.mCtx;
            CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
            Attributes attributes4 = mediaEntity.getAttributes();
            com.apple.android.music.metrics.b.R(context2, collectionItemView$default, str, attributes4 != null ? l.c(attributes4.getIsPreviewPlaying(), Boolean.TRUE) : false ? ClickEvent.ClickActionType.PREVIEW : ClickEvent.ClickActionType.PAUSE, null);
            addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem = mediaEntity;
            return;
        }
        addMusicSuggestionsEpoxyController.viewCallback.playPausePreview(mediaEntity, suggestedSongsSourceName);
        Attributes attributes5 = mediaEntity.getAttributes();
        if (attributes5 != null) {
            attributes5.setPreviewPlaying(Boolean.FALSE);
        }
        if (!l.c(addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem, mediaEntity)) {
            MediaEntity mediaEntity4 = addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem;
            if (mediaEntity4 != null && (attributes3 = mediaEntity4.getAttributes()) != null) {
                attributes3.setPreviewPlaying(Boolean.FALSE);
            }
            p144gc.d dVarD2 = p144gc.d.d();
            Context context3 = addMusicSuggestionsEpoxyController.mCtx;
            dVarD2.getClass();
            p144gc.d.i(context3);
        }
        addMusicSuggestionsEpoxyController.currentlyPreviewingSuggestedItem = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$9(AddMusicSuggestionsEpoxyController addMusicSuggestionsEpoxyController, MediaEntity mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName suggestedSongsSourceName, int i10, String str, CompoundButton compoundButton, boolean z10) {
        l.g(compoundButton, "<unused var>");
        if (z10) {
            addMusicSuggestionsEpoxyController.viewCallback.addTrackToEditSession(mediaEntity, suggestedSongsSourceName, i10);
            com.apple.android.music.metrics.b.R(addMusicSuggestionsEpoxyController.mCtx, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), str, ClickEvent.ClickActionType.ADD, addMusicSuggestionsEpoxyController.mViewModel.getPlaylistItemId());
        } else {
            addMusicSuggestionsEpoxyController.viewCallback.removeTrackFromEditSession(mediaEntity, suggestedSongsSourceName, i10);
            com.apple.android.music.metrics.b.R(addMusicSuggestionsEpoxyController.mCtx, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), str, ClickEvent.ClickActionType.DELETE, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(p337q7.e eVar, q7.d.a aVar) {
        View viewK = aVar.k();
        viewK.setPaddingRelative(aVar.f69467b, viewK.getPaddingTop(), viewK.getPaddingEnd(), viewK.getPaddingBottom());
    }

    private final boolean isItemAvailable(MediaEntity item, J9.a plEditSession) {
        Integer endPointType;
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            itemLibraryAttributes.getEndPointType();
        }
        if (plEditSession == null || !plEditSession.C()) {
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
    public void buildModels(List<? extends MediaEntity> suggestedSongs, List<? extends MediaEntity> favoriteTracks, List<? extends MediaEntity> recentlyPlayedTracks, List<? extends MediaEntity> replayedTracks, J9.a addMusicSession) {
        addLibraryLinkItemView();
        List<? extends MediaEntity> list = suggestedSongs;
        if (list != null && !list.isEmpty()) {
            String string = this.mCtx.getString(R.string.suggested_songs_section_title);
            l.f(string, "getString(...)");
            buildTrackSwoosh(suggestedSongs, string, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED, addMusicSession);
        }
        List<? extends MediaEntity> list2 = favoriteTracks;
        if (list2 != null && !list2.isEmpty()) {
            String string2 = this.mCtx.getString(R.string.recently_favoratied_section_title);
            l.f(string2, "getString(...)");
            buildTrackSwoosh(favoriteTracks, string2, PlaylistSuggestionData.SuggestedSongsSourceName.FAVORITED, addMusicSession);
        }
        List<? extends MediaEntity> list3 = replayedTracks;
        if (list3 != null && !list3.isEmpty()) {
            String string3 = this.mCtx.getString(R.string.replay_tracks_songs_section_title);
            l.f(string3, "getString(...)");
            buildTrackSwoosh(replayedTracks, string3, PlaylistSuggestionData.SuggestedSongsSourceName.REPLAY, addMusicSession);
        }
        List<? extends MediaEntity> list4 = recentlyPlayedTracks;
        if (list4 == null || list4.isEmpty()) {
            return;
        }
        if (list2 == null || list2.isEmpty() || list3 == null || list3.isEmpty()) {
            String string4 = this.mCtx.getString(R.string.recently_played);
            l.f(string4, "getString(...)");
            buildTrackSwoosh(recentlyPlayedTracks, string4, PlaylistSuggestionData.SuggestedSongsSourceName.RECENTLY_PLAYED, addMusicSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$8(View view) {
    }
}
