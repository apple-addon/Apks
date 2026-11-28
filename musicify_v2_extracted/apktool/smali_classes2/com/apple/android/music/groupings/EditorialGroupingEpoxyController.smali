.class public Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;
.super Lcom/airbnb/epoxy/Typed4EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed4EpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
        ">;",
        "LX8/o0;",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/utils/t0<",
        "+",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        ">;>;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a7\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0010\u0011\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u000f\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010#\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0008\t*\u0001w\u0008\u0017\u0018\u0000 }2F\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0005\u0012&\u0012$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0003\u0018\u00010\u00060\u0001:\u0001~B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J]\u0010\u001c\u001a\u00020\u00142\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00052(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0003\u0018\u00010\u0006H\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00142\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ[\u0010%\u001a\u00020\u00142\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0014\u00a2\u0006\u0004\u0008%\u0010&J)\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010\'\u001a\u00020!H\u0004\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0007H\u0004\u00a2\u0006\u0004\u0008,\u0010-J!\u00101\u001a\u00020#2\u0006\u0010.\u001a\u00020\n2\u0008\u00100\u001a\u0004\u0018\u00010/H\u0016\u00a2\u0006\u0004\u00081\u00102JQ\u00103\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u00083\u00104JQ\u00105\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u00085\u00104J\'\u00106\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u00086\u00107J\u0019\u00109\u001a\u0004\u0018\u00010\u00072\u0006\u00108\u001a\u00020/H\u0002\u00a2\u0006\u0004\u00089\u0010:J!\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020/2\u0006\u00108\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008<\u0010=J!\u0010>\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020/2\u0006\u00108\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008>\u0010=J#\u0010@\u001a\u0004\u0018\u00010\u00072\u0008\u0010?\u001a\u0004\u0018\u00010!2\u0006\u00108\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ+\u0010C\u001a\u0004\u0018\u00010\u00072\u0008\u0010?\u001a\u0004\u0018\u00010!2\u0006\u00108\u001a\u00020/2\u0006\u0010B\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ#\u0010G\u001a\u0008\u0012\u0004\u0012\u00020/0E2\u000c\u0010F\u001a\u0008\u0012\u0004\u0012\u00020/0EH\u0002\u00a2\u0006\u0004\u0008G\u0010HJQ\u0010I\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042(\u0010\u001b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0003\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008I\u00104J\'\u0010J\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008J\u00107J\u001d\u0010L\u001a\u00020K2\u000c\u0010F\u001a\u0008\u0012\u0004\u0012\u00020/0EH\u0002\u00a2\u0006\u0004\u0008L\u0010MJ\'\u0010N\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008N\u00107J5\u0010Q\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0008\u0010O\u001a\u0004\u0018\u00010(2\n\u0008\u0002\u0010P\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\u001f\u0010U\u001a\u00020T2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010S\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008U\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010WR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010XR\u001a\u0010Y\u001a\u00020!8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u001a\u0004\u0008[\u0010\\R\u0014\u0010]\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008]\u0010ZR\u0014\u0010^\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010ZR\u0014\u0010_\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010ZR\u0014\u0010`\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010ZR\u0014\u0010a\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010ZR\u0014\u0010b\u001a\u00020!8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008b\u0010ZR\u0014\u0010c\u001a\u00020!8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008c\u0010ZR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008e\u0010fR\u001a\u0010h\u001a\u00020g8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008h\u0010i\u001a\u0004\u0008j\u0010kR\u001a\u0010m\u001a\u0008\u0012\u0004\u0012\u00020\u00120l8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008m\u0010nR.\u0010q\u001a\u0004\u0018\u00010o2\u0008\u0010p\u001a\u0004\u0018\u00010o8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010r\u001a\u0004\u0008s\u0010t\"\u0004\u0008u\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008x\u0010yR\u0014\u0010z\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008z\u0010ZR\u0014\u0010{\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008{\u0010ZR\u0014\u0010|\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008|\u0010Z\u00a8\u0006\u007f"
    }
    d2 = {
        "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;",
        "Lcom/airbnb/epoxy/Typed4EpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "",
        "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
        "LX8/o0;",
        "",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "Landroid/content/Context;",
        "context",
        "LXa/b;",
        "socialBadging",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "<init>",
        "(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "attributes",
        "data",
        "extras",
        "badgingMap",
        "buildModels",
        "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V",
        "addHeader",
        "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V",
        "element",
        "",
        "index",
        "Lcom/apple/android/music/common/S0;",
        "viewCtrl",
        "buildExpandedSwoosh",
        "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V",
        "numberOfItemsOnScreen",
        "LN8/c$b;",
        "addSectionHeader",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;",
        "idStr",
        "addDivider",
        "(Ljava/lang/String;)V",
        "ctx",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "parent",
        "getViewController",
        "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;",
        "buildStandardSwoosh",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V",
        "buildWhitetailSwoosh",
        "buildHeroView",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V",
        "item",
        "getHeroViewSubTitle",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "entity",
        "getHeroImageViewArtworkUrl",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "getImageViewArtworkUrl",
        "kind",
        "getHeroViewFooterArtworkImageUrl",
        "(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "editorialItem",
        "getHeroViewFooterTitle",
        "(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "",
        "contents",
        "removeMissingContent",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "buildStandardBrickRow",
        "buildTrackSwoosh",
        "LZ6/f;",
        "getContainerViewItemsDataSource",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)LZ6/f;",
        "buildLinksList",
        "seeAllImpression",
        "recoDataSetId",
        "logEditorialElementImpression",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V",
        "numOfItemOnScreen",
        "",
        "shouldShowSeeAll",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)Z",
        "Landroid/content/Context;",
        "LXa/b;",
        "STANDARD_SWOOSH_ITEMS_ON_SCREEN",
        "I",
        "getSTANDARD_SWOOSH_ITEMS_ON_SCREEN",
        "()I",
        "STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE",
        "WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN",
        "EXPANDED_SWOOSH_ROWS_TWO",
        "EXPANDED_SWOOSH_COLUMNS_TWO",
        "TRACK_SWOOSH_COLUMNS_ON_SCREEN",
        "TRACK_SWOOSH_ROWS_ON_SCREEN",
        "STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO",
        "",
        "BRICK_ROW_ARTWORK_ASPECT_RATIO",
        "F",
        "Lq8/W2;",
        "defaultBindingComponent",
        "Lq8/W2;",
        "getDefaultBindingComponent",
        "()Lq8/W2;",
        "",
        "mImpressionRecyclerViews",
        "Ljava/util/Set;",
        "LN8/d;",
        "logger",
        "impressionLogger",
        "LN8/d;",
        "getImpressionLogger",
        "()LN8/d;",
        "setImpressionLogger",
        "(LN8/d;)V",
        "com/apple/android/music/groupings/EditorialGroupingEpoxyController$I",
        "mRecyclerViewAttachStateChangeListener",
        "Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;",
        "endSpacing",
        "itemSpacing",
        "peek",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field private static final Companion:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "EditorialGroupingEpoxyController"


# instance fields
.field private final BRICK_ROW_ARTWORK_ASPECT_RATIO:F

.field private final EXPANDED_SWOOSH_COLUMNS_TWO:I

.field private final EXPANDED_SWOOSH_ROWS_TWO:I

.field private final STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

.field private final STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE:I

.field private final STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO:I

.field private final TRACK_SWOOSH_COLUMNS_ON_SCREEN:I

.field private final TRACK_SWOOSH_ROWS_ON_SCREEN:I

.field private final WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN:I

.field private final context:Landroid/content/Context;

.field private final defaultBindingComponent:Lq8/W2;

.field private final endSpacing:I

.field private impressionLogger:LN8/d;

.field private final itemSpacing:I

.field private final mImpressionRecyclerViews:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ">;"
        }
    .end annotation
.end field

.field private final mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;

.field private final peek:I

