.class public final enum Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u0007\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;IB)V",
        "getValue$AMSKit_fullRelease",
        "()B",
        "None",
        "EncodeTimeAsEpochSeconds",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

.field public static final enum EncodeTimeAsEpochSeconds:Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

.field public static final enum None:Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;


# instance fields
.field private final value:B


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->None:Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->EncodeTimeAsEpochSeconds:Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;->None:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;

    .line 4
    .line 5
    iget-byte v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;->value:B

    .line 6
    .line 7
    const-string v2, "None"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;-><init>(Ljava/lang/String;IB)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->None:Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 16
    .line 17
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;->EncodeTimeAsEpochSeconds:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;

    .line 18
    .line 19
    iget-byte v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;->value:B

    .line 20
    .line 21
    const-string v2, "EncodeTimeAsEpochSeconds"

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;-><init>(Ljava/lang/String;IB)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->EncodeTimeAsEpochSeconds:Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 28
    .line 29
    invoke-static {}, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->$values()[Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->$VALUES:[Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->$ENTRIES:Lhi/a;

    .line 40
    .line 41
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
    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->value:B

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
            "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->$VALUES:[Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue$AMSKit_fullRelease()B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->value:B

    .line 2
    .line 3
    return p0
.end method
