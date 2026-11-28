.class public final Lb7/O;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.RadioMediaProvider"
    f = "RadioMediaProvider.kt"
    l = {
        0x1e9
    }
    m = "fetchPageData"
.end annotation


# instance fields
.field public a:Lb7/Y;

.field public b:Lb7/Y;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lb7/Y;

.field public e:I


# direct methods
.method public constructor <init>(Lb7/Y;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/O;->d:Lb7/Y;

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
    iput-object p1, p0, Lb7/O;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/O;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/O;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lb7/O;->d:Lb7/Y;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lb7/Y;->g(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
