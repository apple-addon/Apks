.class public final Lcom/apple/android/music/profiles/ArtistEpoxyController$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/ArtistEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/h0<",
        "Lcom/apple/android/music/g0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$e;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/g0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p2, p1

    .line 10
    :goto_0
    instance-of p5, p2, Lq8/y6;

    .line 11
    .line 12
    if-eqz p5, :cond_1

    .line 13
    .line 14
    move-object p1, p2

    .line 15
    check-cast p1, Lq8/y6;

    .line 16
    .line 17
    :cond_1
    if-eqz p1, :cond_5

    .line 18
    .line 19
    iget-object p2, p1, Lq8/y6;->f0:Landroid/view/TextureView;

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget-object p1, p1, Lq8/y6;->i0:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz p1, :cond_5

    .line 28
    .line 29
    instance-of p1, p2, LY7/d;

    .line 30
    .line 31
    if-eqz p1, :cond_5

    .line 32
    .line 33
    iget-boolean p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$e;->a:Z

    .line 34
    .line 35
    if-nez p0, :cond_5

    .line 36
    .line 37
    const/high16 p0, 0x42c80000    # 100.0f

    .line 38
    .line 39
    cmpl-float p0, p4, p0

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    if-gez p0, :cond_2

    .line 43
    .line 44
    cmpg-float p0, p4, p1

    .line 45
    .line 46
    if-nez p0, :cond_3

    .line 47
    .line 48
    :cond_2
    invoke-static {}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-object p0, p2

    .line 52
    check-cast p0, LY7/d;

    .line 53
    .line 54
    invoke-virtual {p0}, LY7/d;->c()Z

    .line 55
    .line 56
    .line 57
    :cond_3
    cmpl-float p0, p3, p1

    .line 58
    .line 59
    if-lez p0, :cond_4

    .line 60
    .line 61
    move-object p0, p2

    .line 62
    check-cast p0, LY7/d;

    .line 63
    .line 64
    invoke-virtual {p0}, LY7/d;->c()Z

    .line 65
    .line 66
    .line 67
    move-result p4

    .line 68
    if-nez p4, :cond_4

    .line 69
    .line 70
    invoke-static {}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, LY7/d;->b()V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_4
    cmpg-float p0, p3, p1

    .line 78
    .line 79
    if-gtz p0, :cond_5

    .line 80
    .line 81
    check-cast p2, LY7/d;

    .line 82
    .line 83
    invoke-virtual {p2}, LY7/d;->c()Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_5

    .line 88
    .line 89
    invoke-static {}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2}, LY7/d;->a()V

    .line 93
    .line 94
    .line 95
    :cond_5
    return-void
.end method
