.class public final Lqc/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqc/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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


# static fields
.field public static final a:Lqc/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lqc/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lqc/b$a;->a:Lqc/b$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    and-int/lit8 p0, p0, 0x3

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    if-ne p0, p1, :cond_1

    .line 14
    .line 15
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v9}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    sget-object p0, Lmc/O;->k:LQj/l0;

    .line 33
    .line 34
    invoke-static {p0, v9}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lmc/O$d;

    .line 43
    .line 44
    iget-object p1, p1, Lmc/O$d;->a:Ljava/lang/String;

    .line 45
    .line 46
    const-string p2, ""

    .line 47
    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    move-object v1, p2

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move-object v1, p1

    .line 53
    :goto_1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lmc/O$d;

    .line 58
    .line 59
    iget-object v2, p1, Lmc/O$d;->b:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lmc/O$d;

    .line 66
    .line 67
    iget-object p1, p1, Lmc/O$d;->e:Ljava/lang/String;

    .line 68
    .line 69
    if-nez p1, :cond_3

    .line 70
    .line 71
    move-object v3, p2

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    move-object v3, p1

    .line 74
    :goto_2
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Lmc/O$d;

    .line 79
    .line 80
    iget-boolean v4, p1, Lmc/O$d;->i:Z

    .line 81
    .line 82
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Lmc/O$d;

    .line 87
    .line 88
    iget-object v5, p1, Lmc/O$d;->k:Lmc/O$c;

    .line 89
    .line 90
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lmc/O$d;

    .line 95
    .line 96
    iget-boolean v6, p1, Lmc/O$d;->l:Z

    .line 97
    .line 98
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Lmc/O$d;

    .line 103
    .line 104
    iget-boolean v7, p0, Lmc/O$d;->m:Z

    .line 105
    .line 106
    sget-object p0, LX2/j;->a:Lz0/E1;

    .line 107
    .line 108
    invoke-interface {v9, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, LO1/h;

    .line 113
    .line 114
    iget-wide p1, p1, LO1/h;->a:J

    .line 115
    .line 116
    invoke-static {p1, p2}, LO1/h;->c(J)F

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    sget p2, Loc/b;->i:F

    .line 121
    .line 122
    invoke-static {p1, p2}, LO1/f;->a(FF)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-gez p1, :cond_4

    .line 127
    .line 128
    sget p1, Loc/b;->d:F

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_4
    sget p1, Loc/b;->c:F

    .line 132
    .line 133
    :goto_3
    invoke-interface {v9, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, LO1/h;

    .line 138
    .line 139
    iget-wide v10, p0, LO1/h;->a:J

    .line 140
    .line 141
    invoke-static {v10, v11}, LO1/h;->b(J)F

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    new-instance p2, LO1/f;

    .line 146
    .line 147
    invoke-direct {p2, p0}, LO1/f;-><init>(F)V

    .line 148
    .line 149
    .line 150
    new-instance p0, LO1/f;

    .line 151
    .line 152
    invoke-direct {p0, p1}, LO1/f;-><init>(F)V

    .line 153
    .line 154
    .line 155
    invoke-static {p2, p0}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    check-cast p0, LO1/f;

    .line 160
    .line 161
    sget-object p1, LQb/a;->a:LQb/a;

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    invoke-static {}, LQb/a;->h()Z

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    const/4 v10, 0x0

    .line 171
    iget v0, p0, LO1/f;->a:F

    .line 172
    .line 173
    invoke-static/range {v0 .. v10}, Lqc/r;->b(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmc/O$c;ZZZLz0/n;I)V

    .line 174
    .line 175
    .line 176
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0
.end method
