.class public final synthetic Lׅ/fk0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/player/LimiterDSPCheckBox;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/player/LimiterDSPCheckBox;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/fk0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fk0;->A:Lcom/maxmpz/widget/player/LimiterDSPCheckBox;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/fk0;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/fk0;->A:Lcom/maxmpz/widget/player/LimiterDSPCheckBox;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->h1:I

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->g0()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->X0:Lׅ/a00;

    .line 15
    .line 16
    iget-boolean v2, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->c1:Z

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    iget-object v2, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->V0:Ljava/nio/ByteBuffer;

    .line 23
    .line 24
    const/high16 v3, 0x3f800000    # 1.0f

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/16 v5, 0x10

    .line 34
    .line 35
    if-ge v4, v5, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const/16 v4, 0x8

    .line 39
    .line 40
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_3

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const/16 v3, 0xc

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->getFloat(I)F

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    :goto_0
    iget v2, v0, Lׅ/a00;->B:I

    .line 54
    .line 55
    const/4 v4, 0x1

    .line 56
    add-int/2addr v2, v4

    .line 57
    iget-object v5, v0, Lׅ/a00;->А:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v5, [F

    .line 60
    .line 61
    array-length v6, v5

    .line 62
    const/4 v7, 0x0

    .line 63
    if-lt v2, v6, :cond_4

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    :cond_4
    aput v3, v5, v2

    .line 67
    .line 68
    iput v2, v0, Lׅ/a00;->B:I

    .line 69
    .line 70
    iget v3, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->W0:I

    .line 71
    .line 72
    iget v0, v0, Lׅ/a00;->В:I

    .line 73
    .line 74
    div-int/2addr v3, v0

    .line 75
    if-gez v3, :cond_5

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    :cond_5
    array-length v0, v5

    .line 79
    sub-int/2addr v0, v4

    .line 80
    if-le v3, v0, :cond_6

    .line 81
    .line 82
    array-length v0, v5

    .line 83
    add-int/lit8 v3, v0, -0x1

    .line 84
    .line 85
    :cond_6
    sub-int/2addr v2, v3

    .line 86
    if-gez v2, :cond_7

    .line 87
    .line 88
    array-length v0, v5

    .line 89
    add-int/2addr v2, v0

    .line 90
    :cond_7
    aget v0, v5, v2

    .line 91
    .line 92
    const v2, 0x3f7fdf3b    # 0.9995f

    .line 93
    .line 94
    .line 95
    cmpg-float v0, v0, v2

    .line 96
    .line 97
    if-gez v0, :cond_8

    .line 98
    .line 99
    iget v0, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->Z0:I

    .line 100
    .line 101
    :goto_1
    iput v0, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a1:I

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_8
    iget v0, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a1:I

    .line 105
    .line 106
    if-lez v0, :cond_9

    .line 107
    .line 108
    add-int/lit8 v0, v0, -0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_9
    :goto_2
    iget v0, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a1:I

    .line 112
    .line 113
    if-lez v0, :cond_a

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_a
    const/4 v4, 0x0

    .line 117
    :goto_3
    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->f0(Z)V

    .line 118
    .line 119
    .line 120
    iget-object v0, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->f1:Lׅ/fk0;

    .line 121
    .line 122
    iget-wide v2, v1, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->Y0:J

    .line 123
    .line 124
    invoke-virtual {v1, v0, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 125
    .line 126
    .line 127
    :goto_4
    return-void

    .line 128
    nop

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
