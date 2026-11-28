.class public final Ls2/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls2/b;


# instance fields
.field public final a:I


# direct methods
.method public constructor <init>()V
    .locals 16

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x1e

    .line 5
    .line 6
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v3, "robolectric-BrandX/ProductX/Device30:11"

    .line 13
    .line 14
    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/16 v15, 0x1f

    .line 18
    .line 19
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    new-instance v4, Lkotlin/Pair;

    .line 24
    .line 25
    const-string v5, "robolectric-BrandX/ProductX/Device31:12"

    .line 26
    .line 27
    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    move-object v3, v4

    .line 31
    new-instance v4, Lkotlin/Pair;

    .line 32
    .line 33
    const-string v5, "OPPO/CPH2025EEA/OP4BA2L1:12"

    .line 34
    .line 35
    invoke-direct {v4, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance v5, Lkotlin/Pair;

    .line 39
    .line 40
    const-string v6, "OPPO/CPH2207EEA/OP4F0BL1:12"

    .line 41
    .line 42
    invoke-direct {v5, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    new-instance v6, Lkotlin/Pair;

    .line 46
    .line 47
    const-string v7, "OPPO/PENM00/OP4EC1:11"

    .line 48
    .line 49
    invoke-direct {v6, v7, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance v7, Lkotlin/Pair;

    .line 53
    .line 54
    const-string v8, "OnePlus/OnePlus7TTMO/OnePlus7TTMO:11"

    .line 55
    .line 56
    invoke-direct {v7, v8, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance v8, Lkotlin/Pair;

    .line 60
    .line 61
    const-string v9, "OnePlus/OnePlus8_BETA/OnePlus8:11"

    .line 62
    .line 63
    invoke-direct {v8, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    new-instance v9, Lkotlin/Pair;

    .line 67
    .line 68
    const-string v10, "Xiaomi/umi_global/umi:11"

    .line 69
    .line 70
    invoke-direct {v9, v10, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v10, Lkotlin/Pair;

    .line 74
    .line 75
    const-string v11, "realme/RMX2085/RMX2085L1:11"

    .line 76
    .line 77
    invoke-direct {v10, v11, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance v11, Lkotlin/Pair;

    .line 81
    .line 82
    const-string v12, "samsung/c1qsqw/c1q:12"

    .line 83
    .line 84
    invoke-direct {v11, v12, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    new-instance v12, Lkotlin/Pair;

    .line 88
    .line 89
    const-string v13, "samsung/o1quew/o1q:12"

    .line 90
    .line 91
    invoke-direct {v12, v13, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    new-instance v13, Lkotlin/Pair;

    .line 95
    .line 96
    const-string v14, "samsung/r0quew/r0q:12"

    .line 97
    .line 98
    invoke-direct {v13, v14, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    new-instance v14, Lkotlin/Pair;

    .line 102
    .line 103
    const-string v0, "samsung/r0sxxx/r0s:12"

    .line 104
    .line 105
    invoke-direct {v14, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    filled-new-array/range {v2 .. v14}, [Lkotlin/Pair;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    if-lt v1, v15, :cond_0

    .line 120
    .line 121
    invoke-static {}, LJ3/x0;->a()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    :goto_0
    const/16 v3, 0x1e

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_0
    move v1, v2

    .line 129
    goto :goto_0

    .line 130
    :goto_1
    if-lt v1, v3, :cond_1

    .line 131
    .line 132
    move-object/from16 v0, p0

    .line 133
    .line 134
    move v2, v1

    .line 135
    goto :goto_2

    .line 136
    :cond_1
    sget-object v1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 137
    .line 138
    sget-object v3, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 139
    .line 140
    sget-object v4, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 141
    .line 142
    sget-object v5, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 143
    .line 144
    new-instance v6, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const/16 v1, 0x2f

    .line 153
    .line 154
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const/16 v1, 0x3a

    .line 167
    .line 168
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Ljava/lang/Integer;

    .line 183
    .line 184
    if-nez v0, :cond_2

    .line 185
    .line 186
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    const/16 v3, 0x1e

    .line 195
    .line 196
    if-lt v0, v3, :cond_3

    .line 197
    .line 198
    move v2, v0

    .line 199
    :cond_3
    move-object/from16 v0, p0

    .line 200
    .line 201
    :goto_2
    iput v2, v0, Ls2/a;->a:I

    .line 202
    .line 203
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Ls2/a;->a:I

    .line 2
    .line 3
    return p0
.end method
