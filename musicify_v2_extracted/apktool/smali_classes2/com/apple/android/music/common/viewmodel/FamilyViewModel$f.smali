.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->addMemberToFamily(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
        ">;",
        "Ljava/lang/String;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$$inlined$flatMapLatest$1"
    f = "FamilyViewModel.kt"
    l = {
        0xbd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/Boolean;

.field public final synthetic l:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->e:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->f:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->g:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->h:Ljava/lang/String;

    .line 10
    .line 11
    iput-boolean p7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->j:Z

    .line 12
    .line 13
    iput-object p8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->k:Ljava/lang/Boolean;

    .line 14
    .line 15
    iput-object p9, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->l:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 16
    .line 17
    const/4 p2, 0x3

    .line 18
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    move-object v1, p3

    .line 4
    check-cast v1, Lkotlin/coroutines/Continuation;

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;

    .line 7
    .line 8
    iget-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->h:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->e:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->f:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->g:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v9, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->l:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 19
    .line 20
    iget-boolean v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->j:Z

    .line 21
    .line 22
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->k:Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;-><init>(Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->b:LQj/h;

    .line 28
    .line 29
    iput-object p2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->c:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, v1

    .line 30
    check-cast v4, Ljava/lang/String;

    .line 31
    .line 32
    new-instance v3, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;

    .line 33
    .line 34
    iget-object v12, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->l:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 35
    .line 36
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->d:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->e:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->f:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->g:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v9, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->h:Ljava/lang/String;

    .line 45
    .line 46
    iget-boolean v10, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->j:Z

    .line 47
    .line 48
    iget-object v11, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->k:Ljava/lang/Boolean;

    .line 49
    .line 50
    const/4 v13, 0x0

    .line 51
    invoke-direct/range {v3 .. v13}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, LQj/m0;

    .line 55
    .line 56
    invoke-direct {v1, v3}, LQj/m0;-><init>(Loi/p;)V

    .line 57
    .line 58
    .line 59
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;->a:I

    .line 60
    .line 61
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, v0, :cond_2

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0
.end method
