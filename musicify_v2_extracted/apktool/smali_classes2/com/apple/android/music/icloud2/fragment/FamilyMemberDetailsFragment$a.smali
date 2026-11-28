.class public final Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->s1(Lz0/n;I)V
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
    c = "com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$ScreenContent$1$1"
    f = "FamilyMemberDetailsFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->b:Lz0/t0;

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
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->b:Lz0/t0;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 6
    .line 7
    invoke-direct {p1, p0, v0, p2}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->e:I

    .line 9
    .line 10
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 25
    .line 26
    .line 27
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
