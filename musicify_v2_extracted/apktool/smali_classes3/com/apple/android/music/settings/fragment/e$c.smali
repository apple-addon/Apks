.class public final Lcom/apple/android/music/settings/fragment/e$c;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings/fragment/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic T:Lcom/apple/android/music/settings/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/e;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e$c;->T:Lcom/apple/android/music/settings/fragment/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e$c;->T:Lcom/apple/android/music/settings/fragment/e;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_6

    .line 10
    .line 11
    iget p1, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez p1, :cond_4

    .line 16
    .line 17
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_4

    .line 22
    .line 23
    if-ne p4, v0, :cond_4

    .line 24
    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isSelectAll()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-ge v1, p1, :cond_0

    .line 42
    .line 43
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 44
    .line 45
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 46
    .line 47
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectAll(Z)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->t1()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectedItemCount(I)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 72
    .line 73
    if-nez p1, :cond_1

    .line 74
    .line 75
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 80
    .line 81
    invoke-virtual {p1}, Lk/d;->O()Lk/f;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1, p0}, Lk/f;->s(Lo/b$a;)Lo/b;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 90
    .line 91
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->getSelectedItemCount()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings/fragment/e;->w1(I)V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 101
    .line 102
    new-instance p2, LRe/r4;

    .line 103
    .line 104
    invoke-direct {p2, p0}, LRe/r4;-><init>(Lcom/apple/android/music/settings/fragment/e;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_2
    if-nez p2, :cond_6

    .line 112
    .line 113
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 114
    .line 115
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isSelectAll()Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_6

    .line 120
    .line 121
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 122
    .line 123
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectAll(Z)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 127
    .line 128
    if-eqz p1, :cond_3

    .line 129
    .line 130
    invoke-virtual {p1}, Lo/b;->c()V

    .line 131
    .line 132
    .line 133
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 134
    .line 135
    iget-object p0, p0, LJa/a;->s:Ljava/util/HashSet;

    .line 136
    .line 137
    invoke-virtual {p0}, Ljava/util/HashSet;->clear()V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_4
    if-eqz p2, :cond_5

    .line 142
    .line 143
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 144
    .line 145
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 146
    .line 147
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-nez p1, :cond_6

    .line 156
    .line 157
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 158
    .line 159
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 160
    .line 161
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 169
    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->getSelectedItemCount()I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    invoke-virtual {p0, p4}, Lcom/apple/android/music/settings/fragment/e;->s1(I)I

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    add-int/2addr p2, p1

    .line 179
    invoke-virtual {p0, p2}, Lcom/apple/android/music/settings/fragment/e;->w1(I)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 184
    .line 185
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 186
    .line 187
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    if-eqz p1, :cond_6

    .line 196
    .line 197
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 198
    .line 199
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 200
    .line 201
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->getSelectedItemCount()I

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    invoke-virtual {p0, p4}, Lcom/apple/android/music/settings/fragment/e;->s1(I)I

    .line 215
    .line 216
    .line 217
    move-result p2

    .line 218
    sub-int/2addr p1, p2

    .line 219
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings/fragment/e;->w1(I)V

    .line 220
    .line 221
    .line 222
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 223
    .line 224
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectAll(Z)V

    .line 225
    .line 226
    .line 227
    iget p1, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 228
    .line 229
    if-nez p1, :cond_6

    .line 230
    .line 231
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 232
    .line 233
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 234
    .line 235
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    if-eqz p1, :cond_6

    .line 244
    .line 245
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 246
    .line 247
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 248
    .line 249
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-virtual {p1, p2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 257
    .line 258
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 259
    .line 260
    .line 261
    :cond_6
    return-void
.end method

.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/16 v0, 0x11

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/e$c;->T:Lcom/apple/android/music/settings/fragment/e;

    .line 12
    .line 13
    iget-object v0, p2, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eq p1, v1, :cond_1

    .line 27
    .line 28
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/16 v0, 0x1b

    .line 33
    .line 34
    if-eq p1, v0, :cond_1

    .line 35
    .line 36
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/16 v0, 0x1e

    .line 41
    .line 42
    if-eq p1, v0, :cond_1

    .line 43
    .line 44
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    const/4 v0, 0x2

    .line 49
    if-eq p1, v0, :cond_1

    .line 50
    .line 51
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const/16 v0, 0x1f

    .line 56
    .line 57
    if-eq p1, v0, :cond_1

    .line 58
    .line 59
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    new-instance p1, Landroid/content/Intent;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-class v0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;

    .line 72
    .line 73
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 74
    .line 75
    .line 76
    iget-wide v2, p2, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 77
    .line 78
    const-string p0, "parent_pid"

    .line 79
    .line 80
    invoke-virtual {p1, p0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 81
    .line 82
    .line 83
    const-string p0, "intent_key_content_type"

    .line 84
    .line 85
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-virtual {p1, p0, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    const-string p0, "medialibrary_pid"

    .line 93
    .line 94
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 95
    .line 96
    .line 97
    move-result-wide v2

    .line 98
    invoke-virtual {p1, p0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 99
    .line 100
    .line 101
    const-string p0, "titleOfPage"

    .line 102
    .line 103
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p3

    .line 107
    invoke-virtual {p1, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 108
    .line 109
    .line 110
    const-string p0, "startEnterTransition"

    .line 111
    .line 112
    const p3, 0x7f01000c

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 116
    .line 117
    .line 118
    const-string p0, "startExitTransition"

    .line 119
    .line 120
    const p3, 0x7f01000e

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    const-string p0, "finishEnterTransition"

    .line 127
    .line 128
    invoke-virtual {p1, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 129
    .line 130
    .line 131
    const-string p0, "finishExitTransition"

    .line 132
    .line 133
    const p3, 0x7f01000d

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, p1, v1}, Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V

    .line 140
    .line 141
    .line 142
    :cond_1
    :goto_0
    return-void

    .line 143
    :cond_2
    iget-object v0, p2, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 144
    .line 145
    iget-object v0, v0, LJa/a;->s:Ljava/util/HashSet;

    .line 146
    .line 147
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    xor-int/2addr v0, v1

    .line 156
    const/4 v1, 0x0

    .line 157
    invoke-virtual {p0, v1, v0, p3, p1}, Lcom/apple/android/music/settings/fragment/e$c;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 158
    .line 159
    .line 160
    iget-object p2, p2, Lcom/apple/android/music/settings/fragment/e;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 161
    .line 162
    new-instance p3, Lcom/apple/android/music/settings/fragment/e$c$a;

    .line 163
    .line 164
    invoke-direct {p3, p0, p1}, Lcom/apple/android/music/settings/fragment/e$c$a;-><init>(Lcom/apple/android/music/settings/fragment/e$c;I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p2, p3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 168
    .line 169
    .line 170
    return-void
.end method
