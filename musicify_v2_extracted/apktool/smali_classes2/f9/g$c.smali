.class public final Lf9/g$c;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf9/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public c:Lf9/g;


# virtual methods
.method public final f(I)I
    .locals 0

    .line 1
    const/16 p0, 0x65

    .line 2
    .line 3
    return p0
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/g$c;->c:Lf9/g;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-boolean p1, p0, Lf9/g;->k:Z

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-interface {p2, p1}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/apple/android/music/common/w0;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    iput-boolean p1, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final removeItemAt(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lf9/g$c;->c:Lf9/g;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1, v0}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lf9/g;->y:Lcom/apple/android/music/common/w0;

    .line 24
    .line 25
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 26
    .line 27
    :cond_0
    return-void
.end method
