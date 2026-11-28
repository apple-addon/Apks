.class public final Lcom/apple/android/music/library/LibraryShowsDetailViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getQueryResultConsumer()LDh/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/results/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel$a;->a:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel$a;->a:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->f(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;Lcom/apple/android/medialibrary/results/l;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->getContentType()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->e(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;Lcom/apple/android/medialibrary/results/l;I)Lf9/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->setupIndexListView(ZI)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->d(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
