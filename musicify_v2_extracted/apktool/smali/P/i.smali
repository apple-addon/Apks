.class public final LP/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/v1;


# instance fields
.field public final a:LP/c;

.field public final b:LI/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/y<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LI/l0;

.field public final d:LO/R0$a;


# direct methods
.method public constructor <init>(LP/c;LI/y;LI/l0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP/i;->a:LP/c;

    .line 5
    .line 6
    iput-object p2, p0, LP/i;->b:LI/y;

    .line 7
    .line 8
    iput-object p3, p0, LP/i;->c:LI/l0;

    .line 9
    .line 10
    sget-object p1, LO/R0;->c:LO/R0$a;

    .line 11
    .line 12
    iput-object p1, p0, LP/i;->d:LO/R0$a;

    .line 13
    .line 14
    return-void
.end method

.method public static final c(LP/i;LO/i1$a;FFLK/a;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p5, LP/h;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p5

    .line 9
    check-cast v0, LP/h;

    .line 10
    .line 11
    iget v1, v0, LP/h;->c:I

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
    iput v1, v0, LP/h;->c:I

    .line 21
    .line 22
    :goto_0
    move-object p5, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance v0, LP/h;

    .line 25
    .line 26
    invoke-direct {v0, p0, p5}, LP/h;-><init>(LP/i;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :goto_1
    iget-object v0, p5, LP/h;->a:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v2, p5, LP/h;->c:I

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_4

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
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/4 v2, 0x0

    .line 61
    cmpg-float v0, v0, v2

    .line 62
    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    cmpg-float v0, v0, v2

    .line 71
    .line 72
    if-nez v0, :cond_4

    .line 73
    .line 74
    :goto_2
    const/16 p0, 0x1c

    .line 75
    .line 76
    invoke-static {p2, p3, p0}, LGj/p;->b(FFI)LI/n;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :cond_4
    iput v3, p5, LP/h;->c:I

    .line 82
    .line 83
    iget-object v0, p0, LP/i;->b:LI/y;

    .line 84
    .line 85
    invoke-static {v0, v2, p3}, LR6/b;->e(LI/y;FF)F

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    cmpl-float v2, v2, v3

    .line 98
    .line 99
    if-ltz v2, :cond_5

    .line 100
    .line 101
    new-instance p0, LJi/d;

    .line 102
    .line 103
    invoke-direct {p0, v0}, LJi/d;-><init>(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_5
    new-instance v0, LO6/a;

    .line 108
    .line 109
    iget-object p0, p0, LP/i;->c:LI/l0;

    .line 110
    .line 111
    invoke-direct {v0, p0}, LO6/a;-><init>(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object p0, v0

    .line 115
    :goto_3
    sget v0, LP/n;->a:F

    .line 116
    .line 117
    move v0, p2

    .line 118
    new-instance p2, Ljava/lang/Float;

    .line 119
    .line 120
    invoke-direct {p2, v0}, Ljava/lang/Float;-><init>(F)V

    .line 121
    .line 122
    .line 123
    move v0, p3

    .line 124
    new-instance p3, Ljava/lang/Float;

    .line 125
    .line 126
    invoke-direct {p3, v0}, Ljava/lang/Float;-><init>(F)V

    .line 127
    .line 128
    .line 129
    invoke-interface/range {p0 .. p5}, LP/b;->a(LO/i1$a;Ljava/lang/Float;Ljava/lang/Float;LK/a;LP/h;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-ne v0, v1, :cond_6

    .line 134
    .line 135
    return-object v1

    .line 136
    :cond_6
    :goto_4
    check-cast v0, LP/a;

    .line 137
    .line 138
    iget-object p0, v0, LP/a;->b:LI/n;

    .line 139
    .line 140
    return-object p0
.end method


# virtual methods
.method public final b(LO/i1$a;FLoi/l;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p4, LP/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LP/g;

    .line 7
    .line 8
    iget v1, v0, LP/g;->c:I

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
    iput v1, v0, LP/g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LP/g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LP/g;-><init>(LP/i;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LP/g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LP/g;->c:I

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput v3, v0, LP/g;->c:I

    .line 52
    .line 53
    invoke-virtual {p0, p1, p2, p3, v0}, LP/i;->d(LO/i1$a;FLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    if-ne p4, v1, :cond_3

    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_3
    :goto_1
    check-cast p4, LP/a;

    .line 61
    .line 62
    iget-object p0, p4, LP/a;->a:Ljava/lang/Float;

    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    const/4 p1, 0x0

    .line 69
    cmpg-float p0, p0, p1

    .line 70
    .line 71
    if-nez p0, :cond_4

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    iget-object p0, p4, LP/a;->b:LI/n;

    .line 75
    .line 76
    invoke-virtual {p0}, LI/n;->d()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Ljava/lang/Number;

    .line 81
    .line 82
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    :goto_2
    new-instance p0, Ljava/lang/Float;

    .line 87
    .line 88
    invoke-direct {p0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 89
    .line 90
    .line 91
    return-object p0
.end method

.method public final d(LO/i1$a;FLoi/l;Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p4, LP/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LP/d;

    .line 7
    .line 8
    iget v1, v0, LP/d;->d:I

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
    iput v1, v0, LP/d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LP/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LP/d;-><init>(LP/i;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LP/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LP/d;->d:I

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
    iget-object p3, v0, LP/d;->a:Loi/l;

    .line 37
    .line 38
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p4, p0, LP/i;->d:LO/R0$a;

    .line 54
    .line 55
    new-instance v4, LP/f;

    .line 56
    .line 57
    const/4 v9, 0x0

    .line 58
    move-object v5, p0

    .line 59
    move-object v8, p1

    .line 60
    move v6, p2

    .line 61
    move-object v7, p3

    .line 62
    invoke-direct/range {v4 .. v9}, LP/f;-><init>(LP/i;FLoi/l;LO/i1$a;Lkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    iput-object v7, v0, LP/d;->a:Loi/l;

    .line 66
    .line 67
    iput v3, v0, LP/d;->d:I

    .line 68
    .line 69
    invoke-static {p4, v4, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p4

    .line 73
    if-ne p4, v1, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    move-object p3, v7

    .line 77
    :goto_1
    check-cast p4, LP/a;

    .line 78
    .line 79
    new-instance p0, Ljava/lang/Float;

    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    invoke-direct {p0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    return-object p4
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LP/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LP/i;

    .line 6
    .line 7
    iget-object v0, p1, LP/i;->c:LI/l0;

    .line 8
    .line 9
    iget-object v1, p0, LP/i;->c:LI/l0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LI/l0;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p1, LP/i;->b:LI/y;

    .line 18
    .line 19
    iget-object v1, p0, LP/i;->b:LI/y;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object p1, p1, LP/i;->a:LP/c;

    .line 28
    .line 29
    iget-object p0, p0, LP/i;->a:LP/c;

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, LP/i;->c:LI/l0;

    .line 2
    .line 3
    invoke-virtual {v0}, LI/l0;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, LP/i;->b:LI/y;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object p0, p0, LP/i;->a:LP/c;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    add-int/2addr p0, v1

    .line 25
    return p0
.end method
