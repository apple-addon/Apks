.class public final synthetic Lcom/apple/android/music/player/fragment/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/m;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lq8/w0;

.field public final synthetic d:Lcom/apple/android/music/player/PlayerTransitionImageView;

.field public final synthetic e:Lcom/apple/android/music/model/PlaybackItem;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/m;Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/g;->a:Lcom/apple/android/music/player/fragment/m;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/g;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/g;->c:Lq8/w0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/g;->d:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/fragment/g;->e:Lcom/apple/android/music/model/PlaybackItem;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/g;->a:Lcom/apple/android/music/player/fragment/m;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/g;->b:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/g;->c:Lq8/w0;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/g;->d:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 18
    .line 19
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/g;->e:Lcom/apple/android/music/model/PlaybackItem;

    .line 20
    .line 21
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/g1;->i(Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;ZLcom/apple/android/music/player/fragment/I0;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x0

    .line 33
    iput-object p0, v0, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 34
    .line 35
    return-void
.end method
