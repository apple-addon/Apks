.class Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->onSorting(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

.field final synthetic val$currentProgress:I

.field final synthetic val$maxProgress:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SortAllAudioHelper$1;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->val$maxProgress:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->val$currentProgress:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->val$maxProgress:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LP6/v1;->k(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget v1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$2;->val$currentProgress:I

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LP6/v1;->n(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method
