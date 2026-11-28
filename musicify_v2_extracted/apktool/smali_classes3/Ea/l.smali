.class public final synthetic LEa/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LEa/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LEa/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LEa/l;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, LEa/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p1, p0, LEa/l;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, LM6/d;

    .line 27
    .line 28
    invoke-virtual {v0}, LM6/d;->d()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p0, p0, LEa/l;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Ljava/util/concurrent/CountDownLatch;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_0
    check-cast p1, Ljava/util/Map;

    .line 41
    .line 42
    iget-object v0, p0, LEa/l;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 51
    .line 52
    iget-object p0, p0, LEa/l;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, LEa/b$b;

    .line 55
    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    if-eqz p0, :cond_2

    .line 59
    .line 60
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 65
    .line 66
    invoke-interface {p0, p1}, LEa/b$b;->a(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    sget-object p1, LEa/b;->a:LEa/b;

    .line 71
    .line 72
    sget-object v0, LEa/b;->c:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {v0, p0}, LEa/b;->k(Ljava/lang/String;LEa/b$b;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    :goto_1
    return-void

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    iget v0, p0, LEa/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/v1;

    .line 7
    .line 8
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 9
    .line 10
    iget-object v0, p0, LEa/l;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 13
    .line 14
    iget-object p0, p0, LEa/l;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->i(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/C1;

    .line 23
    .line 24
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 25
    .line 26
    iget-object v0, p0, LEa/l;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 29
    .line 30
    iget-object p0, p0, LEa/l;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->E(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
