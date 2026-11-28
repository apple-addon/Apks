.class public final Lcom/apple/android/music/common/views/c0;
.super Lcom/apple/android/music/common/views/H;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/c0$a;
    }
.end annotation


# instance fields
.field public final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lbd/g<",
            "Landroid/graphics/Bitmap;",
            ">;>;"
        }
    .end annotation
.end field

.field public c:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/CustomImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/views/H;-><init>(Lcom/apple/android/music/common/views/f0$a;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final varargs b(Landroid/widget/ImageView;II[Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/c0;->e()V

    .line 2
    .line 3
    .line 4
    if-lez p2, :cond_0

    .line 5
    .line 6
    if-lez p3, :cond_0

    .line 7
    .line 8
    if-nez p4, :cond_1

    .line 9
    .line 10
    :cond_0
    move-object v1, p0

    .line 11
    goto :goto_3

    .line 12
    :cond_1
    array-length v0, p4

    .line 13
    const/4 v1, 0x4

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    new-array v5, v0, [Ljava/lang/String;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    move v2, v1

    .line 22
    move v6, v2

    .line 23
    :goto_0
    if-ge v2, v0, :cond_5

    .line 24
    .line 25
    aget-object v3, p4, v2

    .line 26
    .line 27
    if-eqz v3, :cond_4

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_4

    .line 34
    .line 35
    move v4, v1

    .line 36
    :goto_1
    if-ge v4, v6, :cond_3

    .line 37
    .line 38
    aget-object v7, v5, v4

    .line 39
    .line 40
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    aput-object v3, v5, v6

    .line 51
    .line 52
    add-int/lit8 v6, v6, 0x1

    .line 53
    .line 54
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_5
    iget-object p4, p0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 58
    .line 59
    monitor-enter p4

    .line 60
    move-object v1, p0

    .line 61
    move-object v2, p1

    .line 62
    move v3, p2

    .line 63
    move v4, p3

    .line 64
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/common/views/c0;->f(Landroid/widget/ImageView;II[Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    monitor-exit p4

    .line 68
    return-void

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    move-object p0, v0

    .line 71
    monitor-exit p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    throw p0

    .line 73
    :goto_3
    iget-object p0, v1, Lcom/apple/android/music/common/views/H;->a:Landroid/view/View;

    .line 74
    .line 75
    invoke-interface {p0}, Lcom/apple/android/music/common/views/f0$a;->c()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final e()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lbd/g;

    .line 21
    .line 22
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {v3}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)LXc/i;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v4, v3}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3, v2}, Lcom/bumptech/glide/l;->n(Lbd/i;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 45
    .line 46
    .line 47
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0;->c:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    iput-object v0, p0, Lcom/apple/android/music/common/views/c0;->c:Landroid/graphics/Bitmap;

    .line 54
    .line 55
    :cond_1
    return-void

    .line 56
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw p0
.end method

.method public final f(Landroid/widget/ImageView;II[Ljava/lang/String;I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0;->c:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-lez p2, :cond_0

    .line 6
    .line 7
    if-lez p3, :cond_0

    .line 8
    .line 9
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    invoke-static {p2, p3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    iput-object p3, p0, Lcom/apple/android/music/common/views/c0;->c:Landroid/graphics/Bitmap;

    .line 16
    .line 17
    :cond_0
    div-int/lit8 p2, p2, 0x2

    .line 18
    .line 19
    new-instance p3, Landroid/graphics/Canvas;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0;->c:Landroid/graphics/Bitmap;

    .line 22
    .line 23
    invoke-direct {p3, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lad/h;

    .line 27
    .line 28
    invoke-direct {v0}, Lad/h;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p2, p2}, Lad/a;->t(II)Lad/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lad/h;

    .line 36
    .line 37
    invoke-virtual {v0}, Lad/a;->c()Lad/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lad/h;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    const/4 v2, 0x4

    .line 45
    move v3, v1

    .line 46
    move v4, v2

    .line 47
    :goto_0
    iget-object v5, p0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 48
    .line 49
    if-ge v3, p5, :cond_2

    .line 50
    .line 51
    aget-object v6, p4, v3

    .line 52
    .line 53
    if-eqz v6, :cond_1

    .line 54
    .line 55
    new-instance v6, Lcom/apple/android/music/common/views/c0$a;

    .line 56
    .line 57
    invoke-direct {v6, p0, p3, v3, p2}, Lcom/apple/android/music/common/views/c0$a;-><init>(Lcom/apple/android/music/common/views/c0;Landroid/graphics/Canvas;II)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    new-instance v5, Li7/e$c;

    .line 64
    .line 65
    aget-object v7, p4, v3

    .line 66
    .line 67
    invoke-direct {v5, v7, p2, p2, v6}, Li7/e$c;-><init>(Ljava/lang/String;IILbd/g;)V

    .line 68
    .line 69
    .line 70
    iput-object p1, v5, Li7/e$c;->g:Landroid/view/View;

    .line 71
    .line 72
    iput-object v0, v5, Li7/e$c;->d:Lad/h;

    .line 73
    .line 74
    invoke-static {v5}, Li7/e;->f(Li7/e$c;)V

    .line 75
    .line 76
    .line 77
    add-int/lit8 v4, v4, -0x1

    .line 78
    .line 79
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const/4 v3, 0x3

    .line 83
    :goto_1
    rsub-int/lit8 v6, v4, 0x4

    .line 84
    .line 85
    if-lt v3, v6, :cond_4

    .line 86
    .line 87
    aget-object v6, p4, v1

    .line 88
    .line 89
    if-eqz v6, :cond_3

    .line 90
    .line 91
    new-instance v6, Lcom/apple/android/music/common/views/c0$a;

    .line 92
    .line 93
    invoke-direct {v6, p0, p3, v3, p2}, Lcom/apple/android/music/common/views/c0$a;-><init>(Lcom/apple/android/music/common/views/c0;Landroid/graphics/Canvas;II)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    new-instance v7, Li7/e$c;

    .line 100
    .line 101
    aget-object v8, p4, v3

    .line 102
    .line 103
    invoke-direct {v7, v8, p2, p2, v6}, Li7/e$c;-><init>(Ljava/lang/String;IILbd/g;)V

    .line 104
    .line 105
    .line 106
    iput-object p1, v7, Li7/e$c;->g:Landroid/view/View;

    .line 107
    .line 108
    iput-object v0, v7, Li7/e$c;->d:Lad/h;

    .line 109
    .line 110
    invoke-static {v7}, Li7/e;->f(Li7/e$c;)V

    .line 111
    .line 112
    .line 113
    add-int/lit8 v6, p5, -0x1

    .line 114
    .line 115
    if-ge v1, v6, :cond_3

    .line 116
    .line 117
    add-int/lit8 v1, v1, 0x1

    .line 118
    .line 119
    :cond_3
    add-int/lit8 v3, v3, -0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    return-void
.end method
