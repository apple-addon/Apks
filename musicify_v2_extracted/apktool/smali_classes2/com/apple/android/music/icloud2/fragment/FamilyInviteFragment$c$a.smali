.class public final Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/icloud2/fragment/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/icloud2/fragment/j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/icloud2/fragment/j;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/icloud2/fragment/j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/icloud2/fragment/j;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/icloud2/fragment/j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/icloud2/fragment/j;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lcom/apple/android/music/icloud2/fragment/j;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;

    .line 38
    .line 39
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_5

    .line 45
    :catch_0
    move-exception p1

    .line 46
    goto :goto_4

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :try_start_1
    sget-object p1, LQb/a;->a:LQb/a;

    .line 59
    .line 60
    iput-object p0, v0, Lcom/apple/android/music/icloud2/fragment/j;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;

    .line 61
    .line 62
    iput v4, v0, Lcom/apple/android/music/icloud2/fragment/j;->d:I

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-static {v4, v4, v0}, LQb/a;->c(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 75
    .line 76
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->f:I

    .line 77
    .line 78
    :goto_2
    invoke-virtual {p1, v3}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->y1(Z)V

    .line 79
    .line 80
    .line 81
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :catch_1
    :try_start_2
    sget p1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->f:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    .line 89
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0

    .line 95
    :goto_4
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 96
    :goto_5
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 97
    .line 98
    sget v1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->f:I

    .line 99
    .line 100
    invoke-virtual {v0, v3}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->y1(Z)V

    .line 101
    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 106
    .line 107
    .line 108
    throw p1
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
