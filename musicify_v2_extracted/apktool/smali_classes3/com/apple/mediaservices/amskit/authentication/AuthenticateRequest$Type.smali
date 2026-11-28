.class public final enum Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Type"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0086\u0081\u0002\u0018\u0000 \r2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u000b\u001a\u00020\u000cH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;IB)V",
        "getValue$AMSKit_fullRelease",
        "()B",
        "Silent",
        "SilentPreferred",
        "Interactive",
        "toString",
        "",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

.field public static final Companion:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type$Companion;

.field public static final enum Interactive:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

.field public static final enum Silent:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

.field public static final enum SilentPreferred:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;


# instance fields
.field private final value:B


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Silent:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->SilentPreferred:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Interactive:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 2
    .line 3
    const-string v1, "Silent"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Silent:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 12
    .line 13
    const-string v1, "SilentPreferred"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;-><init>(Ljava/lang/String;IB)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->SilentPreferred:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 22
    .line 23
    const-string v1, "Interactive"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;-><init>(Ljava/lang/String;IB)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Interactive:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->$values()[Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->$VALUES:[Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->$ENTRIES:Lhi/a;

    .line 42
    .line 43
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type$Companion;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type$Companion;

    .line 50
    .line 51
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
    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->value:B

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
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->$VALUES:[Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue$AMSKit_fullRelease()B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->value:B

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->value:B

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ToStringAdaptor;->toStringAuthenticateRequestType(B)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
