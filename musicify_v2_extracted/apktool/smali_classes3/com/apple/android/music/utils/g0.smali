.class public final Lcom/apple/android/music/utils/g0;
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
    c = "com.apple.android.music.utils.ExtensionsKt$collectFamilyErrors$1"
    f = "Extensions.kt"
    l = {
        0xb7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/fragment/a;

.field public final synthetic c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/common/viewmodel/a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/common/viewmodel/a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/a;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/fragment/a;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/a;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/a;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/utils/g0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/g0;->b:Lcom/apple/android/music/common/fragment/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/g0;->c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/g0;->d:Loi/l;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/utils/g0;->e:Loi/l;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/utils/g0;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/utils/g0;->d:Loi/l;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/utils/g0;->e:Loi/l;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/utils/g0;->b:Lcom/apple/android/music/common/fragment/a;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/utils/g0;->c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/utils/g0;-><init>(Lcom/apple/android/music/common/fragment/a;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/g0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/g0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/g0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/utils/g0;->a:I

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
    sget-object p1, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/utils/g0$a;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/utils/g0;->c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 30
    .line 31
    iget-object v4, p0, Lcom/apple/android/music/utils/g0;->d:Loi/l;

    .line 32
    .line 33
    iget-object v5, p0, Lcom/apple/android/music/utils/g0;->e:Loi/l;

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-direct {v1, v3, v4, v5, v6}, Lcom/apple/android/music/utils/g0$a;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    iput v2, p0, Lcom/apple/android/music/utils/g0;->a:I

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/utils/g0;->b:Lcom/apple/android/music/common/fragment/a;

    .line 42
    .line 43
    invoke-static {v2, p1, v1, p0}, Landroidx/lifecycle/P;->b(Landroidx/lifecycle/C;Landroidx/lifecycle/u$b;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-ne p0, v0, :cond_2

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method
