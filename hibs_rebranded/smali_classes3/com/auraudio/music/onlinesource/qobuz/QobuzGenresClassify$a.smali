.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;->testGetArtistGroup()V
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
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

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
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onSuccess: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "QobuzGenresClassify"

    .line 23
    .line 24
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 28
    .line 29
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-class v1, Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;

    .line 34
    .line 35
    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;

    .line 40
    .line 41
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;->w3(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;)Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;->x3(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;)Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;->y3(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;)Landroid/widget/ListView;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/4 v0, 0x0

    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 64
    .line 65
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;->z3(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;)Landroid/widget/ProgressBar;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const/16 v0, 0x8

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;->z3(Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
