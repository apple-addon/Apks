.class Lcom/auraudio/music/tools/FileManagementTool$2;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/FileManagementTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileManagementTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileManagementTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    goto/16 :goto_0

    .line 7
    .line 8
    :pswitch_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 17
    .line 18
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1500(Lcom/auraudio/music/tools/FileManagementTool;I)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const v0, 0x7f1300f1

    .line 30
    .line 31
    .line 32
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 33
    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$000(Lcom/auraudio/music/tools/FileManagementTool;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$212(Lcom/auraudio/music/tools/FileManagementTool;I)I

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1100(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/widget/ProgressBar;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$200(Lcom/auraudio/music/tools/FileManagementTool;)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 59
    .line 60
    .line 61
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 62
    .line 63
    new-instance v0, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v1, "FolderDirectoryFragment   Progress------>   "

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 74
    .line 75
    invoke-static {v1}, Lcom/auraudio/music/tools/FileManagementTool;->access$200(Lcom/auraudio/music/tools/FileManagementTool;)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 91
    .line 92
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    const v0, 0x7f1306bb

    .line 97
    .line 98
    .line 99
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 104
    .line 105
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const v0, 0x7f1306ba

    .line 110
    .line 111
    .line 112
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1100(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/widget/ProgressBar;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    const/16 v0, 0x3e8

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 129
    .line 130
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    const v0, 0x7f1302d2

    .line 135
    .line 136
    .line 137
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 142
    .line 143
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const v0, 0x7f1302bb

    .line 148
    .line 149
    .line 150
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :pswitch_9
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 155
    .line 156
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1300(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/widget/TextView;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 161
    .line 162
    invoke-static {v0}, Lcom/auraudio/music/tools/FileManagementTool;->access$300(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :pswitch_a
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast p1, Ljava/lang/String;

    .line 173
    .line 174
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 175
    .line 176
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1200(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :pswitch_b
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 181
    .line 182
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-interface {p1}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->updateDatas()V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool$2;->this$0:Lcom/auraudio/music/tools/FileManagementTool;

    .line 190
    .line 191
    invoke-static {p1}, Lcom/auraudio/music/tools/FileManagementTool;->access$1000(Lcom/auraudio/music/tools/FileManagementTool;)LP6/A;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 196
    .line 197
    .line 198
    :goto_0
    return-void

    .line 199
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
