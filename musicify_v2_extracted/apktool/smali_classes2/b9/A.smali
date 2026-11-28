.class public final Lb9/A;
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
    c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationTermsFragment$sendByEmail$1"
    f = "ChildAccountCreationTermsFragment.kt"
    l = {
        0xb8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lb9/x;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lw0/W4;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lb9/x;Ljava/lang/String;Ljava/lang/String;Lw0/W4;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb9/x;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lw0/W4;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lb9/A;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb9/A;->b:Lb9/x;

    .line 2
    .line 3
    iput-object p2, p0, Lb9/A;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lb9/A;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lb9/A;->e:Lw0/W4;

    .line 8
    .line 9
    iput-object p5, p0, Lb9/A;->f:Ljava/lang/String;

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
    new-instance v0, Lb9/A;

    .line 2
    .line 3
    iget-object v4, p0, Lb9/A;->e:Lw0/W4;

    .line 4
    .line 5
    iget-object v5, p0, Lb9/A;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lb9/A;->b:Lb9/x;

    .line 8
    .line 9
    iget-object v2, p0, Lb9/A;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lb9/A;->d:Ljava/lang/String;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lb9/A;-><init>(Lb9/x;Ljava/lang/String;Ljava/lang/String;Lw0/W4;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lb9/A;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lb9/A;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lb9/A;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lb9/A;->a:I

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
    iget-object p1, p0, Lb9/A;->b:Lb9/x;

    .line 26
    .line 27
    invoke-virtual {p1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lb9/A;->d:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p0, Lb9/A;->c:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1, v3, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->sendTOS(Ljava/lang/String;Ljava/lang/String;)LQj/g;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v1, Lb9/A$a;

    .line 40
    .line 41
    iget-object v3, p0, Lb9/A;->f:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v4, p0, Lb9/A;->e:Lw0/W4;

    .line 44
    .line 45
    invoke-direct {v1, v4, v3}, Lb9/A$a;-><init>(Lw0/W4;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput v2, p0, Lb9/A;->a:I

    .line 49
    .line 50
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-ne p0, v0, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method
