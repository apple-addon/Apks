.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->changePrivacyStatus(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$changePrivacyStatus$1"
    f = "SocialProfileViewModel.kt"
    l = {
        0x156
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

.field public final synthetic d:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Lcom/apple/android/music/model/SocialProfileAdditionalSettings;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;",
            "Lcom/apple/android/music/model/SocialProfileAdditionalSettings;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->d:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->d:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Lcom/apple/android/music/model/SocialProfileAdditionalSettings;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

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
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, LNj/G;

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LNj/G;

    .line 36
    .line 37
    :try_start_1
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getSocialHelper$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)LXa/c;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->d:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {v4}, LXa/c;->g(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;)LMh/a;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->b:Ljava/lang/Object;

    .line 51
    .line 52
    iput v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$c;->a:I

    .line 53
    .line 54
    invoke-static {v1, p0}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    if-ne p0, v0, :cond_2

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_2
    move-object v5, p1

    .line 62
    move-object p1, p0

    .line 63
    move-object p0, v5

    .line 64
    :goto_0
    :try_start_2
    const-string v0, "await(...)"

    .line 65
    .line 66
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->isSuccess()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    invoke-virtual {v2, v3}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_3

    .line 81
    :goto_1
    move-object v5, p1

    .line 82
    move-object p1, p0

    .line 83
    move-object p0, v5

    .line 84
    goto :goto_2

    .line 85
    :catchall_1
    move-exception p0

    .line 86
    goto :goto_1

    .line 87
    :goto_2
    new-instance v0, LO4/C;

    .line 88
    .line 89
    const/4 v1, 0x5

    .line 90
    invoke-direct {v0, p1, v1}, LO4/C;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    invoke-static {p0, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0
.end method
