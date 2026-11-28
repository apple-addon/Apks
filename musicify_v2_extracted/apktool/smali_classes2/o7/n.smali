.class public final synthetic Lo7/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;
.implements LVe/b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/io/Serializable;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lo7/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p1, p0, Lo7/n;->b:Ljava/io/Serializable;

    .line 4
    .line 5
    iput-object p3, p0, Lo7/n;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public c(LVe/k;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p1}, LVe/k;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lo7/n;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LVe/l;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, LVe/k;->k()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v1, p0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v1, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p1, p0, Lo7/n;->b:Ljava/io/Serializable;

    .line 34
    .line 35
    check-cast p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    iget-object p0, p0, Lo7/n;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, LVe/a;

    .line 47
    .line 48
    invoke-virtual {p0}, LVe/a;->a()V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 52
    invoke-static {p0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lcom/apple/android/music/p;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, Lo7/n;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 11
    .line 12
    iget-object p1, p0, Lo7/n;->c:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v2, p1

    .line 15
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 16
    .line 17
    iget-object p0, p0, Lo7/n;->b:Ljava/io/Serializable;

    .line 18
    .line 19
    move-object v1, p0

    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    move v5, p3

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->e(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
