.class public final synthetic LF3/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:LF3/j;

.field public final synthetic b:Landroid/net/Uri;


# direct methods
.method public synthetic constructor <init>(LF3/j;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF3/i;->a:LF3/j;

    .line 5
    .line 6
    iput-object p2, p0, LF3/i;->b:Landroid/net/Uri;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 15

    .line 1
    iget-object v1, p0, LF3/i;->b:Landroid/net/Uri;

    .line 2
    .line 3
    iget-object p0, p0, LF3/i;->a:LF3/j;

    .line 4
    .line 5
    iget-object v0, p0, LF3/j;->b:LF3/o$a;

    .line 6
    .line 7
    invoke-virtual {v0}, LF3/o$a;->createDataSource()LF3/f;

    .line 8
    .line 9
    .line 10
    move-result-object v13

    .line 11
    iget v14, p0, LF3/j;->c:I

    .line 12
    .line 13
    :try_start_0
    new-instance v0, LF3/n;

    .line 14
    .line 15
    sget-object v12, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 16
    .line 17
    const-wide/16 v6, 0x0

    .line 18
    .line 19
    const/4 v11, 0x0

    .line 20
    const-wide/16 v8, -0x1

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct/range {v0 .. v12}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 28
    .line 29
    .line 30
    move-object v1, v13

    .line 31
    check-cast v1, LF3/o;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, LF3/o;->b(LF3/n;)J

    .line 34
    .line 35
    .line 36
    const/16 v0, 0x400

    .line 37
    .line 38
    new-array v0, v0, [B

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    move v3, v2

    .line 42
    :cond_0
    :goto_0
    const/4 v4, -0x1

    .line 43
    if-eq v2, v4, :cond_2

    .line 44
    .line 45
    array-length v2, v0

    .line 46
    if-ne v3, v2, :cond_1

    .line 47
    .line 48
    array-length v2, v0

    .line 49
    mul-int/lit8 v2, v2, 0x2

    .line 50
    .line 51
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :cond_1
    array-length v2, v0

    .line 56
    sub-int/2addr v2, v3

    .line 57
    invoke-virtual {v1, v0, v3, v2}, LF3/o;->read([BII)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eq v2, v4, :cond_0

    .line 62
    .line 63
    add-int/2addr v3, v2

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    array-length v2, v0

    .line 70
    invoke-static {v0, v2, v14}, LF3/c;->a([BII)Landroid/graphics/Bitmap;

    .line 71
    .line 72
    .line 73
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    iget-boolean p0, p0, LF3/j;->d:Z

    .line 75
    .line 76
    if-eqz p0, :cond_3

    .line 77
    .line 78
    :try_start_1
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 79
    .line 80
    const/16 v2, 0x1f

    .line 81
    .line 82
    if-lt p0, v2, :cond_3

    .line 83
    .line 84
    invoke-static {v0}, LC3/D;->b(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 85
    .line 86
    .line 87
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    :cond_3
    invoke-virtual {v1}, LF3/o;->close()V

    .line 89
    .line 90
    .line 91
    return-object v0

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    move-object p0, v0

    .line 94
    check-cast v13, LF3/o;

    .line 95
    .line 96
    invoke-virtual {v13}, LF3/o;->close()V

    .line 97
    .line 98
    .line 99
    throw p0
.end method
