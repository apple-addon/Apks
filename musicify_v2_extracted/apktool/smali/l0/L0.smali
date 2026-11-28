.class public final Ll0/L0;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "Ll0/P0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0081\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Ll0/L0;",
        "Lo1/Y;",
        "Ll0/P0;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Ll0/l1;

.field public final d:Ll0/m1;

.field public final e:Lm0/q;

.field public final f:LV0/i0;

.field public final g:Z

.field public final h:LK/p1;

.field public final j:LO/D0;

.field public final k:Lh0/q;

.field public final l:Lp0/s;


# direct methods
.method public constructor <init>(ZZLl0/l1;Ll0/m1;Lm0/q;LV0/i0;ZLK/p1;LO/D0;Lh0/q;Lp0/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ll0/L0;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Ll0/L0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Ll0/L0;->c:Ll0/l1;

    .line 9
    .line 10
    iput-object p4, p0, Ll0/L0;->d:Ll0/m1;

    .line 11
    .line 12
    iput-object p5, p0, Ll0/L0;->e:Lm0/q;

    .line 13
    .line 14
    iput-object p6, p0, Ll0/L0;->f:LV0/i0;

    .line 15
    .line 16
    iput-boolean p7, p0, Ll0/L0;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, Ll0/L0;->h:LK/p1;

    .line 19
    .line 20
    iput-object p9, p0, Ll0/L0;->j:LO/D0;

    .line 21
    .line 22
    iput-object p10, p0, Ll0/L0;->k:Lh0/q;

    .line 23
    .line 24
    iput-object p11, p0, Ll0/L0;->l:Lp0/s;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 12

    .line 1
    new-instance v0, Ll0/P0;

    .line 2
    .line 3
    iget-object v10, p0, Ll0/L0;->k:Lh0/q;

    .line 4
    .line 5
    iget-object v11, p0, Ll0/L0;->l:Lp0/s;

    .line 6
    .line 7
    iget-boolean v1, p0, Ll0/L0;->a:Z

    .line 8
    .line 9
    iget-boolean v2, p0, Ll0/L0;->b:Z

    .line 10
    .line 11
    iget-object v3, p0, Ll0/L0;->c:Ll0/l1;

    .line 12
    .line 13
    iget-object v4, p0, Ll0/L0;->d:Ll0/m1;

    .line 14
    .line 15
    iget-object v5, p0, Ll0/L0;->e:Lm0/q;

    .line 16
    .line 17
    iget-object v6, p0, Ll0/L0;->f:LV0/i0;

    .line 18
    .line 19
    iget-boolean v7, p0, Ll0/L0;->g:Z

    .line 20
    .line 21
    iget-object v8, p0, Ll0/L0;->h:LK/p1;

    .line 22
    .line 23
    iget-object v9, p0, Ll0/L0;->j:LO/D0;

    .line 24
    .line 25
    invoke-direct/range {v0 .. v11}, Ll0/P0;-><init>(ZZLl0/l1;Ll0/m1;Lm0/q;LV0/i0;ZLK/p1;LO/D0;Lh0/q;Lp0/s;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 13

    .line 1
    check-cast p1, Ll0/P0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ll0/P0;->u2()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-boolean v1, p1, Ll0/P0;->Q:Z

    .line 8
    .line 9
    iget-object v2, p1, Ll0/P0;->V:Ll0/m1;

    .line 10
    .line 11
    iget-object v3, p1, Ll0/P0;->U:Ll0/l1;

    .line 12
    .line 13
    iget-object v4, p1, Ll0/P0;->W:Lm0/q;

    .line 14
    .line 15
    iget-object v5, p1, Ll0/P0;->Z:LK/p1;

    .line 16
    .line 17
    iget-boolean v6, p0, Ll0/L0;->a:Z

    .line 18
    .line 19
    iput-boolean v6, p1, Ll0/P0;->Q:Z

    .line 20
    .line 21
    iget-boolean v7, p0, Ll0/L0;->b:Z

    .line 22
    .line 23
    iput-boolean v7, p1, Ll0/P0;->T:Z

    .line 24
    .line 25
    iget-object v8, p0, Ll0/L0;->c:Ll0/l1;

    .line 26
    .line 27
    iput-object v8, p1, Ll0/P0;->U:Ll0/l1;

    .line 28
    .line 29
    iget-object v9, p0, Ll0/L0;->d:Ll0/m1;

    .line 30
    .line 31
    iput-object v9, p1, Ll0/P0;->V:Ll0/m1;

    .line 32
    .line 33
    iget-object v10, p0, Ll0/L0;->e:Lm0/q;

    .line 34
    .line 35
    iput-object v10, p1, Ll0/P0;->W:Lm0/q;

    .line 36
    .line 37
    iget-object v11, p0, Ll0/L0;->f:LV0/i0;

    .line 38
    .line 39
    iput-object v11, p1, Ll0/P0;->X:LV0/i0;

    .line 40
    .line 41
    iget-boolean v11, p0, Ll0/L0;->g:Z

    .line 42
    .line 43
    iput-boolean v11, p1, Ll0/P0;->Y:Z

    .line 44
    .line 45
    iget-object v11, p0, Ll0/L0;->h:LK/p1;

    .line 46
    .line 47
    iput-object v11, p1, Ll0/P0;->Z:LK/p1;

    .line 48
    .line 49
    iget-object v12, p0, Ll0/L0;->j:LO/D0;

    .line 50
    .line 51
    iput-object v12, p1, Ll0/P0;->a0:LO/D0;

    .line 52
    .line 53
    iget-object v12, p0, Ll0/L0;->k:Lh0/q;

    .line 54
    .line 55
    iput-object v12, p1, Ll0/P0;->b0:Lh0/q;

    .line 56
    .line 57
    iget-object p0, p0, Ll0/L0;->l:Lp0/s;

    .line 58
    .line 59
    iput-object p0, p1, Ll0/P0;->c0:Lp0/s;

    .line 60
    .line 61
    if-nez v6, :cond_1

    .line 62
    .line 63
    if-eqz v7, :cond_0

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/4 p0, 0x0

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 69
    :goto_1
    iget-object v6, p1, Ll0/P0;->j0:Lm0/g;

    .line 70
    .line 71
    invoke-virtual {v6, v9, v10, v8, p0}, Lm0/g;->u2(Ll0/m1;Lm0/q;Ll0/l1;Z)V

    .line 72
    .line 73
    .line 74
    iget-object p0, p1, Ll0/P0;->k0:Lh0/o;

    .line 75
    .line 76
    iget-object v6, p0, Lh0/o;->Q:Lh0/q;

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    iput-object v7, v6, Lh0/q;->a:Lh0/o;

    .line 80
    .line 81
    iput-object v12, p0, Lh0/o;->Q:Lh0/q;

    .line 82
    .line 83
    iput-object p0, v12, Lh0/q;->a:Lh0/o;

    .line 84
    .line 85
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 86
    .line 87
    if-eqz p0, :cond_2

    .line 88
    .line 89
    sget-object p0, Lh0/p;->Attached:Lh0/p;

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    sget-object p0, Lh0/p;->Detached:Lh0/p;

    .line 93
    .line 94
    :goto_2
    iput-object p0, v12, Lh0/q;->b:Lh0/p;

    .line 95
    .line 96
    invoke-virtual {p1}, Ll0/P0;->u2()Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-nez p0, :cond_4

    .line 101
    .line 102
    iget-object p0, p1, Ll0/P0;->e0:LNj/J0;

    .line 103
    .line 104
    if-eqz p0, :cond_3

    .line 105
    .line 106
    invoke-virtual {p0, v7}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    iput-object v7, p1, Ll0/P0;->e0:LNj/J0;

    .line 110
    .line 111
    iget-object p0, p1, Ll0/P0;->d0:Ll0/D;

    .line 112
    .line 113
    if-eqz p0, :cond_6

    .line 114
    .line 115
    iget-object p0, p0, Ll0/D;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 116
    .line 117
    invoke-virtual {p0, v7}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    check-cast p0, LNj/r0;

    .line 122
    .line 123
    if-eqz p0, :cond_6

    .line 124
    .line 125
    invoke-interface {p0, v7}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_4
    if-eqz v1, :cond_5

    .line 130
    .line 131
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    if-eqz p0, :cond_5

    .line 136
    .line 137
    if-nez v0, :cond_6

    .line 138
    .line 139
    :cond_5
    invoke-virtual {p1}, Ll0/P0;->v2()V

    .line 140
    .line 141
    .line 142
    :cond_6
    :goto_3
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-eqz p0, :cond_8

    .line 147
    .line 148
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    if-eqz p0, :cond_8

    .line 153
    .line 154
    invoke-static {v4, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    if-eqz p0, :cond_8

    .line 159
    .line 160
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    if-nez p0, :cond_7

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_7
    return-void

    .line 168
    :cond_8
    :goto_4
    invoke-static {p1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Ll0/L0;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Ll0/L0;

    .line 12
    .line 13
    iget-boolean v0, p1, Ll0/L0;->a:Z

    .line 14
    .line 15
    iget-boolean v1, p0, Ll0/L0;->a:Z

    .line 16
    .line 17
    if-eq v1, v0, :cond_2

    .line 18
    .line 19
    goto/16 :goto_0

    .line 20
    .line 21
    :cond_2
    iget-boolean v0, p0, Ll0/L0;->b:Z

    .line 22
    .line 23
    iget-boolean v1, p1, Ll0/L0;->b:Z

    .line 24
    .line 25
    if-eq v0, v1, :cond_3

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_3
    iget-object v0, p0, Ll0/L0;->c:Ll0/l1;

    .line 29
    .line 30
    iget-object v1, p1, Ll0/L0;->c:Ll0/l1;

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_4

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_4
    iget-object v0, p0, Ll0/L0;->d:Ll0/m1;

    .line 40
    .line 41
    iget-object v1, p1, Ll0/L0;->d:Ll0/m1;

    .line 42
    .line 43
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_5

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_5
    iget-object v0, p0, Ll0/L0;->e:Lm0/q;

    .line 51
    .line 52
    iget-object v1, p1, Ll0/L0;->e:Lm0/q;

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_6

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_6
    iget-object v0, p0, Ll0/L0;->f:LV0/i0;

    .line 62
    .line 63
    iget-object v1, p1, Ll0/L0;->f:LV0/i0;

    .line 64
    .line 65
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_7

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_7
    iget-boolean v0, p0, Ll0/L0;->g:Z

    .line 73
    .line 74
    iget-boolean v1, p1, Ll0/L0;->g:Z

    .line 75
    .line 76
    if-eq v0, v1, :cond_8

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_8
    iget-object v0, p0, Ll0/L0;->h:LK/p1;

    .line 80
    .line 81
    iget-object v1, p1, Ll0/L0;->h:LK/p1;

    .line 82
    .line 83
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_9

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_9
    iget-object v0, p0, Ll0/L0;->j:LO/D0;

    .line 91
    .line 92
    iget-object v1, p1, Ll0/L0;->j:LO/D0;

    .line 93
    .line 94
    if-eq v0, v1, :cond_a

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_a
    iget-object v0, p0, Ll0/L0;->k:Lh0/q;

    .line 98
    .line 99
    iget-object v1, p1, Ll0/L0;->k:Lh0/q;

    .line 100
    .line 101
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_b

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_b
    iget-object p0, p0, Ll0/L0;->l:Lp0/s;

    .line 109
    .line 110
    iget-object p1, p1, Ll0/L0;->l:Lp0/s;

    .line 111
    .line 112
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-nez p0, :cond_c

    .line 117
    .line 118
    :goto_0
    const/4 p0, 0x0

    .line 119
    return p0

    .line 120
    :cond_c
    :goto_1
    const/4 p0, 0x1

    .line 121
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Ll0/L0;->a:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-boolean v2, p0, Ll0/L0;->b:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Ll0/L0;->c:Ll0/l1;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    add-int/2addr v2, v0

    .line 23
    mul-int/2addr v2, v1

    .line 24
    iget-object v0, p0, Ll0/L0;->d:Ll0/m1;

    .line 25
    .line 26
    invoke-virtual {v0}, Ll0/m1;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    add-int/2addr v0, v2

    .line 31
    mul-int/2addr v0, v1

    .line 32
    iget-object v2, p0, Ll0/L0;->e:Lm0/q;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    add-int/2addr v2, v0

    .line 39
    mul-int/2addr v2, v1

    .line 40
    iget-object v0, p0, Ll0/L0;->f:LV0/i0;

    .line 41
    .line 42
    invoke-virtual {v0}, LV0/i0;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    add-int/2addr v0, v2

    .line 47
    mul-int/2addr v0, v1

    .line 48
    iget-boolean v2, p0, Ll0/L0;->g:Z

    .line 49
    .line 50
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget-object v2, p0, Ll0/L0;->h:LK/p1;

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    add-int/2addr v2, v0

    .line 61
    mul-int/2addr v2, v1

    .line 62
    iget-object v0, p0, Ll0/L0;->j:LO/D0;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    add-int/2addr v0, v2

    .line 69
    mul-int/2addr v0, v1

    .line 70
    iget-object v2, p0, Ll0/L0;->k:Lh0/q;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    add-int/2addr v2, v0

    .line 77
    mul-int/2addr v2, v1

    .line 78
    iget-object p0, p0, Ll0/L0;->l:Lp0/s;

    .line 79
    .line 80
    if-nez p0, :cond_0

    .line 81
    .line 82
    const/4 p0, 0x0

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    :goto_0
    add-int/2addr v2, p0

    .line 89
    return v2
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "TextFieldCoreModifier(isFocused="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Ll0/L0;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", isDragHovered="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Ll0/L0;->b:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", textLayoutState="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Ll0/L0;->c:Ll0/l1;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", textFieldState="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Ll0/L0;->d:Ll0/m1;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", textFieldSelectionState="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Ll0/L0;->e:Lm0/q;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", cursorBrush="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Ll0/L0;->f:LV0/i0;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", writeable="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-boolean v1, p0, Ll0/L0;->g:Z

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", scrollState="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Ll0/L0;->h:LK/p1;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", orientation="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Ll0/L0;->j:LO/D0;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", toolbarRequester="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Ll0/L0;->k:Lh0/q;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", platformSelectionBehaviors="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object p0, p0, Ll0/L0;->l:Lp0/s;

    .line 109
    .line 110
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const/16 p0, 0x29

    .line 114
    .line 115
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method
