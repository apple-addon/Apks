.class public final Lcom/apple/android/music/library/LibraryPrimaryViewModel$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updatePageForEditMode()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Ljava/util/List<",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$d;->a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$d;->a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 9
    .line 10
    invoke-static {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->E(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/util/concurrent/CopyOnWriteArrayList;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->A(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->G(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lcom/apple/android/medialibrary/results/l;Ljava/util/concurrent/CopyOnWriteArrayList;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
