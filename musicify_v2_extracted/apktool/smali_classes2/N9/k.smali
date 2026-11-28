.class public final LN9/k;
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
    c = "com.apple.android.music.navigation.deeplink.handlers.SongDeepLinkHandler$handleSongUri$1"
    f = "SongDeepLinkHandler.kt"
    l = {
        0x35
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/fragment/app/t;

.field public final synthetic d:Landroid/net/Uri;

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/fragment/app/t;Landroid/net/Uri;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/fragment/app/t;",
            "Landroid/net/Uri;",
            "Landroid/os/Bundle;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LN9/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN9/k;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LN9/k;->c:Landroidx/fragment/app/t;

    .line 4
    .line 5
    iput-object p3, p0, LN9/k;->d:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p4, p0, LN9/k;->e:Landroid/os/Bundle;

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
    new-instance v0, LN9/k;

    .line 2
    .line 3
    iget-object v3, p0, LN9/k;->d:Landroid/net/Uri;

    .line 4
    .line 5
    iget-object v4, p0, LN9/k;->e:Landroid/os/Bundle;

    .line 6
    .line 7
    iget-object v1, p0, LN9/k;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LN9/k;->c:Landroidx/fragment/app/t;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LN9/k;-><init>(Ljava/lang/String;Landroidx/fragment/app/t;Landroid/net/Uri;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LN9/k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LN9/k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LN9/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LN9/k;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LN9/k;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LN9/k;->c:Landroidx/fragment/app/t;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/E;->a:Lcom/apple/android/music/navigation/deeplink/E;

    .line 30
    .line 31
    iput v4, p0, LN9/k;->a:I

    .line 32
    .line 33
    invoke-virtual {p1, v2, v3, p0}, Lcom/apple/android/music/navigation/deeplink/E;->a(Ljava/lang/String;Landroidx/fragment/app/t;Lgi/c;)Ljava/lang/Object;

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
    check-cast p1, Lcom/apple/android/music/navigation/deeplink/E$a;

    .line 41
    .line 42
    iget-object v0, v3, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 43
    .line 44
    iget-object v0, v0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 45
    .line 46
    sget-object v1, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    sget-object p1, LN9/l;->a:LN9/l;

    .line 55
    .line 56
    iget-object p0, p0, LN9/k;->d:Landroid/net/Uri;

    .line 57
    .line 58
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3
    iget-object p0, p0, LN9/k;->e:Landroid/os/Bundle;

    .line 65
    .line 66
    if-nez p1, :cond_4

    .line 67
    .line 68
    sget-object p1, LN9/l;->b:Ljava/lang/String;

    .line 69
    .line 70
    new-instance v0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v1, "handleSongUri: failed to resolve parent album for song "

    .line 73
    .line 74
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v1, ", navigating without it"

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {p1}, LNj/K;->c(I)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    iget-object v0, p1, Lcom/apple/android/music/navigation/deeplink/E$a;->a:Ljava/lang/String;

    .line 98
    .line 99
    const-string v1, "adamId"

    .line 100
    .line 101
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p1, Lcom/apple/android/music/navigation/deeplink/E$a;->b:Ljava/lang/String;

    .line 105
    .line 106
    const-string v0, "url"

    .line 107
    .line 108
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :goto_1
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/b;

    .line 112
    .line 113
    sget-object p1, LN9/l;->a:LN9/l;

    .line 114
    .line 115
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    sget-object p1, LN9/l;->c:Lcom/apple/android/music/navigation/deeplink/j;

    .line 119
    .line 120
    iget v1, p1, Lcom/apple/android/music/navigation/deeplink/j;->c:I

    .line 121
    .line 122
    const/4 v4, 0x0

    .line 123
    const/4 v5, 0x0

    .line 124
    iget-object v3, p1, Lcom/apple/android/music/navigation/deeplink/j;->d:Lcom/apple/android/music/common/z;

    .line 125
    .line 126
    const/16 v6, 0x18

    .line 127
    .line 128
    move-object v2, p0

    .line 129
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 130
    .line 131
    .line 132
    sget-object p0, LM9/p;->f:LPj/c;

    .line 133
    .line 134
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0
.end method
