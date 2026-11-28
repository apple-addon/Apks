.class public final Lvc/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvc/j$a;
    }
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


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvc/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lvc/j;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    :goto_0
    iget-object p2, p0, Lvc/j;->a:Ljava/lang/String;

    .line 27
    .line 28
    if-nez p2, :cond_6

    .line 29
    .line 30
    sget-object p2, Lvc/l;->Companion:Lvc/l$a;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const p2, 0x48006161

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 39
    .line 40
    .line 41
    sget-object p2, LX2/j;->a:Lz0/E1;

    .line 42
    .line 43
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, LO1/h;

    .line 48
    .line 49
    iget-wide v1, v1, LO1/h;->a:J

    .line 50
    .line 51
    invoke-static {v1, v2}, LO1/h;->c(J)F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    check-cast p2, LO1/h;

    .line 60
    .line 61
    iget-wide v2, p2, LO1/h;->a:J

    .line 62
    .line 63
    invoke-static {v2, v3}, LO1/h;->b(J)F

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    sget v2, Loc/b;->g:F

    .line 68
    .line 69
    invoke-static {v1, v2}, LO1/f;->a(FF)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-ltz v2, :cond_2

    .line 74
    .line 75
    sget v2, Loc/b;->h:F

    .line 76
    .line 77
    invoke-static {p2, v2}, LO1/f;->a(FF)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-ltz v2, :cond_2

    .line 82
    .line 83
    sget-object p2, Lvc/l;->ScrollingList:Lvc/l;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-static {}, Lvc/l;->e()F

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-static {v1, v2}, LO1/f;->a(FF)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-ltz v1, :cond_3

    .line 95
    .line 96
    invoke-static {}, Lvc/l;->a()F

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    invoke-static {p2, v1}, LO1/f;->a(FF)I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-ltz p2, :cond_3

    .line 105
    .line 106
    sget-object p2, Lvc/l;->ScrollingList:Lvc/l;

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    sget-object p2, Lvc/l;->ScrollingList:Lvc/l;

    .line 110
    .line 111
    :goto_1
    invoke-interface {p1}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    sget-object v1, Lvc/j$a;->a:[I

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    aget p2, v1, p2

    .line 121
    .line 122
    iget-object p0, p0, Lvc/j;->b:Ljava/util/ArrayList;

    .line 123
    .line 124
    const/4 v1, 0x1

    .line 125
    const/4 v2, 0x0

    .line 126
    if-eq p2, v1, :cond_5

    .line 127
    .line 128
    if-ne p2, v0, :cond_4

    .line 129
    .line 130
    const p2, -0x5aeba7ec

    .line 131
    .line 132
    .line 133
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-static {p0, p1, v2}, Lvc/k;->c(Ljava/util/ArrayList;Lz0/n;I)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p1}, Lz0/n;->J()V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_4
    const p0, -0x5aebbc17

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1}, Lz0/n;->J()V

    .line 150
    .line 151
    .line 152
    new-instance p0, Lai/n;

    .line 153
    .line 154
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 155
    .line 156
    .line 157
    throw p0

    .line 158
    :cond_5
    const p2, -0x5aebb355

    .line 159
    .line 160
    .line 161
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 162
    .line 163
    .line 164
    invoke-static {p0, p1, v2}, Lvc/k;->a(Ljava/util/ArrayList;Lz0/n;I)V

    .line 165
    .line 166
    .line 167
    invoke-interface {p1}, Lz0/n;->J()V

    .line 168
    .line 169
    .line 170
    :cond_6
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0
.end method
