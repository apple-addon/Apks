.class public final Lz3/j$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final b:I


# instance fields
.field public final a:Lz3/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lz3/k;->a:I

    .line 2
    .line 3
    sput v0, Lz3/j$c;->b:I

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>([B)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 5
    .line 6
    new-instance v0, LUf/E$a;

    .line 7
    .line 8
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 9
    .line 10
    .line 11
    array-length v1, p1

    .line 12
    sget v2, Lz3/j$c;->b:I

    .line 13
    .line 14
    invoke-static {v1, v2}, LC3/d0;->g(II)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, v1, :cond_0

    .line 20
    .line 21
    new-instance v4, Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 24
    .line 25
    .line 26
    mul-int v5, v3, v2

    .line 27
    .line 28
    add-int v6, v5, v2

    .line 29
    .line 30
    array-length v7, p1

    .line 31
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const-string v7, "bytes"

    .line 36
    .line 37
    invoke-static {p1, v5, v6}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v4, v7, v5}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v3, v3, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance p1, Lz3/i;

    .line 51
    .line 52
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-direct {p1, v0}, Lz3/i;-><init>(Ljava/util/List;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lz3/j$c;->a:Lz3/i;

    .line 60
    .line 61
    return-void
.end method

.method public static a(Landroid/os/Bundle;)[B
    .locals 8

    .line 1
    sget-object v0, Lz3/j;->g:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    :try_start_0
    invoke-static {p0}, Lz3/i;->a(Landroid/os/IBinder;)LUf/E;

    .line 11
    .line 12
    .line 13
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, LC3/d0;->f:[B

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-static {p0}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/os/Bundle;

    .line 28
    .line 29
    const-string v1, "bytes"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    add-int/lit8 v2, v2, -0x1

    .line 43
    .line 44
    sget v3, Lz3/j$c;->b:I

    .line 45
    .line 46
    mul-int v4, v2, v3

    .line 47
    .line 48
    array-length v5, v0

    .line 49
    add-int/2addr v5, v4

    .line 50
    new-array v5, v5, [B

    .line 51
    .line 52
    array-length v6, v0

    .line 53
    const/4 v7, 0x0

    .line 54
    invoke-static {v0, v7, v5, v4, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 55
    .line 56
    .line 57
    move v0, v7

    .line 58
    :goto_0
    if-ge v0, v2, :cond_4

    .line 59
    .line 60
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Landroid/os/Bundle;

    .line 65
    .line 66
    invoke-virtual {v4, v1}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v4, :cond_5

    .line 71
    .line 72
    array-length v6, v4

    .line 73
    if-eq v6, v3, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    mul-int v6, v0, v3

    .line 77
    .line 78
    invoke-static {v4, v7, v5, v6, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 79
    .line 80
    .line 81
    add-int/lit8 v0, v0, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    return-object v5

    .line 85
    :catch_0
    move-exception p0

    .line 86
    const-string v0, "Failed to read byte array from bundle list retriever"

    .line 87
    .line 88
    invoke-static {v0, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    :goto_1
    const/4 p0, 0x0

    .line 92
    return-object p0
.end method
