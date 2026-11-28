.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
    with = Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponseSerializer;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\u0008\u0006\u0010\u0003\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;",
        "",
        "<init>",
        "()V",
        "suggestedEntities",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getSuggestedEntities$annotations",
        "getSuggestedEntities",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Companion",
        "SV_MediaApi_release"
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse$Companion;


# instance fields
.field private final suggestedEntities:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic getSuggestedEntities$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final getSuggestedEntities()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;->suggestedEntities:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-object p0
.end method
