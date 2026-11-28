.class public final enum Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;IB)V",
        "getValue$AMSKit_fullRelease",
        "()B",
        "Top",
        "Left",
        "Bottom",
        "Right",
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


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

.field public static final enum Bottom:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

.field public static final enum Left:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

.field public static final enum Right:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

.field public static final enum Top:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;


# instance fields
.field private final value:B


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Top:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Left:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Bottom:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Right:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->top:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 4
    .line 5
    iget-byte v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 6
    .line 7
    const-string v2, "Top"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Top:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 16
    .line 17
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->left:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 18
    .line 19
    iget-byte v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 20
    .line 21
    const-string v2, "Left"

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Left:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 28
    .line 29
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 30
    .line 31
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->bottom:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 32
    .line 33
    iget-byte v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 34
    .line 35
    const-string v2, "Bottom"

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Bottom:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 42
    .line 43
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 44
    .line 45
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->right:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 46
    .line 47
    iget-byte v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 48
    .line 49
    const-string v2, "Right"

    .line 50
    .line 51
    const/4 v3, 0x3

    .line 52
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;-><init>(Ljava/lang/String;IB)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Right:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 56
    .line 57
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->$values()[Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->$ENTRIES:Lhi/a;

    .line 68
    .line 69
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

    .line 2
    .line 3
    .line 4
    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->value:B

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue$AMSKit_fullRelease()B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->value:B

    .line 2
    .line 3
    return p0
.end method
