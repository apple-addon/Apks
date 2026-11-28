.class public final enum Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Status"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;",
        "",
        "intValue",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getIntValue$AMSKit_fullRelease",
        "()I",
        "None",
        "AcceptedCurrent",
        "AcceptedPrevious",
        "Rejected",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

.field public static final enum AcceptedCurrent:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

.field public static final enum AcceptedPrevious:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

.field public static final enum None:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

.field public static final enum Rejected:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;


# instance fields
.field private final intValue:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->None:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->AcceptedCurrent:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->AcceptedPrevious:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->Rejected:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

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
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->none:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 4
    .line 5
    iget v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 6
    .line 7
    const-string v2, "None"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;-><init>(Ljava/lang/String;II)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->None:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 16
    .line 17
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->acceptedCurrent:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 18
    .line 19
    iget v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 20
    .line 21
    const-string v2, "AcceptedCurrent"

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;-><init>(Ljava/lang/String;II)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->AcceptedCurrent:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 28
    .line 29
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 30
    .line 31
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->acceptedPrevious:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 32
    .line 33
    iget v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 34
    .line 35
    const-string v2, "AcceptedPrevious"

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;-><init>(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->AcceptedPrevious:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 42
    .line 43
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 44
    .line 45
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->rejected:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 46
    .line 47
    iget v1, v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 48
    .line 49
    const-string v2, "Rejected"

    .line 50
    .line 51
    const/4 v3, 0x3

    .line 52
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;-><init>(Ljava/lang/String;II)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->Rejected:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 56
    .line 57
    invoke-static {}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->$values()[Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->$VALUES:[Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->$ENTRIES:Lhi/a;

    .line 68
    .line 69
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
    iput p3, p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->intValue:I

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
            "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->$VALUES:[Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getIntValue$AMSKit_fullRelease()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->intValue:I

    .line 2
    .line 3
    return p0
.end method
