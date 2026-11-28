.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->setupDetailPage(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

.field public final synthetic b:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field public final synthetic c:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/library/model/LibraryQueryHelper;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;->b:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "recentQueryResults"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 14
    .line 15
    invoke-static {v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$setMostRecentlyEditedPlaylist$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 16
    .line 17
    .line 18
    sget-object p1, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 19
    .line 20
    sget-object v0, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 21
    .line 22
    filled-new-array {p1, v0}, [LN6/i$b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;->b:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 31
    .line 32
    iget-wide v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$j;->c:J

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylists(JLjava/util/List;)Lzh/m;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method
