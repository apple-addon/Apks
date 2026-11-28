.class public final Lcom/apple/mediaservices/amskit/AndroidOptions$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/AndroidOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AndroidOptions$Companion;",
        "",
        "<init>",
        "()V",
        "default",
        "Lcom/apple/mediaservices/amskit/AndroidOptions;",
        "getDefault$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/AndroidOptions;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/AndroidOptions$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getDefault$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AndroidOptions;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/AndroidOptions;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/BillingMode;->None:Lcom/apple/mediaservices/amskit/BillingMode;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/AndroidOptions;-><init>(Lcom/apple/mediaservices/amskit/BillingMode;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
