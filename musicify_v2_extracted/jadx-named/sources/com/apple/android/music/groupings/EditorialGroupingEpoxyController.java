package com.apple.android.music.groupings;

import ai.C8543t;
import ai.C8544u;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10075n;
import bi.C10076o;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.airbnb.epoxy.Typed4EpoxyController;
import com.apple.android.music.C10597V;
import com.apple.android.music.C12310d1;
import com.apple.android.music.C12375f0;
import com.apple.android.music.C14180r0;
import com.apple.android.music.C14615s1;
import com.apple.android.music.C15343t1;
import com.apple.android.music.C15603v1;
import com.apple.android.music.C15662z1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.Link;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15588t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p282N8.C3931c;
import p282N8.C3932d;
import p485X8.C7739o0;
import p485X8.ViewOnClickListenerC7720f;
import p485X8.ViewOnClickListenerC7726i;
import p485X8.ViewOnClickListenerC7730k;
import p485X8.ViewOnClickListenerC7734m;
import p485X8.ViewOnLongClickListenerC7722g;
import p485X8.ViewOnLongClickListenerC7732l;
import p485X8.ViewOnLongClickListenerC7736n;
import p487Xa.C7753b;
import p524Z6.InterfaceC8239f;
import p579c8.C10150a;
import p603dc.C18089d;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p733ka.C19876d;
import p814p7.C21528a;
import p829q8.AbstractC21980G8;
import p829q8.AbstractC21986Ge;
import p829q8.AbstractC22018Ic;
import p829q8.AbstractC22088Me;
import p829q8.AbstractC22223Ue;
import p829q8.AbstractC22744ye;
import p829q8.C21972G0;
import p829q8.C22245W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\t*\u0001w\b\u0017\u0018\u0000 }2F\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0005\u0012&\u0012$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00060\u0001:\u0001~B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J]\u0010\u001c\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010%\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010'\u001a\u00020!H\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0007H\u0004¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020#2\u0006\u0010.\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102JQ\u00103\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b3\u00104JQ\u00105\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b5\u00104J'\u00106\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0004\u0018\u00010\u00072\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020/2\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020/2\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b>\u0010=J#\u0010@\u001a\u0004\u0018\u00010\u00072\b\u0010?\u001a\u0004\u0018\u00010!2\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b@\u0010AJ+\u0010C\u001a\u0004\u0018\u00010\u00072\b\u0010?\u001a\u0004\u0018\u00010!2\u0006\u00108\u001a\u00020/2\u0006\u0010B\u001a\u00020/H\u0002¢\u0006\u0004\bC\u0010DJ#\u0010G\u001a\b\u0012\u0004\u0012\u00020/0E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020/0EH\u0002¢\u0006\u0004\bG\u0010HJQ\u0010I\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bI\u00104J'\u0010J\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bJ\u00107J\u001d\u0010L\u001a\u00020K2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020/0EH\u0002¢\u0006\u0004\bL\u0010MJ'\u0010N\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bN\u00107J5\u0010Q\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\b\u0010O\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010U\u001a\u00020T2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010S\u001a\u00020!H\u0002¢\u0006\u0004\bU\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010WR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010XR\u001a\u0010Y\u001a\u00020!8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010]\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010ZR\u0014\u0010^\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010ZR\u0014\u0010_\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010ZR\u0014\u0010`\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010ZR\u0014\u0010a\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010ZR\u0014\u0010b\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\bb\u0010ZR\u0014\u0010c\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\bc\u0010ZR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010h\u001a\u00020g8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00120l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR.\u0010q\u001a\u0004\u0018\u00010o2\b\u0010p\u001a\u0004\u0018\u00010o8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010z\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010ZR\u0014\u0010{\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010ZR\u0014\u0010|\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010Z¨\u0006\u007f"}, m26487d2 = {"Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "Lcom/airbnb/epoxy/Typed4EpoxyController;", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "LX8/o0;", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Landroid/content/Context;", "context", "LXa/b;", "socialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "attributes", "data", "extras", "badgingMap", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V", "addHeader", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V", "element", "", "index", "Lcom/apple/android/music/common/S0;", "viewCtrl", "buildExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "numberOfItemsOnScreen", "LN8/c$b;", "addSectionHeader", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;", "idStr", "addDivider", "(Ljava/lang/String;)V", "ctx", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "parent", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "buildStandardSwoosh", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "buildWhitetailSwoosh", "buildHeroView", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V", LookupType.ITEM, "getHeroViewSubTitle", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "entity", "getHeroImageViewArtworkUrl", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getImageViewArtworkUrl", "kind", "getHeroViewFooterArtworkImageUrl", "(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "editorialItem", "getHeroViewFooterTitle", "(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "", "contents", "removeMissingContent", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "buildStandardBrickRow", "buildTrackSwoosh", "LZ6/f;", "getContainerViewItemsDataSource", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)LZ6/f;", "buildLinksList", "seeAllImpression", "recoDataSetId", "logEditorialElementImpression", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V", "numOfItemOnScreen", "", "shouldShowSeeAll", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)Z", "Landroid/content/Context;", "LXa/b;", "STANDARD_SWOOSH_ITEMS_ON_SCREEN", "I", "getSTANDARD_SWOOSH_ITEMS_ON_SCREEN", "()I", "STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE", "WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN", "EXPANDED_SWOOSH_ROWS_TWO", "EXPANDED_SWOOSH_COLUMNS_TWO", "TRACK_SWOOSH_COLUMNS_ON_SCREEN", "TRACK_SWOOSH_ROWS_ON_SCREEN", "STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO", "", "BRICK_ROW_ARTWORK_ASPECT_RATIO", "F", "Lq8/W2;", "defaultBindingComponent", "Lq8/W2;", "getDefaultBindingComponent", "()Lq8/W2;", "", "mImpressionRecyclerViews", "Ljava/util/Set;", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "com/apple/android/music/groupings/EditorialGroupingEpoxyController$I", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;", "endSpacing", "itemSpacing", "peek", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class EditorialGroupingEpoxyController extends Typed4EpoxyController<Attributes, List<? extends EditorialElement>, C7739o0, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>>> {
    public static final int $stable = 8;
    private static final C12399a Companion = new C12399a();
    private static final String TAG = "EditorialGroupingEpoxyController";
    private final float BRICK_ROW_ARTWORK_ASPECT_RATIO;
    private final int EXPANDED_SWOOSH_COLUMNS_TWO;
    private final int EXPANDED_SWOOSH_ROWS_TWO;
    private final int STANDARD_SWOOSH_ITEMS_ON_SCREEN;
    private final int STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE;
    private final int STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO;
    private final int TRACK_SWOOSH_COLUMNS_ON_SCREEN;
    private final int TRACK_SWOOSH_ROWS_ON_SCREEN;
    private final int WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN;
    private final Context context;
    private final C22245W2 defaultBindingComponent;
    private final int endSpacing;
    private C3932d impressionLogger;
    private final int itemSpacing;
    private final Set<RecyclerView> mImpressionRecyclerViews;
    private final ViewOnAttachStateChangeListenerC12398I mRecyclerViewAttachStateChangeListener;
    private final int peek;
    private final C7753b socialBadging;

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12390A implements InterfaceC10411b0<C14615s1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44351a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44352b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44353c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialGroupingEpoxyController f44354d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C21528a f44355e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC11585S0 f44356f;

        public C12390A(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, C21528a c21528a, InterfaceC11585S0 interfaceC11585S0) {
            this.f44351a = mediaEntity;
            this.f44352b = editorialElement;
            this.f44353c = str;
            this.f44354d = editorialGroupingEpoxyController;
            this.f44355e = c21528a;
            this.f44356f = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22744ye abstractC22744ye = viewDataBinding instanceof AbstractC22744ye ? (AbstractC22744ye) viewDataBinding : null;
            if (abstractC22744ye != null) {
                C21528a c21528a = this.f44355e;
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f44354d;
                final String str = this.f44353c;
                ViewOnClickListenerC7734m viewOnClickListenerC7734m = new ViewOnClickListenerC7734m(c21528a, i10, editorialGroupingEpoxyController, str);
                View view = abstractC22744ye.f31017d;
                view.setOnClickListener(viewOnClickListenerC7734m);
                final MediaEntity mediaEntity = this.f44351a;
                final InterfaceC11585S0 interfaceC11585S0 = this.f44356f;
                view.setOnLongClickListener(new ViewOnLongClickListenerC7736n(interfaceC11585S0, mediaEntity, i10, str, 0));
                abstractC22744ye.f75682c0.setOnClickListener(new View.OnClickListener() { // from class: X8.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Bundle bundleM2b = C0001b.m2b(view2);
                        bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f64582a;
                        interfaceC11585S0.mo2721q(mediaEntity, view2, i10, bundleM2b);
                    }
                });
                EditorialElement editorialElement = this.f44352b;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22744ye.f31017d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12391B implements InterfaceC10427i0<C14615s1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44357a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44358b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialGroupingEpoxyController f44359c;

        public C12391B(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f44357a = mediaEntity;
            this.f44358b = editorialElement;
            this.f44359c = editorialGroupingEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                String recoId = null;
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
                if (abstractC22088Me != null) {
                    Object tag = abstractC22088Me.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f44358b;
                    String id2 = editorialElement.getId();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship = relationships.get("contents")) != null && (meta = relationship.getMeta()) != null && (metrics = meta.getMetrics()) != null) {
                        recoId = metrics.getRecoId();
                    }
                    C3931c.b bVarM16932c = C13332c.m16932c(this.f44357a, abstractC22088Me.f31017d, iIntValue, "ShelfItem", id2, recoId, 64);
                    C3932d impressionLogger = this.f44359c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12392C extends C10150a {
        public C12392C() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12393D implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44362b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44363c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44364d;

        public C12393D(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44362b = editorialElement;
            this.f44363c = i10;
            this.f44364d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f44362b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44363c, this.f44364d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12394E implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44366b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44367c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44368d;

        public C12394E(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44366b = editorialElement;
            this.f44367c = i10;
            this.f44368d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f44366b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44367c, this.f44368d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$F */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12395F implements InterfaceC10411b0<C15343t1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44369a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44370b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44371c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialGroupingEpoxyController f44372d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11585S0 f44373e;

        public C12395F(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f44369a = mediaEntity;
            this.f44370b = editorialElement;
            this.f44371c = str;
            this.f44372d = editorialGroupingEpoxyController;
            this.f44373e = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC21986Ge abstractC21986Ge = viewDataBinding instanceof AbstractC21986Ge ? (AbstractC21986Ge) viewDataBinding : null;
            if (abstractC21986Ge != null) {
                final MediaEntity mediaEntity = this.f44369a;
                final InterfaceC11585S0 interfaceC11585S0 = this.f44373e;
                final String str = this.f44371c;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Bundle bundleM2b = C0001b.m2b(view);
                        bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f64582a;
                        interfaceC11585S0.mo2719j(mediaEntity, view, i10, bundleM2b);
                    }
                };
                ConstraintLayout constraintLayout = abstractC21986Ge.f71751b0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.q
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Bundle bundleM2b = C0001b.m2b(view);
                        bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f64582a;
                        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, bundleM2b);
                    }
                });
                EditorialElement editorialElement = this.f44370b;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC21986Ge.f31017d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                C3932d impressionLogger = this.f44372d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC21986Ge.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$G */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12396G implements InterfaceC10427i0<C15343t1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f44375b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f44376c;

        public C12396G(EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f44375b = mediaEntity;
            this.f44376c = editorialElement;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                C7753b c7753b = editorialGroupingEpoxyController.socialBadging;
                MediaEntity mediaEntity = this.f44375b;
                if (c7753b != null) {
                    c7753b.m10231a(mediaEntity);
                }
                String recoId = null;
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC21986Ge abstractC21986Ge = viewDataBinding instanceof AbstractC21986Ge ? (AbstractC21986Ge) viewDataBinding : null;
                if (abstractC21986Ge != null) {
                    Object tag = abstractC21986Ge.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f44376c;
                    String id2 = editorialElement.getId();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship = relationships.get("contents")) != null && (meta = relationship.getMeta()) != null && (metrics = meta.getMetrics()) != null) {
                        recoId = metrics.getRecoId();
                    }
                    C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC21986Ge.f31017d, iIntValue, "ShelfItem", id2, recoId, 64);
                    C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$H */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12397H extends C10150a {
        public C12397H() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$I */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnAttachStateChangeListenerC12398I implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC12398I() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6028a((RecyclerView) v9);
                } else {
                    editorialGroupingEpoxyController.mImpressionRecyclerViews.add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6040m((RecyclerView) v9);
                } else {
                    editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(v9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12399a {
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12400b implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44380b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44381c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44382d;

        public C12400b(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44380b = editorialElement;
            this.f44381c = i10;
            this.f44382d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f44380b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44381c, this.f44382d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12401c implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44384b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44385c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44386d;

        public C12401c(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44384b = editorialElement;
            this.f44385c = i10;
            this.f44386d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f44384b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44385c, this.f44386d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12402d implements InterfaceC10411b0<C15603v1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44387a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44388b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44389c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialGroupingEpoxyController f44390d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11585S0 f44391e;

        public C12402d(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f44387a = mediaEntity;
            this.f44388b = editorialElement;
            this.f44389c = str;
            this.f44390d = editorialGroupingEpoxyController;
            this.f44391e = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
            if (abstractC22088Me != null) {
                ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f44390d;
                layoutParams.height = editorialGroupingEpoxyController.context.getResources().getInteger(R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final InterfaceC11585S0 interfaceC11585S0 = this.f44391e;
                final MediaEntity mediaEntity = this.f44387a;
                final String str = this.f44389c;
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: X8.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Bundle bundleM2b = C0001b.m2b(view);
                        bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f64582a;
                        interfaceC11585S0.mo2719j(mediaEntity, view, i10, bundleM2b);
                    }
                });
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.e
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Bundle bundleM2b = C0001b.m2b(view);
                        bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f64582a;
                        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, bundleM2b);
                    }
                });
                EditorialElement editorialElement = this.f44388b;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC22088Me.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12403e implements InterfaceC10423g0<C15603v1, AbstractC10432l.a> {
        public C12403e() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
            if (abstractC22088Me != null) {
                abstractC22088Me.f72294c0.getLayoutParams().height = EditorialGroupingEpoxyController.this.context.getResources().getInteger(R.integer.custom_wrap_content);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12404f implements InterfaceC10427i0<C15603v1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f44394b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f44395c;

        public C12404f(EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f44394b = mediaEntity;
            this.f44395c = editorialElement;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                C7753b c7753b = editorialGroupingEpoxyController.socialBadging;
                MediaEntity mediaEntity = this.f44394b;
                if (c7753b != null) {
                    c7753b.m10231a(mediaEntity);
                }
                String recoId = null;
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
                if (abstractC22088Me != null) {
                    Object tag = abstractC22088Me.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f44395c;
                    String id2 = editorialElement.getId();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship = relationships.get("contents")) != null && (meta = relationship.getMeta()) != null && (metrics = meta.getMetrics()) != null) {
                        recoId = metrics.getRecoId();
                    }
                    C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, iIntValue, "ShelfItem", id2, recoId, 64);
                    C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12405g extends C10150a {
        public C12405g() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12406h implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44398b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44399c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Relationship f44400d;

        public C12406h(EditorialElement editorialElement, int i10, Relationship relationship) {
            this.f44398b = editorialElement;
            this.f44399c = i10;
            this.f44400d = relationship;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Meta meta;
            Metrics metrics;
            Relationship relationship = this.f44400d;
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f44398b, this.f44399c, null, (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12407i implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44402b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44403c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Relationship f44404d;

        public C12407i(EditorialElement editorialElement, int i10, Relationship relationship) {
            this.f44402b = editorialElement;
            this.f44403c = i10;
            this.f44404d = relationship;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Metrics metrics;
            if (i10 == 0) {
                Meta meta = this.f44404d.getMeta();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f44402b, this.f44403c, null, (meta == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12408j implements InterfaceC10411b0<C12310d1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44405a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f44406b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f44407c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44408d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f44409e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ EditorialGroupingEpoxyController f44410f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC11585S0 f44411g;

        public C12408j(MediaEntity mediaEntity, MediaEntity mediaEntity2, EditorialElement editorialElement, String str, String str2, EditorialGroupingEpoxyController editorialGroupingEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f44405a = mediaEntity;
            this.f44406b = mediaEntity2;
            this.f44407c = editorialElement;
            this.f44408d = str;
            this.f44409e = str2;
            this.f44410f = editorialGroupingEpoxyController;
            this.f44411g = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22018Ic abstractC22018Ic = viewDataBinding instanceof AbstractC22018Ic ? (AbstractC22018Ic) viewDataBinding : null;
            if (abstractC22018Ic != null) {
                MediaEntity mediaEntity = this.f44405a;
                InterfaceC11585S0 interfaceC11585S0 = this.f44411g;
                String str = this.f44408d;
                ViewOnClickListenerC7720f viewOnClickListenerC7720f = new ViewOnClickListenerC7720f(interfaceC11585S0, mediaEntity, i10, str, 0);
                ConstraintLayout constraintLayout = abstractC22018Ic.f71883a0;
                constraintLayout.setOnClickListener(viewOnClickListenerC7720f);
                constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC7722g(interfaceC11585S0, mediaEntity, i10, str, 0));
                String str2 = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null) instanceof Link ? OfferKt.LINK_OFFER : "ShelfItem";
                EditorialElement editorialElement = this.f44407c;
                C3931c.b bVarM16931b = C13332c.m16931b(this.f44406b, abstractC22018Ic.f31017d, i10, str2, editorialElement.getId(), str, this.f44409e);
                C3932d impressionLogger = this.f44410f.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16931b.m6022a(), editorialElement.getId());
                }
                abstractC22018Ic.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12409k implements InterfaceC10427i0<C12310d1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44412a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44413b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44414c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialGroupingEpoxyController f44415d;

        public C12409k(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, MediaEntity mediaEntity, String str) {
            this.f44412a = mediaEntity;
            this.f44413b = editorialElement;
            this.f44414c = str;
            this.f44415d = editorialGroupingEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22018Ic abstractC22018Ic = viewDataBinding instanceof AbstractC22018Ic ? (AbstractC22018Ic) viewDataBinding : null;
                if (abstractC22018Ic != null) {
                    Object tag = abstractC22018Ic.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f44413b;
                    C3931c.b bVarM16932c = C13332c.m16932c(this.f44412a, abstractC22018Ic.f31017d, iIntValue, "ShelfItem", editorialElement.getId(), this.f44414c, 64);
                    C3932d impressionLogger = this.f44415d.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12410l extends C10150a {
        public C12410l() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12411m implements InterfaceC10411b0<C14180r0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11585S0 f44417a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Link f44418b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44419c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f44420d;

        public C12411m(InterfaceC11585S0 interfaceC11585S0, com.apple.android.music.mediaapi.models.Link link, int i10, int i11) {
            this.f44417a = interfaceC11585S0;
            this.f44418b = link;
            this.f44419c = i10;
            this.f44420d = i11;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC21980G8 abstractC21980G8 = viewDataBinding instanceof AbstractC21980G8 ? (AbstractC21980G8) viewDataBinding : null;
            if (abstractC21980G8 != null) {
                final com.apple.android.music.mediaapi.models.Link link = this.f44418b;
                final InterfaceC11585S0 interfaceC11585S0 = this.f44417a;
                final int i11 = this.f44419c;
                final int i12 = this.f44420d;
                abstractC21980G8.f71719X.setOnClickListener(new View.OnClickListener() { // from class: X8.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CollectionItemView collectionItemView$default = com.apple.android.music.mediaapi.models.Link.toCollectionItemView$default(link, null, 1, null);
                        interfaceC11585S0.mo2737z(i11 + i12, view, collectionItemView$default);
                    }
                });
                abstractC21980G8.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12412n implements InterfaceC10427i0<C14180r0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Link f44421a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44422b;

        public C12412n(com.apple.android.music.mediaapi.models.Link link, EditorialElement editorialElement) {
            this.f44421a = link;
            this.f44422b = editorialElement;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC21980G8 abstractC21980G8 = viewDataBinding instanceof AbstractC21980G8 ? (AbstractC21980G8) viewDataBinding : null;
                if (abstractC21980G8 != null) {
                    View view = abstractC21980G8.f31017d;
                    Object tag = view.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    C13332c.m16930a(this.f44421a, view, num != null ? num.intValue() : -1, this.f44422b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12413o implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44424b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44425c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44426d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Relationship f44427e;

        public C12413o(EditorialElement editorialElement, int i10, C3931c.b bVar, Relationship relationship) {
            this.f44424b = editorialElement;
            this.f44425c = i10;
            this.f44426d = bVar;
            this.f44427e = relationship;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Meta meta;
            Metrics metrics;
            Relationship relationship = this.f44427e;
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f44424b, this.f44425c, this.f44426d, (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12414p implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44429b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44430c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44431d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Relationship f44432e;

        public C12414p(EditorialElement editorialElement, int i10, C3931c.b bVar, Relationship relationship) {
            this.f44429b = editorialElement;
            this.f44430c = i10;
            this.f44431d = bVar;
            this.f44432e = relationship;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                Relationship relationship = this.f44432e;
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f44429b, this.f44430c, this.f44431d, (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12415q implements InterfaceC10411b0<C15662z1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44433a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44434b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44435c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialGroupingEpoxyController f44436d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11585S0 f44437e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ MediaEntity f44438f;

        public C12415q(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity2) {
            this.f44433a = mediaEntity;
            this.f44434b = editorialElement;
            this.f44435c = str;
            this.f44436d = editorialGroupingEpoxyController;
            this.f44437e = interfaceC11585S0;
            this.f44438f = mediaEntity2;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22223Ue abstractC22223Ue = viewDataBinding instanceof AbstractC22223Ue ? (AbstractC22223Ue) viewDataBinding : null;
            if (abstractC22223Ue != null) {
                final MediaEntity mediaEntity = this.f44438f;
                final InterfaceC11585S0 interfaceC11585S0 = this.f44437e;
                final String str = this.f44435c;
                ViewOnClickListenerC7726i viewOnClickListenerC7726i = new ViewOnClickListenerC7726i(interfaceC11585S0, mediaEntity, i10, str, 0);
                ConstraintLayout constraintLayout = abstractC22223Ue.f72980a0;
                constraintLayout.setOnClickListener(viewOnClickListenerC7726i);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.j
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Bundle bundleM2b = C0001b.m2b(view);
                        bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f64582a;
                        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, bundleM2b);
                    }
                });
                EditorialElement editorialElement = this.f44434b;
                C3931c.b bVarM16932c = C13332c.m16932c(this.f44433a, abstractC22223Ue.f31017d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                C3932d impressionLogger = this.f44436d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC22223Ue.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12416r implements InterfaceC10427i0<C15662z1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44439a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44440b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialGroupingEpoxyController f44441c;

        public C12416r(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f44439a = mediaEntity;
            this.f44440b = editorialElement;
            this.f44441c = editorialGroupingEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22223Ue abstractC22223Ue = viewDataBinding instanceof AbstractC22223Ue ? (AbstractC22223Ue) viewDataBinding : null;
                if (abstractC22223Ue != null) {
                    Object tag = abstractC22223Ue.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f44440b;
                    C3931c.b bVarM16932c = C13332c.m16932c(this.f44439a, abstractC22223Ue.f31017d, iIntValue, "ShelfItem", editorialElement.getId(), null, 96);
                    C3932d impressionLogger = this.f44441c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12417s extends C10150a {
        public C12417s() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12418t implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44444b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44445c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44446d;

        public C12418t(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44444b = editorialElement;
            this.f44445c = i10;
            this.f44446d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f44444b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44445c, this.f44446d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12419u implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44448b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44449c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44450d;

        public C12419u(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44448b = editorialElement;
            this.f44449c = i10;
            this.f44450d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f44448b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44449c, this.f44450d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12420v implements InterfaceC10411b0<C15603v1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f44451a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44452b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44453c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialGroupingEpoxyController f44454d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11585S0 f44455e;

        public C12420v(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f44451a = mediaEntity;
            this.f44452b = editorialElement;
            this.f44453c = str;
            this.f44454d = editorialGroupingEpoxyController;
            this.f44455e = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
            if (abstractC22088Me != null) {
                MediaEntity mediaEntity = this.f44451a;
                InterfaceC11585S0 interfaceC11585S0 = this.f44455e;
                String str = this.f44453c;
                ViewOnClickListenerC7730k viewOnClickListenerC7730k = new ViewOnClickListenerC7730k(interfaceC11585S0, mediaEntity, i10, str, 0);
                ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
                constraintLayout.setOnClickListener(viewOnClickListenerC7730k);
                constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC7732l(interfaceC11585S0, mediaEntity, i10, str, 0));
                EditorialElement editorialElement = this.f44452b;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                C3932d impressionLogger = this.f44454d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC22088Me.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12421w implements InterfaceC10427i0<C15603v1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f44457b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f44458c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44459d;

        public C12421w(EditorialElement editorialElement, MediaEntity mediaEntity, String str) {
            this.f44457b = mediaEntity;
            this.f44458c = editorialElement;
            this.f44459d = str;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                C7753b c7753b = editorialGroupingEpoxyController.socialBadging;
                MediaEntity mediaEntity = this.f44457b;
                if (c7753b != null) {
                    c7753b.m10231a(mediaEntity);
                }
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
                if (abstractC22088Me != null) {
                    Object tag = abstractC22088Me.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f44458c;
                    C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, iIntValue, "ShelfItem", editorialElement.getId(), this.f44459d, 64);
                    C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12422x extends C10150a {
        public C12422x() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            C3932d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12423y implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44462b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44463c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44464d;

        public C12423y(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44462b = editorialElement;
            this.f44463c = i10;
            this.f44464d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f44462b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44463c, this.f44464d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12424z implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f44466b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f44467c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f44468d;

        public C12424z(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f44466b = editorialElement;
            this.f44467c = i10;
            this.f44468d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f44466b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f44467c, this.f44468d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    public EditorialGroupingEpoxyController(Context context, C7753b socialBadging, InterfaceC9131C viewLifecycleOwner) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(socialBadging, "socialBadging");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.context = context;
        this.socialBadging = socialBadging;
        this.STANDARD_SWOOSH_ITEMS_ON_SCREEN = context.getResources().getInteger(R.integer.grid_b_column_count);
        this.STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE = context.getResources().getInteger(R.integer.grid_c_column_count);
        this.WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN = context.getResources().getInteger(R.integer.grid_a_column_count);
        this.EXPANDED_SWOOSH_ROWS_TWO = context.getResources().getInteger(R.integer.expanded_swoosh_rows_two);
        this.EXPANDED_SWOOSH_COLUMNS_TWO = context.getResources().getInteger(R.integer.expanded_swoosh_columns_two);
        this.TRACK_SWOOSH_COLUMNS_ON_SCREEN = context.getResources().getInteger(R.integer.grid_a_column_count);
        this.TRACK_SWOOSH_ROWS_ON_SCREEN = 4;
        this.STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO = 2;
        this.BRICK_ROW_ARTWORK_ASPECT_RATIO = 1.7777778f;
        this.defaultBindingComponent = new C22245W2();
        this.mImpressionRecyclerViews = new LinkedHashSet();
        this.mRecyclerViewAttachStateChangeListener = new ViewOnAttachStateChangeListenerC12398I();
        this.endSpacing = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.itemSpacing = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0135  */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x0255  */
    /* JADX WARN: Code duplicated, block: B:90:0x0261  */
    /* JADX WARN: Code duplicated, block: B:96:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void buildHeroView(EditorialElement element, int index, InterfaceC11585S0 viewCtrl) {
        MediaEntity mediaEntity;
        String str;
        String designTag;
        Meta meta;
        Object recoId;
        Metrics metrics;
        Attributes attributes;
        Attributes attributes2;
        Integer numValueOf;
        boolean z10;
        Integer num;
        C12310d1 c12310d1;
        Integer num2;
        boolean z11;
        String editorialArtworkBGColor$default;
        String editorialElementKind;
        String editorialElementKind2;
        Meta meta2;
        Metrics metrics2;
        EditorialElement editorialElement = element;
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        Integer numValueOf2 = null;
        Relationship relationship = relationships != null ? relationships.get("children") : null;
        MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
        if (entities != null) {
            C12410l c12410l = new C12410l();
            c12410l.m14988p("element:" + editorialElement.getId() + ":carousel");
            float integer = !C15557f1.m19406j(this.context) ? 1.0f : this.context.getResources().getInteger(R.integer.grid_b_column_count) / this.context.getResources().getInteger(R.integer.grid_b_span_count);
            boolean z12 = true;
            c12410l.m14682D(1);
            c12410l.m14685G(integer);
            c12410l.m14690L(this.peek);
            c12410l.m14689K(new Carousel.C10380b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.default_padding), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_showcase_hero_list_margin_bottom), this.itemSpacing));
            c12410l.m14683E(editorialElement.getId());
            c12410l.m14686H(new C12406h(editorialElement, index, relationship));
            c12410l.m14688J(new C12407i(editorialElement, index, relationship));
            editorialElement.getId();
            editorialElement.getTitle();
            MediaEntity[] mediaEntityArrRemoveMissingContent = removeMissingContent(entities);
            ArrayList arrayList = new ArrayList();
            int length = mediaEntityArrRemoveMissingContent.length;
            boolean z13 = false;
            int i10 = 0;
            while (i10 < length) {
                MediaEntity mediaEntity2 = mediaEntityArrRemoveMissingContent[i10];
                Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
                Relationship relationship2 = relationships2 != null ? relationships2.get("contents") : numValueOf2;
                Object[] entities2 = relationship2 != 0 ? relationship2.getEntities() : numValueOf2;
                if (entities2 == 0 || (mediaEntity = (MediaEntity) C10075n.m14359S(entities2)) == null) {
                    mediaEntity = mediaEntity2;
                }
                Artwork.EditorialFlavor editorialFlavor = Artwork.EditorialFlavor.SUBSCRIPTION_HERO;
                boolean z14 = z12;
                MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity, editorialFlavor, z13, 2, numValueOf2);
                Attributes attributes3 = mediaEntity2.getAttributes();
                if ((attributes3 != null ? attributes3.getDesignTag() : numValueOf2) == null) {
                    designTag = mediaEntity.getTitle();
                } else {
                    Attributes attributes4 = mediaEntity2.getAttributes();
                    if (attributes4 != null) {
                        designTag = attributes4.getDesignTag();
                    } else {
                        str = numValueOf2;
                    }
                    if (relationship2 != 0 || (meta2 = relationship2.getMeta()) == null || (metrics2 = meta2.getMetrics()) == null || (recoId = metrics2.getRecoId()) == null) {
                        meta = relationship.getMeta();
                        if (meta != null || (metrics = meta.getMetrics()) == null) {
                            recoId = numValueOf2;
                        } else {
                            recoId = metrics.getRecoId();
                        }
                    }
                    String heroViewSubTitle = getHeroViewSubTitle(mediaEntity);
                    attributes = mediaEntity2.getAttributes();
                    if (attributes != null && (editorialElementKind2 = attributes.getEditorialElementKind()) != null) {
                        numValueOf2 = Integer.valueOf(Integer.parseInt(editorialElementKind2));
                    }
                    String heroViewFooterTitle = getHeroViewFooterTitle(numValueOf2, mediaEntity, mediaEntity2);
                    attributes2 = mediaEntity2.getAttributes();
                    if (attributes2 != null || (editorialElementKind = attributes2.getEditorialElementKind()) == null) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(Integer.parseInt(editorialElementKind));
                    }
                    String heroViewFooterArtworkImageUrl = getHeroViewFooterArtworkImageUrl(numValueOf, mediaEntity);
                    int i11 = i10;
                    String heroImageViewArtworkUrl = getHeroImageViewArtworkUrl(mediaEntity2, mediaEntity);
                    if (mediaEntity.getAttributes() != null || heroImageViewArtworkUrl == null) {
                        z10 = false;
                        num = null;
                        mediaEntity2.getTitle();
                        c12310d1 = null;
                    } else {
                        c12310d1 = new C12310d1();
                        String str2 = recoId;
                        c12310d1.m14988p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity2.getId());
                        Attributes attributes5 = mediaEntity2.getAttributes();
                        String designBadge = attributes5 != null ? attributes5.getDesignBadge() : null;
                        c12310d1.m14991t();
                        c12310d1.f44188M = designBadge;
                        c12310d1.m14991t();
                        c12310d1.f44186H = str;
                        Attributes attributes6 = mediaEntity2.getAttributes();
                        String str3 = (attributes6 != null ? attributes6.getDesignTag() : null) != null ? null : heroViewSubTitle;
                        c12310d1.m14991t();
                        c12310d1.f44187L = str3;
                        Integer numValueOf3 = Integer.valueOf(mediaEntity2.getContentType());
                        c12310d1.m14991t();
                        c12310d1.f44189Q = numValueOf3;
                        if (mediaEntity2.getImageUrl() != null) {
                            editorialArtworkBGColor$default = mediaEntity2.getArtworkBGColor();
                            num2 = null;
                            z11 = false;
                        } else {
                            num2 = null;
                            z11 = false;
                            editorialArtworkBGColor$default = MediaEntity.getEditorialArtworkBGColor$default(mediaEntity, editorialFlavor, false, 2, null);
                        }
                        c12310d1.m14991t();
                        c12310d1.f44197y = editorialArtworkBGColor$default;
                        c12310d1.m14991t();
                        c12310d1.f44196x = heroImageViewArtworkUrl;
                        c12310d1.m14991t();
                        c12310d1.f44192V = heroViewFooterTitle;
                        c12310d1.m14991t();
                        c12310d1.f44193W = heroViewFooterArtworkImageUrl;
                        float imageAspectRatio = mediaEntity.getImageAspectRatio();
                        c12310d1.m14991t();
                        c12310d1.f44190T = imageAspectRatio;
                        boolean z15 = (heroViewFooterTitle == null || heroViewFooterTitle.length() == 0) ? z14 : z11;
                        c12310d1.m14991t();
                        c12310d1.f44191U = !z15;
                        num = num2;
                        z10 = z11;
                        editorialElement = element;
                        C12408j c12408j = new C12408j(mediaEntity, mediaEntity2, editorialElement, str2, str, this, viewCtrl);
                        c12310d1.m14991t();
                        c12310d1.f44194k = c12408j;
                        C12409k c12409k = new C12409k(this, editorialElement, mediaEntity2, str2);
                        c12310d1.m14991t();
                        c12310d1.f44195l = c12409k;
                    }
                    if (c12310d1 != null) {
                        arrayList.add(c12310d1);
                    }
                    i10 = i11 + 1;
                    z13 = z10;
                    z12 = z14;
                    numValueOf2 = num;
                    relationship = relationship;
                }
                str = designTag;
                if (relationship2 != 0) {
                    meta = relationship.getMeta();
                    if (meta != null) {
                        recoId = numValueOf2;
                    } else {
                        recoId = numValueOf2;
                    }
                } else {
                    meta = relationship.getMeta();
                    if (meta != null) {
                        recoId = numValueOf2;
                    } else {
                        recoId = numValueOf2;
                    }
                }
                String heroViewSubTitle2 = getHeroViewSubTitle(mediaEntity);
                attributes = mediaEntity2.getAttributes();
                if (attributes != null) {
                    numValueOf2 = Integer.valueOf(Integer.parseInt(editorialElementKind2));
                }
                String heroViewFooterTitle2 = getHeroViewFooterTitle(numValueOf2, mediaEntity, mediaEntity2);
                attributes2 = mediaEntity2.getAttributes();
                if (attributes2 != null) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                String heroViewFooterArtworkImageUrl2 = getHeroViewFooterArtworkImageUrl(numValueOf, mediaEntity);
                int i12 = i10;
                String heroImageViewArtworkUrl2 = getHeroImageViewArtworkUrl(mediaEntity2, mediaEntity);
                if (mediaEntity.getAttributes() != null) {
                    z10 = false;
                    num = null;
                    mediaEntity2.getTitle();
                    c12310d1 = null;
                } else {
                    z10 = false;
                    num = null;
                    mediaEntity2.getTitle();
                    c12310d1 = null;
                }
                if (c12310d1 != null) {
                    arrayList.add(c12310d1);
                }
                i10 = i12 + 1;
                z13 = z10;
                z12 = z14;
                numValueOf2 = num;
                relationship = relationship;
            }
            c12410l.m14684F(arrayList);
            add(c12410l);
        }
    }

    private final void buildLinksList(EditorialElement element, int index, InterfaceC11585S0 viewCtrl) {
        int i10 = index + 1;
        com.apple.android.music.mediaapi.models.Link[] links = element.getLinks();
        if (links != null) {
            int length = links.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                com.apple.android.music.mediaapi.models.Link link = links[i11];
                int i13 = i12 + 1;
                C10597V c10597v = new C10597V();
                c10597v.m14988p("divider:link:" + link.getUrl());
                c10597v.m15216O(this.context.getResources().getDimension(R.dimen.endMargin));
                c10597v.m15215N(0.0f);
                add(c10597v);
                C14180r0 c14180r0 = new C14180r0();
                c14180r0.m14988p("element:" + element.getId() + ":link:" + link.getUrl());
                String label = link.getLabel();
                c14180r0.m14991t();
                c14180r0.f49283x = label;
                C12411m c12411m = new C12411m(viewCtrl, link, i10, i12);
                c14180r0.m14991t();
                c14180r0.f49281k = c12411m;
                C12412n c12412n = new C12412n(link, element);
                c14180r0.m14991t();
                c14180r0.f49282l = c12412n;
                add(c14180r0);
                i11++;
                i12 = i13;
            }
        }
    }

    private final void buildStandardBrickRow(EditorialElement element, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        String recoId;
        Meta meta;
        Metrics metrics;
        C15662z1 c15662z1;
        String shortName;
        Meta meta2;
        Metrics metrics2;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships = element.getRelationships();
        Relationship relationship = relationships != null ? relationships.get("children") : null;
        MediaEntity[] entities2 = relationship != null ? relationship.getEntities() : null;
        int i10 = this.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
        InterfaceC11585S0 interfaceC11585S0 = viewCtrl;
        C3931c.b bVarAddSectionHeader = addSectionHeader(element, interfaceC11585S0, i10);
        if ((entities2 == null || removeMissingContent(entities2).length != 0) && entities2 != null) {
            C12417s c12417s = new C12417s();
            c12417s.m14988p("element:" + element.getId() + ":carousel");
            c12417s.m14685G((float) i10);
            c12417s.m14690L(this.peek);
            c12417s.m14689K(new Carousel.C10380b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
            c12417s.m14683E(element.getId());
            c12417s.m14686H(new C12413o(element, index, bVarAddSectionHeader, relationship));
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = this;
            Relationship relationship2 = relationship;
            c12417s.m14688J(editorialGroupingEpoxyController.new C12414p(element, index, bVarAddSectionHeader, relationship));
            element.getId();
            element.getTitle();
            MediaEntity[] mediaEntityArrRemoveMissingContent = editorialGroupingEpoxyController.removeMissingContent(entities2);
            ArrayList arrayList = new ArrayList();
            int length = mediaEntityArrRemoveMissingContent.length;
            int i11 = 0;
            while (i11 < length) {
                MediaEntity mediaEntity2 = mediaEntityArrRemoveMissingContent[i11];
                Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
                Relationship relationship3 = relationships2 != null ? relationships2.get("contents") : null;
                MediaEntity mediaEntity3 = (relationship3 == null || (entities = relationship3.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) ? mediaEntity2 : mediaEntity;
                if (relationship3 == null || (meta2 = relationship3.getMeta()) == null || (metrics2 = meta2.getMetrics()) == null || (recoId = metrics2.getRecoId()) == null) {
                    recoId = (relationship2 == null || (meta = relationship2.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                }
                if (mediaEntity3.getAttributes() != null) {
                    Attributes attributes = mediaEntity2.getAttributes();
                    if ((attributes != null ? attributes.getDesignTag() : null) != null) {
                        Attributes attributes2 = mediaEntity2.getAttributes();
                        shortName = attributes2 != null ? attributes2.getDesignTag() : null;
                    } else {
                        shortName = mediaEntity3.getShortName();
                        if (shortName == null) {
                            shortName = mediaEntity3.getTitle();
                        }
                    }
                    C15662z1 c15662z2 = new C15662z1();
                    c15662z2.m14988p("element:" + element.getId() + ":relationship:" + mediaEntity2.getId());
                    String artworkBGColor = mediaEntity3.getArtworkBGColor();
                    c15662z2.m14991t();
                    c15662z2.f53125y = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity3.getContentType());
                    c15662z2.m14991t();
                    c15662z2.f53118T = numValueOf;
                    EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
                    c15662z2.m14991t();
                    c15662z2.f53115L = enumC12444i0;
                    float f10 = editorialGroupingEpoxyController.BRICK_ROW_ARTWORK_ASPECT_RATIO;
                    c15662z2.m14991t();
                    c15662z2.f53119U = f10;
                    String imageViewArtworkUrl = editorialGroupingEpoxyController.getImageViewArtworkUrl(mediaEntity2, mediaEntity3);
                    c15662z2.m14991t();
                    c15662z2.f53124x = imageViewArtworkUrl;
                    Integer numValueOf2 = Integer.valueOf(editorialGroupingEpoxyController.defaultBindingComponent.mo16509b(mediaEntity3.toCollectionItemView(null, false)));
                    c15662z2.m14991t();
                    c15662z2.f53114H = numValueOf2;
                    c15662z2.m14991t();
                    c15662z2.f53116M = shortName;
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    c15662z2.m14991t();
                    c15662z2.f53120V = zIsExplicit;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity2);
                    c15662z2.m14991t();
                    c15662z2.f53121W = zM15436g;
                    Attributes attributes3 = mediaEntity2.getAttributes();
                    String designBadge = attributes3 != null ? attributes3.getDesignBadge() : null;
                    c15662z2.m14991t();
                    c15662z2.f53117Q = designBadge;
                    C12415q c12415q = new C12415q(mediaEntity2, element, recoId, this, interfaceC11585S0, mediaEntity3);
                    editorialGroupingEpoxyController = this;
                    c15662z2.m14991t();
                    c15662z2.f53122k = c12415q;
                    C12416r c12416r = new C12416r(editorialGroupingEpoxyController, element, mediaEntity2);
                    c15662z2.m14991t();
                    c15662z2.f53123l = c12416r;
                    c15662z1 = c15662z2;
                } else {
                    mediaEntity2.getTitle();
                    c15662z1 = null;
                }
                if (c15662z1 != null) {
                    arrayList.add(c15662z1);
                }
                i11++;
                interfaceC11585S0 = viewCtrl;
            }
            c12417s.m14684F(arrayList);
            editorialGroupingEpoxyController.add(c12417s);
        }
    }

    private final void buildStandardSwoosh(EditorialElement element, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        int i10;
        boolean z10;
        C15603v1 c15603v1;
        Relationship relationship;
        Meta meta;
        Metrics metrics;
        MediaEntity mediaEntity;
        Relationship relationship2;
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this;
        EditorialElement editorialElement = element;
        boolean z11 = false;
        if (editorialGroupingEpoxyController.removeMissingContent(new MediaEntity[]{editorialElement}).length == 0) {
            return;
        }
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship2 = relationships.get("contents")) == null) ? null : relationship2.getEntities();
        Integer numValueOf = (entities == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : Integer.valueOf(mediaEntity.getContentType());
        if ((numValueOf != null && numValueOf.intValue() == 6) || ((numValueOf != null && numValueOf.intValue() == 11) || ((numValueOf != null && numValueOf.intValue() == 12) || (numValueOf != null && numValueOf.intValue() == 33)))) {
            i10 = editorialGroupingEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE;
        } else {
            i10 = (numValueOf != null && numValueOf.intValue() == 14) ? editorialGroupingEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO : editorialGroupingEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
        }
        InterfaceC11585S0 interfaceC11585S0 = viewCtrl;
        C3931c.b bVarAddSectionHeader = editorialGroupingEpoxyController.addSectionHeader(editorialElement, interfaceC11585S0, i10);
        if (entities != null) {
            C12422x c12422x = editorialGroupingEpoxyController.new C12422x();
            c12422x.m14988p("element:" + editorialElement.getId() + ":carousel");
            c12422x.m14685G((float) i10);
            c12422x.m14690L(editorialGroupingEpoxyController.peek);
            c12422x.m14689K(new Carousel.C10380b(editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), editorialGroupingEpoxyController.itemSpacing));
            c12422x.m14683E(editorialElement.getId());
            editorialElement.getId();
            editorialElement.getTitle();
            c12422x.m14686H(editorialGroupingEpoxyController.new C12418t(editorialElement, index, bVarAddSectionHeader));
            c12422x.m14688J(editorialGroupingEpoxyController.new C12419u(editorialElement, index, bVarAddSectionHeader));
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i11 = 0;
            while (i11 < length) {
                MediaEntity mediaEntity2 = entities[i11];
                C7753b c7753b = editorialGroupingEpoxyController.socialBadging;
                List<C8544u<String, String, String>> listM10232b = c7753b != null ? c7753b.m10232b(mediaEntity2, badgingMap) : null;
                Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                String recoId = (relationships2 == null || (relationship = relationships2.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                if (mediaEntity2.getAttributes() != null) {
                    c15603v1 = new C15603v1();
                    String str = recoId;
                    c15603v1.m14988p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity2.getId());
                    String artworkBGColor = mediaEntity2.getArtworkBGColor();
                    c15603v1.m14991t();
                    c15603v1.f52893H = artworkBGColor;
                    Integer numValueOf2 = Integer.valueOf(mediaEntity2.getContentType());
                    c15603v1.m14991t();
                    c15603v1.f52899V = numValueOf2;
                    EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity2);
                    c15603v1.m14991t();
                    c15603v1.f52895M = enumC12444i0M16367a;
                    String imageUrl = mediaEntity2.getImageUrl();
                    c15603v1.m14991t();
                    c15603v1.f52911y = imageUrl;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    c15603v1.m14991t();
                    c15603v1.f52900W = imageAspectRatio;
                    Integer numValueOf3 = Integer.valueOf(editorialGroupingEpoxyController.defaultBindingComponent.mo16509b(mediaEntity2.toCollectionItemView(null, false)));
                    c15603v1.m14991t();
                    c15603v1.f52894L = numValueOf3;
                    String title = mediaEntity2.getTitle();
                    c15603v1.m14991t();
                    c15603v1.f52896Q = title;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    c15603v1.m14991t();
                    c15603v1.f52902Y = zIsExplicit;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity2);
                    c15603v1.m14991t();
                    c15603v1.f52903Z = zM15436g;
                    String subtitle = mediaEntity2.getSubtitle();
                    c15603v1.m14991t();
                    c15603v1.f52897T = subtitle;
                    c15603v1.m14991t();
                    c15603v1.f52901X = listM10232b;
                    editorialGroupingEpoxyController = this;
                    editorialElement = element;
                    z10 = false;
                    C12420v c12420v = new C12420v(mediaEntity2, editorialElement, str, editorialGroupingEpoxyController, interfaceC11585S0);
                    c15603v1.m14991t();
                    c15603v1.f52908k = c12420v;
                    C12421w c12421w = editorialGroupingEpoxyController.new C12421w(editorialElement, mediaEntity2, str);
                    c15603v1.m14991t();
                    c15603v1.f52910x = c12421w;
                } else {
                    z10 = z11;
                    mediaEntity2.getTitle();
                    c15603v1 = null;
                }
                if (c15603v1 != null) {
                    arrayList.add(c15603v1);
                }
                i11++;
                interfaceC11585S0 = viewCtrl;
                z11 = z10;
            }
            c12422x.m14684F(arrayList);
            editorialGroupingEpoxyController.add(c12422x);
        }
    }

    private final void buildTrackSwoosh(EditorialElement element, int index, InterfaceC11585S0 viewCtrl) {
        MediaEntity[] entities;
        String artistName;
        C14615s1 c14615s1;
        Attributes attributes;
        Relationship relationship;
        Meta meta;
        Metrics metrics;
        EditorialElement editorialElement = element;
        boolean z10 = true;
        InterfaceC11585S0 interfaceC11585S0 = viewCtrl;
        C3931c.b bVarAddSectionHeader = addSectionHeader(editorialElement, interfaceC11585S0, this.TRACK_SWOOSH_ROWS_ON_SCREEN * this.TRACK_SWOOSH_COLUMNS_ON_SCREEN);
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        if (relationships != null) {
            String str = "contents";
            Relationship relationship2 = relationships.get("contents");
            if (relationship2 == null || (entities = relationship2.getEntities()) == null) {
                return;
            }
            C12392C c12392c = new C12392C();
            c12392c.m14988p("element:" + editorialElement.getId() + ":carousel");
            c12392c.m14682D(this.TRACK_SWOOSH_ROWS_ON_SCREEN);
            c12392c.m14685G((float) this.TRACK_SWOOSH_COLUMNS_ON_SCREEN);
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
            c12392c.m14690L(this.peek + dimensionPixelSize);
            int i10 = this.endSpacing;
            c12392c.m14689K(new Carousel.C10380b(i10 - dimensionPixelSize, 0, i10, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
            c12392c.m14683E(editorialElement.getId());
            c12392c.m14686H(new C12423y(editorialElement, index, bVarAddSectionHeader));
            c12392c.m14688J(new C12424z(editorialElement, index, bVarAddSectionHeader));
            editorialElement.getId();
            editorialElement.getTitle();
            C21528a c21528a = new C21528a(entities, null, null);
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i11 = 0;
            int i12 = 0;
            while (i12 < length) {
                MediaEntity mediaEntity = entities[i12];
                int i13 = i11 + 1;
                C12357a.f44236a.getClass();
                int iM16313i = C12357a.m16313i(mediaEntity);
                Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                String recoId = (relationships2 == null || (relationship = relationships2.get(str)) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                C8543t c8543t = C19876d.f64268a;
                if (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (artistName = attributes.getArtistName()) == null) {
                    artistName = "";
                }
                boolean z11 = z10;
                String str2 = artistName;
                if (mediaEntity.getAttributes() != null) {
                    c14615s1 = new C14615s1();
                    int i14 = i11;
                    c14615s1.m14988p(mediaEntity.getId());
                    String title = mediaEntity.getTitle();
                    c14615s1.m14991t();
                    c14615s1.f50066L = title;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                    c14615s1.m14991t();
                    c14615s1.f50076a0 = zM15436g;
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    c14615s1.m14991t();
                    c14615s1.f50077b0 = zIsExplicit;
                    boolean zM28608F = C21972G0.m28608F(mediaEntity, !C18089d.m24080a().mo27165h(this.context));
                    c14615s1.m14991t();
                    c14615s1.f50078c0 = zM28608F;
                    c14615s1.m14991t();
                    c14615s1.f50068Q = str2;
                    String imageUrl = mediaEntity.getImageUrl();
                    c14615s1.m14991t();
                    c14615s1.f50081x = imageUrl;
                    c14615s1.m14991t();
                    c14615s1.f50074Y = z11;
                    String artworkBGColor = mediaEntity.getArtworkBGColor();
                    c14615s1.m14991t();
                    c14615s1.f50082y = artworkBGColor;
                    int contentType = mediaEntity.getContentType();
                    c14615s1.m14991t();
                    c14615s1.f50069T = contentType;
                    Long persistentId = mediaEntity.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    c14615s1.m14991t();
                    c14615s1.f50073X = jLongValue;
                    c14615s1.m14991t();
                    c14615s1.f50071V = iM16313i;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    c14615s1.m14991t();
                    c14615s1.f50070U = imageAspectRatio;
                    Integer numValueOf = Integer.valueOf(i14 % this.TRACK_SWOOSH_ROWS_ON_SCREEN);
                    c14615s1.m14991t();
                    c14615s1.f50067M = numValueOf;
                    editorialElement = element;
                    C12390A c12390a = new C12390A(mediaEntity, editorialElement, recoId, this, c21528a, interfaceC11585S0);
                    c14615s1.m14991t();
                    c14615s1.f50079k = c12390a;
                    C12391B c12391b = new C12391B(this, editorialElement, mediaEntity);
                    c14615s1.m14991t();
                    c14615s1.f50080l = c12391b;
                } else {
                    mediaEntity.getTitle();
                    c14615s1 = null;
                }
                if (c14615s1 != null) {
                    arrayList.add(c14615s1);
                }
                i12++;
                interfaceC11585S0 = viewCtrl;
                i11 = i13;
                str = str;
                z10 = true;
            }
            c12392c.m14684F(arrayList);
            add(c12392c);
        }
    }

    private final void buildWhitetailSwoosh(EditorialElement element, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        C15343t1 c15343t1;
        Relationship relationship;
        Meta meta;
        Metrics metrics;
        Relationship relationship2;
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this;
        EditorialElement editorialElement = element;
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship2 = relationships.get("contents")) == null) ? null : relationship2.getEntities();
        int i10 = editorialGroupingEpoxyController.WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN;
        InterfaceC11585S0 interfaceC11585S0 = viewCtrl;
        C3931c.b bVarAddSectionHeader = editorialGroupingEpoxyController.addSectionHeader(editorialElement, interfaceC11585S0, i10);
        if (entities != null) {
            C12397H c12397h = editorialGroupingEpoxyController.new C12397H();
            c12397h.m14988p("element:" + editorialElement.getId() + ":carousel");
            c12397h.m14685G((float) i10);
            c12397h.m14690L(editorialGroupingEpoxyController.peek);
            c12397h.m14689K(new Carousel.C10380b(editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), editorialGroupingEpoxyController.itemSpacing));
            c12397h.m14683E(editorialElement.getId());
            c12397h.m14686H(editorialGroupingEpoxyController.new C12393D(editorialElement, index, bVarAddSectionHeader));
            c12397h.m14688J(editorialGroupingEpoxyController.new C12394E(editorialElement, index, bVarAddSectionHeader));
            editorialElement.getId();
            editorialElement.getTitle();
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i11 = 0;
            while (i11 < length) {
                MediaEntity mediaEntity = entities[i11];
                C7753b c7753b = editorialGroupingEpoxyController.socialBadging;
                List<C8544u<String, String, String>> listM10232b = c7753b != null ? c7753b.m10232b(mediaEntity, badgingMap) : null;
                Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                String recoId = (relationships2 == null || (relationship = relationships2.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                if (mediaEntity.getAttributes() != null) {
                    c15343t1 = new C15343t1();
                    c15343t1.m14988p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity.getId());
                    String artworkBGColor = mediaEntity.getArtworkBGColor();
                    c15343t1.m14991t();
                    c15343t1.f51983y = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                    c15343t1.m14991t();
                    c15343t1.f51974U = numValueOf;
                    EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
                    c15343t1.m14991t();
                    c15343t1.f51970L = enumC12444i0;
                    String imageUrl = mediaEntity.getImageUrl();
                    c15343t1.m14991t();
                    c15343t1.f51982x = imageUrl;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    c15343t1.m14991t();
                    c15343t1.f51975V = imageAspectRatio;
                    Integer numValueOf2 = Integer.valueOf(editorialGroupingEpoxyController.defaultBindingComponent.mo16509b(mediaEntity.toCollectionItemView(null, false)));
                    c15343t1.m14991t();
                    c15343t1.f51969H = numValueOf2;
                    String title = mediaEntity.getTitle();
                    c15343t1.m14991t();
                    c15343t1.f51971M = title;
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    c15343t1.m14991t();
                    c15343t1.f51977X = zIsExplicit;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                    c15343t1.m14991t();
                    c15343t1.f51978Y = zM15436g;
                    String description = mediaEntity.getDescription();
                    c15343t1.m14991t();
                    c15343t1.f51972Q = description;
                    c15343t1.m14991t();
                    c15343t1.f51976W = listM10232b;
                    editorialGroupingEpoxyController = this;
                    editorialElement = element;
                    C12395F c12395f = new C12395F(mediaEntity, editorialElement, recoId, editorialGroupingEpoxyController, interfaceC11585S0);
                    c15343t1.m14991t();
                    c15343t1.f51980k = c12395f;
                    C12396G c12396g = editorialGroupingEpoxyController.new C12396G(editorialElement, mediaEntity);
                    c15343t1.m14991t();
                    c15343t1.f51981l = c12396g;
                } else {
                    mediaEntity.getTitle();
                    c15343t1 = null;
                }
                if (c15343t1 != null) {
                    arrayList.add(c15343t1);
                }
                i11++;
                interfaceC11585S0 = viewCtrl;
            }
            c12397h.m14684F(arrayList);
            editorialGroupingEpoxyController.add(c12397h);
        }
    }

    private final InterfaceC8239f getContainerViewItemsDataSource(MediaEntity[] contents) {
        return new C21528a(contents, null, null);
    }

    private final String getHeroImageViewArtworkUrl(MediaEntity entity, MediaEntity item) {
        String editorialArtworkImageUrl$default;
        String kind = entity.getKind();
        if (kind == null || Integer.parseInt(kind) != 320) {
            editorialArtworkImageUrl$default = MediaEntity.getEditorialArtworkImageUrl$default(item, Artwork.EditorialFlavor.SUBSCRIPTION_HERO, false, 2, null);
            if (editorialArtworkImageUrl$default == null) {
                editorialArtworkImageUrl$default = item.getEditorialArtworkImageUrl(Artwork.EditorialFlavor.SUBSCRIPTION_COVER, true);
            }
        } else {
            editorialArtworkImageUrl$default = entity.getImageUrl();
        }
        return C19120e.m25349j(editorialArtworkImageUrl$default, EnumC19326a.SPECIFIC_RECTANGLE);
    }

    private final String getHeroViewFooterArtworkImageUrl(Integer kind, MediaEntity item) {
        if (kind == null || kind.intValue() != 317) {
            return null;
        }
        int contentType = item.getContentType();
        if (contentType == 1 || contentType == 2 || contentType == 3 || contentType == 5 || contentType == 14 || contentType == 27 || contentType == 42) {
            return item.getImageUrl();
        }
        return null;
    }

    private final String getHeroViewFooterTitle(Integer kind, MediaEntity item, MediaEntity editorialItem) {
        Attributes attributes;
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        EditorialNotes editorialNotes4;
        if (kind == null || kind.intValue() != 317) {
            if (kind == null || kind.intValue() != 386) {
                if (kind == null || kind.intValue() != 394 || (attributes = editorialItem.getAttributes()) == null) {
                    return null;
                }
                return attributes.getDesignTag();
            }
            int contentType = item.getContentType();
            if (contentType == 1 || contentType == 2 || contentType == 3) {
                return item.getSubtitle();
            }
            return (contentType == 14 || contentType == 42) ? item.getSubtitle() : item.getTitle();
        }
        int contentType2 = item.getContentType();
        if (contentType2 != 11 && contentType2 != 12) {
            Attributes attributes2 = item.getAttributes();
            if (attributes2 == null || (editorialNotes4 = attributes2.getEditorialNotes()) == null) {
                return null;
            }
            return editorialNotes4.getShort();
        }
        Attributes attributes3 = item.getAttributes();
        String tagline = (attributes3 == null || (editorialNotes3 = attributes3.getEditorialNotes()) == null) ? null : editorialNotes3.getTagline();
        if (tagline == null || tagline.length() == 0) {
            Attributes attributes4 = item.getAttributes();
            if (attributes4 == null || (editorialNotes = attributes4.getEditorialNotes()) == null) {
                return null;
            }
            return editorialNotes.getStandard();
        }
        Attributes attributes5 = item.getAttributes();
        if (attributes5 == null || (editorialNotes2 = attributes5.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes2.getShort();
    }

    private final String getHeroViewSubTitle(MediaEntity item) {
        String artistName;
        String[] genreNames;
        String[] genreNames2;
        EditorialNotes editorialNotes;
        String tagline;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        String tagline2;
        EditorialNotes editorialNotes4;
        EditorialNotes editorialNotes5;
        String tagline3;
        EditorialNotes editorialNotes6;
        EditorialNotes editorialNotes7;
        String tagline4;
        int contentType = item.getContentType();
        if (contentType != 2) {
            if (contentType == 3 || contentType == 4) {
                return item.getSubtitle();
            }
            if (contentType == 6) {
                Attributes attributes = item.getAttributes();
                if (attributes == null || (genreNames = attributes.getGenreNames()) == null) {
                    return null;
                }
                return (String) C10075n.m14363W(0, genreNames);
            }
            if (contentType != 14 && contentType != 27) {
                if (contentType == 30) {
                    Attributes attributes2 = item.getAttributes();
                    if (attributes2 != null && (editorialNotes = attributes2.getEditorialNotes()) != null && (tagline = editorialNotes.getTagline()) != null) {
                        return tagline;
                    }
                    Attributes attributes3 = item.getAttributes();
                    if (attributes3 == null || (genreNames2 = attributes3.getGenreNames()) == null) {
                        return null;
                    }
                    return (String) C10075n.m14363W(0, genreNames2);
                }
                if (contentType == 33) {
                    Attributes attributes4 = item.getAttributes();
                    if (attributes4 != null && (editorialNotes3 = attributes4.getEditorialNotes()) != null && (tagline2 = editorialNotes3.getTagline()) != null) {
                        return tagline2;
                    }
                    Attributes attributes5 = item.getAttributes();
                    if (attributes5 == null || (editorialNotes2 = attributes5.getEditorialNotes()) == null) {
                        return null;
                    }
                    return editorialNotes2.getShort();
                }
                if (contentType != 8) {
                    if (contentType == 9) {
                        Attributes attributes6 = item.getAttributes();
                        if (attributes6 != null && (editorialNotes5 = attributes6.getEditorialNotes()) != null && (tagline3 = editorialNotes5.getTagline()) != null) {
                            return tagline3;
                        }
                        Attributes attributes7 = item.getAttributes();
                        if (attributes7 == null || (editorialNotes4 = attributes7.getEditorialNotes()) == null) {
                            return null;
                        }
                        return editorialNotes4.getStandard();
                    }
                    if (contentType != 11 && contentType != 12) {
                        return item.getSubtitle();
                    }
                    Attributes attributes8 = item.getAttributes();
                    if (attributes8 != null && (editorialNotes7 = attributes8.getEditorialNotes()) != null && (tagline4 = editorialNotes7.getTagline()) != null) {
                        return tagline4;
                    }
                    Attributes attributes9 = item.getAttributes();
                    if (attributes9 == null || (editorialNotes6 = attributes9.getEditorialNotes()) == null) {
                        return null;
                    }
                    return editorialNotes6.getShort();
                }
            }
        }
        Attributes attributes10 = item.getAttributes();
        if (attributes10 != null && (artistName = attributes10.getArtistName()) != null) {
            return artistName;
        }
        Attributes attributes11 = item.getAttributes();
        String uploadingArtistName = attributes11 != null ? attributes11.getUploadingArtistName() : null;
        if (uploadingArtistName != null) {
            return uploadingArtistName;
        }
        Attributes attributes12 = item.getAttributes();
        if (attributes12 != null) {
            return attributes12.getUploadingBrandName();
        }
        return null;
    }

    private final String getImageViewArtworkUrl(MediaEntity entity, MediaEntity item) {
        String editorialArtworkImageUrl$default;
        if (entity.getImageUrl() != null) {
            editorialArtworkImageUrl$default = entity.getImageUrl();
        } else {
            editorialArtworkImageUrl$default = MediaEntity.getEditorialArtworkImageUrl$default(item, Artwork.EditorialFlavor.SUBSCRIPTION_HERO, false, 2, null);
            if (editorialArtworkImageUrl$default == null) {
                editorialArtworkImageUrl$default = item.getEditorialArtworkImageUrl(Artwork.EditorialFlavor.SUBSCRIPTION_COVER, true);
            }
        }
        return C19120e.m25349j(editorialArtworkImageUrl$default, EnumC19326a.SPECIFIC_RECTANGLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logEditorialElementImpression(EditorialElement element, int index, C3931c.b seeAllImpression, String recoDataSetId) {
        C3932d c3932d;
        C3931c.b bVarM16932c = C13332c.m16932c(element, null, index, "shelf", recoDataSetId, null, 96);
        C3932d c3932d2 = this.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6038k(bVarM16932c.m6022a(), null);
        }
        if (seeAllImpression == null || (c3932d = this.impressionLogger) == null) {
            return;
        }
        c3932d.m6038k(seeAllImpression.m6022a(), element.getId());
    }

    public static /* synthetic */ void logEditorialElementImpression$default(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, int i10, C3931c.b bVar, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logEditorialElementImpression");
        }
        if ((i11 & 8) != 0) {
            str = null;
        }
        editorialGroupingEpoxyController.logEditorialElementImpression(editorialElement, i10, bVar, str);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    private final MediaEntity[] removeMissingContent(MediaEntity[] contents) {
        Relationship relationship;
        ArrayList arrayList = new ArrayList();
        if (contents != null) {
            for (MediaEntity mediaEntity : contents) {
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
                if ((entities != null ? (MediaEntity) C10075n.m14359S(entities) : null) != null) {
                    arrayList.add(mediaEntity);
                } else if (mediaEntity.getAttributes() != null) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if ((attributes != null ? attributes.getLink() : null) != null) {
                        arrayList.add(mediaEntity);
                    }
                }
            }
        }
        return (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
    }

    private final boolean shouldShowSeeAll(EditorialElement element, int numOfItemOnScreen) {
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        Map<String, Relationship> relationships = element.getRelationships();
        MediaEntity mediaEntity = null;
        MediaEntity[] entities2 = (relationships == null || (relationship2 = relationships.get("contents")) == null) ? null : relationship2.getEntities();
        Map<String, Relationship> relationships2 = element.getRelationships();
        if (relationships2 != null && (relationship = relationships2.get(EditorialElement.Relationship.ROOM)) != null && (entities = relationship.getEntities()) != null) {
            mediaEntity = (MediaEntity) C10075n.m14359S(entities);
        }
        return (mediaEntity == null || entities2 == null || entities2.length == 0 || entities2.length <= numOfItemOnScreen) ? false : true;
    }

    public final void addDivider(String idStr) {
        C19981l.m26525g(idStr, "idStr");
        C10597V c10597v = new C10597V();
        c10597v.m14988p(idStr);
        float dimension = this.context.getResources().getDimension(R.dimen.endMargin);
        c10597v.m15216O(dimension);
        c10597v.m15215N(dimension);
        add(c10597v);
    }

    public void addHeader(Attributes attributes, C7739o0 extras) {
        String str = extras != null ? extras.f26421c : null;
        if (str != null) {
            CommonHeaderCollectionItem commonHeaderCollectionItem = new CommonHeaderCollectionItem(str);
            C12375f0 c12375f0 = new C12375f0();
            c12375f0.m14988p("header");
            c12375f0.m14991t();
            c12375f0.f44308l = commonHeaderCollectionItem;
            add(c12375f0);
        }
    }

    public final C3931c.b addSectionHeader(EditorialElement element, InterfaceC11585S0 viewCtrl, int numberOfItemsOnScreen) {
        Relationship relationship;
        MediaEntity[] entities;
        C19981l.m26525g(element, "element");
        C19981l.m26525g(viewCtrl, "viewCtrl");
        Map<String, Relationship> relationships = element.getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get(Relationship.PRIMARY_CONTENT)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
        boolean zShouldShowSeeAll = shouldShowSeeAll(element, numberOfItemsOnScreen);
        C8543t c8543t = C19876d.f64268a;
        C19876d.a.m26333a(this, this.context, this.defaultBindingComponent, element, mediaEntity, viewCtrl, element.getTitle(), Boolean.valueOf(zShouldShowSeeAll), true);
        return null;
    }

    public void buildExpandedSwoosh(Attributes attributes, EditorialElement element, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        C15603v1 c15603v1;
        Relationship relationship2;
        Meta meta;
        Metrics metrics;
        Relationship relationship3;
        EditorialElement element2 = element;
        C19981l.m26525g(element2, "element");
        C19981l.m26525g(viewCtrl, "viewCtrl");
        C3931c.b bVarAddSectionHeader = addSectionHeader(element2, viewCtrl, this.EXPANDED_SWOOSH_ROWS_TWO * this.EXPANDED_SWOOSH_COLUMNS_TWO);
        Map<String, Relationship> relationships = element2.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        Map<String, Relationship> relationships2 = element2.getRelationships();
        if (relationships2 != null && (relationship3 = relationships2.get("contents")) != null) {
            relationship3.getTitle();
        }
        C12405g c12405g = new C12405g();
        c12405g.m14988p("element:" + element2.getId() + ":carousel");
        c12405g.m14682D(this.EXPANDED_SWOOSH_ROWS_TWO);
        c12405g.m14685G((float) this.EXPANDED_SWOOSH_COLUMNS_TWO);
        c12405g.m14690L(this.peek);
        int i10 = this.endSpacing;
        c12405g.m14689K(new Carousel.C10380b(i10, 0, i10, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
        c12405g.m14683E(element2.getId());
        c12405g.m14686H(new C12400b(element2, index, bVarAddSectionHeader));
        c12405g.m14688J(new C12401c(element2, index, bVarAddSectionHeader));
        element2.getId();
        element2.getTitle();
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            C7753b c7753b = this.socialBadging;
            List<C8544u<String, String, String>> listM10232b = c7753b != null ? c7753b.m10232b(mediaEntity, badgingMap) : null;
            Map<String, Relationship> relationships3 = element2.getRelationships();
            String recoId = (relationships3 == null || (relationship2 = relationships3.get("contents")) == null || (meta = relationship2.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
            if (mediaEntity.getAttributes() != null) {
                C15603v1 c15603v2 = new C15603v1();
                c15603v2.m14988p("element:" + element2.getId() + ":relationship:" + mediaEntity.getId());
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                c15603v2.m14991t();
                c15603v2.f52893H = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                c15603v2.m14991t();
                c15603v2.f52899V = numValueOf;
                EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
                c15603v2.m14991t();
                c15603v2.f52895M = enumC12444i0;
                String imageUrl = mediaEntity.getImageUrl();
                c15603v2.m14991t();
                c15603v2.f52911y = imageUrl;
                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                c15603v2.m14991t();
                c15603v2.f52900W = imageAspectRatio;
                Integer numValueOf2 = Integer.valueOf(this.defaultBindingComponent.mo16509b(mediaEntity.toCollectionItemView(null, false)));
                c15603v2.m14991t();
                c15603v2.f52894L = numValueOf2;
                String title = mediaEntity.getTitle();
                c15603v2.m14991t();
                c15603v2.f52896Q = title;
                boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                c15603v2.m14991t();
                c15603v2.f52903Z = zM15436g;
                boolean zIsExplicit = mediaEntity.isExplicit();
                c15603v2.m14991t();
                c15603v2.f52902Y = zIsExplicit;
                String subtitle = mediaEntity.getSubtitle();
                c15603v2.m14991t();
                c15603v2.f52897T = subtitle;
                c15603v2.m14991t();
                c15603v2.f52901X = listM10232b;
                element2 = element;
                C12402d c12402d = new C12402d(mediaEntity, element2, recoId, this, viewCtrl);
                c15603v2.m14991t();
                c15603v2.f52908k = c12402d;
                C12403e c12403e = new C12403e();
                c15603v2.m14991t();
                c15603v2.f52909l = c12403e;
                C12404f c12404f = new C12404f(element2, mediaEntity);
                c15603v2.m14991t();
                c15603v2.f52910x = c12404f;
                c15603v1 = c15603v2;
            } else {
                mediaEntity.getTitle();
                c15603v1 = null;
            }
            if (c15603v1 != null) {
                arrayList.add(c15603v1);
            }
        }
        c12405g.m14684F(arrayList);
        add(c12405g);
    }

    @Override // com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Attributes attributes, List<? extends EditorialElement> list, C7739o0 c7739o0, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>> map) {
        buildModels(attributes, list, c7739o0, (Map<String, ? extends List<C15588t0<String, SocialProfile>>>) map);
    }

    public final C22245W2 getDefaultBindingComponent() {
        return this.defaultBindingComponent;
    }

    public final C3932d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final int getSTANDARD_SWOOSH_ITEMS_ON_SCREEN() {
        return this.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
    }

    public InterfaceC11585S0 getViewController(Context ctx, MediaEntity parent) {
        C19981l.m26525g(ctx, "ctx");
        C11950t0 c11950t0 = new C11950t0(ctx, null);
        c11950t0.f42965W = parent;
        return c11950t0;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6028a(recyclerView);
        } else {
            this.mImpressionRecyclerViews.add(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6040m(recyclerView);
        } else {
            this.mImpressionRecyclerViews.remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
    }

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
        Iterator<RecyclerView> it = this.mImpressionRecyclerViews.iterator();
        while (it.hasNext()) {
            if (c3932d != null) {
                c3932d.m6028a(it.next());
            }
            it.remove();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public void buildModels(Attributes attributes, List<? extends EditorialElement> data, C7739o0 extras, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap) {
        Attributes attributes2;
        Map<String, ? extends List<C15588t0<String, SocialProfile>>> map;
        Relationship relationship;
        Meta meta;
        Metrics metrics;
        Relationship relationship2;
        Meta meta2;
        Metrics metrics2;
        Relationship relationship3;
        Meta meta3;
        Metrics metrics3;
        Relationship relationship4;
        Meta meta4;
        Metrics metrics4;
        Relationship relationship5;
        Meta meta5;
        Metrics metrics5;
        Relationship relationship6;
        Meta meta6;
        Metrics metrics6;
        addHeader(attributes, extras);
        addDivider("header-divider");
        if (data != null) {
            int i10 = 0;
            for (Object obj : data) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                EditorialElement editorialElement = (EditorialElement) obj;
                String kind = editorialElement.getKind();
                Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
                InterfaceC11585S0 viewController = this.getViewController(this.context, editorialElement);
                if (numValueOf != null && numValueOf.intValue() == 326) {
                    editorialElement.getTitle();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship2 = relationships.get("contents")) != null && (meta2 = relationship2.getMeta()) != null && (metrics2 = meta2.getMetrics()) != null) {
                        metrics2.getRecoId();
                    }
                    String displayStyle = editorialElement.getDisplayStyle();
                    if (C19981l.m26521c(displayStyle, EditorialElement.DisplayStyle.COMPACT)) {
                        this.buildStandardSwoosh(editorialElement, badgingMap, i10, viewController);
                        attributes2 = attributes;
                        map = badgingMap;
                    } else if (C19981l.m26521c(displayStyle, EditorialElement.DisplayStyle.EXPANDED)) {
                        editorialElement.getTitle();
                        Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                        if (relationships2 != null && (relationship = relationships2.get("contents")) != null && (meta = relationship.getMeta()) != null && (metrics = meta.getMetrics()) != null) {
                            metrics.getRecoId();
                        }
                        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this;
                        attributes2 = attributes;
                        map = badgingMap;
                        editorialGroupingEpoxyController.buildExpandedSwoosh(attributes2, editorialElement, map, i10, viewController);
                        this = editorialGroupingEpoxyController;
                    } else {
                        attributes2 = attributes;
                        map = badgingMap;
                        editorialElement.getDisplayStyle();
                    }
                } else {
                    attributes2 = attributes;
                    map = badgingMap;
                    if (numValueOf != null && numValueOf.intValue() == 387) {
                        editorialElement.getTitle();
                        Map<String, Relationship> relationships3 = editorialElement.getRelationships();
                        if (relationships3 != null && (relationship6 = relationships3.get("contents")) != null && (meta6 = relationship6.getMeta()) != null && (metrics6 = meta6.getMetrics()) != null) {
                            metrics6.getRecoId();
                        }
                        this.buildWhitetailSwoosh(editorialElement, map, i10, viewController);
                    } else if (numValueOf != null && numValueOf.intValue() == 385) {
                        editorialElement.getTitle();
                        Map<String, Relationship> relationships4 = editorialElement.getRelationships();
                        if (relationships4 != null && (relationship5 = relationships4.get("contents")) != null && (meta5 = relationship5.getMeta()) != null && (metrics5 = meta5.getMetrics()) != null) {
                            metrics5.getRecoId();
                        }
                        this.buildStandardBrickRow(editorialElement, map, i10, viewController);
                    } else if (numValueOf != null && numValueOf.intValue() == 391) {
                        this.buildLinksList(editorialElement, i10, viewController);
                    } else if (numValueOf != null && numValueOf.intValue() == 327) {
                        editorialElement.getTitle();
                        Map<String, Relationship> relationships5 = editorialElement.getRelationships();
                        if (relationships5 != null && (relationship4 = relationships5.get("contents")) != null && (meta4 = relationship4.getMeta()) != null && (metrics4 = meta4.getMetrics()) != null) {
                            metrics4.getRecoId();
                        }
                        this.buildTrackSwoosh(editorialElement, i10, viewController);
                    } else if ((numValueOf != null && numValueOf.intValue() == 345) || (numValueOf != null && numValueOf.intValue() == 316)) {
                        editorialElement.getTitle();
                        Map<String, Relationship> relationships6 = editorialElement.getRelationships();
                        if (relationships6 != null && (relationship3 = relationships6.get("contents")) != null && (meta3 = relationship3.getMeta()) != null && (metrics3 = meta3.getMetrics()) != null) {
                            metrics3.getRecoId();
                        }
                        this.buildHeroView(editorialElement, i10, viewController);
                    }
                }
                attributes = attributes2;
                badgingMap = map;
                i10 = i11;
            }
        }
    }
}
