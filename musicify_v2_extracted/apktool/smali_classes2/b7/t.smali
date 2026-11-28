.class public final Lb7/t;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.LibraryMediaProvider"
    f = "LibraryMediaProvider.kt"
    l = {
        0x36,
        0x37,
        0x38,
        0x8d,
        0x90,
        0x93,
        0x96,
        0x99
    }
    m = "provideChildrenForLibrary"
.end annotation


# instance fields
.field public a:Lb7/B;

.field public b:Ljava/util/List;

.field public c:Ljava/lang/Object;

.field public d:Ljava/util/ArrayList;

.field public e:Z

.field public f:Z

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lb7/B;

.field public j:I


# direct methods
.method public constructor <init>(Lb7/B;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/t;->h:Lb7/B;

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
    iput-object p1, p0, Lb7/t;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/t;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/t;->j:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Lb7/t;->h:Lb7/B;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, p1, p0, v1}, Lb7/B;->k(ILgi/c;Ljava/util/List;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
