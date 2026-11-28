.class public final synthetic Lcom/apple/android/music/mli/f$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mli/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mli/f;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/mli/f$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mli/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mli/f$a;->a:Lcom/apple/android/music/mli/f$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mli.MLIPayload"

    .line 11
    .line 12
    const/4 v3, 0x7

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "actionType"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "sessionID"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    const-string v0, "replyIdentifier"

    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    const-string v0, "reason"

    .line 33
    .line 34
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    const-string v0, "state"

    .line 38
    .line 39
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    const-string v0, "client_id"

    .line 43
    .line 44
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    const-string v0, "scope"

    .line 48
    .line 49
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    sput-object v1, Lcom/apple/android/music/mli/f$a;->descriptor:Ldk/e;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    sget-object v0, Lcom/apple/android/music/mli/f;->h:[Lbk/c;

    .line 3
    .line 4
    aget-object v0, v0, p0

    .line 5
    .line 6
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 11
    .line 12
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    sget-object v4, Lfk/J;->a:Lfk/J;

    .line 21
    .line 22
    invoke-static {v4}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v7, 0x7

    .line 39
    new-array v7, v7, [Lbk/c;

    .line 40
    .line 41
    aput-object v0, v7, p0

    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    aput-object v2, v7, p0

    .line 45
    .line 46
    const/4 p0, 0x2

    .line 47
    aput-object v3, v7, p0

    .line 48
    .line 49
    const/4 p0, 0x3

    .line 50
    aput-object v4, v7, p0

    .line 51
    .line 52
    const/4 p0, 0x4

    .line 53
    aput-object v5, v7, p0

    .line 54
    .line 55
    const/4 p0, 0x5

    .line 56
    aput-object v6, v7, p0

    .line 57
    .line 58
    const/4 p0, 0x6

    .line 59
    aput-object v1, v7, p0

    .line 60
    .line 61
    return-object v7
.end method

.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "decoder"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/mli/f$a;->descriptor:Ldk/e;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v2, Lcom/apple/android/music/mli/f;->h:[Lbk/c;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    move v6, v3

    .line 19
    move v7, v4

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v12, 0x0

    .line 25
    const/4 v13, 0x0

    .line 26
    const/4 v14, 0x0

    .line 27
    :goto_0
    if-eqz v6, :cond_0

    .line 28
    .line 29
    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    .line 30
    .line 31
    .line 32
    move-result v15

    .line 33
    packed-switch v15, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    new-instance v0, Lbk/k;

    .line 37
    .line 38
    invoke-direct {v0, v15}, Lbk/k;-><init>(I)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :pswitch_0
    sget-object v15, Lfk/o0;->a:Lfk/o0;

    .line 43
    .line 44
    const/4 v5, 0x6

    .line 45
    invoke-interface {v0, v1, v5, v15, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    move-object v14, v5

    .line 50
    check-cast v14, Ljava/lang/String;

    .line 51
    .line 52
    or-int/lit8 v7, v7, 0x40

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_1
    sget-object v5, Lfk/o0;->a:Lfk/o0;

    .line 56
    .line 57
    const/4 v15, 0x5

    .line 58
    invoke-interface {v0, v1, v15, v5, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    move-object v13, v5

    .line 63
    check-cast v13, Ljava/lang/String;

    .line 64
    .line 65
    or-int/lit8 v7, v7, 0x20

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_2
    sget-object v5, Lfk/o0;->a:Lfk/o0;

    .line 69
    .line 70
    const/4 v15, 0x4

    .line 71
    invoke-interface {v0, v1, v15, v5, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    move-object v12, v5

    .line 76
    check-cast v12, Ljava/lang/String;

    .line 77
    .line 78
    or-int/lit8 v7, v7, 0x10

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :pswitch_3
    sget-object v5, Lfk/J;->a:Lfk/J;

    .line 82
    .line 83
    const/4 v15, 0x3

    .line 84
    invoke-interface {v0, v1, v15, v5, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    move-object v11, v5

    .line 89
    check-cast v11, Ljava/lang/Integer;

    .line 90
    .line 91
    or-int/lit8 v7, v7, 0x8

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_4
    sget-object v5, Lfk/o0;->a:Lfk/o0;

    .line 95
    .line 96
    const/4 v15, 0x2

    .line 97
    invoke-interface {v0, v1, v15, v5, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    move-object v10, v5

    .line 102
    check-cast v10, Ljava/lang/String;

    .line 103
    .line 104
    or-int/lit8 v7, v7, 0x4

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :pswitch_5
    sget-object v5, Lfk/o0;->a:Lfk/o0;

    .line 108
    .line 109
    invoke-interface {v0, v1, v3, v5, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    move-object v9, v5

    .line 114
    check-cast v9, Ljava/lang/String;

    .line 115
    .line 116
    or-int/lit8 v7, v7, 0x2

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :pswitch_6
    aget-object v5, v2, v4

    .line 120
    .line 121
    invoke-interface {v0, v1, v4, v5, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    move-object v8, v5

    .line 126
    check-cast v8, Lcom/apple/android/music/mli/f$b;

    .line 127
    .line 128
    or-int/lit8 v7, v7, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :pswitch_7
    move v6, v4

    .line 132
    goto :goto_0

    .line 133
    :cond_0
    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    .line 134
    .line 135
    .line 136
    new-instance v0, Lcom/apple/android/music/mli/f;

    .line 137
    .line 138
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 139
    .line 140
    .line 141
    and-int/lit8 v1, v7, 0x1

    .line 142
    .line 143
    if-nez v1, :cond_1

    .line 144
    .line 145
    const/4 v1, 0x0

    .line 146
    iput-object v1, v0, Lcom/apple/android/music/mli/f;->a:Lcom/apple/android/music/mli/f$b;

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_1
    const/4 v1, 0x0

    .line 150
    iput-object v8, v0, Lcom/apple/android/music/mli/f;->a:Lcom/apple/android/music/mli/f$b;

    .line 151
    .line 152
    :goto_1
    and-int/lit8 v2, v7, 0x2

    .line 153
    .line 154
    if-nez v2, :cond_2

    .line 155
    .line 156
    iput-object v1, v0, Lcom/apple/android/music/mli/f;->b:Ljava/lang/String;

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_2
    iput-object v9, v0, Lcom/apple/android/music/mli/f;->b:Ljava/lang/String;

    .line 160
    .line 161
    :goto_2
    and-int/lit8 v2, v7, 0x4

    .line 162
    .line 163
    if-nez v2, :cond_3

    .line 164
    .line 165
    iput-object v1, v0, Lcom/apple/android/music/mli/f;->c:Ljava/lang/String;

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_3
    iput-object v10, v0, Lcom/apple/android/music/mli/f;->c:Ljava/lang/String;

    .line 169
    .line 170
    :goto_3
    and-int/lit8 v2, v7, 0x8

    .line 171
    .line 172
    if-nez v2, :cond_4

    .line 173
    .line 174
    iput-object v1, v0, Lcom/apple/android/music/mli/f;->d:Ljava/lang/Integer;

    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_4
    iput-object v11, v0, Lcom/apple/android/music/mli/f;->d:Ljava/lang/Integer;

    .line 178
    .line 179
    :goto_4
    and-int/lit8 v2, v7, 0x10

    .line 180
    .line 181
    if-nez v2, :cond_5

    .line 182
    .line 183
    iput-object v1, v0, Lcom/apple/android/music/mli/f;->e:Ljava/lang/String;

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_5
    iput-object v12, v0, Lcom/apple/android/music/mli/f;->e:Ljava/lang/String;

    .line 187
    .line 188
    :goto_5
    and-int/lit8 v2, v7, 0x20

    .line 189
    .line 190
    if-nez v2, :cond_6

    .line 191
    .line 192
    iput-object v1, v0, Lcom/apple/android/music/mli/f;->f:Ljava/lang/String;

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_6
    iput-object v13, v0, Lcom/apple/android/music/mli/f;->f:Ljava/lang/String;

    .line 196
    .line 197
    :goto_6
    and-int/lit8 v2, v7, 0x40

    .line 198
    .line 199
    if-nez v2, :cond_7

    .line 200
    .line 201
    iput-object v1, v0, Lcom/apple/android/music/mli/f;->g:Ljava/lang/String;

    .line 202
    .line 203
    return-object v0

    .line 204
    :cond_7
    iput-object v14, v0, Lcom/apple/android/music/mli/f;->g:Ljava/lang/String;

    .line 205
    .line 206
    return-object v0

    .line 207
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mli/f$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lcom/apple/android/music/mli/f;

    .line 2
    .line 3
    const-string p0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "value"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/mli/f$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/apple/android/music/mli/f;->Companion:Lcom/apple/android/music/mli/f$c;

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v1, p2, Lcom/apple/android/music/mli/f;->a:Lcom/apple/android/music/mli/f$b;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    if-eqz v1, :cond_1

    .line 31
    .line 32
    :goto_0
    sget-object v0, Lcom/apple/android/music/mli/f;->h:[Lbk/c;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    aget-object v0, v0, v2

    .line 36
    .line 37
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v1, p2, Lcom/apple/android/music/mli/f;->b:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    if-eqz v1, :cond_3

    .line 50
    .line 51
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iget-object v1, p2, Lcom/apple/android/music/mli/f;->c:Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    if-eqz v1, :cond_5

    .line 67
    .line 68
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 69
    .line 70
    const/4 v2, 0x2

    .line 71
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_5
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iget-object v1, p2, Lcom/apple/android/music/mli/f;->d:Ljava/lang/Integer;

    .line 79
    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_6
    if-eqz v1, :cond_7

    .line 84
    .line 85
    :goto_3
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 86
    .line 87
    const/4 v2, 0x3

    .line 88
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_7
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iget-object v1, p2, Lcom/apple/android/music/mli/f;->e:Ljava/lang/String;

    .line 96
    .line 97
    if-eqz v0, :cond_8

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_8
    if-eqz v1, :cond_9

    .line 101
    .line 102
    :goto_4
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 103
    .line 104
    const/4 v2, 0x4

    .line 105
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_9
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    iget-object v1, p2, Lcom/apple/android/music/mli/f;->f:Ljava/lang/String;

    .line 113
    .line 114
    if-eqz v0, :cond_a

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_a
    if-eqz v1, :cond_b

    .line 118
    .line 119
    :goto_5
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 120
    .line 121
    const/4 v2, 0x5

    .line 122
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_b
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    iget-object p2, p2, Lcom/apple/android/music/mli/f;->g:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v0, :cond_c

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_c
    if-eqz p2, :cond_d

    .line 135
    .line 136
    :goto_6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 137
    .line 138
    const/4 v1, 0x6

    .line 139
    invoke-interface {p1, p0, v1, v0, p2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_d
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method
