.class public final Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->A1(Ljava/lang/String;)V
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
    c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$validatePassword$1"
    f = "ICloudMemberEnterPasswordFragment.kt"
    l = {
        0x87
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->d:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->b:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 26
    .line 27
    invoke-virtual {p1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v3, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->c:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->d:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v1, v3, v4}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->validateAppleId(Ljava/lang/String;Ljava/lang/String;)LQj/g;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b$a;

    .line 40
    .line 41
    invoke-direct {v3, p1, v4}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b$a;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iput v2, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$b;->a:I

    .line 45
    .line 46
    invoke-interface {v1, v3, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-ne p0, v0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0
.end method
