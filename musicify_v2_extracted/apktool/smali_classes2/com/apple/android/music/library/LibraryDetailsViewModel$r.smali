.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$r;
.super LSh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->getUpdateLibraryObserver()LSh/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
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
.field public final synthetic b:Lcom/apple/android/music/library/LibraryDetailsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$r;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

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
    invoke-static {}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const-string v0, "updateLibraryEvent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$r;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method
