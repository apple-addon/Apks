.class public abstract Lcom/apple/android/music/mediaapi/models/anthem/Operation;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
    with = Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/anthem/Operation$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R$\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\u0008\u0006\u0010\u0003\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR$\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\u0008\u000c\u0010\u0003\u001a\u0004\u0008\r\u0010\u0008\"\u0004\u0008\u000e\u0010\nR\u0012\u0010\u000f\u001a\u00020\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0008\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
        "",
        "<init>",
        "()V",
        "indexSource",
        "",
        "getIndexSource$annotations",
        "getIndexSource",
        "()I",
        "setIndexSource",
        "(I)V",
        "indexDestination",
        "getIndexDestination$annotations",
        "getIndexDestination",
        "setIndexDestination",
        "action",
        "getAction",
        "Companion",
        "Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;",
        "Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;",
        "Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;",
        "Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;",
        "Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/anthem/Operation$Companion;


# instance fields
.field private indexDestination:I

.field private indexSource:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/Operation$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/Operation$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/Operation$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->indexSource:I

    .line 4
    iput v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->indexDestination:I

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Operation;-><init>()V

    return-void
.end method

.method public static synthetic getIndexDestination$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getIndexSource$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public abstract getAction()I
.end method

.method public final getIndexDestination()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->indexDestination:I

    .line 2
    .line 3
    return p0
.end method

.method public final getIndexSource()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->indexSource:I

    .line 2
    .line 3
    return p0
.end method

.method public final setIndexDestination(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->indexDestination:I

    .line 2
    .line 3
    return-void
.end method

.method public final setIndexSource(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->indexSource:I

    .line 2
    .line 3
    return-void
.end method
