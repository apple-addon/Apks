.class public final LY5/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LY5/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY5/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY5/f;->a:LY5/f$a;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(Ljava/lang/Object;LX5/g;Loi/l;Loi/l;Lm1/k;ILz0/n;)LY5/b;
    .locals 4

    .line 1
    const v0, 0x62169369

    .line 2
    .line 3
    .line 4
    invoke-interface {p6, v0}, Lz0/n;->z(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x38ccb86a

    .line 8
    .line 9
    .line 10
    invoke-interface {p6, v0}, Lz0/n;->z(I)V

    .line 11
    .line 12
    .line 13
    sget-object v0, LY5/w;->b:Lj6/d;

    .line 14
    .line 15
    const v0, 0x40cd272a

    .line 16
    .line 17
    .line 18
    invoke-interface {p6, v0}, Lz0/n;->z(I)V

    .line 19
    .line 20
    .line 21
    instance-of v0, p0, Li6/g;

    .line 22
    .line 23
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    check-cast p0, Li6/g;

    .line 28
    .line 29
    invoke-interface {p6}, Lz0/n;->N()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 34
    .line 35
    invoke-interface {p6, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/content/Context;

    .line 40
    .line 41
    const v2, 0x166148bc

    .line 42
    .line 43
    .line 44
    invoke-interface {p6, v2}, Lz0/n;->z(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p6, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-interface {p6, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    or-int/2addr v2, v3

    .line 56
    invoke-interface {p6}, Lz0/n;->A()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    if-ne v3, v1, :cond_2

    .line 63
    .line 64
    :cond_1
    new-instance v2, Li6/g$a;

    .line 65
    .line 66
    invoke-direct {v2, v0}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 67
    .line 68
    .line 69
    iput-object p0, v2, Li6/g$a;->c:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-virtual {v2}, Li6/g$a;->a()Li6/g;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-interface {p6, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    move-object p0, v3

    .line 79
    check-cast p0, Li6/g;

    .line 80
    .line 81
    invoke-interface {p6}, Lz0/n;->N()V

    .line 82
    .line 83
    .line 84
    invoke-interface {p6}, Lz0/n;->N()V

    .line 85
    .line 86
    .line 87
    :goto_0
    iget-object v0, p0, Li6/g;->b:Ljava/lang/Object;

    .line 88
    .line 89
    instance-of v2, v0, Li6/g$a;

    .line 90
    .line 91
    if-nez v2, :cond_8

    .line 92
    .line 93
    instance-of v2, v0, LV0/O;

    .line 94
    .line 95
    const/4 v3, 0x0

    .line 96
    if-nez v2, :cond_7

    .line 97
    .line 98
    instance-of v2, v0, Lb1/d;

    .line 99
    .line 100
    if-nez v2, :cond_6

    .line 101
    .line 102
    instance-of v0, v0, LZ0/c;

    .line 103
    .line 104
    if-nez v0, :cond_5

    .line 105
    .line 106
    iget-object v0, p0, Li6/g;->c:Lk6/a;

    .line 107
    .line 108
    if-nez v0, :cond_4

    .line 109
    .line 110
    const v0, 0x1186ad73

    .line 111
    .line 112
    .line 113
    invoke-interface {p6, v0}, Lz0/n;->z(I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p6}, Lz0/n;->A()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-ne v0, v1, :cond_3

    .line 121
    .line 122
    new-instance v0, LY5/b;

    .line 123
    .line 124
    invoke-direct {v0, p0, p1}, LY5/b;-><init>(Li6/g;LX5/g;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p6, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_3
    check-cast v0, LY5/b;

    .line 131
    .line 132
    invoke-interface {p6}, Lz0/n;->N()V

    .line 133
    .line 134
    .line 135
    iput-object p2, v0, LY5/b;->y:Loi/l;

    .line 136
    .line 137
    iput-object p3, v0, LY5/b;->H:Loi/l;

    .line 138
    .line 139
    iput-object p4, v0, LY5/b;->L:Lm1/k;

    .line 140
    .line 141
    iput p5, v0, LY5/b;->M:I

    .line 142
    .line 143
    sget-object p2, Lp1/H0;->a:Lz0/E1;

    .line 144
    .line 145
    invoke-interface {p6, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    check-cast p2, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result p2

    .line 155
    iput-boolean p2, v0, LY5/b;->Q:Z

    .line 156
    .line 157
    iget-object p2, v0, LY5/b;->V:Lz0/C0;

    .line 158
    .line 159
    invoke-virtual {p2, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    iget-object p1, v0, LY5/b;->U:Lz0/C0;

    .line 163
    .line 164
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, LY5/b;->d()V

    .line 168
    .line 169
    .line 170
    invoke-interface {p6}, Lz0/n;->N()V

    .line 171
    .line 172
    .line 173
    invoke-interface {p6}, Lz0/n;->N()V

    .line 174
    .line 175
    .line 176
    return-object v0

    .line 177
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 178
    .line 179
    const-string p1, "request.target must be null."

    .line 180
    .line 181
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw p0

    .line 185
    :cond_5
    const-string p0, "Painter"

    .line 186
    .line 187
    invoke-static {p0}, LY5/f;->b(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v3

    .line 191
    :cond_6
    const-string p0, "ImageVector"

    .line 192
    .line 193
    invoke-static {p0}, LY5/f;->b(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw v3

    .line 197
    :cond_7
    const-string p0, "ImageBitmap"

    .line 198
    .line 199
    invoke-static {p0}, LY5/f;->b(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v3

    .line 203
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 204
    .line 205
    const-string p1, "Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?"

    .line 206
    .line 207
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    throw p0
.end method

.method public static b(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "If you wish to display this "

    .line 2
    .line 3
    const-string v1, ", use androidx.compose.foundation.Image."

    .line 4
    .line 5
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v2, "Unsupported type: "

    .line 12
    .line 13
    const-string v3, ". "

    .line 14
    .line 15
    invoke-static {v2, p0, v3, v0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v1
.end method
