.class public final Lcom/apple/android/music/common/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/N$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/M;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/M;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/M;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/M;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
