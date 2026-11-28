.class public final Li6/n;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LX5/n;

.field public final b:Ln6/l;


# direct methods
.method public constructor <init>(LX5/n;Ln6/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li6/n;->a:LX5/n;

    .line 5
    .line 6
    iput-object p2, p0, Li6/n;->b:Ln6/l;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Li6/g;Ljava/lang/Throwable;)Li6/e;
    .locals 3

    .line 1
    new-instance v0, Li6/e;

    .line 2
    .line 3
    instance-of v1, p1, Li6/j;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Li6/g;->E:Li6/c;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Ln6/f;->a:Li6/c;

    .line 13
    .line 14
    iget-object v1, p0, Li6/g;->E:Li6/c;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Li6/g;->C:Landroid/graphics/drawable/ColorDrawable;

    .line 20
    .line 21
    iget-object v2, p0, Li6/g;->B:Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-static {p0, v1, v2}, Ln6/f;->b(Li6/g;Landroid/graphics/drawable/ColorDrawable;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v1, p0, Li6/g;->E:Li6/c;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Li6/g;->C:Landroid/graphics/drawable/ColorDrawable;

    .line 34
    .line 35
    iget-object v2, p0, Li6/g;->B:Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-static {p0, v1, v2}, Ln6/f;->b(Li6/g;Landroid/graphics/drawable/ColorDrawable;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :goto_0
    invoke-direct {v0, v1, p0, p1}, Li6/e;-><init>(Landroid/graphics/drawable/Drawable;Li6/g;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public static b(Li6/g;Landroid/graphics/Bitmap$Config;)Z
    .locals 3

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    move p1, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move p1, v1

    .line 10
    :goto_0
    if-nez p1, :cond_1

    .line 11
    .line 12
    goto :goto_2

    .line 13
    :cond_1
    iget-boolean p1, p0, Li6/g;->l:Z

    .line 14
    .line 15
    if-nez p1, :cond_2

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_2
    iget-object p0, p0, Li6/g;->c:Lk6/a;

    .line 19
    .line 20
    instance-of p1, p0, Lk6/b;

    .line 21
    .line 22
    if-eqz p1, :cond_3

    .line 23
    .line 24
    check-cast p0, Lk6/b;

    .line 25
    .line 26
    invoke-interface {p0}, Lk6/b;->getView()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_3

    .line 41
    .line 42
    :goto_1
    return v1

    .line 43
    :cond_3
    :goto_2
    return v2
.end method


# virtual methods
.method public final c(Li6/g;Lj6/g;)Li6/k;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v4, p2

    .line 4
    .line 5
    iget-object v1, v0, Li6/g;->g:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v3, v0, Li6/g;->e:Landroid/graphics/Bitmap$Config;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    sget-object v2, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 16
    .line 17
    invoke-static {v2, v3}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    :cond_0
    sget-object v2, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 24
    .line 25
    if-ne v3, v2, :cond_2

    .line 26
    .line 27
    invoke-static {v0, v3}, Li6/n;->b(Li6/g;Landroid/graphics/Bitmap$Config;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 35
    .line 36
    :cond_2
    :goto_0
    move-object v2, v3

    .line 37
    iget-object v3, v4, Lj6/g;->a:Lj6/a;

    .line 38
    .line 39
    sget-object v5, Lj6/a$b;->a:Lj6/a$b;

    .line 40
    .line 41
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_4

    .line 46
    .line 47
    iget-object v3, v4, Lj6/g;->b:Lj6/a;

    .line 48
    .line 49
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    iget-object v3, v0, Li6/g;->x:Lj6/f;

    .line 57
    .line 58
    :goto_1
    move-object v5, v3

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    :goto_2
    sget-object v3, Lj6/f;->FIT:Lj6/f;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :goto_3
    iget-boolean v3, v0, Li6/g;->m:Z

    .line 64
    .line 65
    if-eqz v3, :cond_5

    .line 66
    .line 67
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    sget-object v1, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    .line 74
    .line 75
    if-eq v2, v1, :cond_5

    .line 76
    .line 77
    const/4 v1, 0x1

    .line 78
    :goto_4
    move v7, v1

    .line 79
    goto :goto_5

    .line 80
    :cond_5
    const/4 v1, 0x0

    .line 81
    goto :goto_4

    .line 82
    :goto_5
    new-instance v1, Li6/k;

    .line 83
    .line 84
    invoke-static {v0}, Ln6/f;->a(Li6/g;)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    iget-object v14, v0, Li6/g;->p:Li6/b;

    .line 89
    .line 90
    iget-object v15, v0, Li6/g;->q:Li6/b;

    .line 91
    .line 92
    move-object v3, v1

    .line 93
    iget-object v1, v0, Li6/g;->a:Landroid/content/Context;

    .line 94
    .line 95
    move-object v8, v3

    .line 96
    const/4 v3, 0x0

    .line 97
    move-object v9, v8

    .line 98
    iget-boolean v8, v0, Li6/g;->n:Z

    .line 99
    .line 100
    move-object v10, v9

    .line 101
    iget-object v9, v0, Li6/g;->d:Ljava/lang/String;

    .line 102
    .line 103
    move-object v11, v10

    .line 104
    iget-object v10, v0, Li6/g;->i:Ljk/t;

    .line 105
    .line 106
    move-object v12, v11

    .line 107
    iget-object v11, v0, Li6/g;->j:Li6/p;

    .line 108
    .line 109
    move-object v13, v12

    .line 110
    iget-object v12, v0, Li6/g;->y:Li6/l;

    .line 111
    .line 112
    iget-object v0, v0, Li6/g;->o:Li6/b;

    .line 113
    .line 114
    move-object/from16 v16, v13

    .line 115
    .line 116
    move-object v13, v0

    .line 117
    move-object/from16 v0, v16

    .line 118
    .line 119
    invoke-direct/range {v0 .. v15}, Li6/k;-><init>(Landroid/content/Context;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;Lj6/g;Lj6/f;ZZZLjava/lang/String;Ljk/t;Li6/p;Li6/l;Li6/b;Li6/b;Li6/b;)V

    .line 120
    .line 121
    .line 122
    move-object v13, v0

    .line 123
    return-object v13
.end method

.method public final d(Li6/k;)Li6/k;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    iget-object v2, v0, Li6/k;->b:Landroid/graphics/Bitmap$Config;

    .line 4
    .line 5
    iget-object v1, v0, Li6/k;->o:Li6/b;

    .line 6
    .line 7
    sget-object v3, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 8
    .line 9
    invoke-virtual {v1}, Li6/b;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    move-object/from16 v3, p0

    .line 16
    .line 17
    iget-object v3, v3, Li6/n;->b:Ln6/l;

    .line 18
    .line 19
    monitor-enter v3

    .line 20
    :try_start_0
    invoke-virtual {v3}, Ln6/l;->a()V

    .line 21
    .line 22
    .line 23
    iget-boolean v4, v3, Ln6/l;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    monitor-exit v3

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    sget-object v1, Li6/b;->DISABLED:Li6/b;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    :goto_0
    move-object v15, v1

    .line 32
    goto :goto_1

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw v0

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    if-eqz v3, :cond_1

    .line 39
    .line 40
    iget-object v1, v0, Li6/k;->a:Landroid/content/Context;

    .line 41
    .line 42
    iget-object v3, v0, Li6/k;->c:Landroid/graphics/ColorSpace;

    .line 43
    .line 44
    iget-object v4, v0, Li6/k;->d:Lj6/g;

    .line 45
    .line 46
    iget-object v5, v0, Li6/k;->e:Lj6/f;

    .line 47
    .line 48
    iget-boolean v6, v0, Li6/k;->f:Z

    .line 49
    .line 50
    iget-boolean v7, v0, Li6/k;->g:Z

    .line 51
    .line 52
    iget-boolean v8, v0, Li6/k;->h:Z

    .line 53
    .line 54
    iget-object v9, v0, Li6/k;->i:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v10, v0, Li6/k;->j:Ljk/t;

    .line 57
    .line 58
    iget-object v11, v0, Li6/k;->k:Li6/p;

    .line 59
    .line 60
    iget-object v12, v0, Li6/k;->l:Li6/l;

    .line 61
    .line 62
    iget-object v13, v0, Li6/k;->m:Li6/b;

    .line 63
    .line 64
    iget-object v14, v0, Li6/k;->n:Li6/b;

    .line 65
    .line 66
    new-instance v0, Li6/k;

    .line 67
    .line 68
    invoke-direct/range {v0 .. v15}, Li6/k;-><init>(Landroid/content/Context;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;Lj6/g;Lj6/f;ZZZLjava/lang/String;Ljk/t;Li6/p;Li6/l;Li6/b;Li6/b;Li6/b;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-object v0
.end method
