.class public final Lq8/D8;
.super LU7/a;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static c:I


# instance fields
.field public final b:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/PageModule;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 6
    .line 7
    sget v1, Lq8/D8;->c:I

    .line 8
    .line 9
    iput v1, p0, Lq8/D8;->b:I

    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const v2, 0x7f0b0026

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    sput v1, Lq8/D8;->c:I

    .line 29
    .line 30
    iput v1, p0, Lq8/D8;->b:I

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->isGroupedCollectionItemDataSource()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/PageModule;->getGroupedCollectionItemAtIndex(I)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getCountPerGroup()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-ne v1, v2, :cond_1

    .line 52
    .line 53
    sget v1, Lq8/D8;->c:I

    .line 54
    .line 55
    div-int v3, v1, v2

    .line 56
    .line 57
    iput v3, p0, Lq8/D8;->b:I

    .line 58
    .line 59
    rem-int/2addr v1, v2

    .line 60
    if-lez v1, :cond_0

    .line 61
    .line 62
    add-int/2addr v3, v0

    .line 63
    iput v3, p0, Lq8/D8;->b:I

    .line 64
    .line 65
    :cond_0
    iput v3, p0, Lq8/D8;->b:I

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-static {v3, p1}, Ljava/lang/Math;->min(II)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iput p1, p0, Lq8/D8;->b:I

    .line 76
    .line 77
    return-void

    .line 78
    :cond_1
    iput v0, p0, Lq8/D8;->b:I

    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    const/16 v0, 0x19a

    .line 86
    .line 87
    if-ne p1, v0, :cond_3

    .line 88
    .line 89
    const/16 p1, 0x3e7

    .line 90
    .line 91
    iput p1, p0, Lq8/D8;->b:I

    .line 92
    .line 93
    :cond_3
    return-void
.end method


# virtual methods
.method public final getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lq8/D8;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object p0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->getGroupedCollectionItemAtIndex(I)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 3

    .line 1
    iget-object v0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget v2, p0, Lq8/D8;->b:I

    .line 8
    .line 9
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/lit8 v2, v1, -0x1

    .line 14
    .line 15
    if-le p1, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getStaticContentItems()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    new-instance p0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getStaticContentItems()Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 34
    .line 35
    .line 36
    sub-int/2addr p1, v1

    .line 37
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_0
    iget p0, p0, Lq8/D8;->b:I

    .line 45
    .line 46
    add-int/lit8 p0, p0, -0x1

    .line 47
    .line 48
    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public final getItemCount()I
    .locals 2

    .line 1
    iget-object v0, p0, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getStaticContentItems()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getStaticContentItems()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget p0, p0, Lq8/D8;->b:I

    .line 24
    .line 25
    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getStaticContentItems()Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    add-int/2addr v0, p0

    .line 38
    return v0

    .line 39
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget p0, p0, Lq8/D8;->b:I

    .line 44
    .line 45
    invoke-static {v0, p0}, Ljava/lang/Math;->min(II)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0
.end method
