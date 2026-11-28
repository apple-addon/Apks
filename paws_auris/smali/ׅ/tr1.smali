.class public final synthetic Lׅ/tr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/tk1;


# instance fields
.field public final synthetic A:Lׅ/ur1;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/zr;


# direct methods
.method public synthetic constructor <init>(Lׅ/ur1;Lׅ/zr;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/tr1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/tr1;->A:Lׅ/ur1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/tr1;->X:Lׅ/zr;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(IF)V
    .locals 3

    .line 1
    iget p1, p0, Lׅ/tr1;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    float-to-double p1, p2

    .line 7
    const/4 v0, 0x1

    .line 8
    iget-object v1, p0, Lׅ/tr1;->X:Lׅ/zr;

    .line 9
    .line 10
    invoke-virtual {v1, p1, p2, v0}, Lׅ/zr;->Р(DZ)D

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    double-to-float p1, p1

    .line 15
    const/high16 p2, 0x42c80000    # 100.0f

    .line 16
    .line 17
    mul-float p1, p1, p2

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    int-to-float p1, p1

    .line 24
    div-float/2addr p1, p2

    .line 25
    const p2, 0x3f19999a    # 0.6f

    .line 26
    .line 27
    .line 28
    cmpl-float p2, p1, p2

    .line 29
    .line 30
    if-nez p2, :cond_0

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move p2, p1

    .line 35
    :goto_0
    sget-object v0, Lׅ/b40;->Y1:Lׅ/zu1;

    .line 36
    .line 37
    invoke-virtual {v0, p2}, Lׅ/t50;->у(F)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lׅ/tr1;->A:Lׅ/ur1;

    .line 41
    .line 42
    iget-object p2, p2, Lׅ/ur1;->l:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p2, Lcom/auris/widget/MsgBus;

    .line 45
    .line 46
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    const/4 v0, 0x0

    .line 51
    const v1, 0x7f0d0471

    .line 52
    .line 53
    .line 54
    const/4 v2, -0x1

    .line 55
    invoke-interface {p2, v1, v2, p1, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_0
    float-to-double p1, p2

    .line 60
    const/4 v0, 0x1

    .line 61
    iget-object v1, p0, Lׅ/tr1;->X:Lׅ/zr;

    .line 62
    .line 63
    invoke-virtual {v1, p1, p2, v0}, Lׅ/zr;->Р(DZ)D

    .line 64
    .line 65
    .line 66
    move-result-wide p1

    .line 67
    double-to-float p1, p1

    .line 68
    float-to-int p2, p1

    .line 69
    const/16 v0, 0x2710

    .line 70
    .line 71
    if-ne p2, v0, :cond_1

    .line 72
    .line 73
    const/4 p2, 0x0

    .line 74
    :cond_1
    sget-object v0, Lׅ/b40;->X1:Lׅ/av1;

    .line 75
    .line 76
    invoke-virtual {v0, p2}, Lׅ/qg0;->у(I)V

    .line 77
    .line 78
    .line 79
    iget-object p2, p0, Lׅ/tr1;->A:Lׅ/ur1;

    .line 80
    .line 81
    iget-object p2, p2, Lׅ/ur1;->l:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p2, Lcom/auris/widget/MsgBus;

    .line 84
    .line 85
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    const/4 v0, 0x0

    .line 90
    const v1, 0x7f0d0470

    .line 91
    .line 92
    .line 93
    const/4 v2, -0x1

    .line 94
    invoke-interface {p2, v1, v2, p1, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_1
    float-to-double p1, p2

    .line 99
    const/4 v0, 0x1

    .line 100
    iget-object v1, p0, Lׅ/tr1;->X:Lׅ/zr;

    .line 101
    .line 102
    invoke-virtual {v1, p1, p2, v0}, Lׅ/zr;->Р(DZ)D

    .line 103
    .line 104
    .line 105
    move-result-wide p1

    .line 106
    double-to-float p1, p1

    .line 107
    const/high16 p2, 0x42c80000    # 100.0f

    .line 108
    .line 109
    mul-float p1, p1, p2

    .line 110
    .line 111
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    int-to-float p1, p1

    .line 116
    div-float/2addr p1, p2

    .line 117
    const p2, 0x3f4ccccd    # 0.8f

    .line 118
    .line 119
    .line 120
    cmpl-float p2, p1, p2

    .line 121
    .line 122
    if-nez p2, :cond_2

    .line 123
    .line 124
    const/4 p2, 0x0

    .line 125
    goto :goto_1

    .line 126
    :cond_2
    move p2, p1

    .line 127
    :goto_1
    sget-object v0, Lׅ/b40;->W1:Lׅ/zu1;

    .line 128
    .line 129
    invoke-virtual {v0, p2}, Lׅ/t50;->у(F)V

    .line 130
    .line 131
    .line 132
    iget-object p2, p0, Lׅ/tr1;->A:Lׅ/ur1;

    .line 133
    .line 134
    iget-object p2, p2, Lׅ/ur1;->l:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast p2, Lcom/auris/widget/MsgBus;

    .line 137
    .line 138
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    const/4 v0, 0x0

    .line 143
    const v1, 0x7f0d0471

    .line 144
    .line 145
    .line 146
    const/4 v2, -0x2

    .line 147
    invoke-interface {p2, v1, v2, p1, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :pswitch_2
    float-to-double p1, p2

    .line 152
    const/4 v0, 0x1

    .line 153
    iget-object v1, p0, Lׅ/tr1;->X:Lׅ/zr;

    .line 154
    .line 155
    invoke-virtual {v1, p1, p2, v0}, Lׅ/zr;->Р(DZ)D

    .line 156
    .line 157
    .line 158
    move-result-wide p1

    .line 159
    double-to-float p1, p1

    .line 160
    float-to-int p2, p1

    .line 161
    const/16 v0, 0x5a

    .line 162
    .line 163
    if-ne p2, v0, :cond_3

    .line 164
    .line 165
    const/4 p2, 0x0

    .line 166
    :cond_3
    sget-object v0, Lׅ/b40;->V1:Lׅ/av1;

    .line 167
    .line 168
    invoke-virtual {v0, p2}, Lׅ/qg0;->у(I)V

    .line 169
    .line 170
    .line 171
    iget-object p2, p0, Lׅ/tr1;->A:Lׅ/ur1;

    .line 172
    .line 173
    iget-object p2, p2, Lׅ/ur1;->l:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast p2, Lcom/auris/widget/MsgBus;

    .line 176
    .line 177
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    const/4 v0, 0x0

    .line 182
    const v1, 0x7f0d0470

    .line 183
    .line 184
    .line 185
    const/4 v2, -0x2

    .line 186
    invoke-interface {p2, v1, v2, p1, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    nop

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
