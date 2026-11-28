.class public final Lpc/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LX2/s;

.field public final synthetic b:Z

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:F

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LH0/h;

.field public final synthetic j:Lz0/t0;


# direct methods
.method public constructor <init>(LX2/s;ZLandroid/content/Context;Ljava/lang/String;FZLjava/lang/String;LH0/h;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/j;->a:LX2/s;

    .line 5
    .line 6
    iput-boolean p2, p0, Lpc/j;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lpc/j;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lpc/j;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, Lpc/j;->e:F

    .line 13
    .line 14
    iput-boolean p6, p0, Lpc/j;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lpc/j;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lpc/j;->h:LH0/h;

    .line 19
    .line 20
    iput-object p9, p0, Lpc/j;->j:Lz0/t0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    sget-object p1, LX2/j;->a:Lz0/E1;

    .line 27
    .line 28
    invoke-interface {v3, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, LO1/h;

    .line 33
    .line 34
    iget-wide p1, p1, LO1/h;->a:J

    .line 35
    .line 36
    invoke-static {p1, p2}, LO1/h;->c(J)F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    sget p2, Loc/b;->g:F

    .line 41
    .line 42
    invoke-static {p1, p2}, LO1/f;->a(FF)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    sget-object v0, LX2/s$a;->a:LX2/s$a;

    .line 47
    .line 48
    if-ltz p1, :cond_2

    .line 49
    .line 50
    invoke-static {v0, p2}, Lg3/B;->f(LX2/s;F)LX2/s;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-static {v0}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    :goto_1
    iget-object p2, p0, Lpc/j;->a:LX2/s;

    .line 68
    .line 69
    invoke-interface {p2, p1}, LX2/s;->d(LX2/s;)LX2/s;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object p2, LZ2/h;->a:LZ2/h;

    .line 74
    .line 75
    invoke-interface {p1, p2}, LX2/s;->d(LX2/s;)LX2/s;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v4, Lpc/i;

    .line 80
    .line 81
    iget-object v11, p0, Lpc/j;->h:LH0/h;

    .line 82
    .line 83
    iget-object v12, p0, Lpc/j;->j:Lz0/t0;

    .line 84
    .line 85
    iget-boolean v5, p0, Lpc/j;->b:Z

    .line 86
    .line 87
    iget-object v6, p0, Lpc/j;->c:Landroid/content/Context;

    .line 88
    .line 89
    iget-object v7, p0, Lpc/j;->d:Ljava/lang/String;

    .line 90
    .line 91
    iget v8, p0, Lpc/j;->e:F

    .line 92
    .line 93
    iget-boolean v9, p0, Lpc/j;->f:Z

    .line 94
    .line 95
    iget-object v10, p0, Lpc/j;->g:Ljava/lang/String;

    .line 96
    .line 97
    invoke-direct/range {v4 .. v12}, Lpc/i;-><init>(ZLandroid/content/Context;Ljava/lang/String;FZLjava/lang/String;LH0/h;Lz0/t0;)V

    .line 98
    .line 99
    .line 100
    const p0, -0xf96c847

    .line 101
    .line 102
    .line 103
    const/4 p1, 0x1

    .line 104
    invoke-static {p0, p1, v4, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    const/4 v1, 0x0

    .line 109
    const/16 v4, 0x180

    .line 110
    .line 111
    const/4 v5, 0x2

    .line 112
    invoke-static/range {v0 .. v5}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 113
    .line 114
    .line 115
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0
.end method
