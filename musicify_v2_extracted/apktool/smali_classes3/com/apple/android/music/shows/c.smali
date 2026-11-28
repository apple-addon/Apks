.class public final Lcom/apple/android/music/shows/c;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/music/model/ShowsPageModule;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/ShowsPageModule;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/shows/c;->a:Lcom/apple/android/music/model/ShowsPageModule;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/c;->a:Lcom/apple/android/music/model/ShowsPageModule;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/ShowsPageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/c;->a:Lcom/apple/android/music/model/ShowsPageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/ShowsPageModule;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
