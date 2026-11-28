.class public final Lc6/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/a$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:Li6/k;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Li6/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc6/a;->a:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lc6/a;->b:Li6/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lc6/g;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lc6/a;->a:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Iterable;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p1, v0}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Ljava/lang/Iterable;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const-string v1, "/"

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    const/16 v5, 0x3e

    .line 23
    .line 24
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Lc6/m;

    .line 29
    .line 30
    iget-object p0, p0, Lc6/a;->b:Li6/k;

    .line 31
    .line 32
    iget-object v1, p0, Li6/k;->a:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Lwk/v;->f(Ljava/io/InputStream;)Lwk/r;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, LZ5/a;

    .line 51
    .line 52
    invoke-direct {v2}, LZ5/p$a;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v3, LZ5/t;

    .line 56
    .line 57
    new-instance v4, LZ5/r;

    .line 58
    .line 59
    iget-object p0, p0, Li6/k;->a:Landroid/content/Context;

    .line 60
    .line 61
    invoke-direct {v4, p0}, LZ5/r;-><init>(Landroid/content/Context;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {v3, v1, v4, v2}, LZ5/t;-><init>(Lwk/h;Loi/a;LZ5/p$a;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {p0, p1}, Ln6/g;->b(Landroid/webkit/MimeTypeMap;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    sget-object p1, LZ5/f;->DISK:LZ5/f;

    .line 76
    .line 77
    invoke-direct {v0, v3, p0, p1}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 78
    .line 79
    .line 80
    return-object v0
.end method
