.class public final Lpc/L;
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

.field public final synthetic b:Lmc/a;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:F


# direct methods
.method public constructor <init>(Ljava/lang/String;Lmc/a;Ljava/lang/String;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/L;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lpc/L;->b:Lmc/a;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/L;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lpc/L;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    const p1, 0x5f4c1258

    .line 17
    .line 18
    .line 19
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 20
    .line 21
    .line 22
    sget-object p1, LX2/j;->b:Lz0/E1;

    .line 23
    .line 24
    invoke-interface {v4, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget p1, p1, Landroid/content/res/Configuration;->fontScale:F

    .line 39
    .line 40
    float-to-double p1, p1

    .line 41
    const-wide v0, 0x3ff3333333333333L    # 1.2

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    cmpg-double p1, p1, v0

    .line 47
    .line 48
    const/4 p2, 0x4

    .line 49
    if-gtz p1, :cond_1

    .line 50
    .line 51
    iget-object v0, p0, Lpc/L;->a:Ljava/lang/String;

    .line 52
    .line 53
    if-nez v0, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    sget-object p1, Loc/c;->h:Ll3/f;

    .line 57
    .line 58
    sget-object p3, LX2/j;->e:Lz0/E1;

    .line 59
    .line 60
    invoke-interface {v4, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, Lf3/a;

    .line 65
    .line 66
    iget-object p3, p3, Lf3/a;->e:Lm3/a;

    .line 67
    .line 68
    invoke-static {p1, p3, v4, p2}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const/16 v5, 0xc00

    .line 73
    .line 74
    const/4 v6, 0x2

    .line 75
    const/4 v1, 0x0

    .line 76
    const/4 v3, 0x1

    .line 77
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 78
    .line 79
    .line 80
    :cond_1
    :goto_0
    invoke-interface {v4}, Lz0/n;->J()V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lpc/L;->b:Lmc/a;

    .line 84
    .line 85
    invoke-interface {p1}, Lmc/a;->isExplicit()Z

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    const-string v0, ""

    .line 90
    .line 91
    if-eqz p3, :cond_5

    .line 92
    .line 93
    sget-object p3, Lmc/O;->a:Lmc/O;

    .line 94
    .line 95
    invoke-interface {p1}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    invoke-static {v1}, Lmc/O;->b(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    if-eqz p3, :cond_3

    .line 107
    .line 108
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p3

    .line 112
    if-nez p3, :cond_2

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    move-object v0, p3

    .line 116
    goto :goto_2

    .line 117
    :cond_3
    :goto_1
    invoke-interface {p1}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-nez p1, :cond_4

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    move-object v0, p1

    .line 125
    goto :goto_2

    .line 126
    :cond_5
    invoke-interface {p1}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-nez p1, :cond_4

    .line 131
    .line 132
    :goto_2
    sget-object p1, Loc/c;->c:Ll3/f;

    .line 133
    .line 134
    sget-object p3, LX2/j;->e:Lz0/E1;

    .line 135
    .line 136
    invoke-interface {v4, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Lf3/a;

    .line 141
    .line 142
    iget-object v1, v1, Lf3/a;->t:Lm3/a;

    .line 143
    .line 144
    invoke-static {p1, v1, v4, p2}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    const-wide/high16 v7, 0x3ff8000000000000L    # 1.5

    .line 149
    .line 150
    iget p1, p0, Lpc/L;->d:F

    .line 151
    .line 152
    iget-object v9, p0, Lpc/L;->c:Ljava/lang/String;

    .line 153
    .line 154
    if-eqz v9, :cond_6

    .line 155
    .line 156
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_7

    .line 161
    .line 162
    :cond_6
    float-to-double v5, p1

    .line 163
    cmpg-double v1, v5, v7

    .line 164
    .line 165
    if-gez v1, :cond_7

    .line 166
    .line 167
    const/4 v1, 0x2

    .line 168
    :goto_3
    move v3, v1

    .line 169
    goto :goto_4

    .line 170
    :cond_7
    const/4 v1, 0x1

    .line 171
    goto :goto_3

    .line 172
    :goto_4
    const/4 v1, 0x0

    .line 173
    const/4 v5, 0x0

    .line 174
    const/4 v6, 0x2

    .line 175
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 176
    .line 177
    .line 178
    if-eqz v9, :cond_9

    .line 179
    .line 180
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_8

    .line 185
    .line 186
    goto :goto_5

    .line 187
    :cond_8
    float-to-double v0, p1

    .line 188
    cmpg-double p1, v0, v7

    .line 189
    .line 190
    if-gez p1, :cond_9

    .line 191
    .line 192
    sget-object p1, Loc/c;->d:Ll3/f;

    .line 193
    .line 194
    invoke-interface {v4, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p3

    .line 198
    check-cast p3, Lf3/a;

    .line 199
    .line 200
    iget-object p3, p3, Lf3/a;->e:Lm3/a;

    .line 201
    .line 202
    invoke-static {p1, p3, v4, p2}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    const/16 v5, 0xc00

    .line 207
    .line 208
    const/4 v6, 0x2

    .line 209
    iget-object v0, p0, Lpc/L;->c:Ljava/lang/String;

    .line 210
    .line 211
    const/4 v1, 0x0

    .line 212
    const/4 v3, 0x1

    .line 213
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 214
    .line 215
    .line 216
    :cond_9
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    return-object p0
.end method
