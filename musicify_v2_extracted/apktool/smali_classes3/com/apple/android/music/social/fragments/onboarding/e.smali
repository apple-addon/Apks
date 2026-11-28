.class public final Lcom/apple/android/music/social/fragments/onboarding/e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/fragments/onboarding/e$a;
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
    c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$2$1"
    f = "FollowFriendsStepFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/android/music/model/social/ContactsPageData;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->a:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->b:Lz0/t0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->c:Lz0/t0;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->d:Lz0/t0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->e:Lz0/t0;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->f:Lz0/t0;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/social/fragments/onboarding/e;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->b:Lz0/t0;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->c:Lz0/t0;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->d:Lz0/t0;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->a:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->e:Lz0/t0;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->f:Lz0/t0;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/onboarding/e;-><init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/fragments/onboarding/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/fragments/onboarding/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/fragments/onboarding/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->b:Lz0/t0;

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
    sget-object v3, Lcom/apple/android/music/social/fragments/onboarding/e$a;->a:[I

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
    if-eq v0, v2, :cond_a

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->c:Lz0/t0;

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    if-eq v0, v3, :cond_9

    .line 40
    .line 41
    const/4 v4, 0x2

    .line 42
    const/4 v5, 0x0

    .line 43
    if-eq v0, v4, :cond_2

    .line 44
    .line 45
    invoke-static {v2, v5}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->g1(Lz0/t0;Z)V

    .line 46
    .line 47
    .line 48
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->f:Lz0/t0;

    .line 51
    .line 52
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_5

    .line 56
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->a:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 57
    .line 58
    invoke-virtual {v0}, LYb/e;->e1()V

    .line 59
    .line 60
    .line 61
    invoke-static {v2, v5}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->g1(Lz0/t0;Z)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    move-object v0, v1

    .line 78
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->d:Lz0/t0;

    .line 79
    .line 80
    invoke-interface {v2, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 88
    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 94
    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/apple/android/music/model/social/ContactsPageData;->getContactsToFollow()Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    goto :goto_3

    .line 102
    :cond_4
    move-object v0, v1

    .line 103
    :goto_3
    check-cast v0, Ljava/util/Collection;

    .line 104
    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_7

    .line 112
    .line 113
    :cond_5
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 118
    .line 119
    if-eqz p1, :cond_6

    .line 120
    .line 121
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast p1, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 124
    .line 125
    if-eqz p1, :cond_6

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/model/social/ContactsPageData;->getContactsToInvite()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    :cond_6
    check-cast v1, Ljava/util/Collection;

    .line 132
    .line 133
    if-eqz v1, :cond_8

    .line 134
    .line 135
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_7

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_7
    move v3, v5

    .line 143
    :cond_8
    :goto_4
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/e;->e:Lz0/t0;

    .line 148
    .line 149
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_9
    invoke-static {v2, v3}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->g1(Lz0/t0;Z)V

    .line 154
    .line 155
    .line 156
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object p0
.end method
