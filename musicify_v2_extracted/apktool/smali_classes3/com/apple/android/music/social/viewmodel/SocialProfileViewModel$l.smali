.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->unblockProfile()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$unblockProfile$1"
    f = "SocialProfileViewModel.kt"
    l = {
        0x192
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->b:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LNj/G;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LNj/G;

    .line 32
    .line 33
    :try_start_1
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->c:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->b:Ljava/lang/Object;

    .line 46
    .line 47
    iput v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->a:I

    .line 48
    .line 49
    invoke-interface {v1, v3, p0}, Lw9/a;->O(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 53
    if-ne v1, v0, :cond_2

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    move-object v0, p1

    .line 57
    :goto_0
    :try_start_2
    sget-object p1, LXa/q;->a:LXa/q;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    sput-boolean v2, LXa/q;->g:Z

    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 65
    .line 66
    invoke-virtual {p1, v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catch_0
    move-object v0, p1

    .line 71
    :catch_1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$l;->c:Ljava/lang/String;

    .line 72
    .line 73
    new-instance p1, LBa/A;

    .line 74
    .line 75
    const/16 v1, 0x8

    .line 76
    .line 77
    invoke-direct {p1, p0, v1}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0
.end method
