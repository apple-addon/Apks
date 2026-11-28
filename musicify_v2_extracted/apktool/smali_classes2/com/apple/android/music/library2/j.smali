.class public final synthetic Lcom/apple/android/music/library2/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;
.implements Landroidx/fragment/app/M;
.implements Lzh/p;
.implements Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library2/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library2/j;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljava/util/concurrent/Semaphore;

    .line 8
    .line 9
    invoke-static {v0, p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;->L([ILjava/util/concurrent/Semaphore;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "s"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x2bb7f18b

    .line 13
    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string v0, "result_emojikeyboard"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    const-string p1, "emoji"

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Lcom/apple/android/music/library2/j;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/library2/j;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 39
    .line 40
    invoke-virtual {p2, p0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->W1(Lcom/apple/android/music/player/viewmodel/EmojiBar;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/f0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/library2/j;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library2/j;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/f0;

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->k(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/f0;Lcom/apple/android/music/f0;Lcom/airbnb/epoxy/l$a;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public subscribe(Lzh/n;)V
    .locals 4

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lkb/k;

    .line 10
    .line 11
    check-cast p1, LMh/a$a;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/library2/j;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/library2/j;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-direct {v1, v2, p0, p1, v3}, Lkb/k;-><init>(Ljava/util/Collection;Ljava/lang/String;LMh/a$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x3

    .line 26
    invoke-static {v0, v3, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance v0, Lkb/i;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lkb/i;-><init>(LNj/J0;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, LMh/a$a;->b(LDh/d;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
