.class public final enum Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u0007\u0008\u0086\u0081\u0002\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;",
        "",
        "native",
        "",
        "<init>",
        "(Ljava/lang/String;IB)V",
        "getNative$AMSKit_fullRelease",
        "()B",
        "Video",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

.field public static final Companion:Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType$Companion;

.field public static final enum Video:Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;


# instance fields
.field private final native:B


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->Video:Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 2
    .line 3
    filled-new-array {v0}, [Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 2
    .line 3
    const-string v1, "Video"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->Video:Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->$values()[Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->$VALUES:[Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->$ENTRIES:Lhi/a;

    .line 22
    .line 23
    new-instance v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType$Companion;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->Companion:Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType$Companion;

    .line 30
    .line 31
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
    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->native:B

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
            "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->$VALUES:[Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNative$AMSKit_fullRelease()B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->native:B

    .line 2
    .line 3
    return p0
.end method
