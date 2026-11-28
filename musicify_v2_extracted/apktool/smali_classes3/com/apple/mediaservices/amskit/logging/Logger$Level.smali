.class public final enum Lcom/apple/mediaservices/amskit/logging/Logger$Level;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/logging/Logger;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Level"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/logging/Logger$Level;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/logging/Logger$Level;",
        "",
        "value",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;",
        "<init>",
        "(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V",
        "getValue",
        "()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;",
        "Verbose",
        "Debug",
        "Info",
        "Warn",
        "Error",
        "Fatal",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/logging/Logger$Level;

.field public static final enum Debug:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

.field public static final enum Error:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

.field public static final enum Fatal:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

.field public static final enum Info:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

.field public static final enum Verbose:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

.field public static final enum Warn:Lcom/apple/mediaservices/amskit/logging/Logger$Level;


# instance fields
.field private final value:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/logging/Logger$Level;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Verbose:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Debug:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Info:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Warn:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Error:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Fatal:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->verbose:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 4
    .line 5
    const-string v2, "Verbose"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;-><init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Verbose:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 14
    .line 15
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->debug:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 16
    .line 17
    const-string v2, "Debug"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;-><init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Debug:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 26
    .line 27
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->info:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 28
    .line 29
    const-string v2, "Info"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;-><init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Info:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 38
    .line 39
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->warn:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 40
    .line 41
    const-string v2, "Warn"

    .line 42
    .line 43
    const/4 v3, 0x3

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;-><init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Warn:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 50
    .line 51
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->error:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 52
    .line 53
    const-string v2, "Error"

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;-><init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Error:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 62
    .line 63
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;->fatal:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 64
    .line 65
    const-string v2, "Fatal"

    .line 66
    .line 67
    const/4 v3, 0x5

    .line 68
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;-><init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->Fatal:Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 72
    .line 73
    invoke-static {}, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->$values()[Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->$VALUES:[Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->$ENTRIES:Lhi/a;

    .line 84
    .line 85
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->value:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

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
            "Lcom/apple/mediaservices/amskit/logging/Logger$Level;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/logging/Logger$Level;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/logging/Logger$Level;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->$VALUES:[Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/logging/Logger$Level;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/logging/Logger$Level;->value:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;

    .line 2
    .line 3
    return-object p0
.end method
