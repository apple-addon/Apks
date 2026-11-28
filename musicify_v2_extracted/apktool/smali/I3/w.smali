.class public final synthetic LI3/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/f$a;
.implements LDh/g;
.implements LDh/e;
.implements LVe/f;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p0, p0, LI3/w;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    const/16 v1, 0xa

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1, p2}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    invoke-virtual {p0, v0, v1, p2}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    new-instance p2, LI3/E;

    .line 30
    .line 31
    invoke-direct {p2, p1}, LI3/E;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 35
    .line 36
    const/16 p1, 0x15

    .line 37
    .line 38
    invoke-virtual {p0, p1, p2}, LC3/w;->f(ILC3/w$a;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "svQueryResults"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LI3/w;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->n0:Z

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->m0:Z

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 26
    .line 27
    :cond_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->d2(Lcom/apple/android/medialibrary/results/l;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LI3/w;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LI3/w;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->v(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/lang/Boolean;)Lzh/j;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/N$b;

    .line 18
    .line 19
    iget-object p0, p0, LI3/w;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v0, p1, Lcom/apple/android/music/common/N$b;->a:Lcom/apple/android/music/common/O;

    .line 27
    .line 28
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/N;->v(Lcom/apple/android/music/common/O;Lcom/apple/android/music/common/N$a;)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/utils/y;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
