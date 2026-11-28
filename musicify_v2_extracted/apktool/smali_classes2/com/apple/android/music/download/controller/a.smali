.class public final Lcom/apple/android/music/download/controller/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/download/controller/a$b;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/download/controller/a;

.field public static final b:Ljava/lang/String;

.field public static volatile c:Lcom/apple/android/music/download/controller/DownloadService$d;

.field public static final d:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public static final e:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public static final f:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public static final g:Lcom/apple/android/music/download/controller/a$a;

.field public static h:Z

.field public static i:Z

.field public static final j:Ljava/lang/Object;

.field public static final k:LUj/d;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, Lcom/apple/android/music/download/controller/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/download/controller/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 7
    .line 8
    const-class v0, Lcom/apple/android/music/download/controller/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/download/controller/a;->b:Ljava/lang/String;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 28
    .line 29
    sget-object v1, LXj/b;->b:LXj/b;

    .line 30
    .line 31
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/apple/android/music/download/controller/a;->k:LUj/d;

    .line 40
    .line 41
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Landroidx/work/impl/utils/h;

    .line 48
    .line 49
    sget-object v1, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 50
    .line 51
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 54
    .line 55
    .line 56
    sget-object v4, LM5/s;->UNMETERED:LM5/s;

    .line 57
    .line 58
    const-string v2, "networkType"

    .line 59
    .line 60
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    new-instance v3, Landroidx/work/impl/utils/h;

    .line 64
    .line 65
    const/4 v14, 0x0

    .line 66
    invoke-direct {v3, v14}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object v13

    .line 73
    new-instance v2, LM5/e;

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v5, 0x0

    .line 78
    const/4 v6, 0x1

    .line 79
    const-wide/16 v9, -0x1

    .line 80
    .line 81
    move-wide v11, v9

    .line 82
    invoke-direct/range {v2 .. v13}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 83
    .line 84
    .line 85
    sget-object v1, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 86
    .line 87
    new-instance v3, LM5/B$a;

    .line 88
    .line 89
    const-class v5, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;

    .line 90
    .line 91
    const-wide/16 v6, 0x18

    .line 92
    .line 93
    invoke-direct {v3, v5, v6, v7, v1}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, v3, LM5/E$a;->b:LU5/z;

    .line 97
    .line 98
    iput-object v2, v1, LU5/z;->j:LM5/e;

    .line 99
    .line 100
    iget-object v1, v3, LM5/E$a;->c:Ljava/util/Set;

    .line 101
    .line 102
    const-string v2, "ArtworkRepairWorker"

    .line 103
    .line 104
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3}, LM5/E$a;->a()LM5/E;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, LM5/B;

    .line 112
    .line 113
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const-string v3, "getInstance(...)"

    .line 118
    .line 119
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    sget-object v5, LM5/i;->KEEP:LM5/i;

    .line 123
    .line 124
    invoke-virtual {v0, v2, v5, v1}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    new-instance v0, Landroidx/work/impl/utils/h;

    .line 139
    .line 140
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 143
    .line 144
    .line 145
    new-instance v3, Landroidx/work/impl/utils/h;

    .line 146
    .line 147
    invoke-direct {v3, v14}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    new-instance v2, LM5/e;

    .line 155
    .line 156
    const/4 v7, 0x0

    .line 157
    const/4 v8, 0x0

    .line 158
    const/4 v5, 0x0

    .line 159
    const/4 v6, 0x0

    .line 160
    const-wide/16 v9, -0x1

    .line 161
    .line 162
    move-wide v11, v9

    .line 163
    invoke-direct/range {v2 .. v13}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 164
    .line 165
    .line 166
    sget v0, Lcom/apple/android/music/download/v3/lyrics/OfflineLyricsBackFillWorker;->a:I

    .line 167
    .line 168
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 171
    .line 172
    .line 173
    sput-object v0, Lcom/apple/android/music/download/controller/a;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 174
    .line 175
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 176
    .line 177
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 178
    .line 179
    .line 180
    sput-object v0, Lcom/apple/android/music/download/controller/a;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 181
    .line 182
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 183
    .line 184
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 185
    .line 186
    .line 187
    sput-object v0, Lcom/apple/android/music/download/controller/a;->f:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 188
    .line 189
    new-instance v0, Lcom/apple/android/music/download/controller/a$a;

    .line 190
    .line 191
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 192
    .line 193
    .line 194
    sput-object v0, Lcom/apple/android/music/download/controller/a;->g:Lcom/apple/android/music/download/controller/a$a;

    .line 195
    .line 196
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a()V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget v1, Lcom/apple/android/music/download/controller/DownloadService;->M:I

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/download/controller/DownloadService;->b()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public static final b(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const-string v1, "item"

    .line 21
    .line 22
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, v0, LE8/e;->f:LG8/x;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, LG8/x;->w(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 28
    .line 29
    .line 30
    sget-object v0, LD8/f;->a:LD8/f;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const-string v1, "getId(...)"

    .line 37
    .line 38
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    sget-object v0, LD8/f;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, LNj/r0;

    .line 51
    .line 52
    if-eqz v1, :cond_0

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    invoke-interface {v1, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    invoke-virtual {v0, p0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    sget-object v0, LD8/f;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 62
    .line 63
    invoke-virtual {v0, p0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method

.method public static final c(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZZZ)V
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "downloadItem"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_d

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x1

    .line 30
    if-ne v0, v1, :cond_d

    .line 31
    .line 32
    sget-object v0, LQb/a;->a:LQb/a;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {}, LQb/a;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    new-instance p2, Lcom/apple/android/music/common/event/UpsellEvent;

    .line 48
    .line 49
    invoke-direct {p2, p1}, Lcom/apple/android/music/common/event/UpsellEvent;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 57
    .line 58
    sget-object v2, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    if-ne v0, v2, :cond_3

    .line 62
    .line 63
    instance-of p1, p0, Landroid/app/Activity;

    .line 64
    .line 65
    if-eqz p1, :cond_d

    .line 66
    .line 67
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 68
    .line 69
    if-eqz p1, :cond_1

    .line 70
    .line 71
    move-object v3, p0

    .line 72
    check-cast v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 73
    .line 74
    :cond_1
    if-eqz v3, :cond_d

    .line 75
    .line 76
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 77
    .line 78
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 79
    .line 80
    .line 81
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 82
    .line 83
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    const p3, 0x7f140701

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    iput-object p2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 95
    .line 96
    sget-object p2, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 97
    .line 98
    sget-object p3, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 99
    .line 100
    if-ne p2, p3, :cond_2

    .line 101
    .line 102
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    const p2, 0x7f1406ff

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    goto :goto_0

    .line 114
    :cond_2
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    const p2, 0x7f1406fd

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    :goto_0
    iput-object p0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v3, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_3
    sget-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    invoke-static {}, Lgc/d;->g()Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    const/4 v2, 0x0

    .line 148
    if-eqz v0, :cond_4

    .line 149
    .line 150
    move v0, v2

    .line 151
    goto :goto_1

    .line 152
    :cond_4
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 162
    .line 163
    sget-object v5, Lja/u0;->o:LO2/e$a;

    .line 164
    .line 165
    invoke-virtual {v0, v5, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Ljava/lang/Boolean;

    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    :goto_1
    if-eqz v0, :cond_6

    .line 176
    .line 177
    if-nez p2, :cond_6

    .line 178
    .line 179
    new-instance p2, Ljava/util/ArrayList;

    .line 180
    .line 181
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    new-instance p4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 189
    .line 190
    const v0, 0x7f140462

    .line 191
    .line 192
    .line 193
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    new-instance v1, Lo7/l;

    .line 198
    .line 199
    const/4 v2, 0x1

    .line 200
    invoke-direct {v1, p0, v2, p1}, Lo7/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    invoke-direct {p4, v0, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    new-instance p4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 210
    .line 211
    const v0, 0x7f140461

    .line 212
    .line 213
    .line 214
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    new-instance v1, Lo7/m;

    .line 219
    .line 220
    invoke-direct {v1, p0, v2, p1}, Lo7/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-direct {p4, v0, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 230
    .line 231
    if-eqz p1, :cond_5

    .line 232
    .line 233
    move-object v3, p0

    .line 234
    check-cast v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 235
    .line 236
    :cond_5
    if-eqz v3, :cond_d

    .line 237
    .line 238
    const p0, 0x7f140463

    .line 239
    .line 240
    .line 241
    invoke-virtual {p3, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    const p1, 0x7f140460

    .line 246
    .line 247
    .line 248
    invoke-virtual {p3, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-virtual {v3, p0, p2, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_6
    if-eqz p3, :cond_7

    .line 257
    .line 258
    if-eqz p4, :cond_7

    .line 259
    .line 260
    move v2, v1

    .line 261
    :cond_7
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 262
    .line 263
    .line 264
    move-result-object p2

    .line 265
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 269
    .line 270
    .line 271
    move-result p2

    .line 272
    if-eqz p2, :cond_b

    .line 273
    .line 274
    invoke-static {}, Lja/J;->d()Z

    .line 275
    .line 276
    .line 277
    move-result p2

    .line 278
    if-nez p2, :cond_8

    .line 279
    .line 280
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 281
    .line 282
    .line 283
    move-result-object p2

    .line 284
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 285
    .line 286
    .line 287
    invoke-static {p0}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 288
    .line 289
    .line 290
    move-result p2

    .line 291
    if-eqz p2, :cond_8

    .line 292
    .line 293
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 294
    .line 295
    if-eqz p1, :cond_d

    .line 296
    .line 297
    new-instance p1, Ljava/util/ArrayList;

    .line 298
    .line 299
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 300
    .line 301
    .line 302
    new-instance p2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 303
    .line 304
    move-object p3, p0

    .line 305
    check-cast p3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 306
    .line 307
    invoke-virtual {p3}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 308
    .line 309
    .line 310
    move-result-object p4

    .line 311
    const v0, 0x7f1407a7

    .line 312
    .line 313
    .line 314
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object p4

    .line 318
    invoke-direct {p2, p4, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    new-instance p2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 325
    .line 326
    invoke-virtual {p3}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 327
    .line 328
    .line 329
    move-result-object p4

    .line 330
    const v0, 0x7f14037e

    .line 331
    .line 332
    .line 333
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object p4

    .line 337
    new-instance v0, Ls8/b;

    .line 338
    .line 339
    invoke-direct {v0, p0}, Ls8/b;-><init>(Landroid/content/Context;)V

    .line 340
    .line 341
    .line 342
    invoke-direct {p2, p4, v0}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    invoke-virtual {p3}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    const p2, 0x7f140384

    .line 353
    .line 354
    .line 355
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object p0

    .line 359
    invoke-virtual {p3}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 360
    .line 361
    .line 362
    move-result-object p2

    .line 363
    const p4, 0x7f140383

    .line 364
    .line 365
    .line 366
    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object p2

    .line 370
    invoke-virtual {p3, p0, p1, p2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    return-void

    .line 374
    :cond_8
    new-instance p2, Ls8/c;

    .line 375
    .line 376
    invoke-direct {p2, p1, p0, p3, p4}, Ls8/c;-><init>(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;ZZ)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 380
    .line 381
    .line 382
    move-result p3

    .line 383
    const/16 p4, 0x1e

    .line 384
    .line 385
    if-eq p3, p4, :cond_a

    .line 386
    .line 387
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 388
    .line 389
    .line 390
    move-result p3

    .line 391
    const/16 p4, 0x1b

    .line 392
    .line 393
    if-ne p3, p4, :cond_9

    .line 394
    .line 395
    goto :goto_2

    .line 396
    :cond_9
    invoke-virtual {p2}, Ls8/c;->invoke()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    return-void

    .line 400
    :cond_a
    :goto_2
    new-instance p3, Lcom/apple/android/music/download/controller/a$c;

    .line 401
    .line 402
    invoke-direct {p3, p1, p0, p2, v3}, Lcom/apple/android/music/download/controller/a$c;-><init>(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;Ls8/c;Lkotlin/coroutines/Continuation;)V

    .line 403
    .line 404
    .line 405
    const/4 p0, 0x3

    .line 406
    sget-object p1, Lcom/apple/android/music/download/controller/a;->k:LUj/d;

    .line 407
    .line 408
    invoke-static {p1, v3, v3, p3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 409
    .line 410
    .line 411
    return-void

    .line 412
    :cond_b
    if-eqz v2, :cond_c

    .line 413
    .line 414
    invoke-static {p1, v1}, Lcom/apple/android/music/download/controller/a;->e(Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :cond_c
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 419
    .line 420
    .line 421
    move-result-object p1

    .line 422
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 423
    .line 424
    .line 425
    invoke-static {p0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 426
    .line 427
    .line 428
    :cond_d
    return-void
.end method

.method public static synthetic d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V
    .locals 4

    .line 1
    and-int/lit8 v0, p3, 0x4

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    and-int/lit8 v3, p3, 0x8

    .line 11
    .line 12
    if-eqz v3, :cond_1

    .line 13
    .line 14
    move v1, v2

    .line 15
    :cond_1
    and-int/lit8 p3, p3, 0x10

    .line 16
    .line 17
    if-eqz p3, :cond_2

    .line 18
    .line 19
    move p2, v2

    .line 20
    :cond_2
    invoke-static {p0, p1, v0, v1, p2}, Lcom/apple/android/music/download/controller/a;->c(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZZZ)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static e(Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    sput-boolean p1, Lcom/apple/android/music/download/controller/a;->i:Z

    .line 15
    .line 16
    sget-object p1, Lcom/apple/android/music/download/controller/a;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->s()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {v1, p0, p1}, Lcom/apple/android/music/download/controller/DownloadService$d;->a(Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 28
    .line 29
    .line 30
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit v0

    .line 35
    throw p0
.end method

.method public static final f()Lt8/d;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 17
    .line 18
    iget-object v0, v0, Ls8/g;->k:Lt8/d;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    return-object v1
.end method

.method public static final g(Ljava/lang/String;)F
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 16
    .line 17
    iget-object v1, v0, Ls8/g;->j:LF/a;

    .line 18
    .line 19
    invoke-virtual {v1, p0}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Ls8/g;->j:LF/a;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/lang/Float;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_1
    const/high16 p0, -0x40800000    # -1.0f

    .line 41
    .line 42
    return p0
.end method

.method public static h(I)I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const/16 v0, 0x9

    .line 12
    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    const p0, 0x7f0804c3

    .line 18
    .line 19
    .line 20
    return p0

    .line 21
    :cond_1
    const p0, 0x7f0804c4

    .line 22
    .line 23
    .line 24
    return p0

    .line 25
    :cond_2
    const p0, 0x7f0804c0

    .line 26
    .line 27
    .line 28
    return p0
.end method

.method public static i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_3

    .line 5
    .line 6
    :cond_0
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/TvEpisode;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    move v2, v0

    .line 36
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const-wide/16 v4, 0x0

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 54
    .line 55
    .line 56
    move-result-wide v6

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    move-wide v6, v4

    .line 59
    :goto_1
    cmp-long v3, v6, v4

    .line 60
    .line 61
    const/16 v4, 0x8

    .line 62
    .line 63
    if-lez v3, :cond_7

    .line 64
    .line 65
    sget-object v3, Lt8/e;->b:Lt8/e$a;

    .line 66
    .line 67
    invoke-virtual {v3}, Lt8/e$a;->a()Lt8/e;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-virtual {v5, v8}, Lt8/e;->b(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_4

    .line 80
    .line 81
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-eqz p0, :cond_5

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_4
    invoke-virtual {v3}, Lt8/e$a;->a()Lt8/e;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    const-string v9, "id"

    .line 97
    .line 98
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object v5, v5, Lt8/e;->a:Ljava/util/HashMap;

    .line 102
    .line 103
    invoke-virtual {v5, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    check-cast v5, Lt8/d;

    .line 108
    .line 109
    if-eqz v5, :cond_6

    .line 110
    .line 111
    sget-object v8, Lt8/d;->REQUEST_RECEIVED:Lt8/d;

    .line 112
    .line 113
    if-ne v5, v8, :cond_6

    .line 114
    .line 115
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_5

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    return v4

    .line 123
    :cond_6
    invoke-virtual {v3}, Lt8/e$a;->a()Lt8/e;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object v3, v3, Lt8/e;->a:Ljava/util/HashMap;

    .line 135
    .line 136
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    check-cast v3, Lt8/d;

    .line 141
    .line 142
    if-eqz v3, :cond_7

    .line 143
    .line 144
    sget-object v5, Lt8/d;->START:Lt8/d;

    .line 145
    .line 146
    if-ne v3, v5, :cond_7

    .line 147
    .line 148
    :goto_2
    const/16 p0, 0x9

    .line 149
    .line 150
    return p0

    .line 151
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    if-nez p0, :cond_8

    .line 156
    .line 157
    const/16 p0, 0xa

    .line 158
    .line 159
    return p0

    .line 160
    :cond_8
    const/4 p0, 0x2

    .line 161
    if-eq v2, p0, :cond_a

    .line 162
    .line 163
    const/4 p0, 0x4

    .line 164
    if-eq v2, p0, :cond_a

    .line 165
    .line 166
    if-eq v2, v4, :cond_a

    .line 167
    .line 168
    if-eqz v1, :cond_9

    .line 169
    .line 170
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 171
    .line 172
    .line 173
    move-result p0

    .line 174
    if-eqz p0, :cond_9

    .line 175
    .line 176
    const/4 p0, 0x3

    .line 177
    return p0

    .line 178
    :cond_9
    :goto_3
    return v0

    .line 179
    :cond_a
    return v2
.end method

.method public static j(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Z
    .locals 3

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    :goto_0
    if-nez p0, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getAvailableItemCount()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    const/4 v2, 0x1

    .line 34
    if-ne p1, v2, :cond_2

    .line 35
    .line 36
    if-lez v0, :cond_4

    .line 37
    .line 38
    if-lez v1, :cond_4

    .line 39
    .line 40
    if-lez p0, :cond_4

    .line 41
    .line 42
    if-le v0, v1, :cond_3

    .line 43
    .line 44
    if-gt p0, v1, :cond_4

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    if-lez v1, :cond_4

    .line 48
    .line 49
    if-lez p0, :cond_4

    .line 50
    .line 51
    if-gt p0, v1, :cond_4

    .line 52
    .line 53
    :cond_3
    :goto_1
    return v2

    .line 54
    :cond_4
    :goto_2
    const/4 p0, 0x0

    .line 55
    return p0
.end method

.method public static final k()Z
    .locals 2

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lgc/d;->g()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-static {}, Lja/J;->d()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    return v0

    .line 44
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 45
    return v0
.end method

.method public static final l()Z
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 17
    .line 18
    iget-object v0, v0, LE8/e;->b:Ls8/g;

    .line 19
    .line 20
    invoke-virtual {v0}, Ls8/g;->b()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    return v0

    .line 28
    :cond_0
    return v1
.end method

.method public static final m()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 16
    .line 17
    iget-object v0, v0, LE8/e;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public static final n(Lcom/apple/android/music/model/BaseContentItem;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const-string v1, "contentItem"

    .line 21
    .line 22
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, v0, LE8/e;->f:LG8/x;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, LG8/x;->c(Lcom/apple/android/music/model/BaseContentItem;)LG8/A;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object v0, LG8/A;->DOWNLOADING:LG8/A;

    .line 32
    .line 33
    if-ne p0, v0, :cond_0

    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method public static o(Lcom/apple/android/music/mediaapi/models/Playlist;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-ne p0, v0, :cond_0

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public static final p()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 17
    .line 18
    invoke-virtual {v0}, LE8/e;->h()V

    .line 19
    .line 20
    .line 21
    :cond_1
    sget-object v0, Lja/J;->a:Lja/J;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    sget-object v2, Lja/J;->h:LO2/e$a;

    .line 33
    .line 34
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static final q(Lt8/c;)V
    .locals 3

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Lcom/apple/android/music/download/controller/DownloadService$d;->d(Lt8/c;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    sget-object v1, Lcom/apple/android/music/download/controller/a;->f:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->size()I

    .line 25
    .line 26
    .line 27
    sget-boolean v2, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit v0

    .line 39
    throw p0
.end method

.method public static final r()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, LE8/e;->g(Z)V

    .line 20
    .line 21
    .line 22
    :cond_1
    sget-object v0, Lja/J;->a:Lja/J;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    sget-object v2, Lja/J;->h:LO2/e$a;

    .line 34
    .line 35
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static final s()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    sget-boolean v2, Lcom/apple/android/music/download/controller/a;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    monitor-exit v1

    .line 15
    return-void

    .line 16
    :cond_0
    :try_start_1
    sget-object v2, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    monitor-exit v1

    .line 21
    return-void

    .line 22
    :cond_1
    const/4 v2, 0x1

    .line 23
    :try_start_2
    sput-boolean v2, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 24
    .line 25
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    .line 27
    monitor-exit v1

    .line 28
    new-instance v1, Landroid/content/Intent;

    .line 29
    .line 30
    const-class v2, Lcom/apple/android/music/download/controller/DownloadService;

    .line 31
    .line 32
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 33
    .line 34
    .line 35
    :try_start_3
    invoke-virtual {v0, v1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 36
    .line 37
    .line 38
    sget-object v2, Lcom/apple/android/music/download/controller/a;->g:Lcom/apple/android/music/download/controller/a$a;

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x10

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catch_0
    sget-object v0, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 49
    .line 50
    monitor-enter v0

    .line 51
    const/4 v1, 0x0

    .line 52
    :try_start_4
    sput-boolean v1, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 53
    .line 54
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 55
    .line 56
    monitor-exit v0

    .line 57
    :cond_2
    return-void

    .line 58
    :catchall_0
    move-exception v1

    .line 59
    monitor-exit v0

    .line 60
    throw v1

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    monitor-exit v1

    .line 63
    throw v0
.end method

.method public static final t()V
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/download/controller/a;->g:Lcom/apple/android/music/download/controller/a$a;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :try_start_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v1, v1, Lgc/d;->a:Lgc/e;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    :try_start_1
    iget-boolean v4, v1, Lgc/e;->a:Z

    .line 26
    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 34
    .line 35
    .line 36
    iput-boolean v2, v1, Lgc/e;->a:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    .line 38
    :catch_0
    :cond_1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter v0

    .line 41
    :try_start_2
    sput-object v3, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 42
    .line 43
    sput-boolean v2, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 44
    .line 45
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    .line 47
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    monitor-exit v0

    .line 51
    throw v1

    .line 52
    :catchall_1
    move-exception v0

    .line 53
    sget-object v1, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 54
    .line 55
    monitor-enter v1

    .line 56
    :try_start_3
    sput-object v3, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 57
    .line 58
    sput-boolean v2, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 59
    .line 60
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 61
    .line 62
    monitor-exit v1

    .line 63
    throw v0

    .line 64
    :catchall_2
    move-exception v0

    .line 65
    monitor-exit v1

    .line 66
    throw v0

    .line 67
    :catch_1
    sget-object v0, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 68
    .line 69
    monitor-enter v0

    .line 70
    :try_start_4
    sput-object v3, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 71
    .line 72
    sput-boolean v2, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 73
    .line 74
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 75
    .line 76
    monitor-exit v0

    .line 77
    :goto_0
    return-void

    .line 78
    :catchall_3
    move-exception v1

    .line 79
    monitor-exit v0

    .line 80
    throw v1
.end method

.method public static final u(Lt8/c;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 18
    .line 19
    iget-object v1, v0, Ls8/g;->h:LF/a;

    .line 20
    .line 21
    invoke-virtual {v1, p0}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    iget-object v0, v0, Ls8/g;->h:LF/a;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, LAh/b;

    .line 34
    .line 35
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 36
    .line 37
    .line 38
    :cond_0
    sget-object v0, Lcom/apple/android/music/download/controller/a;->f:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method
