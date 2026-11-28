.class public final synthetic Lbb/b;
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
    iput p2, p0, Lbb/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lbb/b;->b:Ljava/lang/Object;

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
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lbb/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lbb/b;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, LI/C0$d;

    .line 11
    .line 12
    iget-object p0, v2, LI/C0$d;->h:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const/4 v2, 0x0

    .line 25
    cmpl-float p0, p0, v2

    .line 26
    .line 27
    if-lez p0, :cond_0

    .line 28
    .line 29
    move v0, v1

    .line 30
    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :pswitch_0
    check-cast v2, Loi/a;

    .line 36
    .line 37
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_1
    check-cast v2, Lm0/i;

    .line 44
    .line 45
    iget-boolean p0, v2, Lm0/i;->V:Z

    .line 46
    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    iget-object p0, v2, Lm0/i;->T:Lm0/q;

    .line 50
    .line 51
    iget-object p0, p0, Lm0/q;->r:Lz0/C0;

    .line 52
    .line 53
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Lm0/q$a;

    .line 58
    .line 59
    sget-object v0, Lm0/q$a;->Touch:Lm0/q$a;

    .line 60
    .line 61
    if-eq p0, v0, :cond_1

    .line 62
    .line 63
    new-instance p0, LU0/c;

    .line 64
    .line 65
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object p0, v2, Lm0/i;->Q:Ll0/m1;

    .line 75
    .line 76
    iget-object v0, v2, Lm0/i;->T:Lm0/q;

    .line 77
    .line 78
    iget-object v1, v2, Lm0/i;->U:Ll0/l1;

    .line 79
    .line 80
    iget-object v2, v2, Lm0/i;->W:Lz0/C0;

    .line 81
    .line 82
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, LO1/l;

    .line 87
    .line 88
    iget-wide v2, v2, LO1/l;->a:J

    .line 89
    .line 90
    invoke-static {p0, v0, v1, v2, v3}, Lm0/f;->a(Ll0/m1;Lm0/q;Ll0/l1;J)J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    new-instance p0, LU0/c;

    .line 95
    .line 96
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 97
    .line 98
    .line 99
    :goto_0
    return-object p0

    .line 100
    :pswitch_2
    check-cast v2, Llb/b;

    .line 101
    .line 102
    iget-object p0, v2, Llb/b;->f:Lai/t;

    .line 103
    .line 104
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_3
    check-cast v2, Lla/d;

    .line 112
    .line 113
    iget-object p0, v2, Lla/d;->m:Lbi/d;

    .line 114
    .line 115
    const v0, 0x7f0a0081

    .line 116
    .line 117
    .line 118
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p0, v0}, Lbi/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0

    .line 128
    :pswitch_4
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 129
    .line 130
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 131
    .line 132
    invoke-virtual {v2, v0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->v1(Z)V

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_5
    check-cast v2, Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v2}, Lcom/apple/android/music/profiles/CuratorViewModel;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/player2/m;->OVERFLOW:Lcom/apple/android/music/player2/m;

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/player2/m;->getId()I

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 152
    .line 153
    invoke-virtual {v2, p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setBottomSheetMenuId(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setShowBottomSheet(Z)V

    .line 157
    .line 158
    .line 159
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    return-object p0

    .line 162
    :pswitch_7
    check-cast v2, Lcom/apple/android/music/social/lightidentity/a;

    .line 163
    .line 164
    iget-object p0, v2, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 165
    .line 166
    if-eqz p0, :cond_2

    .line 167
    .line 168
    const/4 v0, 0x0

    .line 169
    invoke-virtual {p0, v0}, Lq8/i7;->o0(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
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
