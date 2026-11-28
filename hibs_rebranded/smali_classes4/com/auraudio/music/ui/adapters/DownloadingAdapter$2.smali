.class Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/DownloadingAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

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
    .locals 6

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    if-eq v0, v3, :cond_6

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ge v0, v1, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 36
    .line 37
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4, v1, v3}, Lh5/i;->a(Ljava/lang/String;Z)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lh5/i;->i()V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 76
    .line 77
    .line 78
    :cond_3
    const/4 v0, 0x0

    .line 79
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 80
    .line 81
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-ge v0, v1, :cond_5

    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 92
    .line 93
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-eqz v1, :cond_4

    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 100
    .line 101
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 106
    .line 107
    invoke-static {v3}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    check-cast v3, Ljava/lang/String;

    .line 116
    .line 117
    new-instance v4, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;

    .line 118
    .line 119
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 120
    .line 121
    invoke-direct {v4, v5}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v1, v3, v4}, Lh5/g;->A(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 131
    .line 132
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 133
    .line 134
    .line 135
    :cond_6
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 136
    .line 137
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-ge v2, v0, :cond_8

    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 148
    .line 149
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_7

    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 156
    .line 157
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 162
    .line 163
    invoke-static {v1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Ljava/lang/String;

    .line 172
    .line 173
    new-instance v3, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;

    .line 174
    .line 175
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 176
    .line 177
    invoke-direct {v3, v4}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V

    .line 178
    .line 179
    .line 180
    invoke-static {v0, v1, v3}, Lh5/g;->m(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;)V

    .line 181
    .line 182
    .line 183
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 187
    .line 188
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 189
    .line 190
    .line 191
    :goto_3
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 192
    .line 193
    .line 194
    return-void
.end method
