.class public final Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->s1(Lz0/n;I)V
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
    c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$1$1"
    f = "AddNewMemberFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

.field public final synthetic b:Lf/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf/j<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lf/j;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;",
            "Lf/j<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->b:Lf/j;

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
    new-instance p1, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->b:Lf/j;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;Lf/j;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->hasContactsPermission()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->setContactsPermission(Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->shouldRequestContactsPermission()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment$a;->b:Lf/j;

    .line 40
    .line 41
    const-string v0, "android.permission.READ_CONTACTS"

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {p0, v0, v1}, Lf/j;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->loadRestrictionState(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->loadRemainingMemberSlots(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
