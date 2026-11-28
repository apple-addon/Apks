.class public final Lwb/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwb/r;->a:Ljava/lang/String;

    .line 5
    .line 6
    const-class p1, Lwb/r;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lwb/r;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    instance-of p1, p2, Lwb/p;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p2

    .line 6
    check-cast p1, Lwb/p;

    .line 7
    .line 8
    iget v0, p1, Lwb/p;->d:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p1, Lwb/p;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lwb/p;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, Lwb/p;-><init>(Lwb/r;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, p1, Lwb/p;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p1, Lwb/p;->d:I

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
    iget-object p0, p1, Lwb/p;->a:Lwb/r;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Llb/a;->e()Lnb/a;

    .line 58
    .line 59
    .line 60
    iput-object p0, p1, Lwb/p;->a:Lwb/r;

    .line 61
    .line 62
    iput v2, p1, Lwb/p;->d:I

    .line 63
    .line 64
    new-instance p2, LNj/l;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p2, v2, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2}, LNj/l;->s()V

    .line 74
    .line 75
    .line 76
    new-instance p1, LVi/n;

    .line 77
    .line 78
    const/4 v1, 0x1

    .line 79
    invoke-direct {p1, p0, v1}, LVi/n;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, p1}, LNj/l;->u(Loi/l;)V

    .line 83
    .line 84
    .line 85
    new-instance p1, Lwb/q;

    .line 86
    .line 87
    invoke-direct {p1, p0, p2}, Lwb/q;-><init>(Lwb/r;LNj/l;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lwb/r;->a:Ljava/lang/String;

    .line 91
    .line 92
    new-instance v2, Lcom/apple/android/music/utils/S;

    .line 93
    .line 94
    invoke-direct {v2, v1, p1}, Lcom/apple/android/music/utils/S;-><init>(Ljava/lang/String;Loi/l;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v2}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2}, LNj/l;->r()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-ne p2, v0, :cond_3

    .line 105
    .line 106
    return-object v0

    .line 107
    :cond_3
    :goto_1
    check-cast p2, Lxb/d$a;

    .line 108
    .line 109
    iget-object p0, p0, Lwb/r;->b:Ljava/lang/String;

    .line 110
    .line 111
    return-object p2
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v0, 0x0

    .line 13
    :goto_0
    const-class v1, Lwb/r;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_2
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.OpenCommerceUrlAction"

    .line 24
    .line 25
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Lwb/r;

    .line 29
    .line 30
    iget-object p0, p0, Lwb/r;->a:Ljava/lang/String;

    .line 31
    .line 32
    iget-object p1, p1, Lwb/r;->a:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lwb/r;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->OpenCommerceURL:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
