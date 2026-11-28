.class public final synthetic LI3/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/i4$f;
.implements Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;
.implements LDh/e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/M;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/MenuItem;)V
    .locals 4

    .line 1
    const-string v0, "menuItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LI3/M;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainContentActivity;->b()Landroidx/navigation/fragment/NavHostFragment;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/fragment/app/G;->H()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    iget-object p0, p0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 33
    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    new-instance p1, Lcom/apple/android/music/common/f0;

    .line 37
    .line 38
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/f0;-><init>(Landroidx/fragment/app/o;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lai/m;->NONE:Lai/m;

    .line 42
    .line 43
    new-instance v1, Lcom/apple/android/music/common/g0;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/common/g0;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 54
    .line 55
    const-class v1, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Lcom/apple/android/music/common/h0;

    .line 62
    .line 63
    invoke-direct {v1, p1}, Lcom/apple/android/music/common/h0;-><init>(Lai/k;)V

    .line 64
    .line 65
    .line 66
    new-instance v2, Lcom/apple/android/music/common/i0;

    .line 67
    .line 68
    invoke-direct {v2, p1}, Lcom/apple/android/music/common/i0;-><init>(Lai/k;)V

    .line 69
    .line 70
    .line 71
    new-instance v3, Lcom/apple/android/music/common/j0;

    .line 72
    .line 73
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/common/j0;-><init>(Landroidx/fragment/app/o;Lai/k;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 85
    .line 86
    const/4 p1, 0x1

    .line 87
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(I)V

    .line 88
    .line 89
    .line 90
    :cond_0
    return-void

    .line 91
    :cond_1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    const v0, 0x7f0a0978

    .line 96
    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    if-ne p1, v0, :cond_5

    .line 100
    .line 101
    if-eqz p0, :cond_2

    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    :cond_2
    invoke-static {}, LM9/o;->b()LM9/o;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    const p0, 0x7f0a0947

    .line 115
    .line 116
    .line 117
    invoke-static {v1, p0}, LM9/o;->c(Landroid/content/Context;I)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_3

    .line 122
    .line 123
    invoke-static {}, LM9/o;->b()LM9/o;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    invoke-static {v1, p0}, LM9/o;->d(Landroid/content/Context;I)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_3
    invoke-static {}, LM9/o;->b()LM9/o;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    const p0, 0x7f0a0930

    .line 142
    .line 143
    .line 144
    invoke-static {v1, p0}, LM9/o;->c(Landroid/content/Context;I)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_4

    .line 149
    .line 150
    invoke-static {}, LM9/o;->b()LM9/o;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-static {v1, p0}, LM9/o;->d(Landroid/content/Context;I)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_4
    invoke-static {}, LM9/o;->b()LM9/o;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    invoke-static {v1}, LM9/o;->a(Landroid/content/Context;)V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :cond_5
    invoke-static {}, LM9/o;->b()LM9/o;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    if-eqz p0, :cond_6

    .line 177
    .line 178
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    invoke-static {v1}, LM9/o;->a(Landroid/content/Context;)V

    .line 186
    .line 187
    .line 188
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/M;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->h(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Lcom/apple/android/medialibrary/results/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ4/b2;

    .line 2
    .line 3
    iget-object p0, p0, LI3/M;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/A1$a;

    .line 6
    .line 7
    invoke-virtual {p1, p2, p0}, LJ4/b2;->G(LJ4/q2$e;LJ4/A1$a;)LZf/q;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/M;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Landroidx/media3/exoplayer/c$b;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
