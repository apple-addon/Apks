.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadPlaylistAndSession$1$1"
    f = "PlaylistEditViewModel.kt"
    l = {
        0x212
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public synthetic c:Z

.field public final synthetic d:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 14
    .line 15
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 19
    .line 20
    iput-boolean p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->c:Z

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->c:Z

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_4

    .line 18
    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 31
    .line 32
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->c:Z

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-static {v5, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    move-object p1, v4

    .line 52
    :goto_0
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$setPlaylistBeingEdited$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistBeingEdited$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object p1, v4

    .line 67
    :goto_1
    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 68
    .line 69
    if-eqz v6, :cond_4

    .line 70
    .line 71
    move-object v4, p1

    .line 72
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 73
    .line 74
    :cond_4
    if-eqz v4, :cond_5

    .line 75
    .line 76
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$setContainerCollaboratorStatus$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$setCollaboratedPlaylist$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Z)V

    .line 88
    .line 89
    .line 90
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isNewPlaylist()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_6

    .line 95
    .line 96
    :goto_2
    move v5, v3

    .line 97
    goto :goto_3

    .line 98
    :cond_6
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-eqz p1, :cond_7

    .line 103
    .line 104
    invoke-interface {p1}, LJ9/a;->isPlaylistVisible()Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-ne p1, v3, :cond_7

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_7
    :goto_3
    invoke-static {v2, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$setInitPlaylistPublicState$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Z)V

    .line 112
    .line 113
    .line 114
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$get_titleToShow$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    if-eqz v4, :cond_8

    .line 123
    .line 124
    sget-object v5, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 125
    .line 126
    invoke-interface {v4, v5}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    if-nez v4, :cond_9

    .line 131
    .line 132
    :cond_8
    const-string v4, ""

    .line 133
    .line 134
    :cond_9
    invoke-interface {p1, v4}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 142
    .line 143
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-interface {p1, v4}, Lmb/a;->g(Landroid/content/Context;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-eqz p1, :cond_b

    .line 152
    .line 153
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    if-eqz p1, :cond_c

    .line 158
    .line 159
    iput-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->c:Z

    .line 160
    .line 161
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h$a;->a:I

    .line 162
    .line 163
    invoke-interface {p1}, LJ9/a;->c()Lkotlin/Unit;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-ne p0, v0, :cond_a

    .line 168
    .line 169
    return-object v0

    .line 170
    :cond_a
    move p0, v1

    .line 171
    :goto_4
    move v1, p0

    .line 172
    goto :goto_5

    .line 173
    :cond_b
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$get_errorEventFlow$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    new-instance p1, Lcom/apple/android/medialibrary/playlist/events/b;

    .line 181
    .line 182
    sget-object v0, LK6/a;->ANTHEM_NETWORK:LK6/a;

    .line 183
    .line 184
    const-string v3, "client_network"

    .line 185
    .line 186
    invoke-direct {p1, v0, v3}, Lcom/apple/android/medialibrary/playlist/events/b;-><init>(LK6/a;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_c
    :goto_5
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    if-eqz p0, :cond_d

    .line 197
    .line 198
    invoke-interface {p0}, LJ9/a;->sessionLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    if-eqz p0, :cond_d

    .line 203
    .line 204
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getSessionObserver$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Landroidx/lifecycle/K;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-virtual {p0, p1}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 209
    .line 210
    .line 211
    :cond_d
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    return-object p0
.end method
