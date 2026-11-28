.class public abstract Lo1/m;
.super LO0/i$c;
.source "MusicApp"


# instance fields
.field public final L:I

.field public M:LO0/i$c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lo1/h0;->e(LO0/i$c;)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lo1/m;->L:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final h2()V
    .locals 2

    .line 1
    invoke-super {p0}, LO0/i$c;->h2()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lo1/m;->M:LO0/i$c;

    .line 5
    .line 6
    :goto_0
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v1, p0, LO0/i$c;->h:Lo1/d0;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LO0/i$c;->q2(Lo1/d0;)V

    .line 11
    .line 12
    .line 13
    iget-boolean v1, v0, LO0/i$c;->H:Z

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, LO0/i$c;->h2()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-void
.end method

.method public final i2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/m;->M:LO0/i$c;

    .line 2
    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LO0/i$c;->i2()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-super {p0}, LO0/i$c;->i2()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final m2()V
    .locals 0

    .line 1
    invoke-super {p0}, LO0/i$c;->m2()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 5
    .line 6
    :goto_0
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LO0/i$c;->m2()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method public final n2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/m;->M:LO0/i$c;

    .line 2
    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LO0/i$c;->n2()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-super {p0}, LO0/i$c;->n2()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final o2()V
    .locals 0

    .line 1
    invoke-super {p0}, LO0/i$c;->o2()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 5
    .line 6
    :goto_0
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LO0/i$c;->o2()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method public final p2(LO0/i$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 4
    .line 5
    :goto_0
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LO0/i$c;->p2(LO0/i$c;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method public final q2(Lo1/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/i$c;->h:Lo1/d0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 4
    .line 5
    :goto_0
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LO0/i$c;->q2(Lo1/d0;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method public final r2(Lo1/j;)Lo1/j;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lo1/j;",
            ">(TT;)TT;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lo1/j;->g()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq v0, p1, :cond_3

    .line 7
    .line 8
    instance-of v2, p1, LO0/i$c;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, p1

    .line 13
    check-cast v2, LO0/i$c;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v2, v1

    .line 17
    :goto_0
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v1, v2, LO0/i$c;->e:LO0/i$c;

    .line 20
    .line 21
    :cond_1
    iget-object v2, p0, LO0/i$c;->a:LO0/i$c;

    .line 22
    .line 23
    if-ne v0, v2, :cond_2

    .line 24
    .line 25
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p1, "Cannot delegate to an already delegated node"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_3
    iget-boolean v2, v0, LO0/i$c;->H:Z

    .line 42
    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    const-string v2, "Cannot delegate to an already attached node"

    .line 46
    .line 47
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_4
    iget-object v2, p0, LO0/i$c;->a:LO0/i$c;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, LO0/i$c;->p2(LO0/i$c;)V

    .line 53
    .line 54
    .line 55
    iget v2, p0, LO0/i$c;->c:I

    .line 56
    .line 57
    invoke-static {v0}, Lo1/h0;->f(LO0/i$c;)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    iput v3, v0, LO0/i$c;->c:I

    .line 62
    .line 63
    iget v4, p0, LO0/i$c;->c:I

    .line 64
    .line 65
    and-int/lit8 v5, v3, 0x2

    .line 66
    .line 67
    if-eqz v5, :cond_5

    .line 68
    .line 69
    and-int/lit8 v4, v4, 0x2

    .line 70
    .line 71
    if-eqz v4, :cond_5

    .line 72
    .line 73
    instance-of v4, p0, Lo1/B;

    .line 74
    .line 75
    if-nez v4, :cond_5

    .line 76
    .line 77
    new-instance v4, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string v6, "Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: "

    .line 80
    .line 81
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v6, "\nDelegate Node: "

    .line 88
    .line 89
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v4}, Ll1/a;->b(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_5
    iget-object v4, p0, Lo1/m;->M:LO0/i$c;

    .line 103
    .line 104
    iput-object v4, v0, LO0/i$c;->f:LO0/i$c;

    .line 105
    .line 106
    iput-object v0, p0, Lo1/m;->M:LO0/i$c;

    .line 107
    .line 108
    iput-object p0, v0, LO0/i$c;->e:LO0/i$c;

    .line 109
    .line 110
    iget v4, p0, LO0/i$c;->c:I

    .line 111
    .line 112
    or-int/2addr v3, v4

    .line 113
    const/4 v4, 0x0

    .line 114
    invoke-virtual {p0, v3, v4}, Lo1/m;->t2(IZ)V

    .line 115
    .line 116
    .line 117
    iget-boolean v3, p0, LO0/i$c;->H:Z

    .line 118
    .line 119
    if-eqz v3, :cond_9

    .line 120
    .line 121
    if-eqz v5, :cond_7

    .line 122
    .line 123
    and-int/lit8 v2, v2, 0x2

    .line 124
    .line 125
    if-eqz v2, :cond_6

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_6
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iget-object v2, v2, Lo1/E;->i0:Lo1/b0;

    .line 133
    .line 134
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 135
    .line 136
    invoke-virtual {p0, v1}, LO0/i$c;->q2(Lo1/d0;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Lo1/b0;->g()V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_7
    :goto_1
    iget-object v1, p0, LO0/i$c;->h:Lo1/d0;

    .line 144
    .line 145
    invoke-virtual {p0, v1}, Lo1/m;->q2(Lo1/d0;)V

    .line 146
    .line 147
    .line 148
    :goto_2
    invoke-virtual {v0}, LO0/i$c;->h2()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, LO0/i$c;->n2()V

    .line 152
    .line 153
    .line 154
    iget-boolean p0, v0, LO0/i$c;->H:Z

    .line 155
    .line 156
    if-nez p0, :cond_8

    .line 157
    .line 158
    const-string p0, "autoInvalidateInsertedNode called on unattached node"

    .line 159
    .line 160
    invoke-static {p0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :cond_8
    const/4 p0, -0x1

    .line 164
    const/4 v1, 0x1

    .line 165
    invoke-static {v0, p0, v1}, Lo1/h0;->a(LO0/i$c;II)V

    .line 166
    .line 167
    .line 168
    :cond_9
    :goto_3
    return-object p1
.end method

.method public final s2(Lo1/j;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lo1/m;->M:LO0/i$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v2, v1

    .line 5
    :goto_0
    if-eqz v0, :cond_6

    .line 6
    .line 7
    if-ne v0, p1, :cond_5

    .line 8
    .line 9
    iget-boolean p1, v0, LO0/i$c;->H:Z

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    sget-object v4, Lo1/h0;->a:LF/G;

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const-string p1, "autoInvalidateRemovedNode called on unattached node"

    .line 19
    .line 20
    invoke-static {p1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 p1, -0x1

    .line 24
    invoke-static {v0, p1, v3}, Lo1/h0;->a(LO0/i$c;II)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, LO0/i$c;->o2()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LO0/i$c;->i2()V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {v0, v0}, LO0/i$c;->p2(LO0/i$c;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    iput p1, v0, LO0/i$c;->d:I

    .line 38
    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    iget-object p1, v0, LO0/i$c;->f:LO0/i$c;

    .line 42
    .line 43
    iput-object p1, p0, Lo1/m;->M:LO0/i$c;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget-object p1, v0, LO0/i$c;->f:LO0/i$c;

    .line 47
    .line 48
    iput-object p1, v2, LO0/i$c;->f:LO0/i$c;

    .line 49
    .line 50
    :goto_1
    iput-object v1, v0, LO0/i$c;->f:LO0/i$c;

    .line 51
    .line 52
    iput-object v1, v0, LO0/i$c;->e:LO0/i$c;

    .line 53
    .line 54
    iget p1, p0, LO0/i$c;->c:I

    .line 55
    .line 56
    invoke-static {p0}, Lo1/h0;->f(LO0/i$c;)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/4 v2, 0x1

    .line 61
    invoke-virtual {p0, v0, v2}, Lo1/m;->t2(IZ)V

    .line 62
    .line 63
    .line 64
    iget-boolean v2, p0, LO0/i$c;->H:Z

    .line 65
    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    and-int/2addr p1, v3

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    and-int/lit8 p1, v0, 0x2

    .line 72
    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object p1, p1, Lo1/E;->i0:Lo1/b0;

    .line 81
    .line 82
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 83
    .line 84
    invoke-virtual {p0, v1}, LO0/i$c;->q2(Lo1/d0;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lo1/b0;->g()V

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_2
    return-void

    .line 91
    :cond_5
    iget-object v2, v0, LO0/i$c;->f:LO0/i$c;

    .line 92
    .line 93
    move-object v5, v2

    .line 94
    move-object v2, v0

    .line 95
    move-object v0, v5

    .line 96
    goto :goto_0

    .line 97
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 98
    .line 99
    new-instance v0, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string v1, "Could not find delegate: "

    .line 102
    .line 103
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0
.end method

.method public final t2(IZ)V
    .locals 2

    .line 1
    iget v0, p0, LO0/i$c;->c:I

    .line 2
    .line 3
    iput p1, p0, LO0/i$c;->c:I

    .line 4
    .line 5
    if-eq v0, p1, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 8
    .line 9
    if-ne v0, p0, :cond_0

    .line 10
    .line 11
    iput p1, p0, LO0/i$c;->d:I

    .line 12
    .line 13
    :cond_0
    iget-boolean v1, p0, LO0/i$c;->H:Z

    .line 14
    .line 15
    if-eqz v1, :cond_4

    .line 16
    .line 17
    :goto_0
    if-eqz p0, :cond_1

    .line 18
    .line 19
    iget v1, p0, LO0/i$c;->c:I

    .line 20
    .line 21
    or-int/2addr p1, v1

    .line 22
    iput p1, p0, LO0/i$c;->c:I

    .line 23
    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    if-eqz p2, :cond_2

    .line 30
    .line 31
    if-ne p0, v0, :cond_2

    .line 32
    .line 33
    invoke-static {v0}, Lo1/h0;->f(LO0/i$c;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, v0, LO0/i$c;->c:I

    .line 38
    .line 39
    :cond_2
    if-eqz p0, :cond_3

    .line 40
    .line 41
    iget-object p2, p0, LO0/i$c;->f:LO0/i$c;

    .line 42
    .line 43
    if-eqz p2, :cond_3

    .line 44
    .line 45
    iget p2, p2, LO0/i$c;->d:I

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    const/4 p2, 0x0

    .line 49
    :goto_1
    or-int/2addr p1, p2

    .line 50
    :goto_2
    if-eqz p0, :cond_4

    .line 51
    .line 52
    iget p2, p0, LO0/i$c;->c:I

    .line 53
    .line 54
    or-int/2addr p1, p2

    .line 55
    iput p1, p0, LO0/i$c;->d:I

    .line 56
    .line 57
    iget-object p0, p0, LO0/i$c;->e:LO0/i$c;

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    return-void
.end method
