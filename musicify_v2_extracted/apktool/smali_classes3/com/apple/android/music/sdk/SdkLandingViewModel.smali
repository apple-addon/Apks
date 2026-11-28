.class public final Lcom/apple/android/music/sdk/SdkLandingViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/sdk/SdkLandingViewModel$a;,
        Lcom/apple/android/music/sdk/SdkLandingViewModel$b;,
        Lcom/apple/android/music/sdk/SdkLandingViewModel$c;,
        Lcom/apple/android/music/sdk/SdkLandingViewModel$d;,
        Lcom/apple/android/music/sdk/SdkLandingViewModel$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 \'2\u00020\u0001:\u0005()*+,B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00042\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0082@\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0082@\u00a2\u0006\u0004\u0008\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0004H\u0082@\u00a2\u0006\u0004\u0008\u000e\u0010\u0006J\r\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u001c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010$R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/android/music/sdk/SdkLandingViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "",
        "signIn",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "buyParams",
        "subscribe",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "developerToken",
        "",
        "fetchMusicUserToken",
        "isSubscribed",
        "processResult",
        "()Z",
        "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;",
        "request",
        "execute",
        "(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V",
        "granted",
        "onConsentResult",
        "(Z)V",
        "LQj/j0;",
        "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "LNj/r0;",
        "job",
        "LNj/r0;",
        "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;",
        "resultProcessed",
        "Z",
        "Companion",
        "a",
        "b",
        "c",
        "e",
        "d",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/sdk/SdkLandingViewModel$a;

.field private static final TAG:Ljava/lang/String; = "SdkLandingViewModel"


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;",
            ">;"
        }
    .end annotation
.end field

.field private job:LNj/r0;

.field private request:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

.field private resultProcessed:Z

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->Companion:Lcom/apple/android/music/sdk/SdkLandingViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->state:LQj/x0;

    .line 21
    .line 22
    return-void
.end method

