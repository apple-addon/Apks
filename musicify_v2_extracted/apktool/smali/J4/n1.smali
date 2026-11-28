.class public final synthetic LJ4/n1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LPd/b$a;
.implements LDh/e;
.implements LVe/g;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/n1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/n1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LDh/e;

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->c(LDh/e;Lcom/apple/android/medialibrary/results/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public d()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/n1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LOd/d;

    .line 4
    .line 5
    invoke-interface {p0}, LOd/d;->e()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/n1;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/o1$c;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 8
    .line 9
    iget-boolean p0, p0, LJ4/m4;->i:Z

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lz3/F$c;->onShuffleModeEnabledChanged(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/n1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LS/o1;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LS/o1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method
