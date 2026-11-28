.class public final Lcom/apple/android/music/player/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;
.implements LJ4/x$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/e$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/player/e;

.field public static final b:Ljava/util/concurrent/CopyOnWriteArraySet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArraySet<",
            "Lz3/F$c;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Ljava/util/concurrent/CopyOnWriteArraySet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArraySet<",
            "LJ4/B$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Landroid/os/Handler;

.field public static e:Lcom/apple/android/music/player/e$a;

.field public static final f:LQj/y0;

.field public static final g:LQj/l0;

.field public static final h:LQj/y0;

.field public static final i:LQj/l0;

.field public static final j:LQj/y0;

.field public static final k:LQj/l0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/player/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 14
    .line 15
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/player/e;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 21
    .line 22
    new-instance v0, Landroid/os/Handler;

    .line 23
    .line 24
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/apple/android/music/player/e;->d:Landroid/os/Handler;

    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/player/a;->g:Lcom/apple/android/music/player/a;

    .line 34
    .line 35
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/apple/android/music/player/e;->f:LQj/y0;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 46
    .line 47
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    sput-object v1, Lcom/apple/android/music/player/e;->h:LQj/y0;

    .line 54
    .line 55
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    sput-object v1, Lcom/apple/android/music/player/e;->i:LQj/l0;

    .line 60
    .line 61
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/apple/android/music/player/e;->j:LQj/y0;

    .line 66
    .line 67
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/apple/android/music/player/e;->k:LQj/l0;

    .line 72
    .line 73
    return-void
.end method

.method public static final E(Lz3/F$c;)V
    .locals 1

    .line 1
    const-string v0, "playerListener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->size()I

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final F(LJ4/B$a;)V
    .locals 1

    .line 1
    const-string v0, "mediaControllerListener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/e;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->size()I

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final G(Lz3/F$c;)V
    .locals 1

    .line 1
    const-string v0, "playerListener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final H(LJ4/B$a;)V
    .locals 1

    .line 1
    const-string v0, "mediaControllerListener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/e;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->size()I

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static I(Lcom/apple/android/music/player/a;Lz3/y;)Lcom/apple/android/music/player/a;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p1, v0

    .line 8
    :goto_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    const-string v1, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-lez v2, :cond_1

    .line 23
    .line 24
    move-object v4, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-object v4, v0

    .line 27
    :goto_1
    const-wide/16 v1, 0x0

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    const-string v3, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 32
    .line 33
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v5

    .line 37
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    cmp-long v5, v5, v1

    .line 42
    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    move-object v8, v3

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move-object v8, v0

    .line 48
    :goto_2
    if-eqz p1, :cond_3

    .line 49
    .line 50
    const-string v3, "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"

    .line 51
    .line 52
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 53
    .line 54
    .line 55
    move-result-wide v5

    .line 56
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    cmp-long v5, v5, v1

    .line 61
    .line 62
    if-eqz v5, :cond_3

    .line 63
    .line 64
    move-object v9, v3

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    move-object v9, v0

    .line 67
    :goto_3
    if-eqz p1, :cond_4

    .line 68
    .line 69
    const-string v3, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 70
    .line 71
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    if-eqz v3, :cond_4

    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-lez v5, :cond_4

    .line 82
    .line 83
    move-object v6, v3

    .line 84
    goto :goto_4

    .line 85
    :cond_4
    move-object v6, v0

    .line 86
    :goto_4
    if-eqz p1, :cond_5

    .line 87
    .line 88
    const-string v3, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"

    .line 89
    .line 90
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 91
    .line 92
    .line 93
    move-result-wide v10

    .line 94
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    cmp-long v1, v10, v1

    .line 99
    .line 100
    if-eqz v1, :cond_5

    .line 101
    .line 102
    move-object v7, p1

    .line 103
    goto :goto_5

    .line 104
    :cond_5
    move-object v7, v0

    .line 105
    :goto_5
    const/4 v10, 0x2

    .line 106
    const/4 v5, 0x0

    .line 107
    move-object v3, p0

    .line 108
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/player/a;->a(Lcom/apple/android/music/player/a;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;I)Lcom/apple/android/music/player/a;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0
.end method

