.class public Lm6/f$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/f;->V1(Z)V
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

.field public final synthetic b:Lm6/f;


# direct methods
.method public constructor <init>(Lm6/f;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm6/f$c;->b:Lm6/f;

    .line 2
    .line 3
    iput-boolean p2, p0, Lm6/f$c;->a:Z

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
    iget-object v0, p0, Lm6/f$c;->b:Lm6/f;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalArtistListBean;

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
    invoke-static {v0, p1}, Lm6/f;->z1(Lm6/f;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 16
    .line 17
    .line 18
    iget-boolean p1, p0, Lm6/f$c;->a:Z

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lm6/f$c;->b:Lm6/f;

    .line 23
    .line 24
    invoke-static {p1}, Lm6/f;->A1(Lm6/f;)Ljava/util/List;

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
    iget-object p1, p0, Lm6/f$c;->b:Lm6/f;

    .line 35
    .line 36
    invoke-static {p1}, Lm6/f;->A1(Lm6/f;)Ljava/util/List;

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
    const/4 p1, 0x0

    .line 44
    const/4 v0, 0x0

    .line 45
    :goto_0
    iget-object v1, p0, Lm6/f$c;->b:Lm6/f;

    .line 46
    .line 47
    invoke-static {v1}, Lm6/f;->y1(Lm6/f;)Lcom/auraudio/music/online/onlinesource/b;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-ge v0, v1, :cond_1

    .line 56
    .line 57
    iget-object v1, p0, Lm6/f$c;->b:Lm6/f;

    .line 58
    .line 59
    invoke-static {v1}, Lm6/f;->A1(Lm6/f;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object v2, p0, Lm6/f$c;->b:Lm6/f;

    .line 64
    .line 65
    invoke-static {v2}, Lm6/f;->y1(Lm6/f;)Lcom/auraudio/music/online/onlinesource/b;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {v2, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    add-int/lit8 v0, v0, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    iget-object v0, p0, Lm6/f$c;->b:Lm6/f;

    .line 80
    .line 81
    invoke-static {v0}, Lm6/f;->H1(Lm6/f;)Lo6/d;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iget-object v1, p0, Lm6/f$c;->b:Lm6/f;

    .line 86
    .line 87
    invoke-static {v1}, Lm6/f;->A1(Lm6/f;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0, v1}, Lo6/d;->setData(Ljava/util/List;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lm6/f$c;->b:Lm6/f;

    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    invoke-static {v0, v1}, Lm6/f;->M1(Lm6/f;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lm6/f$c;->b:Lm6/f;

    .line 101
    .line 102
    invoke-static {v0, p1}, Lm6/f;->O1(Lm6/f;Z)Z

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lm6/f$c;->b:Lm6/f;

    .line 106
    .line 107
    invoke-static {p1}, Lm6/f;->P1(Lm6/f;)Landroid/widget/ProgressBar;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const/16 v0, 0x8

    .line 112
    .line 113
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onError: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "TidalArtistInfoFragment"

    .line 23
    .line 24
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lm6/f$c;->b:Lm6/f;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p1, v0}, Lm6/f;->O1(Lm6/f;Z)Z

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lm6/f$c;->b:Lm6/f;

    .line 34
    .line 35
    invoke-static {p1}, Lm6/f;->P1(Lm6/f;)Landroid/widget/ProgressBar;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/16 v0, 0x8

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/f$c;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
