.class public Lcom/apple/android/music/model/Link;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private children:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field private external:Z

.field private feature:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private imageUrl:Ljava/lang/String;

.field private isDividerVisible:Z

.field private label:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private path:Ljava/lang/String;

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/model/Link;->isDividerVisible:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getChildren()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->children:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Link;->external:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x10

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    const/16 p0, 0xf

    .line 9
    .line 10
    return p0
.end method

.method public getFeature()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->feature:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIconDrawable()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public varargs getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getImageUrls()[Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    new-array p0, p0, [Ljava/lang/String;

    .line 3
    .line 4
    return-object p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPath()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/Link;->label:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->name:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Link;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isDividerVisible()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Link;->isDividerVisible:Z

    .line 2
    .line 3
    return p0
.end method

.method public isExternal()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Link;->external:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLinkExternal()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Link;->external:Z

    .line 2
    .line 3
    return p0
.end method

.method public setChildren(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->children:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setDividerVisible(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/Link;->isDividerVisible:Z

    .line 2
    .line 3
    return-void
.end method

.method public setExternal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/Link;->external:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFeature(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->feature:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Link;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
