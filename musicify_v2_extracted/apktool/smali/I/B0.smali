.class public final synthetic LI/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LDh/g;
.implements Lrf/A$b;
.implements Lcom/google/android/exoplayer2/trackselection/BufferSizeAdaptationBuilder$DynamicFormatFilter;
.implements Lcom/airbnb/epoxy/g0;
.implements Lv5/p$e;


# direct methods
.method public static c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static f(Lei/e;Lz0/q;)Lz0/e1;
    .locals 1

    .line 1
    new-instance v0, Lz0/e1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lz0/e1;-><init>(Lei/e;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static g(ILH0/h;Lz0/q;Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1, p2, p0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, p3}, Lz0/q;->Y(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string p0, "it"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/common/N$b;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/apple/android/music/common/N$b;->a:Lcom/apple/android/music/common/O;

    .line 4
    .line 5
    iget-boolean v0, p1, Lcom/apple/android/music/common/N$b;->d:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/O;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p1, Lcom/apple/android/music/common/N$b;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {v1, v0, v2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-boolean v0, p1, Lcom/apple/android/music/common/N$b;->f:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object p1, p1, Lcom/apple/android/music/common/N$b;->e:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v1, p1, v2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-object p0
.end method

.method public b(Landroid/view/View;Lx2/V;Lrf/A$c;)Lx2/V;
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f050016

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget v2, p3, Lrf/A$c;->a:I

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    move v3, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v3, v0

    .line 27
    :goto_0
    add-int/2addr v2, v3

    .line 28
    iput v2, p3, Lrf/A$c;->a:I

    .line 29
    .line 30
    iget v3, p3, Lrf/A$c;->c:I

    .line 31
    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v0, v1

    .line 36
    :goto_1
    add-int/2addr v3, v0

    .line 37
    iput v3, p3, Lrf/A$c;->c:I

    .line 38
    .line 39
    iget p0, p3, Lrf/A$c;->d:I

    .line 40
    .line 41
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 42
    .line 43
    iget p3, p3, Lrf/A$c;->b:I

    .line 44
    .line 45
    invoke-virtual {p1, v2, p3, v3, p0}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 46
    .line 47
    .line 48
    return-object p2
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/K;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->f0(Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(Lv5/p$d;Lv5/p;)V
    .locals 0

    .line 1
    invoke-interface {p1, p2}, Lv5/p$d;->c(Lv5/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isFormatAllowed(Lcom/google/android/exoplayer2/Format;IZ)Z
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, Lcom/google/android/exoplayer2/trackselection/BufferSizeAdaptationBuilder$DynamicFormatFilter;->a(Lcom/google/android/exoplayer2/Format;IZ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