.field private final socialBadging:LXa/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->Companion:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "socialBadging"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "viewLifecycleOwner"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed4EpoxyController;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->socialBadging:LXa/b;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const p3, 0x7f0b001f

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const p3, 0x7f0b0021

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE:I

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const p3, 0x7f0b001e

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN:I

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    const v0, 0x7f0b0018

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->EXPANDED_SWOOSH_ROWS_TWO:I

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const v0, 0x7f0b0016

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->EXPANDED_SWOOSH_COLUMNS_TWO:I

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TRACK_SWOOSH_COLUMNS_ON_SCREEN:I

    .line 97
    .line 98
    const/4 p2, 0x4

    .line 99
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TRACK_SWOOSH_ROWS_ON_SCREEN:I

    .line 100
    .line 101
    const/4 p2, 0x2

    .line 102
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO:I

    .line 103
    .line 104
    const p2, 0x3fe38e39

    .line 105
    .line 106
    .line 107
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->BRICK_ROW_ARTWORK_ASPECT_RATIO:F

    .line 108
    .line 109
    new-instance p2, Lq8/W2;

    .line 110
    .line 111
    invoke-direct {p2}, Lq8/W2;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->defaultBindingComponent:Lq8/W2;

    .line 115
    .line 116
    new-instance p2, Ljava/util/LinkedHashSet;

    .line 117
    .line 118
    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 119
    .line 120
    .line 121
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 122
    .line 123
    new-instance p2, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;

    .line 124
    .line 125
    invoke-direct {p2, p0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 126
    .line 127
    .line 128
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;

    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    const p3, 0x7f07013a

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 142
    .line 143
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    const p3, 0x7f07012d

    .line 148
    .line 149
    .line 150
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    iput p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->itemSpacing:I

    .line 155
    .line 156
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    const p2, 0x7f07012e

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    iput p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->peek:I

    .line 168
    .line 169
    return-void
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMImpressionRecyclerViews$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSocialBadging$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)LXa/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->socialBadging:LXa/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$logEditorialElementImpression(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->logEditorialElementImpression(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildHeroView(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
    .locals 24

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v8, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const-string v2, "children"

    .line 15
    .line 16
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 21
    .line 22
    move-object v9, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v9, v8

    .line 25
    :goto_0
    if-eqz v9, :cond_1

    .line 26
    .line 27
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object v1, v8

    .line 33
    :goto_1
    if-eqz v1, :cond_18

    .line 34
    .line 35
    new-instance v10, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$l;

    .line 36
    .line 37
    invoke-direct {v10, v6}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$l;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    new-instance v4, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v11, "element:"

    .line 47
    .line 48
    invoke-direct {v4, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, ":carousel"

    .line 55
    .line 56
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v10, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 67
    .line 68
    invoke-static {v2}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-nez v2, :cond_2

    .line 73
    .line 74
    const/high16 v2, 0x3f800000    # 1.0f

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    iget-object v2, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 78
    .line 79
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const v4, 0x7f0b001f

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getInteger(I)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    iget-object v4, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 91
    .line 92
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    const v5, 0x7f0b0020

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getInteger(I)I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    int-to-float v2, v2

    .line 104
    int-to-float v4, v4

    .line 105
    div-float/2addr v2, v4

    .line 106
    :goto_2
    const/4 v12, 0x1

    .line 107
    invoke-virtual {v10, v12}, Lc8/a;->D(I)Lc8/a;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v10, v2}, Lc8/a;->G(F)Lc8/a;

    .line 111
    .line 112
    .line 113
    iget v2, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->peek:I

    .line 114
    .line 115
    invoke-virtual {v10, v2}, Lc8/a;->L(I)Lc8/a;

    .line 116
    .line 117
    .line 118
    new-instance v13, Lcom/airbnb/epoxy/Carousel$b;

    .line 119
    .line 120
    iget v14, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 121
    .line 122
    iget-object v2, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 123
    .line 124
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    const v4, 0x7f0700e6

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 132
    .line 133
    .line 134
    move-result v15

    .line 135
    iget v2, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 136
    .line 137
    iget-object v4, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 138
    .line 139
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    const v5, 0x7f07012f

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 147
    .line 148
    .line 149
    move-result v17

    .line 150
    iget v4, v6, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->itemSpacing:I

    .line 151
    .line 152
    move/from16 v16, v2

    .line 153
    .line 154
    move/from16 v18, v4

    .line 155
    .line 156
    invoke-direct/range {v13 .. v18}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v10, v13}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v10, v2}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 167
    .line 168
    .line 169
    new-instance v2, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$h;

    .line 170
    .line 171
    invoke-direct {v2, v6, v3, v0, v9}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$h;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v10, v2}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 175
    .line 176
    .line 177
    new-instance v2, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$i;

    .line 178
    .line 179
    invoke-direct {v2, v6, v3, v0, v9}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$i;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v10, v2}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    invoke-direct {v6, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->removeMissingContent([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 192
    .line 193
    .line 194
    move-result-object v13

    .line 195
    new-instance v14, Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 198
    .line 199
    .line 200
    array-length v15, v13

    .line 201
    const/4 v0, 0x0

    .line 202
    move v1, v0

    .line 203
    :goto_3
    if-ge v1, v15, :cond_17

    .line 204
    .line 205
    aget-object v2, v13, v1

    .line 206
    .line 207
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    if-eqz v4, :cond_3

    .line 212
    .line 213
    const-string v5, "contents"

    .line 214
    .line 215
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_3
    move-object v4, v8

    .line 223
    :goto_4
    if-eqz v4, :cond_4

    .line 224
    .line 225
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    goto :goto_5

    .line 230
    :cond_4
    move-object v5, v8

    .line 231
    :goto_5
    if-eqz v5, :cond_5

    .line 232
    .line 233
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 238
    .line 239
    if-nez v5, :cond_6

    .line 240
    .line 241
    :cond_5
    move-object v5, v2

    .line 242
    :cond_6
    sget-object v7, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 243
    .line 244
    move/from16 v16, v12

    .line 245
    .line 246
    const/4 v12, 0x2

    .line 247
    invoke-static {v5, v7, v0, v12, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 251
    .line 252
    .line 253
    move-result-object v17

    .line 254
    if-eqz v17, :cond_7

    .line 255
    .line 256
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v17

    .line 260
    goto :goto_6

    .line 261
    :cond_7
    move-object/from16 v17, v8

    .line 262
    .line 263
    :goto_6
    if-nez v17, :cond_8

    .line 264
    .line 265
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v17

    .line 269
    :goto_7
    move-object/from16 v0, v17

    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_8
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 273
    .line 274
    .line 275
    move-result-object v17

    .line 276
    if-eqz v17, :cond_9

    .line 277
    .line 278
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v17

    .line 282
    goto :goto_7

    .line 283
    :cond_9
    move-object v0, v8

    .line 284
    :goto_8
    if-eqz v4, :cond_a

    .line 285
    .line 286
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    if-eqz v4, :cond_a

    .line 291
    .line 292
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    if-eqz v4, :cond_a

    .line 297
    .line 298
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    if-nez v4, :cond_c

    .line 303
    .line 304
    :cond_a
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    if-eqz v4, :cond_b

    .line 309
    .line 310
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    if-eqz v4, :cond_b

    .line 315
    .line 316
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    goto :goto_9

    .line 321
    :cond_b
    move-object v4, v8

    .line 322
    :cond_c
    :goto_9
    invoke-direct {v6, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getHeroViewSubTitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v17

    .line 326
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 327
    .line 328
    .line 329
    move-result-object v18

    .line 330
    if-eqz v18, :cond_d

    .line 331
    .line 332
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v18

    .line 336
    if-eqz v18, :cond_d

    .line 337
    .line 338
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 339
    .line 340
    .line 341
    move-result v18

    .line 342
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object v18

    .line 346
    move-object/from16 v8, v18

    .line 347
    .line 348
    :cond_d
    invoke-direct {v6, v8, v5, v2}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getHeroViewFooterTitle(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v8

    .line 352
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 353
    .line 354
    .line 355
    move-result-object v19

    .line 356
    if-eqz v19, :cond_e

    .line 357
    .line 358
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v19

    .line 362
    if-eqz v19, :cond_e

    .line 363
    .line 364
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 365
    .line 366
    .line 367
    move-result v19

    .line 368
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 369
    .line 370
    .line 371
    move-result-object v19

    .line 372
    move-object/from16 v12, v19

    .line 373
    .line 374
    goto :goto_a

    .line 375
    :cond_e
    const/4 v12, 0x0

    .line 376
    :goto_a
    invoke-direct {v6, v12, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getHeroViewFooterArtworkImageUrl(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v12

    .line 380
    move/from16 v20, v1

    .line 381
    .line 382
    invoke-direct {v6, v2, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getHeroImageViewArtworkUrl(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 387
    .line 388
    .line 389
    move-result-object v21

    .line 390
    if-eqz v21, :cond_15

    .line 391
    .line 392
    if-eqz v1, :cond_15

    .line 393
    .line 394
    move-object/from16 v21, v9

    .line 395
    .line 396
    new-instance v9, Lcom/apple/android/music/d1;

    .line 397
    .line 398
    invoke-direct {v9}, Lcom/apple/android/music/d1;-><init>()V

    .line 399
    .line 400
    .line 401
    move-object/from16 v22, v2

    .line 402
    .line 403
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    move-object/from16 v23, v4

    .line 412
    .line 413
    new-instance v4, Ljava/lang/StringBuilder;

    .line 414
    .line 415
    invoke-direct {v4, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    const-string v2, ":relationship:"

    .line 422
    .line 423
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v2

    .line 433
    invoke-virtual {v9, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 434
    .line 435
    .line 436
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    if-eqz v2, :cond_f

    .line 441
    .line 442
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignBadge()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    goto :goto_b

    .line 447
    :cond_f
    const/4 v2, 0x0

    .line 448
    :goto_b
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 449
    .line 450
    .line 451
    iput-object v2, v9, Lcom/apple/android/music/d1;->M:Ljava/lang/String;

    .line 452
    .line 453
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 454
    .line 455
    .line 456
    iput-object v0, v9, Lcom/apple/android/music/d1;->H:Ljava/lang/String;

    .line 457
    .line 458
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    if-eqz v2, :cond_10

    .line 463
    .line 464
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    goto :goto_c

    .line 469
    :cond_10
    const/4 v2, 0x0

    .line 470
    :goto_c
    if-eqz v2, :cond_11

    .line 471
    .line 472
    const/4 v2, 0x0

    .line 473
    goto :goto_d

    .line 474
    :cond_11
    move-object/from16 v2, v17

    .line 475
    .line 476
    :goto_d
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 477
    .line 478
    .line 479
    iput-object v2, v9, Lcom/apple/android/music/d1;->L:Ljava/lang/String;

    .line 480
    .line 481
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 482
    .line 483
    .line 484
    move-result v2

    .line 485
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 490
    .line 491
    .line 492
    iput-object v2, v9, Lcom/apple/android/music/d1;->Q:Ljava/lang/Integer;

    .line 493
    .line 494
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    if-eqz v2, :cond_12

    .line 499
    .line 500
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    move-object v4, v2

    .line 505
    const/4 v2, 0x0

    .line 506
    const/4 v3, 0x0

    .line 507
    goto :goto_e

    .line 508
    :cond_12
    const/4 v2, 0x0

    .line 509
    const/4 v3, 0x0

    .line 510
    const/4 v4, 0x2

    .line 511
    invoke-static {v5, v7, v3, v4, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    :goto_e
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 516
    .line 517
    .line 518
    iput-object v4, v9, Lcom/apple/android/music/d1;->y:Ljava/lang/String;

    .line 519
    .line 520
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 521
    .line 522
    .line 523
    iput-object v1, v9, Lcom/apple/android/music/d1;->x:Ljava/lang/String;

    .line 524
    .line 525
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 526
    .line 527
    .line 528
    iput-object v8, v9, Lcom/apple/android/music/d1;->V:Ljava/lang/String;

    .line 529
    .line 530
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 531
    .line 532
    .line 533
    iput-object v12, v9, Lcom/apple/android/music/d1;->W:Ljava/lang/String;

    .line 534
    .line 535
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 536
    .line 537
    .line 538
    move-result v1

    .line 539
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 540
    .line 541
    .line 542
    iput v1, v9, Lcom/apple/android/music/d1;->T:F

    .line 543
    .line 544
    if-eqz v8, :cond_14

    .line 545
    .line 546
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 547
    .line 548
    .line 549
    move-result v1

    .line 550
    if-nez v1, :cond_13

    .line 551
    .line 552
    goto :goto_f

    .line 553
    :cond_13
    move v1, v3

    .line 554
    goto :goto_10

    .line 555
    :cond_14
    :goto_f
    move/from16 v1, v16

    .line 556
    .line 557
    :goto_10
    xor-int/lit8 v1, v1, 0x1

    .line 558
    .line 559
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 560
    .line 561
    .line 562
    iput-boolean v1, v9, Lcom/apple/android/music/d1;->U:Z

    .line 563
    .line 564
    move-object v1, v5

    .line 565
    move-object v5, v0

    .line 566
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;

    .line 567
    .line 568
    move-object/from16 v7, p3

    .line 569
    .line 570
    move-object/from16 v18, v2

    .line 571
    .line 572
    move v8, v3

    .line 573
    move-object/from16 v2, v22

    .line 574
    .line 575
    move-object/from16 v4, v23

    .line 576
    .line 577
    move-object/from16 v3, p1

    .line 578
    .line 579
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 583
    .line 584
    .line 585
    iput-object v0, v9, Lcom/apple/android/music/d1;->k:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$j;

    .line 586
    .line 587
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;

    .line 588
    .line 589
    invoke-direct {v0, v6, v3, v2, v4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 593
    .line 594
    .line 595
    iput-object v0, v9, Lcom/apple/android/music/d1;->l:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$k;

    .line 596
    .line 597
    goto :goto_11

    .line 598
    :cond_15
    move-object/from16 v21, v9

    .line 599
    .line 600
    const/4 v8, 0x0

    .line 601
    const/16 v18, 0x0

    .line 602
    .line 603
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-object/from16 v9, v18

    .line 607
    .line 608
    :goto_11
    if-eqz v9, :cond_16

    .line 609
    .line 610
    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    :cond_16
    add-int/lit8 v1, v20, 0x1

    .line 614
    .line 615
    move v0, v8

    .line 616
    move/from16 v12, v16

    .line 617
    .line 618
    move-object/from16 v8, v18

    .line 619
    .line 620
    move-object/from16 v9, v21

    .line 621
    .line 622
    goto/16 :goto_3

    .line 623
    .line 624
    :cond_17
    invoke-virtual {v10, v14}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 625
    .line 626
    .line 627
    invoke-interface {v6, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 628
    .line 629
    .line 630
    :cond_18
    return-void
.end method

.method private final buildLinksList(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
    .locals 11

    .line 1
    add-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getLinks()[Lcom/apple/android/music/mediaapi/models/Link;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v2, v1, :cond_0

    .line 13
    .line 14
    aget-object v4, v0, v2

    .line 15
    .line 16
    add-int/lit8 v5, v3, 0x1

    .line 17
    .line 18
    new-instance v6, Lcom/apple/android/music/V;

    .line 19
    .line 20
    invoke-direct {v6}, Lcom/apple/android/music/V;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v7

    .line 27
    new-instance v8, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v9, "divider:link:"

    .line 30
    .line 31
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-virtual {v6, v7}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    iget-object v7, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 45
    .line 46
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    const v8, 0x7f07013a

    .line 51
    .line 52
    .line 53
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    invoke-virtual {v6, v7}, Lcom/apple/android/music/V;->O(F)Lcom/apple/android/music/V;

    .line 58
    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    invoke-virtual {v6, v7}, Lcom/apple/android/music/V;->N(F)Lcom/apple/android/music/V;

    .line 62
    .line 63
    .line 64
    invoke-interface {p0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 65
    .line 66
    .line 67
    new-instance v6, Lcom/apple/android/music/r0;

    .line 68
    .line 69
    invoke-direct {v6}, Lcom/apple/android/music/r0;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    new-instance v9, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v10, "element:"

    .line 83
    .line 84
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v7, ":link:"

    .line 91
    .line 92
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-virtual {v6, v7}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 110
    .line 111
    .line 112
    iput-object v7, v6, Lcom/apple/android/music/r0;->x:Ljava/lang/String;

    .line 113
    .line 114
    new-instance v7, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;

    .line 115
    .line 116
    invoke-direct {v7, p3, v4, p2, v3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$m;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/Link;II)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 120
    .line 121
    .line 122
    iput-object v7, v6, Lcom/apple/android/music/r0;->k:Lcom/airbnb/epoxy/b0;

    .line 123
    .line 124
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$n;

    .line 125
    .line 126
    invoke-direct {v3, v4, p1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$n;-><init>(Lcom/apple/android/music/mediaapi/models/Link;Lcom/apple/android/music/mediaapi/models/EditorialElement;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 130
    .line 131
    .line 132
    iput-object v3, v6, Lcom/apple/android/music/r0;->l:Lcom/airbnb/epoxy/i0;

    .line 133
    .line 134
    invoke-interface {p0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 135
    .line 136
    .line 137
    add-int/lit8 v2, v2, 0x1

    .line 138
    .line 139
    move v3, v5

    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :cond_0
    return-void
.end method

.method private final buildStandardBrickRow(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v3, "children"

    .line 12
    .line 13
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 18
    .line 19
    move-object v5, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v5, 0x0

    .line 22
    :goto_0
    if-eqz v5, :cond_1

    .line 23
    .line 24
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v6, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v6, 0x0

    .line 31
    :goto_1
    iget v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 32
    .line 33
    move-object/from16 v8, p4

    .line 34
    .line 35
    invoke-virtual {v1, v2, v8, v0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    if-eqz v6, :cond_2

    .line 40
    .line 41
    invoke-direct {v1, v6}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->removeMissingContent([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    array-length v3, v3

    .line 46
    if-nez v3, :cond_2

    .line 47
    .line 48
    goto/16 :goto_b

    .line 49
    .line 50
    :cond_2
    if-eqz v6, :cond_11

    .line 51
    .line 52
    new-instance v9, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$s;

    .line 53
    .line 54
    invoke-direct {v9, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$s;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    new-instance v10, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v11, "element:"

    .line 64
    .line 65
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v3, ":carousel"

    .line 72
    .line 73
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v9, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    int-to-float v0, v0

    .line 84
    invoke-virtual {v9, v0}, Lc8/a;->G(F)Lc8/a;

    .line 85
    .line 86
    .line 87
    iget v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->peek:I

    .line 88
    .line 89
    invoke-virtual {v9, v0}, Lc8/a;->L(I)Lc8/a;

    .line 90
    .line 91
    .line 92
    new-instance v12, Lcom/airbnb/epoxy/Carousel$b;

    .line 93
    .line 94
    iget v13, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 95
    .line 96
    iget-object v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const v3, 0x7f0705cc

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    iget v15, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 110
    .line 111
    iget-object v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 112
    .line 113
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const v3, 0x7f070130

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 121
    .line 122
    .line 123
    move-result v16

    .line 124
    iget v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->itemSpacing:I

    .line 125
    .line 126
    move/from16 v17, v0

    .line 127
    .line 128
    invoke-direct/range {v12 .. v17}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v9, v12}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v9, v0}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 139
    .line 140
    .line 141
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$o;

    .line 142
    .line 143
    move/from16 v3, p3

    .line 144
    .line 145
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$o;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v9, v0}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 149
    .line 150
    .line 151
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;

    .line 152
    .line 153
    move-object/from16 v1, p0

    .line 154
    .line 155
    move-object/from16 v2, p1

    .line 156
    .line 157
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 158
    .line 159
    .line 160
    move-object v10, v5

    .line 161
    invoke-virtual {v9, v0}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 162
    .line 163
    .line 164
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    invoke-direct {v1, v6}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->removeMissingContent([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 171
    .line 172
    .line 173
    move-result-object v12

    .line 174
    new-instance v13, Ljava/util/ArrayList;

    .line 175
    .line 176
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 177
    .line 178
    .line 179
    array-length v14, v12

    .line 180
    const/4 v0, 0x0

    .line 181
    :goto_2
    if-ge v0, v14, :cond_10

    .line 182
    .line 183
    aget-object v2, v12, v0

    .line 184
    .line 185
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    if-eqz v3, :cond_3

    .line 190
    .line 191
    const-string v4, "contents"

    .line 192
    .line 193
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_3
    const/4 v3, 0x0

    .line 201
    :goto_3
    if-eqz v3, :cond_5

    .line 202
    .line 203
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    if-eqz v4, :cond_5

    .line 208
    .line 209
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 214
    .line 215
    if-nez v4, :cond_4

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_4
    move-object v6, v4

    .line 219
    goto :goto_5

    .line 220
    :cond_5
    :goto_4
    move-object v6, v2

    .line 221
    :goto_5
    if-eqz v3, :cond_6

    .line 222
    .line 223
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    if-eqz v3, :cond_6

    .line 228
    .line 229
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    if-eqz v3, :cond_6

    .line 234
    .line 235
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    if-nez v3, :cond_8

    .line 240
    .line 241
    :cond_6
    if-eqz v10, :cond_7

    .line 242
    .line 243
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    if-eqz v3, :cond_7

    .line 248
    .line 249
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    if-eqz v3, :cond_7

    .line 254
    .line 255
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    goto :goto_6

    .line 260
    :cond_7
    const/4 v3, 0x0

    .line 261
    :cond_8
    :goto_6
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    if-eqz v4, :cond_e

    .line 266
    .line 267
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    if-eqz v4, :cond_9

    .line 272
    .line 273
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    goto :goto_7

    .line 278
    :cond_9
    const/4 v4, 0x0

    .line 279
    :goto_7
    if-eqz v4, :cond_b

    .line 280
    .line 281
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    if-eqz v4, :cond_a

    .line 286
    .line 287
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    goto :goto_8

    .line 292
    :cond_a
    const/4 v4, 0x0

    .line 293
    goto :goto_8

    .line 294
    :cond_b
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    if-nez v4, :cond_c

    .line 299
    .line 300
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    :cond_c
    :goto_8
    new-instance v5, Lcom/apple/android/music/z1;

    .line 305
    .line 306
    invoke-direct {v5}, Lcom/apple/android/music/z1;-><init>()V

    .line 307
    .line 308
    .line 309
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v15

    .line 317
    move/from16 v16, v0

    .line 318
    .line 319
    new-instance v0, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    invoke-direct {v0, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    const-string v7, ":relationship:"

    .line 328
    .line 329
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-virtual {v5, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 347
    .line 348
    .line 349
    iput-object v0, v5, Lcom/apple/android/music/z1;->y:Ljava/lang/String;

    .line 350
    .line 351
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 360
    .line 361
    .line 362
    iput-object v0, v5, Lcom/apple/android/music/z1;->T:Ljava/lang/Integer;

    .line 363
    .line 364
    sget-object v0, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 365
    .line 366
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 367
    .line 368
    .line 369
    iput-object v0, v5, Lcom/apple/android/music/z1;->L:Lcom/apple/android/music/i0;

    .line 370
    .line 371
    iget v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->BRICK_ROW_ARTWORK_ASPECT_RATIO:F

    .line 372
    .line 373
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 374
    .line 375
    .line 376
    iput v0, v5, Lcom/apple/android/music/z1;->U:F

    .line 377
    .line 378
    invoke-direct {v1, v2, v6}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getImageViewArtworkUrl(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 383
    .line 384
    .line 385
    iput-object v0, v5, Lcom/apple/android/music/z1;->x:Ljava/lang/String;

    .line 386
    .line 387
    iget-object v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->defaultBindingComponent:Lq8/W2;

    .line 388
    .line 389
    const/4 v7, 0x0

    .line 390
    const/4 v15, 0x0

    .line 391
    invoke-virtual {v6, v7, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-virtual {v0, v1}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 404
    .line 405
    .line 406
    iput-object v0, v5, Lcom/apple/android/music/z1;->H:Ljava/lang/Integer;

    .line 407
    .line 408
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 409
    .line 410
    .line 411
    iput-object v4, v5, Lcom/apple/android/music/z1;->M:Ljava/lang/String;

    .line 412
    .line 413
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 418
    .line 419
    .line 420
    iput-boolean v0, v5, Lcom/apple/android/music/z1;->V:Z

    .line 421
    .line 422
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 427
    .line 428
    .line 429
    iput-boolean v0, v5, Lcom/apple/android/music/z1;->W:Z

    .line 430
    .line 431
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    if-eqz v0, :cond_d

    .line 436
    .line 437
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignBadge()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    goto :goto_9

    .line 442
    :cond_d
    move-object v0, v7

    .line 443
    :goto_9
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 444
    .line 445
    .line 446
    iput-object v0, v5, Lcom/apple/android/music/z1;->Q:Ljava/lang/String;

    .line 447
    .line 448
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;

    .line 449
    .line 450
    move-object v1, v8

    .line 451
    move-object v8, v5

    .line 452
    move-object v5, v1

    .line 453
    move-object/from16 v4, p0

    .line 454
    .line 455
    move-object v1, v2

    .line 456
    move-object/from16 v2, p1

    .line 457
    .line 458
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 459
    .line 460
    .line 461
    move-object v3, v0

    .line 462
    move-object v0, v1

    .line 463
    move-object v1, v4

    .line 464
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 465
    .line 466
    .line 467
    iput-object v3, v8, Lcom/apple/android/music/z1;->k:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$q;

    .line 468
    .line 469
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$r;

    .line 470
    .line 471
    invoke-direct {v3, v1, v2, v0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$r;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 475
    .line 476
    .line 477
    iput-object v3, v8, Lcom/apple/android/music/z1;->l:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$r;

    .line 478
    .line 479
    move-object v5, v8

    .line 480
    goto :goto_a

    .line 481
    :cond_e
    move/from16 v16, v0

    .line 482
    .line 483
    move-object v0, v2

    .line 484
    const/4 v7, 0x0

    .line 485
    const/4 v15, 0x0

    .line 486
    move-object/from16 v2, p1

    .line 487
    .line 488
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-object v5, v7

    .line 492
    :goto_a
    if-eqz v5, :cond_f

    .line 493
    .line 494
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    :cond_f
    add-int/lit8 v0, v16, 0x1

    .line 498
    .line 499
    move-object/from16 v8, p4

    .line 500
    .line 501
    goto/16 :goto_2

    .line 502
    .line 503
    :cond_10
    invoke-virtual {v9, v13}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 504
    .line 505
    .line 506
    invoke-interface {v1, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 507
    .line 508
    .line 509
    :cond_11
    :goto_b
    return-void
.end method

.method private final buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p3

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    new-array v1, v6, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    aput-object v2, v1, v7

    .line 12
    .line 13
    invoke-direct {v4, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->removeMissingContent([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    array-length v1, v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto/16 :goto_e

    .line 21
    .line 22
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v8, "contents"

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    move-object v10, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v10, 0x0

    .line 45
    :goto_0
    if-eqz v10, :cond_2

    .line 46
    .line 47
    invoke-static {v10}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    const/4 v1, 0x0

    .line 65
    :goto_1
    if-nez v1, :cond_3

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    const/4 v5, 0x6

    .line 73
    if-eq v3, v5, :cond_a

    .line 74
    .line 75
    :goto_2
    if-nez v1, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    const/16 v5, 0xb

    .line 83
    .line 84
    if-eq v3, v5, :cond_a

    .line 85
    .line 86
    :goto_3
    if-nez v1, :cond_5

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    const/16 v5, 0xc

    .line 94
    .line 95
    if-eq v3, v5, :cond_a

    .line 96
    .line 97
    :goto_4
    if-nez v1, :cond_6

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    const/16 v5, 0x21

    .line 105
    .line 106
    if-ne v3, v5, :cond_7

    .line 107
    .line 108
    goto :goto_8

    .line 109
    :cond_7
    :goto_5
    if-nez v1, :cond_8

    .line 110
    .line 111
    goto :goto_7

    .line 112
    :cond_8
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    const/16 v3, 0xe

    .line 117
    .line 118
    if-ne v1, v3, :cond_9

    .line 119
    .line 120
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_UPLOADED_VIDEO:I

    .line 121
    .line 122
    :goto_6
    move-object/from16 v5, p4

    .line 123
    .line 124
    goto :goto_9

    .line 125
    :cond_9
    :goto_7
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_a
    :goto_8
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN_FOR_PROFILE:I

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :goto_9
    invoke-virtual {v4, v2, v5, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-eqz v10, :cond_10

    .line 136
    .line 137
    new-instance v11, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$x;

    .line 138
    .line 139
    invoke-direct {v11, v4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$x;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    new-instance v13, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    const-string v14, "element:"

    .line 149
    .line 150
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v12, ":carousel"

    .line 157
    .line 158
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v12

    .line 165
    invoke-virtual {v11, v12}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    int-to-float v1, v1

    .line 169
    invoke-virtual {v11, v1}, Lc8/a;->G(F)Lc8/a;

    .line 170
    .line 171
    .line 172
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->peek:I

    .line 173
    .line 174
    invoke-virtual {v11, v1}, Lc8/a;->L(I)Lc8/a;

    .line 175
    .line 176
    .line 177
    new-instance v15, Lcom/airbnb/epoxy/Carousel$b;

    .line 178
    .line 179
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 180
    .line 181
    iget-object v12, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 182
    .line 183
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 184
    .line 185
    .line 186
    move-result-object v12

    .line 187
    const v13, 0x7f0705cc

    .line 188
    .line 189
    .line 190
    invoke-virtual {v12, v13}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 191
    .line 192
    .line 193
    move-result v17

    .line 194
    iget v12, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 195
    .line 196
    iget-object v13, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 197
    .line 198
    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    move/from16 v21, v6

    .line 203
    .line 204
    const v6, 0x7f070130

    .line 205
    .line 206
    .line 207
    invoke-virtual {v13, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 208
    .line 209
    .line 210
    move-result v19

    .line 211
    iget v6, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->itemSpacing:I

    .line 212
    .line 213
    move/from16 v16, v1

    .line 214
    .line 215
    move/from16 v20, v6

    .line 216
    .line 217
    move/from16 v18, v12

    .line 218
    .line 219
    invoke-direct/range {v15 .. v20}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v11, v15}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {v11, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    new-instance v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$t;

    .line 239
    .line 240
    invoke-direct {v1, v4, v2, v0, v3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$t;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v11, v1}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 244
    .line 245
    .line 246
    new-instance v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$u;

    .line 247
    .line 248
    invoke-direct {v1, v4, v2, v0, v3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$u;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v11, v1}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 252
    .line 253
    .line 254
    new-instance v6, Ljava/util/ArrayList;

    .line 255
    .line 256
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 257
    .line 258
    .line 259
    array-length v12, v10

    .line 260
    move v13, v7

    .line 261
    :goto_a
    if-ge v13, v12, :cond_f

    .line 262
    .line 263
    aget-object v1, v10, v13

    .line 264
    .line 265
    iget-object v0, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->socialBadging:LXa/b;

    .line 266
    .line 267
    move-object/from16 v15, p2

    .line 268
    .line 269
    if-eqz v0, :cond_b

    .line 270
    .line 271
    invoke-virtual {v0, v1, v15}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    goto :goto_b

    .line 276
    :cond_b
    const/4 v0, 0x0

    .line 277
    :goto_b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    if-eqz v3, :cond_c

    .line 282
    .line 283
    invoke-interface {v3, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 288
    .line 289
    if-eqz v3, :cond_c

    .line 290
    .line 291
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    if-eqz v3, :cond_c

    .line 296
    .line 297
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    if-eqz v3, :cond_c

    .line 302
    .line 303
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    goto :goto_c

    .line 308
    :cond_c
    const/4 v3, 0x0

    .line 309
    :goto_c
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 310
    .line 311
    .line 312
    move-result-object v16

    .line 313
    if-eqz v16, :cond_d

    .line 314
    .line 315
    new-instance v7, Lcom/apple/android/music/v1;

    .line 316
    .line 317
    invoke-direct {v7}, Lcom/apple/android/music/v1;-><init>()V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v9

    .line 324
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    move-object/from16 p3, v3

    .line 329
    .line 330
    new-instance v3, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    invoke-direct {v3, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    const-string v9, ":relationship:"

    .line 339
    .line 340
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    invoke-virtual {v7, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 358
    .line 359
    .line 360
    iput-object v2, v7, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 361
    .line 362
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 371
    .line 372
    .line 373
    iput-object v2, v7, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 374
    .line 375
    invoke-static {v1}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 380
    .line 381
    .line 382
    iput-object v2, v7, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 383
    .line 384
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 389
    .line 390
    .line 391
    iput-object v2, v7, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 392
    .line 393
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 394
    .line 395
    .line 396
    move-result v2

    .line 397
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 398
    .line 399
    .line 400
    iput v2, v7, Lcom/apple/android/music/v1;->W:F

    .line 401
    .line 402
    iget-object v2, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->defaultBindingComponent:Lq8/W2;

    .line 403
    .line 404
    const/4 v3, 0x0

    .line 405
    const/4 v9, 0x0

    .line 406
    invoke-virtual {v1, v9, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 407
    .line 408
    .line 409
    move-result-object v4

    .line 410
    invoke-virtual {v2, v4}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 419
    .line 420
    .line 421
    iput-object v2, v7, Lcom/apple/android/music/v1;->L:Ljava/lang/Integer;

    .line 422
    .line 423
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 428
    .line 429
    .line 430
    iput-object v2, v7, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 431
    .line 432
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 433
    .line 434
    .line 435
    move-result v2

    .line 436
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 437
    .line 438
    .line 439
    iput-boolean v2, v7, Lcom/apple/android/music/v1;->Y:Z

    .line 440
    .line 441
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 442
    .line 443
    .line 444
    move-result v2

    .line 445
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 446
    .line 447
    .line 448
    iput-boolean v2, v7, Lcom/apple/android/music/v1;->Z:Z

    .line 449
    .line 450
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 455
    .line 456
    .line 457
    iput-object v2, v7, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 458
    .line 459
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 460
    .line 461
    .line 462
    iput-object v0, v7, Lcom/apple/android/music/v1;->X:Ljava/util/List;

    .line 463
    .line 464
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;

    .line 465
    .line 466
    move-object/from16 v4, p0

    .line 467
    .line 468
    move-object/from16 v2, p1

    .line 469
    .line 470
    move/from16 v16, v3

    .line 471
    .line 472
    move-object/from16 v3, p3

    .line 473
    .line 474
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$v;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 478
    .line 479
    .line 480
    iput-object v0, v7, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 481
    .line 482
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;

    .line 483
    .line 484
    invoke-direct {v0, v4, v2, v1, v3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$w;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 488
    .line 489
    .line 490
    iput-object v0, v7, Lcom/apple/android/music/v1;->x:Lcom/airbnb/epoxy/i0;

    .line 491
    .line 492
    goto :goto_d

    .line 493
    :cond_d
    move/from16 v16, v7

    .line 494
    .line 495
    const/4 v9, 0x0

    .line 496
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-object v7, v9

    .line 500
    :goto_d
    if-eqz v7, :cond_e

    .line 501
    .line 502
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    :cond_e
    add-int/lit8 v13, v13, 0x1

    .line 506
    .line 507
    move-object/from16 v5, p4

    .line 508
    .line 509
    move/from16 v7, v16

    .line 510
    .line 511
    goto/16 :goto_a

    .line 512
    .line 513
    :cond_f
    invoke-virtual {v11, v6}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 514
    .line 515
    .line 516
    invoke-interface {v4, v11}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 517
    .line 518
    .line 519
    :cond_10
    :goto_e
    return-void
.end method

.method private final buildTrackSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
    .locals 21

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    const/4 v7, 0x1

    .line 8
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TRACK_SWOOSH_ROWS_ON_SCREEN:I

    .line 9
    .line 10
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TRACK_SWOOSH_COLUMNS_ON_SCREEN:I

    .line 11
    .line 12
    mul-int/2addr v1, v3

    .line 13
    move-object/from16 v6, p3

    .line 14
    .line 15
    invoke-virtual {v4, v2, v6, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_7

    .line 24
    .line 25
    const-string v8, "contents"

    .line 26
    .line 27
    invoke-interface {v3, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 32
    .line 33
    if-eqz v3, :cond_7

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    if-eqz v9, :cond_7

    .line 40
    .line 41
    new-instance v10, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$C;

    .line 42
    .line 43
    invoke-direct {v10, v4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$C;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v5, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    const-string v11, "element:"

    .line 53
    .line 54
    invoke-direct {v5, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v3, ":carousel"

    .line 61
    .line 62
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v10, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TRACK_SWOOSH_ROWS_ON_SCREEN:I

    .line 73
    .line 74
    invoke-virtual {v10, v3}, Lc8/a;->D(I)Lc8/a;

    .line 75
    .line 76
    .line 77
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TRACK_SWOOSH_COLUMNS_ON_SCREEN:I

    .line 78
    .line 79
    int-to-float v3, v3

    .line 80
    invoke-virtual {v10, v3}, Lc8/a;->G(F)Lc8/a;

    .line 81
    .line 82
    .line 83
    iget-object v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 84
    .line 85
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    const v5, 0x7f070194

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    iget v5, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->peek:I

    .line 97
    .line 98
    add-int/2addr v5, v3

    .line 99
    invoke-virtual {v10, v5}, Lc8/a;->L(I)Lc8/a;

    .line 100
    .line 101
    .line 102
    iget v14, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 103
    .line 104
    sub-int v12, v14, v3

    .line 105
    .line 106
    new-instance v11, Lcom/airbnb/epoxy/Carousel$b;

    .line 107
    .line 108
    iget-object v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 109
    .line 110
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const v5, 0x7f070130

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 118
    .line 119
    .line 120
    move-result v15

    .line 121
    const/16 v16, 0x0

    .line 122
    .line 123
    const/4 v13, 0x0

    .line 124
    invoke-direct/range {v11 .. v16}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v10, v11}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v10, v3}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 135
    .line 136
    .line 137
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$y;

    .line 138
    .line 139
    invoke-direct {v3, v4, v2, v0, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$y;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10, v3}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 143
    .line 144
    .line 145
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$z;

    .line 146
    .line 147
    invoke-direct {v3, v4, v2, v0, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$z;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v10, v3}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    new-instance v5, Lp7/a;

    .line 160
    .line 161
    const/4 v11, 0x0

    .line 162
    invoke-direct {v5, v9, v11, v11}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 163
    .line 164
    .line 165
    new-instance v12, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 168
    .line 169
    .line 170
    array-length v13, v9

    .line 171
    const/4 v0, 0x0

    .line 172
    move v14, v0

    .line 173
    :goto_0
    if-ge v14, v13, :cond_6

    .line 174
    .line 175
    aget-object v1, v9, v14

    .line 176
    .line 177
    add-int/lit8 v15, v0, 0x1

    .line 178
    .line 179
    sget-object v3, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    invoke-static {v1}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    if-eqz v11, :cond_0

    .line 193
    .line 194
    invoke-interface {v11, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v11

    .line 198
    check-cast v11, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 199
    .line 200
    if-eqz v11, :cond_0

    .line 201
    .line 202
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 203
    .line 204
    .line 205
    move-result-object v11

    .line 206
    if-eqz v11, :cond_0

    .line 207
    .line 208
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 209
    .line 210
    .line 211
    move-result-object v11

    .line 212
    if-eqz v11, :cond_0

    .line 213
    .line 214
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    goto :goto_1

    .line 219
    :cond_0
    const/4 v11, 0x0

    .line 220
    :goto_1
    sget-object v16, Lka/d;->a:Lai/t;

    .line 221
    .line 222
    if-eqz v1, :cond_2

    .line 223
    .line 224
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 225
    .line 226
    .line 227
    move-result-object v16

    .line 228
    if-eqz v16, :cond_2

    .line 229
    .line 230
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v16

    .line 234
    if-nez v16, :cond_1

    .line 235
    .line 236
    goto :goto_3

    .line 237
    :cond_1
    :goto_2
    move/from16 v17, v7

    .line 238
    .line 239
    move-object/from16 v7, v16

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_2
    :goto_3
    const-string v16, ""

    .line 243
    .line 244
    goto :goto_2

    .line 245
    :goto_4
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 246
    .line 247
    .line 248
    move-result-object v16

    .line 249
    if-eqz v16, :cond_4

    .line 250
    .line 251
    move-object/from16 v16, v8

    .line 252
    .line 253
    new-instance v8, Lcom/apple/android/music/s1;

    .line 254
    .line 255
    invoke-direct {v8}, Lcom/apple/android/music/s1;-><init>()V

    .line 256
    .line 257
    .line 258
    move/from16 v18, v0

    .line 259
    .line 260
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-virtual {v8, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 272
    .line 273
    .line 274
    iput-object v0, v8, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 275
    .line 276
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 281
    .line 282
    .line 283
    iput-boolean v0, v8, Lcom/apple/android/music/s1;->a0:Z

    .line 284
    .line 285
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 290
    .line 291
    .line 292
    iput-boolean v0, v8, Lcom/apple/android/music/s1;->b0:Z

    .line 293
    .line 294
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    iget-object v2, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 299
    .line 300
    invoke-interface {v0, v2}, Lmb/a;->h(Landroid/content/Context;)Z

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    xor-int/lit8 v0, v0, 0x1

    .line 305
    .line 306
    invoke-static {v1, v0}, Lq8/G0;->F(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Z

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 311
    .line 312
    .line 313
    iput-boolean v0, v8, Lcom/apple/android/music/s1;->c0:Z

    .line 314
    .line 315
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 316
    .line 317
    .line 318
    iput-object v7, v8, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 319
    .line 320
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 325
    .line 326
    .line 327
    iput-object v0, v8, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 328
    .line 329
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 330
    .line 331
    .line 332
    move/from16 v0, v17

    .line 333
    .line 334
    iput-boolean v0, v8, Lcom/apple/android/music/s1;->Y:Z

    .line 335
    .line 336
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 341
    .line 342
    .line 343
    iput-object v0, v8, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 344
    .line 345
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 350
    .line 351
    .line 352
    iput v0, v8, Lcom/apple/android/music/s1;->T:I

    .line 353
    .line 354
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    if-eqz v0, :cond_3

    .line 359
    .line 360
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 361
    .line 362
    .line 363
    move-result-wide v19

    .line 364
    :goto_5
    move-object v2, v1

    .line 365
    move-wide/from16 v0, v19

    .line 366
    .line 367
    goto :goto_6

    .line 368
    :cond_3
    const-wide/16 v19, 0x0

    .line 369
    .line 370
    goto :goto_5

    .line 371
    :goto_6
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 372
    .line 373
    .line 374
    iput-wide v0, v8, Lcom/apple/android/music/s1;->X:J

    .line 375
    .line 376
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 377
    .line 378
    .line 379
    iput v3, v8, Lcom/apple/android/music/s1;->V:I

    .line 380
    .line 381
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 386
    .line 387
    .line 388
    iput v0, v8, Lcom/apple/android/music/s1;->U:F

    .line 389
    .line 390
    iget v0, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->TRACK_SWOOSH_ROWS_ON_SCREEN:I

    .line 391
    .line 392
    rem-int v0, v18, v0

    .line 393
    .line 394
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 399
    .line 400
    .line 401
    iput-object v0, v8, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 402
    .line 403
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;

    .line 404
    .line 405
    move-object v1, v2

    .line 406
    move-object v3, v11

    .line 407
    move-object/from16 v2, p1

    .line 408
    .line 409
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$A;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lp7/a;Lcom/apple/android/music/common/S0;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 413
    .line 414
    .line 415
    iput-object v0, v8, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 416
    .line 417
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$B;

    .line 418
    .line 419
    invoke-direct {v0, v4, v2, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$B;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 423
    .line 424
    .line 425
    iput-object v0, v8, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 426
    .line 427
    goto :goto_7

    .line 428
    :cond_4
    move-object/from16 v16, v8

    .line 429
    .line 430
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    const/4 v8, 0x0

    .line 434
    :goto_7
    if-eqz v8, :cond_5

    .line 435
    .line 436
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    :cond_5
    const/16 v17, 0x1

    .line 440
    .line 441
    add-int/lit8 v14, v14, 0x1

    .line 442
    .line 443
    move-object/from16 v6, p3

    .line 444
    .line 445
    move v0, v15

    .line 446
    move-object/from16 v8, v16

    .line 447
    .line 448
    move/from16 v7, v17

    .line 449
    .line 450
    const/4 v11, 0x0

    .line 451
    goto/16 :goto_0

    .line 452
    .line 453
    :cond_6
    invoke-virtual {v10, v12}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 454
    .line 455
    .line 456
    invoke-interface {v4, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 457
    .line 458
    .line 459
    :cond_7
    return-void
.end method

.method private final buildWhitetailSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p3

    .line 6
    .line 7
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v6, "contents"

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    move-object v8, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v8, 0x0

    .line 30
    :goto_0
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->WHITETAIL_SWOOSH_COLUMNS_ON_SCREEN:I

    .line 31
    .line 32
    move-object/from16 v5, p4

    .line 33
    .line 34
    invoke-virtual {v4, v2, v5, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-eqz v8, :cond_6

    .line 39
    .line 40
    new-instance v9, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$H;

    .line 41
    .line 42
    invoke-direct {v9, v4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$H;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    new-instance v11, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v12, "element:"

    .line 52
    .line 53
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v10, ":carousel"

    .line 60
    .line 61
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 69
    .line 70
    .line 71
    int-to-float v1, v1

    .line 72
    invoke-virtual {v9, v1}, Lc8/a;->G(F)Lc8/a;

    .line 73
    .line 74
    .line 75
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->peek:I

    .line 76
    .line 77
    invoke-virtual {v9, v1}, Lc8/a;->L(I)Lc8/a;

    .line 78
    .line 79
    .line 80
    new-instance v13, Lcom/airbnb/epoxy/Carousel$b;

    .line 81
    .line 82
    iget v14, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 83
    .line 84
    iget-object v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 85
    .line 86
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const v10, 0x7f0705cc

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 94
    .line 95
    .line 96
    move-result v15

    .line 97
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 98
    .line 99
    iget-object v10, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 100
    .line 101
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    const v11, 0x7f070130

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 109
    .line 110
    .line 111
    move-result v17

    .line 112
    iget v10, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->itemSpacing:I

    .line 113
    .line 114
    move/from16 v16, v1

    .line 115
    .line 116
    move/from16 v18, v10

    .line 117
    .line 118
    invoke-direct/range {v13 .. v18}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v9, v13}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v9, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 129
    .line 130
    .line 131
    new-instance v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$D;

    .line 132
    .line 133
    invoke-direct {v1, v4, v2, v0, v3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$D;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v9, v1}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 137
    .line 138
    .line 139
    new-instance v1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$E;

    .line 140
    .line 141
    invoke-direct {v1, v4, v2, v0, v3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$E;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v9, v1}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    new-instance v10, Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 156
    .line 157
    .line 158
    array-length v11, v8

    .line 159
    const/4 v14, 0x0

    .line 160
    :goto_1
    if-ge v14, v11, :cond_5

    .line 161
    .line 162
    aget-object v1, v8, v14

    .line 163
    .line 164
    iget-object v0, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->socialBadging:LXa/b;

    .line 165
    .line 166
    move-object/from16 v15, p2

    .line 167
    .line 168
    if-eqz v0, :cond_1

    .line 169
    .line 170
    invoke-virtual {v0, v1, v15}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    goto :goto_2

    .line 175
    :cond_1
    const/4 v0, 0x0

    .line 176
    :goto_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    if-eqz v3, :cond_2

    .line 181
    .line 182
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 187
    .line 188
    if-eqz v3, :cond_2

    .line 189
    .line 190
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    if-eqz v3, :cond_2

    .line 195
    .line 196
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    if-eqz v3, :cond_2

    .line 201
    .line 202
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    goto :goto_3

    .line 207
    :cond_2
    const/4 v3, 0x0

    .line 208
    :goto_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 209
    .line 210
    .line 211
    move-result-object v16

    .line 212
    if-eqz v16, :cond_3

    .line 213
    .line 214
    new-instance v7, Lcom/apple/android/music/t1;

    .line 215
    .line 216
    invoke-direct {v7}, Lcom/apple/android/music/t1;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v13

    .line 223
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    move-object/from16 v17, v3

    .line 228
    .line 229
    new-instance v3, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    const-string v13, ":relationship:"

    .line 238
    .line 239
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-virtual {v7, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 257
    .line 258
    .line 259
    iput-object v2, v7, Lcom/apple/android/music/t1;->y:Ljava/lang/String;

    .line 260
    .line 261
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 270
    .line 271
    .line 272
    iput-object v2, v7, Lcom/apple/android/music/t1;->U:Ljava/lang/Integer;

    .line 273
    .line 274
    sget-object v2, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 275
    .line 276
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 277
    .line 278
    .line 279
    iput-object v2, v7, Lcom/apple/android/music/t1;->L:Lcom/apple/android/music/i0;

    .line 280
    .line 281
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 286
    .line 287
    .line 288
    iput-object v2, v7, Lcom/apple/android/music/t1;->x:Ljava/lang/String;

    .line 289
    .line 290
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 295
    .line 296
    .line 297
    iput v2, v7, Lcom/apple/android/music/t1;->V:F

    .line 298
    .line 299
    iget-object v2, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->defaultBindingComponent:Lq8/W2;

    .line 300
    .line 301
    const/4 v3, 0x0

    .line 302
    const/4 v13, 0x0

    .line 303
    invoke-virtual {v1, v13, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    invoke-virtual {v2, v4}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 316
    .line 317
    .line 318
    iput-object v2, v7, Lcom/apple/android/music/t1;->H:Ljava/lang/Integer;

    .line 319
    .line 320
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 325
    .line 326
    .line 327
    iput-object v2, v7, Lcom/apple/android/music/t1;->M:Ljava/lang/String;

    .line 328
    .line 329
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 330
    .line 331
    .line 332
    move-result v2

    .line 333
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 334
    .line 335
    .line 336
    iput-boolean v2, v7, Lcom/apple/android/music/t1;->X:Z

    .line 337
    .line 338
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 343
    .line 344
    .line 345
    iput-boolean v2, v7, Lcom/apple/android/music/t1;->Y:Z

    .line 346
    .line 347
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getDescription()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 352
    .line 353
    .line 354
    iput-object v2, v7, Lcom/apple/android/music/t1;->Q:Ljava/lang/String;

    .line 355
    .line 356
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 357
    .line 358
    .line 359
    iput-object v0, v7, Lcom/apple/android/music/t1;->W:Ljava/util/List;

    .line 360
    .line 361
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$F;

    .line 362
    .line 363
    move-object/from16 v4, p0

    .line 364
    .line 365
    move-object/from16 v2, p1

    .line 366
    .line 367
    move/from16 v16, v3

    .line 368
    .line 369
    move-object/from16 v3, v17

    .line 370
    .line 371
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$F;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 375
    .line 376
    .line 377
    iput-object v0, v7, Lcom/apple/android/music/t1;->k:Lcom/airbnb/epoxy/b0;

    .line 378
    .line 379
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$G;

    .line 380
    .line 381
    invoke-direct {v0, v4, v2, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$G;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 385
    .line 386
    .line 387
    iput-object v0, v7, Lcom/apple/android/music/t1;->l:Lcom/airbnb/epoxy/i0;

    .line 388
    .line 389
    goto :goto_4

    .line 390
    :cond_3
    const/4 v13, 0x0

    .line 391
    const/16 v16, 0x0

    .line 392
    .line 393
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-object v7, v13

    .line 397
    :goto_4
    if-eqz v7, :cond_4

    .line 398
    .line 399
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    :cond_4
    add-int/lit8 v14, v14, 0x1

    .line 403
    .line 404
    move-object/from16 v5, p4

    .line 405
    .line 406
    goto/16 :goto_1

    .line 407
    .line 408
    :cond_5
    invoke-virtual {v9, v10}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 409
    .line 410
    .line 411
    invoke-interface {v4, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 412
    .line 413
    .line 414
    :cond_6
    return-void
.end method

.method private final getContainerViewItemsDataSource([Lcom/apple/android/music/mediaapi/models/MediaEntity;)LZ6/f;
    .locals 1

    .line 1
    new-instance p0, Lp7/a;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v0}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method private final getHeroImageViewArtworkUrl(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/16 v0, 0x140

    .line 12
    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 21
    .line 22
    const/4 p1, 0x2

    .line 23
    const/4 v0, 0x0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {p2, p0, v1, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_COVER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    invoke-virtual {p2, p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :cond_1
    :goto_0
    sget-object p1, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 39
    .line 40
    invoke-static {p0, p1}, Li7/e;->j(Ljava/lang/String;Lj7/a;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method private final getHeroViewFooterArtworkImageUrl(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/16 v0, 0x13d

    .line 10
    .line 11
    if-ne p1, v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    if-eq p1, v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x5

    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/16 v0, 0xe

    .line 30
    .line 31
    if-eq p1, v0, :cond_1

    .line 32
    .line 33
    const/16 v0, 0x1b

    .line 34
    .line 35
    if-eq p1, v0, :cond_1

    .line 36
    .line 37
    const/16 v0, 0x2a

    .line 38
    .line 39
    if-eq p1, v0, :cond_1

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :cond_2
    :goto_0
    return-object p0
.end method

.method private final getHeroViewFooterTitle(Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto :goto_2

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x13d

    .line 10
    .line 11
    if-ne v0, v1, :cond_8

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 p3, 0xb

    .line 18
    .line 19
    if-eq p1, p3, :cond_2

    .line 20
    .line 21
    const/16 p3, 0xc

    .line 22
    .line 23
    if-eq p1, p3, :cond_2

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :cond_1
    return-object p0

    .line 42
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    move-object p1, p0

    .line 60
    :goto_0
    if-eqz p1, :cond_6

    .line 61
    .line 62
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    :cond_5
    return-object p0

    .line 86
    :cond_6
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_7

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    :cond_7
    return-object p0

    .line 103
    :cond_8
    :goto_2
    if-nez p1, :cond_9

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    const/16 v1, 0x182

    .line 111
    .line 112
    if-ne v0, v1, :cond_c

    .line 113
    .line 114
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    const/4 p1, 0x1

    .line 119
    if-eq p0, p1, :cond_b

    .line 120
    .line 121
    const/4 p1, 0x2

    .line 122
    if-eq p0, p1, :cond_b

    .line 123
    .line 124
    const/4 p1, 0x3

    .line 125
    if-eq p0, p1, :cond_b

    .line 126
    .line 127
    const/16 p1, 0xe

    .line 128
    .line 129
    if-eq p0, p1, :cond_a

    .line 130
    .line 131
    const/16 p1, 0x2a

    .line 132
    .line 133
    if-eq p0, p1, :cond_a

    .line 134
    .line 135
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :cond_a
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :cond_b
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :cond_c
    :goto_3
    if-nez p1, :cond_d

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_d
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    const/16 p2, 0x18a

    .line 158
    .line 159
    if-ne p1, p2, :cond_e

    .line 160
    .line 161
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    if-eqz p1, :cond_e

    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    :cond_e
    :goto_4
    return-object p0
.end method

.method private final getHeroViewSubTitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eq p0, v0, :cond_13

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_12

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_12

    .line 14
    .line 15
    const/4 v0, 0x6

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eq p0, v0, :cond_10

    .line 18
    .line 19
    const/16 v0, 0xe

    .line 20
    .line 21
    if-eq p0, v0, :cond_13

    .line 22
    .line 23
    const/16 v0, 0x1b

    .line 24
    .line 25
    if-eq p0, v0, :cond_13

    .line 26
    .line 27
    const/16 v0, 0x1e

    .line 28
    .line 29
    if-eq p0, v0, :cond_c

    .line 30
    .line 31
    const/16 v0, 0x21

    .line 32
    .line 33
    if-eq p0, v0, :cond_8

    .line 34
    .line 35
    const/16 v0, 0x8

    .line 36
    .line 37
    if-eq p0, v0, :cond_13

    .line 38
    .line 39
    const/16 v0, 0x9

    .line 40
    .line 41
    if-eq p0, v0, :cond_4

    .line 42
    .line 43
    const/16 v0, 0xb

    .line 44
    .line 45
    if-eq p0, v0, :cond_0

    .line 46
    .line 47
    const/16 v0, 0xc

    .line 48
    .line 49
    if-eq p0, v0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-nez p0, :cond_1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    return-object p0

    .line 76
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-eqz p0, :cond_3

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_3

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :cond_3
    return-object v1

    .line 94
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    if-eqz p0, :cond_6

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-eqz p0, :cond_6

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-nez p0, :cond_5

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    return-object p0

    .line 114
    :cond_6
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-eqz p0, :cond_7

    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_7

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_7
    return-object v1

    .line 132
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-eqz p0, :cond_a

    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    if-eqz p0, :cond_a

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    if-nez p0, :cond_9

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_9
    return-object p0

    .line 152
    :cond_a
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    if-eqz p0, :cond_b

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-eqz p0, :cond_b

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    return-object p0

    .line 169
    :cond_b
    return-object v1

    .line 170
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    if-eqz p0, :cond_e

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    if-eqz p0, :cond_e

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    if-nez p0, :cond_d

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_d
    return-object p0

    .line 190
    :cond_e
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    if-eqz p0, :cond_f

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    if-eqz p0, :cond_f

    .line 201
    .line 202
    invoke-static {v2, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    check-cast p0, Ljava/lang/String;

    .line 207
    .line 208
    return-object p0

    .line 209
    :cond_f
    return-object v1

    .line 210
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    if-eqz p0, :cond_11

    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    if-eqz p0, :cond_11

    .line 221
    .line 222
    invoke-static {v2, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    check-cast p0, Ljava/lang/String;

    .line 227
    .line 228
    return-object p0

    .line 229
    :cond_11
    return-object v1

    .line 230
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    if-eqz p0, :cond_15

    .line 240
    .line 241
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    if-nez p0, :cond_14

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_14
    return-object p0

    .line 249
    :cond_15
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    if-eqz p0, :cond_16

    .line 254
    .line 255
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUploadingArtistName()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    goto :goto_5

    .line 260
    :cond_16
    move-object p0, v1

    .line 261
    :goto_5
    if-nez p0, :cond_18

    .line 262
    .line 263
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    if-eqz p0, :cond_17

    .line 268
    .line 269
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUploadingBrandName()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    return-object p0

    .line 274
    :cond_17
    return-object v1

    .line 275
    :cond_18
    return-object p0
.end method

.method private final getImageViewArtworkUrl(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-static {p2, p0, v1, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_COVER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-virtual {p2, p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :cond_1
    :goto_0
    sget-object p1, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 31
    .line 32
    invoke-static {p0, p1}, Li7/e;->j(Ljava/lang/String;Lj7/a;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private final logEditorialElementImpression(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v3, "shelf"

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/16 v6, 0x60

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    move v2, p2

    .line 9
    move-object v4, p4

    .line 10
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->impressionLogger:LN8/d;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 p4, 0x0

    .line 23
    invoke-virtual {p2, p1, p4}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz p3, :cond_1

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->impressionLogger:LN8/d;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public static synthetic logEditorialElementImpression$default(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p6, :cond_1

    .line 2
    .line 3
    and-int/lit8 p5, p5, 0x8

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->logEditorialElementImpression(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: logEditorialElementImpression"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method private final removeMissingContent([Lcom/apple/android/music/mediaapi/models/MediaEntity;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 7

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_5

    .line 8
    .line 9
    array-length v1, p1

    .line 10
    move v2, v0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_5

    .line 12
    .line 13
    aget-object v3, p1, v2

    .line 14
    .line 15
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const/4 v5, 0x0

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    const-string v6, "contents"

    .line 23
    .line 24
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 29
    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    move-object v4, v5

    .line 38
    :goto_1
    if-eqz v4, :cond_1

    .line 39
    .line 40
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_1
    move-object v4, v5

    .line 48
    :goto_2
    if-nez v4, :cond_3

    .line 49
    .line 50
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    if-eqz v4, :cond_4

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLink()Lcom/apple/android/music/mediaapi/models/Link;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    :cond_2
    if-eqz v5, :cond_4

    .line 67
    .line 68
    :cond_3
    invoke-interface {p0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_5
    new-array p1, v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    invoke-interface {p0, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 81
    .line 82
    return-object p0
.end method

.method private final shouldShowSeeAll(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-string v1, "contents"

    .line 9
    .line 10
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p0, v0

    .line 24
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const-string v1, "room"

    .line 31
    .line 32
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 37
    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    move-object v0, p1

    .line 51
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    :cond_1
    if-eqz v0, :cond_3

    .line 54
    .line 55
    if-eqz p0, :cond_3

    .line 56
    .line 57
    array-length p1, p0

    .line 58
    if-nez p1, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    array-length p0, p0

    .line 62
    if-le p0, p2, :cond_3

    .line 63
    .line 64
    const/4 p0, 0x1

    .line 65
    return p0

    .line 66
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 67
    return p0
.end method


# virtual methods
.method public final addDivider(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "idStr"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/V;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/android/music/V;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const v1, 0x7f07013a

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {v0, p1}, Lcom/apple/android/music/V;->O(F)Lcom/apple/android/music/V;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lcom/apple/android/music/V;->N(F)Lcom/apple/android/music/V;

    .line 31
    .line 32
    .line 33
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public addHeader(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p2, LX8/o0;->c:Ljava/lang/String;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    if-eqz p1, :cond_1

    .line 8
    .line 9
    new-instance p2, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 10
    .line 11
    invoke-direct {p2, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/apple/android/music/f0;

    .line 15
    .line 16
    invoke-direct {p1}, Lcom/apple/android/music/f0;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v0, "header"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 25
    .line 26
    .line 27
    iput-object p2, p1, Lcom/apple/android/music/f0;->l:Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 28
    .line 29
    invoke-interface {p0, p1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;
    .locals 11

    .line 1
    const-string v0, "element"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewCtrl"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const-string v2, "primary-content"

    .line 19
    .line 20
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    move-object v6, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v6, v1

    .line 43
    :goto_0
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->shouldShowSeeAll(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)Z

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    sget-object v0, Lka/d;->a:Lai/t;

    .line 48
    .line 49
    iget-object v3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 50
    .line 51
    iget-object v4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->defaultBindingComponent:Lq8/W2;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    const/4 v10, 0x1

    .line 62
    move-object v2, p0

    .line 63
    move-object v5, p1

    .line 64
    move-object v7, p2

    .line 65
    invoke-static/range {v2 .. v10}, Lka/d$a;->a(Lcom/airbnb/epoxy/r;Landroid/content/Context;Lq8/W2;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/Boolean;Z)V

    .line 66
    .line 67
    .line 68
    return-object v1
.end method

.method public buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move/from16 v0, p4

    .line 6
    .line 7
    move-object/from16 v5, p5

    .line 8
    .line 9
    const-string v1, "element"

    .line 10
    .line 11
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "viewCtrl"

    .line 15
    .line 16
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget v1, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->EXPANDED_SWOOSH_ROWS_TWO:I

    .line 20
    .line 21
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->EXPANDED_SWOOSH_COLUMNS_TWO:I

    .line 22
    .line 23
    mul-int/2addr v1, v3

    .line 24
    invoke-virtual {v4, v2, v5, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;I)LN8/c$b;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_6

    .line 33
    .line 34
    const-string v6, "contents"

    .line 35
    .line 36
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 41
    .line 42
    if-eqz v3, :cond_6

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    if-eqz v7, :cond_6

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-eqz v3, :cond_0

    .line 55
    .line 56
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 61
    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    :cond_0
    new-instance v8, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$g;

    .line 68
    .line 69
    invoke-direct {v8, v4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$g;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    new-instance v9, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v10, "element:"

    .line 79
    .line 80
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v3, ":carousel"

    .line 87
    .line 88
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v8, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->EXPANDED_SWOOSH_ROWS_TWO:I

    .line 99
    .line 100
    invoke-virtual {v8, v3}, Lc8/a;->D(I)Lc8/a;

    .line 101
    .line 102
    .line 103
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->EXPANDED_SWOOSH_COLUMNS_TWO:I

    .line 104
    .line 105
    int-to-float v3, v3

    .line 106
    invoke-virtual {v8, v3}, Lc8/a;->G(F)Lc8/a;

    .line 107
    .line 108
    .line 109
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->peek:I

    .line 110
    .line 111
    invoke-virtual {v8, v3}, Lc8/a;->L(I)Lc8/a;

    .line 112
    .line 113
    .line 114
    new-instance v11, Lcom/airbnb/epoxy/Carousel$b;

    .line 115
    .line 116
    iget v12, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->endSpacing:I

    .line 117
    .line 118
    iget-object v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    .line 119
    .line 120
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    const v9, 0x7f070130

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 128
    .line 129
    .line 130
    move-result v15

    .line 131
    iget v3, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->itemSpacing:I

    .line 132
    .line 133
    const/4 v13, 0x0

    .line 134
    move v14, v12

    .line 135
    move/from16 v16, v3

    .line 136
    .line 137
    invoke-direct/range {v11 .. v16}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v8, v11}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v8, v3}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 148
    .line 149
    .line 150
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;

    .line 151
    .line 152
    invoke-direct {v3, v4, v2, v0, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v8, v3}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 156
    .line 157
    .line 158
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;

    .line 159
    .line 160
    invoke-direct {v3, v4, v2, v0, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v8, v3}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    new-instance v9, Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 175
    .line 176
    .line 177
    array-length v11, v7

    .line 178
    const/4 v13, 0x0

    .line 179
    :goto_0
    if-ge v13, v11, :cond_5

    .line 180
    .line 181
    aget-object v1, v7, v13

    .line 182
    .line 183
    iget-object v0, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->socialBadging:LXa/b;

    .line 184
    .line 185
    move-object/from16 v14, p3

    .line 186
    .line 187
    if-eqz v0, :cond_1

    .line 188
    .line 189
    invoke-virtual {v0, v1, v14}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    goto :goto_1

    .line 194
    :cond_1
    const/4 v0, 0x0

    .line 195
    :goto_1
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 196
    .line 197
    .line 198
    move-result-object v15

    .line 199
    if-eqz v15, :cond_2

    .line 200
    .line 201
    invoke-interface {v15, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v15

    .line 205
    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 206
    .line 207
    if-eqz v15, :cond_2

    .line 208
    .line 209
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 210
    .line 211
    .line 212
    move-result-object v15

    .line 213
    if-eqz v15, :cond_2

    .line 214
    .line 215
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 216
    .line 217
    .line 218
    move-result-object v15

    .line 219
    if-eqz v15, :cond_2

    .line 220
    .line 221
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v15

    .line 225
    goto :goto_2

    .line 226
    :cond_2
    const/4 v15, 0x0

    .line 227
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 228
    .line 229
    .line 230
    move-result-object v16

    .line 231
    if-eqz v16, :cond_3

    .line 232
    .line 233
    new-instance v3, Lcom/apple/android/music/v1;

    .line 234
    .line 235
    invoke-direct {v3}, Lcom/apple/android/music/v1;-><init>()V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v12

    .line 242
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    new-instance v5, Ljava/lang/StringBuilder;

    .line 247
    .line 248
    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v12, ":relationship:"

    .line 255
    .line 256
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-virtual {v3, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 274
    .line 275
    .line 276
    iput-object v2, v3, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 277
    .line 278
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 287
    .line 288
    .line 289
    iput-object v2, v3, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 290
    .line 291
    sget-object v2, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 292
    .line 293
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 294
    .line 295
    .line 296
    iput-object v2, v3, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 297
    .line 298
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 303
    .line 304
    .line 305
    iput-object v2, v3, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 306
    .line 307
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 312
    .line 313
    .line 314
    iput v2, v3, Lcom/apple/android/music/v1;->W:F

    .line 315
    .line 316
    iget-object v2, v4, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->defaultBindingComponent:Lq8/W2;

    .line 317
    .line 318
    const/4 v5, 0x0

    .line 319
    const/4 v12, 0x0

    .line 320
    invoke-virtual {v1, v5, v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    invoke-virtual {v2, v5}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 333
    .line 334
    .line 335
    iput-object v2, v3, Lcom/apple/android/music/v1;->L:Ljava/lang/Integer;

    .line 336
    .line 337
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 342
    .line 343
    .line 344
    iput-object v2, v3, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 345
    .line 346
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 351
    .line 352
    .line 353
    iput-boolean v2, v3, Lcom/apple/android/music/v1;->Z:Z

    .line 354
    .line 355
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 360
    .line 361
    .line 362
    iput-boolean v2, v3, Lcom/apple/android/music/v1;->Y:Z

    .line 363
    .line 364
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 369
    .line 370
    .line 371
    iput-object v2, v3, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 372
    .line 373
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 374
    .line 375
    .line 376
    iput-object v0, v3, Lcom/apple/android/music/v1;->X:Ljava/util/List;

    .line 377
    .line 378
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;

    .line 379
    .line 380
    move-object v2, v15

    .line 381
    move-object v15, v3

    .line 382
    move-object v3, v2

    .line 383
    move-object/from16 v2, p2

    .line 384
    .line 385
    move-object/from16 v5, p5

    .line 386
    .line 387
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/String;Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 391
    .line 392
    .line 393
    iput-object v0, v15, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 394
    .line 395
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$e;

    .line 396
    .line 397
    invoke-direct {v0, v4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$e;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 401
    .line 402
    .line 403
    iput-object v0, v15, Lcom/apple/android/music/v1;->l:Lcom/airbnb/epoxy/g0;

    .line 404
    .line 405
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$f;

    .line 406
    .line 407
    invoke-direct {v0, v4, v2, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$f;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 411
    .line 412
    .line 413
    iput-object v0, v15, Lcom/apple/android/music/v1;->x:Lcom/airbnb/epoxy/i0;

    .line 414
    .line 415
    move-object v3, v15

    .line 416
    goto :goto_3

    .line 417
    :cond_3
    const/4 v5, 0x0

    .line 418
    const/4 v12, 0x0

    .line 419
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-object v3, v5

    .line 423
    :goto_3
    if-eqz v3, :cond_4

    .line 424
    .line 425
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    :cond_4
    add-int/lit8 v13, v13, 0x1

    .line 429
    .line 430
    move-object/from16 v5, p5

    .line 431
    .line 432
    goto/16 :goto_0

    .line 433
    .line 434
    :cond_5
    invoke-virtual {v8, v9}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 435
    .line 436
    .line 437
    invoke-interface {v4, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 438
    .line 439
    .line 440
    :cond_6
    return-void
.end method

.method public buildModels(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            ">;",
            "LX8/o0;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;)V"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->addHeader(Lcom/apple/android/music/mediaapi/models/internals/Attributes;LX8/o0;)V

    .line 3
    const-string p3, "header-divider"

    invoke-virtual {p0, p3}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->addDivider(Ljava/lang/String;)V

    if-eqz p2, :cond_18

    .line 4
    check-cast p2, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 p3, 0x0

    move v4, p3

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_18

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    add-int/lit8 v6, v4, 0x1

    const/4 v0, 0x0

    if-ltz v4, :cond_17

    move-object v2, p3

    check-cast v2, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 6
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_0

    invoke-static {p3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p3

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 7
    :cond_0
    iget-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {p0, p3, v2}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;

    move-result-object v5

    .line 8
    const-string p3, "contents"

    if-nez v0, :cond_2

    :cond_1
    move-object v1, p1

    move-object v3, p4

    goto/16 :goto_1

    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/16 v3, 0x146

    if-ne v1, v3, :cond_1

    .line 9
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 10
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    move-result-object v0

    .line 11
    const-string v1, "compact"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 12
    invoke-direct {p0, v2, p4, v4, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    move-object v1, p1

    move-object v3, p4

    goto/16 :goto_7

    .line 13
    :cond_4
    const-string v1, "expanded"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 14
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p3, :cond_5

    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p3

    if-eqz p3, :cond_5

    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    move-result-object p3

    if-eqz p3, :cond_5

    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    :cond_5
    move-object v0, p0

    move-object v1, p1

    move-object v3, p4

    .line 15
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    move-object p0, v0

    goto/16 :goto_7

    :cond_6
    move-object v1, p1

    move-object v3, p4

    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    goto/16 :goto_7

    :goto_1
    if-nez v0, :cond_7

    goto :goto_2

    .line 17
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 p4, 0x183

    if-ne p1, p4, :cond_9

    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 19
    :cond_8
    invoke-direct {p0, v2, v3, v4, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildWhitetailSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    goto/16 :goto_7

    :cond_9
    :goto_2
    if-nez v0, :cond_a

    goto :goto_3

    .line 20
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 p4, 0x181

    if-ne p1, p4, :cond_c

    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p1, :cond_b

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 22
    :cond_b
    invoke-direct {p0, v2, v3, v4, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildStandardBrickRow(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    goto/16 :goto_7

    :cond_c
    :goto_3
    if-nez v0, :cond_d

    goto :goto_4

    .line 23
    :cond_d
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 p4, 0x187

    if-ne p1, p4, :cond_e

    .line 24
    invoke-direct {p0, v2, v4, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildLinksList(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V

    goto/16 :goto_7

    :cond_e
    :goto_4
    if-nez v0, :cond_f

    goto :goto_5

    .line 25
    :cond_f
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 p4, 0x147

    if-ne p1, p4, :cond_11

    .line 26
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_10

    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p1, :cond_10

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p1

    if-eqz p1, :cond_10

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    move-result-object p1

    if-eqz p1, :cond_10

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 27
    :cond_10
    invoke-direct {p0, v2, v4, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildTrackSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V

    goto :goto_7

    :cond_11
    :goto_5
    if-nez v0, :cond_12

    goto :goto_6

    .line 28
    :cond_12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 p4, 0x159

    if-eq p1, p4, :cond_14

    :goto_6
    if-nez v0, :cond_13

    goto :goto_7

    .line 29
    :cond_13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 p4, 0x13c

    if-ne p1, p4, :cond_16

    .line 30
    :cond_14
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_15

    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p1, :cond_15

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p1

    if-eqz p1, :cond_15

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    move-result-object p1

    if-eqz p1, :cond_15

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 31
    :cond_15
    invoke-direct {p0, v2, v4, v5}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildHeroView(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V

    :cond_16
    :goto_7
    move-object p1, v1

    move-object p4, v3

    move v4, v6

    goto/16 :goto_0

    .line 32
    :cond_17
    invoke-static {}, Lbi/o;->z()V

    throw v0

    :cond_18
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    check-cast p2, Ljava/util/List;

    check-cast p3, LX8/o0;

    check-cast p4, Ljava/util/Map;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/List;LX8/o0;Ljava/util/Map;)V

    return-void
.end method

.method public final getDefaultBindingComponent()Lq8/W2;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->defaultBindingComponent:Lq8/W2;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSTANDARD_SWOOSH_ITEMS_ON_SCREEN()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 2
    .line 3
    return p0
.end method

.method public getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;
    .locals 1

    .line 1
    const-string p0, "ctx"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    return-object p0
.end method

.method public onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->impressionLogger:LN8/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    :goto_1
    if-eqz p0, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->impressionLogger:LN8/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$I;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setImpressionLogger(LN8/d;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method
