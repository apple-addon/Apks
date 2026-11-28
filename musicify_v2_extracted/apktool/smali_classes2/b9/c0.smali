.class public final Lb9/c0;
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
    c = "com.apple.android.music.icloud2.fragment.ICloudInviteFragment$sendInvitation$1"
    f = "ICloudInviteFragment.kt"
    l = {
        0x50
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lb9/d0;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb9/d0;Ljava/lang/String;ZLjava/lang/String;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/c0;->b:Lb9/d0;

    .line 2
    .line 3
    iput-object p2, p0, Lb9/c0;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p3, p0, Lb9/c0;->d:Z

    .line 6
    .line 7
    iput-object p4, p0, Lb9/c0;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lb9/c0;->f:Loi/a;

    .line 10
    .line 11
    iput-object p6, p0, Lb9/c0;->g:Loi/l;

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
    new-instance v0, Lb9/c0;

    .line 2
    .line 3
    iget-object v5, p0, Lb9/c0;->f:Loi/a;

    .line 4
    .line 5
    iget-object v6, p0, Lb9/c0;->g:Loi/l;

    .line 6
    .line 7
    iget-boolean v3, p0, Lb9/c0;->d:Z

    .line 8
    .line 9
    iget-object v4, p0, Lb9/c0;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lb9/c0;->b:Lb9/d0;

    .line 12
    .line 13
    iget-object v2, p0, Lb9/c0;->c:Ljava/lang/String;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lb9/c0;-><init>(Lb9/d0;Ljava/lang/String;ZLjava/lang/String;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lb9/c0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lb9/c0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lb9/c0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lb9/c0;->a:I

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
    iget-object p1, p0, Lb9/c0;->b:Lb9/d0;

    .line 26
    .line 27
    invoke-virtual {p1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const/4 v5, 0x0

    .line 32
    iget-boolean v6, p0, Lb9/c0;->d:Z

    .line 33
    .line 34
    iget-object v4, p0, Lb9/c0;->c:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    iget-object v8, p0, Lb9/c0;->e:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual/range {v3 .. v8}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->sendInvitation(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v1, Lb9/c0$a;

    .line 44
    .line 45
    iget-object v3, p0, Lb9/c0;->f:Loi/a;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-direct {v1, v3, v4}, Lb9/c0$a;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 49
    .line 50
    .line 51
    new-instance v4, LQj/w;

    .line 52
    .line 53
    invoke-direct {v4, p1, v1}, LQj/w;-><init>(LQj/g;Loi/p;)V

    .line 54
    .line 55
    .line 56
    new-instance p1, Lb9/c0$b;

    .line 57
    .line 58
    iget-object v1, p0, Lb9/c0;->g:Loi/l;

    .line 59
    .line 60
    invoke-direct {p1, v3, v1}, Lb9/c0$b;-><init>(Loi/a;Loi/l;)V

    .line 61
    .line 62
    .line 63
    iput v2, p0, Lb9/c0;->a:I

    .line 64
    .line 65
    invoke-virtual {v4, p1, p0}, LQj/w;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-ne p0, v0, :cond_2

    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0
.end method
