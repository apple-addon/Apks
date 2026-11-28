.class public final enum LFi/d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LFi/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LFi/d;

.field public static final enum CONSTRUCTOR_PARAMETER:LFi/d;

.field public static final enum FIELD:LFi/d;

.field public static final enum FILE:LFi/d;

.field public static final enum PROPERTY:LFi/d;

.field public static final enum PROPERTY_DELEGATE_FIELD:LFi/d;

.field public static final enum PROPERTY_GETTER:LFi/d;

.field public static final enum PROPERTY_SETTER:LFi/d;

.field public static final enum RECEIVER:LFi/d;

.field public static final enum SETTER_PARAMETER:LFi/d;


# instance fields
.field private final renderName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, LFi/d;

    .line 2
    .line 3
    const-string v1, "FIELD"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LFi/d;->FIELD:LFi/d;

    .line 11
    .line 12
    new-instance v1, LFi/d;

    .line 13
    .line 14
    const-string v2, "FILE"

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    invoke-direct {v1, v2, v4, v3}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v1, LFi/d;->FILE:LFi/d;

    .line 21
    .line 22
    new-instance v2, LFi/d;

    .line 23
    .line 24
    const-string v4, "PROPERTY"

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    invoke-direct {v2, v4, v5, v3}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sput-object v2, LFi/d;->PROPERTY:LFi/d;

    .line 31
    .line 32
    move-object v4, v3

    .line 33
    new-instance v3, LFi/d;

    .line 34
    .line 35
    const-string v5, "get"

    .line 36
    .line 37
    const-string v6, "PROPERTY_GETTER"

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    invoke-direct {v3, v6, v7, v5}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    sput-object v3, LFi/d;->PROPERTY_GETTER:LFi/d;

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    new-instance v4, LFi/d;

    .line 47
    .line 48
    const-string v6, "set"

    .line 49
    .line 50
    const-string v7, "PROPERTY_SETTER"

    .line 51
    .line 52
    const/4 v8, 0x4

    .line 53
    invoke-direct {v4, v7, v8, v6}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sput-object v4, LFi/d;->PROPERTY_SETTER:LFi/d;

    .line 57
    .line 58
    move-object v6, v5

    .line 59
    new-instance v5, LFi/d;

    .line 60
    .line 61
    const-string v7, "RECEIVER"

    .line 62
    .line 63
    const/4 v8, 0x5

    .line 64
    invoke-direct {v5, v7, v8, v6}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sput-object v5, LFi/d;->RECEIVER:LFi/d;

    .line 68
    .line 69
    new-instance v6, LFi/d;

    .line 70
    .line 71
    const-string v7, "param"

    .line 72
    .line 73
    const-string v8, "CONSTRUCTOR_PARAMETER"

    .line 74
    .line 75
    const/4 v9, 0x6

    .line 76
    invoke-direct {v6, v8, v9, v7}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sput-object v6, LFi/d;->CONSTRUCTOR_PARAMETER:LFi/d;

    .line 80
    .line 81
    new-instance v7, LFi/d;

    .line 82
    .line 83
    const-string v8, "setparam"

    .line 84
    .line 85
    const-string v9, "SETTER_PARAMETER"

    .line 86
    .line 87
    const/4 v10, 0x7

    .line 88
    invoke-direct {v7, v9, v10, v8}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sput-object v7, LFi/d;->SETTER_PARAMETER:LFi/d;

    .line 92
    .line 93
    new-instance v8, LFi/d;

    .line 94
    .line 95
    const-string v9, "delegate"

    .line 96
    .line 97
    const-string v10, "PROPERTY_DELEGATE_FIELD"

    .line 98
    .line 99
    const/16 v11, 0x8

    .line 100
    .line 101
    invoke-direct {v8, v10, v11, v9}, LFi/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 102
    .line 103
    .line 104
    sput-object v8, LFi/d;->PROPERTY_DELEGATE_FIELD:LFi/d;

    .line 105
    .line 106
    filled-new-array/range {v0 .. v8}, [LFi/d;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    sput-object v0, LFi/d;->$VALUES:[LFi/d;

    .line 111
    .line 112
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sput-object v0, LFi/d;->$ENTRIES:Lhi/a;

    .line 117
    .line 118
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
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
    if-nez p3, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, LBj/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    :cond_0
    iput-object p3, p0, LFi/d;->renderName:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LFi/d;
    .locals 1

    .line 1
    const-class v0, LFi/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LFi/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LFi/d;
    .locals 1

    .line 1
    sget-object v0, LFi/d;->$VALUES:[LFi/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LFi/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LFi/d;->renderName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
