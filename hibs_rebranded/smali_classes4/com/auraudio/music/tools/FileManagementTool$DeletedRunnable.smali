.class Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/FileManagementTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DeletedRunnable"
.end annotation


# instance fields
.field list_selection:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->list_selection:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->list_selection:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$100(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$002(Lcom/auraudio/music/tools/FileManagementTool;I)I

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$202(Lcom/auraudio/music/tools/FileManagementTool;I)I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->list_selection:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;

    .line 35
    .line 36
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 37
    .line 38
    new-instance v3, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v4, "FileManagementTools   "

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 59
    .line 60
    invoke-static {v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$800(Lcom/auraudio/music/tools/FileManagementTool;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_0

    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 67
    .line 68
    invoke-static {v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v2}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->deletdThreadStart()V

    .line 73
    .line 74
    .line 75
    new-instance v2, Ljava/io/File;

    .line 76
    .line 77
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    invoke-static {v1, v2, v3}, Lcom/auraudio/music/tools/FileManagementTool;->access$900(Lcom/auraudio/music/tools/FileManagementTool;Ljava/io/File;Z)Z

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 88
    .line 89
    const/4 v1, 0x7

    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$400(Lcom/auraudio/music/tools/FileManagementTool;ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 95
    .line 96
    invoke-static {v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->list_selection:Ljava/util/List;

    .line 101
    .line 102
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 103
    .line 104
    invoke-static {v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$600(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->deletedFinish(Ljava/util/List;Ljava/util/List;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 112
    .line 113
    iget-object v0, v0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 114
    .line 115
    const/4 v1, 0x2

    .line 116
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 121
    .line 122
    iget-object v1, v1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 123
    .line 124
    const-wide/16 v2, 0x12c

    .line 125
    .line 126
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 127
    .line 128
    .line 129
    return-void
.end method
