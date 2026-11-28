.class public Le6/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/h;->X1(ZZ)V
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
.field public final synthetic a:Le6/h;


# direct methods
.method public constructor <init>(Le6/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 4

    .line 1
    iget-object v0, p0, Le6/h$a;->a:Le6/h;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 14
    .line 15
    invoke-static {v0, p1}, Le6/h;->z1(Le6/h;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 19
    .line 20
    invoke-static {p1}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    :goto_0
    iget-object v1, p0, Le6/h$a;->a:Le6/h;

    .line 29
    .line 30
    invoke-static {v1}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-ge p1, v1, :cond_0

    .line 39
    .line 40
    iget-object v1, p0, Le6/h$a;->a:Le6/h;

    .line 41
    .line 42
    invoke-static {v1}, Le6/h;->A1(Le6/h;)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    add-int/2addr v1, p1

    .line 47
    iget-object v2, p0, Le6/h$a;->a:Le6/h;

    .line 48
    .line 49
    invoke-static {v2}, Le6/h;->M1(Le6/h;)Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget-object v3, p0, Le6/h$a;->a:Le6/h;

    .line 58
    .line 59
    invoke-static {v3}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-interface {v3, p1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-interface {v2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    add-int/lit8 p1, p1, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 74
    .line 75
    invoke-static {p1}, Le6/h;->N1(Le6/h;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 83
    .line 84
    invoke-static {p1}, Le6/h;->N1(Le6/h;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object v1, p0, Le6/h$a;->a:Le6/h;

    .line 89
    .line 90
    invoke-static {v1}, Le6/h;->M1(Le6/h;)Ljava/util/Map;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-interface {p1, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 102
    .line 103
    invoke-static {p1}, Le6/h;->O1(Le6/h;)Lf6/c;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object v1, p0, Le6/h$a;->a:Le6/h;

    .line 108
    .line 109
    invoke-static {v1}, Le6/h;->N1(Le6/h;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {p1, v1}, Lf6/c;->setData(Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 117
    .line 118
    invoke-static {p1, v0}, Le6/h;->Q1(Le6/h;Z)Z

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 122
    .line 123
    invoke-static {p1}, Le6/h;->S1(Le6/h;)Landroid/widget/ProgressBar;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    const/16 v0, 0x8

    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Le6/h;->Q1(Le6/h;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Le6/h$a;->a:Le6/h;

    .line 8
    .line 9
    invoke-static {p1}, Le6/h;->S1(Le6/h;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Le6/h$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
