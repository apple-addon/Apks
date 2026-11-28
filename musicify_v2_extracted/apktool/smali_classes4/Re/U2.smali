.class public final LRe/U2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/U2;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/U2;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/U2;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LRe/U2;->a:I

    iput-object p1, p0, LRe/U2;->b:Ljava/lang/Object;

    iput-object p3, p0, LRe/U2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LRe/U2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/U2;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 19
    .line 20
    iget v2, v2, Lcom/apple/android/music/player/Y0;->d:I

    .line 21
    .line 22
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v3}, LJ4/B;->getPlayWhenReady()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v3, 0x0

    .line 34
    :goto_0
    invoke-static {v2, v3}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 39
    .line 40
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->g:Z

    .line 41
    .line 42
    iget-object v1, v1, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2, p0}, Lcom/apple/android/music/player/E0;->P(Landroid/view/View;IZ)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const-string p0, "songViewBinding"

    .line 49
    .line 50
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    throw p0

    .line 55
    :cond_2
    :goto_1
    return-void

    .line 56
    :pswitch_0
    iget-object v0, p0, LRe/U2;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, LVe/F;

    .line 59
    .line 60
    :try_start_0
    iget-object p0, p0, LRe/U2;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Ljava/util/concurrent/Callable;

    .line 63
    .line 64
    invoke-interface {p0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v0, p0}, LVe/F;->r(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    goto :goto_4

    .line 72
    :catchall_0
    move-exception p0

    .line 73
    goto :goto_2

    .line 74
    :catch_0
    move-exception p0

    .line 75
    goto :goto_3

    .line 76
    :goto_2
    new-instance v1, Ljava/lang/RuntimeException;

    .line 77
    .line 78
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 82
    .line 83
    .line 84
    goto :goto_4

    .line 85
    :goto_3
    invoke-virtual {v0, p0}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 86
    .line 87
    .line 88
    :goto_4
    return-void

    .line 89
    :pswitch_1
    iget-object v0, p0, LRe/U2;->c:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 92
    .line 93
    iget-object v1, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 94
    .line 95
    iget-object v1, v1, LRe/R0;->x:LRe/o4;

    .line 96
    .line 97
    invoke-static {v1}, LRe/R0;->g(LRe/u1;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 101
    .line 102
    iget-object v2, v0, LRe/R0;->d0:Ljava/lang/Boolean;

    .line 103
    .line 104
    if-eqz v2, :cond_3

    .line 105
    .line 106
    iget-object v0, v0, LRe/R0;->d0:Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_3

    .line 113
    .line 114
    const/4 v0, 0x1

    .line 115
    goto :goto_5

    .line 116
    :cond_3
    const/4 v0, 0x0

    .line 117
    :goto_5
    iget-object p0, p0, LRe/U2;->b:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p0, Lcom/google/android/gms/internal/measurement/p0;

    .line 120
    .line 121
    invoke-virtual {v1, p0, v0}, LRe/o4;->J(Lcom/google/android/gms/internal/measurement/p0;Z)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
