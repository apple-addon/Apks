.class public final synthetic Lcom/apple/android/music/player/fragment/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/m;

.field public final synthetic b:Lq8/w0;

.field public final synthetic c:Lcom/apple/android/music/player/PlayerTransitionImageView;

.field public final synthetic d:Lcom/apple/android/music/model/PlaybackItem;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/m;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/f;->a:Lcom/apple/android/music/player/fragment/m;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/f;->b:Lq8/w0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/f;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/f;->d:Lcom/apple/android/music/model/PlaybackItem;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Landroid/util/Pair;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/f;->a:Lcom/apple/android/music/player/fragment/m;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Ljava/lang/Long;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    invoke-interface {v3}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    cmp-long v1, v1, v3

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v1, p1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    const/4 v6, 0x0

    .line 34
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/f;->b:Lq8/w0;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/f;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/f;->d:Lcom/apple/android/music/model/PlaybackItem;

    .line 39
    .line 40
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/g1;->i(Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;ZLcom/apple/android/music/player/fragment/I0;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x0

    .line 52
    iput-object p0, v0, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 53
    .line 54
    return-void
.end method
