.class public final LQ2/d;
.super LQ2/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LQ2/b<",
        "LQ2/d;",
        ">;"
    }
.end annotation


# instance fields
.field public s:LQ2/e;

.field public t:F

.field public u:Z


# direct methods
.method public constructor <init>(LQ2/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LQ2/b;-><init>(LQ2/c;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LQ2/d;->s:LQ2/e;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput p1, p0, LQ2/d;->t:F

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, LQ2/d;->u:Z

    return-void
.end method

.method public constructor <init>(Lde/f;Ljava/lang/Object;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, LQ2/b;-><init>(Lde/f;Ljava/lang/Object;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, LQ2/d;->s:LQ2/e;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 7
    iput p1, p0, LQ2/d;->t:F

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, LQ2/d;->u:Z

    return-void
.end method


# virtual methods
.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, LQ2/d;->s:LQ2/e;

    .line 2
    .line 3
    iget-wide v0, v0, LQ2/e;->b:D

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmpl-double v0, v0, v2

    .line 8
    .line 9
    if-lez v0, :cond_2

    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget-boolean v0, p0, LQ2/b;->f:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, LQ2/d;->u:Z

    .line 27
    .line 28
    :cond_0
    return-void

    .line 29
    :cond_1
    new-instance p0, Landroid/util/AndroidRuntimeException;

    .line 30
    .line 31
    const-string v0, "Animations may only be started on the main thread"

    .line 32
    .line 33
    invoke-direct {p0, v0}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 38
    .line 39
    const-string v0, "Spring animations can only come to an end when there is damping"

    .line 40
    .line 41
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public final f()V
    .locals 5

    .line 1
    iget-object v0, p0, LQ2/d;->s:LQ2/e;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    iget-wide v1, v0, LQ2/e;->i:D

    .line 6
    .line 7
    double-to-float v1, v1

    .line 8
    float-to-double v1, v1

    .line 9
    iget v3, p0, LQ2/b;->g:F

    .line 10
    .line 11
    float-to-double v3, v3

    .line 12
    cmpl-double v3, v1, v3

    .line 13
    .line 14
    if-gtz v3, :cond_8

    .line 15
    .line 16
    iget v3, p0, LQ2/b;->h:F

    .line 17
    .line 18
    float-to-double v3, v3

    .line 19
    cmpg-double v1, v1, v3

    .line 20
    .line 21
    if-ltz v1, :cond_7

    .line 22
    .line 23
    iget v1, p0, LQ2/b;->j:F

    .line 24
    .line 25
    const/high16 v2, 0x3f400000    # 0.75f

    .line 26
    .line 27
    mul-float/2addr v1, v2

    .line 28
    float-to-double v1, v1

    .line 29
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    iput-wide v1, v0, LQ2/e;->d:D

    .line 34
    .line 35
    const-wide v3, 0x404f400000000000L    # 62.5

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    mul-double/2addr v1, v3

    .line 41
    iput-wide v1, v0, LQ2/e;->e:D

    .line 42
    .line 43
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-ne v0, v1, :cond_6

    .line 52
    .line 53
    iget-boolean v0, p0, LQ2/b;->f:Z

    .line 54
    .line 55
    if-nez v0, :cond_5

    .line 56
    .line 57
    if-nez v0, :cond_5

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    iput-boolean v0, p0, LQ2/b;->f:Z

    .line 61
    .line 62
    iget-boolean v0, p0, LQ2/b;->c:Z

    .line 63
    .line 64
    if-nez v0, :cond_0

    .line 65
    .line 66
    iget-object v0, p0, LQ2/b;->e:Lde/f;

    .line 67
    .line 68
    iget-object v1, p0, LQ2/b;->d:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Lde/f;->W0(Ljava/lang/Object;)F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, LQ2/b;->b:F

    .line 75
    .line 76
    :cond_0
    iget v0, p0, LQ2/b;->b:F

    .line 77
    .line 78
    iget v1, p0, LQ2/b;->g:F

    .line 79
    .line 80
    cmpl-float v1, v0, v1

    .line 81
    .line 82
    if-gtz v1, :cond_4

    .line 83
    .line 84
    iget v1, p0, LQ2/b;->h:F

    .line 85
    .line 86
    cmpg-float v0, v0, v1

    .line 87
    .line 88
    if-ltz v0, :cond_4

    .line 89
    .line 90
    sget-object v0, LQ2/a;->f:Ljava/lang/ThreadLocal;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-nez v1, :cond_1

    .line 97
    .line 98
    new-instance v1, LQ2/a;

    .line 99
    .line 100
    invoke-direct {v1}, LQ2/a;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, LQ2/a;

    .line 111
    .line 112
    iget-object v1, v0, LQ2/a;->b:Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-nez v2, :cond_3

    .line 119
    .line 120
    iget-object v2, v0, LQ2/a;->d:LQ2/a$d;

    .line 121
    .line 122
    if-nez v2, :cond_2

    .line 123
    .line 124
    new-instance v2, LQ2/a$d;

    .line 125
    .line 126
    iget-object v3, v0, LQ2/a;->c:LQ2/a$a;

    .line 127
    .line 128
    invoke-direct {v2, v3}, LQ2/a$d;-><init>(LQ2/a$a;)V

    .line 129
    .line 130
    .line 131
    iput-object v2, v0, LQ2/a;->d:LQ2/a$d;

    .line 132
    .line 133
    :cond_2
    iget-object v0, v0, LQ2/a;->d:LQ2/a$d;

    .line 134
    .line 135
    iget-object v2, v0, LQ2/a$d;->c:LQ2/a$d$a;

    .line 136
    .line 137
    iget-object v0, v0, LQ2/a$d;->b:Landroid/view/Choreographer;

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 140
    .line 141
    .line 142
    :cond_3
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_5

    .line 147
    .line 148
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 153
    .line 154
    const-string v0, "Starting value need to be in between min value and max value"

    .line 155
    .line 156
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_5
    return-void

    .line 161
    :cond_6
    new-instance p0, Landroid/util/AndroidRuntimeException;

    .line 162
    .line 163
    const-string v0, "Animations may only be started on the main thread"

    .line 164
    .line 165
    invoke-direct {p0, v0}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p0

    .line 169
    :cond_7
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 170
    .line 171
    const-string v0, "Final position of the spring cannot be less than the min value."

    .line 172
    .line 173
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :cond_8
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 178
    .line 179
    const-string v0, "Final position of the spring cannot be greater than the max value."

    .line 180
    .line 181
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw p0

    .line 185
    :cond_9
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 186
    .line 187
    const-string v0, "Incomplete SpringAnimation: Either final position or a spring force needs to be set."

    .line 188
    .line 189
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p0
.end method
