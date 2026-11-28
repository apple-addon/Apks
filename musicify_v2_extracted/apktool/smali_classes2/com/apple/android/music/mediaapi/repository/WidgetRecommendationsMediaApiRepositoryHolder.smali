.class public final Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;",
        "instance$delegate",
        "Lai/k;",
        "getInstance",
        "()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;",
        "instance",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;

.field private static final instance$delegate:Lai/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;

    .line 7
    .line 8
    new-instance v0, LSa/n;

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-direct {v0, v1}, LSa/n;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->instance$delegate:Lai/k;

    .line 19
    .line 20
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->instance_delegate$lambda$0()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final instance_delegate$lambda$0()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;

    .line 2
    .line 3
    invoke-static {}, LE/a;->i()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;-><init>(Lw9/a;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public final getInstance()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->instance$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;

    .line 8
    .line 9
    return-object p0
.end method
