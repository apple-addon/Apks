.class public final LJ4/t;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/t$a;
    }
.end annotation


# static fields
.field public static final a:LUf/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/L<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 34

    .line 1
    const-string v25, "android.media.metadata.DOWNLOAD_STATUS"

    .line 2
    .line 3
    const-string v26, "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"

    .line 4
    .line 5
    const-string v1, "android.media.metadata.COMPOSER"

    .line 6
    .line 7
    const-string v2, "android.media.metadata.COMPILATION"

    .line 8
    .line 9
    const-string v3, "android.media.metadata.DATE"

    .line 10
    .line 11
    const-string v4, "android.media.metadata.YEAR"

    .line 12
    .line 13
    const-string v5, "android.media.metadata.GENRE"

    .line 14
    .line 15
    const-string v6, "android.media.metadata.TRACK_NUMBER"

    .line 16
    .line 17
    const-string v7, "android.media.metadata.NUM_TRACKS"

    .line 18
    .line 19
    const-string v8, "android.media.metadata.DISC_NUMBER"

    .line 20
    .line 21
    const-string v9, "android.media.metadata.ALBUM_ARTIST"

    .line 22
    .line 23
    const-string v10, "android.media.metadata.ART"

    .line 24
    .line 25
    const-string v11, "android.media.metadata.ART_URI"

    .line 26
    .line 27
    const-string v12, "android.media.metadata.ALBUM_ART"

    .line 28
    .line 29
    const-string v13, "android.media.metadata.ALBUM_ART_URI"

    .line 30
    .line 31
    const-string v14, "android.media.metadata.USER_RATING"

    .line 32
    .line 33
    const-string v15, "android.media.metadata.RATING"

    .line 34
    .line 35
    const-string v16, "android.media.metadata.DISPLAY_TITLE"

    .line 36
    .line 37
    const-string v17, "android.media.metadata.DISPLAY_SUBTITLE"

    .line 38
    .line 39
    const-string v18, "android.media.metadata.DISPLAY_DESCRIPTION"

    .line 40
    .line 41
    const-string v19, "android.media.metadata.DISPLAY_ICON"

    .line 42
    .line 43
    const-string v20, "android.media.metadata.DISPLAY_ICON_URI"

    .line 44
    .line 45
    const-string v21, "android.media.metadata.MEDIA_ID"

    .line 46
    .line 47
    const-string v22, "android.media.metadata.MEDIA_URI"

    .line 48
    .line 49
    const-string v23, "android.media.metadata.BT_FOLDER_TYPE"

    .line 50
    .line 51
    const-string v24, "android.media.metadata.ADVERTISEMENT"

    .line 52
    .line 53
    filled-new-array/range {v1 .. v26}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v33

    .line 57
    const-string v27, "android.media.metadata.TITLE"

    .line 58
    .line 59
    const-string v28, "android.media.metadata.ARTIST"

    .line 60
    .line 61
    const-string v29, "android.media.metadata.DURATION"

    .line 62
    .line 63
    const-string v30, "android.media.metadata.ALBUM"

    .line 64
    .line 65
    const-string v31, "android.media.metadata.AUTHOR"

    .line 66
    .line 67
    const-string v32, "android.media.metadata.WRITER"

    .line 68
    .line 69
    invoke-static/range {v27 .. v33}, LUf/L;->B(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)LUf/L;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sput-object v0, LJ4/t;->a:LUf/L;

    .line 74
    .line 75
    return-void
.end method

