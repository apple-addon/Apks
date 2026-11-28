.class Lcom/auraudio/music/tools/AudioOption$19;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->createPlaylistDialogShow(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$editText:Landroid/widget/EditText;

.field final synthetic val$mAddToPlaylistOfCreate:Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$editText:Landroid/widget/EditText;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$mAddToPlaylistOfCreate:Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$mDialog:LP6/A;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$editText:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_3

    .line 12
    .line 13
    const-string v0, ""

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$context:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f130634

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$mAddToPlaylistOfCreate:Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/AudioOption$AddToPlaylistOfCreate;->createSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->save()V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->getInstance()Lcom/auraudio/music/tools/AudioOption;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AudioOption;->notifyUpdateView()V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v0, LH4/D;

    .line 67
    .line 68
    sget-object v1, LH4/D;->e:Ljava/lang/String;

    .line 69
    .line 70
    const/4 v2, 0x3

    .line 71
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$context:Landroid/content/Context;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOption;->access$200(Landroid/content/Context;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$mDialog:LP6/A;

    .line 83
    .line 84
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$19;->val$context:Landroid/content/Context;

    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const v1, 0x7f130338

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method
