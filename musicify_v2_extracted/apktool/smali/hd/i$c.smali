.class public final enum Lhd/i$c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhd/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lhd/i$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lhd/i$c;

.field public static final enum ANY:Lhd/i$c;

.field public static final enum ARRAY:Lhd/i$c;

.field public static final enum BOOLEAN:Lhd/i$c;

.field public static final enum NATURAL:Lhd/i$c;

.field public static final enum NUMBER:Lhd/i$c;

.field public static final enum NUMBER_FLOAT:Lhd/i$c;

.field public static final enum NUMBER_INT:Lhd/i$c;

.field public static final enum OBJECT:Lhd/i$c;

.field public static final enum SCALAR:Lhd/i$c;

.field public static final enum STRING:Lhd/i$c;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Lhd/i$c;

    .line 2
    .line 3
    const-string v1, "ANY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lhd/i$c;->ANY:Lhd/i$c;

    .line 10
    .line 11
    new-instance v1, Lhd/i$c;

    .line 12
    .line 13
    const-string v2, "NATURAL"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lhd/i$c;->NATURAL:Lhd/i$c;

    .line 20
    .line 21
    new-instance v2, Lhd/i$c;

    .line 22
    .line 23
    const-string v3, "SCALAR"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lhd/i$c;->SCALAR:Lhd/i$c;

    .line 30
    .line 31
    new-instance v3, Lhd/i$c;

    .line 32
    .line 33
    const-string v4, "ARRAY"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lhd/i$c;->ARRAY:Lhd/i$c;

    .line 40
    .line 41
    new-instance v4, Lhd/i$c;

    .line 42
    .line 43
    const-string v5, "OBJECT"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lhd/i$c;->OBJECT:Lhd/i$c;

    .line 50
    .line 51
    new-instance v5, Lhd/i$c;

    .line 52
    .line 53
    const-string v6, "NUMBER"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lhd/i$c;->NUMBER:Lhd/i$c;

    .line 60
    .line 61
    new-instance v6, Lhd/i$c;

    .line 62
    .line 63
    const-string v7, "NUMBER_FLOAT"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Lhd/i$c;->NUMBER_FLOAT:Lhd/i$c;

    .line 70
    .line 71
    new-instance v7, Lhd/i$c;

    .line 72
    .line 73
    const-string v8, "NUMBER_INT"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Lhd/i$c;->NUMBER_INT:Lhd/i$c;

    .line 80
    .line 81
    new-instance v8, Lhd/i$c;

    .line 82
    .line 83
    const-string v9, "STRING"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v8, v9, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v8, Lhd/i$c;->STRING:Lhd/i$c;

    .line 91
    .line 92
    new-instance v9, Lhd/i$c;

    .line 93
    .line 94
    const-string v10, "BOOLEAN"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v9, v10, v11}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v9, Lhd/i$c;->BOOLEAN:Lhd/i$c;

    .line 102
    .line 103
    filled-new-array/range {v0 .. v9}, [Lhd/i$c;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, Lhd/i$c;->$VALUES:[Lhd/i$c;

    .line 108
    .line 109
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lhd/i$c;
    .locals 1

    .line 1
    const-class v0, Lhd/i$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/i$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lhd/i$c;
    .locals 1

    .line 1
    sget-object v0, Lhd/i$c;->$VALUES:[Lhd/i$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lhd/i$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lhd/i$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    sget-object v0, Lhd/i$c;->NUMBER:Lhd/i$c;

    .line 2
    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lhd/i$c;->NUMBER_INT:Lhd/i$c;

    .line 6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lhd/i$c;->NUMBER_FLOAT:Lhd/i$c;

    .line 10
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method
