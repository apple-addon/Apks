.class public final Lru/rustore/sdk/imaging/model/ImageRequest$Builder;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/imaging/model/ImageRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field public A:Landroid/graphics/drawable/Drawable;

.field public final B:Ljava/lang/String;

.field public А:Landroid/graphics/drawable/Drawable;

.field public final В:Landroid/widget/ImageView;

.field public final Х:Ljava/util/ArrayList;

.field public х:Z


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "imageView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->В:Landroid/widget/ImageView;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->B:Ljava/lang/String;

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->Х:Ljava/util/ArrayList;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final build()Lru/rustore/sdk/imaging/model/ImageRequest;
    .locals 8

    .line 1
    new-instance v0, Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->В:Landroid/widget/ImageView;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v3, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->А:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    iget-object v4, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->A:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    iget-boolean v5, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->х:Z

    .line 15
    .line 16
    iget-object v2, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->Х:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    const/4 v7, 0x0

    .line 23
    iget-object v2, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->B:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct/range {v0 .. v7}, Lru/rustore/sdk/imaging/model/ImageRequest;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;ZLjava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public final crossfade(Z)Lru/rustore/sdk/imaging/model/ImageRequest$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->х:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final error(Landroid/graphics/drawable/Drawable;)Lru/rustore/sdk/imaging/model/ImageRequest$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->A:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final placeholder(Landroid/graphics/drawable/Drawable;)Lru/rustore/sdk/imaging/model/ImageRequest$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->А:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final varargs transformations([Lru/rustore/sdk/imaging/model/Transformation;)Lru/rustore/sdk/imaging/model/ImageRequest$Builder;
    .locals 1

    .line 1
    const-string v0, "transformations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->Х:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->A(Ljava/util/List;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
