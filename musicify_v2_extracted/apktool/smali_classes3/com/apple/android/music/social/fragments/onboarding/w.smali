.class public final Lcom/apple/android/music/social/fragments/onboarding/w;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/fragments/onboarding/w$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$SheetContent$1$1"
    f = "SharePlaylistStepFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

.field public final synthetic b:Landroidx/lifecycle/C;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lab/b;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Landroidx/lifecycle/C;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;",
            "Landroidx/lifecycle/C;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lab/b;",
            ">;>;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/fragments/onboarding/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->b:Landroidx/lifecycle/C;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->c:Lz0/t0;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->d:Lz0/t0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->e:Lz0/t0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/w;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->d:Lz0/t0;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->e:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->b:Landroidx/lifecycle/C;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->c:Lz0/t0;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/social/fragments/onboarding/w;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Landroidx/lifecycle/C;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/fragments/onboarding/w;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/fragments/onboarding/w;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/fragments/onboarding/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->c:Lz0/t0;

    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->g1(Lz0/t0;Z)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 13
    .line 14
    iget-object v2, v1, LYb/e;->c:Lai/t;

    .line 15
    .line 16
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 21
    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    invoke-virtual {v2, v3, v4}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataRequestStartTime(J)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->loadPlaylists()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->getPlaylistsResult()Landroidx/lifecycle/H;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    new-instance v3, Lcom/apple/android/music/social/fragments/onboarding/u;

    .line 45
    .line 46
    iget-object v4, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->d:Lz0/t0;

    .line 47
    .line 48
    iget-object v5, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->e:Lz0/t0;

    .line 49
    .line 50
    invoke-direct {v3, v1, p1, v4, v5}, Lcom/apple/android/music/social/fragments/onboarding/u;-><init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 51
    .line 52
    .line 53
    new-instance v4, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0;

    .line 54
    .line 55
    invoke-direct {v4, v3}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/w;->b:Landroidx/lifecycle/C;

    .line 59
    .line 60
    invoke-virtual {v2, p0, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->getPostPlaylistsResult()Landroidx/lifecycle/H;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    new-instance v3, Lcom/apple/android/music/social/fragments/onboarding/v;

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-direct {v3, v1, p1, v5, v4}, Lcom/apple/android/music/social/fragments/onboarding/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    new-instance v4, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0;

    .line 78
    .line 79
    invoke-direct {v4, v3}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, p0, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->getProfileIdResult()Landroidx/lifecycle/H;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    new-instance v3, La9/c;

    .line 94
    .line 95
    invoke-direct {v3, v1, v0, p1}, La9/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    new-instance p1, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0;

    .line 99
    .line 100
    invoke-direct {p1, v3}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 104
    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method
