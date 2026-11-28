.class public Lcom/auraudio/music/online/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Lorg/apache/log4j/Logger;

.field public static e:Lcom/auraudio/music/online/h;


# instance fields
.field public a:LG2/n;

.field public b:Landroid/content/Context;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/online/h;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/online/h;->d:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/online/h;->b:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {p1}, LH2/t;->a(Landroid/content/Context;)LG2/n;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/online/h;->a:LG2/n;

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/online/df/DingFangProvider;

    .line 22
    .line 23
    invoke-direct {v0, p2}, Lcom/auraudio/music/online/df/DingFangProvider;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 30
    .line 31
    new-instance v0, Lc6/d;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/online/h;->b:Landroid/content/Context;

    .line 34
    .line 35
    invoke-direct {v0, v1}, Lc6/d;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 42
    .line 43
    new-instance v0, Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/online/h;->b:Landroid/content/Context;

    .line 46
    .line 47
    invoke-direct {v0, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;-><init>(Landroid/content/Context;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 54
    .line 55
    new-instance v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/online/h;->b:Landroid/content/Context;

    .line 58
    .line 59
    invoke-direct {v0, v1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 66
    .line 67
    new-instance v0, Lb6/a;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/online/h;->b:Landroid/content/Context;

    .line 70
    .line 71
    invoke-direct {v0, v1, p2}, Lb6/a;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    sget-object p1, Lcom/auraudio/music/online/h;->d:Lorg/apache/log4j/Logger;

    .line 78
    .line 79
    const-string p2, "HibyOnlineManager create success!"

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    if-eqz p2, :cond_0

    .line 95
    .line 96
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    check-cast p2, Lcom/auraudio/music/online/k;

    .line 101
    .line 102
    sget-object v0, Lcom/auraudio/music/online/h;->d:Lorg/apache/log4j/Logger;

    .line 103
    .line 104
    new-instance v1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v2, "    provider:"

    .line 110
    .line 111
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-interface {p2}, Lcom/auraudio/music/online/k;->getProviderId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {v0, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_0
    return-void
.end method

.method public static a()Lcom/auraudio/music/online/h;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/online/h;->e:Lcom/auraudio/music/online/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static declared-synchronized d(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/online/h;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/online/h;->e:Lcom/auraudio/music/online/h;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/online/h;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/online/h;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v1, Lcom/auraudio/music/online/h;->e:Lcom/auraudio/music/online/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0

    .line 23
    throw p0
.end method


# virtual methods
.method public b(Ljava/lang/String;)Lcom/auraudio/music/online/k;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/h;->c:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/auraudio/music/online/k;

    .line 22
    .line 23
    invoke-interface {v2}, Lcom/auraudio/music/online/k;->getProviderId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    return-object v2

    .line 36
    :cond_2
    return-object v0
.end method

.method public c()LG2/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/h;->a:LG2/n;

    .line 2
    .line 3
    return-object v0
.end method
