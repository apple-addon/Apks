.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lj3/G;Lj3/F;Lj3/j;Lj3/h;)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    iput p3, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->c:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->a:I

    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->d:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->c:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/social/fragments/onboarding/v;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Lz0/S;

    .line 14
    .line 15
    const-string p0, "$this$DisposableEffect"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v3, Lla/a;

    .line 21
    .line 22
    check-cast v2, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->propagate(Lm7/c;)V

    .line 25
    .line 26
    .line 27
    check-cast v1, Lla/d;

    .line 28
    .line 29
    iget-object p0, v1, Lla/d;->c:LBa/W;

    .line 30
    .line 31
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, LBa/W;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    new-instance p0, Lla/G;

    .line 37
    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    check-cast v2, Lj3/G;

    .line 43
    .line 44
    invoke-interface {v2}, Lj3/G;->c0()J

    .line 45
    .line 46
    .line 47
    move-result-wide p0

    .line 48
    check-cast v3, Lj3/F;

    .line 49
    .line 50
    iget-wide v4, v3, Lj3/F;->b:J

    .line 51
    .line 52
    invoke-static {p0, p1, v4, v5}, LHj/a;->g(JJ)I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-gez p0, :cond_0

    .line 57
    .line 58
    iget-wide p0, v3, Lj3/F;->b:J

    .line 59
    .line 60
    invoke-interface {v2, p0, p1}, Lj3/G;->h(J)V

    .line 61
    .line 62
    .line 63
    :cond_0
    new-instance p0, Lj3/z;

    .line 64
    .line 65
    check-cast v1, Lj3/h;

    .line 66
    .line 67
    invoke-direct {p0, v1, v0}, Lj3/z;-><init>(Lj3/h;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    const/4 p1, 0x3

    .line 71
    invoke-static {v2, v0, v0, p0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 78
    .line 79
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 80
    .line 81
    if-nez p0, :cond_1

    .line 82
    .line 83
    const/4 p0, -0x1

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    sget-object p1, Lcom/apple/android/music/social/fragments/onboarding/w$a;->a:[I

    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    aget p0, p1, p0

    .line 92
    .line 93
    :goto_0
    check-cast v3, Lz0/t0;

    .line 94
    .line 95
    const/4 p1, 0x1

    .line 96
    if-eq p0, p1, :cond_4

    .line 97
    .line 98
    check-cast v1, Lz0/t0;

    .line 99
    .line 100
    const/4 v4, 0x2

    .line 101
    if-eq p0, v4, :cond_2

    .line 102
    .line 103
    const/4 p0, 0x0

    .line 104
    invoke-static {v3, p0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->g1(Lz0/t0;Z)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 108
    .line 109
    invoke-interface {v1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_2
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-interface {v1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 119
    .line 120
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    sget-object v4, Lja/Y;->a:Lja/Y;

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    sget-object v5, Lja/Y;->h:LO2/e$a;

    .line 134
    .line 135
    invoke-virtual {v4, v5, p0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    check-cast p0, Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    if-nez p0, :cond_3

    .line 146
    .line 147
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->InitialLoad:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 148
    .line 149
    invoke-virtual {v1, p0, v0, v0}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_3
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->AppLaunchPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 154
    .line 155
    invoke-virtual {v1, p0, v0, v0}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 156
    .line 157
    .line 158
    :goto_1
    invoke-static {v3, p1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->g1(Lz0/t0;Z)V

    .line 159
    .line 160
    .line 161
    check-cast v2, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 162
    .line 163
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->fetchProfileId()V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_4
    invoke-static {v3, p1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->g1(Lz0/t0;Z)V

    .line 172
    .line 173
    .line 174
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0

    .line 177
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
