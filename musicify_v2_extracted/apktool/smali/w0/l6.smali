.class public final synthetic Lw0/l6;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:I

.field public final synthetic c:Lm1/y0;

.field public final synthetic d:Lm1/y0;

.field public final synthetic e:J

.field public final synthetic f:Lm1/d0;

.field public final synthetic g:Lw0/m6;


# direct methods
.method public synthetic constructor <init>(Lm1/y0;ILm1/y0;Lm1/y0;JLm1/d0;Lw0/m6;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/l6;->a:Lm1/y0;

    .line 5
    .line 6
    iput p2, p0, Lw0/l6;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lw0/l6;->c:Lm1/y0;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/l6;->d:Lm1/y0;

    .line 11
    .line 12
    iput-wide p5, p0, Lw0/l6;->e:J

    .line 13
    .line 14
    iput-object p7, p0, Lw0/l6;->f:Lm1/d0;

    .line 15
    .line 16
    iput-object p8, p0, Lw0/l6;->g:Lw0/m6;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, Lw0/l6;->a:Lm1/y0;

    .line 4
    .line 5
    iget v1, v0, Lm1/y0;->b:I

    .line 6
    .line 7
    iget v2, p0, Lw0/l6;->b:I

    .line 8
    .line 9
    sub-int v1, v2, v1

    .line 10
    .line 11
    div-int/lit8 v1, v1, 0x2

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {p1, v0, v3, v1}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 15
    .line 16
    .line 17
    sget v1, Lw0/v;->c:F

    .line 18
    .line 19
    iget-object v4, p0, Lw0/l6;->f:Lm1/d0;

    .line 20
    .line 21
    invoke-interface {v4, v1}, LO1/c;->x0(F)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget v0, v0, Lm1/y0;->a:I

    .line 26
    .line 27
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lw0/l6;->d:Lm1/y0;

    .line 32
    .line 33
    iget v4, v1, Lm1/y0;->a:I

    .line 34
    .line 35
    iget-object v5, p0, Lw0/l6;->g:Lw0/m6;

    .line 36
    .line 37
    iget-object v6, v5, Lw0/m6;->c:LO0/e$a;

    .line 38
    .line 39
    iget-object v7, p0, Lw0/l6;->c:Lm1/y0;

    .line 40
    .line 41
    iget v8, v7, Lm1/y0;->a:I

    .line 42
    .line 43
    iget-wide v9, p0, Lw0/l6;->e:J

    .line 44
    .line 45
    invoke-static {v9, v10}, LO1/a;->h(J)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    sget-object v11, LO1/n;->Ltr:LO1/n;

    .line 50
    .line 51
    invoke-virtual {v6, v8, p0, v11}, LO0/e$a;->a(IILO1/n;)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-ge p0, v0, :cond_0

    .line 56
    .line 57
    sub-int/2addr v0, p0

    .line 58
    :goto_0
    add-int/2addr p0, v0

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    iget v0, v7, Lm1/y0;->a:I

    .line 61
    .line 62
    add-int/2addr v0, p0

    .line 63
    invoke-static {v9, v10}, LO1/a;->h(J)I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    sub-int/2addr v6, v4

    .line 68
    if-le v0, v6, :cond_1

    .line 69
    .line 70
    invoke-static {v9, v10}, LO1/a;->h(J)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    sub-int/2addr v0, v4

    .line 75
    iget v4, v7, Lm1/y0;->a:I

    .line 76
    .line 77
    add-int/2addr v4, p0

    .line 78
    sub-int/2addr v0, v4

    .line 79
    goto :goto_0

    .line 80
    :cond_1
    :goto_1
    sget-object v0, LS/e;->e:LS/e$c;

    .line 81
    .line 82
    iget-object v4, v5, Lw0/m6;->b:LS/e$f;

    .line 83
    .line 84
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    iget v0, v7, Lm1/y0;->b:I

    .line 91
    .line 92
    sub-int v0, v2, v0

    .line 93
    .line 94
    div-int/lit8 v3, v0, 0x2

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_2
    sget-object v0, LS/e;->d:LS/e$b;

    .line 98
    .line 99
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    iget v0, v7, Lm1/y0;->b:I

    .line 106
    .line 107
    sub-int v3, v2, v0

    .line 108
    .line 109
    :cond_3
    :goto_2
    invoke-static {p1, v7, p0, v3}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 110
    .line 111
    .line 112
    invoke-static {v9, v10}, LO1/a;->h(J)I

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    iget v0, v1, Lm1/y0;->a:I

    .line 117
    .line 118
    sub-int/2addr p0, v0

    .line 119
    iget v0, v1, Lm1/y0;->b:I

    .line 120
    .line 121
    sub-int/2addr v2, v0

    .line 122
    div-int/lit8 v2, v2, 0x2

    .line 123
    .line 124
    invoke-static {p1, v1, p0, v2}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 125
    .line 126
    .line 127
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
