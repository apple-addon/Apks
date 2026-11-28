.class public final synthetic LF7/n;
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
    iput p2, p0, LF7/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/n;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LF7/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LF7/n;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lz0/q0;

    .line 9
    .line 10
    invoke-interface {v0}, Lz0/q0;->a()F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 20
    .line 21
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 22
    .line 23
    const v1, 0x7f0a09c7

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 27
    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_1
    check-cast v0, Lla/v0;

    .line 38
    .line 39
    iget-object p0, v0, Lla/v0;->h:Loi/a;

    .line 40
    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_2
    check-cast v0, Loi/a;

    .line 50
    .line 51
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_3
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 58
    .line 59
    const v1, 0x7f0a0081

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 63
    .line 64
    .line 65
    check-cast v0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 66
    .line 67
    invoke-virtual {v0, p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_4
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 74
    .line 75
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->u1()V

    .line 78
    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_5
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 84
    .line 85
    invoke-static {}, LF9/o;->t()Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    check-cast v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 90
    .line 91
    if-eqz p0, :cond_1

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->F()V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    invoke-interface {v0}, Lcom/apple/android/music/library2/J;->Z0()V

    .line 98
    .line 99
    .line 100
    :goto_0
    invoke-interface {v0}, Lcom/apple/android/music/library2/J;->u()V

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0

    .line 106
    :pswitch_6
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 107
    .line 108
    new-instance p0, Lcom/apple/android/music/navigation/deeplink/z;

    .line 109
    .line 110
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 111
    .line 112
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const-string v1, "getApplicationContext(...)"

    .line 117
    .line 118
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-direct {p0, v0}, Lcom/apple/android/music/navigation/deeplink/z;-><init>(Landroid/content/Context;)V

    .line 122
    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_7
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 126
    .line 127
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 128
    .line 129
    const v1, 0x7f0a09cb

    .line 130
    .line 131
    .line 132
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 133
    .line 134
    .line 135
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 136
    .line 137
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_8
    check-cast v0, Ldb/b;

    .line 144
    .line 145
    iget-boolean p0, v0, Ldb/b;->d:Z

    .line 146
    .line 147
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    return-object p0

    .line 156
    :pswitch_9
    check-cast v0, LO4/E;

    .line 157
    .line 158
    iget-object p0, v0, LO4/E;->e:Ljava/lang/String;

    .line 159
    .line 160
    if-eqz p0, :cond_2

    .line 161
    .line 162
    new-instance v0, LGj/n;

    .line 163
    .line 164
    sget-object v1, LGj/q;->IGNORE_CASE:LGj/q;

    .line 165
    .line 166
    invoke-direct {v0, p0, v1}, LGj/n;-><init>(Ljava/lang/String;LGj/q;)V

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_2
    const/4 v0, 0x0

    .line 171
    :goto_1
    return-object v0

    .line 172
    :pswitch_a
    check-cast v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 173
    .line 174
    invoke-static {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->e(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    return-object p0

    .line 179
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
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
