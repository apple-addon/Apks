.class public final synthetic LD9/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LJ4/i4$f;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD9/m;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LD9/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, LD9/m;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "RemoveOfflineAvailableMLAction clearItemDownloadState threw for entity with type "

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LD9/m;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LM6/d;

    .line 20
    .line 21
    invoke-virtual {p0}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p0, ": "

    .line 29
    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    iget-object p1, v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 45
    .line 46
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->q(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LJ4/b2;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iget-object v0, p1, LJ4/b2;->H:LJ4/A1$b$b;

    .line 8
    .line 9
    iget-object v1, p1, LJ4/b2;->G:LJ4/A1$b;

    .line 10
    .line 11
    iget-object v2, p0, LD9/m;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Ljava/lang/String;

    .line 14
    .line 15
    iget-object p0, p0, LD9/m;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, LJ4/A1$a;

    .line 18
    .line 19
    invoke-interface {v0, p0, v1, p3, v2}, LJ4/A1$b$b;->r(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/q;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance p3, LJ4/Y1;

    .line 24
    .line 25
    invoke-direct {p3, p1, p0, p2}, LJ4/Y1;-><init>(LJ4/b2;LZf/q;LJ4/q2$e;)V

    .line 26
    .line 27
    .line 28
    new-instance p2, LJ4/U1;

    .line 29
    .line 30
    invoke-direct {p2, p1}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p0, p3, p2}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    iget-object v0, p0, LD9/m;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 8
    .line 9
    iget-object p0, p0, LD9/m;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p0, v0, p1, p2, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->g(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
