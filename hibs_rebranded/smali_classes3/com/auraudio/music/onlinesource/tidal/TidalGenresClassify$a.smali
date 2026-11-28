.class public Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->testGetArtistGroup()V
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
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-class v1, Lcom/auraudio/music/online/tidal/EditorialClassify;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->x3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->y3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Landroid/widget/ListView;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->z3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Landroid/widget/ProgressBar;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/16 v0, 0x8

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;->z3(Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;)Landroid/widget/ProgressBar;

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
