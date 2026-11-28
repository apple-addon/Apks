.class public final LZc/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object v0, p0, LZc/c;->a:Ljava/lang/Object;

    .line 4
    new-instance v0, LF/a;

    invoke-direct {v0}, LF/a;-><init>()V

    iput-object v0, p0, LZc/c;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/player/fragment/B;Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZc/c;->a:Ljava/lang/Object;

    iput-object p2, p0, LZc/c;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, LZc/c;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lcom/apple/android/music/player/fragment/B;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->t:LXh/b;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    sget-object v1, LWh/a;->c:LOh/f;

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1, v0}, Lzh/i;->d(Lzh/k;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object p0, p0, LZc/c;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->F0:LAh/a;

    .line 39
    .line 40
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 41
    .line 42
    .line 43
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    return-object p0
.end method
