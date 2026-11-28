.class Lcom/auraudio/music/helpers/SortAllAudioHelper$1$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->onSortCompleted()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SortAllAudioHelper$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$3;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$3;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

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
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$3;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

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
    invoke-virtual {v0}, LP6/v1;->c()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$3;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$202(Lcom/auraudio/music/helpers/SortAllAudioHelper;LP6/v1;)LP6/v1;

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
