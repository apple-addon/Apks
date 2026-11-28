.class public final Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/util/List<",
        "+",
        "Ljava/lang/String;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2$revoked$1"
    f = "SDKLinkedAppsSettingsViewModel.kt"
    l = {
        0x7c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

.field public b:Ljava/util/Collection;

.field public c:Ljava/util/Iterator;

.field public d:Ljava/lang/Object;

.field public e:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

.field public f:I

.field public final synthetic g:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;


# direct methods
.method public constructor <init>(Ljava/util/Set;Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->g:Ljava/util/Set;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->h:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->g:Ljava/util/Set;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->h:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;-><init>(Ljava/util/Set;Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->f:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->e:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->d:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->c:Ljava/util/Iterator;

    .line 15
    .line 16
    iget-object v5, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->b:Ljava/util/Collection;

    .line 17
    .line 18
    check-cast v5, Ljava/util/Collection;

    .line 19
    .line 20
    iget-object v6, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->g:Ljava/util/Set;

    .line 38
    .line 39
    check-cast p1, Ljava/lang/Iterable;

    .line 40
    .line 41
    new-instance v1, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->h:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 51
    .line 52
    move-object v4, p1

    .line 53
    move-object v5, v1

    .line 54
    move-object v1, v3

    .line 55
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    move-object p1, v3

    .line 66
    check-cast p1, Ljava/lang/String;

    .line 67
    .line 68
    iput-object v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 69
    .line 70
    move-object v6, v5

    .line 71
    check-cast v6, Ljava/util/Collection;

    .line 72
    .line 73
    iput-object v6, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->b:Ljava/util/Collection;

    .line 74
    .line 75
    iput-object v4, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->c:Ljava/util/Iterator;

    .line 76
    .line 77
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->d:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->e:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 80
    .line 81
    iput v2, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f$a;->f:I

    .line 82
    .line 83
    invoke-static {v1, p1, p0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->access$revokeAppPermissions(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_2

    .line 88
    .line 89
    return-object v0

    .line 90
    :cond_2
    move-object v6, v1

    .line 91
    :goto_1
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    .line 92
    .line 93
    invoke-static {v1, p1}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->access$isSuccess(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Lcom/apple/android/music/model/BaseResponse;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_3

    .line 98
    .line 99
    invoke-interface {v5, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_3
    move-object v1, v6

    .line 103
    goto :goto_0

    .line 104
    :cond_4
    check-cast v5, Ljava/util/List;

    .line 105
    .line 106
    return-object v5
.end method
