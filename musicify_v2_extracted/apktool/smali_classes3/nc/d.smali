.class public final Lnc/d;
.super LZ2/f0;
.source "MusicApp"


# static fields
.field public static final c:Lnc/d;

.field public static final d:Ljava/lang/String;

.field public static final e:LZ2/k1$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lnc/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lnc/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lnc/d;->c:Lnc/d;

    .line 7
    .line 8
    const-class v0, Lnc/d;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lnc/d;->d:Ljava/lang/String;

    .line 15
    .line 16
    sget-object v0, LZ2/k1$a;->a:LZ2/k1$a;

    .line 17
    .line 18
    sput-object v0, Lnc/d;->e:LZ2/k1$a;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LZ2/f0;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final c()LZ2/k1;
    .locals 0

    .line 1
    sget-object p0, Lnc/d;->e:LZ2/k1$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(Landroid/content/Context;LX2/r;ILjava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "glanceId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "throwable"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object v0, Lnc/d;->d:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v0, p4}, Lmc/O;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-super {p0, p1, p2, p3, p4}, LZ2/f0;->d(Landroid/content/Context;LX2/r;ILjava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final e(Landroid/content/Context;LX2/r;Lgi/c;)Lfi/a;
    .locals 5

    .line 1
    instance-of v0, p3, Lnc/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lnc/a;

    .line 7
    .line 8
    iget v1, v0, Lnc/a;->d:I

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
    iput v1, v0, Lnc/a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lnc/a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lnc/a;-><init>(Lnc/d;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lnc/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lnc/a;->d:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-eq v1, v2, :cond_1

    .line 39
    .line 40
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
    :cond_1
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_2
    iget-object p1, v0, Lnc/a;->a:Landroid/content/Context;

    .line 53
    .line 54
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance p0, LZ2/j0;

    .line 62
    .line 63
    invoke-direct {p0, p1}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p2}, LZ2/j0;->b(LX2/r;)I

    .line 67
    .line 68
    .line 69
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const-string p0, "tag"

    .line 75
    .line 76
    sget-object v1, Lnc/d;->d:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, LXj/b;->b:LXj/b;

    .line 82
    .line 83
    new-instance v1, Lnc/c;

    .line 84
    .line 85
    invoke-direct {v1, p1, p2, v3}, Lnc/c;-><init>(Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V

    .line 86
    .line 87
    .line 88
    iput-object p1, v0, Lnc/a;->a:Landroid/content/Context;

    .line 89
    .line 90
    iput v4, v0, Lnc/a;->d:I

    .line 91
    .line 92
    invoke-static {p0, v1, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-ne p0, p3, :cond_4

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    new-instance p2, Lnc/b;

    .line 102
    .line 103
    invoke-direct {p2, p1, p0}, Lnc/b;-><init>(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 104
    .line 105
    .line 106
    new-instance p0, LH0/h;

    .line 107
    .line 108
    const p1, 0x5b85bdbe

    .line 109
    .line 110
    .line 111
    invoke-direct {p0, p1, p2, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 112
    .line 113
    .line 114
    iput-object v3, v0, Lnc/a;->a:Landroid/content/Context;

    .line 115
    .line 116
    iput v2, v0, Lnc/a;->d:I

    .line 117
    .line 118
    invoke-static {p0, v0}, LZ2/i0;->a(LH0/h;Lgi/c;)Lfi/a;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-ne p0, p3, :cond_5

    .line 123
    .line 124
    :goto_2
    return-object p3

    .line 125
    :cond_5
    :goto_3
    new-instance p0, Lai/h;

    .line 126
    .line 127
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 128
    .line 129
    .line 130
    throw p0
.end method
