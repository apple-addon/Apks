.class public final Lcom/apple/android/music/library/LibraryBaseViewModel$b;
.super LSh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryBaseViewModel;->getUpdateLibraryObserver()LSh/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/a<",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/library/LibraryBaseViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryBaseViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel$b;->b:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 2
    .line 3
    invoke-direct {p0}, LSh/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel$b;->b:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel$b;->b:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->m(Lcom/apple/android/music/library/LibraryBaseViewModel;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
