.class public final LD1/a$o;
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
    name = "o"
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

.field public final f:Ljava/lang/Long;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final g:Ljava/lang/Long;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final h:Ljava/lang/Long;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final i:Ljava/lang/Boolean;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V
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
    .param p6    # Ljava/lang/Long;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p7    # Ljava/lang/Long;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/Long;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/Boolean;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    const-string v0, "driveId"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LD1/a$o;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, LD1/a$o;->b:Ljava/lang/Integer;

    .line 5
    iput-object p3, p0, LD1/a$o;->c:Ljava/lang/String;

    .line 6
    iput-object p4, p0, LD1/a$o;->d:Ljava/lang/String;

    .line 7
    iput-object p5, p0, LD1/a$o;->e:Ljava/lang/String;

    .line 8
    iput-object p6, p0, LD1/a$o;->f:Ljava/lang/Long;

    .line 9
    iput-object p7, p0, LD1/a$o;->g:Ljava/lang/Long;

    .line 10
    iput-object p8, p0, LD1/a$o;->h:Ljava/lang/Long;

    .line 11
    iput-object p9, p0, LD1/a$o;->i:Ljava/lang/Boolean;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;ILzc/w;)V
    .locals 9

    .line 12
    move/from16 v0, p10

    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    move-object v1, p2

    :goto_0
    and-int/lit8 v3, v0, 0x4

    if-eqz v3, :cond_1

    move-object v3, v2

    goto :goto_1

    :cond_1
    move-object v3, p3

    :goto_1
    and-int/lit8 v4, v0, 0x8

    if-eqz v4, :cond_2

    move-object v4, v2

    goto :goto_2

    :cond_2
    move-object v4, p4

    :goto_2
    and-int/lit8 v5, v0, 0x10

    if-eqz v5, :cond_3

    move-object v5, v2

    goto :goto_3

    :cond_3
    move-object v5, p5

    :goto_3
    and-int/lit8 v6, v0, 0x20

    if-eqz v6, :cond_4

    move-object v6, v2

    goto :goto_4

    :cond_4
    move-object v6, p6

    :goto_4
    and-int/lit8 v7, v0, 0x40

    if-eqz v7, :cond_5

    move-object v7, v2

    goto :goto_5

    :cond_5
    move-object/from16 v7, p7

    :goto_5
    and-int/lit16 v8, v0, 0x80

    if-eqz v8, :cond_6

    move-object v8, v2

    goto :goto_6

    :cond_6
    move-object/from16 v8, p8

    :goto_6
    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_7

    goto :goto_7

    :cond_7
    move-object/from16 v2, p9

    :goto_7
    move-object p2, p0

    move-object p3, p1

    move-object p4, v1

    move-object p5, v3

    move-object p6, v4

    move-object/from16 p7, v5

    move-object/from16 p8, v6

    move-object/from16 p9, v7

    move-object/from16 p10, v8

    move-object/from16 p11, v2

    .line 13
    invoke-direct/range {p2 .. p11}, LD1/a$o;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "adrive/v1.0/openFile/search"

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
    .locals 11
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
    iget-object v1, p0, LD1/a$o;->a:Ljava/lang/String;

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
    iget-object v2, p0, LD1/a$o;->b:Ljava/lang/Integer;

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
    iget-object v3, p0, LD1/a$o;->c:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v2, v3}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "query"

    .line 26
    .line 27
    iget-object v4, p0, LD1/a$o;->d:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v3, v4}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "order_by"

    .line 34
    .line 35
    iget-object v5, p0, LD1/a$o;->e:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v4, v5}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const-string v5, "video_thumbnail_time"

    .line 42
    .line 43
    iget-object v6, p0, LD1/a$o;->f:Ljava/lang/Long;

    .line 44
    .line 45
    invoke-static {v5, v6}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v6, "video_thumbnail_width"

    .line 50
    .line 51
    iget-object v7, p0, LD1/a$o;->g:Ljava/lang/Long;

    .line 52
    .line 53
    invoke-static {v6, v7}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    const-string v7, "image_thumbnail_width"

    .line 58
    .line 59
    iget-object v8, p0, LD1/a$o;->h:Ljava/lang/Long;

    .line 60
    .line 61
    invoke-static {v7, v8}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    const-string v8, "return_total_count"

    .line 66
    .line 67
    iget-object v9, p0, LD1/a$o;->i:Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-static {v8, v9}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    const/16 v9, 0x9

    .line 74
    .line 75
    new-array v9, v9, [Lac/V;

    .line 76
    .line 77
    const/4 v10, 0x0

    .line 78
    aput-object v0, v9, v10

    .line 79
    .line 80
    const/4 v0, 0x1

    .line 81
    aput-object v1, v9, v0

    .line 82
    .line 83
    const/4 v0, 0x2

    .line 84
    aput-object v2, v9, v0

    .line 85
    .line 86
    const/4 v0, 0x3

    .line 87
    aput-object v3, v9, v0

    .line 88
    .line 89
    const/4 v0, 0x4

    .line 90
    aput-object v4, v9, v0

    .line 91
    .line 92
    const/4 v0, 0x5

    .line 93
    aput-object v5, v9, v0

    .line 94
    .line 95
    const/4 v0, 0x6

    .line 96
    aput-object v6, v9, v0

    .line 97
    .line 98
    const/4 v0, 0x7

    .line 99
    aput-object v7, v9, v0

    .line 100
    .line 101
    const/16 v0, 0x8

    .line 102
    .line 103
    aput-object v8, v9, v0

    .line 104
    .line 105
    invoke-static {v9}, Lcc/Y;->W([Lac/V;)Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0
.end method
