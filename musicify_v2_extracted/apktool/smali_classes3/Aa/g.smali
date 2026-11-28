.class public final synthetic LAa/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LAa/g;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget p0, p0, LAa/g;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    invoke-static {p1, p0}, Lw1/H;->n(Lw1/L;I)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    invoke-static {p1, p0}, Lw1/H;->n(Lw1/L;I)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_1
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->a(Ljava/lang/Object;)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;->a(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;)Lkotlin/Unit;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_3
    check-cast p1, LV0/M;

    .line 37
    .line 38
    const-string p0, "$this$graphicsLayer"

    .line 39
    .line 40
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    invoke-interface {p1, p0}, LV0/M;->v0(Z)V

    .line 45
    .line 46
    .line 47
    sget-object p0, LV0/a0;->a:LV0/a0$a;

    .line 48
    .line 49
    invoke-interface {p1, p0}, LV0/M;->B1(LV0/f0;)V

    .line 50
    .line 51
    .line 52
    const/high16 p0, 0x3fa00000    # 1.25f

    .line 53
    .line 54
    invoke-interface {p1, p0}, LV0/M;->f1(F)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_4
    check-cast p1, LO4/G;

    .line 61
    .line 62
    const-string p0, "it"

    .line 63
    .line 64
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, p1, LO4/G;->c:LO4/H;

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_5
    check-cast p1, Lz0/t0;

    .line 71
    .line 72
    instance-of p0, p1, LM0/o;

    .line 73
    .line 74
    if-eqz p0, :cond_1

    .line 75
    .line 76
    check-cast p1, LM0/o;

    .line 77
    .line 78
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-eqz p0, :cond_0

    .line 83
    .line 84
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, LE1/L;->d:LL0/u;

    .line 92
    .line 93
    iget-object v0, v0, LL0/u;->b:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Loi/l;

    .line 96
    .line 97
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    goto :goto_0

    .line 102
    :cond_0
    const/4 p0, 0x0

    .line 103
    :goto_0
    invoke-interface {p1}, LM0/o;->b()Lz0/t1;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>"

    .line 108
    .line 109
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance v0, Lz0/C0;

    .line 113
    .line 114
    invoke-direct {v0, p0, p1}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 115
    .line 116
    .line 117
    return-object v0

    .line 118
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 119
    .line 120
    const-string p1, "Failed requirement."

    .line 121
    .line 122
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p0

    .line 126
    :pswitch_6
    check-cast p1, LU0/f;

    .line 127
    .line 128
    new-instance p0, LI/p;

    .line 129
    .line 130
    iget-wide v0, p1, LU0/f;->a:J

    .line 131
    .line 132
    const/16 v2, 0x20

    .line 133
    .line 134
    shr-long/2addr v0, v2

    .line 135
    long-to-int v0, v0

    .line 136
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    const-wide v1, 0xffffffffL

    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    iget-wide v3, p1, LU0/f;->a:J

    .line 146
    .line 147
    and-long/2addr v1, v3

    .line 148
    long-to-int p1, v1

    .line 149
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    invoke-direct {p0, v0, p1}, LI/p;-><init>(FF)V

    .line 154
    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_7
    check-cast p1, LV/x;

    .line 158
    .line 159
    invoke-static {p1}, Lcom/apple/android/music/room2/PathRoomFragment;->u1(LV/x;)LV/c;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    nop

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
