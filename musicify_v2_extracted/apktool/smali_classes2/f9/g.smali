.class public final Lf9/g;
.super Lcom/apple/android/music/common/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf9/g$c;
    }
.end annotation


# instance fields
.field public final d:Landroid/content/Context;

.field public e:Lcom/apple/android/music/common/w0;

.field public f:Lcom/apple/android/music/common/w0;

.field public g:Lcom/apple/android/music/common/w0;

.field public h:Lcom/apple/android/music/common/w0;

.field public j:Lf9/b;

.field public k:Z

.field public l:Z

.field public x:Z

.field public y:Lcom/apple/android/music/common/w0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Lf9/a;Lcom/apple/android/music/common/w0;)V
    .locals 6

    const v5, 0x7f140861

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v5}, Lf9/g;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Lf9/a;Lcom/apple/android/music/common/w0;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Lf9/a;Lcom/apple/android/music/common/w0;I)V
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/common/g;-><init>()V

    .line 3
    iput-object p1, p0, Lf9/g;->d:Landroid/content/Context;

    .line 4
    invoke-virtual {p0, p3}, Lf9/g;->t(Lf9/a;)V

    const p3, 0x7f14092e

    .line 5
    invoke-virtual {p1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p3

    .line 6
    iget-boolean v2, p0, Lf9/g;->x:Z

    if-eqz v2, :cond_0

    const p3, 0x7f1407f4

    .line 7
    invoke-virtual {p1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p3

    .line 8
    :cond_0
    new-instance v2, Lcom/apple/android/music/common/J;

    new-instance v3, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    invoke-direct {v3, p3}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 9
    invoke-direct {v2, v3, v1}, Lcom/apple/android/music/common/w0;-><init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V

    .line 10
    iput-object v2, p0, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    .line 11
    new-instance p3, Lf9/g$a;

    .line 12
    new-instance v2, Lf9/h;

    invoke-direct {v2, p0}, Lf9/h;-><init>(Lf9/g;)V

    .line 13
    invoke-direct {p3, v2, v0}, Lcom/apple/android/music/common/w0;-><init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V

    .line 14
    iput-object p3, p0, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    if-nez p4, :cond_1

    .line 15
    new-instance p3, Lf9/g$c;

    new-instance p4, Lcom/apple/android/music/model/BaseCollectionItemView;

    invoke-direct {p4}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 16
    invoke-direct {p3, p4, v1}, Lcom/apple/android/music/common/w0;-><init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V

    .line 17
    iput-object p0, p3, Lf9/g$c;->c:Lf9/g;

    .line 18
    iput-object p3, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 19
    iput-boolean v0, p3, Lcom/apple/android/music/common/w0;->b:Z

    goto :goto_0

    .line 20
    :cond_1
    iput-object p4, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 21
    :goto_0
    iget-object p3, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    if-nez p3, :cond_2

    .line 22
    new-instance p3, Lf9/g$b;

    new-instance p4, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    invoke-virtual {p1, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p5

    invoke-direct {p4, p5}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-direct {p3, p4, v1}, Lcom/apple/android/music/common/w0;-><init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V

    .line 24
    iput-object p3, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    .line 25
    :cond_2
    new-instance p3, Lf9/b;

    const/4 p4, 0x0

    invoke-direct {p3, p1, p2, p4, v0}, Lf9/b;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;I)V

    iput-object p3, p0, Lf9/g;->j:Lf9/b;

    .line 26
    iget-object p1, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    invoke-virtual {p3}, Lf9/b;->isEnabled()Z

    move-result p2

    .line 27
    iput-boolean p2, p1, Lcom/apple/android/music/common/w0;->b:Z

    .line 28
    new-instance p1, Ljava/util/ArrayList;

    iget-object p2, p0, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    iget-object p3, p0, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    iget-object p4, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    iget-object p5, p0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    iget-object v2, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    iget-object v3, p0, Lf9/g;->j:Lf9/b;

    const/4 v4, 0x6

    new-array v4, v4, [Lcom/apple/android/music/common/w0;

    aput-object p2, v4, v0

    aput-object p3, v4, v1

    const/4 p2, 0x2

    aput-object p4, v4, p2

    const/4 p2, 0x3

    aput-object p5, v4, p2

    const/4 p2, 0x4

    aput-object v2, v4, p2

    const/4 p2, 0x5

    aput-object v3, v4, p2

    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 29
    iput-object p1, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 8

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/common/g;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v0

    .line 3
    instance-of v1, v0, Lf9/g;

    if-eqz v1, :cond_1

    .line 4
    move-object v1, v0

    check-cast v1, Lf9/g;

    .line 5
    iget-object v2, p0, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/g;->o(Lcom/apple/android/music/common/w0;)I

    move-result v2

    .line 6
    iget-object v3, p0, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/g;->o(Lcom/apple/android/music/common/w0;)I

    move-result v3

    .line 7
    iget-object v4, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/g;->o(Lcom/apple/android/music/common/w0;)I

    move-result v4

    .line 8
    iget-object v5, p0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, v5}, Lcom/apple/android/music/common/g;->o(Lcom/apple/android/music/common/w0;)I

    move-result v5

    .line 9
    iget-object v6, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, v6}, Lcom/apple/android/music/common/g;->o(Lcom/apple/android/music/common/w0;)I

    move-result v6

    .line 10
    iget-object v7, p0, Lf9/g;->j:Lf9/b;

    invoke-virtual {p0, v7}, Lcom/apple/android/music/common/g;->o(Lcom/apple/android/music/common/w0;)I

    move-result p0

    .line 11
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/g;->n(I)Lcom/apple/android/music/common/w0;

    move-result-object v2

    iput-object v2, v1, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    .line 12
    invoke-virtual {v1, v3}, Lcom/apple/android/music/common/g;->n(I)Lcom/apple/android/music/common/w0;

    move-result-object v2

    iput-object v2, v1, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    .line 13
    invoke-virtual {v1, v4}, Lcom/apple/android/music/common/g;->n(I)Lcom/apple/android/music/common/w0;

    move-result-object v2

    iput-object v2, v1, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 14
    instance-of v3, v2, Lf9/g$c;

    if-eqz v3, :cond_0

    .line 15
    check-cast v2, Lf9/g$c;

    iput-object v1, v2, Lf9/g$c;->c:Lf9/g;

    .line 16
    :cond_0
    invoke-virtual {v1, v5}, Lcom/apple/android/music/common/g;->n(I)Lcom/apple/android/music/common/w0;

    move-result-object v2

    iput-object v2, v1, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 17
    invoke-virtual {v1, v6}, Lcom/apple/android/music/common/g;->n(I)Lcom/apple/android/music/common/w0;

    move-result-object v2

    iput-object v2, v1, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    .line 18
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/g;->n(I)Lcom/apple/android/music/common/w0;

    move-result-object p0

    check-cast p0, Lf9/b;

    iput-object p0, v1, Lf9/g;->j:Lf9/b;

    :cond_1
    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lf9/g;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public final r()I
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v0

    .line 14
    iget-object v0, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    add-int/2addr v0, v1

    .line 21
    iget-object p0, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    add-int/2addr p0, v0

    .line 28
    return p0
.end method

.method public final release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/g;->j:Lf9/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lf9/b;->release()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lf9/g;->j:Lf9/b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-boolean v1, v0, Lcom/apple/android/music/common/w0;->b:Z

    .line 12
    .line 13
    iget-object p0, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    .line 14
    .line 15
    iput-boolean v1, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final removeItem(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->removeItemAt(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t(Lf9/a;)V
    .locals 8

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/common/w0;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 9
    .line 10
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    iget-object v0, p0, Lf9/g;->e:Lcom/apple/android/music/common/w0;

    .line 13
    .line 14
    iget-object v1, p0, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    .line 15
    .line 16
    iget-object v2, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 17
    .line 18
    iget-object v3, p0, Lf9/g;->g:Lcom/apple/android/music/common/w0;

    .line 19
    .line 20
    iget-object v4, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    .line 21
    .line 22
    iget-object v5, p0, Lf9/g;->j:Lf9/b;

    .line 23
    .line 24
    const/4 v6, 0x6

    .line 25
    new-array v6, v6, [Lcom/apple/android/music/common/w0;

    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    aput-object v0, v6, v7

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    aput-object v1, v6, v0

    .line 32
    .line 33
    const/4 v0, 0x2

    .line 34
    aput-object v2, v6, v0

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    aput-object v3, v6, v0

    .line 38
    .line 39
    const/4 v0, 0x4

    .line 40
    aput-object v4, v6, v0

    .line 41
    .line 42
    const/4 v0, 0x5

    .line 43
    aput-object v5, v6, v0

    .line 44
    .line 45
    invoke-static {v6}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 53
    .line 54
    return-void
.end method

.method public final v(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lf9/g;->k:Z

    .line 2
    .line 3
    iget-object v0, p0, Lf9/g;->j:Lf9/b;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lf9/b;->getItemCount()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-lez v3, :cond_0

    .line 14
    .line 15
    move v3, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v3, v2

    .line 18
    :goto_0
    iput-boolean v3, v0, Lcom/apple/android/music/common/w0;->b:Z

    .line 19
    .line 20
    iget-object v0, p0, Lf9/g;->h:Lcom/apple/android/music/common/w0;

    .line 21
    .line 22
    iget-object v3, p0, Lf9/g;->j:Lf9/b;

    .line 23
    .line 24
    invoke-virtual {v3}, Lf9/b;->isEnabled()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    iput-boolean v3, v0, Lcom/apple/android/music/common/w0;->b:Z

    .line 29
    .line 30
    iget-object v0, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object p0, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 41
    .line 42
    if-nez p1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v1, v2

    .line 56
    :goto_1
    iput-boolean v1, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 57
    .line 58
    :cond_2
    return-void
.end method
