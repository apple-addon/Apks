.class public final synthetic Ls8/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Z

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/c;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/c;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-boolean p3, p0, Ls8/c;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Ls8/c;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Ls8/c;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/c;->b:Landroid/content/Context;

    .line 4
    .line 5
    iget-boolean v2, p0, Ls8/c;->c:Z

    .line 6
    .line 7
    iget-boolean p0, p0, Ls8/c;->d:Z

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isAvailable()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v1, Lcom/apple/android/music/common/event/ShowSongRevokedDialogEvent;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    invoke-static {}, Lja/U;->c()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->isExplicit()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance v0, Lcom/apple/android/music/download/events/ShowDownloadExplicitDialog;

    .line 57
    .line 58
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_1
    sget-object v3, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    instance-of v3, v1, LB8/b;

    .line 73
    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    check-cast v1, LB8/b;

    .line 77
    .line 78
    sget-object v3, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 79
    .line 80
    if-eqz v3, :cond_2

    .line 81
    .line 82
    invoke-virtual {v3, v1}, Lcom/apple/android/music/download/controller/DownloadService$d;->c(LB8/b;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    sget-object v3, Lcom/apple/android/music/download/controller/a;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 87
    .line 88
    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    :cond_3
    :goto_0
    invoke-static {v0}, LF9/o;->x(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    new-instance v3, Ls8/d;

    .line 96
    .line 97
    invoke-direct {v3, v2, v0, p0}, Ls8/d;-><init>(ZLcom/apple/android/music/model/BaseContentItem;Z)V

    .line 98
    .line 99
    .line 100
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {v1, v3, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0
.end method
