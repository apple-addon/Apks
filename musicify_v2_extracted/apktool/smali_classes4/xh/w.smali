.class public final Lxh/w;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/q<",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lxh/P;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/P<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LO1/c;

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:LV0/f0;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic j:F

.field public final synthetic k:LH0/h;

.field public final synthetic l:LH0/h;


# direct methods
.method public constructor <init>(Lxh/P;LO1/c;FZLV0/f0;JJFFLH0/h;LH0/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/w;->a:Lxh/P;

    .line 2
    .line 3
    iput-object p2, p0, Lxh/w;->b:LO1/c;

    .line 4
    .line 5
    iput p3, p0, Lxh/w;->c:F

    .line 6
    .line 7
    iput-boolean p4, p0, Lxh/w;->d:Z

    .line 8
    .line 9
    iput-object p5, p0, Lxh/w;->e:LV0/f0;

    .line 10
    .line 11
    iput-wide p6, p0, Lxh/w;->f:J

    .line 12
    .line 13
    iput-wide p8, p0, Lxh/w;->g:J

    .line 14
    .line 15
    iput p10, p0, Lxh/w;->h:F

    .line 16
    .line 17
    iput p11, p0, Lxh/w;->j:F

    .line 18
    .line 19
    iput-object p12, p0, Lxh/w;->k:LH0/h;

    .line 20
    .line 21
    iput-object p13, p0, Lxh/w;->l:LH0/h;

    .line 22
    .line 23
    const/4 p1, 0x3

    .line 24
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    move-object/from16 v15, p2

    .line 12
    .line 13
    check-cast v15, Lz0/n;

    .line 14
    .line 15
    move-object/from16 v2, p3

    .line 16
    .line 17
    check-cast v2, Ljava/lang/Number;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    and-int/lit8 v3, v2, 0xe

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    invoke-interface {v15, v1}, Lz0/n;->e(I)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    const/4 v3, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v3, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v3

    .line 37
    :cond_1
    and-int/lit8 v2, v2, 0x5b

    .line 38
    .line 39
    const/16 v3, 0x12

    .line 40
    .line 41
    if-ne v2, v3, :cond_3

    .line 42
    .line 43
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {v15}, Lz0/n;->I()V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    :goto_1
    const v2, -0x6bf7f5c9

    .line 55
    .line 56
    .line 57
    invoke-interface {v15, v2}, Lz0/n;->z(I)V

    .line 58
    .line 59
    .line 60
    iget-object v2, v0, Lxh/w;->a:Lxh/P;

    .line 61
    .line 62
    invoke-interface {v15, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-interface {v15, v1}, Lz0/n;->e(I)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    or-int/2addr v3, v4

    .line 71
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 76
    .line 77
    if-nez v3, :cond_4

    .line 78
    .line 79
    if-ne v4, v5, :cond_5

    .line 80
    .line 81
    :cond_4
    new-instance v4, Lxh/t;

    .line 82
    .line 83
    invoke-direct {v4, v2, v1}, Lxh/t;-><init>(Lxh/P;I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {v15, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_5
    check-cast v4, Loi/a;

    .line 90
    .line 91
    invoke-interface {v15}, Lz0/n;->N()V

    .line 92
    .line 93
    .line 94
    sget-object v3, Lz0/V;->a:Lz0/S;

    .line 95
    .line 96
    invoke-interface {v15, v4}, Lz0/n;->D(Loi/a;)V

    .line 97
    .line 98
    .line 99
    iget-object v3, v2, Lxh/P;->a:Lxh/Q;

    .line 100
    .line 101
    const v4, -0x6bf7f498

    .line 102
    .line 103
    .line 104
    invoke-interface {v15, v4}, Lz0/n;->z(I)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v15, v1}, Lz0/n;->e(I)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    iget-object v6, v0, Lxh/w;->b:LO1/c;

    .line 112
    .line 113
    invoke-interface {v15, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    or-int/2addr v4, v7

    .line 118
    invoke-interface {v15, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    or-int/2addr v4, v7

    .line 123
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    if-nez v4, :cond_6

    .line 128
    .line 129
    if-ne v7, v5, :cond_7

    .line 130
    .line 131
    :cond_6
    new-instance v7, Lxh/v;

    .line 132
    .line 133
    invoke-direct {v7, v1, v6, v2}, Lxh/v;-><init>(ILO1/c;Lxh/P;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v15, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_7
    check-cast v7, Loi/l;

    .line 140
    .line 141
    invoke-interface {v15}, Lz0/n;->N()V

    .line 142
    .line 143
    .line 144
    iget-object v13, v0, Lxh/w;->k:LH0/h;

    .line 145
    .line 146
    iget-object v14, v0, Lxh/w;->l:LH0/h;

    .line 147
    .line 148
    iget v12, v0, Lxh/w;->j:F

    .line 149
    .line 150
    const/16 v16, 0x0

    .line 151
    .line 152
    iget v4, v0, Lxh/w;->c:F

    .line 153
    .line 154
    iget-boolean v5, v0, Lxh/w;->d:Z

    .line 155
    .line 156
    iget-object v6, v0, Lxh/w;->e:LV0/f0;

    .line 157
    .line 158
    move-object v2, v3

    .line 159
    move-object v3, v7

    .line 160
    iget-wide v7, v0, Lxh/w;->f:J

    .line 161
    .line 162
    iget-wide v9, v0, Lxh/w;->g:J

    .line 163
    .line 164
    iget v11, v0, Lxh/w;->h:F

    .line 165
    .line 166
    invoke-static/range {v2 .. v16}, Lxh/N;->c(Lxh/Q;Loi/l;FZLV0/f0;JJFFLH0/h;LH0/h;Lz0/n;I)V

    .line 167
    .line 168
    .line 169
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    return-object v0
.end method
