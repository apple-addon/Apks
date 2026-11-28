.class public final enum Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/AMSErrorCode;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/AMSErrorCode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ChannelLink"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;",
        ">;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "ChannelLinkFailed",
        "ChannelLinkParamsMissing",
        "ProductCodeMissing",
        "InlineAuthenticationFailed",
        "AccountMissing",
        "ChannelLinkInvalidBody",
        "ChannelLinkServerError",
        "category",
        "Lcom/apple/mediaservices/amskit/AMSException$Category;",
        "getCategory",
        "()Lcom/apple/mediaservices/amskit/AMSException$Category;",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

.field public static final enum AccountMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

.field public static final enum ChannelLinkFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

.field public static final enum ChannelLinkInvalidBody:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

.field public static final enum ChannelLinkParamsMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

.field public static final enum ChannelLinkServerError:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

.field public static final enum InlineAuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

.field public static final enum ProductCodeMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkParamsMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ProductCodeMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->InlineAuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->AccountMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkInvalidBody:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkServerError:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 2
    .line 3
    const/16 v1, 0x578

    .line 4
    .line 5
    const-string v2, "ChannelLinkFailed"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 14
    .line 15
    const/16 v1, 0x579

    .line 16
    .line 17
    const-string v2, "ChannelLinkParamsMissing"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkParamsMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 26
    .line 27
    const/16 v1, 0x57a

    .line 28
    .line 29
    const-string v2, "ProductCodeMissing"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ProductCodeMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 38
    .line 39
    const/16 v1, 0x57b

    .line 40
    .line 41
    const-string v2, "InlineAuthenticationFailed"

    .line 42
    .line 43
    const/4 v3, 0x3

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->InlineAuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 50
    .line 51
    const/16 v1, 0x57c

    .line 52
    .line 53
    const-string v2, "AccountMissing"

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->AccountMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 62
    .line 63
    const/16 v1, 0x57d

    .line 64
    .line 65
    const-string v2, "ChannelLinkInvalidBody"

    .line 66
    .line 67
    const/4 v3, 0x5

    .line 68
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkInvalidBody:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 74
    .line 75
    const/16 v1, 0x57e

    .line 76
    .line 77
    const-string v2, "ChannelLinkServerError"

    .line 78
    .line 79
    const/4 v3, 0x6

    .line 80
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkServerError:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 84
    .line 85
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->$values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->$ENTRIES:Lhi/a;

    .line 96
    .line 97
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
    iput p3, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->value:I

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
            "Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCategory()Lcom/apple/mediaservices/amskit/AMSException$Category;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSException$Category;->ChannelLink:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 2
    .line 3
    return-object p0
.end method

.method public getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->value:I

    .line 2
    .line 3
    return p0
.end method
