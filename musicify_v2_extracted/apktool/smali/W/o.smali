.class public final LW/o;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lm1/i;
.implements Lm1/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW/o$b;
    }
.end annotation


# static fields
.field public static final T:LW/o$a;


# instance fields
.field public L:LW/p;

.field public M:LW/k;

.field public Q:LO/D0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LW/o$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LW/o;->T:LW/o$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final I1()LW/o;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final X0(Loi/l;I)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LW/o;->L:LW/p;

    .line 2
    .line 3
    invoke-interface {v0}, LW/p;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_5

    .line 8
    .line 9
    iget-object v0, p0, LW/o;->L:LW/p;

    .line 10
    .line 11
    invoke-interface {v0}, LW/p;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_5

    .line 16
    .line 17
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, p2}, LW/o;->s2(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LW/o;->L:LW/p;

    .line 30
    .line 31
    invoke-interface {v0}, LW/p;->d()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, LW/o;->L:LW/p;

    .line 37
    .line 38
    invoke-interface {v0}, LW/p;->c()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    :goto_0
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 43
    .line 44
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, LW/o;->M:LW/k;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    new-instance v3, LW/k$a;

    .line 53
    .line 54
    invoke-direct {v3, v0, v0}, LW/k$a;-><init>(II)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v2, LW/k;->a:LB0/c;

    .line 58
    .line 59
    invoke-virtual {v0, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object v3, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v0, p0, LW/o;->L:LW/p;

    .line 65
    .line 66
    invoke-interface {v0}, LW/p;->a()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    mul-int/lit8 v0, v0, 0x2

    .line 71
    .line 72
    iget-object v2, p0, LW/o;->L:LW/p;

    .line 73
    .line 74
    invoke-interface {v2}, LW/p;->getItemCount()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-le v0, v2, :cond_2

    .line 79
    .line 80
    move v0, v2

    .line 81
    :cond_2
    const/4 v2, 0x0

    .line 82
    const/4 v3, 0x0

    .line 83
    :goto_1
    if-nez v2, :cond_4

    .line 84
    .line 85
    iget-object v4, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v4, LW/k$a;

    .line 88
    .line 89
    invoke-virtual {p0, v4, p2}, LW/o;->r2(LW/k$a;I)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    if-ge v3, v0, :cond_4

    .line 96
    .line 97
    iget-object v2, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v2, LW/k$a;

    .line 100
    .line 101
    iget v4, v2, LW/k$a;->a:I

    .line 102
    .line 103
    invoke-virtual {p0, p2}, LW/o;->s2(I)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    iget v2, v2, LW/k$a;->b:I

    .line 108
    .line 109
    if-eqz v5, :cond_3

    .line 110
    .line 111
    add-int/lit8 v2, v2, 0x1

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_3
    add-int/lit8 v4, v4, -0x1

    .line 115
    .line 116
    :goto_2
    iget-object v5, p0, LW/o;->M:LW/k;

    .line 117
    .line 118
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    new-instance v6, LW/k$a;

    .line 122
    .line 123
    invoke-direct {v6, v4, v2}, LW/k$a;-><init>(II)V

    .line 124
    .line 125
    .line 126
    iget-object v2, v5, LW/k;->a:LB0/c;

    .line 127
    .line 128
    invoke-virtual {v2, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iget-object v2, p0, LW/o;->M:LW/k;

    .line 132
    .line 133
    iget-object v4, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v4, LW/k$a;

    .line 136
    .line 137
    iget-object v2, v2, LW/k;->a:LB0/c;

    .line 138
    .line 139
    invoke-virtual {v2, v4}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    iput-object v6, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 143
    .line 144
    add-int/lit8 v3, v3, 0x1

    .line 145
    .line 146
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v2}, Lo1/E;->f()V

    .line 151
    .line 152
    .line 153
    new-instance v2, LW/o$c;

    .line 154
    .line 155
    invoke-direct {v2, p0, v1, p2}, LW/o$c;-><init>(LW/o;Lkotlin/jvm/internal/F;I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {p1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    goto :goto_1

    .line 163
    :cond_4
    iget-object p1, p0, LW/o;->M:LW/k;

    .line 164
    .line 165
    iget-object p2, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast p2, LW/k$a;

    .line 168
    .line 169
    iget-object p1, p1, LW/k;->a:LB0/c;

    .line 170
    .line 171
    invoke-virtual {p1, p2}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {p0}, Lo1/E;->f()V

    .line 179
    .line 180
    .line 181
    return-object v2

    .line 182
    :cond_5
    :goto_3
    sget-object p0, LW/o;->T:LW/o$a;

    .line 183
    .line 184
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    return-object p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 1

    .line 1
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget p2, p0, Lm1/y0;->a:I

    .line 6
    .line 7
    iget p3, p0, Lm1/y0;->b:I

    .line 8
    .line 9
    new-instance p4, LW/n;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p4, p0, v0}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 16
    .line 17
    invoke-interface {p1, p2, p3, p0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final r2(LW/k$a;I)Z
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x6

    .line 7
    if-ne p2, v0, :cond_1

    .line 8
    .line 9
    :goto_0
    iget-object v0, p0, LW/o;->Q:LO/D0;

    .line 10
    .line 11
    sget-object v2, LO/D0;->Horizontal:LO/D0;

    .line 12
    .line 13
    if-ne v0, v2, :cond_5

    .line 14
    .line 15
    goto :goto_4

    .line 16
    :cond_1
    const/4 v0, 0x3

    .line 17
    if-ne p2, v0, :cond_2

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_2
    const/4 v0, 0x4

    .line 21
    if-ne p2, v0, :cond_3

    .line 22
    .line 23
    :goto_1
    iget-object v0, p0, LW/o;->Q:LO/D0;

    .line 24
    .line 25
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 26
    .line 27
    if-ne v0, v2, :cond_5

    .line 28
    .line 29
    goto :goto_4

    .line 30
    :cond_3
    if-ne p2, v1, :cond_4

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_4
    const/4 v0, 0x2

    .line 34
    if-ne p2, v0, :cond_8

    .line 35
    .line 36
    :cond_5
    :goto_2
    invoke-virtual {p0, p2}, LW/o;->s2(I)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_6

    .line 41
    .line 42
    iget p1, p1, LW/k$a;->b:I

    .line 43
    .line 44
    iget-object p0, p0, LW/o;->L:LW/p;

    .line 45
    .line 46
    invoke-interface {p0}, LW/p;->getItemCount()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    sub-int/2addr p0, v1

    .line 51
    if-ge p1, p0, :cond_7

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_6
    iget p0, p1, LW/k$a;->a:I

    .line 55
    .line 56
    if-lez p0, :cond_7

    .line 57
    .line 58
    :goto_3
    return v1

    .line 59
    :cond_7
    :goto_4
    const/4 p0, 0x0

    .line 60
    return p0

    .line 61
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "Lazy list does not support beyond bounds layout for the specified direction"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0
.end method

.method public final s2(I)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p1, v1, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    const/4 v2, 0x2

    .line 7
    if-ne p1, v2, :cond_1

    .line 8
    .line 9
    return v1

    .line 10
    :cond_1
    const/4 v3, 0x5

    .line 11
    if-ne p1, v3, :cond_2

    .line 12
    .line 13
    return v0

    .line 14
    :cond_2
    const/4 v3, 0x6

    .line 15
    if-ne p1, v3, :cond_3

    .line 16
    .line 17
    return v1

    .line 18
    :cond_3
    const/4 v3, 0x3

    .line 19
    if-ne p1, v3, :cond_6

    .line 20
    .line 21
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object p0, p0, Lo1/E;->c0:LO1/n;

    .line 26
    .line 27
    sget-object p1, LW/o$b;->a:[I

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    aget p0, p1, p0

    .line 34
    .line 35
    if-eq p0, v1, :cond_5

    .line 36
    .line 37
    if-ne p0, v2, :cond_4

    .line 38
    .line 39
    return v1

    .line 40
    :cond_4
    new-instance p0, Lai/n;

    .line 41
    .line 42
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_5
    return v0

    .line 47
    :cond_6
    const/4 v3, 0x4

    .line 48
    if-ne p1, v3, :cond_9

    .line 49
    .line 50
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    iget-object p0, p0, Lo1/E;->c0:LO1/n;

    .line 55
    .line 56
    sget-object p1, LW/o$b;->a:[I

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    aget p0, p1, p0

    .line 63
    .line 64
    if-eq p0, v1, :cond_8

    .line 65
    .line 66
    if-ne p0, v2, :cond_7

    .line 67
    .line 68
    return v0

    .line 69
    :cond_7
    new-instance p0, Lai/n;

    .line 70
    .line 71
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_8
    return v1

    .line 76
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    const-string p1, "Lazy list does not support beyond bounds layout for the specified direction"

    .line 79
    .line 80
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p0
.end method