.method public static final release()V
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lcom/apple/android/music/player/e$a;->c:LUj/d;

    .line 7
    .line 8
    iget-object v3, v0, Lcom/apple/android/music/player/e$a;->a:Ljava/lang/String;

    .line 9
    .line 10
    const-string v4, "from release(): Media session or main fragment is destroyed. Canceling: "

    .line 11
    .line 12
    const-string v5, " ("

    .line 13
    .line 14
    invoke-static {v4, v3, v5}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    iget-object v0, v0, Lcom/apple/android/music/player/e$a;->b:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, ")"

    .line 24
    .line 25
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v2, v0, v1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    sput-object v1, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final D(Lz3/y;)V
    .locals 3

    .line 1
    :cond_0
    sget-object p0, Lcom/apple/android/music/player/e;->f:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/player/a;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v1, p1}, Lcom/apple/android/music/player/e;->I(Lcom/apple/android/music/player/a;Lz3/y;)Lcom/apple/android/music/player/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0, v0, v1}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lz3/F$c;

    .line 44
    .line 45
    invoke-interface {v0, p1}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-void
.end method

.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/B;",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "controller"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "args"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lcom/apple/android/music/player/e;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->size()I

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LJ4/B$a;

    .line 31
    .line 32
    invoke-interface {v0, p1, p2, p3}, LJ4/B$a;->i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public final l(LJ4/B;)V
    .locals 4

    .line 1
    const-string p0, "controller"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/player/e;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->size()I

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->size()I

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/player/e;->release()V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/apple/android/music/player/a;->g:Lcom/apple/android/music/player/a;

    .line 20
    .line 21
    sget-object v2, Lcom/apple/android/music/player/e;->f:LQj/y0;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-virtual {v2, v3, v1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    .line 32
    sget-object v2, Lcom/apple/android/music/player/e;->h:LQj/y0;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v3, v1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    sget-object v2, Lcom/apple/android/music/player/e;->j:LQj/y0;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v3, v1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string v1, "iterator(...)"

    .line 53
    .line 54
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, LJ4/B$a;

    .line 68
    .line 69
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 70
    .line 71
    .line 72
    invoke-interface {v1, p1}, LJ4/B$a;->l(LJ4/B;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->clear()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final onCues(LB3/c;)V
    .locals 1

    .line 1
    const-string p0, "cueGroup"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lz3/F$c;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lz3/F$c;->onCues(LB3/c;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 1

    .line 1
    const-string p0, "player"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lz3/F$c;

    .line 23
    .line 24
    invoke-interface {v0, p1, p2}, Lz3/F$c;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const-string v2, "mediaMetadata"

    .line 5
    .line 6
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    sget-object v4, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    iget-object v4, v4, Lcom/apple/android/music/player/e$a;->a:Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v4, v5

    .line 26
    :goto_0
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_2

    .line 31
    .line 32
    sget-object v4, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 33
    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    iget-object v6, v4, Lcom/apple/android/music/player/e$a;->c:LUj/d;

    .line 37
    .line 38
    iget-object v7, v4, Lcom/apple/android/music/player/e$a;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    const-string v9, "from onMetadataChanged(): PlaybackItem changed. Canceling: "

    .line 45
    .line 46
    const-string v10, " ("

    .line 47
    .line 48
    invoke-static {v9, v7, v10}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    iget-object v4, v4, Lcom/apple/android/music/player/e$a;->b:Ljava/lang/String;

    .line 53
    .line 54
    const-string v9, ")   New: "

    .line 55
    .line 56
    invoke-static {v7, v4, v9, v3, v10}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v4, ")"

    .line 63
    .line 64
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-static {v6, v4, v5}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    sput-object v5, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 75
    .line 76
    :cond_2
    const/4 v4, 0x0

    .line 77
    iget-object v6, v0, Lz3/y;->J:Landroid/os/Bundle;

    .line 78
    .line 79
    if-eqz v6, :cond_3

    .line 80
    .line 81
    const-string v7, "com.apple.android.music.playback.metadata.IS_LIBRARY_ITEM"

    .line 82
    .line 83
    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    move v7, v4

    .line 89
    :goto_1
    invoke-static {}, Lja/u0;->c()Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    const/4 v9, 0x3

    .line 94
    const/4 v10, 0x1

    .line 95
    if-eqz v8, :cond_8

    .line 96
    .line 97
    if-eqz v7, :cond_8

    .line 98
    .line 99
    instance-of v7, v2, Lcom/apple/android/music/model/Song;

    .line 100
    .line 101
    if-eqz v7, :cond_8

    .line 102
    .line 103
    move-object v14, v2

    .line 104
    check-cast v14, Lcom/apple/android/music/model/Song;

    .line 105
    .line 106
    invoke-virtual {v14}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    if-eqz v7, :cond_4

    .line 111
    .line 112
    invoke-interface {v7}, Ljava/util/Map;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-eqz v7, :cond_8

    .line 117
    .line 118
    :cond_4
    sget-object v12, Lcom/apple/android/music/player/w0;->a:Lcom/apple/android/music/player/w0;

    .line 119
    .line 120
    sget-object v7, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 121
    .line 122
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 123
    .line 124
    .line 125
    new-instance v15, LSa/v;

    .line 126
    .line 127
    invoke-direct {v15, v3, v1, v0}, LSa/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    sget-object v7, Lcom/apple/android/music/player/w0;->c:Landroid/util/LruCache;

    .line 138
    .line 139
    invoke-virtual {v7, v13}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    check-cast v8, Lcom/apple/android/music/player/w0$a;

    .line 144
    .line 145
    if-eqz v8, :cond_6

    .line 146
    .line 147
    iget-boolean v11, v8, Lcom/apple/android/music/player/w0$a;->b:Z

    .line 148
    .line 149
    if-eqz v11, :cond_5

    .line 150
    .line 151
    move-object v7, v5

    .line 152
    goto :goto_2

    .line 153
    :cond_5
    iget-object v4, v8, Lcom/apple/android/music/player/w0$a;->a:Ljava/util/Map;

    .line 154
    .line 155
    invoke-static {v14, v4}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->applyEditorialVideo(Lcom/apple/android/music/model/Song;Ljava/util/Map;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7}, Landroid/util/LruCache;->size()I

    .line 162
    .line 163
    .line 164
    invoke-virtual {v14}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-object v7, v5

    .line 172
    move v4, v10

    .line 173
    goto :goto_2

    .line 174
    :cond_6
    new-instance v8, Lcom/apple/android/music/player/w0$a;

    .line 175
    .line 176
    invoke-direct {v8, v10}, Lcom/apple/android/music/player/w0$a;-><init>(Z)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v7, v13, v8}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    sget-object v7, LNj/Y;->a:LXj/c;

    .line 183
    .line 184
    sget-object v7, LXj/b;->b:LXj/b;

    .line 185
    .line 186
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    invoke-virtual {v7, v8}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-static {v7}, LNj/H;->a(Lei/e;)LUj/d;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    new-instance v11, Lcom/apple/android/music/player/y0;

    .line 199
    .line 200
    const/16 v16, 0x0

    .line 201
    .line 202
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/player/y0;-><init>(Lcom/apple/android/music/player/w0;Ljava/lang/String;Lcom/apple/android/music/model/Song;LSa/v;Lkotlin/coroutines/Continuation;)V

    .line 203
    .line 204
    .line 205
    invoke-static {v7, v5, v5, v11, v9}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    new-instance v11, LBa/W;

    .line 210
    .line 211
    const/4 v12, 0x6

    .line 212
    invoke-direct {v11, v13, v12, v14}, LBa/W;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v8, v11}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 216
    .line 217
    .line 218
    :goto_2
    if-eqz v4, :cond_7

    .line 219
    .line 220
    sput-object v5, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 221
    .line 222
    goto :goto_3

    .line 223
    :cond_7
    if-eqz v7, :cond_8

    .line 224
    .line 225
    new-instance v4, Lcom/apple/android/music/player/e$a;

    .line 226
    .line 227
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    invoke-direct {v4, v3, v8, v7}, Lcom/apple/android/music/player/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;LUj/d;)V

    .line 235
    .line 236
    .line 237
    sput-object v4, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 238
    .line 239
    :cond_8
    :goto_3
    sget-object v4, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 240
    .line 241
    if-eqz v4, :cond_a

    .line 242
    .line 243
    if-eqz v3, :cond_9

    .line 244
    .line 245
    sget-object v6, Lcom/apple/android/music/player/w0;->a:Lcom/apple/android/music/player/w0;

    .line 246
    .line 247
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    new-instance v7, Lcom/apple/android/music/player/c;

    .line 251
    .line 252
    invoke-direct {v7, v3, v0, v2}, Lcom/apple/android/music/player/c;-><init>(Ljava/lang/String;Lz3/y;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    iget-object v0, v4, Lcom/apple/android/music/player/e$a;->c:LUj/d;

    .line 259
    .line 260
    new-instance v2, Lcom/apple/android/music/player/x0;

    .line 261
    .line 262
    invoke-direct {v2, v7, v5}, Lcom/apple/android/music/player/x0;-><init>(Lcom/apple/android/music/player/c;Lkotlin/coroutines/Continuation;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v0, v5, v5, v2, v9}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    new-instance v2, Lb0/A;

    .line 270
    .line 271
    invoke-direct {v2, v1}, Lb0/A;-><init>(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 275
    .line 276
    .line 277
    :cond_9
    return-void

    .line 278
    :cond_a
    instance-of v1, v2, Lcom/apple/android/music/model/Song;

    .line 279
    .line 280
    if-eqz v1, :cond_b

    .line 281
    .line 282
    move-object v5, v2

    .line 283
    check-cast v5, Lcom/apple/android/music/model/Song;

    .line 284
    .line 285
    :cond_b
    if-eqz v5, :cond_d

    .line 286
    .line 287
    invoke-virtual {v5}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    if-eqz v1, :cond_d

    .line 292
    .line 293
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    xor-int/2addr v1, v10

    .line 298
    if-ne v1, v10, :cond_d

    .line 299
    .line 300
    check-cast v2, Lcom/apple/android/music/model/Song;

    .line 301
    .line 302
    invoke-virtual {v2}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    invoke-static {v1}, Lcom/apple/android/music/playback/util/SerializationUtils;->serializeStringObjectMap(Ljava/util/Map;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-virtual {v0}, Lz3/y;->a()Lz3/y$a;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    new-instance v2, Landroid/os/Bundle;

    .line 315
    .line 316
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 317
    .line 318
    .line 319
    if-nez v6, :cond_c

    .line 320
    .line 321
    new-instance v6, Landroid/os/Bundle;

    .line 322
    .line 323
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 324
    .line 325
    .line 326
    :cond_c
    invoke-virtual {v2, v6}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 327
    .line 328
    .line 329
    const-string v3, "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"

    .line 330
    .line 331
    invoke-virtual {v2, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    iput-object v2, v0, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 335
    .line 336
    new-instance v1, Lz3/y;

    .line 337
    .line 338
    invoke-direct {v1, v0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 339
    .line 340
    .line 341
    move-object v0, v1

    .line 342
    :cond_d
    move-object/from16 v1, p0

    .line 343
    .line 344
    invoke-virtual {v1, v0}, Lcom/apple/android/music/player/e;->D(Lz3/y;)V

    .line 345
    .line 346
    .line 347
    return-void
.end method

.method public final onPlayWhenReadyChanged(ZI)V
    .locals 9

    .line 1
    :goto_0
    sget-object p0, Lcom/apple/android/music/player/e;->f:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/player/a;

    .line 9
    .line 10
    iget-boolean v2, v1, Lcom/apple/android/music/player/a;->b:Z

    .line 11
    .line 12
    if-eq v2, p1, :cond_0

    .line 13
    .line 14
    const-string v2, "<this>"

    .line 15
    .line 16
    sget-object v3, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 17
    .line 18
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const/16 v8, 0x3d

    .line 27
    .line 28
    move v3, p1

    .line 29
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/player/a;->a(Lcom/apple/android/music/player/a;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;I)Lcom/apple/android/music/player/a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    move v3, p1

    .line 35
    :goto_1
    invoke-virtual {p0, v0, v1}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lz3/F$c;

    .line 58
    .line 59
    invoke-interface {p1, v3, p2}, Lz3/F$c;->onPlayWhenReadyChanged(ZI)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_1
    return-void

    .line 64
    :cond_2
    move p1, v3

    .line 65
    goto :goto_0
.end method

.method public final onPlaybackStateChanged(I)V
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lz3/F$c;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lz3/F$c;->onPlaybackStateChanged(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 1

    .line 1
    const-string p0, "error"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lz3/F$c;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lz3/F$c;->onPlayerError(Lz3/D;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public final onRepeatModeChanged(I)V
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lz3/F$c;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lz3/F$c;->onRepeatModeChanged(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public final onShuffleModeEnabledChanged(Z)V
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lz3/F$c;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lz3/F$c;->onShuffleModeEnabledChanged(Z)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public final onTimelineChanged(Lz3/M;I)V
    .locals 1

    .line 1
    const-string p0, "timeline"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lz3/F$c;

    .line 23
    .line 24
    invoke-interface {v0, p1, p2}, Lz3/F$c;->onTimelineChanged(Lz3/M;I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 1

    .line 1
    const-string p0, "videoSize"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/player/e;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lz3/F$c;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lz3/F$c;->onVideoSizeChanged(Lz3/W;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public final u(LJ4/B;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string p0, "controller"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "extras"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p2, p0, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget-object v1, Lcom/apple/android/music/player/e;->h:LQj/y0;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v1, v2, p0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    const-string p0, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"

    .line 32
    .line 33
    invoke-virtual {p2, p0, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object v0, Lcom/apple/android/music/player/e;->j:LQj/y0;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v2, p0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    sget-object p0, Lcom/apple/android/music/player/e;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, LJ4/B$a;

    .line 66
    .line 67
    invoke-interface {v0, p1, p2}, LJ4/B$a;->u(LJ4/B;Landroid/os/Bundle;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    return-void
.end method
