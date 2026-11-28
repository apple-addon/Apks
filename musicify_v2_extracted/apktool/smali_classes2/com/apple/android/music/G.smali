.class public final synthetic Lcom/apple/android/music/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/G;->a:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/G;->b:I

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/G;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 14

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "svQueryResults"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 13
    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-object v6, v3

    .line 35
    check-cast v6, Lcom/apple/android/music/model/BaseContentItem;

    .line 36
    .line 37
    iget-object v10, p0, Lcom/apple/android/music/G;->a:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 38
    .line 39
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v3}, LF9/o;->r(I)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_0
    new-instance v5, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v8, 0x1

    .line 54
    const/4 v9, 0x0

    .line 55
    iget v11, p0, Lcom/apple/android/music/G;->b:I

    .line 56
    .line 57
    iget-wide v12, p0, Lcom/apple/android/music/G;->c:J

    .line 58
    .line 59
    invoke-direct/range {v5 .. v13}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;-><init>(Lcom/apple/android/music/model/BaseContentItem;ZZZLcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5}, LD9/e;->d()V

    .line 63
    .line 64
    .line 65
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-void
.end method
