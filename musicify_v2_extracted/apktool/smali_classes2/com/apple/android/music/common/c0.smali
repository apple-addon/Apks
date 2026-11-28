.class public final Lcom/apple/android/music/common/c0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1"
    f = "MainActivity.kt"
    l = {
        0x1af,
        0x476,
        0x1b4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/MainActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainActivity;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/c0;->b:Lcom/apple/android/music/common/MainActivity;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/common/c0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/c0;->b:Lcom/apple/android/music/common/MainActivity;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/common/c0;-><init>(Lcom/apple/android/music/common/MainActivity;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/c0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/c0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/c0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/c0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/common/c0;->b:Lcom/apple/android/music/common/MainActivity;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v6, :cond_2

    .line 14
    .line 15
    if-eq v1, v5, :cond_1

    .line 16
    .line 17
    if-ne v1, v4, :cond_0

    .line 18
    .line 19
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :catchall_0
    move-exception v0

    .line 25
    move-object p0, v0

    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget p1, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/activities/p;->V()Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->onPrivacyPagePending()V

    .line 54
    .line 55
    .line 56
    :try_start_2
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/activities/p;->V()Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->getOffersOrStorePagesVisible()LQj/g;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getAnyDialogVisible()LQj/g;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    new-instance v7, Lcom/apple/android/music/common/c0$a;

    .line 73
    .line 74
    invoke-direct {v7, v4, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    new-instance v8, LQj/f0;

    .line 78
    .line 79
    invoke-direct {v8, p1, v1, v7}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 80
    .line 81
    .line 82
    new-instance p1, Lcom/apple/android/music/common/c0$b;

    .line 83
    .line 84
    invoke-direct {p1, v5, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 85
    .line 86
    .line 87
    iput v6, p0, Lcom/apple/android/music/common/c0;->a:I

    .line 88
    .line 89
    invoke-static {v8, p1, p0}, Lcom/apple/android/music/library3/Q0;->w(LQj/g;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v0, :cond_4

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_4
    :goto_0
    iget-object v6, v2, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 97
    .line 98
    sget-object v7, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    .line 99
    .line 100
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 101
    .line 102
    sget-object p1, LUj/q;->a:LOj/e;

    .line 103
    .line 104
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {v9, p1}, LNj/C;->o0(Lei/e;)Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-nez v8, :cond_6

    .line 117
    .line 118
    iget-object p1, v6, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 119
    .line 120
    sget-object v1, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 121
    .line 122
    if-eq p1, v1, :cond_5

    .line 123
    .line 124
    invoke-virtual {p1, v7}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-ltz p1, :cond_6

    .line 129
    .line 130
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    :goto_1
    move-object v11, p0

    .line 133
    goto :goto_2

    .line 134
    :cond_5
    new-instance p0, Landroidx/lifecycle/y;

    .line 135
    .line 136
    invoke-direct {p0, v3}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0

    .line 140
    :cond_6
    new-instance v10, Lcom/apple/android/music/common/c0$c;

    .line 141
    .line 142
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 143
    .line 144
    .line 145
    iput v5, p0, Lcom/apple/android/music/common/c0;->a:I

    .line 146
    .line 147
    move-object v11, p0

    .line 148
    invoke-static/range {v6 .. v11}, Landroidx/lifecycle/k0;->a(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLOj/e;Loi/a;Lgi/i;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-ne p0, v0, :cond_7

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_7
    :goto_2
    iput v4, v11, Lcom/apple/android/music/common/c0;->a:I

    .line 156
    .line 157
    invoke-static {v2, v11}, Lcom/apple/android/music/common/MainActivity;->e1(Lcom/apple/android/music/common/MainActivity;Lcom/apple/android/music/common/c0;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 161
    if-ne p0, v0, :cond_8

    .line 162
    .line 163
    :goto_3
    return-object v0

    .line 164
    :cond_8
    :goto_4
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 165
    .line 166
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/activities/p;->V()Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->onPrivacyPageSettled()V

    .line 171
    .line 172
    .line 173
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    .line 175
    return-object p0

    .line 176
    :goto_5
    sget p1, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 177
    .line 178
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/activities/p;->V()Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->onPrivacyPageSettled()V

    .line 183
    .line 184
    .line 185
    throw p0
.end method
