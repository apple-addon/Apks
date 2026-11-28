package com.apple.android.music.applecurator;

import J4.N3;
import X8.o0;
import Xa.b;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.Carousel;
import com.apple.android.music.C3256c0;
import com.apple.android.music.C3572d0;
import com.apple.android.music.C3615l;
import com.apple.android.music.C3616l0;
import com.apple.android.music.C3774m;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.applecurator.AppleCuratorEpoxyController;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.S0;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Editor;
import com.apple.android.music.utils.C4175t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p179i7.e;
import p338q8.H7;
import p338q8.O7;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u0011J]\u0010%\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2(\u0010$\u001a$\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010#0\"0\u001d\u0018\u00010!H\u0014¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b'\u0010(J[\u0010,\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00122(\u0010$\u001a$\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010#0\"0\u001d\u0018\u00010!2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0014H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00162\u0006\u0010.\u001a\u00020)2\b\u0010\u001e\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u00103\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00106\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u0014\u0010;\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00104¨\u0006>"}, d2 = {"Lcom/apple/android/music/applecurator/AppleCuratorEpoxyController;", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "Landroid/content/Context;", "context", "LXa/b;", "socialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "getHeaderArtwork", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;", "", "shouldShowSingleColumnExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Z", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "element", "Lcom/apple/android/music/common/S0;", "viewController", "", "buildSingleColumnExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V", "paragraph", "addAboutSection", "(Ljava/lang/String;)V", "shouldShowArtworkCover", "", "data", "LX8/o0;", "extras", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V", "addHeader", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V", "", "index", "viewCtrl", "buildExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "id", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/content/Context;", "expandedSwooshRowsThree", "I", "expandedSwooshColumnOne", "numberOfColumnWideForAboutSection", "", "widthRatio", "F", "endSpacing", "peek", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleCuratorEpoxyController extends EditorialGroupingEpoxyController {
    public static final int $stable = 8;
    private static final a Companion = new a();
    private static final String TAG = "AppleCuratorEpoxyController";
    private final Context context;
    private final int endSpacing;
    private final int expandedSwooshColumnOne;
    private final int expandedSwooshRowsThree;
    private final int numberOfColumnWideForAboutSection;
    private final int peek;
    private final float widthRatio;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleCuratorEpoxyController(Context context, b socialBadging, C viewLifecycleOwner) {
        super(context, socialBadging, viewLifecycleOwner);
        l.g(context, "context");
        l.g(socialBadging, "socialBadging");
        l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.context = context;
        this.expandedSwooshRowsThree = context.getResources().getInteger(R.integer.expanded_swoosh_rows_three);
        this.expandedSwooshColumnOne = context.getResources().getInteger(R.integer.grid_a_column_count);
        int integer = context.getResources().getInteger(R.integer.number_of_column_wide_about_section);
        this.numberOfColumnWideForAboutSection = integer;
        this.widthRatio = integer / getSTANDARD_SWOOSH_ITEMS_ON_SCREEN();
        this.endSpacing = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.peek = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    private final void addAboutSection(String paragraph) {
        if (this.widthRatio >= 1.0f) {
            C3774m c3774m = new C3774m();
            c3774m.p("about_section");
            c3774m.t();
            c3774m.f45329x = paragraph;
            String string = this.context.getString(R.string.about);
            c3774m.t();
            c3774m.l = string;
            add(c3774m);
            return;
        }
        C3615l c3615l = new C3615l();
        c3615l.p("about_section");
        c3615l.t();
        c3615l.f43615x = paragraph;
        String string2 = this.context.getString(R.string.about);
        c3615l.t();
        c3615l.l = string2;
        float f10 = this.widthRatio;
        c3615l.t();
        c3615l.f43611Q = f10;
        add(c3615l);
    }

    private final void buildSingleColumnExpandedSwoosh(EditorialElement element, S0 viewController) {
        Relationship relationship;
        MediaEntity[] entities;
        C3616l0 c3616l0;
        EditorialElement editorialElement = element;
        addSectionHeader(editorialElement, viewController, this.expandedSwooshRowsThree * this.expandedSwooshColumnOne);
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        p054c8.a aVar = new p054c8.a();
        aVar.p("element:" + editorialElement.getId() + ":carousel");
        int i10 = this.expandedSwooshRowsThree;
        boolean z10 = false;
        int i11 = 0;
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                i11++;
            }
        }
        aVar.D(Math.max(1, Math.min(i10, i11)));
        aVar.G(this.expandedSwooshColumnOne);
        aVar.L(this.peek);
        int i12 = this.endSpacing;
        aVar.K(new Carousel.b(i12, 0, i12, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
        editorialElement.getId();
        editorialElement.getTitle();
        ArrayList arrayList = new ArrayList();
        int length = entities.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            MediaEntity mediaEntity2 = entities[i13];
            int i16 = i14 + 1;
            if (mediaEntity2.getAttributes() != null) {
                MutableLiveData mutableLiveData = new MutableLiveData();
                String imageUrl = mediaEntity2.getImageUrl();
                if (imageUrl != null) {
                    mutableLiveData.setValue(new String[]{imageUrl});
                }
                CollectionItemView collectionItemView = mediaEntity2.toCollectionItemView(null, z10);
                C3616l0 c3616l1 = new C3616l0();
                c3616l1.p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity2.getId());
                String artworkBGColor = mediaEntity2.getArtworkBGColor();
                c3616l1.t();
                c3616l1.f43619M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                c3616l1.t();
                c3616l1.f43629b0 = numValueOf;
                EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
                c3616l1.t();
                c3616l1.f43621T = enumC3607i0;
                c3616l1.t();
                c3616l1.f43634y = mutableLiveData;
                Integer numValueOf2 = Integer.valueOf(getDefaultBindingComponent().b(collectionItemView));
                c3616l1.t();
                c3616l1.f43620Q = numValueOf2;
                String strA = UtilsKt.a(mediaEntity2);
                c3616l1.t();
                c3616l1.f43617H = strA;
                boolean z11 = mediaEntity2.getUniversalCloudLibraryId() != null;
                c3616l1.t();
                c3616l1.f43618L = z11;
                String strM = H7.M(this.context, collectionItemView);
                c3616l1.t();
                c3616l1.f43622U = strM;
                Integer numValueOf3 = Integer.valueOf(H7.N(this.context, collectionItemView));
                c3616l1.t();
                c3616l1.f43623V = numValueOf3;
                String title = mediaEntity2.getTitle();
                c3616l1.t();
                c3616l1.f43624W = title;
                boolean zIsExplicit = mediaEntity2.isExplicit();
                c3616l1.t();
                c3616l1.f43630c0 = zIsExplicit;
                String strO = H7.O(collectionItemView);
                c3616l1.t();
                c3616l1.f43625X = strO;
                Integer numValueOf4 = Integer.valueOf(H7.L(collectionItemView));
                c3616l1.t();
                c3616l1.f43626Y = numValueOf4;
                String string = this.context.getString(R.string.station_provider_from, W2.B(collectionItemView));
                c3616l1.t();
                c3616l1.f43627Z = string;
                Integer numValueOf5 = Integer.valueOf(H7.K(collectionItemView));
                c3616l1.t();
                c3616l1.f43628a0 = numValueOf5;
                int i17 = (i14 - i15) % this.expandedSwooshRowsThree;
                c3616l1.t();
                c3616l1.f43633x = i17;
                N3 n10 = new N3(viewController, mediaEntity2);
                c3616l1.t();
                c3616l1.f43632k = n10;
                c3616l0 = c3616l1;
            } else {
                c3616l0 = null;
                mediaEntity2.getTitle();
                i15++;
            }
            if (c3616l0 != null) {
                arrayList.add(c3616l0);
            }
            i13++;
            editorialElement = element;
            i14 = i16;
            entities = entities;
            length = length;
            z10 = false;
        }
        aVar.F(arrayList);
        add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8(final S0 s10, final MediaEntity mediaEntity, C3616l0 c3616l0, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        O7 o10 = viewDataBinding instanceof O7 ? (O7) viewDataBinding : null;
        if (o10 != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: c7.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AppleCuratorEpoxyController.buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$5(s10, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = o10.f70732a0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: c7.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return AppleCuratorEpoxyController.buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6(s10, mediaEntity, i10, view);
                }
            });
            o10.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$5(S0 s10, MediaEntity mediaEntity, int i10, View view) {
        l.d(view);
        s10.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6(S0 s10, MediaEntity mediaEntity, int i10, View view) {
        l.d(view);
        return s10.q(mediaEntity, view, i10, null);
    }

    private final String getHeaderArtwork(Attributes attributes) {
        Artwork artwork;
        Artwork artwork2;
        Map<String, Artwork> editorialArtwork;
        Artwork artwork3;
        Artwork artwork4;
        Map<String, Artwork> editorialArtwork2;
        Artwork artwork5;
        Artwork artwork6;
        Map<String, Artwork> editorialArtwork3;
        Artwork artwork7;
        if (((attributes == null || (editorialArtwork3 = attributes.getEditorialArtwork()) == null || (artwork7 = editorialArtwork3.get(Artwork.EditorialFlavor.BANNER_UBER.getTitle())) == null) ? null : artwork7.getUrl()) != null) {
            Map<String, Artwork> editorialArtwork4 = attributes.getEditorialArtwork();
            if (editorialArtwork4 == null || (artwork6 = editorialArtwork4.get(Artwork.EditorialFlavor.BANNER_UBER.getTitle())) == null) {
                return null;
            }
            return artwork6.getUrl();
        }
        if (((attributes == null || (editorialArtwork2 = attributes.getEditorialArtwork()) == null || (artwork5 = editorialArtwork2.get(Artwork.EditorialFlavor.SUBSCRIPTION_COVER.getTitle())) == null) ? null : artwork5.getUrl()) != null) {
            Map<String, Artwork> editorialArtwork5 = attributes.getEditorialArtwork();
            if (editorialArtwork5 == null || (artwork4 = editorialArtwork5.get(Artwork.EditorialFlavor.SUBSCRIPTION_COVER.getTitle())) == null) {
                return null;
            }
            return artwork4.getUrl();
        }
        if (((attributes == null || (editorialArtwork = attributes.getEditorialArtwork()) == null || (artwork3 = editorialArtwork.get(Artwork.EditorialFlavor.SUBSCRIPTION_HERO.getTitle())) == null) ? null : artwork3.getUrl()) == null) {
            if (attributes == null || (artwork = attributes.getArtwork()) == null) {
                return null;
            }
            return artwork.getUrl();
        }
        Map<String, Artwork> editorialArtwork6 = attributes.getEditorialArtwork();
        if (editorialArtwork6 == null || (artwork2 = editorialArtwork6.get(Artwork.EditorialFlavor.SUBSCRIPTION_HERO.getTitle())) == null) {
            return null;
        }
        return artwork2.getUrl();
    }

    private final boolean shouldShowSingleColumnExpandedSwoosh(Attributes attributes) {
        return l.c(attributes != null ? attributes.getKind() : null, Editor.BrandType.SHOW.toString());
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void addHeader(Attributes attributes, o0 extras) {
        String shortName = attributes != null ? attributes.getShortName() : null;
        if (attributes == null || !shouldShowArtworkCover(attributes)) {
            C3572d0 c3572d0 = new C3572d0();
            c3572d0.p("header");
            c3572d0.t();
            c3572d0.l = shortName;
            c3572d0.t();
            c3572d0.f42976k = true;
            add(c3572d0);
            return;
        }
        C3256c0 c3256c0 = new C3256c0();
        c3256c0.p("header");
        String strJ = e.j(getHeaderArtwork(attributes), p199j7.a.SPECIFIC_RECTANGLE);
        c3256c0.t();
        c3256c0.l = strJ;
        c3256c0.t();
        c3256c0.f38402y = shortName;
        c3256c0.t();
        c3256c0.f38401x = true;
        add(c3256c0);
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void buildExpandedSwoosh(Attributes attributes, EditorialElement element, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        l.g(element, "element");
        l.g(viewCtrl, "viewCtrl");
        if (shouldShowSingleColumnExpandedSwoosh(attributes)) {
            buildSingleColumnExpandedSwoosh(element, viewCtrl);
        } else {
            super.buildExpandedSwoosh(attributes, element, badgingMap, index, viewCtrl);
        }
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController, com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Attributes attributes, List<? extends EditorialElement> list, o0 o0Var, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>> map) {
        buildModels(attributes, list, o0Var, (Map<String, ? extends List<C4175t0<String, SocialProfile>>>) map);
    }

    public final void onOptionSelectedToolbar(int id2, MediaEntity data) {
        if (data == null || id2 != R.id.action_overflow) {
            return;
        }
        getViewController(this.context, null).q(data, new View(this.context), 0, null);
    }

    public final boolean shouldShowArtworkCover(Attributes attributes) {
        if (l.c(attributes != null ? attributes.getKind() : null, Editor.BrandType.SHOW.toString())) {
            return true;
        }
        return l.c(attributes != null ? attributes.getKind() : null, Editor.BrandType.CURATOR.toString());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void buildModels(Attributes attributes, List<? extends EditorialElement> data, o0 extras, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap) {
        EditorialNotes editorialNotes;
        String standard;
        super.buildModels(attributes, data, extras, badgingMap);
        if (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null || (standard = editorialNotes.getStandard()) == null) {
            return;
        }
        addAboutSection(standard);
    }
}
