.class public final Lcom/apple/android/music/player/f1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lcom/apple/android/music/common/activity/PlayerActivity;)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getFitsSystemWindows()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    xor-int/2addr v0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v2

    .line 20
    :goto_0
    new-instance v3, Landroid/util/TypedValue;

    .line 21
    .line 22
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const v5, 0x1010450

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4, v5, v3, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3}, Landroid/util/TypedValue;->coerceToString()Ljava/lang/CharSequence;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {v4}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v4, v1

    .line 52
    :goto_1
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    const v6, 0x10103ef

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5, v6, v3, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_2

    .line 64
    .line 65
    invoke-virtual {v3}, Landroid/util/TypedValue;->coerceToString()Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-static {v3}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    move v3, v2

    .line 79
    :goto_2
    if-nez v3, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    const/16 v3, 0x400

    .line 94
    .line 95
    and-int/2addr p0, v3

    .line 96
    if-ne p0, v3, :cond_3

    .line 97
    .line 98
    move v3, v1

    .line 99
    goto :goto_3

    .line 100
    :cond_3
    move v3, v2

    .line 101
    :cond_4
    :goto_3
    if-eqz v0, :cond_5

    .line 102
    .line 103
    if-eqz v3, :cond_5

    .line 104
    .line 105
    if-eqz v4, :cond_5

    .line 106
    .line 107
    return v1

    .line 108
    :cond_5
    return v2
.end method

.method public static b(IZ)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x2

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p1, 0x3

    .line 6
    if-ne p0, p1, :cond_1

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_1
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public static varargs c([I)Lz3/F$b;
    .locals 7

    .line 1
    new-instance v0, Landroid/util/SparseBooleanArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    const/4 v4, 0x1

    .line 10
    if-ge v3, v1, :cond_0

    .line 11
    .line 12
    aget v5, p0, v3

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    xor-int/2addr v6, v4

    .line 16
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v5, v4}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p0, Lz3/F$b;

    .line 26
    .line 27
    xor-int/lit8 v1, v2, 0x1

    .line 28
    .line 29
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lz3/q;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, v1}, Lz3/F$b;-><init>(Lz3/q;)V

    .line 38
    .line 39
    .line 40
    return-object p0
.end method

.method public static d(Lz3/y;Lcom/apple/android/music/model/PlaybackItem;LDh/e;)Lcom/apple/android/music/model/PlaybackItem;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/y;",
            "Lcom/apple/android/music/model/PlaybackItem;",
            "LDh/e<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)",
            "Lcom/apple/android/music/model/PlaybackItem;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v3, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 8
    .line 9
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v3, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 14
    .line 15
    const-string v4, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 16
    .line 17
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-wide v3, v1

    .line 24
    :goto_0
    const/4 v5, 0x1

    .line 25
    const/4 v6, 0x0

    .line 26
    if-eqz p1, :cond_3

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    if-eqz v7, :cond_3

    .line 39
    .line 40
    :cond_1
    cmp-long v7, v3, v1

    .line 41
    .line 42
    if-eqz v7, :cond_2

    .line 43
    .line 44
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 45
    .line 46
    .line 47
    move-result-wide v7

    .line 48
    cmp-long p1, v3, v7

    .line 49
    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move p1, v6

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    move p1, v5

    .line 56
    :goto_2
    invoke-static {p0}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    move-object p1, p0

    .line 63
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 64
    .line 65
    if-nez v0, :cond_4

    .line 66
    .line 67
    cmp-long v0, v3, v1

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    move v5, v6

    .line 73
    :goto_3
    invoke-virtual {p1, v5}, Lcom/apple/android/music/model/BaseContentItem;->setStrictLibraryInstance(Z)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1}, LF9/o;->x(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Lcom/apple/android/music/player/f1$b;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 91
    .line 92
    .line 93
    new-instance v1, LJh/e;

    .line 94
    .line 95
    invoke-direct {v1, p1, v0}, LJh/e;-><init>(Lzh/m;LDh/h;)V

    .line 96
    .line 97
    .line 98
    new-instance p1, Lcom/apple/android/music/player/f1$a;

    .line 99
    .line 100
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 101
    .line 102
    .line 103
    new-instance v0, LJh/g;

    .line 104
    .line 105
    invoke-direct {v0, v1, p1}, LJh/g;-><init>(Lzh/g;LDh/g;)V

    .line 106
    .line 107
    .line 108
    new-instance p1, LH/a;

    .line 109
    .line 110
    const/16 v1, 0x8

    .line 111
    .line 112
    invoke-direct {p1, v1}, LH/a;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, p2, p1}, Lzh/g;->a(LDh/e;LDh/e;)LJh/b;

    .line 116
    .line 117
    .line 118
    :cond_5
    return-object p0
.end method

