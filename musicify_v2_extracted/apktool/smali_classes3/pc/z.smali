.class public final Lpc/z;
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
.field public final synthetic a:F

.field public final synthetic b:Z

.field public final synthetic c:Lmc/a;

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(FZLmc/a;FLjava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lpc/z;->a:F

    .line 5
    .line 6
    iput-boolean p2, p0, Lpc/z;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lpc/z;->c:Lmc/a;

    .line 9
    .line 10
    iput p4, p0, Lpc/z;->d:F

    .line 11
    .line 12
    iput-object p5, p0, Lpc/z;->e:Ljava/lang/Integer;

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
    move-object v3, p2

    .line 4
    check-cast v3, Lz0/n;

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
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 17
    .line 18
    iget p2, p0, Lpc/z;->a:F

    .line 19
    .line 20
    invoke-static {p1, p2}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lg3/a;->h:Lg3/a;

    .line 25
    .line 26
    new-instance p3, Lpc/y;

    .line 27
    .line 28
    iget-object v6, p0, Lpc/z;->c:Lmc/a;

    .line 29
    .line 30
    iget-object v2, p0, Lpc/z;->e:Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-direct {p3, p2, v6, v2}, Lpc/y;-><init>(FLmc/a;Ljava/lang/Integer;)V

    .line 33
    .line 34
    .line 35
    const p2, -0x4b2c38c8

    .line 36
    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-static {p2, v2, p3, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/16 v4, 0x180

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    invoke-static/range {v0 .. v5}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 47
    .line 48
    .line 49
    iget-boolean p2, p0, Lpc/z;->b:Z

    .line 50
    .line 51
    if-eqz p2, :cond_4

    .line 52
    .line 53
    sget p2, Loc/b;->v:F

    .line 54
    .line 55
    invoke-static {p1, p2}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const/4 p3, 0x0

    .line 60
    invoke-static {p2, v3, p3}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 61
    .line 62
    .line 63
    sget-object p2, Loc/c;->f:Ll3/f;

    .line 64
    .line 65
    sget-object v0, LX2/j;->e:Lz0/E1;

    .line 66
    .line 67
    invoke-interface {v3, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lf3/a;

    .line 72
    .line 73
    iget-object v0, v0, Lf3/a;->t:Lm3/a;

    .line 74
    .line 75
    invoke-static {p2, v0, v3, p3}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v6}, Lmc/a;->isExplicit()Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    const-string p3, ""

    .line 84
    .line 85
    if-eqz p2, :cond_2

    .line 86
    .line 87
    sget-object p2, Lmc/O;->a:Lmc/O;

    .line 88
    .line 89
    invoke-interface {v6}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, Lmc/O;->b(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-eqz p2, :cond_1

    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-nez p2, :cond_0

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    move-object v0, p2

    .line 110
    goto :goto_2

    .line 111
    :cond_1
    :goto_0
    invoke-interface {v6}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    if-nez p2, :cond_0

    .line 116
    .line 117
    :goto_1
    move-object v0, p3

    .line 118
    goto :goto_2

    .line 119
    :cond_2
    invoke-interface {v6}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    if-nez p2, :cond_0

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :goto_2
    invoke-static {p1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    iget p0, p0, Lpc/z;->d:F

    .line 135
    .line 136
    float-to-double p0, p0

    .line 137
    const-wide/high16 p2, 0x3ff8000000000000L    # 1.5

    .line 138
    .line 139
    cmpl-double p0, p0, p2

    .line 140
    .line 141
    if-lez p0, :cond_3

    .line 142
    .line 143
    const/4 p0, 0x3

    .line 144
    goto :goto_3

    .line 145
    :cond_3
    const/4 p0, 0x2

    .line 146
    :goto_3
    const/4 v5, 0x0

    .line 147
    const/4 v6, 0x0

    .line 148
    move-object v4, v3

    .line 149
    move v3, p0

    .line 150
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 151
    .line 152
    .line 153
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0
.end method
