.class public final synthetic La7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/ui/modal/X;I)V
    .locals 0

    .line 1
    const/4 p2, 0x2

    iput p2, p0, La7/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La7/b;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, La7/b;->a:I

    iput-object p1, p0, La7/b;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, La7/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, La7/b;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, LO1/k;

    .line 9
    .line 10
    check-cast p2, LO1/k;

    .line 11
    .line 12
    sget p0, Lw0/j2;->a:F

    .line 13
    .line 14
    iget p0, p2, LO1/k;->a:I

    .line 15
    .line 16
    iget v1, p1, LO1/k;->c:I

    .line 17
    .line 18
    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-lt p0, v1, :cond_0

    .line 22
    .line 23
    :goto_0
    move p0, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget p0, p2, LO1/k;->c:I

    .line 26
    .line 27
    iget v1, p1, LO1/k;->a:I

    .line 28
    .line 29
    if-gt p0, v1, :cond_1

    .line 30
    .line 31
    move p0, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {p2}, LO1/k;->d()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iget v4, p2, LO1/k;->a:I

    .line 41
    .line 42
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    iget v5, p1, LO1/k;->c:I

    .line 47
    .line 48
    invoke-static {v5, p0}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    add-int/2addr p0, v1

    .line 53
    div-int/lit8 p0, p0, 0x2

    .line 54
    .line 55
    sub-int/2addr p0, v4

    .line 56
    int-to-float p0, p0

    .line 57
    invoke-virtual {p2}, LO1/k;->d()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    int-to-float v1, v1

    .line 62
    div-float/2addr p0, v1

    .line 63
    :goto_1
    iget v1, p2, LO1/k;->b:I

    .line 64
    .line 65
    iget v4, p1, LO1/k;->d:I

    .line 66
    .line 67
    if-lt v1, v4, :cond_3

    .line 68
    .line 69
    :goto_2
    move v2, v3

    .line 70
    goto :goto_3

    .line 71
    :cond_3
    iget v5, p2, LO1/k;->d:I

    .line 72
    .line 73
    iget p1, p1, LO1/k;->b:I

    .line 74
    .line 75
    if-gt v5, p1, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    invoke-virtual {p2}, LO1/k;->b()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_5

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    add-int/2addr v2, p1

    .line 94
    div-int/lit8 v2, v2, 0x2

    .line 95
    .line 96
    sub-int/2addr v2, v1

    .line 97
    int-to-float p1, v2

    .line 98
    invoke-virtual {p2}, LO1/k;->b()I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    int-to-float p2, p2

    .line 103
    div-float v2, p1, p2

    .line 104
    .line 105
    :goto_3
    invoke-static {p0, v2}, LV0/q;->a(FF)J

    .line 106
    .line 107
    .line 108
    move-result-wide p0

    .line 109
    new-instance p2, LV0/l0;

    .line 110
    .line 111
    invoke-direct {p2, p0, p1}, LV0/l0;-><init>(J)V

    .line 112
    .line 113
    .line 114
    check-cast v0, Lz0/t0;

    .line 115
    .line 116
    invoke-interface {v0, p2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0

    .line 122
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 123
    .line 124
    check-cast p2, Ljava/lang/Integer;

    .line 125
    .line 126
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    const/4 p0, 0x1

    .line 130
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    check-cast v0, Lcom/apple/android/music/ui/modal/X;

    .line 135
    .line 136
    invoke-static {v0, p1, p0}, Lcom/apple/android/music/ui/modal/D;->c(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    check-cast p2, Ljava/util/List;

    .line 149
    .line 150
    const-string p1, "entities"

    .line 151
    .line 152
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    sget p1, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 156
    .line 157
    const/4 p1, 0x0

    .line 158
    check-cast v0, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 159
    .line 160
    invoke-virtual {v0, p0, p2, p1}, LYb/i;->onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 161
    .line 162
    .line 163
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0

    .line 166
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 167
    .line 168
    check-cast p2, LNj/G;

    .line 169
    .line 170
    sget p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 171
    .line 172
    const-string p0, "cause"

    .line 173
    .line 174
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    const-string p0, "lifecycleScope"

    .line 178
    .line 179
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-static {p2}, LNj/H;->g(LNj/G;)Z

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    if-eqz p0, :cond_6

    .line 187
    .line 188
    check-cast v0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->t1()V

    .line 191
    .line 192
    .line 193
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
