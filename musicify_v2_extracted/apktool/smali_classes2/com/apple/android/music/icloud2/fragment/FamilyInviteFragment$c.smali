.class public final Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->x1(Ljava/lang/String;Z)V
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
    c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$respond$1"
    f = "FamilyInviteFragment.kt"
    l = {
        0xaa,
        0xbc
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->b:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->c:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->d:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->b:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->c:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;-><init>(ZLcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->b:Z

    .line 32
    .line 33
    iget-object v4, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->c:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v4}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->acceptInvitation(Ljava/lang/String;)LQj/g;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;

    .line 46
    .line 47
    invoke-direct {v1, v4}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;)V

    .line 48
    .line 49
    .line 50
    iput v3, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->a:I

    .line 51
    .line 52
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-ne p0, v0, :cond_4

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-virtual {v4}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->declineInvitation(Ljava/lang/String;)LQj/g;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$b;

    .line 68
    .line 69
    invoke-direct {v1, v4}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$b;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;)V

    .line 70
    .line 71
    .line 72
    iput v2, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->a:I

    .line 73
    .line 74
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-ne p0, v0, :cond_4

    .line 79
    .line 80
    :goto_1
    return-object v0

    .line 81
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
