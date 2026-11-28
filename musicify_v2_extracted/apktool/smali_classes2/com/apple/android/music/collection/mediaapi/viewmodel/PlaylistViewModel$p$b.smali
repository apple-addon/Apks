.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;


# direct methods
.method public constructor <init>(JLcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$b;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 p2, 0x0

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move-object v0, p2

    .line 31
    :goto_0
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 v1, 0x0

    .line 39
    :goto_1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    instance-of v0, v0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$b;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getPopulateLibraryArtwork$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)LNj/r0;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    invoke-interface {v0, p2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 74
    .line 75
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/s;

    .line 76
    .line 77
    invoke-direct {v3, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;

    .line 81
    .line 82
    invoke-direct {v1, p0, p1, v2, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/r;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)V

    .line 83
    .line 84
    .line 85
    const/4 p1, 0x2

    .line 86
    invoke-static {v0, v3, p2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$setPopulateLibraryArtwork$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;LNj/r0;)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    const/4 v0, 0x1

    .line 102
    invoke-virtual {p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 103
    .line 104
    .line 105
    invoke-static {p0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$submitPlaylistResponse(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 106
    .line 107
    .line 108
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0
.end method
