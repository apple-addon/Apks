.class public final synthetic LX8/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/common/t0;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LX8/Y;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, LX8/Y;->b:Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    iput p1, p0, LX8/Y;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LX8/Y;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LX8/Y;->b:Lcom/apple/android/music/common/t0;

    .line 13
    .line 14
    iget p0, p0, LX8/Y;->c:I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, v0, p1, p0, v2}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method
