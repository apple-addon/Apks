.class public final Lad/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lad/d;
.implements Lbd/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lad/i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lad/d;",
        "Lbd/h;"
    }
.end annotation


# static fields
.field public static final B:Z


# instance fields
.field public final A:Ljava/lang/RuntimeException;

.field public final a:Lfd/d$a;

.field public final b:Ljava/lang/Object;

.field public final c:Lad/f;

.field public final d:Ljava/lang/Object;

.field public final e:Landroid/content/Context;

.field public final f:Lcom/bumptech/glide/e;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final i:Lad/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lad/a<",
            "*>;"
        }
    .end annotation
.end field

.field public final j:I

.field public final k:I

.field public final l:Lcom/bumptech/glide/g;

.field public final m:Lbd/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbd/i<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final n:Ljava/util/ArrayList;

.field public final o:Lcd/a$a;

.field public final p:Ljava/util/concurrent/Executor;

.field public q:LKc/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/v<",
            "TR;>;"
        }
    .end annotation
.end field

.field public r:LKc/m$d;

.field public volatile s:LKc/m;

.field public t:Lad/i$a;

.field public u:Landroid/graphics/drawable/Drawable;

.field public v:Landroid/graphics/drawable/Drawable;

.field public w:Landroid/graphics/drawable/Drawable;

.field public x:I

