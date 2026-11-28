.class public final Landroidx/compose/ui/platform/a$a$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/a$a;-><init>(Landroidx/compose/ui/platform/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lm1/H0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/a$a;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/a$a$c;->a:Landroidx/compose/ui/platform/a$a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lm1/H0;

    .line 3
    .line 4
    iget-object p0, p0, Landroidx/compose/ui/platform/a$a$c;->a:Landroidx/compose/ui/platform/a$a;

    .line 5
    .line 6
    iget-object p1, p0, Landroidx/compose/ui/platform/a$a;->M:Landroidx/compose/ui/platform/a;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getInsetsListener()Lm1/t;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p1, p1, Lm1/t;->f:Lz0/A0;

    .line 13
    .line 14
    invoke-virtual {p1}, Lz0/q1;->p()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-lez p1, :cond_2

    .line 19
    .line 20
    sget-object p1, Lm1/W0;->a:LF/B;

    .line 21
    .line 22
    invoke-interface {v0}, Lm1/H0;->e1()Lm1/A;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Lm1/A;->a()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    iget-object p0, p0, Landroidx/compose/ui/platform/a$a;->M:Landroidx/compose/ui/platform/a;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getInsetsListener()Lm1/t;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p1, p1, Lm1/t;->e:LF/K;

    .line 37
    .line 38
    const/16 v3, 0x20

    .line 39
    .line 40
    shr-long v3, v1, v3

    .line 41
    .line 42
    long-to-int v4, v3

    .line 43
    const-wide v5, 0xffffffffL

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    and-long/2addr v1, v5

    .line 49
    long-to-int v5, v1

    .line 50
    sget-object v6, Lm1/W0;->b:[Lm1/U0;

    .line 51
    .line 52
    array-length v7, v6

    .line 53
    const/4 v8, 0x0

    .line 54
    move v9, v8

    .line 55
    :goto_0
    if-ge v9, v7, :cond_1

    .line 56
    .line 57
    aget-object v10, v6, v9

    .line 58
    .line 59
    invoke-virtual {p1, v10}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object v11, v1

    .line 67
    check-cast v11, Lm1/X0;

    .line 68
    .line 69
    invoke-interface {v10}, Lm1/U0;->b()Lm1/A0;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-wide v2, v11, Lm1/X0;->h:J

    .line 74
    .line 75
    invoke-static/range {v0 .. v5}, Lm1/W0;->a(Lm1/H0;Lm1/A0;JII)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v11, Lm1/X0;->b:Lz0/C0;

    .line 79
    .line 80
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Ljava/lang/Boolean;

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_0

    .line 91
    .line 92
    iget-wide v2, v11, Lm1/X0;->j:J

    .line 93
    .line 94
    iget-object v1, v11, Lm1/X0;->f:Lm1/B0;

    .line 95
    .line 96
    invoke-static/range {v0 .. v5}, Lm1/W0;->a(Lm1/H0;Lm1/A0;JII)V

    .line 97
    .line 98
    .line 99
    iget-wide v2, v11, Lm1/X0;->k:J

    .line 100
    .line 101
    iget-object v1, v11, Lm1/X0;->g:Lm1/B0;

    .line 102
    .line 103
    invoke-static/range {v0 .. v5}, Lm1/W0;->a(Lm1/H0;Lm1/A0;JII)V

    .line 104
    .line 105
    .line 106
    :cond_0
    invoke-interface {v10}, Lm1/U0;->c()Lm1/A0;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-wide v2, v11, Lm1/X0;->i:J

    .line 111
    .line 112
    invoke-static/range {v0 .. v5}, Lm1/W0;->a(Lm1/H0;Lm1/A0;JII)V

    .line 113
    .line 114
    .line 115
    add-int/lit8 v9, v9, 0x1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getInsetsListener()Lm1/t;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object p1, p1, Lm1/t;->g:LF/H;

    .line 123
    .line 124
    invoke-virtual {p1}, LF/P;->e()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_2

    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getInsetsListener()Lm1/t;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    iget-object p0, p0, Lm1/t;->h:LM0/q;

    .line 135
    .line 136
    iget-object v1, p1, LF/P;->a:[Ljava/lang/Object;

    .line 137
    .line 138
    iget p1, p1, LF/P;->b:I

    .line 139
    .line 140
    :goto_1
    if-ge v8, p1, :cond_2

    .line 141
    .line 142
    aget-object v2, v1, v8

    .line 143
    .line 144
    check-cast v2, Lz0/t0;

    .line 145
    .line 146
    invoke-virtual {p0, v8}, LM0/q;->get(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    check-cast v3, Lm1/A0;

    .line 151
    .line 152
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    check-cast v2, Landroid/graphics/Rect;

    .line 157
    .line 158
    invoke-interface {v3}, Lm1/A0;->a()Lm1/T0;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    iget v5, v2, Landroid/graphics/Rect;->left:I

    .line 163
    .line 164
    int-to-float v5, v5

    .line 165
    invoke-interface {v0, v4, v5}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v3}, Lm1/A0;->b()Lm1/r;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    iget v5, v2, Landroid/graphics/Rect;->top:I

    .line 173
    .line 174
    int-to-float v5, v5

    .line 175
    invoke-interface {v0, v4, v5}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 176
    .line 177
    .line 178
    invoke-interface {v3}, Lm1/A0;->d()Lm1/T0;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    iget v5, v2, Landroid/graphics/Rect;->right:I

    .line 183
    .line 184
    int-to-float v5, v5

    .line 185
    invoke-interface {v0, v4, v5}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v3}, Lm1/A0;->c()Lm1/r;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 193
    .line 194
    int-to-float v2, v2

    .line 195
    invoke-interface {v0, v3, v2}, Lm1/H0;->C0(Lm1/F0;F)V

    .line 196
    .line 197
    .line 198
    add-int/lit8 v8, v8, 0x1

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    return-object p0
.end method
