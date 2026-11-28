.class public final LD1/a$j;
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
    name = "j"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/lang/Integer;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final c:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final d:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final e:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final f:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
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

.field public final j:Ljava/lang/Long;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final k:Ljava/lang/Long;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final l:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Integer;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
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
    .param p10    # Ljava/lang/Long;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p11    # Ljava/lang/Long;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    const-string v0, "driveId"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parentFileId"

    invoke-static {p6, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LD1/a$j;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, LD1/a$j;->b:Ljava/lang/Integer;

    .line 5
    iput-object p3, p0, LD1/a$j;->c:Ljava/lang/String;

    .line 6
    iput-object p4, p0, LD1/a$j;->d:Ljava/lang/String;

    .line 7
    iput-object p5, p0, LD1/a$j;->e:Ljava/lang/String;

    .line 8
    iput-object p6, p0, LD1/a$j;->f:Ljava/lang/String;

    .line 9
    iput-object p7, p0, LD1/a$j;->g:Ljava/lang/String;

    .line 10
    iput-object p8, p0, LD1/a$j;->h:Ljava/lang/String;

    .line 11
    iput-object p9, p0, LD1/a$j;->i:Ljava/lang/Long;

    .line 12
    iput-object p10, p0, LD1/a$j;->j:Ljava/lang/Long;

    .line 13
    iput-object p11, p0, LD1/a$j;->k:Ljava/lang/Long;

    .line 14
    iput-object p12, p0, LD1/a$j;->l:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ILzc/w;)V
    .locals 16

    .line 15
    move/from16 v0, p13

    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v5, v2

    goto :goto_0

    :cond_0
    move-object/from16 v5, p2

    :goto_0
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_1

    move-object v6, v2

    goto :goto_1

    :cond_1
    move-object/from16 v6, p3

    :goto_1
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_2

    move-object v7, v2

    goto :goto_2

    :cond_2
    move-object/from16 v7, p4

    :goto_2
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_3

    move-object v8, v2

    goto :goto_3

    :cond_3
    move-object/from16 v8, p5

    :goto_3
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_4

    move-object v10, v2

    goto :goto_4

    :cond_4
    move-object/from16 v10, p7

    :goto_4
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_5

    move-object v11, v2

    goto :goto_5

    :cond_5
    move-object/from16 v11, p8

    :goto_5
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_6

    move-object v12, v2

    goto :goto_6

    :cond_6
    move-object/from16 v12, p9

    :goto_6
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_7

    move-object v13, v2

    goto :goto_7

    :cond_7
    move-object/from16 v13, p10

    :goto_7
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_8

    move-object v14, v2

    goto :goto_8

    :cond_8
    move-object/from16 v14, p11

    :goto_8
    and-int/lit16 v0, v0, 0x800

    if-eqz v0, :cond_9

    move-object v15, v2

    goto :goto_9

    :cond_9
    move-object/from16 v15, p12

    :goto_9
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v9, p6

    .line 16
    invoke-direct/range {v3 .. v15}, LD1/a$j;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "adrive/v1.0/openFile/list"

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
    .locals 14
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
    const-string v0, "drive_id"

    .line 2
    .line 3
    iget-object v1, p0, LD1/a$j;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "limit"

    .line 10
    .line 11
    iget-object v2, p0, LD1/a$j;->b:Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-static {v1, v2}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "marker"

    .line 18
    .line 19
    iget-object v3, p0, LD1/a$j;->c:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v2, v3}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "order_by"

    .line 26
    .line 27
    iget-object v4, p0, LD1/a$j;->d:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v3, v4}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "order_direction"

    .line 34
    .line 35
    iget-object v5, p0, LD1/a$j;->e:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v4, v5}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const-string v5, "parent_file_id"

    .line 42
    .line 43
    iget-object v6, p0, LD1/a$j;->f:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v5, v6}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v6, "category"

    .line 50
    .line 51
    iget-object v7, p0, LD1/a$j;->g:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v6, v7}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    const-string v7, "type"

    .line 58
    .line 59
    iget-object v8, p0, LD1/a$j;->h:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v7, v8}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    const-string v8, "video_thumbnail_time"

    .line 66
    .line 67
    iget-object v9, p0, LD1/a$j;->i:Ljava/lang/Long;

    .line 68
    .line 69
    invoke-static {v8, v9}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    const-string v9, "video_thumbnail_width"

    .line 74
    .line 75
    iget-object v10, p0, LD1/a$j;->j:Ljava/lang/Long;

    .line 76
    .line 77
    invoke-static {v9, v10}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    const-string v10, "image_thumbnail_width"

    .line 82
    .line 83
    iget-object v11, p0, LD1/a$j;->k:Ljava/lang/Long;

    .line 84
    .line 85
    invoke-static {v10, v11}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 86
    .line 87
    .line 88
    move-result-object v10

    .line 89
    const-string v11, "fields"

    .line 90
    .line 91
    iget-object v12, p0, LD1/a$j;->l:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v11, v12}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    const/16 v12, 0xc

    .line 98
    .line 99
    new-array v12, v12, [Lac/V;

    .line 100
    .line 101
    const/4 v13, 0x0

    .line 102
    aput-object v0, v12, v13

    .line 103
    .line 104
    const/4 v0, 0x1

    .line 105
    aput-object v1, v12, v0

    .line 106
    .line 107
    const/4 v0, 0x2

    .line 108
    aput-object v2, v12, v0

    .line 109
    .line 110
    const/4 v0, 0x3

    .line 111
    aput-object v3, v12, v0

    .line 112
    .line 113
    const/4 v0, 0x4

    .line 114
    aput-object v4, v12, v0

    .line 115
    .line 116
    const/4 v0, 0x5

    .line 117
    aput-object v5, v12, v0

    .line 118
    .line 119
    const/4 v0, 0x6

    .line 120
    aput-object v6, v12, v0

    .line 121
    .line 122
    const/4 v0, 0x7

    .line 123
    aput-object v7, v12, v0

    .line 124
    .line 125
    const/16 v0, 0x8

    .line 126
    .line 127
    aput-object v8, v12, v0

    .line 128
    .line 129
    const/16 v0, 0x9

    .line 130
    .line 131
    aput-object v9, v12, v0

    .line 132
    .line 133
    const/16 v0, 0xa

    .line 134
    .line 135
    aput-object v10, v12, v0

    .line 136
    .line 137
    const/16 v0, 0xb

    .line 138
    .line 139
    aput-object v11, v12, v0

    .line 140
    .line 141
    invoke-static {v12}, Lcc/Y;->W([Lac/V;)Ljava/util/Map;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0
.end method
