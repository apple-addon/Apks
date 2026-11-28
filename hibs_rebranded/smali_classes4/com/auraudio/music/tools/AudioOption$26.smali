.class Lcom/auraudio/music/tools/AudioOption$26;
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
.field final synthetic val$editDialog:LP6/A;

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(LP6/A;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$26;->val$editDialog:LP6/A;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$26;->val$mDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$26;->val$editDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$26;->val$mDialog:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
