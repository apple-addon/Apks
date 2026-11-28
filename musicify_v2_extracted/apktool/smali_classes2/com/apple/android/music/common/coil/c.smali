.class public final Lcom/apple/android/music/common/coil/c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.coil.ImageDownloader"
    f = "ImageDownloader.kt"
    l = {
        0x2b
    }
    m = "downloadImage"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/common/coil/b;

.field public b:Landroid/content/Context;

.field public c:Lcom/apple/android/music/common/coil/a;

.field public d:Ljava/lang/String;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lcom/apple/android/music/common/coil/b;

.field public g:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/coil/b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/coil/c;->f:Lcom/apple/android/music/common/coil/b;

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
    .locals 8

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/coil/c;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/common/coil/c;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/common/coil/c;->g:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/coil/c;->f:Lcom/apple/android/music/common/coil/b;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v7, p0

    .line 19
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/common/coil/b;->a(Landroid/content/Context;Ljava/lang/String;IILcom/apple/android/music/common/coil/a;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
