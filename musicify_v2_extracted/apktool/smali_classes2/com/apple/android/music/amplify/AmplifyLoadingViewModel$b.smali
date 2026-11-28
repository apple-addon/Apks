.class public final Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getRedeemCodeDetails(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b$b;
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
    c = "com.apple.android.music.amplify.AmplifyLoadingViewModel$getRedeemCodeDetails$1"
    f = "AmplifyLoadingViewModel.kt"
    l = {
        0x70
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->c:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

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
    new-instance p1, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->c:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v3, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    move-object v7, p0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 28
    .line 29
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    sput-boolean v1, LJ7/b;->c:Z

    .line 42
    .line 43
    const-class v1, LJ7/b;

    .line 44
    .line 45
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 46
    .line 47
    invoke-virtual {v4, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    monitor-enter v1

    .line 52
    :try_start_0
    sget-object v4, LJ7/b;->d:LJ7/b;

    .line 53
    .line 54
    if-nez v4, :cond_2

    .line 55
    .line 56
    new-instance v4, LJ7/b;

    .line 57
    .line 58
    invoke-direct {v4, p1}, LJ7/b;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    sput-object v4, LJ7/b;->d:LJ7/b;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    move-object p0, v0

    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    monitor-exit v1

    .line 71
    sget-object v4, LJ7/b;->d:LJ7/b;

    .line 72
    .line 73
    if-eqz v4, :cond_b

    .line 74
    .line 75
    iget-object v5, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->b:Ljava/lang/String;

    .line 76
    .line 77
    iput v3, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->a:I

    .line 78
    .line 79
    const/4 v8, 0x2

    .line 80
    const/4 v9, 0x0

    .line 81
    const/4 v6, 0x0

    .line 82
    move-object v7, p0

    .line 83
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/commerce/billing/network/CommerceApi$DefaultImpls;->getRedeemCodeDetails$default(Lcom/apple/android/music/commerce/billing/network/CommerceApi;Ljava/lang/String;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_3

    .line 88
    .line 89
    return-object v0

    .line 90
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    .line 91
    .line 92
    if-eqz p1, :cond_7

    .line 93
    .line 94
    iget-object p0, v7, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->c:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 95
    .line 96
    iget-object v0, v7, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;->b:Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getRedeemActionType()Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    sget-object v4, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b$b;->a:[I

    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    aget v1, v4, v1

    .line 112
    .line 113
    if-eq v1, v3, :cond_6

    .line 114
    .line 115
    const/4 v3, 0x2

    .line 116
    if-ne v1, v3, :cond_5

    .line 117
    .line 118
    invoke-static {}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getBuyParams()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getCode()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    if-nez v1, :cond_4

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_4
    move-object v0, v1

    .line 132
    :goto_2
    invoke-static {p0, v0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$setCodeToUse$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-static {p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$getCodeToUse$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {p0, v0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$redeemCodeSrv(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_5
    new-instance p0, Lai/n;

    .line 144
    .line 145
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 146
    .line 147
    .line 148
    throw p0

    .line 149
    :cond_6
    invoke-static {}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getBuyParams()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getBuyParams()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    if-eqz v0, :cond_7

    .line 160
    .line 161
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    new-instance v1, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b$a;

    .line 166
    .line 167
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b$a;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 168
    .line 169
    .line 170
    const/4 v0, 0x3

    .line 171
    invoke-static {p0, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 172
    .line 173
    .line 174
    :cond_7
    :goto_3
    invoke-static {}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    if-eqz p1, :cond_8

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getBuyParams()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    :cond_8
    if-eqz p1, :cond_9

    .line 183
    .line 184
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getRedeemActionType()Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    :cond_9
    if-eqz p1, :cond_a

    .line 189
    .line 190
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getHasError()Z

    .line 191
    .line 192
    .line 193
    :cond_a
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0

    .line 202
    :cond_b
    const-string p0, "INSTANCE"

    .line 203
    .line 204
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v2

    .line 208
    :goto_4
    monitor-exit v1

    .line 209
    throw p0
.end method
