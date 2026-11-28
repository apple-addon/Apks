.class public Lb3/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb3/i$b;,
        Lb3/i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LM2/e<",
        "Ljava/io/InputStream;",
        "Lb3/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final f:Ljava/lang/String; = "GifResourceDecoder"

.field public static final g:Lb3/i$b;

.field public static final h:Lb3/i$a;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lb3/i$b;

.field public final c:LP2/c;

.field public final d:Lb3/i$a;

.field public final e:Lb3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lb3/i$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lb3/i$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb3/i;->g:Lb3/i$b;

    .line 7
    .line 8
    new-instance v0, Lb3/i$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lb3/i$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lb3/i;->h:Lb3/i$a;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object v0

    invoke-virtual {v0}, LI2/l;->r()LP2/c;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lb3/i;-><init>(Landroid/content/Context;LP2/c;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LP2/c;)V
    .locals 2

    .line 2
    sget-object v0, Lb3/i;->g:Lb3/i$b;

    sget-object v1, Lb3/i;->h:Lb3/i$a;

    invoke-direct {p0, p1, p2, v0, v1}, Lb3/i;-><init>(Landroid/content/Context;LP2/c;Lb3/i$b;Lb3/i$a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LP2/c;Lb3/i$b;Lb3/i$a;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lb3/i;->a:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Lb3/i;->c:LP2/c;

    .line 6
    iput-object p4, p0, Lb3/i;->d:Lb3/i$a;

    .line 7
    new-instance p1, Lb3/a;

    invoke-direct {p1, p2}, Lb3/a;-><init>(LP2/c;)V

    iput-object p1, p0, Lb3/i;->e:Lb3/a;

    .line 8
    iput-object p3, p0, Lb3/i;->b:Lb3/i$b;

    return-void
.end method

.method public static e(Ljava/io/InputStream;)[B
    .locals 4

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    const/16 v1, 0x4000

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-array v1, v1, [B

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->read([B)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, -0x1

    .line 15
    if-eq v2, v3, :cond_0

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v0, v1, v3, v2}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_2

    .line 28
    :goto_1
    const-string v1, "GifResourceDecoder"

    .line 29
    .line 30
    const-string v2, "Error reading data from stream"

    .line 31
    .line 32
    invoke-static {v1, v2, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    :goto_2
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;II)LO2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lb3/i;->b(Ljava/io/InputStream;II)Lb3/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Ljava/io/InputStream;II)Lb3/d;
    .locals 7

    .line 1
    invoke-static {p1}, Lb3/i;->e(Ljava/io/InputStream;)[B

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object p1, p0, Lb3/i;->b:Lb3/i$b;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Lb3/i$b;->a([B)LK2/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lb3/i;->d:Lb3/i$a;

    .line 12
    .line 13
    iget-object v2, p0, Lb3/i;->e:Lb3/a;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Lb3/i$a;->a(LK2/a$a;)LK2/a;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    move-object v0, p0

    .line 20
    move v2, p2

    .line 21
    move v3, p3

    .line 22
    move-object v4, p1

    .line 23
    move-object v5, v6

    .line 24
    :try_start_0
    invoke-virtual/range {v0 .. v5}, Lb3/i;->c([BIILK2/d;LK2/a;)Lb3/d;

    .line 25
    .line 26
    .line 27
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object p3, p0, Lb3/i;->b:Lb3/i$b;

    .line 29
    .line 30
    invoke-virtual {p3, p1}, Lb3/i$b;->b(LK2/d;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lb3/i;->d:Lb3/i$a;

    .line 34
    .line 35
    invoke-virtual {p1, v6}, Lb3/i$a;->b(LK2/a;)V

    .line 36
    .line 37
    .line 38
    return-object p2

    .line 39
    :catchall_0
    move-exception p2

    .line 40
    iget-object p3, p0, Lb3/i;->b:Lb3/i$b;

    .line 41
    .line 42
    invoke-virtual {p3, p1}, Lb3/i$b;->b(LK2/d;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lb3/i;->d:Lb3/i$a;

    .line 46
    .line 47
    invoke-virtual {p1, v6}, Lb3/i$a;->b(LK2/a;)V

    .line 48
    .line 49
    .line 50
    throw p2
.end method

.method public final c([BIILK2/d;LK2/a;)Lb3/d;
    .locals 10

    .line 1
    invoke-virtual {p4}, LK2/d;->c()LK2/c;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    invoke-virtual {v7}, LK2/c;->b()I

    .line 6
    .line 7
    .line 8
    move-result p4

    .line 9
    const/4 v0, 0x0

    .line 10
    if-lez p4, :cond_2

    .line 11
    .line 12
    invoke-virtual {v7}, LK2/c;->c()I

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    if-eqz p4, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p5, v7, p1}, Lb3/i;->d(LK2/a;LK2/c;[B)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    if-nez v9, :cond_1

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_1
    invoke-static {}, LW2/e;->a()LW2/e;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    new-instance p4, Lb3/b;

    .line 31
    .line 32
    iget-object v1, p0, Lb3/i;->a:Landroid/content/Context;

    .line 33
    .line 34
    iget-object v2, p0, Lb3/i;->e:Lb3/a;

    .line 35
    .line 36
    iget-object v3, p0, Lb3/i;->c:LP2/c;

    .line 37
    .line 38
    move-object v0, p4

    .line 39
    move v5, p2

    .line 40
    move v6, p3

    .line 41
    move-object v8, p1

    .line 42
    invoke-direct/range {v0 .. v9}, Lb3/b;-><init>(Landroid/content/Context;LK2/a$a;LP2/c;LM2/g;IILK2/c;[BLandroid/graphics/Bitmap;)V

    .line 43
    .line 44
    .line 45
    new-instance p1, Lb3/d;

    .line 46
    .line 47
    invoke-direct {p1, p4}, Lb3/d;-><init>(Lb3/b;)V

    .line 48
    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_2
    :goto_0
    return-object v0
.end method

.method public final d(LK2/a;LK2/c;[B)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-virtual {p1, p2, p3}, LK2/a;->v(LK2/c;[B)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LK2/a;->a()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, LK2/a;->m()Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method
