.class public final enum Lcom/apple/android/music/collection/mediaapi/viewmodel/h;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum COLLAB_JOIN_ERROR_EXPIRED_INVITATION:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum COLLAB_JOIN_ERROR_GENERIC:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum COLLAB_JOIN_ERROR_MAX_PENDING:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum COLLAB_JOIN_ERROR_MAX_USERS:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum COLLAB_JOIN_ERROR_U13:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum COLLAB_JOIN_ERROR_UNAVAILABLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum COLLAB_START_ERROR_GENERIC:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum CONTENT_NOT_AVAILABLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum EMPTY_PERSONALMIX:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum GENERIC_ERROR_WITHOUT_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum TRACKACTION_ML_NOT_READY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

.field public static final enum TRACKACTION_SHOW_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;


# instance fields
.field private final error:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 2
    .line 3
    const-string v1, "EMPTY_PERSONALMIX"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->EMPTY_PERSONALMIX:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 13
    .line 14
    const-string v2, "TRACKACTION_ML_NOT_READY"

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    const/4 v5, 0x3

    .line 18
    invoke-direct {v1, v2, v4, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_ML_NOT_READY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 22
    .line 23
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 24
    .line 25
    const-string v4, "CONTAINER_REMOVED_FROM_LIB"

    .line 26
    .line 27
    const/4 v6, 0x4

    .line 28
    invoke-direct {v2, v4, v3, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 29
    .line 30
    .line 31
    sput-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 34
    .line 35
    const-string v4, "GENERIC_ERROR_WITH_RETRY"

    .line 36
    .line 37
    const/4 v7, 0x5

    .line 38
    invoke-direct {v3, v4, v5, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    sput-object v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 42
    .line 43
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 44
    .line 45
    const-string v5, "GENERIC_ERROR_WITHOUT_RETRY"

    .line 46
    .line 47
    const/4 v8, 0x6

    .line 48
    invoke-direct {v4, v5, v6, v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITHOUT_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 52
    .line 53
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 54
    .line 55
    const-string v6, "TRACKACTION_SHOW_UPSELL"

    .line 56
    .line 57
    const/4 v9, 0x7

    .line 58
    invoke-direct {v5, v6, v7, v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 59
    .line 60
    .line 61
    sput-object v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_SHOW_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 62
    .line 63
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 64
    .line 65
    const-string v7, "COLLAB_JOIN_ERROR_EXPIRED_INVITATION"

    .line 66
    .line 67
    const/16 v10, 0x8

    .line 68
    .line 69
    invoke-direct {v6, v7, v8, v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 70
    .line 71
    .line 72
    sput-object v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_EXPIRED_INVITATION:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 73
    .line 74
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 75
    .line 76
    const-string v8, "COLLAB_JOIN_ERROR_UNAVAILABLE"

    .line 77
    .line 78
    const/16 v11, 0x9

    .line 79
    .line 80
    invoke-direct {v7, v8, v9, v11}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v7, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_UNAVAILABLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 84
    .line 85
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 86
    .line 87
    const-string v9, "COLLAB_JOIN_ERROR_MAX_USERS"

    .line 88
    .line 89
    const/16 v12, 0xa

    .line 90
    .line 91
    invoke-direct {v8, v9, v10, v12}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 92
    .line 93
    .line 94
    sput-object v8, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_MAX_USERS:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 95
    .line 96
    new-instance v9, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 97
    .line 98
    const-string v10, "COLLAB_JOIN_ERROR_MAX_PENDING"

    .line 99
    .line 100
    const/16 v13, 0xb

    .line 101
    .line 102
    invoke-direct {v9, v10, v11, v13}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 103
    .line 104
    .line 105
    sput-object v9, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_MAX_PENDING:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 106
    .line 107
    new-instance v10, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 108
    .line 109
    const-string v11, "COLLAB_JOIN_ERROR_GENERIC"

    .line 110
    .line 111
    const/16 v14, 0xc

    .line 112
    .line 113
    invoke-direct {v10, v11, v12, v14}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 114
    .line 115
    .line 116
    sput-object v10, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_GENERIC:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 117
    .line 118
    new-instance v11, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 119
    .line 120
    const-string v12, "COLLAB_START_ERROR_GENERIC"

    .line 121
    .line 122
    const/16 v15, 0xd

    .line 123
    .line 124
    invoke-direct {v11, v12, v13, v15}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 125
    .line 126
    .line 127
    sput-object v11, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_START_ERROR_GENERIC:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 128
    .line 129
    new-instance v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 130
    .line 131
    const-string v13, "COLLAB_JOIN_ERROR_U13"

    .line 132
    .line 133
    const/16 v15, 0xe

    .line 134
    .line 135
    invoke-direct {v12, v13, v14, v15}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 136
    .line 137
    .line 138
    sput-object v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_U13:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 139
    .line 140
    new-instance v13, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 141
    .line 142
    const-string v14, "CONTENT_NOT_AVAILABLE"

    .line 143
    .line 144
    const/16 v15, 0xf

    .line 145
    .line 146
    move-object/from16 v16, v0

    .line 147
    .line 148
    const/16 v0, 0xd

    .line 149
    .line 150
    invoke-direct {v13, v14, v0, v15}, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;-><init>(Ljava/lang/String;II)V

    .line 151
    .line 152
    .line 153
    sput-object v13, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTENT_NOT_AVAILABLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 154
    .line 155
    move-object/from16 v0, v16

    .line 156
    .line 157
    filled-new-array/range {v0 .. v13}, [Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->$VALUES:[Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 162
    .line 163
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->$ENTRIES:Lhi/a;

    .line 168
    .line 169
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->error:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/collection/mediaapi/viewmodel/h;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/collection/mediaapi/viewmodel/h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->$VALUES:[Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 8
    .line 9
    return-object v0
.end method
