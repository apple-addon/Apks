.class public final Lcom/apple/android/music/commerce/fragments/n$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/fragments/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/fragments/n$a$a;
    }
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
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/p;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/fragments/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/n$a;->a:Lcom/apple/android/music/commerce/fragments/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP9/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/commerce/fragments/n$a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/fragments/n$a$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/fragments/n$a$b;->d:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/fragments/n$a$b;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/fragments/n$a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/fragments/n$a$b;-><init>(Lcom/apple/android/music/commerce/fragments/n$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/fragments/n$a$b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/fragments/n$a$b;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/n$a$b;->a:Lcom/apple/android/music/commerce/fragments/n$a;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 55
    .line 56
    sget-object v2, Lcom/apple/android/music/commerce/fragments/n$a$a;->a:[I

    .line 57
    .line 58
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    aget p2, v2, p2

    .line 63
    .line 64
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/n$a;->a:Lcom/apple/android/music/commerce/fragments/p;

    .line 65
    .line 66
    const/4 v4, 0x2

    .line 67
    iget-object v5, v2, Lcom/apple/android/music/commerce/fragments/p;->a:Ljava/lang/String;

    .line 68
    .line 69
    if-eq p2, v3, :cond_7

    .line 70
    .line 71
    if-eq p2, v4, :cond_3

    .line 72
    .line 73
    new-instance p0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string p2, "listenToAppEvents: unhandled event "

    .line 76
    .line 77
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-static {v5, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    invoke-static {p0}, LNj/K;->c(I)V

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    iget-object p0, p1, LP9/a;->b:Ljava/lang/Object;

    .line 98
    .line 99
    const-string p1, "null cannot be cast to non-null type com.apple.android.music.notifications.SubscriptionStatusData"

    .line 100
    .line 101
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    check-cast p0, LP9/i;

    .line 105
    .line 106
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/p;->h1(LP9/i;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-nez p1, :cond_6

    .line 111
    .line 112
    iget-object p0, p0, LP9/i;->c:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 113
    .line 114
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-eqz p0, :cond_4

    .line 119
    .line 120
    invoke-static {p0}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    const/4 p0, 0x0

    .line 126
    :goto_1
    sget-object p1, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 127
    .line 128
    if-ne p0, p1, :cond_5

    .line 129
    .line 130
    const/4 p0, 0x3

    .line 131
    invoke-static {v2, p0}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/p;->k1()V

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/p;->k1()V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_7
    invoke-static {}, LA/b;->g()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_9

    .line 148
    .line 149
    sget-object p1, LQb/a;->a:LQb/a;

    .line 150
    .line 151
    iput-object p0, v0, Lcom/apple/android/music/commerce/fragments/n$a$b;->a:Lcom/apple/android/music/commerce/fragments/n$a;

    .line 152
    .line 153
    iput v3, v0, Lcom/apple/android/music/commerce/fragments/n$a$b;->d:I

    .line 154
    .line 155
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    invoke-static {p1, v3, v0, v4}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-ne p1, v1, :cond_8

    .line 163
    .line 164
    return-object v1

    .line 165
    :cond_8
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/n$a;->a:Lcom/apple/android/music/commerce/fragments/p;

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/p;->onSignInSuccessful()V

    .line 168
    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_9
    const-string p0, " listenToAppEvents: not logged in"

    .line 172
    .line 173
    invoke-static {v5, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    invoke-static {p0}, LNj/K;->c(I)V

    .line 178
    .line 179
    .line 180
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/n$a;->c(LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
