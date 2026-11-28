.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->addOrRemoveCollection()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

.field final synthetic val$tips:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->val$tips:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->val$tips:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "\u5931\u8d25"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onSuccess(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$800(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$900(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ImageButton;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const v0, 0x7f0801ce

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->val$tips:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 32
    .line 33
    invoke-static {p1, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$802(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;I)I

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$800(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ne v0, v1, :cond_1

    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$900(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ImageButton;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const v0, 0x7f0801ca

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->val$tips:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$802(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;I)I

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 74
    .line 75
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;->val$tips:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v1, "\u5931\u8d25"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :goto_0
    return-void
.end method
