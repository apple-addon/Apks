.class public LN2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN2/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN2/i$e;,
        LN2/i$f;,
        LN2/i$b;,
        LN2/i$d;,
        LN2/i$c;,
        LN2/i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LN2/c<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/String; = "MediaStoreThumbFetcher"

.field public static final i:I = 0x200

.field public static final j:I = 0x180

.field public static final k:LN2/i$e;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/net/Uri;

.field public final c:LN2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LN2/c<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:I

.field public final f:LN2/i$e;

.field public g:Ljava/io/InputStream;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LN2/i$e;

    .line 2
    .line 3
    invoke-direct {v0}, LN2/i$e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LN2/i;->k:LN2/i$e;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/net/Uri;LN2/c;II)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/net/Uri;",
            "LN2/c<",
            "Ljava/io/InputStream;",
            ">;II)V"
        }
    .end annotation

    .line 1
    sget-object v6, LN2/i;->k:LN2/i$e;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v6}, LN2/i;-><init>(Landroid/content/Context;Landroid/net/Uri;LN2/c;IILN2/i$e;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/net/Uri;LN2/c;IILN2/i$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/net/Uri;",
            "LN2/c<",
            "Ljava/io/InputStream;",
            ">;II",
            "LN2/i$e;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LN2/i;->a:Landroid/content/Context;

    .line 4
    iput-object p2, p0, LN2/i;->b:Landroid/net/Uri;

    .line 5
    iput-object p3, p0, LN2/i;->c:LN2/c;

    .line 6
    iput p4, p0, LN2/i;->d:I

    .line 7
    iput p5, p0, LN2/i;->e:I

    .line 8
    iput-object p6, p0, LN2/i;->f:LN2/i$e;

    return-void
.end method

.method public static synthetic c(Landroid/net/Uri;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LN2/i;->e(Landroid/net/Uri;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Landroid/net/Uri;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LN2/i;->f(Landroid/net/Uri;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static e(Landroid/net/Uri;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const-string v0, "content"

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string v0, "media"

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    :goto_0
    return p0
.end method

.method public static f(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    invoke-static {p0}, LN2/i;->e(Landroid/net/Uri;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "video"

    .line 12
    .line 13
    invoke-interface {p0, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    :goto_0
    return p0
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LN2/i;->g:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    :catch_0
    :cond_0
    iget-object v0, p0, LN2/i;->c:LN2/c;

    .line 9
    .line 10
    invoke-interface {v0}, LN2/c;->a()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic b(LI2/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LN2/i;->g(LI2/p;)Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public cancel()V
    .locals 0

    .line 1
    return-void
.end method

.method public g(LI2/p;)Ljava/io/InputStream;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN2/i;->f:LN2/i$e;

    .line 2
    .line 3
    iget-object v1, p0, LN2/i;->b:Landroid/net/Uri;

    .line 4
    .line 5
    iget v2, p0, LN2/i;->d:I

    .line 6
    .line 7
    iget v3, p0, LN2/i;->e:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, v3}, LN2/i$e;->a(Landroid/net/Uri;II)LN2/i$d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LN2/i;->h(LN2/i$d;)Ljava/io/InputStream;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, LN2/i;->g:Ljava/io/InputStream;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, LN2/i;->g:Ljava/io/InputStream;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LN2/i;->c:LN2/c;

    .line 26
    .line 27
    invoke-interface {v0, p1}, LN2/c;->b(LI2/p;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/io/InputStream;

    .line 32
    .line 33
    iput-object p1, p0, LN2/i;->g:Ljava/io/InputStream;

    .line 34
    .line 35
    :cond_1
    iget-object p1, p0, LN2/i;->g:Ljava/io/InputStream;

    .line 36
    .line 37
    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LN2/i;->b:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final h(LN2/i$d;)Ljava/io/InputStream;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, LN2/i;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, LN2/i;->b:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, LN2/i$d;->b(Landroid/content/Context;Landroid/net/Uri;)Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    const/4 v1, 0x3

    .line 12
    const-string v2, "MediaStoreThumbFetcher"

    .line 13
    .line 14
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const-string v1, "Failed to find thumbnail file"

    .line 21
    .line 22
    invoke-static {v2, v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 23
    .line 24
    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    const/4 v1, -0x1

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v2, p0, LN2/i;->a:Landroid/content/Context;

    .line 30
    .line 31
    iget-object v3, p0, LN2/i;->b:Landroid/net/Uri;

    .line 32
    .line 33
    invoke-virtual {p1, v2, v3}, LN2/i$d;->a(Landroid/content/Context;Landroid/net/Uri;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 p1, -0x1

    .line 39
    :goto_1
    if-eq p1, v1, :cond_2

    .line 40
    .line 41
    new-instance v1, LN2/d;

    .line 42
    .line 43
    invoke-direct {v1, v0, p1}, LN2/d;-><init>(Ljava/io/InputStream;I)V

    .line 44
    .line 45
    .line 46
    move-object v0, v1

    .line 47
    :cond_2
    return-object v0
.end method
