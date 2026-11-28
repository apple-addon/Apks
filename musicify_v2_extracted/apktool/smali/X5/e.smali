.class public final LX5/e;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "La6/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LX5/g$a;


# direct methods
.method public constructor <init>(LX5/g$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX5/e;->a:LX5/g$a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Ln6/k;->a:Ln6/k;

    .line 2
    .line 3
    iget-object p0, p0, LX5/e;->a:LX5/g$a;

    .line 4
    .line 5
    iget-object p0, p0, LX5/g$a;->a:Landroid/content/Context;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Ln6/k;->b:La6/f;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    new-instance v1, La6/a$a;

    .line 13
    .line 14
    invoke-direct {v1}, La6/a$a;-><init>()V

    .line 15
    .line 16
    .line 17
    sget-object v2, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lli/d;->k(Ljava/io/File;)Ljava/io/File;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object v2, Lwk/z;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {p0}, Lwk/z$a;->b(Ljava/io/File;)Lwk/z;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iput-object p0, v1, La6/a$a;->a:Lwk/z;

    .line 39
    .line 40
    invoke-virtual {v1}, La6/a$a;->a()La6/f;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    sput-object v1, Ln6/k;->b:La6/f;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v1, "cacheDir == null"

    .line 52
    .line 53
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    :cond_1
    :goto_0
    monitor-exit v0

    .line 58
    return-object v1

    .line 59
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    throw p0
.end method
