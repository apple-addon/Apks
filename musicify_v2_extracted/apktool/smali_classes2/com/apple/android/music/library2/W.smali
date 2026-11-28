.class public final Lcom/apple/android/music/library2/W;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.library2.LibraryViewModel$Companion"
    f = "LibraryViewModel.kt"
    l = {
        0x4d4
    }
    m = "getItemCountForSmartPlaylists"
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/util/Iterator;

.field public c:Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/library2/LibraryViewModel$a;

.field public f:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryViewModel$a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/W;->e:Lcom/apple/android/music/library2/LibraryViewModel$a;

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
    iput-object p1, p0, Lcom/apple/android/music/library2/W;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/library2/W;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/library2/W;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/library2/W;->e:Lcom/apple/android/music/library2/LibraryViewModel$a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/library2/LibraryViewModel$a;->a(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