.field public y:I

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "GlideRequest"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Lad/i;->B:Z

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/bumptech/glide/e;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lad/a;IILcom/bumptech/glide/g;Lbd/i;Lad/f;Ljava/util/ArrayList;Lad/e;LKc/m;Ljava/util/concurrent/Executor;)V
    .locals 2

    .line 1
    sget-object v0, Lcd/a;->a:Lcd/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-boolean v1, Lad/i;->B:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v1, Lfd/d$a;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lad/i;->a:Lfd/d$a;

    .line 23
    .line 24
    iput-object p3, p0, Lad/i;->b:Ljava/lang/Object;

    .line 25
    .line 26
    iput-object p1, p0, Lad/i;->e:Landroid/content/Context;

    .line 27
    .line 28
    iput-object p2, p0, Lad/i;->f:Lcom/bumptech/glide/e;

    .line 29
    .line 30
    iput-object p4, p0, Lad/i;->g:Ljava/lang/Object;

    .line 31
    .line 32
    iput-object p5, p0, Lad/i;->h:Ljava/lang/Class;

    .line 33
    .line 34
    iput-object p6, p0, Lad/i;->i:Lad/a;

    .line 35
    .line 36
    iput p7, p0, Lad/i;->j:I

    .line 37
    .line 38
    iput p8, p0, Lad/i;->k:I

    .line 39
    .line 40
    iput-object p9, p0, Lad/i;->l:Lcom/bumptech/glide/g;

    .line 41
    .line 42
    iput-object p10, p0, Lad/i;->m:Lbd/i;

    .line 43
    .line 44
    iput-object p11, p0, Lad/i;->c:Lad/f;

    .line 45
    .line 46
    iput-object p12, p0, Lad/i;->n:Ljava/util/ArrayList;

    .line 47
    .line 48
    iput-object p13, p0, Lad/i;->d:Ljava/lang/Object;

    .line 49
    .line 50
    move-object/from16 p1, p14

    .line 51
    .line 52
    iput-object p1, p0, Lad/i;->s:LKc/m;

    .line 53
    .line 54
    iput-object v0, p0, Lad/i;->o:Lcd/a$a;

    .line 55
    .line 56
    move-object/from16 p1, p15

    .line 57
    .line 58
    iput-object p1, p0, Lad/i;->p:Ljava/util/concurrent/Executor;

    .line 59
    .line 60
    sget-object p1, Lad/i$a;->PENDING:Lad/i$a;

    .line 61
    .line 62
    iput-object p1, p0, Lad/i;->t:Lad/i$a;

    .line 63
    .line 64
    iget-object p1, p0, Lad/i;->A:Ljava/lang/RuntimeException;

    .line 65
    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    iget-object p1, p2, Lcom/bumptech/glide/e;->h:Lcom/bumptech/glide/f;

    .line 69
    .line 70
    iget-object p1, p1, Lcom/bumptech/glide/f;->a:Ljava/util/Map;

    .line 71
    .line 72
    const-class p2, Lcom/bumptech/glide/d$c;

    .line 73
    .line 74
    invoke-interface {p1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_1

    .line 79
    .line 80
    new-instance p1, Ljava/lang/RuntimeException;

    .line 81
    .line 82
    const-string p2, "Glide request origin trace"

    .line 83
    .line 84
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iput-object p1, p0, Lad/i;->A:Ljava/lang/RuntimeException;

    .line 88
    .line 89
    :cond_1
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lad/i;->t:Lad/i$a;

    .line 5
    .line 6
    sget-object v1, Lad/i$a;->COMPLETE:Lad/i$a;

    .line 7
    .line 8
    if-ne p0, v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return p0

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method public final b()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lad/i;->t:Lad/i$a;

    .line 5
    .line 6
    sget-object v1, Lad/i$a;->COMPLETE:Lad/i$a;

    .line 7
    .line 8
    if-ne p0, v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return p0

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method public final c(II)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lad/i;->a:Lfd/d$a;

    .line 8
    .line 9
    invoke-virtual {v3}, Lfd/d$a;->a()V

    .line 10
    .line 11
    .line 12
    iget-object v3, v0, Lad/i;->b:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v3

    .line 15
    :try_start_0
    sget-boolean v21, Lad/i;->B:Z

    .line 16
    .line 17
    if-eqz v21, :cond_0

    .line 18
    .line 19
    sget v4, Led/h;->a:I

    .line 20
    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :goto_0
    move-object v1, v3

    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_0
    :goto_1
    iget-object v4, v0, Lad/i;->t:Lad/i$a;

    .line 29
    .line 30
    sget-object v5, Lad/i$a;->WAITING_FOR_SIZE:Lad/i$a;

    .line 31
    .line 32
    if-eq v4, v5, :cond_1

    .line 33
    .line 34
    monitor-exit v3

    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sget-object v4, Lad/i$a;->RUNNING:Lad/i$a;

    .line 39
    .line 40
    iput-object v4, v0, Lad/i;->t:Lad/i$a;

    .line 41
    .line 42
    iget-object v5, v0, Lad/i;->i:Lad/a;

    .line 43
    .line 44
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    const/high16 v5, 0x3f800000    # 1.0f

    .line 48
    .line 49
    const/high16 v6, -0x80000000

    .line 50
    .line 51
    if-ne v1, v6, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    int-to-float v1, v1

    .line 55
    mul-float/2addr v1, v5

    .line 56
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    :goto_2
    iput v1, v0, Lad/i;->x:I

    .line 61
    .line 62
    if-ne v2, v6, :cond_3

    .line 63
    .line 64
    move v1, v2

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    int-to-float v1, v2

    .line 67
    mul-float/2addr v5, v1

    .line 68
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    :goto_3
    iput v1, v0, Lad/i;->y:I

    .line 73
    .line 74
    if-eqz v21, :cond_4

    .line 75
    .line 76
    sget v1, Led/h;->a:I

    .line 77
    .line 78
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 79
    .line 80
    .line 81
    :cond_4
    iget-object v2, v0, Lad/i;->s:LKc/m;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    move-object v1, v3

    .line 84
    :try_start_1
    iget-object v3, v0, Lad/i;->f:Lcom/bumptech/glide/e;

    .line 85
    .line 86
    move-object v5, v4

    .line 87
    iget-object v4, v0, Lad/i;->g:Ljava/lang/Object;

    .line 88
    .line 89
    iget-object v6, v0, Lad/i;->i:Lad/a;

    .line 90
    .line 91
    move-object v7, v5

    .line 92
    iget-object v5, v6, Lad/a;->j:LIc/f;

    .line 93
    .line 94
    iget v8, v0, Lad/i;->x:I

    .line 95
    .line 96
    move-object v9, v7

    .line 97
    iget v7, v0, Lad/i;->y:I

    .line 98
    .line 99
    move v10, v8

    .line 100
    iget-object v8, v6, Lad/a;->H:Ljava/lang/Class;

    .line 101
    .line 102
    move-object v11, v9

    .line 103
    iget-object v9, v0, Lad/i;->h:Ljava/lang/Class;

    .line 104
    .line 105
    move v12, v10

    .line 106
    iget-object v10, v0, Lad/i;->l:Lcom/bumptech/glide/g;

    .line 107
    .line 108
    move-object v13, v11

    .line 109
    iget-object v11, v6, Lad/a;->b:LKc/l;

    .line 110
    .line 111
    move v14, v12

    .line 112
    iget-object v12, v6, Lad/a;->y:Led/b;

    .line 113
    .line 114
    move-object v15, v13

    .line 115
    iget-boolean v13, v6, Lad/a;->k:Z

    .line 116
    .line 117
    move/from16 v16, v14

    .line 118
    .line 119
    iget-boolean v14, v6, Lad/a;->U:Z

    .line 120
    .line 121
    move-object/from16 v17, v15

    .line 122
    .line 123
    iget-object v15, v6, Lad/a;->x:LIc/i;

    .line 124
    .line 125
    move-object/from16 v18, v2

    .line 126
    .line 127
    iget-boolean v2, v6, Lad/a;->f:Z

    .line 128
    .line 129
    move/from16 v19, v2

    .line 130
    .line 131
    iget-boolean v2, v6, Lad/a;->V:Z

    .line 132
    .line 133
    iget-boolean v6, v6, Lad/a;->T:Z

    .line 134
    .line 135
    move/from16 v20, v2

    .line 136
    .line 137
    iget-object v2, v0, Lad/i;->p:Ljava/util/concurrent/Executor;

    .line 138
    .line 139
    move/from16 v22, v19

    .line 140
    .line 141
    move-object/from16 v19, v0

    .line 142
    .line 143
    move-object/from16 v0, v17

    .line 144
    .line 145
    move/from16 v17, v20

    .line 146
    .line 147
    move-object/from16 v20, v2

    .line 148
    .line 149
    move-object/from16 v2, v18

    .line 150
    .line 151
    move/from16 v18, v6

    .line 152
    .line 153
    move/from16 v6, v16

    .line 154
    .line 155
    move/from16 v16, v22

    .line 156
    .line 157
    invoke-virtual/range {v2 .. v20}, LKc/m;->a(Lcom/bumptech/glide/e;Ljava/lang/Object;LIc/f;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/g;LKc/l;Led/b;ZZLIc/i;ZZZLad/i;Ljava/util/concurrent/Executor;)LKc/m$d;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    move-object/from16 v3, v19

    .line 162
    .line 163
    iput-object v2, v3, Lad/i;->r:LKc/m$d;

    .line 164
    .line 165
    iget-object v2, v3, Lad/i;->t:Lad/i$a;

    .line 166
    .line 167
    if-eq v2, v0, :cond_5

    .line 168
    .line 169
    const/4 v0, 0x0

    .line 170
    iput-object v0, v3, Lad/i;->r:LKc/m$d;

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :catchall_1
    move-exception v0

    .line 174
    goto :goto_5

    .line 175
    :cond_5
    :goto_4
    if-eqz v21, :cond_6

    .line 176
    .line 177
    sget v0, Led/h;->a:I

    .line 178
    .line 179
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 180
    .line 181
    .line 182
    :cond_6
    monitor-exit v1

    .line 183
    return-void

    .line 184
    :goto_5
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 185
    throw v0
.end method

.method public final clear()V
    .locals 5

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lad/i;->z:Z

    .line 5
    .line 6
    if-nez v1, :cond_5

    .line 7
    .line 8
    iget-object v1, p0, Lad/i;->a:Lfd/d$a;

    .line 9
    .line 10
    invoke-virtual {v1}, Lfd/d$a;->a()V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lad/i;->t:Lad/i$a;

    .line 14
    .line 15
    sget-object v2, Lad/i$a;->CLEARED:Lad/i$a;

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {p0}, Lad/i;->d()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lad/i;->q:LKc/v;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iput-object v3, p0, Lad/i;->q:LKc/v;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object v1, v3

    .line 35
    :goto_0
    iget-object v3, p0, Lad/i;->d:Ljava/lang/Object;

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v3, p0}, Lad/e;->c(Lad/d;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    :cond_2
    iget-object v3, p0, Lad/i;->m:Lbd/i;

    .line 46
    .line 47
    invoke-virtual {p0}, Lad/i;->e()Landroid/graphics/drawable/Drawable;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v3, v4}, Lbd/i;->g(Landroid/graphics/drawable/Drawable;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iput-object v2, p0, Lad/i;->t:Lad/i$a;

    .line 55
    .line 56
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    iget-object p0, p0, Lad/i;->s:LKc/m;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v1}, LKc/m;->e(LKc/v;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    return-void

    .line 68
    :cond_5
    :try_start_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    const-string v1, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    .line 71
    .line 72
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p0

    .line 76
    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw p0
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lad/i;->z:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lad/i;->a:Lfd/d$a;

    .line 6
    .line 7
    invoke-virtual {v0}, Lfd/d$a;->a()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lad/i;->m:Lbd/i;

    .line 11
    .line 12
    invoke-interface {v0, p0}, Lbd/i;->e(Lad/i;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lad/i;->r:LKc/m$d;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, LKc/m$d;->c:LKc/m;

    .line 20
    .line 21
    monitor-enter v1

    .line 22
    :try_start_0
    iget-object v2, v0, LKc/m$d;->a:LKc/n;

    .line 23
    .line 24
    iget-object v0, v0, LKc/m$d;->b:Lad/i;

    .line 25
    .line 26
    invoke-virtual {v2, v0}, LKc/n;->h(Lad/i;)V

    .line 27
    .line 28
    .line 29
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, Lad/i;->r:LKc/m$d;

    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw p0

    .line 37
    :cond_0
    return-void

    .line 38
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v0, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    .line 41
    .line 42
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0
.end method

.method public final e()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lad/i;->v:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lad/i;->i:Lad/a;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lad/i;->v:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lad/i;->v:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    return-object p0
.end method

.method public final f()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lad/i;->t:Lad/i$a;

    .line 5
    .line 6
    sget-object v1, Lad/i$a;->CLEARED:Lad/i$a;

    .line 7
    .line 8
    if-ne p0, v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return p0

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method public final g(Lad/d;)Z
    .locals 14

    .line 1
    instance-of v0, p1, Lad/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_4

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget v2, p0, Lad/i;->j:I

    .line 12
    .line 13
    iget v3, p0, Lad/i;->k:I

    .line 14
    .line 15
    iget-object v4, p0, Lad/i;->g:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v5, p0, Lad/i;->h:Ljava/lang/Class;

    .line 18
    .line 19
    iget-object v6, p0, Lad/i;->i:Lad/a;

    .line 20
    .line 21
    iget-object v7, p0, Lad/i;->l:Lcom/bumptech/glide/g;

    .line 22
    .line 23
    iget-object p0, p0, Lad/i;->n:Ljava/util/ArrayList;

    .line 24
    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    goto/16 :goto_6

    .line 34
    .line 35
    :cond_1
    move p0, v1

    .line 36
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    check-cast p1, Lad/i;

    .line 38
    .line 39
    iget-object v8, p1, Lad/i;->b:Ljava/lang/Object;

    .line 40
    .line 41
    monitor-enter v8

    .line 42
    :try_start_1
    iget v0, p1, Lad/i;->j:I

    .line 43
    .line 44
    iget v9, p1, Lad/i;->k:I

    .line 45
    .line 46
    iget-object v10, p1, Lad/i;->g:Ljava/lang/Object;

    .line 47
    .line 48
    iget-object v11, p1, Lad/i;->h:Ljava/lang/Class;

    .line 49
    .line 50
    iget-object v12, p1, Lad/i;->i:Lad/a;

    .line 51
    .line 52
    iget-object v13, p1, Lad/i;->l:Lcom/bumptech/glide/g;

    .line 53
    .line 54
    iget-object p1, p1, Lad/i;->n:Ljava/util/ArrayList;

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    goto :goto_1

    .line 63
    :catchall_1
    move-exception p0

    .line 64
    goto :goto_5

    .line 65
    :cond_2
    move p1, v1

    .line 66
    :goto_1
    monitor-exit v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 67
    if-ne v2, v0, :cond_8

    .line 68
    .line 69
    if-ne v3, v9, :cond_8

    .line 70
    .line 71
    sget-object v0, Led/l;->a:[C

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    if-nez v4, :cond_4

    .line 75
    .line 76
    if-nez v10, :cond_3

    .line 77
    .line 78
    move v2, v0

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move v2, v1

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    instance-of v2, v4, LOc/o;

    .line 83
    .line 84
    if-eqz v2, :cond_5

    .line 85
    .line 86
    check-cast v4, LOc/o;

    .line 87
    .line 88
    invoke-interface {v4}, LOc/o;->a()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    goto :goto_2

    .line 93
    :cond_5
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    :goto_2
    if-eqz v2, :cond_8

    .line 98
    .line 99
    invoke-virtual {v5, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_8

    .line 104
    .line 105
    if-nez v6, :cond_7

    .line 106
    .line 107
    if-nez v12, :cond_6

    .line 108
    .line 109
    move v2, v0

    .line 110
    goto :goto_3

    .line 111
    :cond_6
    move v2, v1

    .line 112
    goto :goto_3

    .line 113
    :cond_7
    invoke-virtual {v6, v12}, Lad/a;->l(Lad/a;)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    :goto_3
    if-eqz v2, :cond_8

    .line 118
    .line 119
    if-ne v7, v13, :cond_8

    .line 120
    .line 121
    if-ne p0, p1, :cond_8

    .line 122
    .line 123
    return v0

    .line 124
    :cond_8
    :goto_4
    return v1

    .line 125
    :goto_5
    :try_start_2
    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 126
    throw p0

    .line 127
    :goto_6
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 128
    throw p0
.end method

.method public final h(LKc/q;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lad/i;->a:Lfd/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lfd/d$a;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lad/i;->f:Lcom/bumptech/glide/e;

    .line 13
    .line 14
    iget v1, v1, Lcom/bumptech/glide/e;->i:I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-gt v1, p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, Lad/i;->g:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    const/4 p2, 0x4

    .line 25
    if-gt v1, p2, :cond_0

    .line 26
    .line 27
    new-instance p2, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-static {p1, p2}, LKc/q;->a(Ljava/lang/Throwable;Ljava/util/ArrayList;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    move v3, v2

    .line 40
    :goto_0
    if-ge v3, v1, :cond_0

    .line 41
    .line 42
    add-int/lit8 v4, v3, 0x1

    .line 43
    .line 44
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/lang/Throwable;

    .line 49
    .line 50
    move v3, v4

    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p0

    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_0
    const/4 p2, 0x0

    .line 56
    iput-object p2, p0, Lad/i;->r:LKc/m$d;

    .line 57
    .line 58
    sget-object v1, Lad/i$a;->FAILED:Lad/i$a;

    .line 59
    .line 60
    iput-object v1, p0, Lad/i;->t:Lad/i$a;

    .line 61
    .line 62
    iget-object v1, p0, Lad/i;->d:Ljava/lang/Object;

    .line 63
    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    invoke-interface {v1, p0}, Lad/e;->e(Lad/d;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    const/4 v1, 0x1

    .line 70
    iput-boolean v1, p0, Lad/i;->z:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    .line 72
    :try_start_1
    iget-object v3, p0, Lad/i;->n:Ljava/util/ArrayList;

    .line 73
    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_3

    .line 85
    .line 86
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    check-cast v4, Lad/g;

    .line 91
    .line 92
    iget-object v5, p0, Lad/i;->g:Ljava/lang/Object;

    .line 93
    .line 94
    iget-object v6, p0, Lad/i;->m:Lbd/i;

    .line 95
    .line 96
    iget-object v7, p0, Lad/i;->d:Ljava/lang/Object;

    .line 97
    .line 98
    if-eqz v7, :cond_2

    .line 99
    .line 100
    invoke-interface {v7}, Lad/e;->getRoot()Lad/e;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-interface {v7}, Lad/e;->b()Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    :cond_2
    invoke-interface {v4, p1, v5, v6}, Lad/g;->j(LKc/q;Ljava/lang/Object;Lbd/i;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :catchall_1
    move-exception p1

    .line 113
    goto/16 :goto_5

    .line 114
    .line 115
    :cond_3
    iget-object v3, p0, Lad/i;->c:Lad/f;

    .line 116
    .line 117
    if-eqz v3, :cond_5

    .line 118
    .line 119
    iget-object v4, p0, Lad/i;->g:Ljava/lang/Object;

    .line 120
    .line 121
    iget-object v5, p0, Lad/i;->m:Lbd/i;

    .line 122
    .line 123
    iget-object v6, p0, Lad/i;->d:Ljava/lang/Object;

    .line 124
    .line 125
    if-eqz v6, :cond_4

    .line 126
    .line 127
    invoke-interface {v6}, Lad/e;->getRoot()Lad/e;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-interface {v6}, Lad/e;->b()Z

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    :cond_4
    invoke-virtual {v3, p1, v4, v5}, Lad/f;->j(LKc/q;Ljava/lang/Object;Lbd/i;)V

    .line 136
    .line 137
    .line 138
    :cond_5
    iget-object p1, p0, Lad/i;->d:Ljava/lang/Object;

    .line 139
    .line 140
    if-eqz p1, :cond_7

    .line 141
    .line 142
    invoke-interface {p1, p0}, Lad/e;->i(Lad/d;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_6

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_6
    move v1, v2

    .line 150
    :cond_7
    :goto_2
    if-nez v1, :cond_8

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_8
    iget-object p1, p0, Lad/i;->g:Ljava/lang/Object;

    .line 154
    .line 155
    if-nez p1, :cond_a

    .line 156
    .line 157
    iget-object p1, p0, Lad/i;->w:Landroid/graphics/drawable/Drawable;

    .line 158
    .line 159
    if-nez p1, :cond_9

    .line 160
    .line 161
    iget-object p1, p0, Lad/i;->i:Lad/a;

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    iput-object p2, p0, Lad/i;->w:Landroid/graphics/drawable/Drawable;

    .line 167
    .line 168
    :cond_9
    iget-object p2, p0, Lad/i;->w:Landroid/graphics/drawable/Drawable;

    .line 169
    .line 170
    :cond_a
    if-nez p2, :cond_d

    .line 171
    .line 172
    iget-object p1, p0, Lad/i;->u:Landroid/graphics/drawable/Drawable;

    .line 173
    .line 174
    if-nez p1, :cond_c

    .line 175
    .line 176
    iget-object p1, p0, Lad/i;->i:Lad/a;

    .line 177
    .line 178
    iget-object p2, p1, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 179
    .line 180
    iput-object p2, p0, Lad/i;->u:Landroid/graphics/drawable/Drawable;

    .line 181
    .line 182
    if-nez p2, :cond_c

    .line 183
    .line 184
    iget p2, p1, Lad/a;->e:I

    .line 185
    .line 186
    if-lez p2, :cond_c

    .line 187
    .line 188
    iget-object p1, p1, Lad/a;->M:Landroid/content/res/Resources$Theme;

    .line 189
    .line 190
    iget-object v1, p0, Lad/i;->e:Landroid/content/Context;

    .line 191
    .line 192
    if-eqz p1, :cond_b

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_b
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    :goto_3
    invoke-static {v1, v1, p2, p1}, LTc/b;->a(Landroid/content/Context;Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    iput-object p1, p0, Lad/i;->u:Landroid/graphics/drawable/Drawable;

    .line 204
    .line 205
    :cond_c
    iget-object p2, p0, Lad/i;->u:Landroid/graphics/drawable/Drawable;

    .line 206
    .line 207
    :cond_d
    if-nez p2, :cond_e

    .line 208
    .line 209
    invoke-virtual {p0}, Lad/i;->e()Landroid/graphics/drawable/Drawable;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    :cond_e
    iget-object p1, p0, Lad/i;->m:Lbd/i;

    .line 214
    .line 215
    invoke-interface {p1, p2}, Lbd/i;->i(Landroid/graphics/drawable/Drawable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 216
    .line 217
    .line 218
    :goto_4
    :try_start_2
    iput-boolean v2, p0, Lad/i;->z:Z

    .line 219
    .line 220
    monitor-exit v0

    .line 221
    return-void

    .line 222
    :goto_5
    iput-boolean v2, p0, Lad/i;->z:Z

    .line 223
    .line 224
    throw p1

    .line 225
    :goto_6
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 226
    throw p0
.end method

.method public final i(LKc/v;LIc/a;Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/v<",
            "*>;",
            "LIc/a;",
            "Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "Expected to receive an object of "

    .line 2
    .line 3
    const-string v1, "Expected to receive a Resource<R> with an object of "

    .line 4
    .line 5
    iget-object v2, p0, Lad/i;->a:Lfd/d$a;

    .line 6
    .line 7
    invoke-virtual {v2}, Lfd/d$a;->a()V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    :try_start_0
    iget-object v3, p0, Lad/i;->b:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 14
    :try_start_1
    iput-object v2, p0, Lad/i;->r:LKc/m$d;

    .line 15
    .line 16
    const/4 v4, 0x5

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    new-instance p1, LKc/q;

    .line 20
    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p3, p0, Lad/i;->h:Ljava/lang/Class;

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p3, " inside, but instead got null."

    .line 32
    .line 33
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, LKc/q;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1, v4}, Lad/i;->h(LKc/q;I)V

    .line 44
    .line 45
    .line 46
    monitor-exit v3

    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :cond_0
    invoke-interface {p1}, LKc/v;->get()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    iget-object v5, p0, Lad/i;->h:Ljava/lang/Class;

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v5, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_1
    iget-object v0, p0, Lad/i;->d:Ljava/lang/Object;

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-interface {v0, p0}, Lad/e;->d(Lad/d;)Z

    .line 75
    .line 76
    .line 77
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    if-eqz v0, :cond_2

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    :try_start_2
    iput-object v2, p0, Lad/i;->q:LKc/v;

    .line 82
    .line 83
    sget-object p2, Lad/i$a;->COMPLETE:Lad/i$a;

    .line 84
    .line 85
    iput-object p2, p0, Lad/i;->t:Lad/i$a;

    .line 86
    .line 87
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 88
    :goto_0
    iget-object p0, p0, Lad/i;->s:LKc/m;

    .line 89
    .line 90
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    invoke-static {p1}, LKc/m;->e(LKc/v;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :catchall_1
    move-exception p2

    .line 98
    move-object v2, p1

    .line 99
    move-object p1, p2

    .line 100
    goto :goto_5

    .line 101
    :cond_3
    :goto_1
    :try_start_3
    invoke-virtual {p0, p1, v1, p2, p3}, Lad/i;->k(LKc/v;Ljava/lang/Object;LIc/a;Z)V

    .line 102
    .line 103
    .line 104
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 105
    return-void

    .line 106
    :cond_4
    :goto_2
    :try_start_4
    iput-object v2, p0, Lad/i;->q:LKc/v;

    .line 107
    .line 108
    new-instance p2, LKc/q;

    .line 109
    .line 110
    new-instance p3, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lad/i;->h:Ljava/lang/Class;

    .line 116
    .line 117
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v0, " but instead got "

    .line 121
    .line 122
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    if-eqz v1, :cond_5

    .line 126
    .line 127
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    goto :goto_3

    .line 132
    :cond_5
    const-string v0, ""

    .line 133
    .line 134
    :goto_3
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v0, "{"

    .line 138
    .line 139
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v0, "} inside Resource{"

    .line 146
    .line 147
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v0, "}."

    .line 154
    .line 155
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    if-eqz v1, :cond_6

    .line 159
    .line 160
    const-string v0, ""

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_6
    const-string v0, " To indicate failure return a null Resource object, rather than a Resource object containing null data."

    .line 164
    .line 165
    :goto_4
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p3

    .line 172
    invoke-direct {p2, p3}, LKc/q;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, p2, v4}, Lad/i;->h(LKc/q;I)V

    .line 176
    .line 177
    .line 178
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 179
    goto :goto_0

    .line 180
    :goto_5
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 181
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 182
    :catchall_2
    move-exception p1

    .line 183
    if-eqz v2, :cond_7

    .line 184
    .line 185
    iget-object p0, p0, Lad/i;->s:LKc/m;

    .line 186
    .line 187
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    invoke-static {v2}, LKc/m;->e(LKc/v;)V

    .line 191
    .line 192
    .line 193
    :cond_7
    throw p1
.end method

.method public final isRunning()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lad/i;->t:Lad/i$a;

    .line 5
    .line 6
    sget-object v1, Lad/i$a;->RUNNING:Lad/i$a;

    .line 7
    .line 8
    if-eq p0, v1, :cond_1

    .line 9
    .line 10
    sget-object v1, Lad/i$a;->WAITING_FOR_SIZE:Lad/i$a;

    .line 11
    .line 12
    if-ne p0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    goto :goto_1

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 20
    :goto_1
    monitor-exit v0

    .line 21
    return p0

    .line 22
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
.end method

.method public final j()V
    .locals 5

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lad/i;->z:Z

    .line 5
    .line 6
    if-nez v1, :cond_f

    .line 7
    .line 8
    iget-object v1, p0, Lad/i;->a:Lfd/d$a;

    .line 9
    .line 10
    invoke-virtual {v1}, Lfd/d$a;->a()V

    .line 11
    .line 12
    .line 13
    sget v1, Led/h;->a:I

    .line 14
    .line 15
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lad/i;->g:Ljava/lang/Object;

    .line 19
    .line 20
    if-nez v1, :cond_3

    .line 21
    .line 22
    iget v1, p0, Lad/i;->j:I

    .line 23
    .line 24
    iget v2, p0, Lad/i;->k:I

    .line 25
    .line 26
    invoke-static {v1, v2}, Led/l;->i(II)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    iget v1, p0, Lad/i;->j:I

    .line 33
    .line 34
    iput v1, p0, Lad/i;->x:I

    .line 35
    .line 36
    iget v1, p0, Lad/i;->k:I

    .line 37
    .line 38
    iput v1, p0, Lad/i;->y:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    goto/16 :goto_5

    .line 43
    .line 44
    :cond_0
    :goto_0
    iget-object v1, p0, Lad/i;->w:Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    if-nez v1, :cond_1

    .line 47
    .line 48
    iget-object v1, p0, Lad/i;->i:Lad/a;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    iput-object v1, p0, Lad/i;->w:Landroid/graphics/drawable/Drawable;

    .line 55
    .line 56
    :cond_1
    iget-object v1, p0, Lad/i;->w:Landroid/graphics/drawable/Drawable;

    .line 57
    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    const/4 v1, 0x5

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const/4 v1, 0x3

    .line 63
    :goto_1
    new-instance v2, LKc/q;

    .line 64
    .line 65
    const-string v3, "Received null model"

    .line 66
    .line 67
    invoke-direct {v2, v3}, LKc/q;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v2, v1}, Lad/i;->h(LKc/q;I)V

    .line 71
    .line 72
    .line 73
    monitor-exit v0

    .line 74
    return-void

    .line 75
    :cond_3
    iget-object v1, p0, Lad/i;->t:Lad/i$a;

    .line 76
    .line 77
    sget-object v2, Lad/i$a;->RUNNING:Lad/i$a;

    .line 78
    .line 79
    if-eq v1, v2, :cond_e

    .line 80
    .line 81
    sget-object v2, Lad/i$a;->COMPLETE:Lad/i$a;

    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    if-ne v1, v2, :cond_4

    .line 85
    .line 86
    iget-object v1, p0, Lad/i;->q:LKc/v;

    .line 87
    .line 88
    sget-object v2, LIc/a;->MEMORY_CACHE:LIc/a;

    .line 89
    .line 90
    invoke-virtual {p0, v1, v2, v3}, Lad/i;->i(LKc/v;LIc/a;Z)V

    .line 91
    .line 92
    .line 93
    monitor-exit v0

    .line 94
    return-void

    .line 95
    :cond_4
    iget-object v1, p0, Lad/i;->n:Ljava/util/ArrayList;

    .line 96
    .line 97
    if-nez v1, :cond_5

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    :cond_6
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_7

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    check-cast v2, Lad/g;

    .line 115
    .line 116
    instance-of v4, v2, Lad/c;

    .line 117
    .line 118
    if-eqz v4, :cond_6

    .line 119
    .line 120
    check-cast v2, Lad/c;

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_7
    :goto_3
    sget-object v1, Lad/i$a;->WAITING_FOR_SIZE:Lad/i$a;

    .line 127
    .line 128
    iput-object v1, p0, Lad/i;->t:Lad/i$a;

    .line 129
    .line 130
    iget v2, p0, Lad/i;->j:I

    .line 131
    .line 132
    iget v4, p0, Lad/i;->k:I

    .line 133
    .line 134
    invoke-static {v2, v4}, Led/l;->i(II)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-eqz v2, :cond_8

    .line 139
    .line 140
    iget v2, p0, Lad/i;->j:I

    .line 141
    .line 142
    iget v4, p0, Lad/i;->k:I

    .line 143
    .line 144
    invoke-virtual {p0, v2, v4}, Lad/i;->c(II)V

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_8
    iget-object v2, p0, Lad/i;->m:Lbd/i;

    .line 149
    .line 150
    invoke-interface {v2, p0}, Lbd/i;->h(Lad/i;)V

    .line 151
    .line 152
    .line 153
    :goto_4
    iget-object v2, p0, Lad/i;->t:Lad/i$a;

    .line 154
    .line 155
    sget-object v4, Lad/i$a;->RUNNING:Lad/i$a;

    .line 156
    .line 157
    if-eq v2, v4, :cond_9

    .line 158
    .line 159
    if-ne v2, v1, :cond_c

    .line 160
    .line 161
    :cond_9
    iget-object v1, p0, Lad/i;->d:Ljava/lang/Object;

    .line 162
    .line 163
    if-eqz v1, :cond_a

    .line 164
    .line 165
    invoke-interface {v1, p0}, Lad/e;->i(Lad/d;)Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-eqz v1, :cond_b

    .line 170
    .line 171
    :cond_a
    const/4 v3, 0x1

    .line 172
    :cond_b
    if-eqz v3, :cond_c

    .line 173
    .line 174
    iget-object v1, p0, Lad/i;->m:Lbd/i;

    .line 175
    .line 176
    invoke-virtual {p0}, Lad/i;->e()Landroid/graphics/drawable/Drawable;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-interface {v1, p0}, Lbd/i;->f(Landroid/graphics/drawable/Drawable;)V

    .line 181
    .line 182
    .line 183
    :cond_c
    sget-boolean p0, Lad/i;->B:Z

    .line 184
    .line 185
    if-eqz p0, :cond_d

    .line 186
    .line 187
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 188
    .line 189
    .line 190
    :cond_d
    monitor-exit v0

    .line 191
    return-void

    .line 192
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 193
    .line 194
    const-string v1, "Cannot restart a running request"

    .line 195
    .line 196
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw p0

    .line 200
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 201
    .line 202
    const-string v1, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    .line 203
    .line 204
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p0

    .line 208
    :goto_5
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 209
    throw p0
.end method

.method public final k(LKc/v;Ljava/lang/Object;LIc/a;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/v<",
            "TR;>;TR;",
            "LIc/a;",
            "Z)V"
        }
    .end annotation

    .line 1
    iget-object p4, p0, Lad/i;->d:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p4, :cond_1

    .line 6
    .line 7
    invoke-interface {p4}, Lad/e;->getRoot()Lad/e;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, Lad/e;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v2, v0

    .line 21
    :goto_1
    sget-object v3, Lad/i$a;->COMPLETE:Lad/i$a;

    .line 22
    .line 23
    iput-object v3, p0, Lad/i;->t:Lad/i$a;

    .line 24
    .line 25
    iput-object p1, p0, Lad/i;->q:LKc/v;

    .line 26
    .line 27
    iget-object p1, p0, Lad/i;->f:Lcom/bumptech/glide/e;

    .line 28
    .line 29
    iget p1, p1, Lcom/bumptech/glide/e;->i:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    iget-object v4, p0, Lad/i;->g:Ljava/lang/Object;

    .line 33
    .line 34
    if-gt p1, v3, :cond_2

    .line 35
    .line 36
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    sget p1, Led/h;->a:I

    .line 43
    .line 44
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 45
    .line 46
    .line 47
    :cond_2
    if-eqz p4, :cond_3

    .line 48
    .line 49
    invoke-interface {p4, p0}, Lad/e;->h(Lad/d;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    iput-boolean v0, p0, Lad/i;->z:Z

    .line 53
    .line 54
    :try_start_0
    iget-object p1, p0, Lad/i;->n:Ljava/util/ArrayList;

    .line 55
    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    move p4, v1

    .line 63
    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lad/g;

    .line 74
    .line 75
    invoke-interface {v0, p2, v4, p3, v2}, Lad/g;->c(Ljava/lang/Object;Ljava/lang/Object;LIc/a;Z)V

    .line 76
    .line 77
    .line 78
    instance-of v3, v0, Lad/c;

    .line 79
    .line 80
    if-eqz v3, :cond_4

    .line 81
    .line 82
    check-cast v0, Lad/c;

    .line 83
    .line 84
    invoke-virtual {v0}, Lad/c;->a()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    or-int/2addr p4, v0

    .line 89
    goto :goto_2

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    move p4, v1

    .line 93
    :cond_6
    iget-object p1, p0, Lad/i;->c:Lad/f;

    .line 94
    .line 95
    if-eqz p1, :cond_7

    .line 96
    .line 97
    invoke-virtual {p1, p2, v4, p3, v2}, Lad/f;->c(Ljava/lang/Object;Ljava/lang/Object;LIc/a;Z)V

    .line 98
    .line 99
    .line 100
    :cond_7
    if-nez p4, :cond_8

    .line 101
    .line 102
    iget-object p1, p0, Lad/i;->o:Lcd/a$a;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lad/i;->m:Lbd/i;

    .line 108
    .line 109
    invoke-interface {p1, p2}, Lbd/i;->d(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    .line 111
    .line 112
    :cond_8
    iput-boolean v1, p0, Lad/i;->z:Z

    .line 113
    .line 114
    return-void

    .line 115
    :goto_3
    iput-boolean v1, p0, Lad/i;->z:Z

    .line 116
    .line 117
    throw p1
.end method

.method public final pause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lad/i;->isRunning()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lad/i;->clear()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lad/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lad/i;->g:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v2, p0, Lad/i;->h:Ljava/lang/Class;

    .line 7
    .line 8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, "[model="

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p0, ", transcodeClass="

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p0, "]"

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p0
.end method
