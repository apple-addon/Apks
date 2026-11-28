.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/h0<",
        "Lcom/apple/android/music/K;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/K;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, p0

    .line 10
    :goto_0
    instance-of p2, p1, Lq8/J3;

    .line 11
    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    move-object p0, p1

    .line 15
    check-cast p0, Lq8/J3;

    .line 16
    .line 17
    :cond_1
    if-eqz p0, :cond_5

    .line 18
    .line 19
    iget-object p1, p0, Lq8/J3;->p0:Landroid/view/TextureView;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object p0, p0, Lq8/J3;->s0:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz p0, :cond_5

    .line 28
    .line 29
    instance-of p0, p1, LY7/d;

    .line 30
    .line 31
    if-eqz p0, :cond_5

    .line 32
    .line 33
    const/high16 p0, 0x42c80000    # 100.0f

    .line 34
    .line 35
    cmpl-float p0, p4, p0

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    if-gez p0, :cond_2

    .line 39
    .line 40
    cmpg-float p0, p4, p2

    .line 41
    .line 42
    if-nez p0, :cond_3

    .line 43
    .line 44
    :cond_2
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-object p0, p1

    .line 48
    check-cast p0, LY7/d;

    .line 49
    .line 50
    invoke-virtual {p0}, LY7/d;->c()Z

    .line 51
    .line 52
    .line 53
    :cond_3
    cmpl-float p0, p3, p2

    .line 54
    .line 55
    if-lez p0, :cond_4

    .line 56
    .line 57
    move-object p0, p1

    .line 58
    check-cast p0, LY7/d;

    .line 59
    .line 60
    invoke-virtual {p0}, LY7/d;->c()Z

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    if-nez p4, :cond_4

    .line 65
    .line 66
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, LY7/d;->b()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_4
    cmpg-float p0, p3, p2

    .line 74
    .line 75
    if-gtz p0, :cond_5

    .line 76
    .line 77
    check-cast p1, LY7/d;

    .line 78
    .line 79
    invoke-virtual {p1}, LY7/d;->c()Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_5

    .line 84
    .line 85
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, LY7/d;->a()V

    .line 89
    .line 90
    .line 91
    :cond_5
    return-void
.end method
