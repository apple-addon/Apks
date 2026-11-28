.class public final Lcom/apple/android/music/mli/MLIViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mli/MLIViewModel;->parseData(Ljava/lang/String;)V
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
    c = "com.apple.android.music.mli.MLIViewModel$parseData$1"
    f = "MLIViewModel.kt"
    l = {
        0x72
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/apple/android/music/mli/MLIViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mli/MLIViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mli/MLIViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->b:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->f:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->g:Lcom/apple/android/music/mli/MLIViewModel;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/mli/MLIViewModel$f;

    .line 2
    .line 3
    iget-object v5, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->f:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v6, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->g:Lcom/apple/android/music/mli/MLIViewModel;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->b:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->d:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->e:Ljava/lang/String;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/mli/MLIViewModel$f;-><init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mli/MLIViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput v2, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->a:I

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->b:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->c:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, v1, v2, p0}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->getBabyToken(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->getError()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    move-object v1, v0

    .line 51
    :goto_1
    if-nez v1, :cond_6

    .line 52
    .line 53
    if-eqz p1, :cond_4

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->getCode()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :cond_4
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    if-eqz v0, :cond_7

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_5

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_5
    new-instance p1, Lcom/apple/android/music/mli/g;

    .line 72
    .line 73
    invoke-direct {p1}, Lcom/apple/android/music/mli/g;-><init>()V

    .line 74
    .line 75
    .line 76
    new-instance v1, Lcom/apple/android/music/mli/g$c;

    .line 77
    .line 78
    invoke-direct {v1}, Lcom/apple/android/music/mli/g$c;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v1, p1, Lcom/apple/android/music/mli/g;->a:Lcom/apple/android/music/mli/g$c;

    .line 82
    .line 83
    iput-object v0, v1, Lcom/apple/android/music/mli/g$c;->a:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->e:Ljava/lang/String;

    .line 86
    .line 87
    iput-object v0, v1, Lcom/apple/android/music/mli/g$c;->b:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->f:Ljava/lang/String;

    .line 90
    .line 91
    iput-object v0, p1, Lcom/apple/android/music/mli/g;->b:Ljava/lang/String;

    .line 92
    .line 93
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel$f;->g:Lcom/apple/android/music/mli/MLIViewModel;

    .line 94
    .line 95
    invoke-static {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->access$callBridgeReply(Lcom/apple/android/music/mli/MLIViewModel;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_6
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->getError()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    new-instance v0, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string v1, "Itunes auth = getBaby token error "

    .line 110
    .line 111
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-static {p0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    invoke-static {p0}, LNj/K;->c(I)V

    .line 126
    .line 127
    .line 128
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0
.end method