.method public static varargs e([Landroid/view/View;)V
    .locals 5

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    array-length v0, p0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_0

    .line 10
    .line 11
    aget-object v3, p0, v2

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-virtual {v3, v1, v4}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void
.end method

.method public static f(Landroid/view/View;)Landroid/os/Bundle;
    .locals 8

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/utils/G;->p:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 21
    .line 22
    invoke-static {v1, v3, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v3, Landroid/graphics/Canvas;

    .line 27
    .line 28
    invoke-direct {v3, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    invoke-virtual {p0, v4, v5, v6, v7}, Landroid/view/View;->layout(IIII)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v3}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 51
    .line 52
    .line 53
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    .line 54
    .line 55
    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 56
    .line 57
    .line 58
    sget-object v4, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 59
    .line 60
    const/16 v5, 0x64

    .line 61
    .line 62
    invoke-virtual {v1, v4, v5, v3}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 63
    .line 64
    .line 65
    sget-object v4, Lcom/apple/android/music/utils/G;->u:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 75
    .line 76
    .line 77
    const/4 v1, 0x2

    .line 78
    new-array v1, v1, [I

    .line 79
    .line 80
    invoke-virtual {p0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 81
    .line 82
    .line 83
    aget v2, v1, v2

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    aget v1, v1, v3

    .line 87
    .line 88
    sget-object v3, Lcom/apple/android/music/utils/G;->q:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 91
    .line 92
    .line 93
    sget-object v2, Lcom/apple/android/music/utils/G;->r:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 96
    .line 97
    .line 98
    sget-object v1, Lcom/apple/android/music/utils/G;->s:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    sget-object v1, Lcom/apple/android/music/utils/G;->t:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 114
    .line 115
    .line 116
    return-object v0
.end method

.method public static g(Landroidx/fragment/app/t;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 16
    .line 17
    if-ne p1, v1, :cond_0

    .line 18
    .line 19
    and-int/lit8 p1, v0, 0x2

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    or-int/lit16 p1, v0, 0x1002

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    and-int/lit8 p1, v0, 0x2

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    if-ne p1, v1, :cond_1

    .line 33
    .line 34
    and-int/lit16 p1, v0, -0x1003

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public static h(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/PlaybackItem;)Z
    .locals 4

    .line 1
    if-eqz p1, :cond_b

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ne v0, v1, :cond_b

    .line 12
    .line 13
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_b

    .line 32
    .line 33
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getQueueId()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getQueueId()J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    cmp-long v0, v0, v2

    .line 42
    .line 43
    if-nez v0, :cond_b

    .line 44
    .line 45
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    const-wide/16 v2, 0x0

    .line 50
    .line 51
    cmp-long v0, v0, v2

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 60
    .line 61
    .line 62
    move-result-wide v2

    .line 63
    cmp-long v0, v0, v2

    .line 64
    .line 65
    if-nez v0, :cond_b

    .line 66
    .line 67
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_b

    .line 86
    .line 87
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_b

    .line 106
    .line 107
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    if-eqz v0, :cond_4

    .line 112
    .line 113
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_b

    .line 126
    .line 127
    :cond_4
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_b

    .line 146
    .line 147
    :cond_5
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    if-eqz v0, :cond_6

    .line 152
    .line 153
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_b

    .line 166
    .line 167
    :cond_6
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    if-eqz v0, :cond_7

    .line 172
    .line 173
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_b

    .line 186
    .line 187
    :cond_7
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-ne v0, v1, :cond_b

    .line 196
    .line 197
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getRadioLikeState()I

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getRadioLikeState()I

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-ne v0, v1, :cond_b

    .line 206
    .line 207
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->isLiveRadio()Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->isLiveRadio()Z

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    if-ne v0, v1, :cond_b

    .line 216
    .line 217
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackDuration()J

    .line 218
    .line 219
    .line 220
    move-result-wide v0

    .line 221
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackDuration()J

    .line 222
    .line 223
    .line 224
    move-result-wide v2

    .line 225
    cmp-long v0, v0, v2

    .line 226
    .line 227
    if-nez v0, :cond_b

    .line 228
    .line 229
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    if-ne v0, v1, :cond_b

    .line 238
    .line 239
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-ne v0, v1, :cond_b

    .line 248
    .line 249
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->customLyrics()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    if-eqz v0, :cond_8

    .line 254
    .line 255
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->customLyrics()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->customLyrics()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-eqz v0, :cond_b

    .line 268
    .line 269
    :cond_8
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getStationProviderName()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    if-eqz v0, :cond_9

    .line 274
    .line 275
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getStationProviderName()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getStationProviderName()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_b

    .line 288
    .line 289
    :cond_9
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    if-ne v0, v1, :cond_b

    .line 298
    .line 299
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFromCollaborativeContainer()Z

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isFromCollaborativeContainer()Z

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    if-ne v0, v1, :cond_b

    .line 308
    .line 309
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->containerCollaboratorStatus()I

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->containerCollaboratorStatus()I

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-ne v0, v1, :cond_b

    .line 318
    .line 319
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->reactionCount()J

    .line 320
    .line 321
    .line 322
    move-result-wide v0

    .line 323
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->reactionCount()J

    .line 324
    .line 325
    .line 326
    move-result-wide p0

    .line 327
    cmp-long p0, v0, p0

    .line 328
    .line 329
    if-eqz p0, :cond_a

    .line 330
    .line 331
    goto :goto_0

    .line 332
    :cond_a
    const/4 p0, 0x0

    .line 333
    return p0

    .line 334
    :cond_b
    :goto_0
    const/4 p0, 0x1

    .line 335
    return p0
.end method

.method public static i(Lcom/apple/android/music/model/PlaybackItem;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    sget-object v0, LQb/a;->a:LQb/a;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, LQb/a;->h()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    :cond_0
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public static j(Lz3/F;Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-interface {p0, v0}, Lz3/F;->h(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x6

    .line 11
    invoke-interface {p0, v0}, Lz3/F;->h(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v0, v2

    .line 21
    :goto_1
    iput-boolean v0, p1, Lcom/apple/android/music/player/Y0;->e:Z

    .line 22
    .line 23
    const/16 v0, 0x9e

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p0}, Lz3/F;->Z()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    add-int/2addr v0, v2

    .line 33
    invoke-interface {p0}, Lz3/F;->getCurrentTimeline()Lz3/M;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Lz3/M;->o()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-lt v0, v3, :cond_3

    .line 42
    .line 43
    invoke-interface {p0}, Lz3/F;->getRepeatMode()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v0, v1

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    :goto_2
    move v0, v2

    .line 53
    :goto_3
    iput-boolean v0, p1, Lcom/apple/android/music/player/Y0;->f:Z

    .line 54
    .line 55
    const/16 v0, 0x9c

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 58
    .line 59
    .line 60
    const/16 v0, 0xb

    .line 61
    .line 62
    invoke-interface {p0, v0}, Lz3/F;->h(I)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    const/16 v0, 0xc

    .line 69
    .line 70
    invoke-interface {p0, v0}, Lz3/F;->h(I)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    move v1, v2

    .line 77
    :cond_4
    iput-boolean v1, p1, Lcom/apple/android/music/player/Y0;->h:Z

    .line 78
    .line 79
    const/16 v0, 0x177

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    const/16 v0, 0xe

    .line 85
    .line 86
    invoke-interface {p0, v0}, Lz3/F;->h(I)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iput-boolean v0, p1, Lcom/apple/android/music/player/Y0;->l:Z

    .line 91
    .line 92
    const/16 v0, 0x18e

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 95
    .line 96
    .line 97
    const/16 v0, 0xf

    .line 98
    .line 99
    invoke-interface {p0, v0}, Lz3/F;->h(I)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    iput-boolean p0, p1, Lcom/apple/android/music/player/Y0;->y:Z

    .line 104
    .line 105
    const/16 p0, 0x168

    .line 106
    .line 107
    invoke-virtual {p1, p0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Landroidx/databinding/a;->notifyChange()V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public static varargs k([Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    array-length v1, p0

    .line 6
    if-lez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Landroid/graphics/Paint;

    .line 9
    .line 10
    const/4 v2, 0x7

    .line 11
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Landroid/graphics/PorterDuffXfermode;

    .line 15
    .line 16
    invoke-direct {v2, v0}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 20
    .line 21
    .line 22
    array-length v0, p0

    .line 23
    const/4 v2, 0x0

    .line 24
    :goto_0
    if-ge v2, v0, :cond_0

    .line 25
    .line 26
    aget-object v3, p0, v2

    .line 27
    .line 28
    const/4 v4, 0x2

    .line 29
    invoke-virtual {v3, v4, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public static l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    move p0, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move p0, v0

    .line 12
    :goto_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v2, LDk/a;->None:LDk/a;

    .line 19
    .line 20
    if-ne p1, v2, :cond_1

    .line 21
    .line 22
    move p1, v1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move p1, v0

    .line 25
    :goto_1
    if-eqz p2, :cond_2

    .line 26
    .line 27
    instance-of v2, p2, Lcom/apple/android/music/model/RadioStation;

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    check-cast p2, Lcom/apple/android/music/model/RadioStation;

    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/apple/android/music/model/RadioStation;->getStreamType()Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    sget-object v2, Lcom/apple/android/music/model/RadioStation$StreamType;->HLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 38
    .line 39
    if-ne p2, v2, :cond_2

    .line 40
    .line 41
    move p2, v1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move p2, v0

    .line 44
    :goto_2
    if-nez p0, :cond_4

    .line 45
    .line 46
    if-nez p1, :cond_4

    .line 47
    .line 48
    if-eqz p2, :cond_3

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    return v0

    .line 52
    :cond_4
    :goto_3
    return v1
.end method
