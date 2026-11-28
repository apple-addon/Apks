.class public final LD1/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final e:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final f:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final g:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final h:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final i:Ljava/lang/Long;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final j:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final k:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final l:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final m:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final n:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final o:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/Long;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p11    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p13    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p14    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p15    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    const-string v6, "driveId"

    invoke-static {p1, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "parentFileId"

    invoke-static {p2, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "name"

    invoke-static {p3, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "type"

    invoke-static {p4, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "checkNameMode"

    invoke-static {p5, v6}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object v1, v0, LD1/a$d;->a:Ljava/lang/String;

    .line 4
    iput-object v2, v0, LD1/a$d;->b:Ljava/lang/String;

    .line 5
    iput-object v3, v0, LD1/a$d;->c:Ljava/lang/String;

    .line 6
    iput-object v4, v0, LD1/a$d;->d:Ljava/lang/String;

    .line 7
    iput-object v5, v0, LD1/a$d;->e:Ljava/lang/String;

    move-object v1, p6

    .line 8
    iput-object v1, v0, LD1/a$d;->f:Ljava/lang/String;

    move-object v1, p7

    .line 9
    iput-object v1, v0, LD1/a$d;->g:Ljava/lang/String;

    move-object v1, p8

    .line 10
    iput-object v1, v0, LD1/a$d;->h:Ljava/lang/String;

    move-object/from16 v1, p9

    .line 11
    iput-object v1, v0, LD1/a$d;->i:Ljava/lang/Long;

    move-object/from16 v1, p10

    .line 12
    iput-object v1, v0, LD1/a$d;->j:Ljava/lang/String;

    move-object/from16 v1, p11

    .line 13
    iput-object v1, v0, LD1/a$d;->k:Ljava/lang/String;

    move-object/from16 v1, p12

    .line 14
    iput-object v1, v0, LD1/a$d;->l:Ljava/lang/String;

    move-object/from16 v1, p13

    .line 15
    iput-object v1, v0, LD1/a$d;->m:Ljava/lang/String;

    move-object/from16 v1, p14

    .line 16
    iput-object v1, v0, LD1/a$d;->n:Ljava/lang/String;

    move-object/from16 v1, p15

    .line 17
    iput-object v1, v0, LD1/a$d;->o:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILzc/w;)V
    .locals 19

    .line 18
    move/from16 v0, p16

    and-int/lit8 v1, v0, 0x20

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v9, v2

    goto :goto_0

    :cond_0
    move-object/from16 v9, p6

    :goto_0
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_1

    move-object v10, v2

    goto :goto_1

    :cond_1
    move-object/from16 v10, p7

    :goto_1
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_2

    move-object v11, v2

    goto :goto_2

    :cond_2
    move-object/from16 v11, p8

    :goto_2
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_3

    move-object v12, v2

    goto :goto_3

    :cond_3
    move-object/from16 v12, p9

    :goto_3
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_4

    move-object v13, v2

    goto :goto_4

    :cond_4
    move-object/from16 v13, p10

    :goto_4
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_5

    move-object v14, v2

    goto :goto_5

    :cond_5
    move-object/from16 v14, p11

    :goto_5
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_6

    move-object v15, v2

    goto :goto_6

    :cond_6
    move-object/from16 v15, p12

    :goto_6
    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_7

    move-object/from16 v16, v2

    goto :goto_7

    :cond_7
    move-object/from16 v16, p13

    :goto_7
    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_8

    move-object/from16 v17, v2

    goto :goto_8

    :cond_8
    move-object/from16 v17, p14

    :goto_8
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_9

    move-object/from16 v18, v2

    goto :goto_9

    :cond_9
    move-object/from16 v18, p15

    :goto_9
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    move-object/from16 v8, p5

    .line 19
    invoke-direct/range {v3 .. v18}, LD1/a$d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "adrive/v1.0/openFile/create"

    .line 2
    .line 3
    return-object v0
.end method

.method public getHttpMethod()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "POST"

    .line 2
    .line 3
    return-object v0
.end method

.method public getRequest()Ljava/util/Map;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "drive_id"

    .line 4
    .line 5
    iget-object v2, v0, LD1/a$d;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v1, v2}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "parent_file_id"

    .line 12
    .line 13
    iget-object v3, v0, LD1/a$d;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v2, v3}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "name"

    .line 20
    .line 21
    iget-object v4, v0, LD1/a$d;->c:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v3, v4}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v4, "type"

    .line 28
    .line 29
    iget-object v5, v0, LD1/a$d;->d:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v4, v5}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const-string v5, "check_name_mode"

    .line 36
    .line 37
    iget-object v6, v0, LD1/a$d;->e:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v5, v6}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const-string v6, "part_info_list"

    .line 44
    .line 45
    iget-object v7, v0, LD1/a$d;->f:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v6, v7}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    const-string v7, "streams_info"

    .line 52
    .line 53
    iget-object v8, v0, LD1/a$d;->g:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v7, v8}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const-string v8, "pre_hash"

    .line 60
    .line 61
    iget-object v9, v0, LD1/a$d;->h:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v8, v9}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    const-string v9, "size"

    .line 68
    .line 69
    iget-object v10, v0, LD1/a$d;->i:Ljava/lang/Long;

    .line 70
    .line 71
    invoke-static {v9, v10}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    const-string v10, "content_hash"

    .line 76
    .line 77
    iget-object v11, v0, LD1/a$d;->j:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v10, v11}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    const-string v11, "content_hash_name"

    .line 84
    .line 85
    iget-object v12, v0, LD1/a$d;->k:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v11, v12}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 88
    .line 89
    .line 90
    move-result-object v11

    .line 91
    const-string v12, "proof_code"

    .line 92
    .line 93
    iget-object v13, v0, LD1/a$d;->l:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v12, v13}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 96
    .line 97
    .line 98
    move-result-object v12

    .line 99
    const-string v13, "proof_version"

    .line 100
    .line 101
    iget-object v14, v0, LD1/a$d;->m:Ljava/lang/String;

    .line 102
    .line 103
    invoke-static {v13, v14}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 104
    .line 105
    .line 106
    move-result-object v13

    .line 107
    const-string v14, "local_created_at"

    .line 108
    .line 109
    iget-object v15, v0, LD1/a$d;->n:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {v14, v15}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    const-string v15, "local_modified_at"

    .line 116
    .line 117
    move-object/from16 v16, v14

    .line 118
    .line 119
    iget-object v14, v0, LD1/a$d;->o:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v15, v14}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    const/16 v15, 0xf

    .line 126
    .line 127
    new-array v15, v15, [Lac/V;

    .line 128
    .line 129
    const/16 v17, 0x0

    .line 130
    .line 131
    aput-object v1, v15, v17

    .line 132
    .line 133
    const/4 v1, 0x1

    .line 134
    aput-object v2, v15, v1

    .line 135
    .line 136
    const/4 v1, 0x2

    .line 137
    aput-object v3, v15, v1

    .line 138
    .line 139
    const/4 v1, 0x3

    .line 140
    aput-object v4, v15, v1

    .line 141
    .line 142
    const/4 v1, 0x4

    .line 143
    aput-object v5, v15, v1

    .line 144
    .line 145
    const/4 v1, 0x5

    .line 146
    aput-object v6, v15, v1

    .line 147
    .line 148
    const/4 v1, 0x6

    .line 149
    aput-object v7, v15, v1

    .line 150
    .line 151
    const/4 v1, 0x7

    .line 152
    aput-object v8, v15, v1

    .line 153
    .line 154
    const/16 v1, 0x8

    .line 155
    .line 156
    aput-object v9, v15, v1

    .line 157
    .line 158
    const/16 v1, 0x9

    .line 159
    .line 160
    aput-object v10, v15, v1

    .line 161
    .line 162
    const/16 v1, 0xa

    .line 163
    .line 164
    aput-object v11, v15, v1

    .line 165
    .line 166
    const/16 v1, 0xb

    .line 167
    .line 168
    aput-object v12, v15, v1

    .line 169
    .line 170
    const/16 v1, 0xc

    .line 171
    .line 172
    aput-object v13, v15, v1

    .line 173
    .line 174
    const/16 v1, 0xd

    .line 175
    .line 176
    aput-object v16, v15, v1

    .line 177
    .line 178
    const/16 v1, 0xe

    .line 179
    .line 180
    aput-object v14, v15, v1

    .line 181
    .line 182
    invoke-static {v15}, Lcc/Y;->W([Lac/V;)Ljava/util/Map;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    return-object v1
.end method
