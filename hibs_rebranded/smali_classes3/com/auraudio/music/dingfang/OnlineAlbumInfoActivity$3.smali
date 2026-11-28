.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->updateInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 25
    .line 26
    invoke-static {v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ImageView;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 31
    .line 32
    iget-object v3, v3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mDisplayOptions:LS7/c;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2, v3}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
