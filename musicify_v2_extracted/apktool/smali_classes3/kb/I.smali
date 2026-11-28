.class public final Lkb/I;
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
    c = "com.apple.android.music.storeapi.adapters.StoreApiRxBridge$executeRawRequest$1$job$1"
    f = "StoreApiRxBridge.kt"
    l = {
        0x42
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/util/HashMap;

.field public final synthetic e:LMh/a$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;LMh/a$a;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lkb/I;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lkb/I;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lkb/I;->d:Ljava/util/HashMap;

    .line 6
    .line 7
    iput-object p4, p0, Lkb/I;->e:LMh/a$a;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lkb/I;

    .line 2
    .line 3
    iget-object v4, p0, Lkb/I;->e:LMh/a$a;

    .line 4
    .line 5
    iget-object v1, p0, Lkb/I;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lkb/I;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lkb/I;->d:Ljava/util/HashMap;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lkb/I;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;LMh/a$a;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lkb/I;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lkb/I;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lkb/I;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lkb/I;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lkb/I;->e:LMh/a$a;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :catch_0
    move-exception p0

    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :try_start_1
    iget-object p1, p0, Lkb/I;->b:Ljava/lang/String;

    .line 32
    .line 33
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v1, "toUpperCase(...)"

    .line 40
    .line 41
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    sparse-switch v1, :sswitch_data_0

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :sswitch_0
    const-string v1, "DELETE"

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_2

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Delete:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :sswitch_1
    const-string v1, "PATCH"

    .line 65
    .line 66
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Patch:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :sswitch_2
    const-string v1, "POST"

    .line 77
    .line 78
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_4

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :sswitch_3
    const-string v1, "HEAD"

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_5

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Head:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :sswitch_4
    const-string v1, "PUT"

    .line 101
    .line 102
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_6

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_6
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Put:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :sswitch_5
    const-string v1, "OPTIONS"

    .line 113
    .line 114
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_7

    .line 119
    .line 120
    :goto_0
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_7
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Options:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 124
    .line 125
    :goto_1
    new-instance v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 126
    .line 127
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 128
    .line 129
    .line 130
    iget-object v4, p0, Lkb/I;->c:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    const-string v5, "parse(...)"

    .line 137
    .line 138
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v4}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v1, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 149
    iget-object v1, p0, Lkb/I;->d:Ljava/util/HashMap;

    .line 150
    .line 151
    if-eqz v1, :cond_8

    .line 152
    .line 153
    :try_start_2
    invoke-virtual {p1, v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->addHeaders(Ljava/util/Map;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 154
    .line 155
    .line 156
    :cond_8
    sget-object v1, Lsb/d;->a:Lsb/d$b;

    .line 157
    .line 158
    invoke-static {}, Lsb/d$a;->a()Lsb/c;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iput v3, p0, Lkb/I;->a:I

    .line 167
    .line 168
    invoke-interface {v1, p1, p0}, Lsb/c;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    if-ne p1, v0, :cond_9

    .line 173
    .line 174
    return-object v0

    .line 175
    :cond_9
    :goto_2
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 176
    .line 177
    invoke-virtual {v2, p1}, LMh/a$a;->a(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :goto_3
    invoke-virtual {v2, p0}, LMh/a$a;->c(Ljava/lang/Throwable;)Z

    .line 182
    .line 183
    .line 184
    :catch_1
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object p0

    .line 187
    :sswitch_data_0
    .sparse-switch
        -0x1faded82 -> :sswitch_5
        0x136ef -> :sswitch_4
        0x21c5e0 -> :sswitch_3
        0x2590a0 -> :sswitch_2
        0x4862828 -> :sswitch_1
        0x77f979ab -> :sswitch_0
    .end sparse-switch
.end method
