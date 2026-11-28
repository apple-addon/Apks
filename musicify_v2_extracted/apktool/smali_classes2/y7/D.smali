.class public final Ly7/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LH/m;",
        "Ljava/lang/Boolean;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LSb/z5;

.field public final synthetic b:Z

.field public final synthetic c:LD7/t;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(LSb/z5;ZLD7/t;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/D;->a:LSb/z5;

    .line 5
    .line 6
    iput-boolean p2, p0, Ly7/D;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Ly7/D;->c:LD7/t;

    .line 9
    .line 10
    iput-boolean p4, p0, Ly7/D;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LH/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    move-object v5, p3

    .line 10
    check-cast v5, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    const-string p3, "$this$AnimatedContent"

    .line 18
    .line 19
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-boolean p1, p0, Ly7/D;->b:Z

    .line 23
    .line 24
    iget-object p3, p0, Ly7/D;->a:LSb/z5;

    .line 25
    .line 26
    const/4 p4, 0x0

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    const p0, -0x7bb15445

    .line 30
    .line 31
    .line 32
    invoke-interface {v5, p0}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p3, LSb/z5;->e:Lbc/s;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lbc/s;->a(Z)J

    .line 38
    .line 39
    .line 40
    move-result-wide p0

    .line 41
    invoke-static {p0, p1, v5, p4}, LSb/M0;->a(JLz0/n;I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v5}, Lz0/n;->J()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_6

    .line 48
    .line 49
    :cond_0
    const p2, -0x7baf7a8d

    .line 50
    .line 51
    .line 52
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p0, Ly7/D;->c:LD7/t;

    .line 56
    .line 57
    instance-of v0, p2, LD7/t$b;

    .line 58
    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    check-cast p2, LD7/t$b;

    .line 62
    .line 63
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :goto_0
    move-object v1, p2

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    instance-of p4, p2, LD7/t$c;

    .line 70
    .line 71
    if-eqz p4, :cond_2

    .line 72
    .line 73
    check-cast p2, LD7/t$c;

    .line 74
    .line 75
    iget-object p2, p2, LD7/t$c;->a:Ljava/lang/Integer;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    instance-of p2, p2, LD7/t$a;

    .line 79
    .line 80
    if-eqz p2, :cond_5

    .line 81
    .line 82
    const/4 p2, 0x0

    .line 83
    goto :goto_0

    .line 84
    :goto_1
    iget-boolean p0, p0, Ly7/D;->d:Z

    .line 85
    .line 86
    if-eqz p0, :cond_3

    .line 87
    .line 88
    iget-object p2, p3, LSb/z5;->a:Lbc/s;

    .line 89
    .line 90
    invoke-virtual {p2, p1}, Lbc/s;->a(Z)J

    .line 91
    .line 92
    .line 93
    move-result-wide p1

    .line 94
    :goto_2
    move-wide v2, p1

    .line 95
    goto :goto_3

    .line 96
    :cond_3
    iget-object p2, p3, LSb/z5;->e:Lbc/s;

    .line 97
    .line 98
    invoke-virtual {p2, p1}, Lbc/s;->a(Z)J

    .line 99
    .line 100
    .line 101
    move-result-wide p1

    .line 102
    goto :goto_2

    .line 103
    :goto_3
    if-eqz p0, :cond_4

    .line 104
    .line 105
    const p0, -0x7ba5e550

    .line 106
    .line 107
    .line 108
    invoke-interface {v5, p0}, Lz0/n;->P(I)V

    .line 109
    .line 110
    .line 111
    sget-object p0, LRb/n;->e:Lz0/E1;

    .line 112
    .line 113
    invoke-interface {v5, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    check-cast p0, Lbc/g;

    .line 118
    .line 119
    iget-object p0, p0, Lbc/g;->n:Lg8/a;

    .line 120
    .line 121
    invoke-virtual {p0, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-interface {v5}, Lz0/n;->J()V

    .line 126
    .line 127
    .line 128
    :goto_4
    move-object v4, p0

    .line 129
    goto :goto_5

    .line 130
    :cond_4
    const p0, -0x7ba442ef

    .line 131
    .line 132
    .line 133
    invoke-interface {v5, p0}, Lz0/n;->P(I)V

    .line 134
    .line 135
    .line 136
    sget-object p0, LRb/n;->e:Lz0/E1;

    .line 137
    .line 138
    invoke-interface {v5, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Lbc/g;

    .line 143
    .line 144
    iget-object p0, p0, Lbc/g;->q:Lg8/a;

    .line 145
    .line 146
    invoke-virtual {p0, v5}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-interface {v5}, Lz0/n;->J()V

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :goto_5
    const/4 v0, 0x0

    .line 155
    const/4 v6, 0x0

    .line 156
    const/4 v7, 0x1

    .line 157
    invoke-static/range {v0 .. v7}, LVb/J0;->b(LO0/i;Ljava/lang/Integer;JLz1/X;Lz0/n;II)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v5}, Lz0/n;->J()V

    .line 161
    .line 162
    .line 163
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0

    .line 166
    :cond_5
    new-instance p0, Lai/n;

    .line 167
    .line 168
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 169
    .line 170
    .line 171
    throw p0
.end method
