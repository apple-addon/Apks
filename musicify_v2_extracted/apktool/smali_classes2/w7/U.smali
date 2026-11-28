.class public final Lw7/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LCk/q;

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Ld1/a;

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(ZLCk/q;Loi/a;Ld1/a;Loi/a;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LCk/q;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Ld1/a;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw7/U;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw7/U;->b:LCk/q;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/U;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lw7/U;->d:Ld1/a;

    .line 11
    .line 12
    iput-object p5, p0, Lw7/U;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lw7/U;->f:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p7, p0, Lw7/U;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    move-object v6, p2

    .line 4
    check-cast v6, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "modifier"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p3, p2, 0x6

    .line 18
    .line 19
    if-nez p3, :cond_1

    .line 20
    .line 21
    invoke-interface {v6, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    const/4 p3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p3, 0x2

    .line 30
    :goto_0
    or-int/2addr p2, p3

    .line 31
    :cond_1
    and-int/lit8 p2, p2, 0x13

    .line 32
    .line 33
    const/16 p3, 0x12

    .line 34
    .line 35
    if-ne p2, p3, :cond_3

    .line 36
    .line 37
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-interface {v6}, Lz0/n;->I()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :cond_3
    :goto_1
    const p2, 0x6a81182e

    .line 50
    .line 51
    .line 52
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 53
    .line 54
    .line 55
    const p2, 0x6a81306f

    .line 56
    .line 57
    .line 58
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 62
    .line 63
    iget-boolean p3, p0, Lw7/U;->a:Z

    .line 64
    .line 65
    if-nez p3, :cond_8

    .line 66
    .line 67
    const p3, 0x17c6a99

    .line 68
    .line 69
    .line 70
    invoke-interface {v6, p3}, Lz0/n;->P(I)V

    .line 71
    .line 72
    .line 73
    iget-object p3, p0, Lw7/U;->c:Loi/a;

    .line 74
    .line 75
    invoke-interface {v6, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iget-object v1, p0, Lw7/U;->d:Ld1/a;

    .line 80
    .line 81
    invoke-interface {v6, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    or-int/2addr v0, v2

    .line 86
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-nez v0, :cond_4

    .line 91
    .line 92
    if-ne v2, p2, :cond_5

    .line 93
    .line 94
    :cond_4
    new-instance v2, LP/e;

    .line 95
    .line 96
    const/4 v0, 0x5

    .line 97
    invoke-direct {v2, p3, v0, v1}, LP/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    check-cast v2, Loi/l;

    .line 104
    .line 105
    invoke-interface {v6}, Lz0/n;->J()V

    .line 106
    .line 107
    .line 108
    const p3, 0x17c88d8

    .line 109
    .line 110
    .line 111
    invoke-interface {v6, p3}, Lz0/n;->P(I)V

    .line 112
    .line 113
    .line 114
    iget-object p3, p0, Lw7/U;->e:Loi/a;

    .line 115
    .line 116
    invoke-interface {v6, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-interface {v6, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    or-int/2addr v0, v3

    .line 125
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    if-nez v0, :cond_6

    .line 130
    .line 131
    if-ne v3, p2, :cond_7

    .line 132
    .line 133
    :cond_6
    new-instance v3, LGj/m;

    .line 134
    .line 135
    const/4 v0, 0x5

    .line 136
    invoke-direct {v3, p3, v0, v1}, LGj/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v6, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_7
    check-cast v3, Loi/a;

    .line 143
    .line 144
    invoke-interface {v6}, Lz0/n;->J()V

    .line 145
    .line 146
    .line 147
    iget-object p3, p0, Lw7/U;->b:LCk/q;

    .line 148
    .line 149
    invoke-interface {p3, p1, v2, v3}, LCk/q;->b(LO0/i;Loi/l;Loi/a;)LO0/i;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    :cond_8
    move-object v1, p1

    .line 154
    invoke-interface {v6}, Lz0/n;->J()V

    .line 155
    .line 156
    .line 157
    invoke-interface {v6}, Lz0/n;->J()V

    .line 158
    .line 159
    .line 160
    const p1, 0x6a818b1c

    .line 161
    .line 162
    .line 163
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    if-ne p1, p2, :cond_9

    .line 171
    .line 172
    new-instance p1, LSa/n;

    .line 173
    .line 174
    const/4 p2, 0x6

    .line 175
    invoke-direct {p1, p2}, LSa/n;-><init>(I)V

    .line 176
    .line 177
    .line 178
    invoke-interface {v6, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_9
    move-object v0, p1

    .line 182
    check-cast v0, Loi/a;

    .line 183
    .line 184
    invoke-interface {v6}, Lz0/n;->J()V

    .line 185
    .line 186
    .line 187
    new-instance p1, Lw0/Y1;

    .line 188
    .line 189
    iget-object p2, p0, Lw7/U;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 190
    .line 191
    iget-object p0, p0, Lw7/U;->f:Landroid/content/Context;

    .line 192
    .line 193
    const/4 p3, 0x1

    .line 194
    invoke-direct {p1, p0, p3, p2}, Lw0/Y1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    const p0, 0x68e8b780

    .line 198
    .line 199
    .line 200
    const/4 p2, 0x1

    .line 201
    invoke-static {p0, p2, p1, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    const v7, 0x180006

    .line 206
    .line 207
    .line 208
    const/16 v8, 0x3c

    .line 209
    .line 210
    const/4 v2, 0x0

    .line 211
    const/4 v3, 0x0

    .line 212
    const/4 v4, 0x0

    .line 213
    invoke-static/range {v0 .. v8}, Lw0/N1;->b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V

    .line 214
    .line 215
    .line 216
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    return-object p0
.end method
