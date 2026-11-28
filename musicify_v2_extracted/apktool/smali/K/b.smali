.class public final synthetic LK/b;
.super Ljava/lang/Object;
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
    iput p2, p0, LK/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LK/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LK/b;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lx0/v;

    .line 9
    .line 10
    invoke-virtual {v0}, Lx0/v;->e()Lx0/V;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object v1, v0, Lx0/v;->g:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {p0, v1}, Lx0/V;->c(Ljava/lang/Object;)F

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-virtual {v0}, Lx0/v;->e()Lx0/V;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, v0, Lx0/v;->i:Lz0/M;

    .line 29
    .line 30
    invoke-virtual {v2}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {v1, v2}, Lx0/V;->c(Ljava/lang/Object;)F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    sub-float/2addr v1, p0

    .line 39
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_1

    .line 48
    .line 49
    const v3, 0x358637bd    # 1.0E-6f

    .line 50
    .line 51
    .line 52
    cmpl-float v2, v2, v3

    .line 53
    .line 54
    if-lez v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0}, Lx0/v;->g()F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    sub-float/2addr v0, p0

    .line 61
    div-float/2addr v0, v1

    .line 62
    cmpg-float p0, v0, v3

    .line 63
    .line 64
    if-gez p0, :cond_0

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const p0, 0x3f7fffef    # 0.999999f

    .line 69
    .line 70
    .line 71
    cmpl-float p0, v0, p0

    .line 72
    .line 73
    if-lez p0, :cond_2

    .line 74
    .line 75
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 76
    .line 77
    :cond_2
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :pswitch_0
    check-cast v0, Lq0/E0;

    .line 83
    .line 84
    invoke-interface {v0}, Lq0/E0;->b()V

    .line 85
    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_1
    check-cast v0, Lz0/t0;

    .line 91
    .line 92
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, Lla/d;

    .line 97
    .line 98
    iget-object p0, p0, Lla/d;->m:Lbi/d;

    .line 99
    .line 100
    const v0, 0x7f0a09c8

    .line 101
    .line 102
    .line 103
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {p0, v0}, Lbi/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_2
    check-cast v0, Lfk/b0;

    .line 114
    .line 115
    iget-object p0, v0, Lfk/b0;->k:Ljava/lang/Object;

    .line 116
    .line 117
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    check-cast p0, [Ldk/e;

    .line 122
    .line 123
    invoke-static {v0, p0}, LO2/j;->h(Ldk/e;[Ldk/e;)I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :pswitch_3
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 133
    .line 134
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->c(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)[B

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :pswitch_4
    sget p0, Lcom/apple/android/music/room/IdRoomFragment;->h:I

    .line 140
    .line 141
    new-instance p0, Lcom/apple/android/music/room/IdRoomFragment$a;

    .line 142
    .line 143
    check-cast v0, Lcom/apple/android/music/room/IdRoomFragment;

    .line 144
    .line 145
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/IdRoomFragment$a;-><init>(Landroid/os/Bundle;)V

    .line 150
    .line 151
    .line 152
    return-object p0

    .line 153
    :pswitch_5
    check-cast v0, LK/c;

    .line 154
    .line 155
    iget-object p0, v0, LK/c;->Y:Loi/a;

    .line 156
    .line 157
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 161
    .line 162
    return-object p0

    .line 163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
