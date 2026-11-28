.class public final Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;->a:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;-><init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    if-ne v2, v3, :cond_2

    .line 35
    .line 36
    iget-boolean p1, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->b:Z

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->a:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    move v1, p1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 57
    .line 58
    sget-object p2, LXj/b;->b:LXj/b;

    .line 59
    .line 60
    new-instance v2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$b;

    .line 61
    .line 62
    const/4 v4, 0x2

    .line 63
    const/4 v5, 0x0

    .line 64
    invoke-direct {v2, v4, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 65
    .line 66
    .line 67
    iput-object p0, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->a:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;

    .line 68
    .line 69
    iput-boolean p1, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->b:Z

    .line 70
    .line 71
    iput v3, v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->e:I

    .line 72
    .line 73
    invoke-static {p2, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    if-ne p2, v1, :cond_1

    .line 78
    .line 79
    return-object v1

    .line 80
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;->a:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 87
    .line 88
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;)LQj/j0;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    :cond_4
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    move-object v0, p1

    .line 97
    check-cast v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 98
    .line 99
    const/4 v8, 0x0

    .line 100
    const/4 v9, 0x0

    .line 101
    const/4 v3, 0x0

    .line 102
    const/4 v4, 0x0

    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v6, 0x0

    .line 105
    const/4 v7, 0x0

    .line 106
    const/16 v10, 0x1fc

    .line 107
    .line 108
    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-interface {p0, p1, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_4

    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;->c(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
