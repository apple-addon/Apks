.class public final synthetic Lcom/apple/android/music/common/actionsheet/c;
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
    iput p2, p0, Lcom/apple/android/music/common/actionsheet/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/c;->c:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/actionsheet/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/c;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/c;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 13
    .line 14
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->y(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/c;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/c;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 25
    .line 26
    invoke-static {p1, p0}, Lcom/apple/android/music/metrics/b;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p1, p0, v0}, LF9/o;->y(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
