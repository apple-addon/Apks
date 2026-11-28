.class public final Lja/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lja/l$a;
    }
.end annotation


# static fields
.field public static final a:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ljava/lang/String;

.field public static final c:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lja/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lja/l$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "key_close_caption_language"

    .line 2
    .line 3
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lja/l;->a:LO2/e$a;

    .line 8
    .line 9
    const-string v0, "disabled"

    .line 10
    .line 11
    sput-object v0, Lja/l;->b:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "key_previous_close_caption_language"

    .line 14
    .line 15
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lja/l;->c:LO2/e$a;

    .line 20
    .line 21
    const-string v0, "key_closed_caption_track_type"

    .line 22
    .line 23
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lja/l;->d:LO2/e$a;

    .line 28
    .line 29
    const-string v0, "key_closed_caption_role_flags"

    .line 30
    .line 31
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lja/l;->e:LO2/e$a;

    .line 36
    .line 37
    const-string v0, "key_previous_closed_caption_track_type"

    .line 38
    .line 39
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lja/l;->f:LO2/e$a;

    .line 44
    .line 45
    const-string v0, "key_previous_closed_caption_role_flags"

    .line 46
    .line 47
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lja/l;->g:LO2/e$a;

    .line 52
    .line 53
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lja/l;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 60
    .line 61
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    sput-object v0, Lja/l;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 67
    .line 68
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lja/l;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 74
    .line 75
    return-void
.end method

.method public static a()LQj/b0;
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {}, Lja/l;->b()Lja/E0;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Lja/l;->a:LO2/e$a;

    .line 7
    .line 8
    sget-object v3, Lja/l;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2, v3}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {}, Lja/l;->b()Lja/E0;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x4

    .line 19
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    sget-object v5, Lja/l;->d:LO2/e$a;

    .line 24
    .line 25
    invoke-virtual {v2, v5, v4}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {}, Lja/l;->b()Lja/E0;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    sget-object v7, Lja/l;->e:LO2/e$a;

    .line 39
    .line 40
    invoke-virtual {v4, v7, v6}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    new-instance v6, Lja/n;

    .line 45
    .line 46
    const/4 v7, 0x0

    .line 47
    invoke-direct {v6, v3, v7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    const/4 v3, 0x3

    .line 51
    new-array v3, v3, [LQj/g;

    .line 52
    .line 53
    aput-object v1, v3, v5

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    aput-object v2, v3, v1

    .line 57
    .line 58
    aput-object v4, v3, v0

    .line 59
    .line 60
    new-instance v1, LQj/d0;

    .line 61
    .line 62
    invoke-direct {v1, v3, v6}, LQj/d0;-><init>([LQj/g;Loi/r;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v2, Lja/o;

    .line 70
    .line 71
    invoke-direct {v2, v0, v7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    new-instance v0, LQj/b0;

    .line 75
    .line 76
    invoke-direct {v0, v1, v2}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method public static b()Lja/E0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static final c(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    if-eqz p0, :cond_1

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    move-object v2, p0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move-object v2, v0

    .line 17
    :goto_1
    sget-object v3, Lja/l;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    new-instance v4, Lja/l$a;

    .line 20
    .line 21
    invoke-direct {v4, v2}, Lja/l$a;-><init>(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object v3, Lja/l;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 28
    .line 29
    if-nez p0, :cond_2

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    const/4 v4, 0x0

    .line 34
    :goto_2
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    if-nez p0, :cond_3

    .line 42
    .line 43
    invoke-static {}, Lja/l;->b()Lja/E0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    new-instance v1, Lja/l$b;

    .line 48
    .line 49
    const/4 v2, 0x2

    .line 50
    invoke-direct {v1, v2, v0}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1}, Lja/E0;->b(Loi/p;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    sget-object v3, Lja/l;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 58
    .line 59
    new-instance v4, Lja/l$a;

    .line 60
    .line 61
    invoke-direct {v4, v2}, Lja/l$a;-><init>(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lja/l;->b()Lja/E0;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    new-instance v3, Lja/l$c;

    .line 72
    .line 73
    invoke-direct {v3, v1, p0, v0}, Lja/l$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;Lkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v3}, Lja/E0;->b(Loi/p;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
