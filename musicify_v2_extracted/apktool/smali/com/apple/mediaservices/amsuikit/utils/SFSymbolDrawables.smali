.class public final Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u000cH\u0001\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0016\u0010\u0008\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\u0007\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;",
        "",
        "<init>",
        "()V",
        "xmark",
        "",
        "getXmark",
        "()I",
        "chevronBackward",
        "getChevronBackward",
        "fromString",
        "name",
        "",
        "fromString$AMSUIKit_release",
        "(Ljava/lang/String;)Ljava/lang/Integer;",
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


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;

.field private static final chevronBackward:I

.field private static final xmark:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;

    .line 7
    .line 8
    sget v0, Lcom/apple/applemediaservices/amsuikit/R$drawable;->sf_xmark_monochrome_medium_medium:I

    .line 9
    .line 10
    sput v0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->xmark:I

    .line 11
    .line 12
    sget v0, Lcom/apple/applemediaservices/amsuikit/R$drawable;->sf_chevron_backward_monochrome_medium_medium:I

    .line 13
    .line 14
    sput v0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->chevronBackward:I

    .line 15
    .line 16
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


# virtual methods
.method public final fromString$AMSUIKit_release(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "chevron.backward"

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    sget p0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->chevronBackward:I

    .line 15
    .line 16
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    const-string p0, "xmark"

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    sget p0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->xmark:I

    .line 30
    .line 31
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public final getChevronBackward()I
    .locals 0

    .line 1
    sget p0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->chevronBackward:I

    .line 2
    .line 3
    return p0
.end method

.method public final getXmark()I
    .locals 0

    .line 1
    sget p0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->xmark:I

    .line 2
    .line 3
    return p0
.end method
