package com.apple.android.music.applecurator;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.Carousel;
import com.apple.android.music.C10656c0;
import com.apple.android.music.C12309d0;
import com.apple.android.music.C12566l;
import com.apple.android.music.C12567l0;
import com.apple.android.music.C13212m;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.applecurator.AppleCuratorEpoxyController;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.InterfaceC11585S0;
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
import com.apple.android.music.utils.C15588t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p196J4.C2608N3;
import p485X8.C7739o0;
import p487Xa.C7753b;
import p579c8.C10150a;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p829q8.AbstractC22115O7;
import p829q8.C21996H7;
import p829q8.C22245W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u0011J]\u0010%\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2(\u0010$\u001a$\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010#0\"0\u001d\u0018\u00010!H\u0014¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b'\u0010(J[\u0010,\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00122(\u0010$\u001a$\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010#0\"0\u001d\u0018\u00010!2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0014H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00162\u0006\u0010.\u001a\u00020)2\b\u0010\u001e\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u00103\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00106\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u0014\u0010;\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00104¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/applecurator/AppleCuratorEpoxyController;", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "Landroid/content/Context;", "context", "LXa/b;", "socialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "getHeaderArtwork", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Ljava/lang/String;", "", "shouldShowSingleColumnExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)Z", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "element", "Lcom/apple/android/music/common/S0;", "viewController", "", "buildSingleColumnExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V", "paragraph", "addAboutSection", "(Ljava/lang/String;)V", "shouldShowArtworkCover", "", "data", "LX8/o0;", "extras", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V", "addHeader", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V", "", "index", "viewCtrl", "buildExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "id", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/content/Context;", "expandedSwooshRowsThree", "I", "expandedSwooshColumnOne", "numberOfColumnWideForAboutSection", "", "widthRatio", "F", "endSpacing", "peek", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleCuratorEpoxyController extends EditorialGroupingEpoxyController {
    public static final int $stable = 8;
    private static final C10625a Companion = new C10625a();
    private static final String TAG = "AppleCuratorEpoxyController";
    private final Context context;
    private final int endSpacing;
    private final int expandedSwooshColumnOne;
    private final int expandedSwooshRowsThree;
    private final int numberOfColumnWideForAboutSection;
    private final int peek;
    private final float widthRatio;

    /* JADX INFO: renamed from: com.apple.android.music.applecurator.AppleCuratorEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10625a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppleCuratorEpoxyController(Context context, C7753b socialBadging, InterfaceC9131C viewLifecycleOwner) {
        super(context, socialBadging, viewLifecycleOwner);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(socialBadging, "socialBadging");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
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
            C13212m c13212m = new C13212m();
            c13212m.m14988p("about_section");
            c13212m.m14991t();
            c13212m.f46565x = paragraph;
            String string = this.context.getString(R.string.about);
            c13212m.m14991t();
            c13212m.f46564l = string;
            add(c13212m);
            return;
        }
        C12566l c12566l = new C12566l();
        c12566l.m14988p("about_section");
        c12566l.m14991t();
        c12566l.f44838x = paragraph;
        String string2 = this.context.getString(R.string.about);
        c12566l.m14991t();
        c12566l.f44837l = string2;
        float f10 = this.widthRatio;
        c12566l.m14991t();
        c12566l.f44833Q = f10;
        add(c12566l);
    }

    private final void buildSingleColumnExpandedSwoosh(EditorialElement element, InterfaceC11585S0 viewController) {
        Relationship relationship;
        MediaEntity[] entities;
        C12567l0 c12567l0;
        EditorialElement editorialElement = element;
        addSectionHeader(editorialElement, viewController, this.expandedSwooshRowsThree * this.expandedSwooshColumnOne);
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C10150a c10150a = new C10150a();
        c10150a.m14988p("element:" + editorialElement.getId() + ":carousel");
        int i10 = this.expandedSwooshRowsThree;
        boolean z10 = false;
        int i11 = 0;
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                i11++;
            }
        }
        c10150a.m14682D(Math.max(1, Math.min(i10, i11)));
        c10150a.m14685G(this.expandedSwooshColumnOne);
        c10150a.m14690L(this.peek);
        int i12 = this.endSpacing;
        c10150a.m14689K(new Carousel.C10380b(i12, 0, i12, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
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
                C12567l0 c12567l1 = new C12567l0();
                c12567l1.m14988p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity2.getId());
                String artworkBGColor = mediaEntity2.getArtworkBGColor();
                c12567l1.m14991t();
                c12567l1.f44842M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                c12567l1.m14991t();
                c12567l1.f44852b0 = numValueOf;
                EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
                c12567l1.m14991t();
                c12567l1.f44844T = enumC12444i0;
                c12567l1.m14991t();
                c12567l1.f44858y = mutableLiveData;
                Integer numValueOf2 = Integer.valueOf(getDefaultBindingComponent().mo16509b(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44843Q = numValueOf2;
                String strM15592a = UtilsKt.m15592a(mediaEntity2);
                c12567l1.m14991t();
                c12567l1.f44840H = strM15592a;
                boolean z11 = mediaEntity2.getUniversalCloudLibraryId() != null;
                c12567l1.m14991t();
                c12567l1.f44841L = z11;
                String strM28648M = C21996H7.m28648M(this.context, collectionItemView);
                c12567l1.m14991t();
                c12567l1.f44845U = strM28648M;
                Integer numValueOf3 = Integer.valueOf(C21996H7.m28649N(this.context, collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44846V = numValueOf3;
                String title = mediaEntity2.getTitle();
                c12567l1.m14991t();
                c12567l1.f44847W = title;
                boolean zIsExplicit = mediaEntity2.isExplicit();
                c12567l1.m14991t();
                c12567l1.f44853c0 = zIsExplicit;
                String strM28650O = C21996H7.m28650O(collectionItemView);
                c12567l1.m14991t();
                c12567l1.f44848X = strM28650O;
                Integer numValueOf4 = Integer.valueOf(C21996H7.m28647L(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44849Y = numValueOf4;
                String string = this.context.getString(R.string.station_provider_from, C22245W2.m28822B(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44850Z = string;
                Integer numValueOf5 = Integer.valueOf(C21996H7.m28646K(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44851a0 = numValueOf5;
                int i17 = (i14 - i15) % this.expandedSwooshRowsThree;
                c12567l1.m14991t();
                c12567l1.f44857x = i17;
                C2608N3 c2608n3 = new C2608N3(viewController, mediaEntity2);
                c12567l1.m14991t();
                c12567l1.f44855k = c2608n3;
                c12567l0 = c12567l1;
            } else {
                c12567l0 = null;
                mediaEntity2.getTitle();
                i15++;
            }
            if (c12567l0 != null) {
                arrayList.add(c12567l0);
            }
            i13++;
            editorialElement = element;
            i14 = i16;
            entities = entities;
            length = length;
            z10 = false;
        }
        c10150a.m14684F(arrayList);
        add(c10150a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8 */
    public static final void m15227x45fd670b(final InterfaceC11585S0 interfaceC11585S0, final MediaEntity mediaEntity, C12567l0 c12567l0, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22115O7 abstractC22115O7 = viewDataBinding instanceof AbstractC22115O7 ? (AbstractC22115O7) viewDataBinding : null;
        if (abstractC22115O7 != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: c7.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AppleCuratorEpoxyController.m15228xdb079009(interfaceC11585S0, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = abstractC22115O7.f72440a0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: c7.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return AppleCuratorEpoxyController.m15229xdb07900a(interfaceC11585S0, mediaEntity, i10, view);
                }
            });
            abstractC22115O7.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$5 */
    public static final void m15228xdb079009(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, View view) {
        C19981l.m26522d(view);
        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildSingleColumnExpandedSwoosh$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6 */
    public static final boolean m15229xdb07900a(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, View view) {
        C19981l.m26522d(view);
        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, null);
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
        return C19981l.m26521c(attributes != null ? attributes.getKind() : null, Editor.BrandType.SHOW.toString());
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void addHeader(Attributes attributes, C7739o0 extras) {
        String shortName = attributes != null ? attributes.getShortName() : null;
        if (attributes == null || !shouldShowArtworkCover(attributes)) {
            C12309d0 c12309d0 = new C12309d0();
            c12309d0.m14988p("header");
            c12309d0.m14991t();
            c12309d0.f44185l = shortName;
            c12309d0.m14991t();
            c12309d0.f44184k = true;
            add(c12309d0);
            return;
        }
        C10656c0 c10656c0 = new C10656c0();
        c10656c0.m14988p("header");
        String strM25349j = C19120e.m25349j(getHeaderArtwork(attributes), EnumC19326a.SPECIFIC_RECTANGLE);
        c10656c0.m14991t();
        c10656c0.f39568l = strM25349j;
        c10656c0.m14991t();
        c10656c0.f39570y = shortName;
        c10656c0.m14991t();
        c10656c0.f39569x = true;
        add(c10656c0);
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void buildExpandedSwoosh(Attributes attributes, EditorialElement element, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        C19981l.m26525g(element, "element");
        C19981l.m26525g(viewCtrl, "viewCtrl");
        if (shouldShowSingleColumnExpandedSwoosh(attributes)) {
            buildSingleColumnExpandedSwoosh(element, viewCtrl);
        } else {
            super.buildExpandedSwoosh(attributes, element, badgingMap, index, viewCtrl);
        }
    }

    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController, com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Attributes attributes, List<? extends EditorialElement> list, C7739o0 c7739o0, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>> map) {
        buildModels(attributes, list, c7739o0, (Map<String, ? extends List<C15588t0<String, SocialProfile>>>) map);
    }

    public final void onOptionSelectedToolbar(int id2, MediaEntity data) {
        if (data == null || id2 != R.id.action_overflow) {
            return;
        }
        getViewController(this.context, null).mo2721q(data, new View(this.context), 0, null);
    }

    public final boolean shouldShowArtworkCover(Attributes attributes) {
        if (C19981l.m26521c(attributes != null ? attributes.getKind() : null, Editor.BrandType.SHOW.toString())) {
            return true;
        }
        return C19981l.m26521c(attributes != null ? attributes.getKind() : null, Editor.BrandType.CURATOR.toString());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.android.music.groupings.EditorialGroupingEpoxyController
    public void buildModels(Attributes attributes, List<? extends EditorialElement> data, C7739o0 extras, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap) {
        EditorialNotes editorialNotes;
        String standard;
        super.buildModels(attributes, data, extras, badgingMap);
        if (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null || (standard = editorialNotes.getStandard()) == null) {
            return;
        }
        addAboutSection(standard);
    }
}
