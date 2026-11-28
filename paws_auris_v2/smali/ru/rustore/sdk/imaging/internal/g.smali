.class public final Lru/rustore/sdk/imaging/internal/g;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Ljava/io/File;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/imaging/internal/d;)V
    .locals 2

    .line 1
    const-string v0, "cacheDirProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/imaging/internal/d;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v1, "imaging_cache"

    .line 18
    .line 19
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 29
    .line 30
    .line 31
    :cond_0
    iput-object v0, p0, Lru/rustore/sdk/imaging/internal/g;->a:Ljava/io/File;

    .line 32
    .line 33
    new-instance p1, Ljava/lang/Object;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lru/rustore/sdk/imaging/internal/g;->b:Ljava/lang/Object;

    .line 39
    .line 40
    return-void
.end method
