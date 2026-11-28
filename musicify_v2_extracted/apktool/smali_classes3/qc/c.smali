.class public final Lqc/c;
.super LZ2/f0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqc/c$a;
    }
.end annotation


# static fields
.field public static final c:Lqc/c;

.field public static final d:Ljava/lang/String;

.field public static final e:LZ2/k1$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lqc/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lqc/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lqc/c;->c:Lqc/c;

    .line 7
    .line 8
    const-class v0, Lqc/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lqc/c;->d:Ljava/lang/String;

    .line 15
    .line 16
    sget-object v0, LZ2/k1$a;->a:LZ2/k1$a;

    .line 17
    .line 18
    sput-object v0, Lqc/c;->e:LZ2/k1$a;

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

.method public static h(J)V
    .locals 6

    .line 1
    const-wide/16 v0, 0x4

    .line 2
    .line 3
    cmp-long v0, p0, v0

    .line 4
    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    const-wide/16 v0, 0x2

    .line 8
    .line 9
    cmp-long v0, p0, v0

    .line 10
    .line 11
    if-eqz v0, :cond_9

    .line 12
    .line 13
    const-wide/16 v0, 0x200

    .line 14
    .line 15
    cmp-long v0, p0, v0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_0
    const-wide/16 v0, 0x20

    .line 22
    .line 23
    cmp-long v0, p0, v0

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    const/4 v2, 0x2

    .line 27
    const/4 v3, 0x1

    .line 28
    if-nez v0, :cond_4

    .line 29
    .line 30
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    sget-object p0, Lmc/O;->q:Lz3/w;

    .line 36
    .line 37
    invoke-static {p0}, Lmc/O;->h(Lz3/w;)Lmc/O$c;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object p1, Lqc/c$a;->a:[I

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    aget p0, p1, p0

    .line 48
    .line 49
    if-eq p0, v3, :cond_3

    .line 50
    .line 51
    if-eq p0, v2, :cond_2

    .line 52
    .line 53
    if-ne p0, v1, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    new-instance p0, Lai/n;

    .line 57
    .line 58
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    new-instance p0, LK/f1;

    .line 63
    .line 64
    const/4 p1, 0x5

    .line 65
    invoke-direct {p0, p1}, LK/f1;-><init>(I)V

    .line 66
    .line 67
    .line 68
    const-string p1, "handleSeekForward"

    .line 69
    .line 70
    invoke-static {p1, p0}, Lmc/O;->q(Ljava/lang/String;Loi/l;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/h0;

    .line 75
    .line 76
    const/4 p1, 0x3

    .line 77
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/h0;-><init>(I)V

    .line 78
    .line 79
    .line 80
    const-string p1, "handleSkipNext"

    .line 81
    .line 82
    invoke-static {p1, p0}, Lmc/O;->q(Ljava/lang/String;Loi/l;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_4
    const-wide/16 v4, 0x10

    .line 87
    .line 88
    cmp-long p0, p0, v4

    .line 89
    .line 90
    if-nez p0, :cond_8

    .line 91
    .line 92
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    sget-object p0, Lmc/O;->q:Lz3/w;

    .line 98
    .line 99
    invoke-static {p0}, Lmc/O;->h(Lz3/w;)Lmc/O$c;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    sget-object p1, Lqc/c$a;->a:[I

    .line 104
    .line 105
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    aget p0, p1, p0

    .line 110
    .line 111
    if-eq p0, v3, :cond_7

    .line 112
    .line 113
    if-eq p0, v2, :cond_6

    .line 114
    .line 115
    if-ne p0, v1, :cond_5

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_5
    new-instance p0, Lai/n;

    .line 119
    .line 120
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 121
    .line 122
    .line 123
    throw p0

    .line 124
    :cond_6
    new-instance p0, LK/Z0;

    .line 125
    .line 126
    const/4 p1, 0x5

    .line 127
    invoke-direct {p0, p1}, LK/Z0;-><init>(I)V

    .line 128
    .line 129
    .line 130
    const-string p1, "handleSeekBackward"

    .line 131
    .line 132
    invoke-static {p1, p0}, Lmc/O;->q(Ljava/lang/String;Loi/l;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_7
    new-instance p0, LBa/q;

    .line 137
    .line 138
    const/16 p1, 0x8

    .line 139
    .line 140
    invoke-direct {p0, p1}, LBa/q;-><init>(I)V

    .line 141
    .line 142
    .line 143
    const-string p1, "handleSkipPrevious"

    .line 144
    .line 145
    invoke-static {p1, p0}, Lmc/O;->q(Ljava/lang/String;Loi/l;)V

    .line 146
    .line 147
    .line 148
    :cond_8
    :goto_0
    return-void

    .line 149
    :cond_9
    :goto_1
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 150
    .line 151
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lmc/O;->j()V

    .line 155
    .line 156
    .line 157
    return-void
.end method


# virtual methods
.method public final c()LZ2/k1;
    .locals 0

    .line 1
    sget-object p0, Lqc/c;->e:LZ2/k1$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(Landroid/content/Context;LX2/r;ILjava/lang/Throwable;)V
    .locals 3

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
    sget-object v1, Lqc/c;->d:Ljava/lang/String;

    .line 19
    .line 20
    const-string v2, "TAG"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {v1, p4}, Lmc/O;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    invoke-super {p0, p1, p2, p3, p4}, LZ2/f0;->d(Landroid/content/Context;LX2/r;ILjava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final e(Landroid/content/Context;LX2/r;Lgi/c;)Lfi/a;
    .locals 2

    .line 1
    instance-of p1, p3, Lqc/d;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p3

    .line 6
    check-cast p1, Lqc/d;

    .line 7
    .line 8
    iget p2, p1, Lqc/d;->c:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    and-int v1, p2, v0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    sub-int/2addr p2, v0

    .line 17
    iput p2, p1, Lqc/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lqc/d;

    .line 21
    .line 22
    invoke-direct {p1, p0, p3}, Lqc/d;-><init>(Lqc/c;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, p1, Lqc/d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget p3, p1, Lqc/d;->c:I

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    if-eqz p3, :cond_2

    .line 33
    .line 34
    if-eq p3, v0, :cond_1

    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lqc/b;->a:LH0/h;

    .line 52
    .line 53
    iput v0, p1, Lqc/d;->c:I

    .line 54
    .line 55
    invoke-static {p0, p1}, LZ2/i0;->a(LH0/h;Lgi/c;)Lfi/a;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, p2, :cond_3

    .line 60
    .line 61
    return-object p2

    .line 62
    :cond_3
    :goto_1
    new-instance p0, Lai/h;

    .line 63
    .line 64
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p0
.end method
