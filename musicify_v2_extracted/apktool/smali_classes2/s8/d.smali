.class public final synthetic Ls8/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(ZLcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ls8/d;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Ls8/d;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    iput-boolean p3, p0, Ls8/d;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    instance-of v0, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    if-eqz v0, :cond_5

    .line 28
    .line 29
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {v1}, LF9/o;->q(I)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    iget-boolean v2, p0, Ls8/d;->a:Z

    .line 40
    .line 41
    iget-object v3, p0, Ls8/d;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 42
    .line 43
    iget-boolean p0, p0, Ls8/d;->c:Z

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 48
    .line 49
    .line 50
    move-result-wide v4

    .line 51
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const/4 v4, 0x1

    .line 60
    invoke-static {p1, v1, v4}, LF9/o;->p(ILjava/lang/Object;Z)Lzh/m;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p1, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v1, Ls8/e;

    .line 73
    .line 74
    invoke-direct {v1, v2, v0, v3, p0}, Ls8/e;-><init>(ZLcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p1, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_2
    if-nez v2, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-nez v1, :cond_3

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_3

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_4
    :goto_1
    sget-object p1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    invoke-static {v3, p0}, Lcom/apple/android/music/download/controller/a;->e(Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 113
    .line 114
    .line 115
    :cond_5
    :goto_2
    return-void
.end method
