.class public final Lb7/r;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.LibraryMediaProvider"
    f = "LibraryMediaProvider.kt"
    l = {
        0x14e,
        0x14f,
        0x185
    }
    m = "provideChildrenForDownloads"
.end annotation


# instance fields
.field public a:Lb7/B;

.field public b:Ljava/util/List;

.field public c:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public d:I

.field public e:Z

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lb7/B;

.field public h:I


# direct methods
.method public constructor <init>(Lb7/B;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/r;->g:Lb7/B;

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
    .locals 2

    .line 1
    iput-object p1, p0, Lb7/r;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/r;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/r;->h:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lb7/r;->g:Lb7/B;

    .line 13
    .line 14
    invoke-virtual {v1, p1, v0, p1, p0}, Lb7/B;->i(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
