.class public final enum Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/ILabel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "TextAlignment"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u0000 \r2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue$AMSKit_fullRelease",
        "()I",
        "Natural",
        "Left",
        "Center",
        "Right",
        "Justified",
        "Companion",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

.field public static final enum Center:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

.field public static final Companion:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment$Companion;

.field public static final enum Justified:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

.field public static final enum Left:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

.field public static final enum Natural:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

.field public static final enum Right:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Natural:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Left:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Center:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Right:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Justified:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 2
    .line 3
    const-string v1, "Natural"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Natural:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 12
    .line 13
    const-string v1, "Left"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Left:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 22
    .line 23
    const-string v1, "Center"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Center:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 32
    .line 33
    const-string v1, "Right"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Right:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 42
    .line 43
    const-string v1, "Justified"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Justified:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->$values()[Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->$ENTRIES:Lhi/a;

    .line 62
    .line 63
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment$Companion;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment$Companion;

    .line 70
    .line 71
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->value:I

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
            "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue$AMSKit_fullRelease()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->value:I

    .line 2
    .line 3
    return p0
.end method
