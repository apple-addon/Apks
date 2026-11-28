.class public LC5/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx1/d;


# instance fields
.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LC5/e;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroid/content/Context;

.field public f:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

.field public g:LC5/f;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LC5/f;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public j:Lcom/auraudio/music/widget/t;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;Lcom/auraudio/music/widget/t;)V
    .locals 1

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
    iput-object v0, p0, LC5/d;->h:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LC5/d;->i:Ljava/util/List;

    .line 17
    .line 18
    iput-object p1, p0, LC5/d;->e:Landroid/content/Context;

    .line 19
    .line 20
    iput-object p2, p0, LC5/d;->f:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 21
    .line 22
    iput-object p3, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 23
    .line 24
    new-instance p1, LC5/f;

    .line 25
    .line 26
    invoke-direct {p1}, LC5/f;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LC5/d;->g:LC5/f;

    .line 30
    .line 31
    new-instance p1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LC5/d;->d:Ljava/util/List;

    .line 37
    .line 38
    invoke-virtual {p0}, LC5/d;->B()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static synthetic p(LC5/d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC5/d;->y(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q(LC5/d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC5/d;->A(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(LC5/d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC5/d;->z(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(LC5/d;)Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;
    .locals 0

    .line 1
    iget-object p0, p0, LC5/d;->f:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final synthetic A(Ljava/util/List;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/MenuListTool;->stringList2IntegerList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, LC5/d;->d:Ljava/util/List;

    .line 17
    .line 18
    new-instance v2, LC5/e;

    .line 19
    .line 20
    int-to-long v3, v0

    .line 21
    new-instance v5, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v6, ""

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const v6, 0x7f080228

    .line 43
    .line 44
    .line 45
    invoke-direct {v2, v3, v4, v5, v6}, LC5/e;-><init>(JLjava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object p1, p0, LC5/d;->g:LC5/f;

    .line 55
    .line 56
    iget-object v0, p0, LC5/d;->d:Ljava/util/List;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, LC5/f;->e(Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, LC5/d;->h:Ljava/util/List;

    .line 62
    .line 63
    iget-object v0, p0, LC5/d;->g:LC5/f;

    .line 64
    .line 65
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/widget/t;->m()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LC5/a;

    .line 15
    .line 16
    invoke-direct {v1, p0}, LC5/a;-><init>(LC5/d;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getLocalAudioMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/widget/t;->m()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x3

    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, LC5/b;

    .line 37
    .line 38
    invoke-direct {v1, p0}, LC5/b;-><init>(LC5/d;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getOnlineSourceMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, LC5/c;

    .line 50
    .line 51
    invoke-direct {v1, p0}, LC5/c;-><init>(LC5/d;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getListMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public final C(Landroid/view/View;)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x10
    .end annotation

    .line 1
    return-void
.end method

.method public final D(Landroid/widget/LinearLayout;)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x10
    .end annotation

    .line 1
    return-void
.end method

.method public a(III)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC5/d;->v(I)LC5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2, p3}, LC5/f;->f(II)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, LC5/d;->x(I)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, LC5/d;->i:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, LC5/e;

    .line 33
    .line 34
    iget-object p3, p0, LC5/d;->i:Ljava/util/List;

    .line 35
    .line 36
    invoke-virtual {p2}, LC5/e;->c()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-static {p2}, Ljava/lang/Integer;->decode(Ljava/lang/String;)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-interface {p3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object p1, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/widget/t;->m()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    const/4 p2, 0x1

    .line 55
    if-ne p1, p2, :cond_1

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object p2, p0, LC5/d;->i:Ljava/util/List;

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveLocalMenuStringListForIntegerList(Ljava/util/List;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    iget-object p1, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/widget/t;->m()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    const/4 p2, 0x3

    .line 74
    if-ne p1, p2, :cond_2

    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object p2, p0, LC5/d;->i:Ljava/util/List;

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveOnlineSrouceMenuStringListForIntegerList(Ljava/util/List;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iget-object p2, p0, LC5/d;->i:Ljava/util/List;

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveListMenuStringListForIntegerList(Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    return-void
.end method

.method public b()I
    .locals 1

    .line 1
    iget-object v0, p0, LC5/d;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public d(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC5/d;->x(I)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public e(II)V
    .locals 1

    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LC5/d;->v(I)LC5/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, v0}, LC5/d;->v(I)LC5/f;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, p2}, LC5/f;->d(I)LC5/e;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, LC5/f;->a(LC5/e;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public f()V
    .locals 5

    .line 1
    iget-object v0, p0, LC5/d;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, LC5/f;

    .line 19
    .line 20
    add-int/lit8 v3, v1, 0x1

    .line 21
    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v4, "Page"

    .line 27
    .line 28
    invoke-static {v4, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, LC5/f;->c()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_0

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, LC5/e;

    .line 50
    .line 51
    const-string v4, "Item"

    .line 52
    .line 53
    invoke-virtual {v2}, LC5/e;->c()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v4, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    move v1, v3

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    return-void
.end method

.method public g(II)V
    .locals 2

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    invoke-virtual {p0}, LC5/d;->b()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LC5/d;->v(I)LC5/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, v0}, LC5/d;->v(I)LC5/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, p2}, LC5/f;->d(I)LC5/e;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, LC5/f;->a(LC5/e;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public h(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public i(II)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LC5/d;->x(I)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x1

    .line 11
    if-gt v2, v3, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, LC5/d;->e:Landroid/content/Context;

    .line 14
    .line 15
    const p2, 0x7f1301e8

    .line 16
    .line 17
    .line 18
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p0, p1}, LC5/d;->v(I)LC5/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p2}, LC5/f;->b(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, LC5/d;->f:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 34
    .line 35
    invoke-virtual {p1}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->l()V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LC5/d;->i:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 41
    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_1

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    check-cast p2, LC5/e;

    .line 58
    .line 59
    iget-object v1, p0, LC5/d;->i:Ljava/util/List;

    .line 60
    .line 61
    invoke-virtual {p2}, LC5/e;->c()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-static {p2}, Ljava/lang/Integer;->decode(Ljava/lang/String;)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iget-object p1, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/widget/t;->m()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-ne p1, v3, :cond_2

    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iget-object p2, p0, LC5/d;->i:Ljava/util/List;

    .line 86
    .line 87
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveLocalMenuStringListForIntegerList(Ljava/util/List;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    iget-object p1, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/auraudio/music/widget/t;->m()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    const/4 p2, 0x3

    .line 98
    if-ne p1, p2, :cond_3

    .line 99
    .line 100
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iget-object p2, p0, LC5/d;->i:Ljava/util/List;

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveOnlineSrouceMenuStringListForIntegerList(Ljava/util/List;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iget-object p2, p0, LC5/d;->i:Ljava/util/List;

    .line 115
    .line 116
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveListMenuStringListForIntegerList(Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object p2, p0, LC5/d;->e:Landroid/content/Context;

    .line 124
    .line 125
    const-string v1, "is_need_updata_audio_menulist_when_is_ShowGuidView"

    .line 126
    .line 127
    invoke-virtual {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_4

    .line 132
    .line 133
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    iget-object p2, p0, LC5/d;->e:Landroid/content/Context;

    .line 138
    .line 139
    invoke-virtual {p1, v1, v0, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 140
    .line 141
    .line 142
    :cond_4
    iget-object p1, p0, LC5/d;->j:Lcom/auraudio/music/widget/t;

    .line 143
    .line 144
    if-eqz p1, :cond_5

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/auraudio/music/widget/t;->c()V

    .line 147
    .line 148
    .line 149
    :cond_5
    return-void
.end method

.method public j()I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public l()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public m(II)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public n()I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    return v0
.end method

.method public o(II)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, LC5/d;->u(II)LC5/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LC5/d;->e:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const v2, 0x7f0d02cd

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const v2, 0x7f0a0870

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/TextView;

    .line 27
    .line 28
    iget-object v3, p0, LC5/d;->e:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v0}, LC5/e;->c()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {v3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    rem-int/lit8 v0, p1, 0x2

    .line 50
    .line 51
    if-nez v0, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0, v1}, LC5/d;->C(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-virtual {v1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 58
    .line 59
    .line 60
    new-instance v0, LC5/d$a;

    .line 61
    .line 62
    invoke-direct {v0, p0, p1, p2}, LC5/d$a;-><init>(LC5/d;II)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    new-instance p1, LC5/d$b;

    .line 69
    .line 70
    invoke-direct {p1, p0}, LC5/d$b;-><init>(LC5/d;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    return-object v1
.end method

.method public t(Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, LC5/d;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LC5/d;->d:Ljava/util/List;

    .line 8
    .line 9
    new-instance v2, LC5/e;

    .line 10
    .line 11
    int-to-long v3, v0

    .line 12
    const v0, 0x7f080228

    .line 13
    .line 14
    .line 15
    invoke-direct {v2, v3, v4, p1, v0}, LC5/e;-><init>(JLjava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LC5/d;->g:LC5/f;

    .line 22
    .line 23
    iget-object v0, p0, LC5/d;->d:Ljava/util/List;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LC5/f;->e(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LC5/d;->f:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 29
    .line 30
    invoke-virtual {p1}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->l()V

    .line 31
    .line 32
    .line 33
    new-instance p1, Landroid/content/Intent;

    .line 34
    .line 35
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lcom/auraudio/music/ui/fragment/N0;->T1:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, LC5/d;->e:Landroid/content/Context;

    .line 44
    .line 45
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final u(II)LC5/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC5/d;->x(I)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LC5/e;

    .line 10
    .line 11
    return-object p1
.end method

.method public final v(I)LC5/f;
    .locals 1

    .line 1
    iget-object v0, p0, LC5/d;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LC5/f;

    .line 8
    .line 9
    return-object p1
.end method

.method public final w()V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/ui/fragment/N0;->I1:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, LC5/d;->e:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntegerArray(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_3

    .line 21
    .line 22
    iget-object v2, p0, LC5/d;->e:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->isLogin()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/high16 v3, 0x7f130000

    .line 33
    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/lang/Integer;

    .line 41
    .line 42
    const v4, 0x7f130203

    .line 43
    .line 44
    .line 45
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v2, v4}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_2

    .line 54
    .line 55
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Ljava/lang/Integer;

    .line 60
    .line 61
    const v4, 0x7f13022d

    .line 62
    .line 63
    .line 64
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v2, v4}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-nez v2, :cond_2

    .line 73
    .line 74
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v2, v4}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_0

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_0
    iget-object v2, p0, LC5/d;->e:Landroid/content/Context;

    .line 92
    .line 93
    const-string v4, "UMENG_CHANNEL"

    .line 94
    .line 95
    invoke-static {v2, v4}, Lcom/auraudio/music/tools/Util;->getAppMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const-string v4, "GooglePlay"

    .line 100
    .line 101
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_1

    .line 106
    .line 107
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Ljava/lang/Integer;

    .line 112
    .line 113
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v2, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_1

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_1
    iget-object v2, p0, LC5/d;->d:Ljava/util/List;

    .line 125
    .line 126
    new-instance v3, LC5/e;

    .line 127
    .line 128
    int-to-long v4, v1

    .line 129
    new-instance v6, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v7, ""

    .line 142
    .line 143
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    const v7, 0x7f080228

    .line 151
    .line 152
    .line 153
    invoke-direct {v3, v4, v5, v6, v7}, LC5/e;-><init>(JLjava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_3
    iget-object v0, p0, LC5/d;->g:LC5/f;

    .line 164
    .line 165
    iget-object v1, p0, LC5/d;->d:Ljava/util/List;

    .line 166
    .line 167
    invoke-virtual {v0, v1}, LC5/f;->e(Ljava/util/List;)V

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, LC5/d;->h:Ljava/util/List;

    .line 171
    .line 172
    iget-object v1, p0, LC5/d;->g:LC5/f;

    .line 173
    .line 174
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    :cond_4
    return-void
.end method

.method public final x(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "LC5/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC5/d;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-le v0, p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LC5/d;->h:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, LC5/f;

    .line 16
    .line 17
    invoke-virtual {p1}, LC5/f;->c()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final synthetic y(Ljava/util/List;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/MenuListTool;->stringList2IntegerList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, LC5/d;->d:Ljava/util/List;

    .line 17
    .line 18
    new-instance v2, LC5/e;

    .line 19
    .line 20
    int-to-long v3, v0

    .line 21
    new-instance v5, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v6, ""

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const v6, 0x7f080228

    .line 43
    .line 44
    .line 45
    invoke-direct {v2, v3, v4, v5, v6}, LC5/e;-><init>(JLjava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object p1, p0, LC5/d;->g:LC5/f;

    .line 55
    .line 56
    iget-object v0, p0, LC5/d;->d:Ljava/util/List;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, LC5/f;->e(Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, LC5/d;->h:Ljava/util/List;

    .line 62
    .line 63
    iget-object v0, p0, LC5/d;->g:LC5/f;

    .line 64
    .line 65
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final synthetic z(Ljava/util/List;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/MenuListTool;->stringList2IntegerList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, LC5/d;->d:Ljava/util/List;

    .line 17
    .line 18
    new-instance v2, LC5/e;

    .line 19
    .line 20
    int-to-long v3, v0

    .line 21
    new-instance v5, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v6, ""

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const v6, 0x7f080228

    .line 43
    .line 44
    .line 45
    invoke-direct {v2, v3, v4, v5, v6}, LC5/e;-><init>(JLjava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object p1, p0, LC5/d;->g:LC5/f;

    .line 55
    .line 56
    iget-object v0, p0, LC5/d;->d:Ljava/util/List;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, LC5/f;->e(Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, LC5/d;->h:Ljava/util/List;

    .line 62
    .line 63
    iget-object v0, p0, LC5/d;->g:LC5/f;

    .line 64
    .line 65
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    return-void
.end method
