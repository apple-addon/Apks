.class Lcom/auraudio/music/tools/AudioOption$27;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->updatePlayListName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;LP6/A;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$editDialog:LP6/A;

.field final synthetic val$editText:Landroid/widget/EditText;

.field final synthetic val$list:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;LP6/A;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$editText:Landroid/widget/EditText;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$list:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$editDialog:LP6/A;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$mDialog:LP6/A;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$editText:Landroid/widget/EditText;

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
    if-eqz p1, :cond_2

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
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$context:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$list:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->rename(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$list:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 51
    .line 52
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
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$editDialog:LP6/A;

    .line 63
    .line 64
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$mDialog:LP6/A;

    .line 68
    .line 69
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$27;->val$context:Landroid/content/Context;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const v1, 0x7f130338

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
