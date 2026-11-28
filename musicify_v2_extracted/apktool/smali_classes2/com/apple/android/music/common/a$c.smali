.class public final Lcom/apple/android/music/common/a$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/a$c;->a:Lcom/apple/android/music/common/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a$c;->a:Lcom/apple/android/music/common/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a$c;->a:Lcom/apple/android/music/common/a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setProgress(F)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/16 v1, 0x157

    .line 17
    .line 18
    invoke-virtual {v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/common/a;->b:Landroidx/databinding/ViewDataBinding;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 5

    .line 1
    sget-object v0, Lt8/d;->SERVICE_DOWNLOAD_NUMBER_UPDATE:Lt8/d;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/a$c;->a:Lcom/apple/android/music/common/a;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_7

    .line 11
    .line 12
    sget v1, Lcom/apple/android/music/common/a;->k:I

    .line 13
    .line 14
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 20
    .line 21
    .line 22
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    iget-wide v3, p1, Lt8/b;->c:J

    .line 32
    .line 33
    cmp-long p1, v1, v3

    .line 34
    .line 35
    if-nez p1, :cond_a

    .line 36
    .line 37
    sget-object p1, Lt8/d;->CANCEL:Lt8/d;

    .line 38
    .line 39
    if-ne p2, p1, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->h(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    const/4 v1, 0x1

    .line 63
    if-ne p2, p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    sget-object p1, Lt8/d;->COMPLETE:Lt8/d;

    .line 70
    .line 71
    if-ne p2, p1, :cond_3

    .line 72
    .line 73
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 79
    .line 80
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    sget-object p1, Lt8/d;->START:Lt8/d;

    .line 95
    .line 96
    if-eq p2, p1, :cond_6

    .line 97
    .line 98
    sget-object p1, Lt8/d;->IDLE:Lt8/d;

    .line 99
    .line 100
    if-ne p2, p1, :cond_4

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_4
    sget-object p1, Lt8/d;->REQUEST_RECEIVED:Lt8/d;

    .line 104
    .line 105
    if-ne p2, p1, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/common/a;->d()V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_5
    sget-object p1, Lt8/d;->ERROR:Lt8/d;

    .line 112
    .line 113
    if-ne p2, p1, :cond_a

    .line 114
    .line 115
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 121
    .line 122
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 126
    .line 127
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_6
    :goto_0
    const/4 p1, 0x2

    .line 132
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 137
    .line 138
    if-eqz v1, :cond_9

    .line 139
    .line 140
    if-nez p1, :cond_9

    .line 141
    .line 142
    sget-object p1, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 143
    .line 144
    if-eq p2, p1, :cond_8

    .line 145
    .line 146
    sget-object p1, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 147
    .line 148
    if-eq p2, p1, :cond_8

    .line 149
    .line 150
    sget-object p1, Lt8/d;->SERVICE_OUT_OF_STORAGE:Lt8/d;

    .line 151
    .line 152
    if-ne p2, p1, :cond_9

    .line 153
    .line 154
    :cond_8
    invoke-virtual {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 158
    .line 159
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 163
    .line 164
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->h(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 165
    .line 166
    .line 167
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 168
    .line 169
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_9
    if-eqz v1, :cond_a

    .line 174
    .line 175
    sget-object p1, Lt8/d;->SERVICE_PAUSED:Lt8/d;

    .line 176
    .line 177
    if-ne p2, p1, :cond_a

    .line 178
    .line 179
    sget p1, Lcom/apple/android/music/common/a;->k:I

    .line 180
    .line 181
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 185
    .line 186
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 190
    .line 191
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 192
    .line 193
    .line 194
    :cond_a
    :goto_1
    return-void
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/a$c;->a:Lcom/apple/android/music/common/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long p0, v0, v2

    .line 14
    .line 15
    if-lez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method
