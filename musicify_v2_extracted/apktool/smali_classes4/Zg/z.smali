.class public final LZg/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZg/y;


# static fields
.field public static final f:D

.field public static final synthetic g:I


# instance fields
.field public final a:Lkg/f;

.field public final b:LQg/g;

.field public final c:Lbh/f;

.field public final d:LJ4/n2;

.field public final e:Lei/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sput-wide v0, LZg/z;->f:D

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Lkg/f;LQg/g;Lbh/f;LJ4/n2;Lei/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZg/z;->a:Lkg/f;

    .line 5
    .line 6
    iput-object p2, p0, LZg/z;->b:LQg/g;

    .line 7
    .line 8
    iput-object p3, p0, LZg/z;->c:Lbh/f;

    .line 9
    .line 10
    iput-object p4, p0, LZg/z;->d:LJ4/n2;

    .line 11
    .line 12
    iput-object p5, p0, LZg/z;->e:Lei/e;

    .line 13
    .line 14
    return-void
.end method

.method public static final b(LZg/z;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LZg/A;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LZg/A;

    .line 10
    .line 11
    iget v1, v0, LZg/A;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LZg/A;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LZg/A;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LZg/A;-><init>(LZg/z;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, LZg/A;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LZg/A;->d:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LZg/A;->a:LZg/z;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-object p0, v0, LZg/A;->a:LZg/z;

    .line 57
    .line 58
    iput v3, v0, LZg/A;->d:I

    .line 59
    .line 60
    iget-object p1, p0, LZg/z;->c:Lbh/f;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lbh/f;->b(Lgi/c;)Ljava/lang/Object;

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
    iget-object p1, p0, LZg/z;->c:Lbh/f;

    .line 70
    .line 71
    iget-object v0, p1, Lbh/f;->a:LDg/a;

    .line 72
    .line 73
    invoke-virtual {v0}, LDg/a;->b()Ljava/lang/Boolean;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    iget-object p1, p1, Lbh/f;->b:Lbh/b;

    .line 85
    .line 86
    invoke-virtual {p1}, Lbh/b;->a()Ljava/lang/Boolean;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_5

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    :cond_5
    :goto_2
    if-nez v3, :cond_6

    .line 97
    .line 98
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    .line 100
    return-object p0

    .line 101
    :cond_6
    iget-object p0, p0, LZg/z;->c:Lbh/f;

    .line 102
    .line 103
    invoke-virtual {p0}, Lbh/f;->a()D

    .line 104
    .line 105
    .line 106
    move-result-wide p0

    .line 107
    sget-wide v0, LZg/z;->f:D

    .line 108
    .line 109
    cmpg-double p0, v0, p0

    .line 110
    .line 111
    if-gtz p0, :cond_7

    .line 112
    .line 113
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 114
    .line 115
    return-object p0

    .line 116
    :cond_7
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 117
    .line 118
    return-object p0
.end method


# virtual methods
.method public final a(LZg/v;)V
    .locals 3

    .line 1
    iget-object v0, p0, LZg/z;->e:Lei/e;

    .line 2
    .line 3
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LZg/z$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, p1, v2}, LZg/z$a;-><init>(LZg/z;LZg/v;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x3

    .line 14
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    return-void
.end method
