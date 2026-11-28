.class public final Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a$a$a;
    }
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
.field public final synthetic a:Lcom/apple/android/music/commerce/activities/SonosAppleFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/activities/SonosAppleFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a$a;->a:Lcom/apple/android/music/commerce/activities/SonosAppleFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    iget-object p1, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 4
    .line 5
    sget-object p2, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a$a$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    aget p1, p2, p1

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    if-ne p1, p2, :cond_3

    .line 15
    .line 16
    invoke-static {}, LA/b;->g()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a$a;->a:Lcom/apple/android/music/commerce/activities/SonosAppleFragment;

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->e1()Lcom/apple/android/music/commerce/SonosViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string p2, "User Cancelled"

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/SonosViewModel;->getErrorIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->d1(ILandroid/content/Intent;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    sget-object p1, LQb/a;->a:LQb/a;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {}, LQb/a;->j()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->f1()V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    instance-of p1, p0, Lcom/apple/android/music/commerce/activities/p;

    .line 59
    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    check-cast p0, Lcom/apple/android/music/commerce/activities/p;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const/4 p0, 0x0

    .line 66
    :goto_0
    if-eqz p0, :cond_3

    .line 67
    .line 68
    new-instance p1, Lcom/apple/android/music/utils/K0;

    .line 69
    .line 70
    const-string p2, "sonosauth"

    .line 71
    .line 72
    invoke-direct {p1, p2}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method
