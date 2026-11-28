.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq8/J3;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic c:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lcom/google/android/flexbox/FlexboxLayout;Lq8/J3;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;->a:Lq8/J3;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;->c:Ljava/lang/Integer;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;->a:Lq8/J3;

    .line 2
    .line 3
    iget-object v1, v0, Lq8/J3;->b0:Lcom/google/android/flexbox/FlexboxLayout;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexLines()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, v0, Lq8/J3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    .line 15
    iget-object v3, v0, Lq8/J3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    const/16 v5, 0x8

    .line 19
    .line 20
    if-ne v1, v4, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getContext$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Le/i;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;->c:Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-static {v1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->h(Landroid/content/Context;Ljava/lang/Integer;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    iget-object p0, v0, Lq8/J3;->w0:Ljava/lang/String;

    .line 37
    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p0, 0x0

    .line 48
    invoke-virtual {v3, p0}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    if-eqz v2, :cond_3

    .line 52
    .line 53
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    :goto_0
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 67
    .line 68
    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    :cond_3
    return-void
.end method
