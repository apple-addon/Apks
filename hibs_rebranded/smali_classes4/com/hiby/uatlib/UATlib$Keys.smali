.class public final enum Lcom/hiby/uatlib/UATlib$Keys;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Keys"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hiby/uatlib/UATlib$Keys;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum ButtonCode:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum DataSize:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum FileContent:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum Invalid:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum ProgressValue:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum StreamState:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum TestResult:Lcom/hiby/uatlib/UATlib$Keys;

.field public static final enum VolumeValue:Lcom/hiby/uatlib/UATlib$Keys;


# instance fields
.field public final id:I

.field public final name:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/hiby/uatlib/UATlib$Keys;
    .locals 3

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [Lcom/hiby/uatlib/UATlib$Keys;

    .line 4
    .line 5
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->DataSize:Lcom/hiby/uatlib/UATlib$Keys;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->VolumeValue:Lcom/hiby/uatlib/UATlib$Keys;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->ProgressValue:Lcom/hiby/uatlib/UATlib$Keys;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->ButtonCode:Lcom/hiby/uatlib/UATlib$Keys;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->TestResult:Lcom/hiby/uatlib/UATlib$Keys;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->FileContent:Lcom/hiby/uatlib/UATlib$Keys;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->Invalid:Lcom/hiby/uatlib/UATlib$Keys;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 2
    .line 3
    const-string v1, "BTDevice"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 11
    .line 12
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 13
    .line 14
    const-string v1, "StreamState"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v4, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 21
    .line 22
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 23
    .line 24
    const-string v1, "DataSize"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v4, v3, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->DataSize:Lcom/hiby/uatlib/UATlib$Keys;

    .line 31
    .line 32
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 33
    .line 34
    const-string v1, "VolumeValue"

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v4, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->VolumeValue:Lcom/hiby/uatlib/UATlib$Keys;

    .line 41
    .line 42
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 43
    .line 44
    const-string v1, "ProgressValue"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v4, v3, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->ProgressValue:Lcom/hiby/uatlib/UATlib$Keys;

    .line 51
    .line 52
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 53
    .line 54
    const-string v1, "ButtonCode"

    .line 55
    .line 56
    const/4 v4, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v4, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->ButtonCode:Lcom/hiby/uatlib/UATlib$Keys;

    .line 61
    .line 62
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 63
    .line 64
    const-string v1, "TestResult"

    .line 65
    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v4, v3, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->TestResult:Lcom/hiby/uatlib/UATlib$Keys;

    .line 71
    .line 72
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 73
    .line 74
    const-string v1, "FileContent"

    .line 75
    .line 76
    const/16 v4, 0x8

    .line 77
    .line 78
    invoke-direct {v0, v1, v3, v4, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->FileContent:Lcom/hiby/uatlib/UATlib$Keys;

    .line 82
    .line 83
    new-instance v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 84
    .line 85
    const-string v1, "Invalid"

    .line 86
    .line 87
    invoke-direct {v0, v1, v4, v2, v1}, Lcom/hiby/uatlib/UATlib$Keys;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->Invalid:Lcom/hiby/uatlib/UATlib$Keys;

    .line 91
    .line 92
    invoke-static {}, Lcom/hiby/uatlib/UATlib$Keys;->$values()[Lcom/hiby/uatlib/UATlib$Keys;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, Lcom/hiby/uatlib/UATlib$Keys;->$VALUES:[Lcom/hiby/uatlib/UATlib$Keys;

    .line 97
    .line 98
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/hiby/uatlib/UATlib$Keys;->id:I

    .line 5
    .line 6
    iput-object p4, p0, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hiby/uatlib/UATlib$Keys;
    .locals 1

    .line 1
    const-class v0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hiby/uatlib/UATlib$Keys;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hiby/uatlib/UATlib$Keys;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib$Keys;->$VALUES:[Lcom/hiby/uatlib/UATlib$Keys;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/hiby/uatlib/UATlib$Keys;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hiby/uatlib/UATlib$Keys;

    .line 8
    .line 9
    return-object v0
.end method
