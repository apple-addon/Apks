.class Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;->subscribe(Lja/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$2:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;

.field final synthetic val$emitter:Lja/D;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;Lja/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->this$2:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->val$emitter:Lja/D;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->val$emitter:Lja/D;

    .line 49
    .line 50
    invoke-interface {p1, v0}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->val$emitter:Lja/D;

    .line 54
    .line 55
    invoke-interface {p1}, Lja/k;->onComplete()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    invoke-static {v1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$3;

    .line 64
    .line 65
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$3;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$1;

    .line 89
    .line 90
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$2;

    .line 94
    .line 95
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1$2;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->val$emitter:Lja/D;

    .line 103
    .line 104
    invoke-interface {p1, v0}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6$1$1;->val$emitter:Lja/D;

    .line 108
    .line 109
    invoke-interface {p1}, Lja/k;->onComplete()V

    .line 110
    .line 111
    .line 112
    return-void
.end method
