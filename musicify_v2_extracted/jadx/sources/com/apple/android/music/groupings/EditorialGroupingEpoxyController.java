package com.apple.android.music.groupings;

import N8.c;
import N8.d;
import X8.ViewOnClickListenerC2722f;
import X8.ViewOnClickListenerC2725i;
import X8.ViewOnClickListenerC2727k;
import X8.ViewOnClickListenerC2729m;
import X8.ViewOnLongClickListenerC2723g;
import X8.ViewOnLongClickListenerC2728l;
import X8.ViewOnLongClickListenerC2730n;
import X8.o0;
import Xa.b;
import Z6.f;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.Typed4EpoxyController;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.g0;
import com.airbnb.epoxy.i0;
import com.apple.android.music.C3573d1;
import com.apple.android.music.C3589f0;
import com.apple.android.music.C4037r0;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.V;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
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
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.Link;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.s1;
import com.apple.android.music.t1;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.utils.f1;
import com.apple.android.music.v1;
import com.apple.android.music.z1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import p179i7.e;
import p338q8.AbstractC6219ye;
import p338q8.G0;
import p338q8.G8;
import p338q8.Ge;
import p338q8.Ic;
import p338q8.Me;
import p338q8.Ue;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\t*\u0001w\b\u0017\u0018\u0000 }2F\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0005\u0012&\u0012$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00060\u0001:\u0001~B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J]\u0010\u001c\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010%\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010'\u001a\u00020!H\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0007H\u0004¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020#2\u0006\u0010.\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102JQ\u00103\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b3\u00104JQ\u00105\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b5\u00104J'\u00106\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0004\u0018\u00010\u00072\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020/2\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020/2\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b>\u0010=J#\u0010@\u001a\u0004\u0018\u00010\u00072\b\u0010?\u001a\u0004\u0018\u00010!2\u0006\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b@\u0010AJ+\u0010C\u001a\u0004\u0018\u00010\u00072\b\u0010?\u001a\u0004\u0018\u00010!2\u0006\u00108\u001a\u00020/2\u0006\u0010B\u001a\u00020/H\u0002¢\u0006\u0004\bC\u0010DJ#\u0010G\u001a\b\u0012\u0004\u0012\u00020/0E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020/0EH\u0002¢\u0006\u0004\bG\u0010HJQ\u0010I\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bI\u00104J'\u0010J\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bJ\u00107J\u001d\u0010L\u001a\u00020K2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020/0EH\u0002¢\u0006\u0004\bL\u0010MJ'\u0010N\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bN\u00107J5\u0010Q\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\b\u0010O\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010U\u001a\u00020T2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010S\u001a\u00020!H\u0002¢\u0006\u0004\bU\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010WR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010XR\u001a\u0010Y\u001a\u00020!8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0014\u0010]\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010ZR\u0014\u0010^\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010ZR\u0014\u0010_\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010ZR\u0014\u0010`\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010ZR\u0014\u0010a\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010ZR\u0014\u0010b\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\bb\u0010ZR\u0014\u0010c\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\bc\u0010ZR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010h\u001a\u00020g8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00120l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR.\u0010q\u001a\u0004\u0018\u00010o2\b\u0010p\u001a\u0004\u0018\u00010o8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010z\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010ZR\u0014\u0010{\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010ZR\u0014\u0010|\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010Z¨\u0006\u007f"}, d2 = {"Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;", "Lcom/airbnb/epoxy/Typed4EpoxyController;", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "LX8/o0;", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Landroid/content/Context;", "context", "LXa/b;", "socialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "attributes", "data", "extras", "badgingMap", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V", "addHeader", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V", "element", "", "index", "Lcom/apple/android/music/common/S0;", "viewCtrl", "buildExpandedSwoosh", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "numberOfItemsOnScreen", "LN8/c$b;", "addSectionHeader", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;", "idStr", "addDivider", "(Ljava/lang/String;)V", "ctx", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "parent", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "buildStandardSwoosh", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "buildWhitetailSwoosh", "buildHeroView", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V", LookupType.ITEM, "getHeroViewSubTitle", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "entity", "getHeroImageViewArtworkUrl", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getImageViewArtworkUrl", "kind", "getHeroViewFooterArtworkImageUrl", "(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "editorialItem", "getHeroViewFooterTitle", "(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "", "contents", "removeMissingContent", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "buildStandardBrickRow", "buildTrackSwoosh", "LZ6/f;", "getContainerViewItemsDataSource", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)LZ6/f;", "buildLinksList", "seeAllImpression", "recoDataSetId", "logEditorialElementImpression", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V", "numOfItemOnScreen", "", "shouldShowSeeAll", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)Z", "Landroid/content/Context;", "LXa/b;", "STANDARD_SWOOSH_ITEMS_ON_SCREEN", "I", "getSTANDARD_SWOOSH_ITEMS_ON_SCREEN", "()I", "STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE", "WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN", "EXPANDED_SWOOSH_ROWS_TWO", "EXPANDED_SWOOSH_COLUMNS_TWO", "TRACK_SWOOSH_COLUMNS_ON_SCREEN", "TRACK_SWOOSH_ROWS_ON_SCREEN", "STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO", "", "BRICK_ROW_ARTWORK_ASPECT_RATIO", "F", "Lq8/W2;", "defaultBindingComponent", "Lq8/W2;", "getDefaultBindingComponent", "()Lq8/W2;", "", "mImpressionRecyclerViews", "Ljava/util/Set;", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "com/apple/android/music/groupings/EditorialGroupingEpoxyController$I", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;", "endSpacing", "itemSpacing", "peek", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class EditorialGroupingEpoxyController extends Typed4EpoxyController<Attributes, List<? extends EditorialElement>, o0, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>>> {
    public static final int $stable = 8;
    private static final C3594a Companion = new C3594a();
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
    private final W2 defaultBindingComponent;
    private final int endSpacing;
    private d impressionLogger;
    private final int itemSpacing;
    private final Set<RecyclerView> mImpressionRecyclerViews;
    private final I mRecyclerViewAttachStateChangeListener;
    private final int peek;
    private final b socialBadging;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A implements b0<s1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p318p7.a f43139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ S0 f43140f;

        public A(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, p318p7.a aVar, S0 s10) {
            this.f43135a = mediaEntity;
            this.f43136b = editorialElement;
            this.f43137c = str;
            this.f43138d = editorialGroupingEpoxyController;
            this.f43139e = aVar;
            this.f43140f = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC6219ye abstractC6219ye = viewDataBinding instanceof AbstractC6219ye ? (AbstractC6219ye) viewDataBinding : null;
            if (abstractC6219ye != null) {
                p318p7.a aVar3 = this.f43139e;
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f43138d;
                final String str = this.f43137c;
                ViewOnClickListenerC2729m viewOnClickListenerC2729m = new ViewOnClickListenerC2729m(aVar3, i10, editorialGroupingEpoxyController, str);
                View view = abstractC6219ye.f30564d;
                view.setOnClickListener(viewOnClickListenerC2729m);
                final MediaEntity mediaEntity = this.f43135a;
                final S0 s10 = this.f43140f;
                view.setOnLongClickListener(new ViewOnLongClickListenerC2730n(s10, mediaEntity, i10, str, 0));
                abstractC6219ye.f73974c0.setOnClickListener(new View.OnClickListener() { // from class: X8.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Bundle bundleB = A.b.b(view2);
                        bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f62964a;
                        s10.q(mediaEntity, view2, i10, bundleB);
                    }
                });
                EditorialElement editorialElement = this.f43136b;
                c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6219ye.f30564d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B implements i0<s1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43143c;

        public B(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f43141a = mediaEntity;
            this.f43142b = editorialElement;
            this.f43143c = editorialGroupingEpoxyController;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                String recoId = null;
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
                if (me2 != null) {
                    Object tag = me2.f30564d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f43142b;
                    String id2 = editorialElement.getId();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship = relationships.get("contents")) != null && (meta = relationship.getMeta()) != null && (metrics = meta.getMetrics()) != null) {
                        recoId = metrics.getRecoId();
                    }
                    c.b bVarC = com.apple.android.music.metrics.c.c(this.f43141a, me2.f30564d, iIntValue, "ShelfItem", id2, recoId, 64);
                    d impressionLogger = this.f43143c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends p054c8.a {
        public C() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43148d;

        public D(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43146b = editorialElement;
            this.f43147c = i10;
            this.f43148d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f43146b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43147c, this.f43148d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43152d;

        public E(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43150b = editorialElement;
            this.f43151c = i10;
            this.f43152d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f43150b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43151c, this.f43152d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F implements b0<t1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ S0 f43157e;

        public F(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, S0 s10) {
            this.f43153a = mediaEntity;
            this.f43154b = editorialElement;
            this.f43155c = str;
            this.f43156d = editorialGroupingEpoxyController;
            this.f43157e = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Ge ge2 = viewDataBinding instanceof Ge ? (Ge) viewDataBinding : null;
            if (ge2 != null) {
                final MediaEntity mediaEntity = this.f43153a;
                final S0 s10 = this.f43157e;
                final String str = this.f43155c;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Bundle bundleB = A.b.b(view);
                        bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f62964a;
                        s10.j(mediaEntity, view, i10, bundleB);
                    }
                };
                ConstraintLayout constraintLayout = ge2.f70043b0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.q
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Bundle bundleB = A.b.b(view);
                        bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f62964a;
                        return s10.q(mediaEntity, view, i10, bundleB);
                    }
                });
                EditorialElement editorialElement = this.f43154b;
                c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, ge2.f30564d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                d impressionLogger = this.f43156d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                ge2.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G implements i0<t1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43160c;

        public G(EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f43159b = mediaEntity;
            this.f43160c = editorialElement;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                b bVar = editorialGroupingEpoxyController.socialBadging;
                MediaEntity mediaEntity = this.f43159b;
                if (bVar != null) {
                    bVar.a(mediaEntity);
                }
                String recoId = null;
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Ge ge2 = viewDataBinding instanceof Ge ? (Ge) viewDataBinding : null;
                if (ge2 != null) {
                    Object tag = ge2.f30564d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f43160c;
                    String id2 = editorialElement.getId();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship = relationships.get("contents")) != null && (meta = relationship.getMeta()) != null && (metrics = meta.getMetrics()) != null) {
                        recoId = metrics.getRecoId();
                    }
                    c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, ge2.f30564d, iIntValue, "ShelfItem", id2, recoId, 64);
                    d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends p054c8.a {
        public H() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I implements View.OnAttachStateChangeListener {
        public I() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.a((RecyclerView) v9);
                } else {
                    editorialGroupingEpoxyController.mImpressionRecyclerViews.add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m((RecyclerView) v9);
                } else {
                    editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(v9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3594a {
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3595b implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43166d;

        public C3595b(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43164b = editorialElement;
            this.f43165c = i10;
            this.f43166d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f43164b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43165c, this.f43166d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3596c implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43170d;

        public C3596c(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43168b = editorialElement;
            this.f43169c = i10;
            this.f43170d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f43168b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43169c, this.f43170d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3597d implements b0<v1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43174d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ S0 f43175e;

        public C3597d(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, S0 s10) {
            this.f43171a = mediaEntity;
            this.f43172b = editorialElement;
            this.f43173c = str;
            this.f43174d = editorialGroupingEpoxyController;
            this.f43175e = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
            if (me2 != null) {
                ConstraintLayout constraintLayout = me2.f70586c0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f43174d;
                layoutParams.height = editorialGroupingEpoxyController.context.getResources().getInteger(R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final S0 s10 = this.f43175e;
                final MediaEntity mediaEntity = this.f43171a;
                final String str = this.f43173c;
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: X8.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Bundle bundleB = A.b.b(view);
                        bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f62964a;
                        s10.j(mediaEntity, view, i10, bundleB);
                    }
                });
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.e
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Bundle bundleB = A.b.b(view);
                        bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f62964a;
                        return s10.q(mediaEntity, view, i10, bundleB);
                    }
                });
                EditorialElement editorialElement = this.f43172b;
                c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                me2.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3598e implements g0<v1, AbstractC3235l.a> {
        public C3598e() {
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
            if (me2 != null) {
                me2.f70586c0.getLayoutParams().height = EditorialGroupingEpoxyController.this.context.getResources().getInteger(R.integer.custom_wrap_content);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3599f implements i0<v1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43179c;

        public C3599f(EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f43178b = mediaEntity;
            this.f43179c = editorialElement;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                b bVar = editorialGroupingEpoxyController.socialBadging;
                MediaEntity mediaEntity = this.f43178b;
                if (bVar != null) {
                    bVar.a(mediaEntity);
                }
                String recoId = null;
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
                if (me2 != null) {
                    Object tag = me2.f30564d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f43179c;
                    String id2 = editorialElement.getId();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship = relationships.get("contents")) != null && (meta = relationship.getMeta()) != null && (metrics = meta.getMetrics()) != null) {
                        recoId = metrics.getRecoId();
                    }
                    c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, iIntValue, "ShelfItem", id2, recoId, 64);
                    d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3600g extends p054c8.a {
        public C3600g() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3601h implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43183c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Relationship f43184d;

        public C3601h(EditorialElement editorialElement, int i10, Relationship relationship) {
            this.f43182b = editorialElement;
            this.f43183c = i10;
            this.f43184d = relationship;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Meta meta;
            Metrics metrics;
            Relationship relationship = this.f43184d;
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f43182b, this.f43183c, null, (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingEpoxyController$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3602i implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Relationship f43188d;

        public C3602i(EditorialElement editorialElement, int i10, Relationship relationship) {
            this.f43186b = editorialElement;
            this.f43187c = i10;
            this.f43188d = relationship;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Metrics metrics;
            if (i10 == 0) {
                Meta meta = this.f43188d.getMeta();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f43186b, this.f43187c, null, (meta == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements b0<C3573d1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f43192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f43193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ S0 f43195g;

        public j(MediaEntity mediaEntity, MediaEntity mediaEntity2, EditorialElement editorialElement, String str, String str2, EditorialGroupingEpoxyController editorialGroupingEpoxyController, S0 s10) {
            this.f43189a = mediaEntity;
            this.f43190b = mediaEntity2;
            this.f43191c = editorialElement;
            this.f43192d = str;
            this.f43193e = str2;
            this.f43194f = editorialGroupingEpoxyController;
            this.f43195g = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Ic ic2 = viewDataBinding instanceof Ic ? (Ic) viewDataBinding : null;
            if (ic2 != null) {
                MediaEntity mediaEntity = this.f43189a;
                S0 s10 = this.f43195g;
                String str = this.f43192d;
                ViewOnClickListenerC2722f viewOnClickListenerC2722f = new ViewOnClickListenerC2722f(s10, mediaEntity, i10, str, 0);
                ConstraintLayout constraintLayout = ic2.f70175a0;
                constraintLayout.setOnClickListener(viewOnClickListenerC2722f);
                constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC2723g(s10, mediaEntity, i10, str, 0));
                String str2 = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null) instanceof Link ? OfferKt.LINK_OFFER : "ShelfItem";
                EditorialElement editorialElement = this.f43191c;
                c.b bVarB = com.apple.android.music.metrics.c.b(this.f43190b, ic2.f30564d, i10, str2, editorialElement.getId(), str, this.f43193e);
                d impressionLogger = this.f43194f.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarB.a(), editorialElement.getId());
                }
                ic2.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements i0<C3573d1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43198c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43199d;

        public k(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, MediaEntity mediaEntity, String str) {
            this.f43196a = mediaEntity;
            this.f43197b = editorialElement;
            this.f43198c = str;
            this.f43199d = editorialGroupingEpoxyController;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Ic ic2 = viewDataBinding instanceof Ic ? (Ic) viewDataBinding : null;
                if (ic2 != null) {
                    Object tag = ic2.f30564d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f43197b;
                    c.b bVarC = com.apple.android.music.metrics.c.c(this.f43196a, ic2.f30564d, iIntValue, "ShelfItem", editorialElement.getId(), this.f43198c, 64);
                    d impressionLogger = this.f43199d.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p054c8.a {
        public l() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements b0<C4037r0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S0 f43201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Link f43202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f43204d;

        public m(S0 s10, com.apple.android.music.mediaapi.models.Link link, int i10, int i11) {
            this.f43201a = s10;
            this.f43202b = link;
            this.f43203c = i10;
            this.f43204d = i11;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            G8 g10 = viewDataBinding instanceof G8 ? (G8) viewDataBinding : null;
            if (g10 != null) {
                final com.apple.android.music.mediaapi.models.Link link = this.f43202b;
                final S0 s10 = this.f43201a;
                final int i11 = this.f43203c;
                final int i12 = this.f43204d;
                g10.f70011X.setOnClickListener(new View.OnClickListener() { // from class: X8.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CollectionItemView collectionItemView$default = com.apple.android.music.mediaapi.models.Link.toCollectionItemView$default(link, null, 1, null);
                        s10.z(i11 + i12, view, collectionItemView$default);
                    }
                });
                g10.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements i0<C4037r0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Link f43205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43206b;

        public n(com.apple.android.music.mediaapi.models.Link link, EditorialElement editorialElement) {
            this.f43205a = link;
            this.f43206b = editorialElement;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                G8 g10 = viewDataBinding instanceof G8 ? (G8) viewDataBinding : null;
                if (g10 != null) {
                    View view = g10.f30564d;
                    Object tag = view.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    com.apple.android.music.metrics.c.a(this.f43205a, view, num != null ? num.intValue() : -1, this.f43206b);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Relationship f43211e;

        public o(EditorialElement editorialElement, int i10, c.b bVar, Relationship relationship) {
            this.f43208b = editorialElement;
            this.f43209c = i10;
            this.f43210d = bVar;
            this.f43211e = relationship;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Meta meta;
            Metrics metrics;
            Relationship relationship = this.f43211e;
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f43208b, this.f43209c, this.f43210d, (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Relationship f43216e;

        public p(EditorialElement editorialElement, int i10, c.b bVar, Relationship relationship) {
            this.f43213b = editorialElement;
            this.f43214c = i10;
            this.f43215d = bVar;
            this.f43216e = relationship;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                Relationship relationship = this.f43216e;
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(this.f43213b, this.f43214c, this.f43215d, (relationship == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements b0<z1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ S0 f43221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43222f;

        public q(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, S0 s10, MediaEntity mediaEntity2) {
            this.f43217a = mediaEntity;
            this.f43218b = editorialElement;
            this.f43219c = str;
            this.f43220d = editorialGroupingEpoxyController;
            this.f43221e = s10;
            this.f43222f = mediaEntity2;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Ue ue2 = viewDataBinding instanceof Ue ? (Ue) viewDataBinding : null;
            if (ue2 != null) {
                final MediaEntity mediaEntity = this.f43222f;
                final S0 s10 = this.f43221e;
                final String str = this.f43219c;
                ViewOnClickListenerC2725i viewOnClickListenerC2725i = new ViewOnClickListenerC2725i(s10, mediaEntity, i10, str, 0);
                ConstraintLayout constraintLayout = ue2.f71272a0;
                constraintLayout.setOnClickListener(viewOnClickListenerC2725i);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.j
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Bundle bundleB = A.b.b(view);
                        bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                        Unit unit = Unit.f62964a;
                        return s10.q(mediaEntity, view, i10, bundleB);
                    }
                });
                EditorialElement editorialElement = this.f43218b;
                c.b bVarC = com.apple.android.music.metrics.c.c(this.f43217a, ue2.f30564d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                d impressionLogger = this.f43220d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                ue2.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r implements i0<z1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43225c;

        public r(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, MediaEntity mediaEntity) {
            this.f43223a = mediaEntity;
            this.f43224b = editorialElement;
            this.f43225c = editorialGroupingEpoxyController;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Ue ue2 = viewDataBinding instanceof Ue ? (Ue) viewDataBinding : null;
                if (ue2 != null) {
                    Object tag = ue2.f30564d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f43224b;
                    c.b bVarC = com.apple.android.music.metrics.c.c(this.f43223a, ue2.f30564d, iIntValue, "ShelfItem", editorialElement.getId(), null, 96);
                    d impressionLogger = this.f43225c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends p054c8.a {
        public s() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43230d;

        public t(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43228b = editorialElement;
            this.f43229c = i10;
            this.f43230d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f43228b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43229c, this.f43230d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43234d;

        public u(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43232b = editorialElement;
            this.f43233c = i10;
            this.f43234d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f43232b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43233c, this.f43234d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v implements b0<v1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialGroupingEpoxyController f43238d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ S0 f43239e;

        public v(MediaEntity mediaEntity, EditorialElement editorialElement, String str, EditorialGroupingEpoxyController editorialGroupingEpoxyController, S0 s10) {
            this.f43235a = mediaEntity;
            this.f43236b = editorialElement;
            this.f43237c = str;
            this.f43238d = editorialGroupingEpoxyController;
            this.f43239e = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
            if (me2 != null) {
                MediaEntity mediaEntity = this.f43235a;
                S0 s10 = this.f43239e;
                String str = this.f43237c;
                ViewOnClickListenerC2727k viewOnClickListenerC2727k = new ViewOnClickListenerC2727k(s10, mediaEntity, i10, str, 0);
                ConstraintLayout constraintLayout = me2.f70586c0;
                constraintLayout.setOnClickListener(viewOnClickListenerC2727k);
                constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC2728l(s10, mediaEntity, i10, str, 0));
                EditorialElement editorialElement = this.f43236b;
                c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, i10, "ShelfItem", editorialElement.getId(), str, 64);
                d impressionLogger = this.f43238d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                me2.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w implements i0<v1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f43243d;

        public w(EditorialElement editorialElement, MediaEntity mediaEntity, String str) {
            this.f43241b = mediaEntity;
            this.f43242c = editorialElement;
            this.f43243d = str;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
                b bVar = editorialGroupingEpoxyController.socialBadging;
                MediaEntity mediaEntity = this.f43241b;
                if (bVar != null) {
                    bVar.a(mediaEntity);
                }
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
                if (me2 != null) {
                    Object tag = me2.f30564d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f43242c;
                    c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, iIntValue, "ShelfItem", editorialElement.getId(), this.f43243d, 64);
                    d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends p054c8.a {
        public x() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = EditorialGroupingEpoxyController.this;
            d impressionLogger = editorialGroupingEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                editorialGroupingEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43248d;

        public y(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43246b = editorialElement;
            this.f43247c = i10;
            this.f43248d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            EditorialElement editorialElement = this.f43246b;
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43247c, this.f43248d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f43250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f43251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b f43252d;

        public z(EditorialElement editorialElement, int i10, c.b bVar) {
            this.f43250b = editorialElement;
            this.f43251c = i10;
            this.f43252d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            Relationship relationship;
            Meta meta;
            Metrics metrics;
            if (i10 == 0) {
                EditorialElement editorialElement = this.f43250b;
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                EditorialGroupingEpoxyController.this.logEditorialElementImpression(editorialElement, this.f43251c, this.f43252d, (relationships == null || (relationship = relationships.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            }
        }
    }

    public EditorialGroupingEpoxyController(Context context, b socialBadging, androidx.lifecycle.C viewLifecycleOwner) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(socialBadging, "socialBadging");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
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
        this.defaultBindingComponent = new W2();
        this.mImpressionRecyclerViews = new LinkedHashSet();
        this.mRecyclerViewAttachStateChangeListener = new I();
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
    private final void buildHeroView(EditorialElement element, int index, S0 viewCtrl) {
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
        C3573d1 c3573d1;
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
            l lVar = new l();
            lVar.p("element:" + editorialElement.getId() + ":carousel");
            float integer = !f1.j(this.context) ? 1.0f : this.context.getResources().getInteger(R.integer.grid_b_column_count) / this.context.getResources().getInteger(R.integer.grid_b_span_count);
            boolean z12 = true;
            lVar.D(1);
            lVar.G(integer);
            lVar.L(this.peek);
            lVar.K(new Carousel.b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.default_padding), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_showcase_hero_list_margin_bottom), this.itemSpacing));
            lVar.E(editorialElement.getId());
            lVar.H(new C3601h(editorialElement, index, relationship));
            lVar.J(new C3602i(editorialElement, index, relationship));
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
                if (entities2 == 0 || (mediaEntity = (MediaEntity) p042bi.n.S(entities2)) == null) {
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
                        c3573d1 = null;
                    } else {
                        c3573d1 = new C3573d1();
                        String str2 = recoId;
                        c3573d1.p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity2.getId());
                        Attributes attributes5 = mediaEntity2.getAttributes();
                        String designBadge = attributes5 != null ? attributes5.getDesignBadge() : null;
                        c3573d1.t();
                        c3573d1.f42979M = designBadge;
                        c3573d1.t();
                        c3573d1.f42977H = str;
                        Attributes attributes6 = mediaEntity2.getAttributes();
                        String str3 = (attributes6 != null ? attributes6.getDesignTag() : null) != null ? null : heroViewSubTitle;
                        c3573d1.t();
                        c3573d1.f42978L = str3;
                        Integer numValueOf3 = Integer.valueOf(mediaEntity2.getContentType());
                        c3573d1.t();
                        c3573d1.f42980Q = numValueOf3;
                        if (mediaEntity2.getImageUrl() != null) {
                            editorialArtworkBGColor$default = mediaEntity2.getArtworkBGColor();
                            num2 = null;
                            z11 = false;
                        } else {
                            num2 = null;
                            z11 = false;
                            editorialArtworkBGColor$default = MediaEntity.getEditorialArtworkBGColor$default(mediaEntity, editorialFlavor, false, 2, null);
                        }
                        c3573d1.t();
                        c3573d1.f42987y = editorialArtworkBGColor$default;
                        c3573d1.t();
                        c3573d1.f42986x = heroImageViewArtworkUrl;
                        c3573d1.t();
                        c3573d1.f42983V = heroViewFooterTitle;
                        c3573d1.t();
                        c3573d1.f42984W = heroViewFooterArtworkImageUrl;
                        float imageAspectRatio = mediaEntity.getImageAspectRatio();
                        c3573d1.t();
                        c3573d1.f42981T = imageAspectRatio;
                        boolean z15 = (heroViewFooterTitle == null || heroViewFooterTitle.length() == 0) ? z14 : z11;
                        c3573d1.t();
                        c3573d1.f42982U = !z15;
                        num = num2;
                        z10 = z11;
                        editorialElement = element;
                        j jVar = new j(mediaEntity, mediaEntity2, editorialElement, str2, str, this, viewCtrl);
                        c3573d1.t();
                        c3573d1.f42985k = jVar;
                        k kVar = new k(this, editorialElement, mediaEntity2, str2);
                        c3573d1.t();
                        c3573d1.l = kVar;
                    }
                    if (c3573d1 != null) {
                        arrayList.add(c3573d1);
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
                    c3573d1 = null;
                } else {
                    z10 = false;
                    num = null;
                    mediaEntity2.getTitle();
                    c3573d1 = null;
                }
                if (c3573d1 != null) {
                    arrayList.add(c3573d1);
                }
                i10 = i12 + 1;
                z13 = z10;
                z12 = z14;
                numValueOf2 = num;
                relationship = relationship;
            }
            lVar.F(arrayList);
            add(lVar);
        }
    }

    private final void buildLinksList(EditorialElement element, int index, S0 viewCtrl) {
        int i10 = index + 1;
        com.apple.android.music.mediaapi.models.Link[] links = element.getLinks();
        if (links != null) {
            int length = links.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                com.apple.android.music.mediaapi.models.Link link = links[i11];
                int i13 = i12 + 1;
                V v9 = new V();
                v9.p("divider:link:" + link.getUrl());
                v9.O(this.context.getResources().getDimension(R.dimen.endMargin));
                v9.N(0.0f);
                add(v9);
                C4037r0 c4037r0 = new C4037r0();
                c4037r0.p("element:" + element.getId() + ":link:" + link.getUrl());
                String label = link.getLabel();
                c4037r0.t();
                c4037r0.f47984x = label;
                m mVar = new m(viewCtrl, link, i10, i12);
                c4037r0.t();
                c4037r0.f47983k = mVar;
                n nVar = new n(link, element);
                c4037r0.t();
                c4037r0.l = nVar;
                add(c4037r0);
                i11++;
                i12 = i13;
            }
        }
    }

    private final void buildStandardBrickRow(EditorialElement element, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        String recoId;
        Meta meta;
        Metrics metrics;
        z1 z1Var;
        String shortName;
        Meta meta2;
        Metrics metrics2;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships = element.getRelationships();
        Relationship relationship = relationships != null ? relationships.get("children") : null;
        MediaEntity[] entities2 = relationship != null ? relationship.getEntities() : null;
        int i10 = this.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
        S0 s10 = viewCtrl;
        c.b bVarAddSectionHeader = addSectionHeader(element, s10, i10);
        if ((entities2 == null || removeMissingContent(entities2).length != 0) && entities2 != null) {
            s sVar = new s();
            sVar.p("element:" + element.getId() + ":carousel");
            sVar.G((float) i10);
            sVar.L(this.peek);
            sVar.K(new Carousel.b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
            sVar.E(element.getId());
            sVar.H(new o(element, index, bVarAddSectionHeader, relationship));
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = this;
            Relationship relationship2 = relationship;
            sVar.J(editorialGroupingEpoxyController.new p(element, index, bVarAddSectionHeader, relationship));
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
                MediaEntity mediaEntity3 = (relationship3 == null || (entities = relationship3.getEntities()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities)) == null) ? mediaEntity2 : mediaEntity;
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
                    z1 z1Var2 = new z1();
                    z1Var2.p("element:" + element.getId() + ":relationship:" + mediaEntity2.getId());
                    String artworkBGColor = mediaEntity3.getArtworkBGColor();
                    z1Var2.t();
                    z1Var2.f51731y = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity3.getContentType());
                    z1Var2.t();
                    z1Var2.f51725T = numValueOf;
                    EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
                    z1Var2.t();
                    z1Var2.f51722L = enumC3607i0;
                    float f10 = editorialGroupingEpoxyController.BRICK_ROW_ARTWORK_ASPECT_RATIO;
                    z1Var2.t();
                    z1Var2.f51726U = f10;
                    String imageViewArtworkUrl = editorialGroupingEpoxyController.getImageViewArtworkUrl(mediaEntity2, mediaEntity3);
                    z1Var2.t();
                    z1Var2.f51730x = imageViewArtworkUrl;
                    Integer numValueOf2 = Integer.valueOf(editorialGroupingEpoxyController.defaultBindingComponent.b(mediaEntity3.toCollectionItemView(null, false)));
                    z1Var2.t();
                    z1Var2.f51721H = numValueOf2;
                    z1Var2.t();
                    z1Var2.f51723M = shortName;
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    z1Var2.t();
                    z1Var2.f51727V = zIsExplicit;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity2);
                    z1Var2.t();
                    z1Var2.f51728W = zG;
                    Attributes attributes3 = mediaEntity2.getAttributes();
                    String designBadge = attributes3 != null ? attributes3.getDesignBadge() : null;
                    z1Var2.t();
                    z1Var2.f51724Q = designBadge;
                    q qVar = new q(mediaEntity2, element, recoId, this, s10, mediaEntity3);
                    editorialGroupingEpoxyController = this;
                    z1Var2.t();
                    z1Var2.f51729k = qVar;
                    r rVar = new r(editorialGroupingEpoxyController, element, mediaEntity2);
                    z1Var2.t();
                    z1Var2.l = rVar;
                    z1Var = z1Var2;
                } else {
                    mediaEntity2.getTitle();
                    z1Var = null;
                }
                if (z1Var != null) {
                    arrayList.add(z1Var);
                }
                i11++;
                s10 = viewCtrl;
            }
            sVar.F(arrayList);
            editorialGroupingEpoxyController.add(sVar);
        }
    }

    private final void buildStandardSwoosh(EditorialElement element, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        int i10;
        boolean z10;
        v1 v1Var;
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
        Integer numValueOf = (entities == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities)) == null) ? null : Integer.valueOf(mediaEntity.getContentType());
        if ((numValueOf != null && numValueOf.intValue() == 6) || ((numValueOf != null && numValueOf.intValue() == 11) || ((numValueOf != null && numValueOf.intValue() == 12) || (numValueOf != null && numValueOf.intValue() == 33)))) {
            i10 = editorialGroupingEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE;
        } else {
            i10 = (numValueOf != null && numValueOf.intValue() == 14) ? editorialGroupingEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO : editorialGroupingEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
        }
        S0 s10 = viewCtrl;
        c.b bVarAddSectionHeader = editorialGroupingEpoxyController.addSectionHeader(editorialElement, s10, i10);
        if (entities != null) {
            x xVar = editorialGroupingEpoxyController.new x();
            xVar.p("element:" + editorialElement.getId() + ":carousel");
            xVar.G((float) i10);
            xVar.L(editorialGroupingEpoxyController.peek);
            xVar.K(new Carousel.b(editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), editorialGroupingEpoxyController.itemSpacing));
            xVar.E(editorialElement.getId());
            editorialElement.getId();
            editorialElement.getTitle();
            xVar.H(editorialGroupingEpoxyController.new t(editorialElement, index, bVarAddSectionHeader));
            xVar.J(editorialGroupingEpoxyController.new u(editorialElement, index, bVarAddSectionHeader));
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i11 = 0;
            while (i11 < length) {
                MediaEntity mediaEntity2 = entities[i11];
                b bVar = editorialGroupingEpoxyController.socialBadging;
                List<p020ai.u<String, String, String>> listB = bVar != null ? bVar.b(mediaEntity2, badgingMap) : null;
                Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                String recoId = (relationships2 == null || (relationship = relationships2.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                if (mediaEntity2.getAttributes() != null) {
                    v1Var = new v1();
                    String str = recoId;
                    v1Var.p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity2.getId());
                    String artworkBGColor = mediaEntity2.getArtworkBGColor();
                    v1Var.t();
                    v1Var.f51508H = artworkBGColor;
                    Integer numValueOf2 = Integer.valueOf(mediaEntity2.getContentType());
                    v1Var.t();
                    v1Var.f51514V = numValueOf2;
                    EnumC3607i0 enumC3607i0A = EnumC3607i0.a(mediaEntity2);
                    v1Var.t();
                    v1Var.f51510M = enumC3607i0A;
                    String imageUrl = mediaEntity2.getImageUrl();
                    v1Var.t();
                    v1Var.f51525y = imageUrl;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    v1Var.t();
                    v1Var.f51515W = imageAspectRatio;
                    Integer numValueOf3 = Integer.valueOf(editorialGroupingEpoxyController.defaultBindingComponent.b(mediaEntity2.toCollectionItemView(null, false)));
                    v1Var.t();
                    v1Var.f51509L = numValueOf3;
                    String title = mediaEntity2.getTitle();
                    v1Var.t();
                    v1Var.f51511Q = title;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    v1Var.t();
                    v1Var.f51517Y = zIsExplicit;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity2);
                    v1Var.t();
                    v1Var.f51518Z = zG;
                    String subtitle = mediaEntity2.getSubtitle();
                    v1Var.t();
                    v1Var.f51512T = subtitle;
                    v1Var.t();
                    v1Var.f51516X = listB;
                    editorialGroupingEpoxyController = this;
                    editorialElement = element;
                    z10 = false;
                    v vVar = new v(mediaEntity2, editorialElement, str, editorialGroupingEpoxyController, s10);
                    v1Var.t();
                    v1Var.f51523k = vVar;
                    w wVar = editorialGroupingEpoxyController.new w(editorialElement, mediaEntity2, str);
                    v1Var.t();
                    v1Var.f51524x = wVar;
                } else {
                    z10 = z11;
                    mediaEntity2.getTitle();
                    v1Var = null;
                }
                if (v1Var != null) {
                    arrayList.add(v1Var);
                }
                i11++;
                s10 = viewCtrl;
                z11 = z10;
            }
            xVar.F(arrayList);
            editorialGroupingEpoxyController.add(xVar);
        }
    }

    private final void buildTrackSwoosh(EditorialElement element, int index, S0 viewCtrl) {
        MediaEntity[] entities;
        String artistName;
        s1 s1Var;
        Attributes attributes;
        Relationship relationship;
        Meta meta;
        Metrics metrics;
        EditorialElement editorialElement = element;
        boolean z10 = true;
        S0 s10 = viewCtrl;
        c.b bVarAddSectionHeader = addSectionHeader(editorialElement, s10, this.TRACK_SWOOSH_ROWS_ON_SCREEN * this.TRACK_SWOOSH_COLUMNS_ON_SCREEN);
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        if (relationships != null) {
            String str = "contents";
            Relationship relationship2 = relationships.get("contents");
            if (relationship2 == null || (entities = relationship2.getEntities()) == null) {
                return;
            }
            C c10 = new C();
            c10.p("element:" + editorialElement.getId() + ":carousel");
            c10.D(this.TRACK_SWOOSH_ROWS_ON_SCREEN);
            c10.G((float) this.TRACK_SWOOSH_COLUMNS_ON_SCREEN);
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
            c10.L(this.peek + dimensionPixelSize);
            int i10 = this.endSpacing;
            c10.K(new Carousel.b(i10 - dimensionPixelSize, 0, i10, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
            c10.E(editorialElement.getId());
            c10.H(new y(editorialElement, index, bVarAddSectionHeader));
            c10.J(new z(editorialElement, index, bVarAddSectionHeader));
            editorialElement.getId();
            editorialElement.getTitle();
            p318p7.a aVar = new p318p7.a(entities, null, null);
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i11 = 0;
            int i12 = 0;
            while (i12 < length) {
                MediaEntity mediaEntity = entities[i12];
                int i13 = i11 + 1;
                com.apple.android.music.download.controller.a.f43025a.getClass();
                int i14 = com.apple.android.music.download.controller.a.i(mediaEntity);
                Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                String recoId = (relationships2 == null || (relationship = relationships2.get(str)) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                p020ai.t tVar = p223ka.d.f62653a;
                if (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (artistName = attributes.getArtistName()) == null) {
                    artistName = "";
                }
                boolean z11 = z10;
                String str2 = artistName;
                if (mediaEntity.getAttributes() != null) {
                    s1Var = new s1();
                    int i15 = i11;
                    s1Var.p(mediaEntity.getId());
                    String title = mediaEntity.getTitle();
                    s1Var.t();
                    s1Var.f48704L = title;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                    s1Var.t();
                    s1Var.f48714a0 = zG;
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    s1Var.t();
                    s1Var.f48715b0 = zIsExplicit;
                    boolean zF = G0.F(mediaEntity, !p080dc.d.a().h(this.context));
                    s1Var.t();
                    s1Var.f48716c0 = zF;
                    s1Var.t();
                    s1Var.f48706Q = str2;
                    String imageUrl = mediaEntity.getImageUrl();
                    s1Var.t();
                    s1Var.f48718x = imageUrl;
                    s1Var.t();
                    s1Var.f48712Y = z11;
                    String artworkBGColor = mediaEntity.getArtworkBGColor();
                    s1Var.t();
                    s1Var.f48719y = artworkBGColor;
                    int contentType = mediaEntity.getContentType();
                    s1Var.t();
                    s1Var.f48707T = contentType;
                    Long persistentId = mediaEntity.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    s1Var.t();
                    s1Var.f48711X = jLongValue;
                    s1Var.t();
                    s1Var.f48709V = i14;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    s1Var.t();
                    s1Var.f48708U = imageAspectRatio;
                    Integer numValueOf = Integer.valueOf(i15 % this.TRACK_SWOOSH_ROWS_ON_SCREEN);
                    s1Var.t();
                    s1Var.f48705M = numValueOf;
                    editorialElement = element;
                    A a10 = new A(mediaEntity, editorialElement, recoId, this, aVar, s10);
                    s1Var.t();
                    s1Var.f48717k = a10;
                    B b10 = new B(this, editorialElement, mediaEntity);
                    s1Var.t();
                    s1Var.l = b10;
                } else {
                    mediaEntity.getTitle();
                    s1Var = null;
                }
                if (s1Var != null) {
                    arrayList.add(s1Var);
                }
                i12++;
                s10 = viewCtrl;
                i11 = i13;
                str = str;
                z10 = true;
            }
            c10.F(arrayList);
            add(c10);
        }
    }

    private final void buildWhitetailSwoosh(EditorialElement element, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        t1 t1Var;
        Relationship relationship;
        Meta meta;
        Metrics metrics;
        Relationship relationship2;
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this;
        EditorialElement editorialElement = element;
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship2 = relationships.get("contents")) == null) ? null : relationship2.getEntities();
        int i10 = editorialGroupingEpoxyController.WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN;
        S0 s10 = viewCtrl;
        c.b bVarAddSectionHeader = editorialGroupingEpoxyController.addSectionHeader(editorialElement, s10, i10);
        if (entities != null) {
            H h3 = editorialGroupingEpoxyController.new H();
            h3.p("element:" + editorialElement.getId() + ":carousel");
            h3.G((float) i10);
            h3.L(editorialGroupingEpoxyController.peek);
            h3.K(new Carousel.b(editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), editorialGroupingEpoxyController.endSpacing, editorialGroupingEpoxyController.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), editorialGroupingEpoxyController.itemSpacing));
            h3.E(editorialElement.getId());
            h3.H(editorialGroupingEpoxyController.new D(editorialElement, index, bVarAddSectionHeader));
            h3.J(editorialGroupingEpoxyController.new E(editorialElement, index, bVarAddSectionHeader));
            editorialElement.getId();
            editorialElement.getTitle();
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i11 = 0;
            while (i11 < length) {
                MediaEntity mediaEntity = entities[i11];
                b bVar = editorialGroupingEpoxyController.socialBadging;
                List<p020ai.u<String, String, String>> listB = bVar != null ? bVar.b(mediaEntity, badgingMap) : null;
                Map<String, Relationship> relationships2 = editorialElement.getRelationships();
                String recoId = (relationships2 == null || (relationship = relationships2.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                if (mediaEntity.getAttributes() != null) {
                    t1Var = new t1();
                    t1Var.p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity.getId());
                    String artworkBGColor = mediaEntity.getArtworkBGColor();
                    t1Var.t();
                    t1Var.f50611y = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                    t1Var.t();
                    t1Var.f50603U = numValueOf;
                    EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
                    t1Var.t();
                    t1Var.f50599L = enumC3607i0;
                    String imageUrl = mediaEntity.getImageUrl();
                    t1Var.t();
                    t1Var.f50610x = imageUrl;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    t1Var.t();
                    t1Var.f50604V = imageAspectRatio;
                    Integer numValueOf2 = Integer.valueOf(editorialGroupingEpoxyController.defaultBindingComponent.b(mediaEntity.toCollectionItemView(null, false)));
                    t1Var.t();
                    t1Var.f50598H = numValueOf2;
                    String title = mediaEntity.getTitle();
                    t1Var.t();
                    t1Var.f50600M = title;
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    t1Var.t();
                    t1Var.f50606X = zIsExplicit;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                    t1Var.t();
                    t1Var.f50607Y = zG;
                    String description = mediaEntity.getDescription();
                    t1Var.t();
                    t1Var.f50601Q = description;
                    t1Var.t();
                    t1Var.f50605W = listB;
                    editorialGroupingEpoxyController = this;
                    editorialElement = element;
                    F f10 = new F(mediaEntity, editorialElement, recoId, editorialGroupingEpoxyController, s10);
                    t1Var.t();
                    t1Var.f50609k = f10;
                    G g10 = editorialGroupingEpoxyController.new G(editorialElement, mediaEntity);
                    t1Var.t();
                    t1Var.l = g10;
                } else {
                    mediaEntity.getTitle();
                    t1Var = null;
                }
                if (t1Var != null) {
                    arrayList.add(t1Var);
                }
                i11++;
                s10 = viewCtrl;
            }
            h3.F(arrayList);
            editorialGroupingEpoxyController.add(h3);
        }
    }

    private final f getContainerViewItemsDataSource(MediaEntity[] contents) {
        return new p318p7.a(contents, null, null);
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
        return e.j(editorialArtworkImageUrl$default, p199j7.a.SPECIFIC_RECTANGLE);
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
                return (String) p042bi.n.W(0, genreNames);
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
                    return (String) p042bi.n.W(0, genreNames2);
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
        return e.j(editorialArtworkImageUrl$default, p199j7.a.SPECIFIC_RECTANGLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logEditorialElementImpression(EditorialElement element, int index, c.b seeAllImpression, String recoDataSetId) {
        d dVar;
        c.b bVarC = com.apple.android.music.metrics.c.c(element, null, index, "shelf", recoDataSetId, null, 96);
        d dVar2 = this.impressionLogger;
        if (dVar2 != null) {
            dVar2.k(bVarC.a(), null);
        }
        if (seeAllImpression == null || (dVar = this.impressionLogger) == null) {
            return;
        }
        dVar.k(seeAllImpression.a(), element.getId());
    }

    public static /* synthetic */ void logEditorialElementImpression$default(EditorialGroupingEpoxyController editorialGroupingEpoxyController, EditorialElement editorialElement, int i10, c.b bVar, String str, int i11, Object obj) {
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
                if ((entities != null ? (MediaEntity) p042bi.n.S(entities) : null) != null) {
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
            mediaEntity = (MediaEntity) p042bi.n.S(entities);
        }
        return (mediaEntity == null || entities2 == null || entities2.length == 0 || entities2.length <= numOfItemOnScreen) ? false : true;
    }

    public final void addDivider(String idStr) {
        kotlin.jvm.internal.l.g(idStr, "idStr");
        V v9 = new V();
        v9.p(idStr);
        float dimension = this.context.getResources().getDimension(R.dimen.endMargin);
        v9.O(dimension);
        v9.N(dimension);
        add(v9);
    }

    public void addHeader(Attributes attributes, o0 extras) {
        String str = extras != null ? extras.f26072c : null;
        if (str != null) {
            CommonHeaderCollectionItem commonHeaderCollectionItem = new CommonHeaderCollectionItem(str);
            C3589f0 c3589f0 = new C3589f0();
            c3589f0.p("header");
            c3589f0.t();
            c3589f0.l = commonHeaderCollectionItem;
            add(c3589f0);
        }
    }

    public final c.b addSectionHeader(EditorialElement element, S0 viewCtrl, int numberOfItemsOnScreen) {
        Relationship relationship;
        MediaEntity[] entities;
        kotlin.jvm.internal.l.g(element, "element");
        kotlin.jvm.internal.l.g(viewCtrl, "viewCtrl");
        Map<String, Relationship> relationships = element.getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get(Relationship.PRIMARY_CONTENT)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
        boolean zShouldShowSeeAll = shouldShowSeeAll(element, numberOfItemsOnScreen);
        p020ai.t tVar = p223ka.d.f62653a;
        ka.d.a.a(this, this.context, this.defaultBindingComponent, element, mediaEntity, viewCtrl, element.getTitle(), Boolean.valueOf(zShouldShowSeeAll), true);
        return null;
    }

    public void buildExpandedSwoosh(Attributes attributes, EditorialElement element, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        v1 v1Var;
        Relationship relationship2;
        Meta meta;
        Metrics metrics;
        Relationship relationship3;
        EditorialElement element2 = element;
        kotlin.jvm.internal.l.g(element2, "element");
        kotlin.jvm.internal.l.g(viewCtrl, "viewCtrl");
        c.b bVarAddSectionHeader = addSectionHeader(element2, viewCtrl, this.EXPANDED_SWOOSH_ROWS_TWO * this.EXPANDED_SWOOSH_COLUMNS_TWO);
        Map<String, Relationship> relationships = element2.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        Map<String, Relationship> relationships2 = element2.getRelationships();
        if (relationships2 != null && (relationship3 = relationships2.get("contents")) != null) {
            relationship3.getTitle();
        }
        C3600g c3600g = new C3600g();
        c3600g.p("element:" + element2.getId() + ":carousel");
        c3600g.D(this.EXPANDED_SWOOSH_ROWS_TWO);
        c3600g.G((float) this.EXPANDED_SWOOSH_COLUMNS_TWO);
        c3600g.L(this.peek);
        int i10 = this.endSpacing;
        c3600g.K(new Carousel.b(i10, 0, i10, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
        c3600g.E(element2.getId());
        c3600g.H(new C3595b(element2, index, bVarAddSectionHeader));
        c3600g.J(new C3596c(element2, index, bVarAddSectionHeader));
        element2.getId();
        element2.getTitle();
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            b bVar = this.socialBadging;
            List<p020ai.u<String, String, String>> listB = bVar != null ? bVar.b(mediaEntity, badgingMap) : null;
            Map<String, Relationship> relationships3 = element2.getRelationships();
            String recoId = (relationships3 == null || (relationship2 = relationships3.get("contents")) == null || (meta = relationship2.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
            if (mediaEntity.getAttributes() != null) {
                v1 v1Var2 = new v1();
                v1Var2.p("element:" + element2.getId() + ":relationship:" + mediaEntity.getId());
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                v1Var2.t();
                v1Var2.f51508H = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                v1Var2.t();
                v1Var2.f51514V = numValueOf;
                EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
                v1Var2.t();
                v1Var2.f51510M = enumC3607i0;
                String imageUrl = mediaEntity.getImageUrl();
                v1Var2.t();
                v1Var2.f51525y = imageUrl;
                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                v1Var2.t();
                v1Var2.f51515W = imageAspectRatio;
                Integer numValueOf2 = Integer.valueOf(this.defaultBindingComponent.b(mediaEntity.toCollectionItemView(null, false)));
                v1Var2.t();
                v1Var2.f51509L = numValueOf2;
                String title = mediaEntity.getTitle();
                v1Var2.t();
                v1Var2.f51511Q = title;
                boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                v1Var2.t();
                v1Var2.f51518Z = zG;
                boolean zIsExplicit = mediaEntity.isExplicit();
                v1Var2.t();
                v1Var2.f51517Y = zIsExplicit;
                String subtitle = mediaEntity.getSubtitle();
                v1Var2.t();
                v1Var2.f51512T = subtitle;
                v1Var2.t();
                v1Var2.f51516X = listB;
                element2 = element;
                C3597d c3597d = new C3597d(mediaEntity, element2, recoId, this, viewCtrl);
                v1Var2.t();
                v1Var2.f51523k = c3597d;
                C3598e c3598e = new C3598e();
                v1Var2.t();
                v1Var2.l = c3598e;
                C3599f c3599f = new C3599f(element2, mediaEntity);
                v1Var2.t();
                v1Var2.f51524x = c3599f;
                v1Var = v1Var2;
            } else {
                mediaEntity.getTitle();
                v1Var = null;
            }
            if (v1Var != null) {
                arrayList.add(v1Var);
            }
        }
        c3600g.F(arrayList);
        add(c3600g);
    }

    @Override // com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Attributes attributes, List<? extends EditorialElement> list, o0 o0Var, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>> map) {
        buildModels(attributes, list, o0Var, (Map<String, ? extends List<C4175t0<String, SocialProfile>>>) map);
    }

    public final W2 getDefaultBindingComponent() {
        return this.defaultBindingComponent;
    }

    public final d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final int getSTANDARD_SWOOSH_ITEMS_ON_SCREEN() {
        return this.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
    }

    public S0 getViewController(Context ctx, MediaEntity parent) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        C3492t0 c3492t0 = new C3492t0(ctx, null);
        c3492t0.f41771W = parent;
        return c3492t0;
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.a(recyclerView);
        } else {
            this.mImpressionRecyclerViews.add(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.m(recyclerView);
        } else {
            this.mImpressionRecyclerViews.remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
    }

    public final void setImpressionLogger(d dVar) {
        this.impressionLogger = dVar;
        Iterator<RecyclerView> it = this.mImpressionRecyclerViews.iterator();
        while (it.hasNext()) {
            if (dVar != null) {
                dVar.a(it.next());
            }
            it.remove();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public void buildModels(Attributes attributes, List<? extends EditorialElement> data, o0 extras, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap) {
        Attributes attributes2;
        Map<String, ? extends List<C4175t0<String, SocialProfile>>> map;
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
                    p042bi.o.z();
                    throw null;
                }
                EditorialElement editorialElement = (EditorialElement) obj;
                String kind = editorialElement.getKind();
                Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
                S0 viewController = this.getViewController(this.context, editorialElement);
                if (numValueOf != null && numValueOf.intValue() == 326) {
                    editorialElement.getTitle();
                    Map<String, Relationship> relationships = editorialElement.getRelationships();
                    if (relationships != null && (relationship2 = relationships.get("contents")) != null && (meta2 = relationship2.getMeta()) != null && (metrics2 = meta2.getMetrics()) != null) {
                        metrics2.getRecoId();
                    }
                    String displayStyle = editorialElement.getDisplayStyle();
                    if (kotlin.jvm.internal.l.c(displayStyle, EditorialElement.DisplayStyle.COMPACT)) {
                        this.buildStandardSwoosh(editorialElement, badgingMap, i10, viewController);
                        attributes2 = attributes;
                        map = badgingMap;
                    } else if (kotlin.jvm.internal.l.c(displayStyle, EditorialElement.DisplayStyle.EXPANDED)) {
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
