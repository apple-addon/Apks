.class public final enum Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Environment"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;,
        Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0081\u0002\u0018\u0000 \u000e2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u000b\u001a\u00020\u000cH\u0000\u00a2\u0006\u0002\u0008\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;IB)V",
        "getValue",
        "()B",
        "Production",
        "QA1",
        "QA2",
        "toNative",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;",
        "toNative$AMSKit_fullRelease",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

.field public static final Companion:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;

.field public static final enum Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

.field public static final enum QA1:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

.field public static final enum QA2:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;


# instance fields
.field private final value:B


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->QA1:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->QA2:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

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
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    const-string v1, "Production"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 12
    .line 13
    const-string v1, "QA1"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;-><init>(Ljava/lang/String;IB)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->QA1:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 22
    .line 23
    const-string v1, "QA2"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;-><init>(Ljava/lang/String;IB)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->QA2:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->$values()[Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->$VALUES:[Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->$ENTRIES:Lhi/a;

    .line 42
    .line 43
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Companion:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$Companion;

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
    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->value:B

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
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->$VALUES:[Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->value:B

    .line 2
    .line 3
    return p0
.end method

.method public final toNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    .line 18
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;->QA2:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p0, Lai/n;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;->QA1:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;->Production:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;

    .line 31
    .line 32
    return-object p0
.end method
