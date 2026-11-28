.class Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->onSortStart()V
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
    iput-object p1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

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
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 12
    .line 13
    iget-object v1, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 14
    .line 15
    new-instance v2, LP6/v1;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->val$activity:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-direct {v2, v0}, LP6/v1;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$202(Lcom/auraudio/music/helpers/SortAllAudioHelper;LP6/v1;)LP6/v1;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f1301d4

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, LP6/v1;->l(I)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 40
    .line 41
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, LP6/v1;->e()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 51
    .line 52
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 59
    .line 60
    iget v1, v1, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->val$size:I

    .line 61
    .line 62
    invoke-virtual {v0, v1}, LP6/v1;->k(I)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1$1;->this$1:Lcom/auraudio/music/helpers/SortAllAudioHelper$1;

    .line 66
    .line 67
    iget-object v0, v0, Lcom/auraudio/music/helpers/SortAllAudioHelper$1;->this$0:Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 68
    .line 69
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->access$200(Lcom/auraudio/music/helpers/SortAllAudioHelper;)LP6/v1;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, LP6/v1;->m()V

    .line 74
    .line 75
    .line 76
    return-void
.end method
