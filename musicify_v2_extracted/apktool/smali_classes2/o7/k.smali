.class public final synthetic Lo7/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Album;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/k;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/k;->b:Lcom/apple/android/music/mediaapi/models/Album;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/k;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 2
    .line 3
    iget-object p0, p0, Lo7/k;->b:Lcom/apple/android/music/mediaapi/models/Album;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->j(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
