.class Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter$2;->sortFileList(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

.field final synthetic val$audioFiles:Ljava/util/List;

.field final synthetic val$fileList:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter$2;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->val$fileList:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->val$audioFiles:Ljava/util/List;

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->val$fileList:Ljava/util/List;

    .line 6
    .line 7
    iput-object v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->val$audioFiles:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v1, v2, :cond_0

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 25
    .line 26
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 27
    .line 28
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->val$audioFiles:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/io/File;

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v1, 0x0

    .line 49
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 50
    .line 51
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 52
    .line 53
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-ge v1, v2, :cond_1

    .line 60
    .line 61
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 62
    .line 63
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 64
    .line 65
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 66
    .line 67
    invoke-virtual {v2, v1, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 74
    .line 75
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 76
    .line 77
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_2

    .line 84
    .line 85
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 86
    .line 87
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 88
    .line 89
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 90
    .line 91
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-eqz v1, :cond_2

    .line 96
    .line 97
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 98
    .line 99
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 100
    .line 101
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Ljava/io/File;

    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    if-eqz v1, :cond_2

    .line 118
    .line 119
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 120
    .line 121
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 122
    .line 123
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 124
    .line 125
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Ljava/io/File;

    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {v1}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 139
    .line 140
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 141
    .line 142
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$100(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    if-eqz v1, :cond_3

    .line 147
    .line 148
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 149
    .line 150
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 151
    .line 152
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$100(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    const/16 v2, 0x8

    .line 157
    .line 158
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 159
    .line 160
    .line 161
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$2$1;->this$1:Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    .line 162
    .line 163
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 164
    .line 165
    iput-boolean v0, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 166
    .line 167
    invoke-virtual {v1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 168
    .line 169
    .line 170
    return-void
.end method
