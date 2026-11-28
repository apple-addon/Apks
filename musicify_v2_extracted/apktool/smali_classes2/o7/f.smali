.class public final synthetic Lo7/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/f;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    iput p2, p0, Lo7/f;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/f;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 2
    .line 3
    iget p0, p0, Lo7/f;->b:I

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->A(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;ILandroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
