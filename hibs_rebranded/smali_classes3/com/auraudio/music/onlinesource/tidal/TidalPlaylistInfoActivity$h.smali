.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->Q3(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lc6/b;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->M:Ljava/util/Map;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getOffset()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->M:Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lcom/auraudio/music/online/onlinesource/b;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    :goto_0
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-ge v2, v3, :cond_0

    .line 71
    .line 72
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 73
    .line 74
    iget-object v3, v3, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {v1, v2}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    add-int/lit8 v2, v2, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 87
    .line 88
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 93
    .line 94
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 99
    .line 100
    iget-object v2, v2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->L:Ljava/util/List;

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Lp6/d;->k(Ljava/util/List;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v0, v1}, Lp6/d;->q(Ljava/util/List;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 110
    .line 111
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getTotalNumberOfItems()I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    invoke-virtual {v0, p1}, Lp6/d;->r(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 123
    .line 124
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->a:Z

    .line 125
    .line 126
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->C3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;Z)V

    .line 127
    .line 128
    .line 129
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 130
    .line 131
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->D3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->D3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$h;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
