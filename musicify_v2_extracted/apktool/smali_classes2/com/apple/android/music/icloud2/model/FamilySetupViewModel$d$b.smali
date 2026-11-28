.class public final Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$d$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$d$b;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;->isEligible()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p1, p2

    .line 18
    :goto_0
    xor-int/lit8 v0, p1, 0x1

    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$d$b;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 24
    .line 25
    invoke-static {p0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LQj/j0;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_1
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    move-object v3, v2

    .line 34
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 35
    .line 36
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    new-instance v3, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 44
    .line 45
    invoke-direct {v3, v4, p2}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;-><init>(Ljava/lang/Boolean;Z)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-static {p0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$get_navigateToFamilyInfo$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LQj/j0;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0
.end method
