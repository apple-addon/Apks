.class final enum Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0082\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;",
        "",
        "code",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getCode",
        "()I",
        "NotEligible",
        "Success",
        "CancelledSubscription",
        "AlreadyActivated",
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
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

.field public static final enum AlreadyActivated:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

.field public static final enum CancelledSubscription:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

.field public static final enum NotEligible:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

.field public static final enum Success:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->NotEligible:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->Success:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->CancelledSubscription:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->AlreadyActivated:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 2
    .line 3
    const-string v1, "NotEligible"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->NotEligible:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 12
    .line 13
    const-string v1, "Success"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->Success:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    const-string v2, "CancelledSubscription"

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->CancelledSubscription:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 31
    .line 32
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 33
    .line 34
    const/4 v1, 0x5

    .line 35
    const-string v2, "AlreadyActivated"

    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;-><init>(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->AlreadyActivated:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->$values()[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->$VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->$ENTRIES:Lhi/a;

    .line 54
    .line 55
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
    iput p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->code:I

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
            "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->$VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->code:I

    .line 2
    .line 3
    return p0
.end method
