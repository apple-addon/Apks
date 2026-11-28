.class Lcom/auraudio/music/helpers/SortAllAudioHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SortAllAudioHelper;->startSortAllAudio(Landroid/app/Activity;ILcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$size:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SortAllAudioHelper;Landroid/app/Activity;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->val$activity:Landroid/app/Activity;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->val$size:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onSortCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$3;-><init>(Lcom/auraudio/music/helpers/SortAllAudioHelper$1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$100(Lcom/auraudio/music/helpers/SortAllAudioHelper;)Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$100(Lcom/auraudio/music/helpers/SortAllAudioHelper;)Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;->onSortCompleted()V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 v0, 0x1

    .line 29
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$002(Z)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onSortStart()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$002(Z)Z

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$100(Lcom/auraudio/music/helpers/SortAllAudioHelper;)Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$100(Lcom/auraudio/music/helpers/SortAllAudioHelper;)Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;->onSortStart()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->val$activity:Landroid/app/Activity;

    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;-><init>(Lcom/auraudio/music/helpers/SortAllAudioHelper$1;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onSorting(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$100(Lcom/auraudio/music/helpers/SortAllAudioHelper;)Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$100(Lcom/auraudio/music/helpers/SortAllAudioHelper;)Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;->onSorting(II)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->val$activity:Landroid/app/Activity;

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;-><init>(Lcom/auraudio/music/helpers/SortAllAudioHelper$1;II)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
