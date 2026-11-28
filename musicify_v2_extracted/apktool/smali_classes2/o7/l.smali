.class public final synthetic Lo7/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lo7/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lo7/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lo7/l;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lo7/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lo7/l;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iget-object p0, p0, Lo7/l;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Landroid/content/Context;

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-static {p0, p1, v0, v1}, Lcom/apple/android/music/download/controller/a;->d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Lo7/l;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 24
    .line 25
    iget-object p0, p0, Lo7/l;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 28
    .line 29
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->H(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
