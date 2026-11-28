.class public final Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->revokeSelectedApps(Loi/l;)V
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
    c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2"
    f = "SDKLinkedAppsSettingsViewModel.kt"
    l = {
        0x78
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Loi/l;Ljava/util/Set;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->b:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->c:Loi/l;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->d:Ljava/util/Set;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->c:Loi/l;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->d:Ljava/util/Set;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->b:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Loi/l;Ljava/util/Set;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->b:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v4, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 29
    .line 30
    sget-object p1, LXj/b;->b:LXj/b;

    .line 31
    .line 32
    new-instance v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;

    .line 33
    .line 34
    iget-object v5, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->d:Ljava/util/Set;

    .line 35
    .line 36
    invoke-direct {v1, v5, v2, v3}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;-><init>(Ljava/util/Set;Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    iput v4, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->a:I

    .line 40
    .line 41
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 49
    .line 50
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;)LQj/j0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v2, v1

    .line 59
    check-cast v2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 60
    .line 61
    iget-object v4, v2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->a:Ljava/util/List;

    .line 62
    .line 63
    if-eqz v4, :cond_5

    .line 64
    .line 65
    check-cast v4, Ljava/lang/Iterable;

    .line 66
    .line 67
    new-instance v5, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    :cond_4
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_6

    .line 81
    .line 82
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    move-object v7, v6

    .line 87
    check-cast v7, LS9/e;

    .line 88
    .line 89
    move-object v8, p1

    .line 90
    check-cast v8, Ljava/lang/Iterable;

    .line 91
    .line 92
    iget-object v7, v7, LS9/e;->a:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v8, v7}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-nez v7, :cond_4

    .line 99
    .line 100
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    move-object v5, v3

    .line 105
    :cond_6
    move-object v4, p1

    .line 106
    check-cast v4, Ljava/lang/Iterable;

    .line 107
    .line 108
    invoke-static {v4}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    check-cast v4, Ljava/lang/Iterable;

    .line 113
    .line 114
    iget-object v2, v2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 115
    .line 116
    invoke-static {v2, v4}, Lbi/L;->s(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    new-instance v4, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    invoke-direct {v4, v5, v6, v2, v6}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;-><init>(Ljava/util/List;ZLjava/util/Set;Z)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v0, v1, v4}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_3

    .line 131
    .line 132
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    new-instance v0, Ljava/lang/Integer;

    .line 137
    .line 138
    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 139
    .line 140
    .line 141
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->c:Loi/l;

    .line 142
    .line 143
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0
.end method
