.class public final Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$a$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$a$a$a;->a:Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/settings2/model/c;

    .line 2
    .line 3
    sget p2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$a$a$a;->a:Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->onChangeHandled(Lcom/apple/android/music/settings2/model/c;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    sget-object p2, Lcom/apple/android/music/settings2/model/c$b;->a:Lcom/apple/android/music/settings2/model/c$b;

    .line 18
    .line 19
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    instance-of p2, p1, Lcom/apple/android/music/settings2/model/c$c;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    if-eqz p2, :cond_4

    .line 37
    .line 38
    check-cast p1, Lcom/apple/android/music/settings2/model/c$c;

    .line 39
    .line 40
    iget-object p1, p1, Lcom/apple/android/music/settings2/model/c$c;->a:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string p2, "requireActivity(...)"

    .line 47
    .line 48
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, LMa/a$a;->a(Landroidx/fragment/app/t;)Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-nez p1, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 59
    .line 60
    if-eq p1, p2, :cond_2

    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 63
    .line 64
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->parseArguments(Landroid/os/Bundle;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->t1(Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isReady()Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    if-eqz p2, :cond_3

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->restartService()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getIsReadyLiveData()Landroidx/lifecycle/H;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    new-instance v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;

    .line 103
    .line 104
    invoke-direct {v0, p2, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;-><init>(Landroidx/lifecycle/H;Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    sget-object p2, Lcom/apple/android/music/settings2/model/c$a;->a:Lcom/apple/android/music/settings2/model/c$a;

    .line 112
    .line 113
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-eqz p1, :cond_6

    .line 118
    .line 119
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 120
    .line 121
    if-nez p1, :cond_5

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 132
    .line 133
    .line 134
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_6
    new-instance p0, Lai/n;

    .line 138
    .line 139
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 140
    .line 141
    .line 142
    throw p0
.end method
