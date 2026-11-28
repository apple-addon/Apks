.class public final Lw7/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LCk/q;",
        "Ljava/lang/Boolean;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lq7/k;

.field public final synthetic c:Lq7/j;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Z

.field public final synthetic j:Z

.field public final synthetic k:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Ld1/a;

.field public final synthetic x:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic y:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/k;Lq7/j;IILoi/a;Loi/l;ZZLoi/a;Ld1/a;Loi/a;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lq7/k;",
            "Lq7/j;",
            "II",
            "Loi/a<",
            "LV0/y;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;ZZ",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Ld1/a;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/V;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/V;->b:Lq7/k;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/V;->c:Lq7/j;

    .line 9
    .line 10
    iput p4, p0, Lw7/V;->d:I

    .line 11
    .line 12
    iput p5, p0, Lw7/V;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lw7/V;->f:Loi/a;

    .line 15
    .line 16
    iput-object p7, p0, Lw7/V;->g:Loi/l;

    .line 17
    .line 18
    iput-boolean p8, p0, Lw7/V;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, Lw7/V;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Lw7/V;->k:Loi/a;

    .line 23
    .line 24
    iput-object p11, p0, Lw7/V;->l:Ld1/a;

    .line 25
    .line 26
    iput-object p12, p0, Lw7/V;->x:Loi/a;

    .line 27
    .line 28
    iput-object p13, p0, Lw7/V;->y:Landroid/content/Context;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    check-cast v3, LCk/q;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v9

    .line 15
    move-object/from16 v14, p3

    .line 16
    .line 17
    check-cast v14, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v1, p4

    .line 20
    .line 21
    check-cast v1, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const-string v2, "$this$ReorderableItem"

    .line 28
    .line 29
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v2, v1, 0x6

    .line 33
    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    invoke-interface {v14, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    const/4 v2, 0x4

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v2, 0x2

    .line 45
    :goto_0
    or-int/2addr v2, v1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v2, v1

    .line 48
    :goto_1
    and-int/lit8 v1, v1, 0x30

    .line 49
    .line 50
    if-nez v1, :cond_3

    .line 51
    .line 52
    invoke-interface {v14, v9}, Lz0/n;->c(Z)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    const/16 v1, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v1, 0x10

    .line 62
    .line 63
    :goto_2
    or-int/2addr v2, v1

    .line 64
    :cond_3
    move v10, v2

    .line 65
    and-int/lit16 v1, v10, 0x93

    .line 66
    .line 67
    const/16 v2, 0x92

    .line 68
    .line 69
    if-ne v1, v2, :cond_5

    .line 70
    .line 71
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    invoke-interface {v14}, Lz0/n;->I()V

    .line 79
    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_5
    :goto_3
    new-instance v1, Lw7/U;

    .line 83
    .line 84
    iget-object v4, v0, Lw7/V;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 85
    .line 86
    iget-boolean v2, v0, Lw7/V;->j:Z

    .line 87
    .line 88
    move-object v8, v4

    .line 89
    iget-object v4, v0, Lw7/V;->k:Loi/a;

    .line 90
    .line 91
    iget-object v5, v0, Lw7/V;->l:Ld1/a;

    .line 92
    .line 93
    iget-object v6, v0, Lw7/V;->x:Loi/a;

    .line 94
    .line 95
    iget-object v7, v0, Lw7/V;->y:Landroid/content/Context;

    .line 96
    .line 97
    invoke-direct/range {v1 .. v8}, Lw7/U;-><init>(ZLCk/q;Loi/a;Ld1/a;Loi/a;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 98
    .line 99
    .line 100
    const v2, -0x160efe22    # -3.6419993E25f

    .line 101
    .line 102
    .line 103
    const/4 v3, 0x1

    .line 104
    invoke-static {v2, v3, v1, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    shl-int/lit8 v1, v10, 0xc

    .line 109
    .line 110
    const/high16 v2, 0x70000

    .line 111
    .line 112
    and-int/2addr v1, v2

    .line 113
    const/high16 v2, 0x30000000

    .line 114
    .line 115
    or-int v15, v1, v2

    .line 116
    .line 117
    iget-object v5, v0, Lw7/V;->b:Lq7/k;

    .line 118
    .line 119
    iget-object v10, v0, Lw7/V;->f:Loi/a;

    .line 120
    .line 121
    iget-object v11, v0, Lw7/V;->g:Loi/l;

    .line 122
    .line 123
    iget-object v6, v0, Lw7/V;->c:Lq7/j;

    .line 124
    .line 125
    iget v7, v0, Lw7/V;->d:I

    .line 126
    .line 127
    move-object v4, v8

    .line 128
    iget v8, v0, Lw7/V;->e:I

    .line 129
    .line 130
    iget-boolean v12, v0, Lw7/V;->h:Z

    .line 131
    .line 132
    invoke-static/range {v4 .. v15}, Lw7/W;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/k;Lq7/j;IIZLoi/a;Loi/l;ZLH0/h;Lz0/n;I)V

    .line 133
    .line 134
    .line 135
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object v0
.end method
