.class public final synthetic Lp0/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lp0/B;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lp0/d0;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lp0/B;IILp0/d0;Lai/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/G;->a:Lp0/B;

    .line 5
    .line 6
    iput p2, p0, Lp0/G;->b:I

    .line 7
    .line 8
    iput p3, p0, Lp0/G;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lp0/G;->d:Lp0/d0;

    .line 11
    .line 12
    iput-object p5, p0, Lp0/G;->e:Ljava/lang/Object;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lp0/G;->e:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget-object v3, v0, Lp0/G;->d:Lp0/d0;

    .line 17
    .line 18
    invoke-virtual {v3}, Lp0/d0;->a()Lp0/n;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    sget-object v5, Lp0/n;->CROSSED:Lp0/n;

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    if-ne v4, v5, :cond_0

    .line 26
    .line 27
    move v4, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v4, v6

    .line 30
    :goto_0
    iget-object v5, v0, Lp0/G;->a:Lp0/B;

    .line 31
    .line 32
    iget-object v7, v5, Lp0/B;->d:Lz1/Q;

    .line 33
    .line 34
    iget v8, v0, Lp0/G;->b:I

    .line 35
    .line 36
    invoke-virtual {v7, v8}, Lz1/Q;->k(I)J

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    sget v7, Lz1/W;->c:I

    .line 41
    .line 42
    const/16 v7, 0x20

    .line 43
    .line 44
    shr-long v11, v9, v7

    .line 45
    .line 46
    long-to-int v7, v11

    .line 47
    iget-object v11, v5, Lp0/B;->d:Lz1/Q;

    .line 48
    .line 49
    iget-object v12, v11, Lz1/Q;->b:Lz1/s;

    .line 50
    .line 51
    invoke-virtual {v12, v7}, Lz1/s;->d(I)I

    .line 52
    .line 53
    .line 54
    move-result v13

    .line 55
    iget v14, v12, Lz1/s;->f:I

    .line 56
    .line 57
    if-ne v13, v2, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    if-lt v2, v14, :cond_2

    .line 61
    .line 62
    add-int/lit8 v7, v14, -0x1

    .line 63
    .line 64
    invoke-virtual {v11, v7}, Lz1/Q;->h(I)I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-virtual {v11, v2}, Lz1/Q;->h(I)I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    :goto_1
    const-wide v15, 0xffffffffL

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    and-long/2addr v9, v15

    .line 79
    long-to-int v9, v9

    .line 80
    invoke-virtual {v12, v9}, Lz1/s;->d(I)I

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    if-ne v10, v2, :cond_3

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    if-lt v2, v14, :cond_4

    .line 88
    .line 89
    sub-int/2addr v14, v1

    .line 90
    invoke-virtual {v12, v14, v6}, Lz1/s;->c(IZ)I

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    invoke-virtual {v12, v2, v6}, Lz1/s;->c(IZ)I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    :goto_2
    iget v0, v0, Lp0/G;->c:I

    .line 100
    .line 101
    if-ne v7, v0, :cond_5

    .line 102
    .line 103
    invoke-virtual {v5, v9}, Lp0/B;->a(I)Lp0/D$a;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    :cond_5
    if-ne v9, v0, :cond_6

    .line 109
    .line 110
    invoke-virtual {v5, v7}, Lp0/B;->a(I)Lp0/D$a;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    return-object v0

    .line 115
    :cond_6
    iget-boolean v0, v3, Lp0/d0;->a:Z

    .line 116
    .line 117
    xor-int/2addr v0, v4

    .line 118
    if-eqz v0, :cond_7

    .line 119
    .line 120
    if-gt v8, v9, :cond_8

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_7
    if-lt v8, v7, :cond_9

    .line 124
    .line 125
    :cond_8
    move v7, v9

    .line 126
    :cond_9
    :goto_3
    invoke-virtual {v5, v7}, Lp0/B;->a(I)Lp0/D$a;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    return-object v0
.end method
