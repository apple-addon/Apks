.class public final Lk8/F1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lj8/C;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Lj8/C;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Lj8/C;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/F1;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/F1;->b:Lj8/C;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/F1;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    move-object v11, p1

    .line 3
    check-cast v11, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    and-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v11}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 31
    .line 32
    const/high16 v2, 0x3f800000    # 1.0f

    .line 33
    .line 34
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 39
    .line 40
    invoke-interface {v11, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lbc/l;

    .line 45
    .line 46
    iget v5, v1, Lbc/l;->h:F

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    const/16 v8, 0xd

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    sget-object v1, Lw0/C;->a:LS/T0;

    .line 58
    .line 59
    sget-object v1, Lw0/q0;->a:Lz0/E1;

    .line 60
    .line 61
    invoke-interface {v11, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lw0/o0;

    .line 66
    .line 67
    invoke-static {v1}, Lw0/C;->c(Lw0/o0;)Lw0/B;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 72
    .line 73
    invoke-interface {v11, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Lbc/a;

    .line 78
    .line 79
    iget-wide v6, v4, Lbc/a;->l:J

    .line 80
    .line 81
    invoke-interface {v11, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lbc/a;

    .line 86
    .line 87
    iget-wide v4, v1, Lbc/a;->J:J

    .line 88
    .line 89
    const/16 v8, 0xc

    .line 90
    .line 91
    invoke-static/range {v3 .. v8}, Lw0/B;->b(Lw0/B;JJI)Lw0/B;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    const v1, 0x68aa117c

    .line 96
    .line 97
    .line 98
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Lk8/F1;->a:Loi/l;

    .line 102
    .line 103
    invoke-interface {v11, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    iget-object v4, p0, Lk8/F1;->b:Lj8/C;

    .line 108
    .line 109
    invoke-interface {v11, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    or-int/2addr v3, v6

    .line 114
    iget-object p0, p0, Lk8/F1;->c:Loi/l;

    .line 115
    .line 116
    invoke-interface {v11, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    or-int/2addr v3, v6

    .line 121
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-nez v3, :cond_2

    .line 126
    .line 127
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 128
    .line 129
    if-ne v6, v3, :cond_3

    .line 130
    .line 131
    :cond_2
    new-instance v6, Landroidx/work/impl/utils/v;

    .line 132
    .line 133
    invoke-direct {v6, v1, v4, p0, v0}, Landroidx/work/impl/utils/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v11, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_3
    move-object v1, v6

    .line 140
    check-cast v1, Loi/a;

    .line 141
    .line 142
    invoke-interface {v11}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    new-instance p0, Lk8/E1;

    .line 146
    .line 147
    invoke-direct {p0, v4}, Lk8/E1;-><init>(Lj8/C;)V

    .line 148
    .line 149
    .line 150
    const v3, -0x768b2a22

    .line 151
    .line 152
    .line 153
    invoke-static {v3, v0, p0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    const/high16 v12, 0x30000000

    .line 158
    .line 159
    const/16 v13, 0x1ec

    .line 160
    .line 161
    const/4 v3, 0x0

    .line 162
    const/4 v4, 0x0

    .line 163
    const/4 v6, 0x0

    .line 164
    const/4 v7, 0x0

    .line 165
    const/4 v8, 0x0

    .line 166
    const/4 v9, 0x0

    .line 167
    invoke-static/range {v1 .. v13}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 168
    .line 169
    .line 170
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0
.end method
