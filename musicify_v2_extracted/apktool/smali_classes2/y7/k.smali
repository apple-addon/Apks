.class public final Ly7/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LD7/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Ly7/v;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Ly7/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly7/k;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly7/k;->a:Ly7/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LD7/d;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const-string p0, "kind"

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const p0, 0x2ceac8b

    .line 16
    .line 17
    .line 18
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 19
    .line 20
    .line 21
    const p0, -0x3812c968

    .line 22
    .line 23
    .line 24
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, LD7/d$a;->a:LD7/d$a;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    const p0, 0x118a18ba

    .line 36
    .line 37
    .line 38
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Ly7/v;

    .line 42
    .line 43
    const p0, 0x7f06041e

    .line 44
    .line 45
    .line 46
    invoke-static {p2, p0}, Lu1/a;->a(Lz0/n;I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 51
    .line 52
    invoke-interface {p2, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Lbc/a;

    .line 57
    .line 58
    iget-wide v4, p0, Lbc/a;->J:J

    .line 59
    .line 60
    const p0, 0x7f140224

    .line 61
    .line 62
    .line 63
    invoke-static {p2, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    const v1, 0x7f08063d

    .line 68
    .line 69
    .line 70
    invoke-direct/range {v0 .. v6}, Ly7/v;-><init>(IJJLjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p2}, Lz0/n;->J()V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_0
    sget-object p0, LD7/d$b;->a:LD7/d$b;

    .line 78
    .line 79
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_1

    .line 84
    .line 85
    const p0, 0x118a3dca

    .line 86
    .line 87
    .line 88
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Ly7/v;

    .line 92
    .line 93
    const p0, 0x7f060420

    .line 94
    .line 95
    .line 96
    invoke-static {p2, p0}, Lu1/a;->a(Lz0/n;I)J

    .line 97
    .line 98
    .line 99
    move-result-wide v2

    .line 100
    sget-wide v4, LV0/y;->e:J

    .line 101
    .line 102
    const p0, 0x7f140236

    .line 103
    .line 104
    .line 105
    invoke-static {p2, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    const v1, 0x7f080640

    .line 110
    .line 111
    .line 112
    invoke-direct/range {v0 .. v6}, Ly7/v;-><init>(IJJLjava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p2}, Lz0/n;->J()V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_1
    sget-object p0, LD7/d$d;->a:LD7/d$d;

    .line 120
    .line 121
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-nez p0, :cond_3

    .line 126
    .line 127
    sget-object p0, LD7/d$c;->a:LD7/d$c;

    .line 128
    .line 129
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_2

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_2
    const p0, 0x118a150c

    .line 137
    .line 138
    .line 139
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p2}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    new-instance p0, Lai/n;

    .line 146
    .line 147
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 148
    .line 149
    .line 150
    throw p0

    .line 151
    :cond_3
    :goto_0
    const p0, 0x118a6689

    .line 152
    .line 153
    .line 154
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 155
    .line 156
    .line 157
    new-instance v0, Ly7/v;

    .line 158
    .line 159
    const p0, 0x7f06041f

    .line 160
    .line 161
    .line 162
    invoke-static {p2, p0}, Lu1/a;->a(Lz0/n;I)J

    .line 163
    .line 164
    .line 165
    move-result-wide v2

    .line 166
    sget-wide v4, LV0/y;->e:J

    .line 167
    .line 168
    const p0, 0x7f140433

    .line 169
    .line 170
    .line 171
    invoke-static {p2, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    const v1, 0x7f08063f

    .line 176
    .line 177
    .line 178
    invoke-direct/range {v0 .. v6}, Ly7/v;-><init>(IJJLjava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-interface {p2}, Lz0/n;->J()V

    .line 182
    .line 183
    .line 184
    :goto_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 185
    .line 186
    .line 187
    invoke-interface {p2}, Lz0/n;->J()V

    .line 188
    .line 189
    .line 190
    return-object v0
.end method
