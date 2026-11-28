.class public Le6/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/e;->V1(Z)V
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

.field public final synthetic b:Le6/e;


# direct methods
.method public constructor <init>(Le6/e;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Le6/e$a;->b:Le6/e;

    .line 2
    .line 3
    iput-boolean p2, p0, Le6/e$a;->a:Z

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
    .locals 3

    .line 1
    iget-object v0, p0, Le6/e$a;->b:Le6/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean;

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
    invoke-static {v0, p1}, Le6/e;->z1(Le6/e;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 16
    .line 17
    .line 18
    iget-boolean p1, p0, Le6/e$a;->a:Z

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Le6/e$a;->b:Le6/e;

    .line 23
    .line 24
    invoke-static {p1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-lez p1, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Le6/e$a;->b:Le6/e;

    .line 35
    .line 36
    invoke-static {p1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object p1, p0, Le6/e$a;->b:Le6/e;

    .line 44
    .line 45
    invoke-static {p1}, Le6/e;->y1(Le6/e;)Lcom/auraudio/music/online/onlinesource/b;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    new-instance p1, Ljava/lang/Exception;

    .line 52
    .line 53
    const-string v0, "bean=null"

    .line 54
    .line 55
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Le6/e$a;->onError(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    const/4 p1, 0x0

    .line 63
    const/4 v0, 0x0

    .line 64
    :goto_0
    iget-object v1, p0, Le6/e$a;->b:Le6/e;

    .line 65
    .line 66
    invoke-static {v1}, Le6/e;->y1(Le6/e;)Lcom/auraudio/music/online/onlinesource/b;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-ge v0, v1, :cond_2

    .line 75
    .line 76
    iget-object v1, p0, Le6/e$a;->b:Le6/e;

    .line 77
    .line 78
    invoke-static {v1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v2, p0, Le6/e$a;->b:Le6/e;

    .line 83
    .line 84
    invoke-static {v2}, Le6/e;->y1(Le6/e;)Lcom/auraudio/music/online/onlinesource/b;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-interface {v2, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    add-int/lit8 v0, v0, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    iget-object v0, p0, Le6/e$a;->b:Le6/e;

    .line 99
    .line 100
    invoke-static {v0}, Le6/e;->H1(Le6/e;)Lf6/b;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget-object v1, p0, Le6/e$a;->b:Le6/e;

    .line 105
    .line 106
    invoke-static {v1}, Le6/e;->A1(Le6/e;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v0, v1}, Lf6/b;->setData(Ljava/util/List;)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Le6/e$a;->b:Le6/e;

    .line 114
    .line 115
    const/4 v1, 0x0

    .line 116
    invoke-static {v0, v1}, Le6/e;->M1(Le6/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Le6/e$a;->b:Le6/e;

    .line 120
    .line 121
    invoke-static {v0, p1}, Le6/e;->O1(Le6/e;Z)Z

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Le6/e$a;->b:Le6/e;

    .line 125
    .line 126
    invoke-static {p1}, Le6/e;->P1(Le6/e;)Landroid/widget/ProgressBar;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    const/16 v0, 0x8

    .line 131
    .line 132
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Le6/e$a;->b:Le6/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Le6/e;->O1(Le6/e;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Le6/e$a;->b:Le6/e;

    .line 8
    .line 9
    invoke-static {p1}, Le6/e;->P1(Le6/e;)Landroid/widget/ProgressBar;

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
    invoke-virtual {p0, p1}, Le6/e$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
