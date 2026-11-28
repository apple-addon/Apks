.class Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->showOptionMenu(ILjava/io/File;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

.field final synthetic val$mFile:Ljava/io/File;

.field final synthetic val$mpos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;ILjava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mpos:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mFile:Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/String;

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const p4, 0x7f1301de

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    new-instance p1, LP6/A;

    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 37
    .line 38
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const p3, 0x7f140154

    .line 43
    .line 44
    .line 45
    invoke-direct {p1, p2, p3}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 46
    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 50
    .line 51
    .line 52
    iget-object p2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 53
    .line 54
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 55
    .line 56
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 61
    .line 62
    invoke-static {p4}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p4

    .line 66
    const/high16 p5, 0x41700000    # 15.0f

    .line 67
    .line 68
    invoke-static {p4, p5}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    int-to-float p4, p4

    .line 73
    invoke-static {p3, p4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->px2dip(Landroid/content/Context;F)I

    .line 74
    .line 75
    .line 76
    move-result p3

    .line 77
    int-to-float p3, p3

    .line 78
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 79
    .line 80
    .line 81
    iget-object p2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 82
    .line 83
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 84
    .line 85
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$300(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    const p4, 0x7f130263

    .line 90
    .line 91
    .line 92
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    iget-object p2, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 100
    .line 101
    new-instance p3, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;

    .line 102
    .line 103
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$1;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;LP6/A;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    iget-object p2, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 110
    .line 111
    new-instance p3, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$2;

    .line 112
    .line 113
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5$2;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;LP6/A;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, LP6/A;->show()V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 124
    .line 125
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, Ljava/lang/String;

    .line 132
    .line 133
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 134
    .line 135
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    const p4, 0x7f13058c

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    const/4 p2, -0x1

    .line 155
    if-eqz p1, :cond_1

    .line 156
    .line 157
    iget p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mpos:I

    .line 158
    .line 159
    if-eq p1, p2, :cond_3

    .line 160
    .line 161
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 162
    .line 163
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mFile:Ljava/io/File;

    .line 164
    .line 165
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$500(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/io/File;)V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 170
    .line 171
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 172
    .line 173
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    check-cast p1, Ljava/lang/String;

    .line 178
    .line 179
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 180
    .line 181
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 186
    .line 187
    .line 188
    move-result-object p3

    .line 189
    const p4, 0x7f1301c5

    .line 190
    .line 191
    .line 192
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p3

    .line 196
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    if-eqz p1, :cond_3

    .line 201
    .line 202
    iget p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mpos:I

    .line 203
    .line 204
    if-eq p1, p2, :cond_2

    .line 205
    .line 206
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 207
    .line 208
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mFile:Ljava/io/File;

    .line 209
    .line 210
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$600(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/io/File;)Z

    .line 211
    .line 212
    .line 213
    goto :goto_0

    .line 214
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 215
    .line 216
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->val$mFile:Ljava/io/File;

    .line 217
    .line 218
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$700(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/lang/String;)Z

    .line 223
    .line 224
    .line 225
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 226
    .line 227
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 228
    .line 229
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 230
    .line 231
    .line 232
    return-void
.end method
