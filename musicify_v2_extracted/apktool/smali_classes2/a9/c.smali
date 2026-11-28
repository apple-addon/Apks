.class public final synthetic La9/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, La9/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La9/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, La9/c;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, La9/c;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, LS0/f;

    .line 9
    .line 10
    iget-object v0, p1, LS0/f;->a:LS0/b;

    .line 11
    .line 12
    invoke-interface {v0}, LS0/b;->c()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    iget-object v2, p1, LS0/f;->a:LS0/b;

    .line 17
    .line 18
    invoke-interface {v2}, LS0/b;->getLayoutDirection()LO1/n;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, La9/c;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v3, LV0/f0;

    .line 25
    .line 26
    invoke-interface {v3, v0, v1, v2, p1}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LI/F0;

    .line 31
    .line 32
    iget-object p0, p0, La9/c;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lw0/B5$a;

    .line 35
    .line 36
    const/4 v2, 0x6

    .line 37
    invoke-direct {v1, v0, v2, p0}, LI/F0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1}, LS0/f;->b(Loi/l;)Llh/f;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_0
    iget-object v2, p0, La9/c;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v2, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 48
    .line 49
    iget-object p0, p0, La9/c;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Lz0/t0;

    .line 52
    .line 53
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 54
    .line 55
    iget-object v3, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 56
    .line 57
    if-nez v3, :cond_0

    .line 58
    .line 59
    const/4 v3, -0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    sget-object v4, Lcom/apple/android/music/social/fragments/onboarding/w$a;->a:[I

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    aget v3, v4, v3

    .line 68
    .line 69
    :goto_0
    if-eq v3, v1, :cond_2

    .line 70
    .line 71
    const/4 v1, 0x2

    .line 72
    const/4 v4, 0x0

    .line 73
    if-eq v3, v1, :cond_1

    .line 74
    .line 75
    invoke-static {p0, v4}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->g1(Lz0/t0;Z)V

    .line 76
    .line 77
    .line 78
    invoke-static {v2, v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->h1(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    invoke-static {p0, v4}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->g1(Lz0/t0;Z)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lja/T0;->a:Lja/T0;

    .line 86
    .line 87
    monitor-enter p0

    .line 88
    :try_start_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    monitor-exit p0

    .line 91
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    sget-object v1, Lja/T0;->k:LO2/e$a;

    .line 96
    .line 97
    invoke-virtual {p0, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    sget-object v1, Lja/T0;->h:LO2/e$a;

    .line 105
    .line 106
    invoke-virtual {p0, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p0, Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {v2, p0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->h1(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :catchall_0
    move-exception p1

    .line 118
    monitor-exit p0

    .line 119
    throw p1

    .line 120
    :cond_2
    invoke-static {p0, v1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->g1(Lz0/t0;Z)V

    .line 121
    .line 122
    .line 123
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_1
    check-cast p1, LU/E;

    .line 127
    .line 128
    const-string v2, "$this$LazyColumn"

    .line 129
    .line 130
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    new-instance v2, La9/g;

    .line 134
    .line 135
    iget-object v3, p0, La9/c;->c:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v3, LH0/h;

    .line 138
    .line 139
    iget-object p0, p0, La9/c;->b:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p0, Ljava/lang/String;

    .line 142
    .line 143
    invoke-direct {v2, p0, v3}, La9/g;-><init>(Ljava/lang/String;LH0/h;)V

    .line 144
    .line 145
    .line 146
    new-instance p0, LH0/h;

    .line 147
    .line 148
    const v3, -0x72c6b9b2

    .line 149
    .line 150
    .line 151
    invoke-direct {p0, v3, v2, v1}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 152
    .line 153
    .line 154
    const/4 v1, 0x3

    .line 155
    invoke-static {p1, v0, p0, v1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 156
    .line 157
    .line 158
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    return-object p0

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
