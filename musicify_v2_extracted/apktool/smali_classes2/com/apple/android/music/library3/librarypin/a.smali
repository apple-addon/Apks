.class public final synthetic Lcom/apple/android/music/library3/librarypin/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Lcom/apple/android/music/library/model/LibraryState;

.field public final synthetic e:Lcom/apple/android/music/common/t0;


# direct methods
.method public synthetic constructor <init>(Loi/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/common/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/a;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/a;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/a;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/a;->d:Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/librarypin/a;->e:Lcom/apple/android/music/common/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/a;->a:Loi/a;

    .line 2
    .line 3
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/a;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/library3/librarypin/a;->c:Landroid/content/Context;

    .line 9
    .line 10
    const-string v2, "context"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-eq v2, v3, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/16 v3, 0x24

    .line 28
    .line 29
    if-eq v2, v3, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x2

    .line 36
    if-ne v2, v3, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v2, 0x0

    .line 40
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v3, 0x6

    .line 49
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/a;->d:Lcom/apple/android/music/library/model/LibraryState;

    .line 50
    .line 51
    if-ne v0, v3, :cond_1

    .line 52
    .line 53
    invoke-static {v2, v4, v1, p0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->h(Lcom/apple/android/music/model/CollectionItemView;ZLandroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget v0, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 62
    .line 63
    const-string v0, "library / pins"

    .line 64
    .line 65
    invoke-static {v2, p0, v1, v4, v0}, Lcom/apple/android/music/player/L0;->N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    :goto_0
    const-string v2, "playActivityFeatureNameSuffix"

    .line 70
    .line 71
    const-string v3, "pins"

    .line 72
    .line 73
    invoke-static {v2, v3}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/a;->e:Lcom/apple/android/music/common/t0;

    .line 78
    .line 79
    if-eqz p0, :cond_3

    .line 80
    .line 81
    new-instance v3, Landroid/view/View;

    .line 82
    .line 83
    invoke-direct {v3, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0, v3, v4, v2}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
