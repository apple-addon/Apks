.class public final Lcom/apple/android/music/download/d;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/download/d$a;
    }
.end annotation


# instance fields
.field public c:Landroid/content/Context;

.field public d:Lcom/apple/android/music/download/c;


# virtual methods
.method public final clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/common/w0;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/download/d;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/apple/android/music/download/c;

    invoke-direct {v0, p0}, Lcom/apple/android/music/download/c;-><init>(Lcom/apple/android/music/download/d;)V

    iput-object v0, p0, Lcom/apple/android/music/download/d;->d:Lcom/apple/android/music/download/c;

    return-object p0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/download/d;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/d;->d:Lcom/apple/android/music/download/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
