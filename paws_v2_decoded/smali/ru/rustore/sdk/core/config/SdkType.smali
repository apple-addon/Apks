.class public final enum Lru/rustore/sdk/core/config/SdkType;
.super Ljava/lang/Enum;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/core/config/SdkType$Companion;
    }
.end annotation


# static fields
.field public static final synthetic A:[Lru/rustore/sdk/core/config/SdkType;

.field public static final enum CONSTRUCT:Lru/rustore/sdk/core/config/SdkType;

.field public static final Companion:Lru/rustore/sdk/core/config/SdkType$Companion;

.field public static final enum DEFOLD:Lru/rustore/sdk/core/config/SdkType;

.field public static final enum FLUTTER:Lru/rustore/sdk/core/config/SdkType;

.field public static final enum GODOT:Lru/rustore/sdk/core/config/SdkType;

.field public static final enum KOTLIN:Lru/rustore/sdk/core/config/SdkType;

.field public static final enum REACT_NATIVE:Lru/rustore/sdk/core/config/SdkType;

.field public static final enum UNITY:Lru/rustore/sdk/core/config/SdkType;

.field public static final enum UNREAL_ENGINE:Lru/rustore/sdk/core/config/SdkType;


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .line 1
    new-instance v0, Lru/rustore/sdk/core/config/SdkType;

    .line 2
    .line 3
    const-string v1, "kotlin"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "KOTLIN"

    .line 7
    .line 8
    invoke-direct {v0, v2, v3, v1}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lru/rustore/sdk/core/config/SdkType;->KOTLIN:Lru/rustore/sdk/core/config/SdkType;

    .line 12
    .line 13
    new-instance v1, Lru/rustore/sdk/core/config/SdkType;

    .line 14
    .line 15
    const-string v3, "unity"

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    const-string v5, "UNITY"

    .line 19
    .line 20
    invoke-direct {v1, v4, v5, v3}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lru/rustore/sdk/core/config/SdkType;->UNITY:Lru/rustore/sdk/core/config/SdkType;

    .line 24
    .line 25
    new-instance v3, Lru/rustore/sdk/core/config/SdkType;

    .line 26
    .line 27
    const-string v5, "flutter"

    .line 28
    .line 29
    const/4 v6, 0x2

    .line 30
    const-string v7, "FLUTTER"

    .line 31
    .line 32
    invoke-direct {v3, v6, v7, v5}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v3, Lru/rustore/sdk/core/config/SdkType;->FLUTTER:Lru/rustore/sdk/core/config/SdkType;

    .line 36
    .line 37
    new-instance v5, Lru/rustore/sdk/core/config/SdkType;

    .line 38
    .line 39
    const-string v7, "unreal-engine"

    .line 40
    .line 41
    const/4 v8, 0x3

    .line 42
    const-string v9, "UNREAL_ENGINE"

    .line 43
    .line 44
    invoke-direct {v5, v8, v9, v7}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v5, Lru/rustore/sdk/core/config/SdkType;->UNREAL_ENGINE:Lru/rustore/sdk/core/config/SdkType;

    .line 48
    .line 49
    new-instance v7, Lru/rustore/sdk/core/config/SdkType;

    .line 50
    .line 51
    const-string v9, "godot"

    .line 52
    .line 53
    const/4 v10, 0x4

    .line 54
    const-string v11, "GODOT"

    .line 55
    .line 56
    invoke-direct {v7, v10, v11, v9}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v7, Lru/rustore/sdk/core/config/SdkType;->GODOT:Lru/rustore/sdk/core/config/SdkType;

    .line 60
    .line 61
    new-instance v9, Lru/rustore/sdk/core/config/SdkType;

    .line 62
    .line 63
    const-string v11, "react-native"

    .line 64
    .line 65
    const/4 v12, 0x5

    .line 66
    const-string v13, "REACT_NATIVE"

    .line 67
    .line 68
    invoke-direct {v9, v12, v13, v11}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v9, Lru/rustore/sdk/core/config/SdkType;->REACT_NATIVE:Lru/rustore/sdk/core/config/SdkType;

    .line 72
    .line 73
    new-instance v11, Lru/rustore/sdk/core/config/SdkType;

    .line 74
    .line 75
    const-string v13, "construct"

    .line 76
    .line 77
    const/4 v14, 0x6

    .line 78
    const-string v15, "CONSTRUCT"

    .line 79
    .line 80
    invoke-direct {v11, v14, v15, v13}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v11, Lru/rustore/sdk/core/config/SdkType;->CONSTRUCT:Lru/rustore/sdk/core/config/SdkType;

    .line 84
    .line 85
    new-instance v13, Lru/rustore/sdk/core/config/SdkType;

    .line 86
    .line 87
    const-string v15, "defold"

    .line 88
    .line 89
    const/16 v16, 0x0

    .line 90
    .line 91
    const/4 v2, 0x7

    .line 92
    const/16 v17, 0x1

    .line 93
    .line 94
    const-string v4, "DEFOLD"

    .line 95
    .line 96
    invoke-direct {v13, v2, v4, v15}, Lru/rustore/sdk/core/config/SdkType;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    sput-object v13, Lru/rustore/sdk/core/config/SdkType;->DEFOLD:Lru/rustore/sdk/core/config/SdkType;

    .line 100
    .line 101
    const/16 v4, 0x8

    .line 102
    .line 103
    new-array v4, v4, [Lru/rustore/sdk/core/config/SdkType;

    .line 104
    .line 105
    aput-object v0, v4, v16

    .line 106
    .line 107
    aput-object v1, v4, v17

    .line 108
    .line 109
    aput-object v3, v4, v6

    .line 110
    .line 111
    aput-object v5, v4, v8

    .line 112
    .line 113
    aput-object v7, v4, v10

    .line 114
    .line 115
    aput-object v9, v4, v12

    .line 116
    .line 117
    aput-object v11, v4, v14

    .line 118
    .line 119
    aput-object v13, v4, v2

    .line 120
    .line 121
    sput-object v4, Lru/rustore/sdk/core/config/SdkType;->A:[Lru/rustore/sdk/core/config/SdkType;

    .line 122
    .line 123
    new-instance v0, Lru/rustore/sdk/core/config/SdkType$Companion;

    .line 124
    .line 125
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 126
    .line 127
    .line 128
    sput-object v0, Lru/rustore/sdk/core/config/SdkType;->Companion:Lru/rustore/sdk/core/config/SdkType$Companion;

    .line 129
    .line 130
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lru/rustore/sdk/core/config/SdkType;
    .locals 1

    .line 1
    const-class v0, Lru/rustore/sdk/core/config/SdkType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/core/config/SdkType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lru/rustore/sdk/core/config/SdkType;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->A:[Lru/rustore/sdk/core/config/SdkType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lru/rustore/sdk/core/config/SdkType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
