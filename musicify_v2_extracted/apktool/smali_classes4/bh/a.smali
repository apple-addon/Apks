.class public final Lbh/a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbh/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lbh/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget v0, p0, Lbh/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lbh/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lm1/M0;

    .line 9
    .line 10
    invoke-virtual {p0}, Lm1/M0;->a()Lm1/P;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object v0, p0, Lm1/P;->a:Lo1/E;

    .line 15
    .line 16
    invoke-virtual {v0}, Lo1/E;->B()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LB0/c$a;

    .line 21
    .line 22
    iget-object v1, v1, LB0/c$a;->a:LB0/c;

    .line 23
    .line 24
    iget v1, v1, LB0/c;->c:I

    .line 25
    .line 26
    iget v2, p0, Lm1/P;->H:I

    .line 27
    .line 28
    if-eq v2, v1, :cond_5

    .line 29
    .line 30
    iget-object p0, p0, Lm1/P;->f:LF/K;

    .line 31
    .line 32
    iget-object v1, p0, LF/V;->c:[Ljava/lang/Object;

    .line 33
    .line 34
    iget-object p0, p0, LF/V;->a:[J

    .line 35
    .line 36
    array-length v2, p0

    .line 37
    add-int/lit8 v2, v2, -0x2

    .line 38
    .line 39
    const/4 v3, 0x7

    .line 40
    const/4 v4, 0x0

    .line 41
    if-ltz v2, :cond_3

    .line 42
    .line 43
    move v5, v4

    .line 44
    :goto_0
    aget-wide v6, p0, v5

    .line 45
    .line 46
    not-long v8, v6

    .line 47
    shl-long/2addr v8, v3

    .line 48
    and-long/2addr v8, v6

    .line 49
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    and-long/2addr v8, v10

    .line 55
    cmp-long v8, v8, v10

    .line 56
    .line 57
    if-eqz v8, :cond_2

    .line 58
    .line 59
    sub-int v8, v5, v2

    .line 60
    .line 61
    not-int v8, v8

    .line 62
    ushr-int/lit8 v8, v8, 0x1f

    .line 63
    .line 64
    const/16 v9, 0x8

    .line 65
    .line 66
    rsub-int/lit8 v8, v8, 0x8

    .line 67
    .line 68
    move v10, v4

    .line 69
    :goto_1
    if-ge v10, v8, :cond_1

    .line 70
    .line 71
    const-wide/16 v11, 0xff

    .line 72
    .line 73
    and-long/2addr v11, v6

    .line 74
    const-wide/16 v13, 0x80

    .line 75
    .line 76
    cmp-long v11, v11, v13

    .line 77
    .line 78
    if-gez v11, :cond_0

    .line 79
    .line 80
    shl-int/lit8 v11, v5, 0x3

    .line 81
    .line 82
    add-int/2addr v11, v10

    .line 83
    aget-object v11, v1, v11

    .line 84
    .line 85
    check-cast v11, Lm1/P$b;

    .line 86
    .line 87
    const/4 v12, 0x1

    .line 88
    iput-boolean v12, v11, Lm1/P$b;->d:Z

    .line 89
    .line 90
    :cond_0
    shr-long/2addr v6, v9

    .line 91
    add-int/lit8 v10, v10, 0x1

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_1
    if-ne v8, v9, :cond_3

    .line 95
    .line 96
    :cond_2
    if-eq v5, v2, :cond_3

    .line 97
    .line 98
    add-int/lit8 v5, v5, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    iget-object p0, v0, Lo1/E;->j:Lo1/E;

    .line 102
    .line 103
    if-eqz p0, :cond_4

    .line 104
    .line 105
    iget-object p0, v0, Lo1/E;->j0:Lo1/J;

    .line 106
    .line 107
    iget-boolean p0, p0, Lo1/J;->e:Z

    .line 108
    .line 109
    if-nez p0, :cond_5

    .line 110
    .line 111
    invoke-static {v0, v4, v3}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    invoke-virtual {v0}, Lo1/E;->D()Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-nez p0, :cond_5

    .line 120
    .line 121
    invoke-static {v0, v4, v3}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 122
    .line 123
    .line 124
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_0
    new-instance v0, Lbh/h;

    .line 128
    .line 129
    iget-object p0, p0, Lbh/a;->b:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast p0, LK2/i;

    .line 132
    .line 133
    invoke-direct {v0, p0}, Lbh/h;-><init>(LK2/i;)V

    .line 134
    .line 135
    .line 136
    return-object v0

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
