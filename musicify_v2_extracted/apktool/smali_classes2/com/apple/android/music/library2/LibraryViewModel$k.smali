.class public final Lcom/apple/android/music/library2/LibraryViewModel$k;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryViewModel;->queryRepresentativeAlbumContent$app_fuseRelease(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.library2.LibraryViewModel"
    f = "LibraryViewModel.kt"
    l = {
        0x27b
    }
    m = "queryRepresentativeAlbumContent$app_fuseRelease"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/library2/LibraryViewModel;

.field public c:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library2/LibraryViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library2/LibraryViewModel$k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$k;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$k;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$k;->c:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$k;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/library2/LibraryViewModel;->queryRepresentativeAlbumContent$app_fuseRelease(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
