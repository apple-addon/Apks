.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$d;
.super Lcom/apple/android/music/model/CommonHeaderCollectionItem;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSeeMoreCollectionItemView()Lcom/apple/android/music/model/CollectionItemView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryDetailsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$d;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x27

    .line 2
    .line 3
    return p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$d;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySearchAdamId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final getPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$d;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPidToDetail()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$d;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method
