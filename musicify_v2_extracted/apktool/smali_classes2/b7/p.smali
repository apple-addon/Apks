.class public final Lb7/p;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.LibraryMediaProvider"
    f = "LibraryMediaProvider.kt"
    l = {
        0x1de,
        0x1e4
    }
    m = "getArtworkUrlsFromLibrary"
.end annotation


# instance fields
.field public a:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public b:Ljava/lang/Object;

.field public c:Ljava/util/Collection;

.field public d:Ljava/util/Iterator;

.field public e:LM6/d;

.field public f:Ljava/util/Collection;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lb7/B;

.field public j:I


# direct methods
.method public constructor <init>(Lb7/B;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/p;->h:Lb7/B;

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
    iput-object p1, p0, Lb7/p;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/p;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/p;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Lb7/p;->h:Lb7/B;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lb7/B;->g([Lcom/apple/android/music/model/CollectionItemView;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
