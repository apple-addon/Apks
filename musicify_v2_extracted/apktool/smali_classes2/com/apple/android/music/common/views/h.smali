.class public final Lcom/apple/android/music/common/views/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# instance fields
.field public final synthetic a:LJ4/x;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(LJ4/x;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/h;->a:LJ4/x;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/h;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 1

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/views/h;->a:LJ4/x;

    .line 7
    .line 8
    invoke-virtual {p1}, LJ4/B;->c()Lz3/w;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p1, Lz3/w;->a:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/common/views/h;->b:LNj/l;

    .line 22
    .line 23
    invoke-virtual {p0}, LNj/l;->isActive()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method
