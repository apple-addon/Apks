.class public final Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->setRenewalReceiptsEnabled(Z)V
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
    c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setRenewalReceiptsEnabled$2"
    f = "NotificationsSettingsViewModel.kt"
    l = {
        0x191
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->b:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->c:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->b:Z

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->c:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;-><init>(ZLcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->a:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->c:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 7
    .line 8
    iget-boolean v4, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->b:Z

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    if-ne v2, v0, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :try_start_1
    invoke-static {v3}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$isInvoiceSeenByUser$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    sget-object v2, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 34
    .line 35
    new-instance v2, Lcom/apple/android/music/model/InvoiceSettingsResponse;

    .line 36
    .line 37
    invoke-direct {v2, v4, p1}, Lcom/apple/android/music/model/InvoiceSettingsResponse;-><init>(ZZ)V

    .line 38
    .line 39
    .line 40
    sget-object p1, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v5, Lcom/apple/android/music/model/InvoiceSettingsResponse;->Companion:Lcom/apple/android/music/model/InvoiceSettingsResponse$Companion;

    .line 46
    .line 47
    invoke-virtual {v5}, Lcom/apple/android/music/model/InvoiceSettingsResponse$Companion;->serializer()Lbk/c;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {p1, v5, v2}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget-object v2, Lkb/t;->a:Lcom/google/gson/Gson;

    .line 56
    .line 57
    new-instance v2, Lkb/s;

    .line 58
    .line 59
    invoke-direct {v2, p1}, Lkb/s;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance p1, LMh/a;

    .line 63
    .line 64
    invoke-direct {p1, v2}, LMh/a;-><init>(Lzh/p;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {p1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;->a:I

    .line 76
    .line 77
    invoke-static {p1, p0}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v1, :cond_2

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_2
    :goto_0
    const-string p0, "await(...)"

    .line 85
    .line 86
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast p1, Lcom/apple/android/music/model/InvoiceSettingsResponse;

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->isSuccess()Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-eqz p0, :cond_3

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/model/InvoiceSettingsResponse;->isInvoiceDialogSeenByUser()Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    invoke-static {v3, p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$setInvoiceSeenByUser$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    invoke-static {}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    invoke-static {v3}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)LQj/j0;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    :cond_4
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    move-object v5, p1

    .line 117
    check-cast v5, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 118
    .line 119
    xor-int/lit8 v10, v4, 0x1

    .line 120
    .line 121
    const/4 v8, 0x0

    .line 122
    const/4 v9, 0x0

    .line 123
    const/16 v11, 0x5f

    .line 124
    .line 125
    const/4 v6, 0x0

    .line 126
    const/4 v7, 0x0

    .line 127
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-interface {p0, p1, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 135
    if-eqz p1, :cond_4

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :catch_0
    invoke-static {}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    invoke-static {v3}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)LQj/j0;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    :cond_5
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    move-object v5, p1

    .line 150
    check-cast v5, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 151
    .line 152
    xor-int/lit8 v10, v4, 0x1

    .line 153
    .line 154
    const/4 v8, 0x0

    .line 155
    const/4 v9, 0x0

    .line 156
    const/4 v6, 0x0

    .line 157
    const/4 v7, 0x0

    .line 158
    const/16 v11, 0x5f

    .line 159
    .line 160
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-interface {p0, p1, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    if-eqz p1, :cond_5

    .line 169
    .line 170
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0

    .line 173
    :catch_1
    move-exception v0

    .line 174
    move-object p0, v0

    .line 175
    throw p0
.end method
