.class Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter$5;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

.field final synthetic val$exitAppDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter$5;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->val$exitAppDialog:LP6/A;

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
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$400(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 14
    .line 15
    iget v2, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mpos:I

    .line 16
    .line 17
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 18
    .line 19
    invoke-virtual {v0, p1, v2, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->deleteFile(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/io/File;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->val$exitAppDialog:LP6/A;

    .line 30
    .line 31
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-boolean v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 36
    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    iget v0, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mpos:I

    .line 40
    .line 41
    const/4 v1, -0x1

    .line 42
    if-eq v0, v1, :cond_4

    .line 43
    .line 44
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    new-instance p1, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 58
    .line 59
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 69
    .line 70
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$600(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/tools/FileManagementTool;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->deletedFile(Ljava/util/List;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 86
    .line 87
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 97
    .line 98
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 99
    .line 100
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$600(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/tools/FileManagementTool;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->deletedFile(Ljava/util/List;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    iget-object p1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_3

    .line 119
    .line 120
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Ljava/lang/String;

    .line 125
    .line 126
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 127
    .line 128
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 129
    .line 130
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$700(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    new-instance v2, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v3, "\u5220\u9664\u6587\u4ef6\u7684\u8def\u5f84   "

    .line 140
    .line 141
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 156
    .line 157
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 158
    .line 159
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$600(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/tools/FileManagementTool;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 164
    .line 165
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 166
    .line 167
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 168
    .line 169
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/FileManagementTool;->deletedFile(Ljava/util/List;)Z

    .line 170
    .line 171
    .line 172
    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;->val$exitAppDialog:LP6/A;

    .line 173
    .line 174
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 175
    .line 176
    .line 177
    return-void
.end method
