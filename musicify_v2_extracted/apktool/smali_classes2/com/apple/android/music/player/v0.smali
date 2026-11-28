.class public final enum Lcom/apple/android/music/player/v0;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/player/v0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/player/v0;

.field public static final enum M1:Lcom/apple/android/music/player/v0;

.field public static final enum M2:Lcom/apple/android/music/player/v0;

.field public static final enum M3:Lcom/apple/android/music/player/v0;

.field public static final enum M4:Lcom/apple/android/music/player/v0;

.field public static final enum M5:Lcom/apple/android/music/player/v0;

.field public static final MESH_COLS:I = 0x5

.field public static final MESH_ROWS:I = 0x5

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private mVertices:[F


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/player/v0;

    .line 2
    .line 3
    const/16 v1, 0x48

    .line 4
    .line 5
    new-array v2, v1, [F

    .line 6
    .line 7
    fill-array-data v2, :array_0

    .line 8
    .line 9
    .line 10
    const-string v3, "M1"

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v0, v3, v4, v2}, Lcom/apple/android/music/player/v0;-><init>(Ljava/lang/String;I[F)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/apple/android/music/player/v0;->M1:Lcom/apple/android/music/player/v0;

    .line 17
    .line 18
    new-instance v2, Lcom/apple/android/music/player/v0;

    .line 19
    .line 20
    new-array v3, v1, [F

    .line 21
    .line 22
    fill-array-data v3, :array_1

    .line 23
    .line 24
    .line 25
    const-string v4, "M2"

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    invoke-direct {v2, v4, v5, v3}, Lcom/apple/android/music/player/v0;-><init>(Ljava/lang/String;I[F)V

    .line 29
    .line 30
    .line 31
    sput-object v2, Lcom/apple/android/music/player/v0;->M2:Lcom/apple/android/music/player/v0;

    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/player/v0;

    .line 34
    .line 35
    new-array v4, v1, [F

    .line 36
    .line 37
    fill-array-data v4, :array_2

    .line 38
    .line 39
    .line 40
    const-string v5, "M3"

    .line 41
    .line 42
    const/4 v6, 0x2

    .line 43
    invoke-direct {v3, v5, v6, v4}, Lcom/apple/android/music/player/v0;-><init>(Ljava/lang/String;I[F)V

    .line 44
    .line 45
    .line 46
    sput-object v3, Lcom/apple/android/music/player/v0;->M3:Lcom/apple/android/music/player/v0;

    .line 47
    .line 48
    new-instance v4, Lcom/apple/android/music/player/v0;

    .line 49
    .line 50
    new-array v5, v1, [F

    .line 51
    .line 52
    fill-array-data v5, :array_3

    .line 53
    .line 54
    .line 55
    const-string v6, "M4"

    .line 56
    .line 57
    const/4 v7, 0x3

    .line 58
    invoke-direct {v4, v6, v7, v5}, Lcom/apple/android/music/player/v0;-><init>(Ljava/lang/String;I[F)V

    .line 59
    .line 60
    .line 61
    sput-object v4, Lcom/apple/android/music/player/v0;->M4:Lcom/apple/android/music/player/v0;

    .line 62
    .line 63
    new-instance v5, Lcom/apple/android/music/player/v0;

    .line 64
    .line 65
    new-array v1, v1, [F

    .line 66
    .line 67
    fill-array-data v1, :array_4

    .line 68
    .line 69
    .line 70
    const-string v6, "M5"

    .line 71
    .line 72
    const/4 v7, 0x4

    .line 73
    invoke-direct {v5, v6, v7, v1}, Lcom/apple/android/music/player/v0;-><init>(Ljava/lang/String;I[F)V

    .line 74
    .line 75
    .line 76
    sput-object v5, Lcom/apple/android/music/player/v0;->M5:Lcom/apple/android/music/player/v0;

    .line 77
    .line 78
    filled-new-array {v0, v2, v3, v4, v5}, [Lcom/apple/android/music/player/v0;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    sput-object v0, Lcom/apple/android/music/player/v0;->$VALUES:[Lcom/apple/android/music/player/v0;

    .line 83
    .line 84
    const-class v0, Lcom/apple/android/music/player/v0;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    sput-object v0, Lcom/apple/android/music/player/v0;->TAG:Ljava/lang/String;

    .line 91
    .line 92
    return-void

    .line 93
    :array_0
    .array-data 4
        0x0
        0x0
        0x3e4ccccd    # 0.2f
        0x0
        0x3ecccccd    # 0.4f
        0x0
        0x3f19999a    # 0.6f
        0x0
        0x3f4ccccd    # 0.8f
        0x0
        0x3f800000    # 1.0f
        0x0
        0x0
        0x3e4ccccd    # 0.2f
        -0x4240ebee    # -0.0933f
        0x3ecccccd    # 0.4f
        0x3ecccccd    # 0.4f
        0x3e4ccccd    # 0.2f
        0x3f19999a    # 0.6f
        0x3e4ccccd    # 0.2f
        0x3ebb089a    # 0.3653f
        0x3e08b439
        0x3f800000    # 1.0f
        0x3e4ccccd    # 0.2f
        0x0
        0x3ecccccd    # 0.4f
        0x3ed8adac    # 0.4232f
        0x3eb7ced9    # 0.359f
        0x3eaf9097    # 0.3429f
        0x3f08ef35    # 0.5349f
        0x3f19999a    # 0.6f
        0x3ecccccd    # 0.4f
        0x3f54fdf4    # 0.832f
        0x3ed460aa    # 0.4148f
        0x3f800000    # 1.0f
        0x3ecccccd    # 0.4f
        0x0
        0x3f19999a    # 0.6f
        0x3e4ccccd    # 0.2f
        0x3f19999a    # 0.6f
        0x3e6acd9f    # 0.2293f
        0x3f470a3d    # 0.7775f
        0x3f486c22    # 0.7829f
        0x3f0f3b64    # 0.5595f
        0x3f26c227    # 0.6514f
        0x3f3aee63    # 0.7302f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        0x0
        0x3f4ccccd    # 0.8f
        0x3e4ccccd    # 0.2f
        0x3f4ccccd    # 0.8f
        0x3e8f5c29    # 0.28f
        0x3f6b645a    # 0.9195f
        0x3ef460aa    # 0.4773f
        0x3f4ccccd    # 0.8f
        0x3f4ccccd    # 0.8f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x0
        0x3f800000    # 1.0f
        0x3f26c227    # 0.6514f
        0x3f8dbc02    # 1.1073f
        0x3ecccccd    # 0.4f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f840ebf    # 1.0317f
        0x3f800000    # 1.0f
        0x3f90aa65    # 1.1302f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    :array_1
    .array-data 4
        0x0
        0x0
        0x3e4ccccd    # 0.2f
        0x0
        0x3ecccccd    # 0.4f
        0x0
        0x3f19999a    # 0.6f
        0x0
        0x3f4ccccd    # 0.8f
        0x0
        0x3f800000    # 1.0f
        0x0
        0x0
        0x3e4ccccd    # 0.2f
        0x3ea72b02    # 0.3265f
        0x3ec48e8a    # 0.3839f
        0x3ecccccd    # 0.4f
        0x3e4ccccd    # 0.2f
        0x3eec8b44    # 0.462f
        0x3eaf4f0e    # 0.3424f
        0x3f2ed917    # 0.683f
        0x3e8f34d7    # 0.2797f
        0x3f800000    # 1.0f
        0x3e4ccccd    # 0.2f
        0x0
        0x3ecccccd    # 0.4f
        0x3e4ccccd    # 0.2f
        0x3ecccccd    # 0.4f
        0x3ecccccd    # 0.4f
        0x3ecccccd    # 0.4f
        0x3f19999a    # 0.6f
        0x3efb089a    # 0.4903f
        0x3f284b5e    # 0.6574f
        0x3efb089a    # 0.4903f
        0x3f915e9e    # 1.1357f
        0x3ecccccd    # 0.4f
        -0x420fc505    # -0.1173f
        0x3eeb5dcc    # 0.4597f
        0x3ec11340    # 0.3771f
        0x3ee075f7    # 0.4384f
        0x3f243958    # 0.6415f
        0x3f183e42    # 0.5947f
        0x3f534d6a    # 0.8254f
        0x3f318937    # 0.6935f
        0x3f6ef34d    # 0.9334f
        0x3f161134    # 0.5862f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        -0x42cd013b    # -0.0437f
        0x3f273eab    # 0.6533f
        0x3e4ccccd    # 0.2f
        0x3f296bba    # 0.6618f
        0x3f2ed917    # 0.683f
        0x3f3c779a    # 0.7362f
        0x3f505bc0    # 0.8139f
        0x3f553f7d    # 0.833f
        0x3f690ff9    # 0.9104f
        0x3f4ef9db    # 0.8085f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x0
        0x3f800000    # 1.0f
        0x3e4ccccd    # 0.2f
        0x3f800000    # 1.0f
        0x3ecccccd    # 0.4f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x0
        0x3e4ccccd    # 0.2f
        0x0
        0x3ecccccd    # 0.4f
        0x0
        0x3f3f1aa0    # 0.7465f
        -0x42408312    # -0.0935f
        0x3f785f07    # 0.9702f
        -0x424d6a16    # -0.0872f
        0x3fcbf7cf    # 1.5935f
        -0x4303afb8    # -0.0308f
        -0x41d47ae1    # -0.1675f
        0x3e935a86    # 0.2878f
        0x3f37ef9e    # 0.7185f
        0x3e9e0ded    # 0.3087f
        0x3f185f07    # 0.5952f
        0x3d95182b    # 0.0728f
        0x3f4844d0    # 0.7823f
        0x3da6e979    # 0.0815f
        0x3f6e8a72    # 0.9318f
        0x3e9a1cac    # 0.301f
        0x3f9185f0    # 1.1369f
        0x3ec04ea5    # 0.3756f
        0x0
        0x3ecccccd    # 0.4f
        0x3ea8b439    # 0.3295f
        0x3eebe0df    # 0.4607f
        0x3f4844d0    # 0.7823f
        0x3e9e0ded    # 0.3087f
        0x3f3f1aa0    # 0.7465f
        0x3ebae148    # 0.365f
        0x3f738ef3    # 0.9514f
        0x3edc6a7f    # 0.4305f
        0x3f936113    # 1.1514f
        0x3ee28241    # 0.4424f
        0x0
        0x3f19999a    # 0.6f
        0x3e4ccccd    # 0.2f
        0x3f19999a    # 0.6f
        0x3ea8b439    # 0.3295f
        0x3ee28241    # 0.4424f
        0x3f11ff2e    # 0.5703f
        0x3f000000    # 0.5f
        0x3f49e83e    # 0.7887f
        0x3ef82a99    # 0.4847f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        0x0
        0x3f4ccccd    # 0.8f
        0x3e773190    # 0.2414f
        0x3f4ae7d5    # 0.7926f
        0x3d2b367a    # 0.0418f
        0x3f3af4f1    # 0.7303f
        0x3f185f07    # 0.5952f
        0x3ef0068e    # 0.4688f
        0x3f717c1c    # 0.9433f
        0x3f3161e5    # 0.6929f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x0
        0x3f800000    # 1.0f
        0x3e4ccccd    # 0.2f
        0x3f800000    # 1.0f
        0x3ecccccd    # 0.4f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    :array_3
    .array-data 4
        -0x41cded29    # -0.1739f
        -0x42c32ca5    # -0.0461f
        0x3d91d14e    # 0.0712f
        -0x4270d845    # -0.0699f
        0x3ef460aa    # 0.4773f
        -0x429e4f76    # -0.0551f
        0x3f164c30    # 0.5871f
        -0x42f3eab3    # -0.0342f
        0x3f4ccccd    # 0.8f
        0x0
        0x3f800000    # 1.0f
        0x0
        -0x420be0df    # -0.1192f
        0x3dc1205c    # 0.0943f
        0x3dd3c361    # 0.1034f
        0x3d875f70    # 0.0661f
        0x3ebe0ded    # 0.3712f
        0x3e386c22    # 0.1801f
        0x3f1db8bb    # 0.6161f
        0x3e997247    # 0.2997f
        0x3f4ccccd    # 0.8f
        0x3e4ccccd    # 0.2f
        0x3f800000    # 1.0f
        0x3e4ccccd    # 0.2f
        -0x41a30553    # -0.2158f
        0x3e997247    # 0.2997f
        0x3dd3c361    # 0.1034f
        0x3e1b22d1    # 0.1515f
        0x3ebe0ded    # 0.3712f
        0x3e65c91d    # 0.2244f
        0x3f2ae7d5    # 0.6676f
        0x3eafdf3b    # 0.3435f
        0x3f4ccccd    # 0.8f
        0x3ec83e42    # 0.3911f
        0x3fa57a78    # 1.2928f
        0x3ef6fd22    # 0.4824f
        0x0
        0x3f19999a    # 0.6f
        0x3ed851ec    # 0.4225f
        0x3f0dcc64    # 0.5539f
        0x3f540b78    # 0.8283f
        0x3f08d4fe    # 0.5345f
        0x3f2ae7d5    # 0.6676f
        0x3eeb923a    # 0.4601f
        0x3f795183    # 0.9739f
        0x3ee88ce7    # 0.4542f
        0x3fbd0481    # 1.4767f
        0x3f08d4fe    # 0.5345f
        0x0
        0x3f4ccccd    # 0.8f
        0x3e4ccccd    # 0.2f
        0x3f4ccccd    # 0.8f
        0x3f26b50b    # 0.6512f
        0x3f5161e5    # 0.8179f
        0x3f19999a    # 0.6f
        0x3f4ccccd    # 0.8f
        0x3fa57a78    # 1.2928f
        0x3f3a233a    # 0.7271f
        0x3fd837b5    # 1.6892f
        0x3f6c6a7f    # 0.9235f
        0x0
        0x3f800000    # 1.0f
        0x3e4ccccd    # 0.2f
        0x3f800000    # 1.0f
        0x3ecccccd    # 0.4f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    :array_4
    .array-data 4
        -0x418f41f2    # -0.2351f
        -0x4239f55a    # -0.0967f
        0x3e5a9fbe    # 0.2135f
        -0x41ef34d7    # -0.1414f
        0x3f6c0ebf    # 0.9221f
        -0x42460aa6    # -0.0908f
        0x3f6c0ebf    # 0.9221f
        -0x4273b646    # -0.0685f
        0x3fa6bee0    # 1.3027f
        0x3ccf41f2    # 0.0253f
        0x3f9e17c2    # 1.2351f
        0x3e36e2eb    # 0.1786f
        -0x413f1412    # -0.3768f
        0x3e3d8adb    # 0.1851f
        0x3e4ccccd    # 0.2f
        0x3e4ccccd    # 0.2f
        0x3f295810    # 0.6615f
        0x3ea11340    # 0.3146f
        0x3f744d01    # 0.9543f
        0x0
        0x3f32680a    # 0.6969f
        0x3e43afb8    # 0.1911f
        0x3f800000    # 1.0f
        0x3e4ccccd    # 0.2f
        0x0
        0x3ecccccd    # 0.4f
        0x3e4ccccd    # 0.2f
        0x3ecccccd    # 0.4f
        0x3d9eecc0    # 0.0776f
        0x3e6d5cfb    # 0.2318f
        0x3f19999a    # 0.6f
        0x3ecccccd    # 0.4f
        0x3f295810    # 0.6615f
        0x3ec52bd4    # 0.3851f
        0x3f800000    # 1.0f
        0x3ecccccd    # 0.4f
        0x0
        0x3f19999a    # 0.6f
        0x3e0432ca    # 0.1291f
        0x3f19999a    # 0.6f
        0x3ecccccd    # 0.4f
        0x3f19999a    # 0.6f
        0x3ecccccd    # 0.4f
        0x3edc5d64    # 0.4304f
        0x3eda511a    # 0.4264f
        0x3f144674    # 0.5792f
        0x3f99f8a1    # 1.2029f
        0x3f519ce0    # 0.8188f
        -0x420be0df    # -0.1192f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        0x3f4ccccd    # 0.8f
        0x3eda511a    # 0.4264f
        0x3f4f7660    # 0.8104f
        0x3f19999a    # 0.6f
        0x3f4ccccd    # 0.8f
        0x3f4ccccd    # 0.8f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x0
        0x3f800000    # 1.0f
        0x3d9eecc0    # 0.0776f
        0x3f839f56    # 1.0283f
        0x3ecccccd    # 0.4f
        0x3f800000    # 1.0f
        0x3f19999a    # 0.6f
        0x3f800000    # 1.0f
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
        0x3f97e910    # 1.1868f
        0x3f839f56    # 1.0283f
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;I[F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([F)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/player/v0;->mVertices:[F

    .line 5
    .line 6
    return-void
.end method

.method public static a()[F
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/v0;->values()[Lcom/apple/android/music/player/v0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    aget-object v2, v0, v1

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    array-length v3, v0

    .line 13
    add-int/lit8 v3, v3, -0x1

    .line 14
    .line 15
    aget-object v3, v0, v3

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    new-instance v4, Ljava/util/Random;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    .line 24
    .line 25
    .line 26
    sub-int/2addr v3, v2

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    invoke-virtual {v4, v3}, Ljava/util/Random;->nextInt(I)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    add-int/2addr v3, v2

    .line 34
    array-length v2, v0

    .line 35
    :goto_0
    if-ge v1, v2, :cond_1

    .line 36
    .line 37
    aget-object v4, v0, v1

    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-ne v3, v5, :cond_0

    .line 44
    .line 45
    iget-object v0, v4, Lcom/apple/android/music/player/v0;->mVertices:[F

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    sget-object v0, Lcom/apple/android/music/player/v0;->M1:Lcom/apple/android/music/player/v0;

    .line 52
    .line 53
    iget-object v0, v0, Lcom/apple/android/music/player/v0;->mVertices:[F

    .line 54
    .line 55
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/player/v0;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/player/v0;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player/v0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/player/v0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/v0;->$VALUES:[Lcom/apple/android/music/player/v0;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/player/v0;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/player/v0;

    .line 8
    .line 9
    return-object v0
.end method
