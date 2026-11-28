.class public final Luc/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:LY2/e;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/B;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Luc/B;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Luc/B;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Luc/B;->d:LY2/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lg3/k;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$Column"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LX2/j;->a:Lz0/E1;

    .line 17
    .line 18
    invoke-interface {v4, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LO1/h;

    .line 23
    .line 24
    iget-wide p1, p1, LO1/h;->a:J

    .line 25
    .line 26
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    sget p2, Loc/b;->f:F

    .line 31
    .line 32
    invoke-static {p1, p2}, LO1/f;->a(FF)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 p2, 0x0

    .line 37
    const/4 p3, 0x1

    .line 38
    if-ltz p1, :cond_0

    .line 39
    .line 40
    move p1, p3

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move p1, p2

    .line 43
    :goto_0
    const v0, -0x2b59c075

    .line 44
    .line 45
    .line 46
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 47
    .line 48
    .line 49
    if-eqz p1, :cond_5

    .line 50
    .line 51
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 52
    .line 53
    sget-object p1, Loc/c;->f:Ll3/f;

    .line 54
    .line 55
    sget-object v7, LX2/j;->e:Lz0/E1;

    .line 56
    .line 57
    invoke-interface {v4, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lf3/a;

    .line 62
    .line 63
    iget-object v0, v0, Lf3/a;->t:Lm3/a;

    .line 64
    .line 65
    const/4 v8, 0x4

    .line 66
    invoke-static {p1, v0, v4, v8}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    iget-object p1, p0, Luc/B;->b:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_1
    :goto_1
    move v3, p3

    .line 82
    goto :goto_3

    .line 83
    :cond_2
    :goto_2
    const/4 p3, 0x2

    .line 84
    goto :goto_1

    .line 85
    :goto_3
    iget-object v0, p0, Luc/B;->a:Ljava/lang/String;

    .line 86
    .line 87
    const/16 v5, 0x30

    .line 88
    .line 89
    const/4 v6, 0x0

    .line 90
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 91
    .line 92
    .line 93
    const p3, -0x2b5997ab

    .line 94
    .line 95
    .line 96
    invoke-interface {v4, p3}, Lz0/n;->P(I)V

    .line 97
    .line 98
    .line 99
    if-eqz p1, :cond_4

    .line 100
    .line 101
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_3

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_3
    sget-object p1, Loc/c;->g:Ll3/f;

    .line 109
    .line 110
    invoke-interface {v4, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    check-cast p3, Lf3/a;

    .line 115
    .line 116
    iget-object p3, p3, Lf3/a;->e:Lm3/a;

    .line 117
    .line 118
    invoke-static {p1, p3, v4, v8}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    const/16 v5, 0xc30

    .line 123
    .line 124
    const/4 v6, 0x0

    .line 125
    iget-object v0, p0, Luc/B;->b:Ljava/lang/String;

    .line 126
    .line 127
    const/4 v3, 0x1

    .line 128
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 129
    .line 130
    .line 131
    :cond_4
    :goto_4
    invoke-interface {v4}, Lz0/n;->J()V

    .line 132
    .line 133
    .line 134
    int-to-float p1, v8

    .line 135
    invoke-static {v1, p1}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-static {p1, v4, p2}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 140
    .line 141
    .line 142
    :cond_5
    invoke-interface {v4}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, Luc/B;->d:LY2/e;

    .line 146
    .line 147
    iget-boolean p0, p0, Luc/B;->c:Z

    .line 148
    .line 149
    const/4 p3, 0x0

    .line 150
    invoke-static {p0, p3, p1, v4, p2}, Luc/G;->b(ZLX2/s$a;LY2/e;Lz0/n;I)V

    .line 151
    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0
.end method
