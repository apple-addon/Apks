.class public final Lcom/apple/android/music/social/fragments/d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/fragments/d$a;
    }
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
    c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$2$1"
    f = "SocialEditProfileFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;Landroid/content/Context;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/d;->a:Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/d;->b:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/d;->c:Lz0/t0;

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
    new-instance p1, Lcom/apple/android/music/social/fragments/d;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/d;->c:Lz0/t0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/d;->a:Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/d;->b:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lcom/apple/android/music/social/fragments/d;-><init>(Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;Landroid/content/Context;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/fragments/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/fragments/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/fragments/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/d;->c:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v1

    .line 21
    :goto_0
    if-nez v0, :cond_1

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    sget-object v2, Lcom/apple/android/music/social/fragments/d$a;->a:[I

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    aget v0, v2, v0

    .line 32
    .line 33
    :goto_1
    const/4 v2, 0x1

    .line 34
    if-eq v0, v2, :cond_6

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    if-eq v0, v2, :cond_2

    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    if-eq v0, v2, :cond_2

    .line 41
    .line 42
    goto :goto_4

    .line 43
    :cond_2
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 48
    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move-object p1, v1

    .line 55
    :goto_2
    instance-of v0, p1, Ldb/f;

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    move-object v1, p1

    .line 60
    check-cast v1, Ldb/f;

    .line 61
    .line 62
    :cond_4
    if-eqz v1, :cond_5

    .line 63
    .line 64
    iget p1, v1, Ldb/f;->a:I

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_5
    const p1, 0x7f140bbd

    .line 68
    .line 69
    .line 70
    :goto_3
    const/4 v0, 0x0

    .line 71
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/d;->b:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 78
    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/d;->a:Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/c;->dismissAllowingStateLoss()V

    .line 84
    .line 85
    .line 86
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0
.end method
