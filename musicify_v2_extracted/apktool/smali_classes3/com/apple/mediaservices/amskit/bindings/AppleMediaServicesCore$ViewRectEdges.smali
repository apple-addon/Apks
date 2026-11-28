.class public final enum Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ViewRectEdges"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

.field public static final enum all:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

.field public static final enum bottom:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

.field public static final enum left:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

.field public static final enum none:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

.field public static final enum right:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

.field public static final enum top:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;


# instance fields
.field public final value:B


# direct methods
.method private static synthetic $values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->none:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->top:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->left:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->bottom:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->right:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->all:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 2
    .line 3
    const-string v1, "none"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->none:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 12
    .line 13
    const-string v1, "top"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->top:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 20
    .line 21
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 22
    .line 23
    const-string v2, "left"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v1, v2, v3, v3}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 27
    .line 28
    .line 29
    sput-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->left:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 30
    .line 31
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 32
    .line 33
    const-string v3, "bottom"

    .line 34
    .line 35
    const/4 v4, 0x3

    .line 36
    const/4 v5, 0x4

    .line 37
    invoke-direct {v2, v3, v4, v5}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 38
    .line 39
    .line 40
    sput-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->bottom:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 41
    .line 42
    new-instance v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 43
    .line 44
    const-string v4, "right"

    .line 45
    .line 46
    const/16 v6, 0x8

    .line 47
    .line 48
    invoke-direct {v3, v4, v5, v6}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 49
    .line 50
    .line 51
    sput-object v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->right:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 52
    .line 53
    new-instance v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 54
    .line 55
    iget-byte v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 56
    .line 57
    iget-byte v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 58
    .line 59
    or-int/2addr v0, v1

    .line 60
    iget-byte v1, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 61
    .line 62
    or-int/2addr v0, v1

    .line 63
    iget-byte v1, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 64
    .line 65
    or-int/2addr v0, v1

    .line 66
    int-to-byte v0, v0

    .line 67
    const-string v1, "all"

    .line 68
    .line 69
    const/4 v2, 0x5

    .line 70
    invoke-direct {v4, v1, v2, v0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 71
    .line 72
    .line 73
    sput-object v4, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->all:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 74
    .line 75
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->$values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 80
    .line 81
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IB)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(B)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iget-byte p1, p3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    iput-byte p1, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->$VALUES:[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-byte v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 12
    .line 13
    iget-byte v5, p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 14
    .line 15
    if-ne v4, v5, :cond_0

    .line 16
    .line 17
    return-object v3

    .line 18
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->intern()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
