.class public final Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/lang/Throwable;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$setToggle$2$1"
    f = "FamilyMemberDetailsViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;->a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Throwable;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;->a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 10
    .line 11
    invoke-direct {p1, p0, p3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$h$a;->a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)LQj/j0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    move-object v0, p1

    .line 17
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static {v0, v2, v3, v1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {p0, p1, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
