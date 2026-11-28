.class public final LZ5/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ5/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ5/b$a;,
        LZ5/b$b;
    }
.end annotation


# instance fields
.field public final a:LZ5/p;

.field public final b:Li6/k;

.field public final c:LZj/i;

.field public final d:LZ5/l;


# direct methods
.method public constructor <init>(LZ5/p;Li6/k;LZj/i;LZ5/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ5/b;->a:LZ5/p;

    .line 5
    .line 6
    iput-object p2, p0, LZ5/b;->b:Li6/k;

    .line 7
    .line 8
    iput-object p3, p0, LZ5/b;->c:LZj/i;

    .line 9
    .line 10
    iput-object p4, p0, LZ5/b;->d:LZ5/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, LZ5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LZ5/c;

    .line 7
    .line 8
    iget v1, v0, LZ5/c;->e:I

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
    iput v1, v0, LZ5/c;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LZ5/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LZ5/c;-><init>(LZ5/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LZ5/c;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LZ5/c;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LZ5/c;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, LZj/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_5

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LZ5/c;->b:LZj/i;

    .line 58
    .line 59
    iget-object v2, v0, LZ5/c;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v2, LZ5/b;

    .line 62
    .line 63
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object p1, p0

    .line 67
    move-object p0, v2

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iput-object p0, v0, LZ5/c;->a:Ljava/lang/Object;

    .line 73
    .line 74
    iget-object p1, p0, LZ5/b;->c:LZj/i;

    .line 75
    .line 76
    iput-object p1, v0, LZ5/c;->b:LZj/i;

    .line 77
    .line 78
    iput v4, v0, LZ5/c;->e:I

    .line 79
    .line 80
    invoke-virtual {p1, v0}, LZj/g;->c(Lgi/c;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-ne v2, v1, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    :goto_1
    :try_start_1
    new-instance v2, LZ5/d;

    .line 88
    .line 89
    invoke-direct {v2, p0}, LZ5/d;-><init>(LZ5/b;)V

    .line 90
    .line 91
    .line 92
    iput-object p1, v0, LZ5/c;->a:Ljava/lang/Object;

    .line 93
    .line 94
    const/4 p0, 0x0

    .line 95
    iput-object p0, v0, LZ5/c;->b:LZj/i;

    .line 96
    .line 97
    iput v3, v0, LZ5/c;->e:I

    .line 98
    .line 99
    sget-object v3, Lei/f;->a:Lei/f;

    .line 100
    .line 101
    new-instance v4, LNj/o0;

    .line 102
    .line 103
    invoke-direct {v4, v2, p0}, LNj/o0;-><init>(LZ5/d;Lkotlin/coroutines/Continuation;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v3, v4, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 110
    if-ne p0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v5, p1

    .line 114
    move-object p1, p0

    .line 115
    move-object p0, v5

    .line 116
    :goto_3
    :try_start_2
    check-cast p1, LZ5/g;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 117
    .line 118
    invoke-interface {p0}, LZj/e;->release()V

    .line 119
    .line 120
    .line 121
    return-object p1

    .line 122
    :goto_4
    move-object v5, p1

    .line 123
    move-object p1, p0

    .line 124
    move-object p0, v5

    .line 125
    goto :goto_5

    .line 126
    :catchall_1
    move-exception p0

    .line 127
    goto :goto_4

    .line 128
    :goto_5
    invoke-interface {p0}, LZj/e;->release()V

    .line 129
    .line 130
    .line 131
    throw p1
.end method
