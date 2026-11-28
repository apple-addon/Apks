.class public final Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$d;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$2$loaded$1"
    f = "RestrictionsSettingsViewModel.kt"
    l = {
        0x71,
        0x72
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/List;

.field public b:Ljava/util/List;

.field public c:I

.field public d:I

.field public final synthetic e:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

.field public final synthetic f:Landroid/app/Application;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Landroid/app/Application;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;",
            "Landroid/app/Application;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->e:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->f:Landroid/app/Application;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->e:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->f:Landroid/app/Application;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;-><init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Landroid/app/Application;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->d:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->c:I

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->b:Ljava/util/List;

    .line 16
    .line 17
    check-cast v1, Ljava/util/List;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->a:Ljava/util/List;

    .line 20
    .line 21
    check-cast p0, Ljava/util/List;

    .line 22
    .line 23
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    move-object v5, p0

    .line 27
    move v7, v0

    .line 28
    :goto_0
    move-object v6, v1

    .line 29
    goto :goto_3

    .line 30
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->b:Ljava/util/List;

    .line 39
    .line 40
    check-cast v1, Ljava/util/List;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->a:Ljava/util/List;

    .line 43
    .line 44
    check-cast v3, Ljava/util/List;

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object v10, v3

    .line 50
    move-object v3, p1

    .line 51
    move-object p1, v10

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p1, LG5/e;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->f:Landroid/app/Application;

    .line 59
    .line 60
    const/4 v4, 0x2

    .line 61
    invoke-direct {p1, v1, v4}, LG5/e;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->e:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 65
    .line 66
    invoke-static {v4, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->access$ratingOptions(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v5, LG5/f;

    .line 71
    .line 72
    const/4 v6, 0x2

    .line 73
    invoke-direct {v5, v1, v6}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v4, v5}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->access$ratingOptions(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    sget-object v4, Lja/L0;->a:Lja/L0;

    .line 81
    .line 82
    move-object v5, p1

    .line 83
    check-cast v5, Ljava/util/List;

    .line 84
    .line 85
    iput-object v5, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->a:Ljava/util/List;

    .line 86
    .line 87
    move-object v5, v1

    .line 88
    check-cast v5, Ljava/util/List;

    .line 89
    .line 90
    iput-object v5, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->b:Ljava/util/List;

    .line 91
    .line 92
    iput v3, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->d:I

    .line 93
    .line 94
    invoke-virtual {v4, p0}, Lja/L0;->b(Lgi/c;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    if-ne v3, v0, :cond_3

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_3
    :goto_1
    check-cast v3, Ljava/lang/Number;

    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    sget-object v4, Lja/L0;->a:Lja/L0;

    .line 108
    .line 109
    move-object v5, p1

    .line 110
    check-cast v5, Ljava/util/List;

    .line 111
    .line 112
    iput-object v5, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->a:Ljava/util/List;

    .line 113
    .line 114
    move-object v5, v1

    .line 115
    check-cast v5, Ljava/util/List;

    .line 116
    .line 117
    iput-object v5, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->b:Ljava/util/List;

    .line 118
    .line 119
    iput v3, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->c:I

    .line 120
    .line 121
    iput v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b$a;->d:I

    .line 122
    .line 123
    invoke-virtual {v4, p0}, Lja/L0;->c(Lgi/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    if-ne p0, v0, :cond_4

    .line 128
    .line 129
    :goto_2
    return-object v0

    .line 130
    :cond_4
    move-object v5, p1

    .line 131
    move v7, v3

    .line 132
    move-object p1, p0

    .line 133
    goto :goto_0

    .line 134
    :goto_3
    check-cast p1, Ljava/lang/Number;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    invoke-static {}, Lja/a1;->k()Z

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    new-instance v4, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$d;

    .line 145
    .line 146
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$d;-><init>(Ljava/util/List;Ljava/util/List;IIZ)V

    .line 147
    .line 148
    .line 149
    return-object v4
.end method
