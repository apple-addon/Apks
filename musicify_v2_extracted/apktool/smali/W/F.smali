.class public final synthetic LW/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LW/H;

.field public final synthetic b:LW/H$a;


# direct methods
.method public synthetic constructor <init>(LW/H;LW/H$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/F;->a:LW/H;

    .line 5
    .line 6
    iput-object p2, p0, LW/F;->b:LW/H$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    move p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    and-int/2addr p1, v1

    .line 20
    invoke-interface {v4, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_6

    .line 25
    .line 26
    iget-object p1, p0, LW/F;->a:LW/H;

    .line 27
    .line 28
    iget-object p2, p1, LW/H;->b:LF7/f;

    .line 29
    .line 30
    invoke-virtual {p2}, LF7/f;->invoke()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    move-object v0, p2

    .line 35
    check-cast v0, LW/L;

    .line 36
    .line 37
    iget-object p0, p0, LW/F;->b:LW/H$a;

    .line 38
    .line 39
    iget p2, p0, LW/H$a;->c:I

    .line 40
    .line 41
    invoke-interface {v0}, LW/L;->getItemCount()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    const/4 v2, -0x1

    .line 46
    iget-object v6, p0, LW/H$a;->a:Ljava/lang/Object;

    .line 47
    .line 48
    if-ge p2, v1, :cond_1

    .line 49
    .line 50
    invoke-interface {v0, p2}, LW/L;->f(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    :cond_1
    invoke-interface {v0, v6}, LW/L;->b(Ljava/lang/Object;)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eq p2, v2, :cond_2

    .line 65
    .line 66
    iput p2, p0, LW/H$a;->c:I

    .line 67
    .line 68
    :cond_2
    if-eq p2, v2, :cond_3

    .line 69
    .line 70
    const v1, -0x6339ef97

    .line 71
    .line 72
    .line 73
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p1, LW/H;->a:LL0/f;

    .line 77
    .line 78
    iget-object v3, p0, LW/H$a;->a:Ljava/lang/Object;

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    move v2, p2

    .line 82
    invoke-static/range {v0 .. v5}, LW/K;->b(LW/L;Ljava/lang/Object;ILjava/lang/Object;Lz0/n;I)V

    .line 83
    .line 84
    .line 85
    :goto_1
    invoke-interface {v4}, Lz0/n;->J()V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_3
    const p1, -0x63716822

    .line 90
    .line 91
    .line 92
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :goto_2
    invoke-interface {v4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-nez p1, :cond_4

    .line 105
    .line 106
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 107
    .line 108
    if-ne p2, p1, :cond_5

    .line 109
    .line 110
    :cond_4
    new-instance p2, LK/b0;

    .line 111
    .line 112
    const/4 p1, 0x3

    .line 113
    invoke-direct {p2, p0, p1}, LK/b0;-><init>(Ljava/lang/Object;I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v4, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    check-cast p2, Loi/l;

    .line 120
    .line 121
    invoke-static {v6, p2, v4}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_6
    invoke-interface {v4}, Lz0/n;->I()V

    .line 126
    .line 127
    .line 128
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0
.end method
