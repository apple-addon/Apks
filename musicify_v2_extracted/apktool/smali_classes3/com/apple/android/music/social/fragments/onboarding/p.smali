.class public final Lcom/apple/android/music/social/fragments/onboarding/p;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/fragments/onboarding/p$a;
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
    c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$4$1"
    f = "ProfileSetupStepFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Landroid/content/Context;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->a:Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->b:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->c:Lz0/t0;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->d:Lz0/t0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->e:Lz0/t0;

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
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/p;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->c:Lz0/t0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->a:Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->b:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->d:Lz0/t0;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->e:Lz0/t0;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/social/fragments/onboarding/p;-><init>(Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Landroid/content/Context;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/fragments/onboarding/p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/fragments/onboarding/p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/fragments/onboarding/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->c:Lz0/t0;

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
    const/4 v2, -0x1

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    move v0, v2

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    sget-object v3, Lcom/apple/android/music/social/fragments/onboarding/p$a;->a:[I

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    aget v0, v3, v0

    .line 33
    .line 34
    :goto_1
    if-eq v0, v2, :cond_8

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->d:Lz0/t0;

    .line 38
    .line 39
    if-eq v0, v2, :cond_7

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    const/4 v4, 0x0

    .line 43
    if-eq v0, v2, :cond_6

    .line 44
    .line 45
    const/4 v2, 0x3

    .line 46
    if-eq v0, v2, :cond_2

    .line 47
    .line 48
    const/4 v2, 0x4

    .line 49
    if-eq v0, v2, :cond_2

    .line 50
    .line 51
    invoke-static {v3, v4}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->g1(Lz0/t0;Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_2
    invoke-static {v3, v4}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->g1(Lz0/t0;Z)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 63
    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    move-object p1, v1

    .line 70
    :goto_2
    instance-of v0, p1, Ldb/f;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    move-object v1, p1

    .line 75
    check-cast v1, Ldb/f;

    .line 76
    .line 77
    :cond_4
    if-eqz v1, :cond_5

    .line 78
    .line 79
    iget p1, v1, Ldb/f;->a:I

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_5
    const p1, 0x7f140bbd

    .line 83
    .line 84
    .line 85
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->b:Landroid/content/Context;

    .line 86
    .line 87
    invoke-static {v0, p1, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 92
    .line 93
    .line 94
    if-eqz v1, :cond_8

    .line 95
    .line 96
    iget-object p1, v1, Ldb/f;->b:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz p1, :cond_8

    .line 99
    .line 100
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->e:Lz0/t0;

    .line 101
    .line 102
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_6
    invoke-static {v3, v4}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->g1(Lz0/t0;Z)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/p;->a:Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 110
    .line 111
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-static {p0}, LYb/e;->f1(LYb/e;)Landroid/os/Bundle;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    const/4 v3, 0x0

    .line 120
    const/4 v4, 0x0

    .line 121
    const v1, 0x7f0a0a0b

    .line 122
    .line 123
    .line 124
    const/16 v5, 0xc

    .line 125
    .line 126
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_7
    invoke-static {v3, v2}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->g1(Lz0/t0;Z)V

    .line 131
    .line 132
    .line 133
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object p0
.end method
