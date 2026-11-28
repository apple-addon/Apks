.class public final LK3/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/a$a;
    }
.end annotation


# static fields
.field public static final e:LUf/l0;

.field public static final f:LK3/a;

.field public static final g:LUf/l0;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation
.end field

.field public static final h:LUf/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/G<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LK3/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LK3/a;->e:LUf/l0;

    .line 12
    .line 13
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 14
    .line 15
    new-instance v2, LK3/a;

    .line 16
    .line 17
    sget-object v3, LK3/a$a;->d:LK3/a$a;

    .line 18
    .line 19
    invoke-static {v3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-direct {v2, v3, v0, v1}, LK3/a;-><init>(LUf/l0;LUf/E;LUf/E;)V

    .line 24
    .line 25
    .line 26
    sput-object v2, LK3/a;->f:LK3/a;

    .line 27
    .line 28
    const/4 v0, 0x2

    .line 29
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x5

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x6

    .line 39
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    filled-new-array {v0, v2, v4}, [Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v2, 0x3

    .line 48
    invoke-static {v2, v0}, Lcom/apple/android/music/library3/librarypin/q;->g(I[Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v2, v0}, LUf/E;->s(I[Ljava/lang/Object;)LUf/l0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, LK3/a;->g:LUf/l0;

    .line 56
    .line 57
    new-instance v0, LUf/G$a;

    .line 58
    .line 59
    const/4 v2, 0x4

    .line 60
    invoke-direct {v0, v2}, LUf/G$a;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v0, v1, v2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 72
    .line 73
    .line 74
    const/16 v1, 0x11

    .line 75
    .line 76
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v0, v1, v2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 85
    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v0, v1, v2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 97
    .line 98
    .line 99
    const/16 v1, 0x1e

    .line 100
    .line 101
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const/16 v2, 0xa

    .line 106
    .line 107
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v0, v1, v2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 112
    .line 113
    .line 114
    const/16 v1, 0x12

    .line 115
    .line 116
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v0, v1, v2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 125
    .line 126
    .line 127
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    const/16 v2, 0x8

    .line 132
    .line 133
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v0, v1, v3}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 138
    .line 139
    .line 140
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v0, v1, v3}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 149
    .line 150
    .line 151
    const/16 v1, 0xe

    .line 152
    .line 153
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v0, v1, v2}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 162
    .line 163
    .line 164
    const/4 v1, 0x1

    .line 165
    invoke-virtual {v0, v1}, LUf/G$a;->a(Z)LUf/m0;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    sput-object v0, LK3/a;->h:LUf/G;

    .line 170
    .line 171
    return-void
.end method

.method public constructor <init>(LUf/l0;LUf/E;LUf/E;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    move v1, v0

    .line 13
    :goto_0
    iget v2, p1, LUf/l0;->d:I

    .line 14
    .line 15
    if-ge v1, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v1}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LK3/a$a;

    .line 22
    .line 23
    iget-object v3, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 24
    .line 25
    iget v4, v2, LK3/a$a;->a:I

    .line 26
    .line 27
    invoke-virtual {v3, v4, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move p1, v0

    .line 34
    :goto_1
    iget-object v1, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-ge v0, v1, :cond_1

    .line 41
    .line 42
    iget-object v1, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, LK3/a$a;

    .line 49
    .line 50
    iget v1, v1, LK3/a$a;->b:I

    .line 51
    .line 52
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iput p1, p0, LK3/a;->b:I

    .line 60
    .line 61
    invoke-static {p2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, LK3/a;->c:LUf/E;

    .line 66
    .line 67
    invoke-static {p3}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, LK3/a;->d:LUf/E;

    .line 72
    .line 73
    return-void
.end method

.method public static a(I[I)LUf/l0;
    .locals 4

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    new-instance v0, LUf/E$a;

    .line 4
    .line 5
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    new-array p1, v1, [I

    .line 12
    .line 13
    :cond_0
    :goto_0
    array-length v2, p1

    .line 14
    if-ge v1, v2, :cond_1

    .line 15
    .line 16
    aget v2, p1, v1

    .line 17
    .line 18
    new-instance v3, LK3/a$a;

    .line 19
    .line 20
    invoke-direct {v3, v2, p0}, LK3/a$a;-><init>(II)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static b(Landroid/content/Context;Landroid/content/Intent;Lz3/f;Landroid/media/AudioDeviceInfo;LUf/l0;)LK3/a;
    .locals 19
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    invoke-static/range {p0 .. p0}, LA3/j;->a(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    const/16 v6, 0x21

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    move-object/from16 v8, p3

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/4 v9, 0x0

    .line 23
    if-lt v8, v6, :cond_2

    .line 24
    .line 25
    invoke-virtual/range {p2 .. p2}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    invoke-static {v5, v8}, LA1/f;->b(Landroid/media/AudioManager;Landroid/media/AudioAttributes;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v10

    .line 37
    if-eqz v10, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-interface {v8, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    check-cast v8, Landroid/media/AudioDeviceInfo;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_0
    move-object v8, v9

    .line 48
    :goto_1
    const/16 v9, 0xc

    .line 49
    .line 50
    const/16 v10, 0xa

    .line 51
    .line 52
    if-eqz v8, :cond_28

    .line 53
    .line 54
    sget-object v11, LK3/V;->a:LUf/l0;

    .line 55
    .line 56
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 57
    .line 58
    .line 59
    move-result v11

    .line 60
    invoke-static {v11}, LK3/O;->a(I)Z

    .line 61
    .line 62
    .line 63
    move-result v11

    .line 64
    sget-object v12, LK3/V;->a:LUf/l0;

    .line 65
    .line 66
    if-eqz v11, :cond_4

    .line 67
    .line 68
    :cond_3
    :goto_2
    move/from16 v17, v2

    .line 69
    .line 70
    move/from16 v16, v7

    .line 71
    .line 72
    goto/16 :goto_d

    .line 73
    .line 74
    :cond_4
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    if-ne v11, v4, :cond_5

    .line 79
    .line 80
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    invoke-static {v11}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    goto :goto_2

    .line 89
    :cond_5
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    if-ne v11, v3, :cond_6

    .line 94
    .line 95
    const-string v11, "Built-in speaker\'s getSpeakerLayoutChannelMask not usable, defaulting to stereo."

    .line 96
    .line 97
    invoke-static {v11}, LC3/x;->g(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_6
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    const/16 v13, 0x1f

    .line 104
    .line 105
    if-lt v11, v13, :cond_8

    .line 106
    .line 107
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 108
    .line 109
    .line 110
    move-result v14

    .line 111
    if-ne v14, v10, :cond_8

    .line 112
    .line 113
    invoke-static {v8}, LK3/V;->a(Landroid/media/AudioDeviceInfo;)LUf/E;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    invoke-virtual {v11}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v13

    .line 121
    if-nez v13, :cond_7

    .line 122
    .line 123
    :goto_3
    move/from16 v17, v2

    .line 124
    .line 125
    move/from16 v16, v7

    .line 126
    .line 127
    move-object v12, v11

    .line 128
    goto/16 :goto_d

    .line 129
    .line 130
    :cond_7
    invoke-static {v8}, LJ3/N;->d(Landroid/media/AudioDeviceInfo;)Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v11

    .line 134
    invoke-static {v11}, LK3/f;->a(Ljava/util/List;)LUf/E;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    invoke-virtual {v11}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v13

    .line 142
    if-nez v13, :cond_3

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_8
    if-lt v11, v13, :cond_25

    .line 146
    .line 147
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 148
    .line 149
    .line 150
    move-result v14

    .line 151
    if-lt v11, v13, :cond_25

    .line 152
    .line 153
    const/16 v15, 0x1d

    .line 154
    .line 155
    if-ne v14, v15, :cond_25

    .line 156
    .line 157
    invoke-static {v8}, LK3/V;->a(Landroid/media/AudioDeviceInfo;)LUf/E;

    .line 158
    .line 159
    .line 160
    move-result-object v13

    .line 161
    invoke-virtual {v13}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 162
    .line 163
    .line 164
    move-result v14

    .line 165
    if-nez v14, :cond_9

    .line 166
    .line 167
    move/from16 v17, v2

    .line 168
    .line 169
    move/from16 v16, v7

    .line 170
    .line 171
    move-object v12, v13

    .line 172
    goto/16 :goto_d

    .line 173
    .line 174
    :cond_9
    invoke-static {v8}, LJ3/N;->d(Landroid/media/AudioDeviceInfo;)Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v13

    .line 178
    const/16 v14, 0x22

    .line 179
    .line 180
    if-lt v11, v14, :cond_23

    .line 181
    .line 182
    if-lt v11, v14, :cond_a

    .line 183
    .line 184
    if-nez v13, :cond_b

    .line 185
    .line 186
    :cond_a
    move/from16 v17, v2

    .line 187
    .line 188
    move/from16 v16, v7

    .line 189
    .line 190
    goto/16 :goto_9

    .line 191
    .line 192
    :cond_b
    new-instance v11, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 198
    .line 199
    .line 200
    move-result-object v15

    .line 201
    :goto_4
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v16

    .line 205
    if-eqz v16, :cond_22

    .line 206
    .line 207
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v16

    .line 211
    invoke-static/range {v16 .. v16}, LA1/i;->b(Ljava/lang/Object;)Landroid/media/AudioDescriptor;

    .line 212
    .line 213
    .line 214
    move-result-object v16

    .line 215
    invoke-static/range {v16 .. v16}, LA1/j;->a(Landroid/media/AudioDescriptor;)I

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    if-ne v10, v3, :cond_21

    .line 220
    .line 221
    invoke-static/range {v16 .. v16}, LA1/k;->f(Landroid/media/AudioDescriptor;)[B

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    move/from16 v16, v7

    .line 226
    .line 227
    array-length v7, v10

    .line 228
    move/from16 v17, v2

    .line 229
    .line 230
    const/4 v2, 0x3

    .line 231
    if-eq v7, v2, :cond_c

    .line 232
    .line 233
    new-instance v2, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    const-string v7, "Invalid SADB length: "

    .line 236
    .line 237
    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    array-length v7, v10

    .line 241
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    :goto_5
    move/from16 v7, v16

    .line 252
    .line 253
    move/from16 v2, v17

    .line 254
    .line 255
    const/16 v10, 0xa

    .line 256
    .line 257
    goto :goto_4

    .line 258
    :cond_c
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 259
    .line 260
    if-lt v7, v14, :cond_20

    .line 261
    .line 262
    array-length v7, v10

    .line 263
    if-eq v7, v2, :cond_d

    .line 264
    .line 265
    goto/16 :goto_7

    .line 266
    .line 267
    :cond_d
    aget-byte v2, v10, v16

    .line 268
    .line 269
    and-int/lit8 v7, v2, 0x1

    .line 270
    .line 271
    if-eqz v7, :cond_e

    .line 272
    .line 273
    move v7, v9

    .line 274
    goto :goto_6

    .line 275
    :cond_e
    move/from16 v7, v16

    .line 276
    .line 277
    :goto_6
    and-int/lit8 v18, v2, 0x2

    .line 278
    .line 279
    if-eqz v18, :cond_f

    .line 280
    .line 281
    or-int/lit8 v7, v7, 0x20

    .line 282
    .line 283
    :cond_f
    and-int/lit8 v18, v2, 0x4

    .line 284
    .line 285
    if-eqz v18, :cond_10

    .line 286
    .line 287
    or-int/lit8 v7, v7, 0x10

    .line 288
    .line 289
    :cond_10
    and-int/lit8 v18, v2, 0x8

    .line 290
    .line 291
    if-eqz v18, :cond_11

    .line 292
    .line 293
    or-int/lit16 v7, v7, 0xc0

    .line 294
    .line 295
    :cond_11
    and-int/lit8 v18, v2, 0x10

    .line 296
    .line 297
    if-eqz v18, :cond_12

    .line 298
    .line 299
    or-int/lit16 v7, v7, 0x400

    .line 300
    .line 301
    :cond_12
    and-int/lit8 v18, v2, 0x20

    .line 302
    .line 303
    if-eqz v18, :cond_13

    .line 304
    .line 305
    or-int/lit16 v7, v7, 0x300

    .line 306
    .line 307
    :cond_13
    and-int/lit16 v2, v2, 0x80

    .line 308
    .line 309
    if-eqz v2, :cond_14

    .line 310
    .line 311
    const/high16 v2, 0xc000000

    .line 312
    .line 313
    or-int/2addr v7, v2

    .line 314
    :cond_14
    aget-byte v2, v10, v4

    .line 315
    .line 316
    and-int/lit8 v18, v2, 0x1

    .line 317
    .line 318
    if-eqz v18, :cond_15

    .line 319
    .line 320
    const v18, 0x14000

    .line 321
    .line 322
    .line 323
    or-int v7, v7, v18

    .line 324
    .line 325
    :cond_15
    and-int/lit8 v18, v2, 0x2

    .line 326
    .line 327
    if-eqz v18, :cond_16

    .line 328
    .line 329
    or-int/lit16 v7, v7, 0x2000

    .line 330
    .line 331
    :cond_16
    and-int/lit8 v18, v2, 0x4

    .line 332
    .line 333
    if-eqz v18, :cond_17

    .line 334
    .line 335
    const v18, 0x8000

    .line 336
    .line 337
    .line 338
    or-int v7, v7, v18

    .line 339
    .line 340
    :cond_17
    and-int/lit8 v18, v2, 0x8

    .line 341
    .line 342
    if-eqz v18, :cond_18

    .line 343
    .line 344
    or-int/lit16 v7, v7, 0x1800

    .line 345
    .line 346
    :cond_18
    and-int/lit8 v18, v2, 0x10

    .line 347
    .line 348
    if-eqz v18, :cond_19

    .line 349
    .line 350
    const/high16 v18, 0x2000000

    .line 351
    .line 352
    or-int v7, v7, v18

    .line 353
    .line 354
    :cond_19
    and-int/lit8 v18, v2, 0x20

    .line 355
    .line 356
    if-eqz v18, :cond_1a

    .line 357
    .line 358
    const/high16 v18, 0x40000

    .line 359
    .line 360
    or-int v7, v7, v18

    .line 361
    .line 362
    :cond_1a
    and-int/lit8 v18, v2, 0x40

    .line 363
    .line 364
    if-eqz v18, :cond_1b

    .line 365
    .line 366
    or-int/lit16 v7, v7, 0x1800

    .line 367
    .line 368
    :cond_1b
    and-int/lit16 v2, v2, 0x80

    .line 369
    .line 370
    if-eqz v2, :cond_1c

    .line 371
    .line 372
    const/high16 v2, 0x300000

    .line 373
    .line 374
    or-int/2addr v7, v2

    .line 375
    :cond_1c
    aget-byte v2, v10, v3

    .line 376
    .line 377
    and-int/lit8 v10, v2, 0x1

    .line 378
    .line 379
    if-eqz v10, :cond_1d

    .line 380
    .line 381
    const/high16 v10, 0xa0000

    .line 382
    .line 383
    or-int/2addr v7, v10

    .line 384
    :cond_1d
    and-int/lit8 v10, v2, 0x2

    .line 385
    .line 386
    if-eqz v10, :cond_1e

    .line 387
    .line 388
    const/high16 v10, 0x800000

    .line 389
    .line 390
    or-int/2addr v7, v10

    .line 391
    :cond_1e
    and-int/lit8 v2, v2, 0x4

    .line 392
    .line 393
    if-eqz v2, :cond_1f

    .line 394
    .line 395
    const/high16 v2, 0x1400000

    .line 396
    .line 397
    or-int/2addr v2, v7

    .line 398
    goto :goto_8

    .line 399
    :cond_1f
    move v2, v7

    .line 400
    goto :goto_8

    .line 401
    :cond_20
    :goto_7
    move/from16 v2, v16

    .line 402
    .line 403
    :goto_8
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    goto/16 :goto_5

    .line 411
    .line 412
    :cond_21
    move/from16 v17, v2

    .line 413
    .line 414
    move/from16 v16, v7

    .line 415
    .line 416
    goto/16 :goto_5

    .line 417
    .line 418
    :cond_22
    move/from16 v17, v2

    .line 419
    .line 420
    move/from16 v16, v7

    .line 421
    .line 422
    new-instance v2, LK3/d;

    .line 423
    .line 424
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->sort(Ljava/util/Comparator;)V

    .line 428
    .line 429
    .line 430
    invoke-static {v11}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    goto :goto_a

    .line 435
    :goto_9
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 436
    .line 437
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 438
    .line 439
    :goto_a
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 440
    .line 441
    .line 442
    move-result v7

    .line 443
    if-nez v7, :cond_24

    .line 444
    .line 445
    :goto_b
    move-object v12, v2

    .line 446
    goto :goto_d

    .line 447
    :cond_23
    move/from16 v17, v2

    .line 448
    .line 449
    move/from16 v16, v7

    .line 450
    .line 451
    :cond_24
    invoke-static {v13}, LK3/f;->a(Ljava/util/List;)LUf/E;

    .line 452
    .line 453
    .line 454
    move-result-object v2

    .line 455
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 456
    .line 457
    .line 458
    move-result v7

    .line 459
    if-nez v7, :cond_29

    .line 460
    .line 461
    goto :goto_b

    .line 462
    :cond_25
    move/from16 v17, v2

    .line 463
    .line 464
    move/from16 v16, v7

    .line 465
    .line 466
    if-lt v11, v13, :cond_29

    .line 467
    .line 468
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 469
    .line 470
    .line 471
    move-result v2

    .line 472
    const/16 v7, 0xb

    .line 473
    .line 474
    if-eq v2, v7, :cond_27

    .line 475
    .line 476
    if-ne v2, v9, :cond_26

    .line 477
    .line 478
    goto :goto_c

    .line 479
    :cond_26
    if-lt v11, v13, :cond_29

    .line 480
    .line 481
    const/16 v7, 0x16

    .line 482
    .line 483
    if-ne v2, v7, :cond_29

    .line 484
    .line 485
    :cond_27
    :goto_c
    invoke-static {v8}, LK3/V;->a(Landroid/media/AudioDeviceInfo;)LUf/E;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 490
    .line 491
    .line 492
    move-result v7

    .line 493
    if-nez v7, :cond_29

    .line 494
    .line 495
    goto :goto_b

    .line 496
    :cond_28
    move/from16 v17, v2

    .line 497
    .line 498
    move/from16 v16, v7

    .line 499
    .line 500
    sget-object v12, LK3/a;->e:LUf/l0;

    .line 501
    .line 502
    :cond_29
    :goto_d
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 503
    .line 504
    sget-object v7, LK3/a;->h:LUf/G;

    .line 505
    .line 506
    const-string v10, "android.hardware.type.automotive"

    .line 507
    .line 508
    if-lt v2, v6, :cond_30

    .line 509
    .line 510
    invoke-static/range {p0 .. p0}, LC3/d0;->L(Landroid/content/Context;)Z

    .line 511
    .line 512
    .line 513
    move-result v2

    .line 514
    if-nez v2, :cond_2a

    .line 515
    .line 516
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 517
    .line 518
    .line 519
    move-result-object v2

    .line 520
    invoke-virtual {v2, v10}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 521
    .line 522
    .line 523
    move-result v2

    .line 524
    if-eqz v2, :cond_30

    .line 525
    .line 526
    :cond_2a
    invoke-virtual/range {p2 .. p2}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    invoke-static {v5, v0}, LA1/g;->a(Landroid/media/AudioManager;Landroid/media/AudioAttributes;)Ljava/util/List;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    new-instance v2, LK3/a;

    .line 535
    .line 536
    new-instance v5, Ljava/util/HashMap;

    .line 537
    .line 538
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 539
    .line 540
    .line 541
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    new-instance v6, Ljava/util/HashSet;

    .line 546
    .line 547
    filled-new-array {v9}, [I

    .line 548
    .line 549
    .line 550
    move-result-object v8

    .line 551
    invoke-static {v8}, LYf/b;->h1([I)Ljava/util/List;

    .line 552
    .line 553
    .line 554
    move-result-object v8

    .line 555
    invoke-direct {v6, v8}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v5, v3, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move/from16 v3, v16

    .line 562
    .line 563
    :goto_e
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 564
    .line 565
    .line 566
    move-result v6

    .line 567
    if-ge v3, v6, :cond_2e

    .line 568
    .line 569
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v6

    .line 573
    invoke-static {v6}, LJ3/f0;->a(Ljava/lang/Object;)Landroid/media/AudioProfile;

    .line 574
    .line 575
    .line 576
    move-result-object v6

    .line 577
    invoke-static {v6}, LC3/C;->a(Landroid/media/AudioProfile;)I

    .line 578
    .line 579
    .line 580
    move-result v8

    .line 581
    if-ne v8, v4, :cond_2b

    .line 582
    .line 583
    goto :goto_f

    .line 584
    :cond_2b
    invoke-static {v6}, LC3/D;->a(Landroid/media/AudioProfile;)I

    .line 585
    .line 586
    .line 587
    move-result v8

    .line 588
    invoke-static {v8}, LC3/d0;->I(I)Z

    .line 589
    .line 590
    .line 591
    move-result v9

    .line 592
    if-nez v9, :cond_2c

    .line 593
    .line 594
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 595
    .line 596
    .line 597
    move-result-object v9

    .line 598
    invoke-virtual {v7, v9}, LUf/G;->containsKey(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v9

    .line 602
    if-nez v9, :cond_2c

    .line 603
    .line 604
    goto :goto_f

    .line 605
    :cond_2c
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 606
    .line 607
    .line 608
    move-result-object v9

    .line 609
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result v9

    .line 613
    if-eqz v9, :cond_2d

    .line 614
    .line 615
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 616
    .line 617
    .line 618
    move-result-object v8

    .line 619
    invoke-virtual {v5, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v8

    .line 623
    check-cast v8, Ljava/util/Set;

    .line 624
    .line 625
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 626
    .line 627
    .line 628
    check-cast v8, Ljava/util/Set;

    .line 629
    .line 630
    invoke-static {v6}, LJ3/g0;->c(Landroid/media/AudioProfile;)[I

    .line 631
    .line 632
    .line 633
    move-result-object v6

    .line 634
    invoke-static {v6}, LYf/b;->h1([I)Ljava/util/List;

    .line 635
    .line 636
    .line 637
    move-result-object v6

    .line 638
    invoke-interface {v8, v6}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 639
    .line 640
    .line 641
    goto :goto_f

    .line 642
    :cond_2d
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 643
    .line 644
    .line 645
    move-result-object v8

    .line 646
    new-instance v9, Ljava/util/HashSet;

    .line 647
    .line 648
    invoke-static {v6}, LJ3/g0;->c(Landroid/media/AudioProfile;)[I

    .line 649
    .line 650
    .line 651
    move-result-object v6

    .line 652
    invoke-static {v6}, LYf/b;->h1([I)Ljava/util/List;

    .line 653
    .line 654
    .line 655
    move-result-object v6

    .line 656
    invoke-direct {v9, v6}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    :goto_f
    add-int/2addr v3, v4

    .line 663
    goto :goto_e

    .line 664
    :cond_2e
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 665
    .line 666
    new-instance v0, LUf/E$a;

    .line 667
    .line 668
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 669
    .line 670
    .line 671
    invoke-virtual {v5}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 672
    .line 673
    .line 674
    move-result-object v3

    .line 675
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 676
    .line 677
    .line 678
    move-result-object v3

    .line 679
    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 680
    .line 681
    .line 682
    move-result v4

    .line 683
    if-eqz v4, :cond_2f

    .line 684
    .line 685
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    move-result-object v4

    .line 689
    check-cast v4, Ljava/util/Map$Entry;

    .line 690
    .line 691
    new-instance v5, LK3/a$a;

    .line 692
    .line 693
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v6

    .line 697
    check-cast v6, Ljava/lang/Integer;

    .line 698
    .line 699
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 700
    .line 701
    .line 702
    move-result v6

    .line 703
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 704
    .line 705
    .line 706
    move-result-object v4

    .line 707
    check-cast v4, Ljava/util/Set;

    .line 708
    .line 709
    invoke-direct {v5, v6, v4}, LK3/a$a;-><init>(ILjava/util/Set;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v0, v5}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 713
    .line 714
    .line 715
    goto :goto_10

    .line 716
    :cond_2f
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 717
    .line 718
    .line 719
    move-result-object v0

    .line 720
    invoke-direct {v2, v0, v12, v1}, LK3/a;-><init>(LUf/l0;LUf/E;LUf/E;)V

    .line 721
    .line 722
    .line 723
    return-object v2

    .line 724
    :cond_30
    if-nez v8, :cond_31

    .line 725
    .line 726
    invoke-virtual {v5, v3}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 727
    .line 728
    .line 729
    move-result-object v2

    .line 730
    goto :goto_11

    .line 731
    :cond_31
    new-array v2, v4, [Landroid/media/AudioDeviceInfo;

    .line 732
    .line 733
    aput-object v8, v2, v16

    .line 734
    .line 735
    :goto_11
    array-length v5, v2

    .line 736
    move/from16 v6, v16

    .line 737
    .line 738
    :goto_12
    if-ge v6, v5, :cond_33

    .line 739
    .line 740
    aget-object v8, v2, v6

    .line 741
    .line 742
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 743
    .line 744
    .line 745
    move-result v8

    .line 746
    invoke-static {v8}, LK3/O;->a(I)Z

    .line 747
    .line 748
    .line 749
    move-result v8

    .line 750
    if-eqz v8, :cond_32

    .line 751
    .line 752
    new-instance v0, LK3/a;

    .line 753
    .line 754
    sget-object v2, LK3/a$a;->d:LK3/a$a;

    .line 755
    .line 756
    invoke-static {v2}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 757
    .line 758
    .line 759
    move-result-object v2

    .line 760
    invoke-direct {v0, v2, v12, v1}, LK3/a;-><init>(LUf/l0;LUf/E;LUf/E;)V

    .line 761
    .line 762
    .line 763
    return-object v0

    .line 764
    :cond_32
    add-int/2addr v6, v4

    .line 765
    goto :goto_12

    .line 766
    :cond_33
    new-instance v2, LUf/L$a;

    .line 767
    .line 768
    move/from16 v5, v17

    .line 769
    .line 770
    invoke-direct {v2, v5}, LUf/C$a;-><init>(I)V

    .line 771
    .line 772
    .line 773
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 774
    .line 775
    .line 776
    move-result-object v5

    .line 777
    invoke-virtual {v2, v5}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 778
    .line 779
    .line 780
    invoke-static/range {p0 .. p0}, LC3/d0;->L(Landroid/content/Context;)Z

    .line 781
    .line 782
    .line 783
    move-result v5

    .line 784
    if-nez v5, :cond_3a

    .line 785
    .line 786
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 787
    .line 788
    .line 789
    move-result-object v5

    .line 790
    invoke-virtual {v5, v10}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 791
    .line 792
    .line 793
    move-result v5

    .line 794
    if-eqz v5, :cond_34

    .line 795
    .line 796
    goto/16 :goto_14

    .line 797
    .line 798
    :cond_34
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 799
    .line 800
    .line 801
    move-result-object v3

    .line 802
    const-string v5, "use_external_surround_sound_flag"

    .line 803
    .line 804
    move/from16 v6, v16

    .line 805
    .line 806
    invoke-static {v3, v5, v6}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 807
    .line 808
    .line 809
    move-result v5

    .line 810
    if-ne v5, v4, :cond_35

    .line 811
    .line 812
    move v6, v4

    .line 813
    goto :goto_13

    .line 814
    :cond_35
    const/4 v6, 0x0

    .line 815
    :goto_13
    if-nez v6, :cond_36

    .line 816
    .line 817
    sget-object v5, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 818
    .line 819
    const-string v7, "Amazon"

    .line 820
    .line 821
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 822
    .line 823
    .line 824
    move-result v7

    .line 825
    if-nez v7, :cond_36

    .line 826
    .line 827
    const-string v7, "Xiaomi"

    .line 828
    .line 829
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 830
    .line 831
    .line 832
    move-result v5

    .line 833
    if-eqz v5, :cond_37

    .line 834
    .line 835
    :cond_36
    const-string v5, "external_surround_sound_enabled"

    .line 836
    .line 837
    const/4 v7, 0x0

    .line 838
    invoke-static {v3, v5, v7}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 839
    .line 840
    .line 841
    move-result v3

    .line 842
    if-ne v3, v4, :cond_37

    .line 843
    .line 844
    sget-object v3, LK3/a;->g:LUf/l0;

    .line 845
    .line 846
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 847
    .line 848
    .line 849
    invoke-virtual {v2, v3}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 850
    .line 851
    .line 852
    :cond_37
    if-eqz v0, :cond_39

    .line 853
    .line 854
    if-nez v6, :cond_39

    .line 855
    .line 856
    const-string v3, "android.media.extra.AUDIO_PLUG_STATE"

    .line 857
    .line 858
    const/4 v6, 0x0

    .line 859
    invoke-virtual {v0, v3, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 860
    .line 861
    .line 862
    move-result v3

    .line 863
    if-ne v3, v4, :cond_39

    .line 864
    .line 865
    const-string v3, "android.media.extra.ENCODINGS"

    .line 866
    .line 867
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getIntArrayExtra(Ljava/lang/String;)[I

    .line 868
    .line 869
    .line 870
    move-result-object v3

    .line 871
    if-eqz v3, :cond_38

    .line 872
    .line 873
    invoke-static {v3}, LYf/b;->h1([I)Ljava/util/List;

    .line 874
    .line 875
    .line 876
    move-result-object v3

    .line 877
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 878
    .line 879
    .line 880
    invoke-virtual {v2, v3}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 881
    .line 882
    .line 883
    :cond_38
    new-instance v3, LK3/a;

    .line 884
    .line 885
    invoke-virtual {v2}, LUf/L$a;->h()LUf/L;

    .line 886
    .line 887
    .line 888
    move-result-object v2

    .line 889
    invoke-static {v2}, LYf/b;->n1(Ljava/util/Collection;)[I

    .line 890
    .line 891
    .line 892
    move-result-object v2

    .line 893
    const-string v4, "android.media.extra.MAX_CHANNEL_COUNT"

    .line 894
    .line 895
    const/16 v5, 0xa

    .line 896
    .line 897
    invoke-virtual {v0, v4, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 898
    .line 899
    .line 900
    move-result v0

    .line 901
    invoke-static {v0, v2}, LK3/a;->a(I[I)LUf/l0;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    invoke-direct {v3, v0, v12, v1}, LK3/a;-><init>(LUf/l0;LUf/E;LUf/E;)V

    .line 906
    .line 907
    .line 908
    return-object v3

    .line 909
    :cond_39
    const/16 v5, 0xa

    .line 910
    .line 911
    new-instance v0, LK3/a;

    .line 912
    .line 913
    invoke-virtual {v2}, LUf/L$a;->h()LUf/L;

    .line 914
    .line 915
    .line 916
    move-result-object v2

    .line 917
    invoke-static {v2}, LYf/b;->n1(Ljava/util/Collection;)[I

    .line 918
    .line 919
    .line 920
    move-result-object v2

    .line 921
    invoke-static {v5, v2}, LK3/a;->a(I[I)LUf/l0;

    .line 922
    .line 923
    .line 924
    move-result-object v2

    .line 925
    invoke-direct {v0, v2, v12, v1}, LK3/a;-><init>(LUf/l0;LUf/E;LUf/E;)V

    .line 926
    .line 927
    .line 928
    return-object v0

    .line 929
    :cond_3a
    :goto_14
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 930
    .line 931
    new-instance v0, LUf/E$a;

    .line 932
    .line 933
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v7}, LUf/G;->h()LUf/L;

    .line 937
    .line 938
    .line 939
    move-result-object v4

    .line 940
    invoke-virtual {v4}, LUf/C;->r()LUf/z0;

    .line 941
    .line 942
    .line 943
    move-result-object v4

    .line 944
    :cond_3b
    :goto_15
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 945
    .line 946
    .line 947
    move-result v5

    .line 948
    if-eqz v5, :cond_3d

    .line 949
    .line 950
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 951
    .line 952
    .line 953
    move-result-object v5

    .line 954
    check-cast v5, Ljava/lang/Integer;

    .line 955
    .line 956
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 957
    .line 958
    .line 959
    move-result v6

    .line 960
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 961
    .line 962
    invoke-static {v6}, LC3/d0;->q(I)I

    .line 963
    .line 964
    .line 965
    move-result v8

    .line 966
    if-ge v7, v8, :cond_3c

    .line 967
    .line 968
    goto :goto_15

    .line 969
    :cond_3c
    new-instance v7, Landroid/media/AudioFormat$Builder;

    .line 970
    .line 971
    invoke-direct {v7}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 972
    .line 973
    .line 974
    invoke-virtual {v7, v9}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 975
    .line 976
    .line 977
    move-result-object v7

    .line 978
    invoke-virtual {v7, v6}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 979
    .line 980
    .line 981
    move-result-object v6

    .line 982
    const v7, 0xbb80

    .line 983
    .line 984
    .line 985
    invoke-virtual {v6, v7}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 986
    .line 987
    .line 988
    move-result-object v6

    .line 989
    invoke-virtual {v6}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 990
    .line 991
    .line 992
    move-result-object v6

    .line 993
    invoke-virtual/range {p2 .. p2}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 994
    .line 995
    .line 996
    move-result-object v7

    .line 997
    invoke-static {v6, v7}, Landroid/media/AudioTrack;->isDirectPlaybackSupported(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 998
    .line 999
    .line 1000
    move-result v6

    .line 1001
    if-eqz v6, :cond_3b

    .line 1002
    .line 1003
    invoke-virtual {v0, v5}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 1004
    .line 1005
    .line 1006
    goto :goto_15

    .line 1007
    :cond_3d
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v3

    .line 1011
    invoke-virtual {v0, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 1012
    .line 1013
    .line 1014
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v0

    .line 1018
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1019
    .line 1020
    .line 1021
    invoke-virtual {v2, v0}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 1022
    .line 1023
    .line 1024
    new-instance v0, LK3/a;

    .line 1025
    .line 1026
    invoke-virtual {v2}, LUf/L$a;->h()LUf/L;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v2

    .line 1030
    invoke-static {v2}, LYf/b;->n1(Ljava/util/Collection;)[I

    .line 1031
    .line 1032
    .line 1033
    move-result-object v2

    .line 1034
    const/16 v5, 0xa

    .line 1035
    .line 1036
    invoke-static {v5, v2}, LK3/a;->a(I[I)LUf/l0;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v2

    .line 1040
    invoke-direct {v0, v2, v12, v1}, LK3/a;-><init>(LUf/l0;LUf/E;LUf/E;)V

    .line 1041
    .line 1042
    .line 1043
    return-object v0
.end method


# virtual methods
.method public final c(Lz3/r;Lz3/f;)Landroid/util/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/r;",
            "Lz3/f;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Lz3/r;->k:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0, v1}, Lz3/A;->c(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, LK3/a;->h:LUf/G;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, LUf/G;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    return-object v2

    .line 26
    :cond_0
    const/16 v1, 0x12

    .line 27
    .line 28
    iget-object p0, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 29
    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    invoke-static {p0, v1}, LC3/d0;->l(Landroid/util/SparseArray;I)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    const/4 v0, 0x6

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/16 v3, 0x8

    .line 41
    .line 42
    if-ne v0, v3, :cond_2

    .line 43
    .line 44
    invoke-static {p0, v3}, LC3/d0;->l(Landroid/util/SparseArray;I)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    :cond_2
    const/16 v3, 0x1e

    .line 51
    .line 52
    if-ne v0, v3, :cond_4

    .line 53
    .line 54
    invoke-static {p0, v3}, LC3/d0;->l(Landroid/util/SparseArray;I)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_4

    .line 59
    .line 60
    :cond_3
    const/4 v0, 0x7

    .line 61
    :cond_4
    :goto_0
    invoke-static {p0, v0}, LC3/d0;->l(Landroid/util/SparseArray;I)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_5

    .line 66
    .line 67
    return-object v2

    .line 68
    :cond_5
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, LK3/a$a;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    const/16 v4, 0xa

    .line 79
    .line 80
    const/4 v5, -0x1

    .line 81
    iget v6, p0, LK3/a$a;->b:I

    .line 82
    .line 83
    iget-object v7, p0, LK3/a$a;->c:LUf/L;

    .line 84
    .line 85
    iget v8, p1, Lz3/r;->G:I

    .line 86
    .line 87
    if-eq v8, v5, :cond_b

    .line 88
    .line 89
    if-ne v0, v1, :cond_6

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_6
    iget-object p0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 93
    .line 94
    const-string p1, "audio/vnd.dts.uhd;profile=p2"

    .line 95
    .line 96
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-eqz p0, :cond_7

    .line 101
    .line 102
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 103
    .line 104
    const/16 p1, 0x21

    .line 105
    .line 106
    if-ge p0, p1, :cond_7

    .line 107
    .line 108
    if-le v8, v4, :cond_11

    .line 109
    .line 110
    return-object v2

    .line 111
    :cond_7
    if-nez v7, :cond_8

    .line 112
    .line 113
    if-gt v8, v6, :cond_a

    .line 114
    .line 115
    const/4 v3, 0x1

    .line 116
    goto :goto_1

    .line 117
    :cond_8
    invoke-static {v8}, LC3/d0;->r(I)I

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-nez p0, :cond_9

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {v7, p0}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    :cond_a
    :goto_1
    if-nez v3, :cond_11

    .line 133
    .line 134
    return-object v2

    .line 135
    :cond_b
    :goto_2
    iget p1, p1, Lz3/r;->H:I

    .line 136
    .line 137
    if-eq p1, v5, :cond_c

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_c
    const p1, 0xbb80

    .line 141
    .line 142
    .line 143
    :goto_3
    if-eqz v7, :cond_d

    .line 144
    .line 145
    move v3, v6

    .line 146
    goto :goto_6

    .line 147
    :cond_d
    :goto_4
    if-lez v4, :cond_10

    .line 148
    .line 149
    invoke-static {v4}, LC3/d0;->r(I)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_e

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_e
    new-instance v5, Landroid/media/AudioFormat$Builder;

    .line 157
    .line 158
    invoke-direct {v5}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 159
    .line 160
    .line 161
    iget v6, p0, LK3/a$a;->a:I

    .line 162
    .line 163
    invoke-virtual {v5, v6}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    invoke-virtual {v5, p1}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    invoke-virtual {v5, v1}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {v1}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {p2}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    invoke-static {v1, v5}, Landroid/media/AudioTrack;->isDirectPlaybackSupported(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_f

    .line 188
    .line 189
    move v3, v4

    .line 190
    goto :goto_6

    .line 191
    :cond_f
    :goto_5
    add-int/lit8 v4, v4, -0x1

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_10
    :goto_6
    move v8, v3

    .line 195
    :cond_11
    invoke-static {v8}, LC3/d0;->r(I)I

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    if-nez p0, :cond_12

    .line 200
    .line 201
    return-object v2

    .line 202
    :cond_12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    invoke-static {p1, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_3

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, LK3/a;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_1
    check-cast p1, LK3/a;

    .line 14
    .line 15
    iget-object v1, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 16
    .line 17
    iget-object v3, p1, LK3/a;->a:Landroid/util/SparseArray;

    .line 18
    .line 19
    sget v4, LC3/d0;->a:I

    .line 20
    .line 21
    if-nez v1, :cond_4

    .line 22
    .line 23
    if-nez v3, :cond_3

    .line 24
    .line 25
    :cond_2
    move v1, v0

    .line 26
    goto :goto_2

    .line 27
    :cond_3
    :goto_0
    move v1, v2

    .line 28
    goto :goto_2

    .line 29
    :cond_4
    if-nez v3, :cond_5

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_5
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 v5, 0x1f

    .line 35
    .line 36
    if-lt v4, v5, :cond_6

    .line 37
    .line 38
    invoke-static {v1, v3}, LC3/W;->c(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_2

    .line 43
    :cond_6
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eq v4, v5, :cond_7

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_7
    move v5, v2

    .line 55
    :goto_1
    if-ge v5, v4, :cond_2

    .line 56
    .line 57
    invoke-virtual {v1, v5}, Landroid/util/SparseArray;->keyAt(I)I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    invoke-virtual {v1, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v3, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-static {v7, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_8

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_8
    add-int/2addr v5, v0

    .line 77
    goto :goto_1

    .line 78
    :goto_2
    if-eqz v1, :cond_9

    .line 79
    .line 80
    iget v1, p0, LK3/a;->b:I

    .line 81
    .line 82
    iget v3, p1, LK3/a;->b:I

    .line 83
    .line 84
    if-ne v1, v3, :cond_9

    .line 85
    .line 86
    iget-object v1, p0, LK3/a;->c:LUf/E;

    .line 87
    .line 88
    iget-object v3, p1, LK3/a;->c:LUf/E;

    .line 89
    .line 90
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_9

    .line 95
    .line 96
    iget-object p0, p0, LK3/a;->d:LUf/E;

    .line 97
    .line 98
    iget-object p1, p1, LK3/a;->d:LUf/E;

    .line 99
    .line 100
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-eqz p0, :cond_9

    .line 105
    .line 106
    :goto_3
    return v0

    .line 107
    :cond_9
    :goto_4
    return v2
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    iget v0, p0, LK3/a;->b:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    mul-int/2addr v0, v1

    .line 6
    iget-object v2, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 7
    .line 8
    sget v3, LC3/d0;->a:I

    .line 9
    .line 10
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    if-lt v3, v1, :cond_0

    .line 13
    .line 14
    invoke-static {v2}, LA1/k;->a(Landroid/util/SparseArray;)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/16 v3, 0x11

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_0
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-ge v4, v5, :cond_1

    .line 27
    .line 28
    mul-int/2addr v3, v1

    .line 29
    invoke-virtual {v2, v4}, Landroid/util/SparseArray;->keyAt(I)I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    add-int/2addr v5, v3

    .line 34
    mul-int/2addr v5, v1

    .line 35
    invoke-virtual {v2, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    add-int/2addr v3, v5

    .line 44
    add-int/lit8 v4, v4, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move v2, v3

    .line 48
    :goto_1
    add-int/2addr v0, v2

    .line 49
    mul-int/2addr v0, v1

    .line 50
    iget-object v2, p0, LK3/a;->c:LUf/E;

    .line 51
    .line 52
    invoke-static {v2}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    add-int/2addr v2, v0

    .line 57
    mul-int/2addr v2, v1

    .line 58
    iget-object p0, p0, LK3/a;->d:LUf/E;

    .line 59
    .line 60
    invoke-static {p0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    add-int/2addr p0, v2

    .line 65
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AudioCapabilities[maxChannelCount="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, LK3/a;->b:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", audioProfiles="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LK3/a;->a:Landroid/util/SparseArray;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", speakerLayoutChannelMasks="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, LK3/a;->c:LUf/E;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", spatializerChannelMasks="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, LK3/a;->d:LUf/E;

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, "]"

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method
