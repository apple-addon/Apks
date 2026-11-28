.class public final LXb/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Loi/p<",
        "-",
        "Lz0/n;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LH0/h;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:LE1/Z;

.field public final synthetic f:LQ/k;

.field public final synthetic g:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lw0/u5;

.field public final synthetic j:Lz1/X;


# direct methods
.method public constructor <init>(Ljava/lang/String;LH0/h;Ljava/lang/String;ZLE1/Z;LQ/k;Loi/p;Lw0/u5;Lz1/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/k;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LXb/k;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, LXb/k;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, LXb/k;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LXb/k;->e:LE1/Z;

    .line 13
    .line 14
    iput-object p6, p0, LXb/k;->f:LQ/k;

    .line 15
    .line 16
    iput-object p7, p0, LXb/k;->g:Loi/p;

    .line 17
    .line 18
    iput-object p8, p0, LXb/k;->h:Lw0/u5;

    .line 19
    .line 20
    iput-object p9, p0, LXb/k;->j:Lz1/X;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, Loi/p;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Lz0/n;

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
    const-string v4, "it"

    .line 20
    .line 21
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v4, v3, 0x6

    .line 25
    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    invoke-interface {v1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v4

    .line 38
    :cond_1
    and-int/lit8 v4, v3, 0x13

    .line 39
    .line 40
    const/16 v5, 0x12

    .line 41
    .line 42
    if-ne v4, v5, :cond_3

    .line 43
    .line 44
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v1}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_3
    :goto_1
    sget-object v4, Lw0/B5;->a:Lw0/B5;

    .line 56
    .line 57
    const v5, -0x7672183

    .line 58
    .line 59
    .line 60
    invoke-interface {v1, v5}, Lz0/n;->P(I)V

    .line 61
    .line 62
    .line 63
    iget-object v5, v0, LXb/k;->a:Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    new-instance v6, LXb/j;

    .line 68
    .line 69
    iget-object v7, v0, LXb/k;->j:Lz1/X;

    .line 70
    .line 71
    invoke-direct {v6, v5, v7}, LXb/j;-><init>(Ljava/lang/String;Lz1/X;)V

    .line 72
    .line 73
    .line 74
    const v5, 0x1fca8bd9

    .line 75
    .line 76
    .line 77
    const/4 v7, 0x1

    .line 78
    invoke-static {v5, v7, v6, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    :goto_2
    move-object v9, v5

    .line 83
    goto :goto_3

    .line 84
    :cond_4
    iget-object v5, v0, LXb/k;->b:LH0/h;

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :goto_3
    invoke-interface {v1}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    int-to-float v5, v5

    .line 92
    new-instance v15, LS/T0;

    .line 93
    .line 94
    invoke-direct {v15, v5, v5, v5, v5}, LS/T0;-><init>(FFFF)V

    .line 95
    .line 96
    .line 97
    shl-int/lit8 v3, v3, 0x3

    .line 98
    .line 99
    and-int/lit8 v3, v3, 0x70

    .line 100
    .line 101
    const v5, 0x30180

    .line 102
    .line 103
    .line 104
    or-int v18, v3, v5

    .line 105
    .line 106
    iget-object v14, v0, LXb/k;->h:Lw0/u5;

    .line 107
    .line 108
    iget-object v5, v0, LXb/k;->e:LE1/Z;

    .line 109
    .line 110
    const/high16 v19, 0x6000000

    .line 111
    .line 112
    const v20, 0x27ac0

    .line 113
    .line 114
    .line 115
    move-object/from16 v17, v1

    .line 116
    .line 117
    iget-object v1, v0, LXb/k;->c:Ljava/lang/String;

    .line 118
    .line 119
    const/4 v3, 0x1

    .line 120
    move-object v6, v4

    .line 121
    iget-boolean v4, v0, LXb/k;->d:Z

    .line 122
    .line 123
    move-object v7, v6

    .line 124
    iget-object v6, v0, LXb/k;->f:LQ/k;

    .line 125
    .line 126
    move-object v8, v7

    .line 127
    const/4 v7, 0x0

    .line 128
    move-object v10, v8

    .line 129
    const/4 v8, 0x0

    .line 130
    move-object v11, v10

    .line 131
    const/4 v10, 0x0

    .line 132
    iget-object v0, v0, LXb/k;->g:Loi/p;

    .line 133
    .line 134
    const/4 v12, 0x0

    .line 135
    const/4 v13, 0x0

    .line 136
    const/16 v16, 0x0

    .line 137
    .line 138
    move-object/from16 v21, v11

    .line 139
    .line 140
    move-object v11, v0

    .line 141
    move-object/from16 v0, v21

    .line 142
    .line 143
    invoke-virtual/range {v0 .. v20}, Lw0/B5;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;Lz0/n;III)V

    .line 144
    .line 145
    .line 146
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object v0
.end method
