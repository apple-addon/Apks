.class public final Lwa/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Ljava/lang/String;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MusicSummaries;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/MusicSummaries;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lwa/t;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lwa/t;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/t;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/t;->d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/t;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lwa/t;->f:Ljava/util/List;

    .line 15
    .line 16
    iput-object p7, p0, Lwa/t;->g:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 17
    .line 18
    iput-object p8, p0, Lwa/t;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p9, p0, Lwa/t;->j:Loi/a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v12, p2

    .line 8
    .line 9
    check-cast v12, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v12, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v2, v3

    .line 38
    :cond_1
    and-int/lit8 v2, v2, 0x13

    .line 39
    .line 40
    const/16 v3, 0x12

    .line 41
    .line 42
    if-ne v2, v3, :cond_3

    .line 43
    .line 44
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v12}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    sget v2, Lwa/w;->a:F

    .line 56
    .line 57
    const v2, 0x3f19999a    # 0.6f

    .line 58
    .line 59
    .line 60
    const/4 v15, 0x1

    .line 61
    invoke-interface {v1, v2, v15}, LS/A;->a(FZ)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget-wide v4, LV0/y;->h:J

    .line 66
    .line 67
    new-instance v6, Lwa/r;

    .line 68
    .line 69
    iget-object v8, v0, Lwa/t;->b:Ljava/util/List;

    .line 70
    .line 71
    iget-object v10, v0, Lwa/t;->d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 72
    .line 73
    iget-object v11, v0, Lwa/t;->e:Loi/l;

    .line 74
    .line 75
    iget v7, v0, Lwa/t;->a:I

    .line 76
    .line 77
    iget-object v9, v0, Lwa/t;->c:Ljava/lang/String;

    .line 78
    .line 79
    invoke-direct/range {v6 .. v11}, Lwa/r;-><init>(ILjava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;)V

    .line 80
    .line 81
    .line 82
    const v3, 0x508dddad

    .line 83
    .line 84
    .line 85
    invoke-static {v3, v15, v6, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 86
    .line 87
    .line 88
    move-result-object v11

    .line 89
    const v13, 0xc00180

    .line 90
    .line 91
    .line 92
    const/16 v14, 0x7a

    .line 93
    .line 94
    const/4 v3, 0x0

    .line 95
    const-wide/16 v6, 0x0

    .line 96
    .line 97
    const/4 v8, 0x0

    .line 98
    const/4 v9, 0x0

    .line 99
    const/4 v10, 0x0

    .line 100
    invoke-static/range {v2 .. v14}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 101
    .line 102
    .line 103
    const v2, 0x3ecccccd    # 0.4f

    .line 104
    .line 105
    .line 106
    invoke-interface {v1, v2, v15}, LS/A;->a(FZ)LO0/i;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    new-instance v16, Lwa/s;

    .line 111
    .line 112
    iget-object v1, v0, Lwa/t;->f:Ljava/util/List;

    .line 113
    .line 114
    iget-object v3, v0, Lwa/t;->h:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v6, v0, Lwa/t;->j:Loi/a;

    .line 117
    .line 118
    iget v7, v0, Lwa/t;->a:I

    .line 119
    .line 120
    iget-object v8, v0, Lwa/t;->g:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 121
    .line 122
    iget-object v0, v0, Lwa/t;->e:Loi/l;

    .line 123
    .line 124
    move-object/from16 v20, v0

    .line 125
    .line 126
    move-object/from16 v18, v1

    .line 127
    .line 128
    move-object/from16 v21, v3

    .line 129
    .line 130
    move-object/from16 v22, v6

    .line 131
    .line 132
    move/from16 v17, v7

    .line 133
    .line 134
    move-object/from16 v19, v8

    .line 135
    .line 136
    invoke-direct/range {v16 .. v22}, Lwa/s;-><init>(ILjava/util/List;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Ljava/lang/String;Loi/a;)V

    .line 137
    .line 138
    .line 139
    move-object/from16 v0, v16

    .line 140
    .line 141
    const v1, 0x18c34116

    .line 142
    .line 143
    .line 144
    invoke-static {v1, v15, v0, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    const v13, 0xc00180

    .line 149
    .line 150
    .line 151
    const/16 v14, 0x7a

    .line 152
    .line 153
    const/4 v3, 0x0

    .line 154
    const-wide/16 v6, 0x0

    .line 155
    .line 156
    const/4 v8, 0x0

    .line 157
    const/4 v9, 0x0

    .line 158
    const/4 v10, 0x0

    .line 159
    invoke-static/range {v2 .. v14}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 160
    .line 161
    .line 162
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object v0
.end method
