.class public final synthetic LA6/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/c;
.implements LC3/w$a;
.implements Lcom/airbnb/epoxy/i0;
.implements LVe/g;
.implements LDh/e;
.implements Lzh/e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA6/c;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p1, p0, LA6/c;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p0, p0, LA6/c;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/video/VideoDetailFragment;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/video/VideoDetailFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onResponseError(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 4
    .line 5
    iget-object p0, p0, LA6/c;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->t:LXh/b;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public d(LIh/e$b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LA6/c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ls8/g;

    .line 4
    .line 5
    iput-object p1, p0, Ls8/g;->c:LIh/e$b;

    .line 6
    .line 7
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/s1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    iget-object p0, p0, LA6/c;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LX8/m0;

    .line 9
    .line 10
    if-ne p3, p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LA6/c;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->S:Lz3/y;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaylistMetadataChanged(Lz3/y;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    iget-object p0, p0, LA6/c;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LBa/g;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LBa/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
