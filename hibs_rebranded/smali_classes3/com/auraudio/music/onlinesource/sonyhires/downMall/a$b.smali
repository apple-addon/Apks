.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->x()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/Map;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/util/Map;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->a:Ljava/util/Map;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->b:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->a:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/Integer;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->a:Ljava/util/Map;

    .line 32
    .line 33
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 38
    .line 39
    invoke-direct {v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 40
    .line 41
    .line 42
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 45
    .line 46
    invoke-direct {v3, v4, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 50
    .line 51
    .line 52
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 53
    .line 54
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 63
    .line 64
    if-eqz v0, :cond_0

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->h(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 67
    .line 68
    .line 69
    const-string v3, "wait_download"

    .line 70
    .line 71
    invoke-virtual {v0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->j(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 75
    .line 76
    invoke-static {v0, v3, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->b:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->b:Ljava/util/List;

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->addDownloadTasks(Ljava/util/List;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 96
    .line 97
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->p(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 102
    .line 103
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->q(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const v1, 0x7f130655

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    return-void
.end method
