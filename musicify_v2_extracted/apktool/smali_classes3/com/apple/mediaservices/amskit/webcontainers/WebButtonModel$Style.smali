.class public final enum Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Style"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\u000f\u0008\u0086\u0081\u0002\u0018\u0000 \u00112\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;IB)V",
        "getValue",
        "()B",
        "Default",
        "Destructive",
        "Cancel",
        "Dismiss",
        "DismissCompact",
        "Payment",
        "Help",
        "Primary",
        "Secondary",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum Cancel:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final Companion:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;

.field public static final enum Default:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum Destructive:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum Dismiss:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum DismissCompact:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum Help:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum Payment:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum Primary:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public static final enum Secondary:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;


# instance fields
.field private final value:B


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;
    .locals 9

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Default:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Destructive:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Cancel:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Dismiss:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->DismissCompact:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Payment:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Help:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Primary:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Secondary:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 2
    .line 3
    const-string v1, "Default"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Default:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 12
    .line 13
    const-string v1, "Destructive"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Destructive:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 22
    .line 23
    const-string v1, "Cancel"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Cancel:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 32
    .line 33
    const-string v1, "Dismiss"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Dismiss:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 42
    .line 43
    const-string v1, "DismissCompact"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->DismissCompact:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 52
    .line 53
    const-string v1, "Payment"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Payment:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 62
    .line 63
    const-string v1, "Help"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Help:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 72
    .line 73
    const-string v1, "Primary"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Primary:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 80
    .line 81
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 82
    .line 83
    const-string v1, "Secondary"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;-><init>(Ljava/lang/String;IB)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Secondary:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 91
    .line 92
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->$values()[Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->$ENTRIES:Lhi/a;

    .line 103
    .line 104
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 108
    .line 109
    .line 110
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;

    .line 111
    .line 112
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
    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->value:B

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
            "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->value:B

    .line 2
    .line 3
    return p0
.end method
