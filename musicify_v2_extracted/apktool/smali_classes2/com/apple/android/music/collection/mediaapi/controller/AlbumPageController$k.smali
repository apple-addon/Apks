.class public final Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal(Lcom/apple/android/music/mediaapi/models/Album;)Lcom/airbnb/epoxy/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq8/J3;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

.field public final synthetic c:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lcom/google/android/flexbox/FlexboxLayout;Lq8/J3;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;->a:Lq8/J3;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;->b:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;->c:Ljava/lang/Integer;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;->a:Lq8/J3;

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
    const/4 v2, 0x1

    .line 14
    iget-object v3, v0, Lq8/J3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 15
    .line 16
    iget-object v4, v0, Lq8/J3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 17
    .line 18
    if-ne v1, v2, :cond_2

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;->b:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 21
    .line 22
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getContext$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Le/i;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;->c:Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-static {v1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->h(Landroid/content/Context;Ljava/lang/Integer;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    iget-object p0, v0, Lq8/J3;->w0:Ljava/lang/String;

    .line 35
    .line 36
    const/16 v0, 0x8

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
    invoke-virtual {v4, p0}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    :goto_0
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    const/4 p0, 0x4

    .line 67
    invoke-virtual {v4, p0}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    invoke-virtual {v3, p0}, Landroid/view/View;->setVisibility(I)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return-void
.end method
