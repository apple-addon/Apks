.class public final enum Lcom/auraudio/subsonicapi/SubsonicError;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation runtime LH3/c;
    using = Lcom/auraudio/subsonicapi/SubsonicError$SubsonicErrorDeserializer;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/subsonicapi/SubsonicError$SubsonicErrorDeserializer;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/subsonicapi/SubsonicError;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum Generic:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum IncompatibleClientProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum IncompatibleServerProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum RequestedDataWasNotFound:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum RequiredParamMissing:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum TokenAuthNotSupportedForLDAP:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum TrialPeriodIsOver:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum UserNotAuthorizedForOperation:Lcom/auraudio/subsonicapi/SubsonicError;

.field public static final enum WrongUsernameOrPassword:Lcom/auraudio/subsonicapi/SubsonicError;


# instance fields
.field private code:I

.field private message:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/auraudio/subsonicapi/SubsonicError;
    .locals 3

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [Lcom/auraudio/subsonicapi/SubsonicError;

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->Generic:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->RequiredParamMissing:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->IncompatibleClientProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->IncompatibleServerProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->WrongUsernameOrPassword:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->TokenAuthNotSupportedForLDAP:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->UserNotAuthorizedForOperation:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->TrialPeriodIsOver:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicError;->RequestedDataWasNotFound:Lcom/auraudio/subsonicapi/SubsonicError;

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
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, ""

    .line 5
    .line 6
    const-string v3, "Generic"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v1, v2}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->Generic:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/16 v2, 0xa

    .line 17
    .line 18
    const-string v3, "RequiredParamMissing"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->RequiredParamMissing:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const/16 v2, 0x14

    .line 29
    .line 30
    const-string v3, "IncompatibleClientProtocolVersion"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->IncompatibleClientProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const/16 v2, 0x1e

    .line 41
    .line 42
    const-string v3, "IncompatibleServerProtocolVersion"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->IncompatibleServerProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const/16 v2, 0x28

    .line 53
    .line 54
    const-string v3, "WrongUsernameOrPassword"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->WrongUsernameOrPassword:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const/16 v2, 0x29

    .line 65
    .line 66
    const-string v3, "TokenAuthNotSupportedForLDAP"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->TokenAuthNotSupportedForLDAP:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const/16 v2, 0x32

    .line 77
    .line 78
    const-string v3, "UserNotAuthorizedForOperation"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->UserNotAuthorizedForOperation:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const/16 v2, 0x3c

    .line 89
    .line 90
    const-string v3, "TrialPeriodIsOver"

    .line 91
    .line 92
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->TrialPeriodIsOver:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 98
    .line 99
    const/16 v1, 0x8

    .line 100
    .line 101
    const/16 v2, 0x46

    .line 102
    .line 103
    const-string v3, "RequestedDataWasNotFound"

    .line 104
    .line 105
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/auraudio/subsonicapi/SubsonicError;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->RequestedDataWasNotFound:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 109
    .line 110
    invoke-static {}, Lcom/auraudio/subsonicapi/SubsonicError;->$values()[Lcom/auraudio/subsonicapi/SubsonicError;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->$VALUES:[Lcom/auraudio/subsonicapi/SubsonicError;

    .line 115
    .line 116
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
    iput p3, p0, Lcom/auraudio/subsonicapi/SubsonicError;->code:I

    .line 5
    .line 6
    const-string p1, ""

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/subsonicapi/SubsonicError;->message:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/subsonicapi/SubsonicError;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/subsonicapi/SubsonicError;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/subsonicapi/SubsonicError;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/subsonicapi/SubsonicError;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicError;->$VALUES:[Lcom/auraudio/subsonicapi/SubsonicError;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/subsonicapi/SubsonicError;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/subsonicapi/SubsonicError;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicError;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
