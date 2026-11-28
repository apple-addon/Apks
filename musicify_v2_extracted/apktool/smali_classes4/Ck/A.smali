.class public final synthetic LCk/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LCk/A;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/A;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LCk/A;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LCk/A;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, LCk/A;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LS0/f;

    .line 7
    .line 8
    const-string v0, "$this$drawWithCache"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p1, LS0/f;->a:LS0/b;

    .line 14
    .line 15
    invoke-interface {v0}, LS0/b;->c()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    const/16 v2, 0x20

    .line 20
    .line 21
    shr-long/2addr v0, v2

    .line 22
    long-to-int v0, v0

    .line 23
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p1, LS0/f;->a:LS0/b;

    .line 32
    .line 33
    invoke-interface {v1}, LS0/b;->c()J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    const-wide v5, 0xffffffffL

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    and-long/2addr v3, v5

    .line 43
    long-to-int v1, v3

    .line 44
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    int-to-long v3, v0

    .line 53
    shl-long v2, v3, v2

    .line 54
    .line 55
    int-to-long v0, v1

    .line 56
    and-long/2addr v0, v5

    .line 57
    or-long v6, v2, v0

    .line 58
    .line 59
    new-instance v4, Lla/R0;

    .line 60
    .line 61
    iget-object v0, p0, LCk/A;->c:Ljava/lang/Object;

    .line 62
    .line 63
    move-object v8, v0

    .line 64
    check-cast v8, Loi/a;

    .line 65
    .line 66
    iget-object v0, p0, LCk/A;->d:Ljava/lang/Object;

    .line 67
    .line 68
    move-object v9, v0

    .line 69
    check-cast v9, LY0/e;

    .line 70
    .line 71
    iget-object p0, p0, LCk/A;->b:Ljava/lang/Object;

    .line 72
    .line 73
    move-object v5, p0

    .line 74
    check-cast v5, LY0/e;

    .line 75
    .line 76
    invoke-direct/range {v4 .. v9}, Lla/R0;-><init>(LY0/e;JLoi/a;LY0/e;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v4}, LS0/f;->d(Loi/l;)Llh/f;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :pswitch_0
    check-cast p1, LCk/l;

    .line 85
    .line 86
    const-string v0, "item"

    .line 87
    .line 88
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1}, LCk/l;->d()J

    .line 92
    .line 93
    .line 94
    move-result-wide v0

    .line 95
    const/16 v2, 0x20

    .line 96
    .line 97
    shr-long v3, v0, v2

    .line 98
    .line 99
    long-to-int v3, v3

    .line 100
    int-to-float v3, v3

    .line 101
    const-wide v4, 0xffffffffL

    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    and-long/2addr v0, v4

    .line 107
    long-to-int v0, v0

    .line 108
    int-to-float v0, v0

    .line 109
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    int-to-long v6, v1

    .line 114
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    int-to-long v0, v0

    .line 119
    shl-long v2, v6, v2

    .line 120
    .line 121
    and-long/2addr v0, v4

    .line 122
    or-long/2addr v0, v2

    .line 123
    invoke-interface {p1}, LCk/l;->a()J

    .line 124
    .line 125
    .line 126
    move-result-wide v2

    .line 127
    invoke-static {v2, v3}, LO1/m;->c(J)J

    .line 128
    .line 129
    .line 130
    move-result-wide v2

    .line 131
    invoke-static {v0, v1, v2, v3}, LL0/a;->e(JJ)LU0/d;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget-object v1, p0, LCk/A;->b:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v1, LCk/K;

    .line 138
    .line 139
    iget-object v2, v1, LCk/K;->i:Loi/p;

    .line 140
    .line 141
    iget-object v3, p0, LCk/A;->c:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v3, LU0/d;

    .line 144
    .line 145
    invoke-interface {v2, v3, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_0

    .line 156
    .line 157
    iget-object v0, v1, LCk/K;->r:Ljava/util/HashSet;

    .line 158
    .line 159
    invoke-interface {p1}, LCk/l;->getKey()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_0

    .line 168
    .line 169
    iget-object p0, p0, LCk/A;->d:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast p0, Loi/l;

    .line 172
    .line 173
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    check-cast p0, Ljava/lang/Boolean;

    .line 178
    .line 179
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    if-eqz p0, :cond_0

    .line 184
    .line 185
    const/4 p0, 0x1

    .line 186
    goto :goto_0

    .line 187
    :cond_0
    const/4 p0, 0x0

    .line 188
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    return-object p0

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
