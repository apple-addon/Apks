.class public final synthetic Lc7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc7/b;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lc7/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, Lc7/b;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget v0, p0, Lc7/b;->c:I

    .line 2
    .line 3
    iget-object v1, p0, Lc7/b;->a:Lcom/apple/android/music/common/S0;

    .line 4
    .line 5
    iget-object p0, p0, Lc7/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/applecurator/AppleCuratorEpoxyController;->b(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