.method public static final synthetic access$fetchMusicUserToken(Lcom/apple/android/music/sdk/SdkLandingViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->fetchMusicUserToken(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/sdk/SdkLandingViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isSubscribed(Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->isSubscribed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$signIn(Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->signIn(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$subscribe(Lcom/apple/android/music/sdk/SdkLandingViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->subscribe(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final fetchMusicUserToken(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;->d:I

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
    iput v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;-><init>(Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;->d:I

    .line 30
    .line 31
    const/16 v3, 0x1f

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v6, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 41
    .line 42
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    if-eqz p1, :cond_b

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-nez p2, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 67
    .line 68
    sget-object p2, LXj/b;->b:LXj/b;

    .line 69
    .line 70
    new-instance v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;

    .line 71
    .line 72
    invoke-direct {v2, p1, v5}, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    iput-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 76
    .line 77
    iput v6, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$g;->d:I

    .line 78
    .line 79
    invoke-static {p2, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-ne p2, v1, :cond_4

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_4
    :goto_1
    check-cast p2, Lkotlin/Pair;

    .line 87
    .line 88
    invoke-virtual {p2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Ljava/lang/CharSequence;

    .line 93
    .line 94
    if-eqz p1, :cond_5

    .line 95
    .line 96
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    :cond_5
    invoke-virtual {p2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Ljava/lang/String;

    .line 105
    .line 106
    if-eqz p1, :cond_9

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_6

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 116
    .line 117
    :cond_7
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    move-object v1, p0

    .line 122
    check-cast v1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 123
    .line 124
    new-instance v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 125
    .line 126
    invoke-virtual {p2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    check-cast v3, Ljava/lang/String;

    .line 131
    .line 132
    if-nez v3, :cond_8

    .line 133
    .line 134
    const-string v3, ""

    .line 135
    .line 136
    :cond_8
    invoke-direct {v2, p1, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const/16 v3, 0x2f

    .line 140
    .line 141
    invoke-static {v1, v4, v2, v5, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v0, p0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-eqz p0, :cond_7

    .line 150
    .line 151
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0

    .line 154
    :cond_9
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 155
    .line 156
    :cond_a
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    move-object p2, p0

    .line 161
    check-cast p2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 162
    .line 163
    sget-object v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$b;->TOKEN_FETCH_FAILED:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 164
    .line 165
    invoke-static {p2, v4, v5, v0, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-interface {p1, p0, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_a

    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_b
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 179
    .line 180
    :cond_c
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    move-object p2, p1

    .line 185
    check-cast p2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 186
    .line 187
    sget-object v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$b;->TOKEN_FETCH_FAILED:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 188
    .line 189
    invoke-static {p2, v4, v5, v0, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    invoke-interface {p0, p1, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    if-eqz p1, :cond_c

    .line 198
    .line 199
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0
.end method

.method private final isSubscribed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;->c:I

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
    iput v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;-><init>(Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, LQb/a;->a:LQb/a;

    .line 52
    .line 53
    iput v2, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$i;->c:I

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    const/4 v1, 0x2

    .line 59
    invoke-static {p0, v2, v0, v1}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, p1, :cond_3

    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-eqz p0, :cond_4

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->getStatus()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    const/4 p0, 0x0

    .line 80
    :goto_2
    if-nez p0, :cond_5

    .line 81
    .line 82
    const-string p0, ""

    .line 83
    .line 84
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_6

    .line 89
    .line 90
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_6
    sget-object p1, Lcom/apple/android/music/model/subscription/MusicStatus;->Companion:Lcom/apple/android/music/model/subscription/MusicStatus$Companion;

    .line 94
    .line 95
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicStatus;->DISABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 96
    .line 97
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/model/subscription/MusicStatus$Companion;->fromString(Ljava/lang/String;Lcom/apple/android/music/model/subscription/MusicStatus;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    sget-object p1, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 102
    .line 103
    if-ne p0, p1, :cond_7

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_7
    const/4 v2, 0x0

    .line 107
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0
.end method

.method private final signIn(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;->d:I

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
    iput v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;-><init>(Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;->d:I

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
    iget-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, LX6/e;->a:LX6/e;

    .line 54
    .line 55
    sget-object v2, Lg7/b$a;->SDK:Lg7/b$a;

    .line 56
    .line 57
    iput-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 58
    .line 59
    iput v3, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$j;->d:I

    .line 60
    .line 61
    const/4 v3, 0x2

    .line 62
    invoke-static {p1, v2, v0, v3}, LX6/e;->c(LX6/e;Lg7/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v1, :cond_3

    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 78
    .line 79
    sget-object v0, LX6/e;->a:LX6/e;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-object v0, LX6/e;->d:LQj/y0;

    .line 85
    .line 86
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 91
    .line 92
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    sget-object v1, Lcom/apple/android/music/utils/StoreListener;->c:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 96
    .line 97
    if-eqz v1, :cond_4

    .line 98
    .line 99
    invoke-virtual {v1, v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_4
    const/4 v0, 0x0

    .line 103
    const/4 v1, 0x0

    .line 104
    if-nez p1, :cond_6

    .line 105
    .line 106
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 107
    .line 108
    :cond_5
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    move-object v2, p0

    .line 113
    check-cast v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 114
    .line 115
    sget-object v3, Lcom/apple/android/music/sdk/SdkLandingViewModel$b;->SIGN_IN_CANCELLED:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 116
    .line 117
    const/16 v4, 0x1f

    .line 118
    .line 119
    invoke-static {v2, v0, v1, v3, v4}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-interface {p1, p0, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    if-eqz p0, :cond_5

    .line 128
    .line 129
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 130
    .line 131
    return-object p0

    .line 132
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 133
    .line 134
    :cond_7
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    move-object v2, p1

    .line 139
    check-cast v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 140
    .line 141
    const/16 v3, 0x3e

    .line 142
    .line 143
    invoke-static {v2, v0, v1, v1, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-interface {p0, p1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-eqz p1, :cond_7

    .line 152
    .line 153
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 154
    .line 155
    return-object p0
.end method

.method private final subscribe(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->e:I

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
    iput v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;-><init>(Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->e:I

    .line 30
    .line 31
    const/16 v3, 0x1f

    .line 32
    .line 33
    const/16 v4, 0x3d

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x2

    .line 39
    const/4 v9, 0x1

    .line 40
    if-eqz v2, :cond_4

    .line 41
    .line 42
    if-eq v2, v9, :cond_3

    .line 43
    .line 44
    if-eq v2, v8, :cond_2

    .line 45
    .line 46
    if-ne v2, v7, :cond_1

    .line 47
    .line 48
    iget-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 49
    .line 50
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 64
    .line 65
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    iget-object p1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->b:Ljava/lang/String;

    .line 70
    .line 71
    iget-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 72
    .line 73
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iput-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 81
    .line 82
    iput-object p1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->b:Ljava/lang/String;

    .line 83
    .line 84
    iput v9, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->e:I

    .line 85
    .line 86
    invoke-direct {p0, v0}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->isSubscribed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    if-ne p2, v1, :cond_5

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_5
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_7

    .line 100
    .line 101
    iget-object p2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 102
    .line 103
    :cond_6
    invoke-interface {p2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    move-object p1, p0

    .line 108
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 109
    .line 110
    invoke-static {p1, v5, v6, v6, v4}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-interface {p2, p0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-eqz p0, :cond_6

    .line 119
    .line 120
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_7
    if-nez p1, :cond_9

    .line 124
    .line 125
    iget-object p2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 126
    .line 127
    :cond_8
    invoke-interface {p2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    move-object p1, p0

    .line 132
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 133
    .line 134
    sget-object v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$b;->NO_SUBSCRIPTION:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 135
    .line 136
    invoke-static {p1, v5, v6, v0, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-interface {p2, p0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    if-eqz p0, :cond_8

    .line 145
    .line 146
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 147
    .line 148
    return-object p0

    .line 149
    :cond_9
    sget-object p2, LQb/a;->a:LQb/a;

    .line 150
    .line 151
    iput-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 152
    .line 153
    iput-object v6, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->b:Ljava/lang/String;

    .line 154
    .line 155
    iput v8, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->e:I

    .line 156
    .line 157
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    invoke-static {p1, v0}, LQb/a;->l(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    if-ne p2, v1, :cond_a

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_a
    :goto_2
    check-cast p2, LQb/g;

    .line 168
    .line 169
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    sget-object p1, LQb/g;->SUCCESS:LQb/g;

    .line 173
    .line 174
    if-eq p2, p1, :cond_d

    .line 175
    .line 176
    iput-object p0, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->a:Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 177
    .line 178
    iput v7, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$k;->e:I

    .line 179
    .line 180
    invoke-direct {p0, v0}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->isSubscribed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    if-ne p2, v1, :cond_b

    .line 185
    .line 186
    :goto_3
    return-object v1

    .line 187
    :cond_b
    :goto_4
    check-cast p2, Ljava/lang/Boolean;

    .line 188
    .line 189
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-nez p1, :cond_d

    .line 194
    .line 195
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 196
    .line 197
    :cond_c
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    move-object p2, p0

    .line 202
    check-cast p2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 203
    .line 204
    sget-object v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$b;->NO_SUBSCRIPTION:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 205
    .line 206
    invoke-static {p2, v5, v6, v0, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-interface {p1, p0, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result p0

    .line 214
    if-eqz p0, :cond_c

    .line 215
    .line 216
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 217
    .line 218
    return-object p0

    .line 219
    :cond_d
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 220
    .line 221
    :cond_e
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    move-object p2, p1

    .line 226
    check-cast p2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 227
    .line 228
    invoke-static {p2, v5, v6, v6, v4}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-interface {p0, p1, p2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result p1

    .line 236
    if-eqz p1, :cond_e

    .line 237
    .line 238
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 239
    .line 240
    return-object p0
.end method


# virtual methods
.method public final execute(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V
    .locals 4

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->request:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->job:LNj/r0;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 21
    .line 22
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 27
    .line 28
    iget-object v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 29
    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    iget-object v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 33
    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    iget-boolean v1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    new-instance v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-direct {v2, v0, p1, p0, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$f;-><init>(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;Lcom/apple/android/music/sdk/SdkLandingViewModel$d;Lcom/apple/android/music/sdk/SdkLandingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x3

    .line 52
    invoke-static {v1, v3, v3, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->job:LNj/r0;

    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onConsentResult(Z)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 6
    .line 7
    :cond_0
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    move-object v2, p0

    .line 12
    check-cast v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 13
    .line 14
    sget-object v3, Lcom/apple/android/music/sdk/SdkLandingViewModel$b;->CONSENT_DENIED:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 15
    .line 16
    const/16 v4, 0x1b

    .line 17
    .line 18
    invoke-static {v2, v0, v1, v3, v4}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {p1, p0, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->_state:LQj/j0;

    .line 30
    .line 31
    :cond_2
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    move-object v3, v2

    .line 36
    check-cast v3, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 37
    .line 38
    const/16 v4, 0x33

    .line 39
    .line 40
    invoke-static {v3, v0, v1, v1, v4}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {p1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->request:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->execute(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    :goto_0
    return-void
.end method

.method public final processResult()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->resultProcessed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel;->resultProcessed:Z

    .line 9
    .line 10
    return v0
.end method
