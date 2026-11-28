.class public final Lk8/R1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Loi/p;Ljava/lang/String;Loi/q;Loi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/p<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/R1;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/R1;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lk8/R1;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lk8/R1;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/R1;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/R1;->f:Loi/p;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/R1;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/R1;->h:Loi/q;

    .line 19
    .line 20
    iput-object p9, p0, Lk8/R1;->j:Loi/q;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$item"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_6

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lk8/R1;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iget v1, v0, Lk8/R1;->c:I

    .line 49
    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    sget-object v4, LW8/c;->d:LW8/c;

    .line 53
    .line 54
    :goto_1
    move-object v6, v4

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/4 v4, 0x1

    .line 57
    if-ne v1, v4, :cond_3

    .line 58
    .line 59
    sget-object v4, LW8/c;->b:LW8/c;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    sget-object v4, LW8/c;->b:LW8/c;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :goto_2
    const v4, -0x3c06095f    # -499.9268f

    .line 66
    .line 67
    .line 68
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 72
    .line 73
    iget-object v5, v0, Lk8/R1;->e:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v5, :cond_7

    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-nez v7, :cond_4

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    const v7, -0x3c0601f4    # -499.98474f

    .line 85
    .line 86
    .line 87
    invoke-interface {v2, v7}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    iget-object v7, v0, Lk8/R1;->f:Loi/p;

    .line 91
    .line 92
    invoke-interface {v2, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    iget-object v9, v0, Lk8/R1;->g:Ljava/lang/String;

    .line 97
    .line 98
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    or-int/2addr v8, v10

    .line 103
    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    or-int/2addr v8, v10

    .line 108
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    if-nez v8, :cond_5

    .line 113
    .line 114
    if-ne v10, v4, :cond_6

    .line 115
    .line 116
    :cond_5
    new-instance v10, Lb0/P1;

    .line 117
    .line 118
    const/4 v8, 0x2

    .line 119
    invoke-direct {v10, v7, v9, v5, v8}, Lb0/P1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v2, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_6
    check-cast v10, Loi/a;

    .line 126
    .line 127
    invoke-interface {v2}, Lz0/n;->J()V

    .line 128
    .line 129
    .line 130
    :goto_3
    move-object v13, v10

    .line 131
    goto :goto_5

    .line 132
    :cond_7
    :goto_4
    const/4 v10, 0x0

    .line 133
    goto :goto_3

    .line 134
    :goto_5
    invoke-interface {v2}, Lz0/n;->J()V

    .line 135
    .line 136
    .line 137
    const v5, -0x3c05e732

    .line 138
    .line 139
    .line 140
    invoke-interface {v2, v5}, Lz0/n;->P(I)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v2, v1}, Lz0/n;->e(I)Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    iget-object v7, v0, Lk8/R1;->h:Loi/q;

    .line 148
    .line 149
    invoke-interface {v2, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    or-int/2addr v5, v8

    .line 154
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    if-nez v5, :cond_8

    .line 159
    .line 160
    if-ne v8, v4, :cond_9

    .line 161
    .line 162
    :cond_8
    new-instance v8, Lk8/Q1;

    .line 163
    .line 164
    invoke-direct {v8, v7, v1}, Lk8/Q1;-><init>(Loi/q;I)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :cond_9
    move-object v14, v8

    .line 171
    check-cast v14, Loi/q;

    .line 172
    .line 173
    invoke-interface {v2}, Lz0/n;->J()V

    .line 174
    .line 175
    .line 176
    const v1, -0x3c05acc1

    .line 177
    .line 178
    .line 179
    invoke-interface {v2, v1}, Lz0/n;->P(I)V

    .line 180
    .line 181
    .line 182
    iget-object v1, v0, Lk8/R1;->j:Loi/q;

    .line 183
    .line 184
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    if-nez v5, :cond_a

    .line 193
    .line 194
    if-ne v7, v4, :cond_b

    .line 195
    .line 196
    :cond_a
    new-instance v7, Lb0/R1;

    .line 197
    .line 198
    const/4 v4, 0x2

    .line 199
    invoke-direct {v7, v1, v4}, Lb0/R1;-><init>(Ljava/lang/Object;I)V

    .line 200
    .line 201
    .line 202
    invoke-interface {v2, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_b
    move-object v15, v7

    .line 206
    check-cast v15, Loi/p;

    .line 207
    .line 208
    invoke-interface {v2}, Lz0/n;->J()V

    .line 209
    .line 210
    .line 211
    const/16 v19, 0x0

    .line 212
    .line 213
    const v20, 0x8bcd

    .line 214
    .line 215
    .line 216
    move-object/from16 v17, v2

    .line 217
    .line 218
    const/4 v2, 0x0

    .line 219
    const/4 v4, 0x0

    .line 220
    iget-object v5, v0, Lk8/R1;->b:Ljava/util/List;

    .line 221
    .line 222
    const/4 v7, 0x0

    .line 223
    const/4 v8, 0x0

    .line 224
    const/4 v9, 0x0

    .line 225
    const/4 v10, 0x0

    .line 226
    iget-object v11, v0, Lk8/R1;->d:Ljava/lang/String;

    .line 227
    .line 228
    const/4 v12, 0x0

    .line 229
    const/16 v16, 0x0

    .line 230
    .line 231
    const/16 v18, 0x0

    .line 232
    .line 233
    invoke-static/range {v2 .. v20}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 234
    .line 235
    .line 236
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 237
    .line 238
    return-object v0
.end method
