.class public final synthetic LM5/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT1/c$c;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/io/Serializable;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p2, p0, LM5/o;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p1, p0, LM5/o;->b:Ljava/io/Serializable;

    .line 4
    .line 5
    iput-object p3, p0, LM5/o;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public g(LT1/c$a;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LF6/f;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v0, v2}, LF6/f;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, LM5/h;->INSTANCE:LM5/h;

    .line 14
    .line 15
    iget-object v3, p1, LT1/c$a;->c:LT1/f;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v3, v1, v2}, LT1/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance v1, LJ4/N1;

    .line 23
    .line 24
    iget-object v2, p0, LM5/o;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Loi/a;

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    invoke-direct {v1, v0, p1, v2, v3}, LJ4/N1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LM5/o;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, LV5/a;

    .line 35
    .line 36
    check-cast p1, Landroidx/work/impl/utils/m;

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroidx/work/impl/utils/m;->execute(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, LM5/o;->b:Ljava/io/Serializable;

    .line 42
    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    return-object p0
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lcom/apple/android/music/L;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, LM5/o;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 11
    .line 12
    iget-object p1, p0, LM5/o;->b:Ljava/io/Serializable;

    .line 13
    .line 14
    move-object v1, p1

    .line 15
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 16
    .line 17
    iget-object p0, p0, LM5/o;->c:Ljava/lang/Object;

    .line 18
    .line 19
    move-object v2, p0

    .line 20
    check-cast v2, Ljava/lang/Integer;

    .line 21
    .line 22
    move v5, p3

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->L(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
