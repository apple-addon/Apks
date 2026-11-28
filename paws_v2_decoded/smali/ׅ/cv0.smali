.class public final Lׅ/cv0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/f32;


# instance fields
.field public final synthetic A:Lׅ/dv0;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/dv0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/cv0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/cv0;->A:Lׅ/dv0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final synthetic A(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method private final synthetic B(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method private final synthetic А(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method private final synthetic В(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method private final synthetic х(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final P(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/cv0;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    return-void

    .line 7
    :pswitch_1
    if-eqz p2, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/cv0;->A:Lׅ/dv0;

    .line 10
    .line 11
    iget-object p2, p1, Lׅ/dv0;->x:Lׅ/bv0;

    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-boolean v0, p2, Lׅ/bv0;->р:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p2, p2, Lׅ/bv0;->A:Lׅ/z12;

    .line 21
    .line 22
    iput-object p1, p2, Lׅ/z12;->a:Lׅ/dv0;

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    iput p1, p2, Lׅ/z12;->c:I

    .line 26
    .line 27
    :cond_1
    :goto_0
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 9

    .line 1
    iget p1, p0, Lׅ/cv0;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    goto :goto_2

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/cv0;->A:Lׅ/dv0;

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_1
    iget-object v2, v1, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 17
    .line 18
    iget-object p1, v1, Lׅ/bv0;->k:[Lׅ/s51;

    .line 19
    .line 20
    if-eqz p1, :cond_5

    .line 21
    .line 22
    iget-object p2, v2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 23
    .line 24
    invoke-virtual {p2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    instance-of v3, p2, Lׅ/si0;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    check-cast p2, Lׅ/si0;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move-object p2, v4

    .line 37
    :goto_0
    if-eqz p2, :cond_4

    .line 38
    .line 39
    array-length v3, p1

    .line 40
    const/4 v5, 0x0

    .line 41
    :goto_1
    if-ge v5, v3, :cond_4

    .line 42
    .line 43
    aget-object v6, p1, v5

    .line 44
    .line 45
    if-eqz v6, :cond_3

    .line 46
    .line 47
    move-object v7, p2

    .line 48
    check-cast v7, Lׅ/k0;

    .line 49
    .line 50
    iget-object v7, v7, Lׅ/k0;->a:Lׅ/bx;

    .line 51
    .line 52
    const/4 v8, 0x1

    .line 53
    invoke-virtual {v7, v6, v8}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6}, Lׅ/s51;->Х()V

    .line 57
    .line 58
    .line 59
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    iput-object v4, v1, Lׅ/bv0;->k:[Lׅ/s51;

    .line 63
    .line 64
    :cond_5
    const/4 p1, 0x2

    .line 65
    iput p1, v1, Lׅ/bv0;->у:I

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-virtual/range {v0 .. v5}, Lׅ/dv0;->y(Lׅ/bv0;Lcom/maxmpz/widget/list/PowerList;FFZ)V

    .line 71
    .line 72
    .line 73
    :goto_2
    return-void

    .line 74
    :pswitch_0
    if-nez p2, :cond_6

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_6
    iget-object p1, p0, Lׅ/cv0;->A:Lׅ/dv0;

    .line 78
    .line 79
    iget-object p2, p1, Lׅ/dv0;->x:Lׅ/bv0;

    .line 80
    .line 81
    if-nez p2, :cond_7

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_7
    iget-object v0, p2, Lׅ/bv0;->k:[Lׅ/s51;

    .line 85
    .line 86
    if-eqz v0, :cond_b

    .line 87
    .line 88
    iget-object v1, p2, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 89
    .line 90
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 91
    .line 92
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    instance-of v2, v1, Lׅ/si0;

    .line 97
    .line 98
    const/4 v3, 0x0

    .line 99
    if-eqz v2, :cond_8

    .line 100
    .line 101
    check-cast v1, Lׅ/si0;

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_8
    move-object v1, v3

    .line 105
    :goto_3
    if-eqz v1, :cond_a

    .line 106
    .line 107
    array-length v2, v0

    .line 108
    const/4 v4, 0x0

    .line 109
    :goto_4
    if-ge v4, v2, :cond_a

    .line 110
    .line 111
    aget-object v5, v0, v4

    .line 112
    .line 113
    if-eqz v5, :cond_9

    .line 114
    .line 115
    move-object v6, v1

    .line 116
    check-cast v6, Lׅ/k0;

    .line 117
    .line 118
    iget-object v6, v6, Lׅ/k0;->a:Lׅ/bx;

    .line 119
    .line 120
    const/4 v7, 0x1

    .line 121
    invoke-virtual {v6, v5, v7}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5}, Lׅ/s51;->Х()V

    .line 125
    .line 126
    .line 127
    :cond_9
    add-int/lit8 v4, v4, 0x1

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_a
    iput-object v3, p2, Lׅ/bv0;->k:[Lׅ/s51;

    .line 131
    .line 132
    :cond_b
    invoke-virtual {p1, p2}, Lׅ/dv0;->Х(Lׅ/bv0;)V

    .line 133
    .line 134
    .line 135
    :goto_5
    return-void

    .line 136
    :pswitch_1
    iget-object p1, p0, Lׅ/cv0;->A:Lׅ/dv0;

    .line 137
    .line 138
    iget-object p2, p1, Lׅ/dv0;->x:Lׅ/bv0;

    .line 139
    .line 140
    if-eqz p2, :cond_c

    .line 141
    .line 142
    iget-boolean v0, p2, Lׅ/bv0;->р:Z

    .line 143
    .line 144
    if-nez v0, :cond_c

    .line 145
    .line 146
    iget-object v0, p2, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 147
    .line 148
    new-instance v1, Lׅ/f50;

    .line 149
    .line 150
    invoke-direct {v1, p1, p2}, Lׅ/f50;-><init>(Lׅ/dv0;Lׅ/bv0;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 154
    .line 155
    .line 156
    :cond_c
    return-void

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final synthetic x(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/cv0;->B:I

    .line 2
    .line 3
    return-void
.end method
