.class public final synthetic Lׅ/fq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/kj1;


# instance fields
.field public final synthetic A:Lׅ/gq1;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/sq;


# direct methods
.method public synthetic constructor <init>(Lׅ/gq1;Lׅ/sq;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/fq1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fq1;->A:Lׅ/gq1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/fq1;->X:Lׅ/sq;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final х(IF)V
    .locals 11

    .line 1
    iget p1, p0, Lׅ/fq1;->B:I

    .line 2
    .line 3
    const/4 v0, -0x2

    .line 4
    const v1, 0x7f0d0470

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, -0x1

    .line 9
    const v4, 0x7f0d0471

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/high16 v6, 0x42c80000    # 100.0f

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x1

    .line 17
    iget-object v9, p0, Lׅ/fq1;->X:Lׅ/sq;

    .line 18
    .line 19
    iget-object v10, p0, Lׅ/fq1;->A:Lׅ/gq1;

    .line 20
    .line 21
    packed-switch p1, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    float-to-double p1, p2

    .line 25
    invoke-virtual {v9, p1, p2, v8}, Lׅ/sq;->Р(DZ)D

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    double-to-float p1, p1

    .line 30
    mul-float p1, p1, v6

    .line 31
    .line 32
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    int-to-float p1, p1

    .line 37
    div-float/2addr p1, v6

    .line 38
    const p2, 0x3f19999a    # 0.6f

    .line 39
    .line 40
    .line 41
    cmpl-float p2, p1, p2

    .line 42
    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move v5, p1

    .line 47
    :goto_0
    sget-object p2, Lׅ/p20;->Z1:Lׅ/ot1;

    .line 48
    .line 49
    invoke-virtual {p2, v5}, Lׅ/i40;->у(F)V

    .line 50
    .line 51
    .line 52
    iget-object p2, v10, Lׅ/gq1;->n:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p2, Lcom/maxmpz/widget/MsgBus;

    .line 55
    .line 56
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-interface {p2, v4, v3, p1, v7}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :pswitch_0
    float-to-double p1, p2

    .line 65
    invoke-virtual {v9, p1, p2, v8}, Lׅ/sq;->Р(DZ)D

    .line 66
    .line 67
    .line 68
    move-result-wide p1

    .line 69
    double-to-float p1, p1

    .line 70
    float-to-int p2, p1

    .line 71
    const/16 v0, 0x2710

    .line 72
    .line 73
    if-ne p2, v0, :cond_1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    move v2, p2

    .line 77
    :goto_1
    sget-object p2, Lׅ/p20;->Y1:Lׅ/pt1;

    .line 78
    .line 79
    invoke-virtual {p2, v2}, Lׅ/zf0;->у(I)V

    .line 80
    .line 81
    .line 82
    iget-object p2, v10, Lׅ/gq1;->n:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p2, Lcom/maxmpz/widget/MsgBus;

    .line 85
    .line 86
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    invoke-interface {p2, v1, v3, p1, v7}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_1
    float-to-double p1, p2

    .line 95
    invoke-virtual {v9, p1, p2, v8}, Lׅ/sq;->Р(DZ)D

    .line 96
    .line 97
    .line 98
    move-result-wide p1

    .line 99
    double-to-float p1, p1

    .line 100
    mul-float p1, p1, v6

    .line 101
    .line 102
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    int-to-float p1, p1

    .line 107
    div-float/2addr p1, v6

    .line 108
    const p2, 0x3f4ccccd    # 0.8f

    .line 109
    .line 110
    .line 111
    cmpl-float p2, p1, p2

    .line 112
    .line 113
    if-nez p2, :cond_2

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_2
    move v5, p1

    .line 117
    :goto_2
    sget-object p2, Lׅ/p20;->X1:Lׅ/ot1;

    .line 118
    .line 119
    invoke-virtual {p2, v5}, Lׅ/i40;->у(F)V

    .line 120
    .line 121
    .line 122
    iget-object p2, v10, Lׅ/gq1;->n:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast p2, Lcom/maxmpz/widget/MsgBus;

    .line 125
    .line 126
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    invoke-interface {p2, v4, v0, p1, v7}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :pswitch_2
    float-to-double p1, p2

    .line 135
    invoke-virtual {v9, p1, p2, v8}, Lׅ/sq;->Р(DZ)D

    .line 136
    .line 137
    .line 138
    move-result-wide p1

    .line 139
    double-to-float p1, p1

    .line 140
    float-to-int p2, p1

    .line 141
    const/16 v3, 0x5a

    .line 142
    .line 143
    if-ne p2, v3, :cond_3

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_3
    move v2, p2

    .line 147
    :goto_3
    sget-object p2, Lׅ/p20;->W1:Lׅ/pt1;

    .line 148
    .line 149
    invoke-virtual {p2, v2}, Lׅ/zf0;->у(I)V

    .line 150
    .line 151
    .line 152
    iget-object p2, v10, Lׅ/gq1;->n:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast p2, Lcom/maxmpz/widget/MsgBus;

    .line 155
    .line 156
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    invoke-interface {p2, v1, v0, p1, v7}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    nop

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
