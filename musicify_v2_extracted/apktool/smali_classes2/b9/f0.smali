.class public final Lb9/f0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$addMemberInline$1"
    f = "ICloudMemberEnterPasswordFragment.kt"
    l = {
        0xb9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lb9/f0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb9/f0;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lb9/f0;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lb9/f0;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lb9/f0;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-boolean p5, p0, Lb9/f0;->f:Z

    .line 10
    .line 11
    iput-boolean p6, p0, Lb9/f0;->g:Z

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lb9/f0;

    .line 2
    .line 3
    iget-boolean v5, p0, Lb9/f0;->f:Z

    .line 4
    .line 5
    iget-boolean v6, p0, Lb9/f0;->g:Z

    .line 6
    .line 7
    iget-object v1, p0, Lb9/f0;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 8
    .line 9
    iget-object v2, p0, Lb9/f0;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lb9/f0;->d:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, Lb9/f0;->e:Ljava/lang/String;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lb9/f0;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lb9/f0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lb9/f0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lb9/f0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lb9/f0;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lb9/f0;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 26
    .line 27
    invoke-virtual {p1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget-boolean v1, p0, Lb9/f0;->f:Z

    .line 32
    .line 33
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    iget-object v5, p0, Lb9/f0;->d:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v8, p0, Lb9/f0;->e:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v4, p0, Lb9/f0;->c:Ljava/lang/String;

    .line 42
    .line 43
    iget-boolean v10, p0, Lb9/f0;->g:Z

    .line 44
    .line 45
    move-object v6, v4

    .line 46
    move-object v7, v5

    .line 47
    invoke-virtual/range {v3 .. v10}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->addMemberToFamily(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v3, Lb9/f0$a;

    .line 52
    .line 53
    invoke-direct {v3, p1}, Lb9/f0$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;)V

    .line 54
    .line 55
    .line 56
    iput v2, p0, Lb9/f0;->a:I

    .line 57
    .line 58
    invoke-interface {v1, v3, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-ne p0, v0, :cond_2

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0
.end method
