.class public final Ltb/b;
.super Ltb/c;
.source "MusicApp"


# instance fields
.field public final synthetic g:Ltb/c$a;


# direct methods
.method public constructor <init>(Ltb/c$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ltb/b;->g:Ltb/c$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ltb/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Request;",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            "Ljava/util/List<",
            "+",
            "Lxb/d;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "response"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "protocolActions"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-super {p0, p1, p2, p3}, Ltb/c;->c(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Ltb/b;->g:Ltb/c$a;

    .line 20
    .line 21
    iget-object p0, p0, Ltb/c$a;->h:Loi/q;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-interface {p0, p1, p2, p3}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public final d(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Ltb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ltb/a;

    .line 7
    .line 8
    iget v1, v0, Ltb/a;->f:I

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
    iput v1, v0, Ltb/a;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ltb/a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ltb/a;-><init>(Ltb/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ltb/a;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ltb/a;->f:I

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
    iget-object p0, v0, Ltb/a;->c:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p1, v0, Ltb/a;->b:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 39
    .line 40
    iget-object v0, v0, Ltb/a;->a:Ltb/b;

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
    iget-object p2, p0, Ltb/b;->g:Ltb/c$a;

    .line 58
    .line 59
    iget-object p2, p2, Ltb/c$a;->a:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz p2, :cond_4

    .line 62
    .line 63
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iput-object p0, v0, Ltb/a;->a:Ltb/b;

    .line 68
    .line 69
    iput-object p1, v0, Ltb/a;->b:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 70
    .line 71
    iput-object p2, v0, Ltb/a;->c:Ljava/lang/String;

    .line 72
    .line 73
    iput v3, v0, Ltb/a;->f:I

    .line 74
    .line 75
    const/4 v3, 0x0

    .line 76
    const/4 v4, 0x3

    .line 77
    invoke-static {v2, v3, v0, v4}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-ne v0, v1, :cond_3

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_3
    move-object v5, v0

    .line 85
    move-object v0, p0

    .line 86
    move-object p0, p2

    .line 87
    move-object p2, v5

    .line 88
    :goto_1
    check-cast p2, Lcom/apple/android/music/storeapi/model/Bag;

    .line 89
    .line 90
    invoke-virtual {p2, p0}, Lcom/apple/android/music/storeapi/model/Bag;->uriFromPath(Ljava/lang/String;)Landroid/net/Uri;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-nez p0, :cond_5

    .line 95
    .line 96
    move-object p0, v0

    .line 97
    :cond_4
    iget-object p2, p0, Ltb/b;->g:Ltb/c$a;

    .line 98
    .line 99
    iget-object p2, p2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 100
    .line 101
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->getUri()Landroid/net/Uri;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    move-object v0, p0

    .line 106
    move-object p0, p2

    .line 107
    :cond_5
    if-eqz p0, :cond_6

    .line 108
    .line 109
    iget-object p2, v0, Ltb/b;->g:Ltb/c$a;

    .line 110
    .line 111
    iget-object p2, p2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 112
    .line 113
    invoke-virtual {p2, p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 114
    .line 115
    .line 116
    :cond_6
    iget-object p0, v0, Ltb/b;->g:Ltb/c$a;

    .line 117
    .line 118
    iget-object p0, p0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 119
    .line 120
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->assignFrom(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