.method public static a(Lz3/w;Landroid/graphics/Bitmap;)LK4/d$h;
    .locals 1

    .line 1
    invoke-static {p0, p1}, LJ4/t;->i(Lz3/w;Landroid/graphics/Bitmap;)LK4/y;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 6
    .line 7
    iget-object v0, p0, Lz3/y;->r:Ljava/lang/Boolean;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object p0, p0, Lz3/y;->s:Ljava/lang/Boolean;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    or-int/lit8 v0, v0, 0x2

    .line 31
    .line 32
    :cond_1
    new-instance p0, LK4/d$h;

    .line 33
    .line 34
    invoke-direct {p0, p1, v0}, LK4/d$h;-><init>(LK4/y;I)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public static b(LK4/C;LK4/z;J)J
    .locals 8

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    :goto_0
    move-wide v2, v0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-wide v0, p0, LK4/C;->c:J

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :goto_1
    invoke-static {p0, p1, p2, p3}, LJ4/t;->c(LK4/C;LK4/z;J)J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    invoke-static {p1}, LJ4/t;->d(LK4/z;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v6

    .line 18
    const-wide p0, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    cmp-long p0, v6, p0

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 28
    .line 29
    .line 30
    move-result-wide p0

    .line 31
    return-wide p0

    .line 32
    :cond_1
    invoke-static/range {v2 .. v7}, LC3/d0;->k(JJJ)J

    .line 33
    .line 34
    .line 35
    move-result-wide p0

    .line 36
    return-wide p0
.end method

.method public static c(LK4/C;LK4/z;J)J
    .locals 13

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-wide v0

    .line 6
    :cond_0
    const/4 v2, 0x3

    .line 7
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    iget-wide v5, p0, LK4/C;->b:J

    .line 13
    .line 14
    iget v7, p0, LK4/C;->a:I

    .line 15
    .line 16
    if-ne v7, v2, :cond_3

    .line 17
    .line 18
    cmp-long v2, p2, v3

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :goto_0
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v7

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 36
    .line 37
    .line 38
    move-result-wide v7

    .line 39
    iget-wide v9, p0, LK4/C;->h:J

    .line 40
    .line 41
    sub-long/2addr v7, v9

    .line 42
    :goto_1
    long-to-float v2, v7

    .line 43
    iget p0, p0, LK4/C;->d:F

    .line 44
    .line 45
    mul-float/2addr p0, v2

    .line 46
    float-to-long v7, p0

    .line 47
    add-long/2addr v5, v7

    .line 48
    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    :cond_3
    move-wide v7, v5

    .line 53
    invoke-static {p1}, LJ4/t;->d(LK4/z;)J

    .line 54
    .line 55
    .line 56
    move-result-wide v11

    .line 57
    cmp-long p0, v11, v3

    .line 58
    .line 59
    if-nez p0, :cond_4

    .line 60
    .line 61
    invoke-static {v0, v1, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 62
    .line 63
    .line 64
    move-result-wide p0

    .line 65
    return-wide p0

    .line 66
    :cond_4
    const-wide/16 v9, 0x0

    .line 67
    .line 68
    invoke-static/range {v7 .. v12}, LC3/d0;->k(JJJ)J

    .line 69
    .line 70
    .line 71
    move-result-wide p0

    .line 72
    return-wide p0
.end method

.method public static d(LK4/z;)J
    .locals 6

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_2

    .line 7
    .line 8
    iget-object v2, p0, LK4/z;->a:Landroid/os/Bundle;

    .line 9
    .line 10
    const-string v3, "android.media.metadata.DURATION"

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, v3}, LK4/z;->a(Ljava/lang/String;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    cmp-long p0, v2, v4

    .line 26
    .line 27
    if-gtz p0, :cond_1

    .line 28
    .line 29
    return-wide v0

    .line 30
    :cond_1
    return-wide v2

    .line 31
    :cond_2
    :goto_0
    return-wide v0
.end method

.method public static e(I)J
    .locals 2

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    const-string v1, "Unrecognized FolderType: "

    .line 7
    .line 8
    invoke-static {p0, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0

    .line 16
    :pswitch_0
    const-wide/16 v0, 0x6

    .line 17
    .line 18
    return-wide v0

    .line 19
    :pswitch_1
    const-wide/16 v0, 0x5

    .line 20
    .line 21
    return-wide v0

    .line 22
    :pswitch_2
    const-wide/16 v0, 0x4

    .line 23
    .line 24
    return-wide v0

    .line 25
    :pswitch_3
    const-wide/16 v0, 0x3

    .line 26
    .line 27
    return-wide v0

    .line 28
    :pswitch_4
    const-wide/16 v0, 0x2

    .line 29
    .line 30
    return-wide v0

    .line 31
    :pswitch_5
    const-wide/16 v0, 0x1

    .line 32
    .line 33
    return-wide v0

    .line 34
    :pswitch_6
    const-wide/16 v0, 0x0

    .line 35
    .line 36
    return-wide v0

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f(J)I
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p0, v0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const-wide/16 v2, 0x1

    .line 10
    .line 11
    cmp-long v0, p0, v2

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    cmp-long v0, p0, v2

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    const/4 p0, 0x2

    .line 24
    return p0

    .line 25
    :cond_2
    const-wide/16 v2, 0x3

    .line 26
    .line 27
    cmp-long v0, p0, v2

    .line 28
    .line 29
    if-nez v0, :cond_3

    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    return p0

    .line 33
    :cond_3
    const-wide/16 v2, 0x4

    .line 34
    .line 35
    cmp-long v0, p0, v2

    .line 36
    .line 37
    if-nez v0, :cond_4

    .line 38
    .line 39
    const/4 p0, 0x4

    .line 40
    return p0

    .line 41
    :cond_4
    const-wide/16 v2, 0x5

    .line 42
    .line 43
    cmp-long v0, p0, v2

    .line 44
    .line 45
    if-nez v0, :cond_5

    .line 46
    .line 47
    const/4 p0, 0x5

    .line 48
    return p0

    .line 49
    :cond_5
    const-wide/16 v2, 0x6

    .line 50
    .line 51
    cmp-long p0, p0, v2

    .line 52
    .line 53
    if-nez p0, :cond_6

    .line 54
    .line 55
    const/4 p0, 0x6

    .line 56
    return p0

    .line 57
    :cond_6
    return v1
.end method

.method public static g(I)I
    .locals 2

    .line 1
    const/16 v0, -0x6e

    .line 2
    .line 3
    if-eq p0, v0, :cond_4

    .line 4
    .line 5
    const/16 v0, -0x6d

    .line 6
    .line 7
    if-eq p0, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, -0x6

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, -0x2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    if-eq p0, v1, :cond_0

    .line 17
    .line 18
    packed-switch p0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :pswitch_0
    const/4 p0, 0x3

    .line 24
    return p0

    .line 25
    :pswitch_1
    const/4 p0, 0x4

    .line 26
    return p0

    .line 27
    :pswitch_2
    const/4 p0, 0x5

    .line 28
    return p0

    .line 29
    :pswitch_3
    const/4 p0, 0x6

    .line 30
    return p0

    .line 31
    :pswitch_4
    const/4 p0, 0x7

    .line 32
    return p0

    .line 33
    :pswitch_5
    const/16 p0, 0x9

    .line 34
    .line 35
    return p0

    .line 36
    :cond_0
    const/16 p0, 0xa

    .line 37
    .line 38
    return p0

    .line 39
    :cond_1
    return v1

    .line 40
    :cond_2
    const/4 p0, 0x2

    .line 41
    return p0

    .line 42
    :cond_3
    const/16 p0, 0xb

    .line 43
    .line 44
    return p0

    .line 45
    :cond_4
    const/16 p0, 0x8

    .line 46
    .line 47
    return p0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch -0x6b
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static h(Landroid/content/Context;Landroid/os/Bundle;)LJ4/A1$a;
    .locals 4

    .line 1
    const-string v0, "androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, -0x1

    .line 16
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-ltz p0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY"

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    if-ne p0, v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v2, v1

    .line 32
    :goto_0
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 33
    .line 34
    .line 35
    :cond_2
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 36
    .line 37
    const-string p0, "android.service.media.extra.RECENT"

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    const-string v0, "android.service.media.extra.OFFLINE"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const-string v2, "android.service.media.extra.SUGGESTED"

    .line 50
    .line 51
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    new-instance v3, LJ4/A1$a;

    .line 56
    .line 57
    invoke-direct {v3, p1, p0, v0, v2}, LJ4/A1$a;-><init>(Landroid/os/Bundle;ZZZ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    return-object v3

    .line 61
    :catch_0
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 62
    .line 63
    new-instance p0, LJ4/A1$a;

    .line 64
    .line 65
    invoke-direct {p0, p1, v1, v1, v1}, LJ4/A1$a;-><init>(Landroid/os/Bundle;ZZZ)V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method

.method public static i(Lz3/w;Landroid/graphics/Bitmap;)LK4/y;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, -0x1

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    iget-object v6, v0, Lz3/w;->a:Ljava/lang/String;

    .line 8
    .line 9
    const-string v7, ""

    .line 10
    .line 11
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    const/4 v7, 0x0

    .line 16
    if-eqz v6, :cond_0

    .line 17
    .line 18
    move-object v9, v7

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v6, v0, Lz3/w;->a:Ljava/lang/String;

    .line 21
    .line 22
    move-object v9, v6

    .line 23
    :goto_0
    if-eqz p1, :cond_1

    .line 24
    .line 25
    move-object/from16 v13, p1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object v13, v7

    .line 29
    :goto_1
    iget-object v6, v0, Lz3/w;->d:Lz3/y;

    .line 30
    .line 31
    iget-object v8, v6, Lz3/y;->J:Landroid/os/Bundle;

    .line 32
    .line 33
    if-eqz v8, :cond_2

    .line 34
    .line 35
    new-instance v10, Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v10, v8}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    move-object v8, v10

    .line 41
    :cond_2
    iget-object v10, v6, Lz3/y;->q:Ljava/lang/Integer;

    .line 42
    .line 43
    if-eqz v10, :cond_3

    .line 44
    .line 45
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result v11

    .line 49
    if-eq v11, v3, :cond_3

    .line 50
    .line 51
    move v11, v5

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    move v11, v4

    .line 54
    :goto_2
    iget-object v12, v6, Lz3/y;->I:Ljava/lang/Integer;

    .line 55
    .line 56
    if-eqz v12, :cond_4

    .line 57
    .line 58
    move v14, v5

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    move v14, v4

    .line 61
    :goto_3
    if-nez v11, :cond_5

    .line 62
    .line 63
    if-eqz v14, :cond_8

    .line 64
    .line 65
    :cond_5
    if-nez v8, :cond_6

    .line 66
    .line 67
    new-instance v8, Landroid/os/Bundle;

    .line 68
    .line 69
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 70
    .line 71
    .line 72
    :cond_6
    if-eqz v11, :cond_7

    .line 73
    .line 74
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    invoke-static {v10}, LJ4/t;->e(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v10

    .line 85
    const-string v15, "android.media.extra.BT_FOLDER_TYPE"

    .line 86
    .line 87
    invoke-virtual {v8, v15, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 88
    .line 89
    .line 90
    :cond_7
    if-eqz v14, :cond_8

    .line 91
    .line 92
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    int-to-long v10, v10

    .line 100
    const-string v12, "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"

    .line 101
    .line 102
    invoke-virtual {v8, v12, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 103
    .line 104
    .line 105
    :cond_8
    iget-object v10, v6, Lz3/y;->K:LUf/E;

    .line 106
    .line 107
    invoke-virtual {v10}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v11

    .line 111
    if-nez v11, :cond_a

    .line 112
    .line 113
    if-nez v8, :cond_9

    .line 114
    .line 115
    new-instance v8, Landroid/os/Bundle;

    .line 116
    .line 117
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 118
    .line 119
    .line 120
    :cond_9
    new-instance v11, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v11, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 123
    .line 124
    .line 125
    const-string v10, "androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST"

    .line 126
    .line 127
    invoke-virtual {v8, v10, v11}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 128
    .line 129
    .line 130
    :cond_a
    iget-object v10, v6, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 131
    .line 132
    iget-object v11, v6, Lz3/y;->g:Ljava/lang/CharSequence;

    .line 133
    .line 134
    iget-object v12, v6, Lz3/y;->f:Ljava/lang/CharSequence;

    .line 135
    .line 136
    iget-object v14, v6, Lz3/y;->e:Ljava/lang/CharSequence;

    .line 137
    .line 138
    if-eqz v14, :cond_c

    .line 139
    .line 140
    if-nez v8, :cond_b

    .line 141
    .line 142
    new-instance v8, Landroid/os/Bundle;

    .line 143
    .line 144
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 145
    .line 146
    .line 147
    :cond_b
    const-string v1, "androidx.media3.mediadescriptioncompat.title"

    .line 148
    .line 149
    invoke-virtual {v8, v1, v10}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    move-object v10, v12

    .line 153
    move-object v12, v11

    .line 154
    move-object v11, v10

    .line 155
    move-object v10, v14

    .line 156
    :goto_4
    move-object v15, v8

    .line 157
    goto/16 :goto_9

    .line 158
    .line 159
    :cond_c
    new-array v14, v2, [Ljava/lang/CharSequence;

    .line 160
    .line 161
    move v1, v4

    .line 162
    move v15, v1

    .line 163
    const/16 v16, 0x2

    .line 164
    .line 165
    :goto_5
    if-ge v15, v2, :cond_17

    .line 166
    .line 167
    sget-object v2, LK4/z;->e:[Ljava/lang/String;

    .line 168
    .line 169
    array-length v3, v2

    .line 170
    if-ge v1, v3, :cond_17

    .line 171
    .line 172
    add-int/lit8 v3, v1, 0x1

    .line 173
    .line 174
    aget-object v1, v2, v1

    .line 175
    .line 176
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    sparse-switch v2, :sswitch_data_0

    .line 184
    .line 185
    .line 186
    :goto_6
    const/4 v1, -0x1

    .line 187
    goto/16 :goto_7

    .line 188
    .line 189
    :sswitch_0
    const-string v2, "android.media.metadata.ALBUM_ARTIST"

    .line 190
    .line 191
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-nez v1, :cond_d

    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_d
    const/16 v1, 0x8

    .line 199
    .line 200
    goto/16 :goto_7

    .line 201
    .line 202
    :sswitch_1
    const-string v2, "android.media.metadata.TITLE"

    .line 203
    .line 204
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-nez v1, :cond_e

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :cond_e
    const/4 v1, 0x7

    .line 212
    goto :goto_7

    .line 213
    :sswitch_2
    const-string v2, "android.media.metadata.ALBUM"

    .line 214
    .line 215
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-nez v1, :cond_f

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_f
    const/4 v1, 0x6

    .line 223
    goto :goto_7

    .line 224
    :sswitch_3
    const-string v2, "android.media.metadata.COMPOSER"

    .line 225
    .line 226
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    if-nez v1, :cond_10

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_10
    const/4 v1, 0x5

    .line 234
    goto :goto_7

    .line 235
    :sswitch_4
    const-string v2, "android.media.metadata.DISPLAY_DESCRIPTION"

    .line 236
    .line 237
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-nez v1, :cond_11

    .line 242
    .line 243
    goto :goto_6

    .line 244
    :cond_11
    const/4 v1, 0x4

    .line 245
    goto :goto_7

    .line 246
    :sswitch_5
    const-string v2, "android.media.metadata.DISPLAY_SUBTITLE"

    .line 247
    .line 248
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    if-nez v1, :cond_12

    .line 253
    .line 254
    goto :goto_6

    .line 255
    :cond_12
    const/4 v1, 0x3

    .line 256
    goto :goto_7

    .line 257
    :sswitch_6
    const-string v2, "android.media.metadata.WRITER"

    .line 258
    .line 259
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    if-nez v1, :cond_13

    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_13
    move/from16 v1, v16

    .line 267
    .line 268
    goto :goto_7

    .line 269
    :sswitch_7
    const-string v2, "android.media.metadata.AUTHOR"

    .line 270
    .line 271
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v1

    .line 275
    if-nez v1, :cond_14

    .line 276
    .line 277
    goto :goto_6

    .line 278
    :cond_14
    move v1, v5

    .line 279
    goto :goto_7

    .line 280
    :sswitch_8
    const-string v2, "android.media.metadata.ARTIST"

    .line 281
    .line 282
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    if-nez v1, :cond_15

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_15
    move v1, v4

    .line 290
    :goto_7
    packed-switch v1, :pswitch_data_0

    .line 291
    .line 292
    .line 293
    :pswitch_0
    move-object v1, v7

    .line 294
    goto :goto_8

    .line 295
    :pswitch_1
    iget-object v1, v6, Lz3/y;->d:Ljava/lang/CharSequence;

    .line 296
    .line 297
    goto :goto_8

    .line 298
    :pswitch_2
    move-object v1, v10

    .line 299
    goto :goto_8

    .line 300
    :pswitch_3
    iget-object v1, v6, Lz3/y;->c:Ljava/lang/CharSequence;

    .line 301
    .line 302
    goto :goto_8

    .line 303
    :pswitch_4
    iget-object v1, v6, Lz3/y;->B:Ljava/lang/CharSequence;

    .line 304
    .line 305
    goto :goto_8

    .line 306
    :pswitch_5
    move-object v1, v11

    .line 307
    goto :goto_8

    .line 308
    :pswitch_6
    move-object v1, v12

    .line 309
    goto :goto_8

    .line 310
    :pswitch_7
    iget-object v1, v6, Lz3/y;->A:Ljava/lang/CharSequence;

    .line 311
    .line 312
    goto :goto_8

    .line 313
    :pswitch_8
    iget-object v1, v6, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 314
    .line 315
    :goto_8
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    if-nez v2, :cond_16

    .line 320
    .line 321
    add-int/lit8 v2, v15, 0x1

    .line 322
    .line 323
    aput-object v1, v14, v15

    .line 324
    .line 325
    move v15, v2

    .line 326
    :cond_16
    move v1, v3

    .line 327
    const/4 v2, 0x3

    .line 328
    const/4 v3, -0x1

    .line 329
    goto/16 :goto_5

    .line 330
    .line 331
    :cond_17
    aget-object v1, v14, v4

    .line 332
    .line 333
    aget-object v12, v14, v5

    .line 334
    .line 335
    aget-object v11, v14, v16

    .line 336
    .line 337
    move-object v10, v12

    .line 338
    move-object v12, v11

    .line 339
    move-object v11, v10

    .line 340
    move-object v10, v1

    .line 341
    goto/16 :goto_4

    .line 342
    .line 343
    :goto_9
    iget-object v0, v0, Lz3/w;->f:Lz3/w$h;

    .line 344
    .line 345
    iget-object v0, v0, Lz3/w$h;->a:Landroid/net/Uri;

    .line 346
    .line 347
    new-instance v8, LK4/y;

    .line 348
    .line 349
    iget-object v14, v6, Lz3/y;->n:Landroid/net/Uri;

    .line 350
    .line 351
    move-object/from16 v16, v0

    .line 352
    .line 353
    invoke-direct/range {v8 .. v16}, LK4/y;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 354
    .line 355
    .line 356
    return-object v8

    .line 357
    :sswitch_data_0
    .sparse-switch
        -0x6e7c6d63 -> :sswitch_8
        -0x6e522b1f -> :sswitch_7
        -0x48f6a837 -> :sswitch_6
        0xb9aeaeb -> :sswitch_5
        0x3f1c9429 -> :sswitch_4
        0x6467f2f6 -> :sswitch_3
        0x70098439 -> :sswitch_2
        0x71142822 -> :sswitch_1
        0x7522ca0d -> :sswitch_0
    .end sparse-switch

    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static j(LK4/y;)Lz3/w;
    .locals 10

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lz3/w$c$a;

    .line 5
    .line 6
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v1, LUf/m0;->g:LUf/m0;

    .line 10
    .line 11
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 12
    .line 13
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 14
    .line 15
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 16
    .line 17
    new-instance v1, Lz3/w$f$a;

    .line 18
    .line 19
    invoke-direct {v1}, Lz3/w$f$a;-><init>()V

    .line 20
    .line 21
    .line 22
    sget-object v2, Lz3/w$h;->d:Lz3/w$h;

    .line 23
    .line 24
    iget-object v2, p0, LK4/y;->a:Ljava/lang/String;

    .line 25
    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    const-string v2, ""

    .line 29
    .line 30
    :cond_0
    move-object v4, v2

    .line 31
    new-instance v2, Lz3/w$h$a;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, LK4/y;->j:Landroid/net/Uri;

    .line 37
    .line 38
    iput-object v3, v2, Lz3/w$h$a;->a:Landroid/net/Uri;

    .line 39
    .line 40
    new-instance v9, Lz3/w$h;

    .line 41
    .line 42
    invoke-direct {v9, v2}, Lz3/w$h;-><init>(Lz3/w$h$a;)V

    .line 43
    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-static {p0, v2}, LJ4/t;->l(LK4/y;I)Lz3/y;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance v3, Lz3/w;

    .line 51
    .line 52
    new-instance v5, Lz3/w$d;

    .line 53
    .line 54
    invoke-direct {v5, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 55
    .line 56
    .line 57
    new-instance v7, Lz3/w$f;

    .line 58
    .line 59
    invoke-direct {v7, v1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 60
    .line 61
    .line 62
    if-eqz p0, :cond_1

    .line 63
    .line 64
    :goto_0
    move-object v8, p0

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :goto_1
    const/4 v6, 0x0

    .line 70
    invoke-direct/range {v3 .. v9}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 71
    .line 72
    .line 73
    return-object v3
.end method

.method public static k(Ljava/lang/String;LK4/z;I)Lz3/w;
    .locals 11

    .line 1
    new-instance v0, Lz3/w$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LUf/m0;->g:LUf/m0;

    .line 7
    .line 8
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 9
    .line 10
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 11
    .line 12
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 13
    .line 14
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 15
    .line 16
    new-instance v1, Lz3/w$f$a;

    .line 17
    .line 18
    invoke-direct {v1}, Lz3/w$f$a;-><init>()V

    .line 19
    .line 20
    .line 21
    sget-object v2, Lz3/w$h;->d:Lz3/w$h;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, v3

    .line 28
    :goto_0
    iget-object v4, p1, LK4/z;->a:Landroid/os/Bundle;

    .line 29
    .line 30
    const-string v5, "android.media.metadata.MEDIA_URI"

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    :cond_1
    if-eqz v3, :cond_2

    .line 43
    .line 44
    new-instance v2, Lz3/w$h$a;

    .line 45
    .line 46
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    iput-object v3, v2, Lz3/w$h$a;->a:Landroid/net/Uri;

    .line 54
    .line 55
    new-instance v3, Lz3/w$h;

    .line 56
    .line 57
    invoke-direct {v3, v2}, Lz3/w$h;-><init>(Lz3/w$h$a;)V

    .line 58
    .line 59
    .line 60
    move-object v10, v3

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move-object v10, v2

    .line 63
    :goto_1
    invoke-static {p1, p2}, LJ4/t;->m(LK4/z;I)Lz3/y;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v4, Lz3/w;

    .line 68
    .line 69
    if-eqz p0, :cond_3

    .line 70
    .line 71
    :goto_2
    move-object v5, p0

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const-string p0, ""

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_3
    new-instance v6, Lz3/w$d;

    .line 77
    .line 78
    invoke-direct {v6, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 79
    .line 80
    .line 81
    new-instance v8, Lz3/w$f;

    .line 82
    .line 83
    invoke-direct {v8, v1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 84
    .line 85
    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    :goto_4
    move-object v9, p1

    .line 89
    goto :goto_5

    .line 90
    :cond_4
    sget-object p1, Lz3/y;->L:Lz3/y;

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :goto_5
    const/4 v7, 0x0

    .line 94
    invoke-direct/range {v4 .. v10}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 95
    .line 96
    .line 97
    return-object v4
.end method

.method public static l(LK4/y;I)Lz3/y;
    .locals 5

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lz3/y$a;

    .line 7
    .line 8
    invoke-direct {v0}, Lz3/y$a;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LK4/y;->c:Ljava/lang/CharSequence;

    .line 12
    .line 13
    iput-object v1, v0, Lz3/y$a;->f:Ljava/lang/CharSequence;

    .line 14
    .line 15
    iget-object v1, p0, LK4/y;->d:Ljava/lang/CharSequence;

    .line 16
    .line 17
    iput-object v1, v0, Lz3/y$a;->g:Ljava/lang/CharSequence;

    .line 18
    .line 19
    iget-object v1, p0, LK4/y;->g:Landroid/net/Uri;

    .line 20
    .line 21
    iput-object v1, v0, Lz3/y$a;->n:Landroid/net/Uri;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    packed-switch p1, :pswitch_data_0

    .line 25
    .line 26
    .line 27
    move-object v2, v1

    .line 28
    goto :goto_0

    .line 29
    :pswitch_0
    new-instance v2, LK4/D;

    .line 30
    .line 31
    const/high16 v3, -0x40800000    # -1.0f

    .line 32
    .line 33
    invoke-direct {v2, p1, v3}, LK4/D;-><init>(IF)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-static {v2}, LJ4/t;->q(LK4/D;)Lz3/G;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, v0, Lz3/y$a;->i:Lz3/G;

    .line 41
    .line 42
    iget-object p1, p0, LK4/y;->e:Landroid/graphics/Bitmap;

    .line 43
    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    move-object p1, v1

    .line 47
    goto :goto_4

    .line 48
    :cond_1
    iget-object v2, p0, LK4/y;->f:[B

    .line 49
    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    :try_start_0
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    :try_start_1
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-virtual {p1, v3, v4, v2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, LK4/y;->f:[B
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    :try_start_2
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :catch_0
    move-exception p1

    .line 74
    goto :goto_2

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    :try_start_3
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :catchall_1
    move-exception v2

    .line 81
    :try_start_4
    invoke-virtual {p1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    :goto_1
    throw p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 85
    :goto_2
    const-string v2, "Failed to compress MediaDescriptionCompat artwork"

    .line 86
    .line 87
    invoke-static {v2, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    :goto_3
    iget-object p1, p0, LK4/y;->f:[B

    .line 91
    .line 92
    :goto_4
    if-eqz p1, :cond_3

    .line 93
    .line 94
    const/4 v2, 0x3

    .line 95
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v0, p1, v2}, Lz3/y$a;->b([BLjava/lang/Integer;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object p1, p0, LK4/y;->h:Landroid/os/Bundle;

    .line 103
    .line 104
    if-nez p1, :cond_4

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_4
    new-instance v1, Landroid/os/Bundle;

    .line 108
    .line 109
    invoke-direct {v1, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 110
    .line 111
    .line 112
    :goto_5
    if-eqz v1, :cond_5

    .line 113
    .line 114
    const-string p1, "android.media.extra.BT_FOLDER_TYPE"

    .line 115
    .line 116
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_5

    .line 121
    .line 122
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 123
    .line 124
    .line 125
    move-result-wide v2

    .line 126
    invoke-static {v2, v3}, LJ4/t;->f(J)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    iput-object v2, v0, Lz3/y$a;->q:Ljava/lang/Integer;

    .line 135
    .line 136
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 140
    .line 141
    iput-object p1, v0, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 142
    .line 143
    if-eqz v1, :cond_6

    .line 144
    .line 145
    const-string p1, "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"

    .line 146
    .line 147
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    if-eqz v2, :cond_6

    .line 152
    .line 153
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 154
    .line 155
    .line 156
    move-result-wide v2

    .line 157
    long-to-int v2, v2

    .line 158
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iput-object v2, v0, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 163
    .line 164
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_6
    if-eqz v1, :cond_7

    .line 168
    .line 169
    const-string p1, "androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST"

    .line 170
    .line 171
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_7

    .line 176
    .line 177
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    invoke-static {p1}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-static {p1}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    iput-object p1, v0, Lz3/y$a;->J:LUf/E;

    .line 193
    .line 194
    :cond_7
    iget-object p0, p0, LK4/y;->b:Ljava/lang/CharSequence;

    .line 195
    .line 196
    if-eqz v1, :cond_8

    .line 197
    .line 198
    const-string p1, "androidx.media3.mediadescriptioncompat.title"

    .line 199
    .line 200
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-eqz v2, :cond_8

    .line 205
    .line 206
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    iput-object v2, v0, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 211
    .line 212
    iput-object p0, v0, Lz3/y$a;->e:Ljava/lang/CharSequence;

    .line 213
    .line 214
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_8
    iput-object p0, v0, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 219
    .line 220
    :goto_6
    if-eqz v1, :cond_9

    .line 221
    .line 222
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 223
    .line 224
    .line 225
    move-result p0

    .line 226
    if-nez p0, :cond_9

    .line 227
    .line 228
    iput-object v1, v0, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 229
    .line 230
    :cond_9
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 231
    .line 232
    iput-object p0, v0, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 233
    .line 234
    new-instance p0, Lz3/y;

    .line 235
    .line 236
    invoke-direct {p0, v0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 237
    .line 238
    .line 239
    return-object p0

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static m(LK4/z;I)Lz3/y;
    .locals 12

    .line 1
    const-string v0, "Failed to retrieve a key as Rating."

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v1, Lz3/y$a;

    .line 9
    .line 10
    invoke-direct {v1}, Lz3/y$a;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "android.media.metadata.DISPLAY_TITLE"

    .line 14
    .line 15
    iget-object v3, p0, LK4/z;->a:Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v4, 0x3

    .line 22
    const/4 v5, 0x0

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    const-string v6, "android.media.metadata.DISPLAY_SUBTITLE"

    .line 26
    .line 27
    invoke-virtual {v3, v6}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    const-string v7, "android.media.metadata.DISPLAY_DESCRIPTION"

    .line 32
    .line 33
    invoke-virtual {v3, v7}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    new-array v2, v4, [Ljava/lang/CharSequence;

    .line 39
    .line 40
    move v6, v5

    .line 41
    move v7, v6

    .line 42
    :goto_0
    if-ge v6, v4, :cond_3

    .line 43
    .line 44
    sget-object v8, LK4/z;->e:[Ljava/lang/String;

    .line 45
    .line 46
    array-length v9, v8

    .line 47
    if-ge v7, v9, :cond_3

    .line 48
    .line 49
    add-int/lit8 v9, v7, 0x1

    .line 50
    .line 51
    aget-object v7, v8, v7

    .line 52
    .line 53
    invoke-virtual {v3, v7}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    if-nez v8, :cond_2

    .line 62
    .line 63
    add-int/lit8 v8, v6, 0x1

    .line 64
    .line 65
    aput-object v7, v2, v6

    .line 66
    .line 67
    move v6, v8

    .line 68
    :cond_2
    move v7, v9

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    aget-object v6, v2, v5

    .line 71
    .line 72
    const/4 v7, 0x1

    .line 73
    aget-object v7, v2, v7

    .line 74
    .line 75
    const/4 v8, 0x2

    .line 76
    aget-object v2, v2, v8

    .line 77
    .line 78
    move-object v11, v7

    .line 79
    move-object v7, v2

    .line 80
    move-object v2, v6

    .line 81
    move-object v6, v11

    .line 82
    :goto_1
    const-string v8, "android.media.metadata.TITLE"

    .line 83
    .line 84
    invoke-virtual {v3, v8}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    if-eqz v8, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    move-object v8, v2

    .line 92
    :goto_2
    iput-object v8, v1, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 93
    .line 94
    iput-object v2, v1, Lz3/y$a;->e:Ljava/lang/CharSequence;

    .line 95
    .line 96
    iput-object v6, v1, Lz3/y$a;->f:Ljava/lang/CharSequence;

    .line 97
    .line 98
    iput-object v7, v1, Lz3/y$a;->g:Ljava/lang/CharSequence;

    .line 99
    .line 100
    const-string v2, "android.media.metadata.ARTIST"

    .line 101
    .line 102
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    iput-object v2, v1, Lz3/y$a;->b:Ljava/lang/CharSequence;

    .line 107
    .line 108
    const-string v2, "android.media.metadata.ALBUM"

    .line 109
    .line 110
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iput-object v2, v1, Lz3/y$a;->c:Ljava/lang/CharSequence;

    .line 115
    .line 116
    const-string v2, "android.media.metadata.ALBUM_ARTIST"

    .line 117
    .line 118
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    iput-object v2, v1, Lz3/y$a;->d:Ljava/lang/CharSequence;

    .line 123
    .line 124
    const-string v2, "android.media.metadata.RATING"

    .line 125
    .line 126
    const/4 v6, 0x0

    .line 127
    :try_start_0
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v2}, LK4/D;->a(Landroid/os/Parcelable;)LK4/D;

    .line 132
    .line 133
    .line 134
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    goto :goto_3

    .line 136
    :catch_0
    move-exception v2

    .line 137
    invoke-static {v0, v2}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    move-object v2, v6

    .line 141
    :goto_3
    invoke-static {v2}, LJ4/t;->q(LK4/D;)Lz3/G;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iput-object v2, v1, Lz3/y$a;->j:Lz3/G;

    .line 146
    .line 147
    const-string v2, "android.media.metadata.DURATION"

    .line 148
    .line 149
    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-eqz v7, :cond_5

    .line 154
    .line 155
    invoke-virtual {p0, v2}, LK4/z;->a(Ljava/lang/String;)J

    .line 156
    .line 157
    .line 158
    move-result-wide v7

    .line 159
    const-wide/16 v9, 0x0

    .line 160
    .line 161
    cmp-long v2, v7, v9

    .line 162
    .line 163
    if-ltz v2, :cond_5

    .line 164
    .line 165
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v1, v2}, Lz3/y$a;->c(Ljava/lang/Long;)V

    .line 170
    .line 171
    .line 172
    :cond_5
    const-string v2, "android.media.metadata.USER_RATING"

    .line 173
    .line 174
    :try_start_1
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-static {v2}, LK4/D;->a(Landroid/os/Parcelable;)LK4/D;

    .line 179
    .line 180
    .line 181
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 182
    goto :goto_4

    .line 183
    :catch_1
    move-exception v2

    .line 184
    invoke-static {v0, v2}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 185
    .line 186
    .line 187
    move-object v0, v6

    .line 188
    :goto_4
    invoke-static {v0}, LJ4/t;->q(LK4/D;)Lz3/G;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    if-eqz v0, :cond_6

    .line 193
    .line 194
    iput-object v0, v1, Lz3/y$a;->i:Lz3/G;

    .line 195
    .line 196
    goto :goto_6

    .line 197
    :cond_6
    packed-switch p1, :pswitch_data_0

    .line 198
    .line 199
    .line 200
    move-object v0, v6

    .line 201
    goto :goto_5

    .line 202
    :pswitch_0
    new-instance v0, LK4/D;

    .line 203
    .line 204
    const/high16 v2, -0x40800000    # -1.0f

    .line 205
    .line 206
    invoke-direct {v0, p1, v2}, LK4/D;-><init>(IF)V

    .line 207
    .line 208
    .line 209
    :goto_5
    invoke-static {v0}, LJ4/t;->q(LK4/D;)Lz3/G;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    iput-object p1, v1, Lz3/y$a;->i:Lz3/G;

    .line 214
    .line 215
    :goto_6
    const-string p1, "android.media.metadata.YEAR"

    .line 216
    .line 217
    invoke-virtual {v3, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-eqz v0, :cond_7

    .line 222
    .line 223
    invoke-virtual {p0, p1}, LK4/z;->a(Ljava/lang/String;)J

    .line 224
    .line 225
    .line 226
    move-result-wide v7

    .line 227
    long-to-int p1, v7

    .line 228
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    iput-object p1, v1, Lz3/y$a;->t:Ljava/lang/Integer;

    .line 233
    .line 234
    :cond_7
    const-string p1, "android.media.metadata.DISPLAY_ICON_URI"

    .line 235
    .line 236
    const-string v0, "android.media.metadata.ALBUM_ART_URI"

    .line 237
    .line 238
    const-string v2, "android.media.metadata.ART_URI"

    .line 239
    .line 240
    filled-new-array {p1, v0, v2}, [Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    move v0, v5

    .line 245
    :goto_7
    if-ge v0, v4, :cond_9

    .line 246
    .line 247
    aget-object v2, p1, v0

    .line 248
    .line 249
    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result v7

    .line 253
    if-eqz v7, :cond_8

    .line 254
    .line 255
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    if-eqz p1, :cond_9

    .line 260
    .line 261
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    goto :goto_8

    .line 266
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 267
    .line 268
    goto :goto_7

    .line 269
    :cond_9
    move-object p1, v6

    .line 270
    :goto_8
    if-eqz p1, :cond_a

    .line 271
    .line 272
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    goto :goto_9

    .line 277
    :cond_a
    move-object p1, v6

    .line 278
    :goto_9
    if-eqz p1, :cond_b

    .line 279
    .line 280
    iput-object p1, v1, Lz3/y$a;->n:Landroid/net/Uri;

    .line 281
    .line 282
    :cond_b
    invoke-virtual {p0}, LK4/z;->b()Landroid/graphics/Bitmap;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    if-nez p1, :cond_c

    .line 287
    .line 288
    goto :goto_d

    .line 289
    :cond_c
    iget-object v0, p0, LK4/z;->c:[B

    .line 290
    .line 291
    if-nez v0, :cond_d

    .line 292
    .line 293
    :try_start_2
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 294
    .line 295
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 296
    .line 297
    .line 298
    :try_start_3
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 299
    .line 300
    invoke-virtual {p1, v2, v5, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    iput-object p1, p0, LK4/z;->c:[B
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 308
    .line 309
    :try_start_4
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 310
    .line 311
    .line 312
    goto :goto_c

    .line 313
    :catch_2
    move-exception p1

    .line 314
    goto :goto_b

    .line 315
    :catchall_0
    move-exception p1

    .line 316
    :try_start_5
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 317
    .line 318
    .line 319
    goto :goto_a

    .line 320
    :catchall_1
    move-exception v0

    .line 321
    :try_start_6
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 322
    .line 323
    .line 324
    :goto_a
    throw p1
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2

    .line 325
    :goto_b
    const-string v0, "Failed to compress MediaMetadataCompat artwork"

    .line 326
    .line 327
    invoke-static {v0, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 328
    .line 329
    .line 330
    :cond_d
    :goto_c
    iget-object v6, p0, LK4/z;->c:[B

    .line 331
    .line 332
    :goto_d
    if-eqz v6, :cond_e

    .line 333
    .line 334
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    invoke-virtual {v1, v6, p1}, Lz3/y$a;->b([BLjava/lang/Integer;)V

    .line 339
    .line 340
    .line 341
    :cond_e
    const-string p1, "android.media.metadata.BT_FOLDER_TYPE"

    .line 342
    .line 343
    invoke-virtual {v3, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    iput-object v2, v1, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 352
    .line 353
    if-eqz v0, :cond_f

    .line 354
    .line 355
    invoke-virtual {p0, p1}, LK4/z;->a(Ljava/lang/String;)J

    .line 356
    .line 357
    .line 358
    move-result-wide v4

    .line 359
    invoke-static {v4, v5}, LJ4/t;->f(J)I

    .line 360
    .line 361
    .line 362
    move-result p1

    .line 363
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    iput-object p1, v1, Lz3/y$a;->q:Ljava/lang/Integer;

    .line 368
    .line 369
    :cond_f
    const-string p1, "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"

    .line 370
    .line 371
    invoke-virtual {v3, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    if-eqz v0, :cond_10

    .line 376
    .line 377
    invoke-virtual {p0, p1}, LK4/z;->a(Ljava/lang/String;)J

    .line 378
    .line 379
    .line 380
    move-result-wide p0

    .line 381
    long-to-int p0, p0

    .line 382
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 383
    .line 384
    .line 385
    move-result-object p0

    .line 386
    iput-object p0, v1, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 387
    .line 388
    :cond_10
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 389
    .line 390
    iput-object p0, v1, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 391
    .line 392
    new-instance p0, Landroid/os/Bundle;

    .line 393
    .line 394
    invoke-direct {p0, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 395
    .line 396
    .line 397
    sget-object p1, LJ4/t;->a:LUf/L;

    .line 398
    .line 399
    invoke-virtual {p1}, LUf/C;->r()LUf/z0;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    :goto_e
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    if-eqz v0, :cond_11

    .line 408
    .line 409
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    check-cast v0, Ljava/lang/String;

    .line 414
    .line 415
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    goto :goto_e

    .line 419
    :cond_11
    invoke-virtual {p0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 420
    .line 421
    .line 422
    move-result p1

    .line 423
    if-nez p1, :cond_12

    .line 424
    .line 425
    iput-object p0, v1, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 426
    .line 427
    :cond_12
    new-instance p0, Lz3/y;

    .line 428
    .line 429
    invoke-direct {p0, v1}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 430
    .line 431
    .line 432
    return-object p0

    .line 433
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static n(Lz3/y;Ljava/lang/String;Landroid/net/Uri;JLandroid/graphics/Bitmap;)LK4/z;
    .locals 3

    .line 1
    new-instance v0, LK4/z$b;

    .line 2
    .line 3
    invoke-direct {v0}, LK4/z$b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.media.metadata.MEDIA_ID"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, LK4/z$b;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const-string v1, "android.media.metadata.TITLE"

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lz3/y;->e:Ljava/lang/CharSequence;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    const-string v1, "android.media.metadata.DISPLAY_TITLE"

    .line 25
    .line 26
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, Lz3/y;->f:Ljava/lang/CharSequence;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    const-string v1, "android.media.metadata.DISPLAY_SUBTITLE"

    .line 34
    .line 35
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iget-object p1, p0, Lz3/y;->g:Ljava/lang/CharSequence;

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    const-string v1, "android.media.metadata.DISPLAY_DESCRIPTION"

    .line 43
    .line 44
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget-object p1, p0, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 48
    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    const-string v1, "android.media.metadata.ARTIST"

    .line 52
    .line 53
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_4
    iget-object p1, p0, Lz3/y;->c:Ljava/lang/CharSequence;

    .line 57
    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    const-string v1, "android.media.metadata.ALBUM"

    .line 61
    .line 62
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_5
    iget-object p1, p0, Lz3/y;->d:Ljava/lang/CharSequence;

    .line 66
    .line 67
    if-eqz p1, :cond_6

    .line 68
    .line 69
    const-string v1, "android.media.metadata.ALBUM_ARTIST"

    .line 70
    .line 71
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_6
    iget-object p1, p0, Lz3/y;->u:Ljava/lang/Integer;

    .line 75
    .line 76
    if-eqz p1, :cond_7

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    int-to-long v1, p1

    .line 83
    const-string p1, "android.media.metadata.YEAR"

    .line 84
    .line 85
    invoke-virtual {v0, p1, v1, v2}, LK4/z$b;->b(Ljava/lang/String;J)V

    .line 86
    .line 87
    .line 88
    :cond_7
    iget-object p1, p0, Lz3/y;->A:Ljava/lang/CharSequence;

    .line 89
    .line 90
    if-eqz p1, :cond_8

    .line 91
    .line 92
    const-string v1, "android.media.metadata.WRITER"

    .line 93
    .line 94
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :cond_8
    iget-object p1, p0, Lz3/y;->B:Ljava/lang/CharSequence;

    .line 98
    .line 99
    if-eqz p1, :cond_9

    .line 100
    .line 101
    const-string v1, "android.media.metadata.COMPOSER"

    .line 102
    .line 103
    invoke-virtual {v0, p1, v1}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_9
    if-eqz p2, :cond_a

    .line 107
    .line 108
    const-string p1, "android.media.metadata.MEDIA_URI"

    .line 109
    .line 110
    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {v0, p1, p2}, LK4/z$b;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_a
    iget-object p1, p0, Lz3/y;->n:Landroid/net/Uri;

    .line 118
    .line 119
    if-eqz p1, :cond_b

    .line 120
    .line 121
    const-string p2, "android.media.metadata.DISPLAY_ICON_URI"

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v0, p2, v1}, LK4/z$b;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const-string p2, "android.media.metadata.ALBUM_ART_URI"

    .line 131
    .line 132
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v0, p2, v1}, LK4/z$b;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string p2, "android.media.metadata.ART_URI"

    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {v0, p2, p1}, LK4/z$b;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :cond_b
    if-eqz p5, :cond_c

    .line 149
    .line 150
    const-string p1, "android.media.metadata.DISPLAY_ICON"

    .line 151
    .line 152
    invoke-virtual {v0, p1, p5}, LK4/z$b;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 153
    .line 154
    .line 155
    const-string p1, "android.media.metadata.ALBUM_ART"

    .line 156
    .line 157
    invoke-virtual {v0, p1, p5}, LK4/z$b;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 158
    .line 159
    .line 160
    :cond_c
    iget-object p1, p0, Lz3/y;->q:Ljava/lang/Integer;

    .line 161
    .line 162
    if-eqz p1, :cond_d

    .line 163
    .line 164
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    const/4 p5, -0x1

    .line 169
    if-eq p2, p5, :cond_d

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    invoke-static {p1}, LJ4/t;->e(I)J

    .line 176
    .line 177
    .line 178
    move-result-wide p1

    .line 179
    const-string p5, "android.media.metadata.BT_FOLDER_TYPE"

    .line 180
    .line 181
    invoke-virtual {v0, p5, p1, p2}, LK4/z$b;->b(Ljava/lang/String;J)V

    .line 182
    .line 183
    .line 184
    :cond_d
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    cmp-long p5, p3, p1

    .line 190
    .line 191
    if-nez p5, :cond_e

    .line 192
    .line 193
    iget-object p5, p0, Lz3/y;->h:Ljava/lang/Long;

    .line 194
    .line 195
    if-eqz p5, :cond_e

    .line 196
    .line 197
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    .line 198
    .line 199
    .line 200
    move-result-wide p3

    .line 201
    :cond_e
    cmp-long p1, p3, p1

    .line 202
    .line 203
    if-eqz p1, :cond_f

    .line 204
    .line 205
    goto :goto_0

    .line 206
    :cond_f
    const-wide/16 p3, -0x1

    .line 207
    .line 208
    :goto_0
    const-string p1, "android.media.metadata.DURATION"

    .line 209
    .line 210
    invoke-virtual {v0, p1, p3, p4}, LK4/z$b;->b(Ljava/lang/String;J)V

    .line 211
    .line 212
    .line 213
    iget-object p1, p0, Lz3/y;->i:Lz3/G;

    .line 214
    .line 215
    invoke-static {p1}, LJ4/t;->r(Lz3/G;)LK4/D;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    if-eqz p1, :cond_10

    .line 220
    .line 221
    const-string p2, "android.media.metadata.USER_RATING"

    .line 222
    .line 223
    invoke-virtual {v0, p2, p1}, LK4/z$b;->c(Ljava/lang/String;LK4/D;)V

    .line 224
    .line 225
    .line 226
    :cond_10
    iget-object p1, p0, Lz3/y;->j:Lz3/G;

    .line 227
    .line 228
    invoke-static {p1}, LJ4/t;->r(Lz3/G;)LK4/D;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    if-eqz p1, :cond_11

    .line 233
    .line 234
    const-string p2, "android.media.metadata.RATING"

    .line 235
    .line 236
    invoke-virtual {v0, p2, p1}, LK4/z$b;->c(Ljava/lang/String;LK4/D;)V

    .line 237
    .line 238
    .line 239
    :cond_11
    iget-object p1, p0, Lz3/y;->I:Ljava/lang/Integer;

    .line 240
    .line 241
    if-eqz p1, :cond_12

    .line 242
    .line 243
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    int-to-long p1, p1

    .line 248
    const-string p3, "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"

    .line 249
    .line 250
    invoke-virtual {v0, p3, p1, p2}, LK4/z$b;->b(Ljava/lang/String;J)V

    .line 251
    .line 252
    .line 253
    :cond_12
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 254
    .line 255
    if-eqz p0, :cond_17

    .line 256
    .line 257
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    :cond_13
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 266
    .line 267
    .line 268
    move-result p2

    .line 269
    if-eqz p2, :cond_17

    .line 270
    .line 271
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    check-cast p2, Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {p0, p2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p3

    .line 281
    if-eqz p3, :cond_16

    .line 282
    .line 283
    instance-of p4, p3, Ljava/lang/CharSequence;

    .line 284
    .line 285
    if-eqz p4, :cond_14

    .line 286
    .line 287
    goto :goto_2

    .line 288
    :cond_14
    instance-of p4, p3, Ljava/lang/Byte;

    .line 289
    .line 290
    if-nez p4, :cond_15

    .line 291
    .line 292
    instance-of p4, p3, Ljava/lang/Short;

    .line 293
    .line 294
    if-nez p4, :cond_15

    .line 295
    .line 296
    instance-of p4, p3, Ljava/lang/Integer;

    .line 297
    .line 298
    if-nez p4, :cond_15

    .line 299
    .line 300
    instance-of p4, p3, Ljava/lang/Long;

    .line 301
    .line 302
    if-eqz p4, :cond_13

    .line 303
    .line 304
    :cond_15
    check-cast p3, Ljava/lang/Number;

    .line 305
    .line 306
    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    .line 307
    .line 308
    .line 309
    move-result-wide p3

    .line 310
    invoke-virtual {v0, p2, p3, p4}, LK4/z$b;->b(Ljava/lang/String;J)V

    .line 311
    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_16
    :goto_2
    check-cast p3, Ljava/lang/CharSequence;

    .line 315
    .line 316
    invoke-virtual {v0, p3, p2}, LK4/z$b;->e(Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    goto :goto_1

    .line 320
    :cond_17
    new-instance p0, LK4/z;

    .line 321
    .line 322
    iget-object p1, v0, LK4/z$b;->a:Landroid/os/Bundle;

    .line 323
    .line 324
    invoke-direct {p0, p1}, LK4/z;-><init>(Landroid/os/Bundle;)V

    .line 325
    .line 326
    .line 327
    return-object p0
.end method

.method public static o(LK4/C;Landroid/content/Context;)Lz3/D;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_6

    .line 3
    .line 4
    const/4 v1, 0x7

    .line 5
    iget v2, p0, LK4/C;->a:I

    .line 6
    .line 7
    if-eq v2, v1, :cond_0

    .line 8
    .line 9
    goto :goto_4

    .line 10
    :cond_0
    iget v1, p0, LK4/C;->f:I

    .line 11
    .line 12
    iget-object v2, p0, LK4/C;->g:Ljava/lang/CharSequence;

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    invoke-static {v1}, LJ4/t;->t(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static {p1, v2}, LJ4/t;->x(Landroid/content/Context;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :cond_1
    new-instance v3, Lz3/D;

    .line 25
    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_2
    move-object v4, v0

    .line 33
    invoke-static {v1}, LJ4/t;->t(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const/4 v0, -0x5

    .line 38
    if-eq p1, v0, :cond_4

    .line 39
    .line 40
    const/4 v0, -0x1

    .line 41
    if-eq p1, v0, :cond_3

    .line 42
    .line 43
    :goto_0
    move v6, p1

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    const/16 p1, 0x3e8

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    const/16 p1, 0x7d0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :goto_1
    iget-object p0, p0, LK4/C;->l:Landroid/os/Bundle;

    .line 52
    .line 53
    if-eqz p0, :cond_5

    .line 54
    .line 55
    :goto_2
    move-object v7, p0

    .line 56
    goto :goto_3

    .line 57
    :cond_5
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :goto_3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 61
    .line 62
    .line 63
    move-result-wide v8

    .line 64
    const/4 v5, 0x0

    .line 65
    invoke-direct/range {v3 .. v9}, Lz3/D;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILandroid/os/Bundle;J)V

    .line 66
    .line 67
    .line 68
    return-object v3

    .line 69
    :cond_6
    :goto_4
    return-object v0
.end method

.method public static p(I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-eq p0, v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq p0, v1, :cond_0

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "Unrecognized RepeatMode: "

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p0, " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`"

    .line 21
    .line 22
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return v0

    .line 33
    :cond_0
    return v1

    .line 34
    :cond_1
    return v0
.end method

.method public static q(LK4/D;)Lz3/G;
    .locals 6

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const/4 v0, 0x1

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    iget v3, p0, LK4/D;->b:F

    .line 9
    .line 10
    iget v4, p0, LK4/D;->a:I

    .line 11
    .line 12
    packed-switch v4, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    :goto_0
    const/4 p0, 0x0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    invoke-virtual {p0}, LK4/D;->c()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    new-instance v0, Lz3/C;

    .line 24
    .line 25
    const/4 v1, 0x6

    .line 26
    if-ne v4, v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, LK4/D;->c()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_2

    .line 33
    .line 34
    :cond_1
    const/high16 v3, -0x40800000    # -1.0f

    .line 35
    .line 36
    :cond_2
    invoke-direct {v0, v3}, Lz3/C;-><init>(F)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_3
    new-instance p0, Lz3/C;

    .line 41
    .line 42
    invoke-direct {p0}, Lz3/C;-><init>()V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    invoke-virtual {p0}, LK4/D;->c()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v1, 0x5

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    new-instance v0, Lz3/H;

    .line 54
    .line 55
    invoke-virtual {p0}, LK4/D;->b()F

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    invoke-direct {v0, v1, p0}, Lz3/H;-><init>(IF)V

    .line 60
    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_4
    new-instance p0, Lz3/H;

    .line 64
    .line 65
    invoke-direct {p0, v1}, Lz3/H;-><init>(I)V

    .line 66
    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_2
    invoke-virtual {p0}, LK4/D;->c()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    const/4 v1, 0x4

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    new-instance v0, Lz3/H;

    .line 77
    .line 78
    invoke-virtual {p0}, LK4/D;->b()F

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    invoke-direct {v0, v1, p0}, Lz3/H;-><init>(IF)V

    .line 83
    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_5
    new-instance p0, Lz3/H;

    .line 87
    .line 88
    invoke-direct {p0, v1}, Lz3/H;-><init>(I)V

    .line 89
    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_3
    invoke-virtual {p0}, LK4/D;->c()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    const/4 v1, 0x3

    .line 97
    if-eqz v0, :cond_6

    .line 98
    .line 99
    new-instance v0, Lz3/H;

    .line 100
    .line 101
    invoke-virtual {p0}, LK4/D;->b()F

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    invoke-direct {v0, v1, p0}, Lz3/H;-><init>(IF)V

    .line 106
    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_6
    new-instance p0, Lz3/H;

    .line 110
    .line 111
    invoke-direct {p0, v1}, Lz3/H;-><init>(I)V

    .line 112
    .line 113
    .line 114
    return-object p0

    .line 115
    :pswitch_4
    invoke-virtual {p0}, LK4/D;->c()Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_9

    .line 120
    .line 121
    new-instance p0, Lz3/J;

    .line 122
    .line 123
    const/4 v5, 0x2

    .line 124
    if-eq v4, v5, :cond_8

    .line 125
    .line 126
    :cond_7
    move v0, v2

    .line 127
    goto :goto_1

    .line 128
    :cond_8
    cmpl-float v1, v3, v1

    .line 129
    .line 130
    if-nez v1, :cond_7

    .line 131
    .line 132
    :goto_1
    invoke-direct {p0, v0}, Lz3/J;-><init>(Z)V

    .line 133
    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_9
    new-instance p0, Lz3/J;

    .line 137
    .line 138
    invoke-direct {p0}, Lz3/J;-><init>()V

    .line 139
    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_5
    invoke-virtual {p0}, LK4/D;->c()Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-eqz p0, :cond_c

    .line 147
    .line 148
    new-instance p0, Lz3/t;

    .line 149
    .line 150
    if-eq v4, v0, :cond_b

    .line 151
    .line 152
    :cond_a
    move v0, v2

    .line 153
    goto :goto_2

    .line 154
    :cond_b
    cmpl-float v1, v3, v1

    .line 155
    .line 156
    if-nez v1, :cond_a

    .line 157
    .line 158
    :goto_2
    invoke-direct {p0, v0}, Lz3/t;-><init>(Z)V

    .line 159
    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_c
    new-instance p0, Lz3/t;

    .line 163
    .line 164
    invoke-direct {p0}, Lz3/t;-><init>()V

    .line 165
    .line 166
    .line 167
    return-object p0

    .line 168
    nop

    .line 169
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static r(Lz3/G;)LK4/D;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p0}, LJ4/t;->w(Lz3/G;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Lz3/G;->b()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    packed-switch v1, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :pswitch_0
    new-instance p0, LK4/D;

    .line 20
    .line 21
    const/high16 v0, -0x40800000    # -1.0f

    .line 22
    .line 23
    invoke-direct {p0, v1, v0}, LK4/D;-><init>(IF)V

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    const/4 v2, 0x0

    .line 28
    const/high16 v3, 0x3f800000    # 1.0f

    .line 29
    .line 30
    packed-switch v1, :pswitch_data_1

    .line 31
    .line 32
    .line 33
    :goto_0
    return-object v0

    .line 34
    :pswitch_1
    check-cast p0, Lz3/C;

    .line 35
    .line 36
    iget p0, p0, Lz3/C;->b:F

    .line 37
    .line 38
    invoke-static {p0}, LK4/D;->d(F)LK4/D;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :pswitch_2
    check-cast p0, Lz3/H;

    .line 44
    .line 45
    iget p0, p0, Lz3/H;->c:F

    .line 46
    .line 47
    invoke-static {p0, v1}, LK4/D;->f(FI)LK4/D;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :pswitch_3
    check-cast p0, Lz3/J;

    .line 53
    .line 54
    new-instance v0, LK4/D;

    .line 55
    .line 56
    iget-boolean p0, p0, Lz3/J;->c:Z

    .line 57
    .line 58
    if-eqz p0, :cond_2

    .line 59
    .line 60
    move v2, v3

    .line 61
    :cond_2
    const/4 p0, 0x2

    .line 62
    invoke-direct {v0, p0, v2}, LK4/D;-><init>(IF)V

    .line 63
    .line 64
    .line 65
    return-object v0

    .line 66
    :pswitch_4
    check-cast p0, Lz3/t;

    .line 67
    .line 68
    new-instance v0, LK4/D;

    .line 69
    .line 70
    iget-boolean p0, p0, Lz3/t;->c:Z

    .line 71
    .line 72
    if-eqz p0, :cond_3

    .line 73
    .line 74
    move v2, v3

    .line 75
    :cond_3
    const/4 p0, 0x1

    .line 76
    invoke-direct {v0, p0, v2}, LK4/D;-><init>(IF)V

    .line 77
    .line 78
    .line 79
    return-object v0

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static s(I)I
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq p0, v2, :cond_0

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "Unrecognized PlaybackStateCompat.RepeatMode: "

    .line 19
    .line 20
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p0, " was converted to `Player.REPEAT_MODE_OFF`"

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return v1

    .line 39
    :cond_0
    return v0

    .line 40
    :cond_1
    return v1
.end method

.method public static t(I)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, -0x1

    .line 5
    return p0

    .line 6
    :pswitch_0
    const/16 p0, -0x6d

    .line 7
    .line 8
    return p0

    .line 9
    :pswitch_1
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :pswitch_2
    const/16 p0, -0x6b

    .line 12
    .line 13
    return p0

    .line 14
    :pswitch_3
    const/16 p0, -0x6e

    .line 15
    .line 16
    return p0

    .line 17
    :pswitch_4
    const/16 p0, -0x6a

    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_5
    const/16 p0, -0x69

    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_6
    const/16 p0, -0x68

    .line 24
    .line 25
    return p0

    .line 26
    :pswitch_7
    const/16 p0, -0x67

    .line 27
    .line 28
    return p0

    .line 29
    :pswitch_8
    const/16 p0, -0x66

    .line 30
    .line 31
    return p0

    .line 32
    :pswitch_9
    const/4 p0, -0x6

    .line 33
    return p0

    .line 34
    :pswitch_a
    const/4 p0, -0x2

    .line 35
    return p0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static u(I)Z
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    .line 4
    if-eqz p0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-ne p0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string v1, "Unrecognized ShuffleMode: "

    .line 16
    .line 17
    invoke-static {p0, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :cond_1
    :goto_0
    return v0

    .line 26
    :cond_2
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public static v(LZf/q;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0xbb8

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    move-wide v5, v2

    .line 9
    :goto_0
    :try_start_0
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    invoke-interface {p0, v5, v6, v7}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto :goto_1

    .line 26
    :catch_0
    const/4 v4, 0x1

    .line 27
    :try_start_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 28
    .line 29
    .line 30
    move-result-wide v5

    .line 31
    sub-long/2addr v5, v0

    .line 32
    cmp-long v7, v5, v2

    .line 33
    .line 34
    if-gez v7, :cond_1

    .line 35
    .line 36
    sub-long v5, v2, v5

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance p0, Ljava/util/concurrent/TimeoutException;

    .line 40
    .line 41
    invoke-direct {p0}, Ljava/util/concurrent/TimeoutException;-><init>()V

    .line 42
    .line 43
    .line 44
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    :goto_1
    if-eqz v4, :cond_2

    .line 46
    .line 47
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 52
    .line 53
    .line 54
    :cond_2
    throw p0
.end method

.method public static w(Lz3/G;)I
    .locals 1

    .line 1
    instance-of v0, p0, Lz3/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    instance-of v0, p0, Lz3/J;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    return p0

    .line 13
    :cond_1
    instance-of v0, p0, Lz3/H;

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    check-cast p0, Lz3/H;

    .line 18
    .line 19
    iget p0, p0, Lz3/H;->b:I

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p0, v0, :cond_2

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-eq p0, v0, :cond_2

    .line 26
    .line 27
    const/4 v0, 0x5

    .line 28
    if-eq p0, v0, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return v0

    .line 32
    :cond_3
    instance-of p0, p0, Lz3/C;

    .line 33
    .line 34
    if-eqz p0, :cond_4

    .line 35
    .line 36
    const/4 p0, 0x6

    .line 37
    return p0

    .line 38
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public static x(Landroid/content/Context;I)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 v0, -0x64

    .line 2
    .line 3
    if-eq p1, v0, :cond_6

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_5

    .line 7
    .line 8
    const/4 v0, -0x6

    .line 9
    if-eq p1, v0, :cond_4

    .line 10
    .line 11
    const/4 v0, -0x5

    .line 12
    if-eq p1, v0, :cond_3

    .line 13
    .line 14
    const/4 v0, -0x4

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, -0x3

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, -0x2

    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    const v0, 0x7f1404d0

    .line 24
    .line 25
    .line 26
    packed-switch p1, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_0
    const p1, 0x7f1404ca

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :pswitch_1
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :pswitch_2
    const p1, 0x7f1404cc

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :pswitch_3
    const p1, 0x7f1404d6

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_4
    const p1, 0x7f1404d4

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :pswitch_5
    const p1, 0x7f1404d9

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :pswitch_6
    const p1, 0x7f1404d8

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :pswitch_7
    const p1, 0x7f1404cf

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :pswitch_8
    const p1, 0x7f1404cd

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :cond_0
    const p1, 0x7f1404d2

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_1
    const p1, 0x7f1404cb

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :cond_2
    const p1, 0x7f1404d7

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 127
    :cond_3
    const p1, 0x7f1404d3

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0

    .line 135
    :cond_4
    const p1, 0x7f1404d5

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :cond_5
    const p1, 0x7f1404d1

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :cond_6
    const p1, 0x7f1404ce

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    return-object p0

    .line 159
    :pswitch_data_0
    .packed-switch -0x6e
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static y(JJ)Z
    .locals 0

    .line 1
    and-long/2addr p0, p2

    .line 2
    const-wide/16 p2, 0x0

    .line 3
    .line 4
    cmp-long p0, p0, p2

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method
