.class public Lm6/n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/n;->V1(Z)V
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

.field public final synthetic b:Lm6/n;


# direct methods
.method public constructor <init>(Lm6/n;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 2
    .line 3
    iput-boolean p2, p0, Lm6/n$a;->a:Z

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
    iget-object v0, p0, Lm6/n$a;->b:Lm6/n;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean;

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
    invoke-static {v0, p1}, Lm6/n;->z1(Lm6/n;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 19
    .line 20
    invoke-static {p1}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    iget-boolean p1, p0, Lm6/n$a;->a:Z

    .line 28
    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 32
    .line 33
    invoke-static {p1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-lez p1, :cond_0

    .line 42
    .line 43
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 44
    .line 45
    invoke-static {p1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 50
    .line 51
    .line 52
    :cond_0
    const/4 p1, 0x0

    .line 53
    :goto_0
    iget-object v1, p0, Lm6/n$a;->b:Lm6/n;

    .line 54
    .line 55
    invoke-static {v1}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-ge p1, v1, :cond_1

    .line 64
    .line 65
    iget-object v1, p0, Lm6/n$a;->b:Lm6/n;

    .line 66
    .line 67
    invoke-static {v1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, Lm6/n$a;->b:Lm6/n;

    .line 72
    .line 73
    invoke-static {v2}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-interface {v2, p1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    add-int/lit8 p1, p1, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 88
    .line 89
    invoke-static {p1}, Lm6/n;->H1(Lm6/n;)Lo6/e;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iget-object v1, p0, Lm6/n$a;->b:Lm6/n;

    .line 94
    .line 95
    invoke-static {v1}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p1, v1}, Lo6/e;->setData(Ljava/util/List;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 103
    .line 104
    invoke-static {p1, v0}, Lm6/n;->N1(Lm6/n;Z)Z

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 108
    .line 109
    invoke-static {p1}, Lm6/n;->O1(Lm6/n;)Landroid/widget/ProgressBar;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    const/16 v0, 0x8

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lm6/n;->N1(Lm6/n;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lm6/n$a;->b:Lm6/n;

    .line 8
    .line 9
    invoke-static {p1}, Lm6/n;->O1(Lm6/n;)Landroid/widget/ProgressBar;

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
    invoke-virtual {p0, p1}, Lm6/n$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
