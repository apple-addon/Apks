.class public final Luc/n;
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

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:LY2/e;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/n;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Luc/n;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Luc/n;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, Luc/n;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Luc/n;->e:LY2/e;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    const p1, -0x28952442

    .line 17
    .line 18
    .line 19
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 20
    .line 21
    .line 22
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    iget-object v0, p0, Luc/n;->a:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    sget-object p2, Loc/c;->h:Ll3/f;

    .line 30
    .line 31
    sget-object p3, LX2/j;->e:Lz0/E1;

    .line 32
    .line 33
    invoke-interface {v4, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    check-cast p3, Lf3/a;

    .line 38
    .line 39
    iget-object p3, p3, Lf3/a;->e:Lm3/a;

    .line 40
    .line 41
    invoke-static {p2, p3, v4, p1}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/4 v3, 0x1

    .line 46
    const/16 v5, 0xc30

    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-interface {v4}, Lz0/n;->J()V

    .line 53
    .line 54
    .line 55
    sget-object p2, Loc/c;->b:Ll3/f;

    .line 56
    .line 57
    sget-object p3, LX2/j;->e:Lz0/E1;

    .line 58
    .line 59
    invoke-interface {v4, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lf3/a;

    .line 64
    .line 65
    iget-object v0, v0, Lf3/a;->t:Lm3/a;

    .line 66
    .line 67
    invoke-static {p2, v0, v4, p1}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iget-object p2, p0, Luc/n;->c:Ljava/lang/String;

    .line 72
    .line 73
    if-eqz p2, :cond_2

    .line 74
    .line 75
    invoke-static {p2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    const/4 v0, 0x1

    .line 83
    :goto_0
    move v3, v0

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    :goto_1
    const/4 v0, 0x2

    .line 86
    goto :goto_0

    .line 87
    :goto_2
    iget-object v0, p0, Luc/n;->b:Ljava/lang/String;

    .line 88
    .line 89
    const/16 v5, 0x30

    .line 90
    .line 91
    const/4 v6, 0x0

    .line 92
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 93
    .line 94
    .line 95
    const v0, -0x2894c43f

    .line 96
    .line 97
    .line 98
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 99
    .line 100
    .line 101
    if-eqz p2, :cond_4

    .line 102
    .line 103
    invoke-static {p2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-eqz p2, :cond_3

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_3
    sget-object p2, Loc/c;->a:Ll3/f;

    .line 111
    .line 112
    invoke-interface {v4, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p3

    .line 116
    check-cast p3, Lf3/a;

    .line 117
    .line 118
    iget-object p3, p3, Lf3/a;->e:Lm3/a;

    .line 119
    .line 120
    invoke-static {p2, p3, v4, p1}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    const/16 v5, 0xc30

    .line 125
    .line 126
    const/4 v6, 0x0

    .line 127
    iget-object v0, p0, Luc/n;->c:Ljava/lang/String;

    .line 128
    .line 129
    const/4 v3, 0x1

    .line 130
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 131
    .line 132
    .line 133
    :cond_4
    :goto_3
    invoke-interface {v4}, Lz0/n;->J()V

    .line 134
    .line 135
    .line 136
    sget p2, Loc/b;->X:F

    .line 137
    .line 138
    invoke-static {v1, p2}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-static {p2, v4, p1}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 143
    .line 144
    .line 145
    iget-object p2, p0, Luc/n;->e:LY2/e;

    .line 146
    .line 147
    iget-boolean p0, p0, Luc/n;->d:Z

    .line 148
    .line 149
    const/4 p3, 0x0

    .line 150
    invoke-static {p0, p3, p2, v4, p1}, Luc/G;->b(ZLX2/s$a;LY2/e;Lz0/n;I)V

    .line 151
    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0
.end method
