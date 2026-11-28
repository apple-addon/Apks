.class public final enum Lcom/auraudio/subsonicapi/entity/JukeboxAction;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/subsonicapi/entity/JukeboxAction;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum ADD:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum CLEAR:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum GET:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum REMOVE:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum SET:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum SET_GAIN:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum SHUFFLE:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum SKIP:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum START:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum STATUS:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

.field public static final enum STOP:Lcom/auraudio/subsonicapi/entity/JukeboxAction;


# instance fields
.field private action:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/auraudio/subsonicapi/entity/JukeboxAction;
    .locals 3

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    new-array v0, v0, [Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->GET:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->STATUS:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SET:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->START:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->STOP:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SKIP:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->ADD:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->CLEAR:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->REMOVE:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SHUFFLE:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 52
    .line 53
    const/16 v2, 0x9

    .line 54
    .line 55
    aput-object v1, v0, v2

    .line 56
    .line 57
    sget-object v1, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SET_GAIN:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 58
    .line 59
    const/16 v2, 0xa

    .line 60
    .line 61
    aput-object v1, v0, v2

    .line 62
    .line 63
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "get"

    .line 5
    .line 6
    const-string v3, "GET"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->GET:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "status"

    .line 17
    .line 18
    const-string v3, "STATUS"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->STATUS:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "set"

    .line 29
    .line 30
    const-string v3, "SET"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SET:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "start"

    .line 41
    .line 42
    const-string v3, "START"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->START:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "stop"

    .line 53
    .line 54
    const-string v3, "STOP"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->STOP:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "skip"

    .line 65
    .line 66
    const-string v3, "SKIP"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SKIP:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "add"

    .line 77
    .line 78
    const-string v3, "ADD"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->ADD:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const-string v2, "clear"

    .line 89
    .line 90
    const-string v3, "CLEAR"

    .line 91
    .line 92
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->CLEAR:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 98
    .line 99
    const/16 v1, 0x8

    .line 100
    .line 101
    const-string v2, "remove"

    .line 102
    .line 103
    const-string v3, "REMOVE"

    .line 104
    .line 105
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->REMOVE:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 109
    .line 110
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 111
    .line 112
    const/16 v1, 0x9

    .line 113
    .line 114
    const-string v2, "shuffle"

    .line 115
    .line 116
    const-string v3, "SHUFFLE"

    .line 117
    .line 118
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SHUFFLE:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 122
    .line 123
    new-instance v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 124
    .line 125
    const/16 v1, 0xa

    .line 126
    .line 127
    const-string v2, "setGain"

    .line 128
    .line 129
    const-string v3, "SET_GAIN"

    .line 130
    .line 131
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->SET_GAIN:Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 135
    .line 136
    invoke-static {}, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->$values()[Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sput-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->$VALUES:[Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 141
    .line 142
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->action:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/subsonicapi/entity/JukeboxAction;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/subsonicapi/entity/JukeboxAction;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->$VALUES:[Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/subsonicapi/entity/JukeboxAction;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/subsonicapi/entity/JukeboxAction;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/entity/JukeboxAction;->action:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
