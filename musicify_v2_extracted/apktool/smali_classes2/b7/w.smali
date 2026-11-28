.class public final Lb7/w;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.LibraryMediaProvider"
    f = "LibraryMediaProvider.kt"
    l = {
        0x1b0,
        0x1af
    }
    m = "provideChildrenForLibraryPlaylists"
.end annotation


# instance fields
.field public a:Ljava/util/List;

.field public b:Lb7/B;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lb7/B;

.field public e:I


# direct methods
.method public constructor <init>(Lb7/B;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/w;->d:Lb7/B;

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
    iput-object p1, p0, Lb7/w;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/w;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/w;->e:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lb7/w;->d:Lb7/B;

    .line 13
    .line 14
    invoke-virtual {v1, p1, p1, v0, p0}, Lb7/B;->n(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
