.class public final Lb7/m;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.LibraryMediaProvider"
    f = "LibraryMediaProvider.kt"
    l = {
        0x1f9
    }
    m = "convertLibraryItems"
.end annotation


# instance fields
.field public a:Lb7/B;

.field public b:Lcom/apple/android/medialibrary/results/l;

.field public c:Ljava/util/List;

.field public d:Lz3/y$a;

.field public e:Ljava/util/ArrayList;

.field public f:Ljava/util/ArrayList;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lb7/B;

.field public j:I


# direct methods
.method public constructor <init>(Lb7/B;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/m;->h:Lb7/B;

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
    .locals 6

    .line 1
    iput-object p1, p0, Lb7/m;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/m;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/m;->j:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v0, p0, Lb7/m;->h:Lb7/B;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
