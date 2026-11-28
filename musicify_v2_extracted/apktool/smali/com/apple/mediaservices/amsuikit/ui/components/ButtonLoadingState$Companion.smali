.class public final Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0005\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;",
        "",
        "<init>",
        "()V",
        "fromBool",
        "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
        "isLoading",
        "",
        "buttonLoadingState",
        "AMSUIKit_release"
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;-><init>()V

    return-void
.end method

.method public static synthetic fromBool$default(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->Loading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;->fromBool(ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final fromBool(ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;)Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;
    .locals 0

    .line 1
    const-string p0, "buttonLoadingState"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    return-object p2

    .line 9
    :cond_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->NotLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 10
    .line 11
    return-object p0
.end method
