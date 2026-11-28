.class Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;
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
    name = "PasterRunnable"
.end annotation


# instance fields
.field private isCut:Z

.field private list_selection:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;

.field private toFileDirectoryPath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;Ljava/lang/String;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->list_selection:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->isCut:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->list_selection:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$202(Lcom/auraudio/music/tools/FileManagementTool;I)I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->list_selection:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const-wide/16 v2, 0x12c

    .line 33
    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x7

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 39
    .line 40
    iget-object v6, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->list_selection:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$302(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 52
    .line 53
    const/4 v1, 0x4

    .line 54
    const/4 v6, 0x0

    .line 55
    invoke-static {v0, v1, v6}, Lcom/auraudio/music/tools/FileManagementTool;->access$400(Lcom/auraudio/music/tools/FileManagementTool;ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 59
    .line 60
    const/16 v1, 0xb

    .line 61
    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const/16 v7, 0xd

    .line 67
    .line 68
    invoke-static {v0, v7, v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$400(Lcom/auraudio/music/tools/FileManagementTool;ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$500(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 77
    .line 78
    const/16 v1, 0xa

    .line 79
    .line 80
    invoke-static {v0, v1, v6}, Lcom/auraudio/music/tools/FileManagementTool;->access$400(Lcom/auraudio/music/tools/FileManagementTool;ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 84
    .line 85
    iget-object v0, v0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 86
    .line 87
    invoke-virtual {v0, v5}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 92
    .line 93
    iget-object v1, v1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 94
    .line 95
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 99
    .line 100
    iget-object v0, v0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 101
    .line 102
    invoke-virtual {v0, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 107
    .line 108
    iget-object v1, v1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 109
    .line 110
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 114
    .line 115
    invoke-static {v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->list_selection:Ljava/util/List;

    .line 120
    .line 121
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 122
    .line 123
    invoke-static {v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$600(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    iget-object v3, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 128
    .line 129
    iget-boolean v4, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->isCut:Z

    .line 130
    .line 131
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->pasterFileFinish(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->list_selection:Ljava/util/List;

    .line 136
    .line 137
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_2

    .line 146
    .line 147
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    check-cast v1, Ljava/lang/String;

    .line 152
    .line 153
    iget-object v6, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 154
    .line 155
    invoke-static {v6}, Lcom/auraudio/music/tools/FileManagementTool;->access$800(Lcom/auraudio/music/tools/FileManagementTool;)Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-nez v6, :cond_1

    .line 160
    .line 161
    new-instance v6, Ljava/io/File;

    .line 162
    .line 163
    invoke-direct {v6, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iget-object v6, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 167
    .line 168
    iget-object v7, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 169
    .line 170
    iget-boolean v8, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->isCut:Z

    .line 171
    .line 172
    invoke-virtual {v6, v1, v7, v8}, Lcom/auraudio/music/tools/FileManagementTool;->copyFile(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/Boolean;

    .line 173
    .line 174
    .line 175
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 176
    .line 177
    iget-object v1, v1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 178
    .line 179
    const/4 v6, 0x1

    .line 180
    invoke-virtual {v1, v6}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    iget-object v6, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 185
    .line 186
    iget-object v6, v6, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 187
    .line 188
    invoke-virtual {v6, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 193
    .line 194
    iget-object v0, v0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 195
    .line 196
    invoke-virtual {v0, v5}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 201
    .line 202
    iget-object v1, v1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 203
    .line 204
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 205
    .line 206
    .line 207
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 208
    .line 209
    iget-object v0, v0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 210
    .line 211
    invoke-virtual {v0, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 216
    .line 217
    iget-object v1, v1, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 218
    .line 219
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 220
    .line 221
    .line 222
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 223
    .line 224
    invoke-static {v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->list_selection:Ljava/util/List;

    .line 229
    .line 230
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 231
    .line 232
    invoke-static {v2}, Lcom/auraudio/music/tools/FileManagementTool;->access$600(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/util/List;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    iget-object v3, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->toFileDirectoryPath:Ljava/lang/String;

    .line 237
    .line 238
    iget-boolean v4, p0, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;->isCut:Z

    .line 239
    .line 240
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->pasterFileFinish(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V

    .line 241
    .line 242
    .line 243
    return-void
.end method
