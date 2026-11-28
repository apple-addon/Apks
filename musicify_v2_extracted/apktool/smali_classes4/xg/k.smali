.class public final Lxg/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxg/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxg/k$a;
    }
.end annotation


# static fields
.field public static final c:Ljava/nio/charset/Charset;


# instance fields
.field public final a:Ljava/io/File;

.field public b:Lxg/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "UTF-8"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lxg/k;->c:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxg/k;->a:Ljava/io/File;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lxg/k;->b:Lxg/i;

    .line 2
    .line 3
    invoke-static {v0}, Lvg/h;->b(Ljava/io/Closeable;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lxg/k;->b:Lxg/i;

    .line 8
    .line 9
    return-void
.end method

.method public final b()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lxg/k;->c()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/String;

    .line 8
    .line 9
    sget-object v1, Lxg/k;->c:Ljava/nio/charset/Charset;

    .line 10
    .line 11
    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method public final c()[B
    .locals 5

    .line 1
    iget-object v0, p0, Lxg/k;->a:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    :goto_0
    move-object p0, v2

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget-object v1, p0, Lxg/k;->b:Lxg/i;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    :try_start_0
    new-instance v1, Lxg/i;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Lxg/i;-><init>(Ljava/io/File;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lxg/k;->b:Lxg/i;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :catch_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_1
    iget-object v0, p0, Lxg/k;->b:Lxg/i;

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    filled-new-array {v3}, [I

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0}, Lxg/i;->n()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    new-array v0, v0, [B

    .line 42
    .line 43
    :try_start_1
    iget-object p0, p0, Lxg/k;->b:Lxg/i;

    .line 44
    .line 45
    new-instance v4, Lxg/j;

    .line 46
    .line 47
    invoke-direct {v4, v0, v1}, Lxg/j;-><init>([B[I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v4}, Lxg/i;->c(Lxg/i$d;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 51
    .line 52
    .line 53
    :catch_1
    new-instance p0, Lxg/k$a;

    .line 54
    .line 55
    aget v1, v1, v3

    .line 56
    .line 57
    invoke-direct {p0, v0, v1}, Lxg/k$a;-><init>([BI)V

    .line 58
    .line 59
    .line 60
    :goto_2
    if-nez p0, :cond_3

    .line 61
    .line 62
    return-object v2

    .line 63
    :cond_3
    iget v0, p0, Lxg/k$a;->b:I

    .line 64
    .line 65
    new-array v1, v0, [B

    .line 66
    .line 67
    iget-object p0, p0, Lxg/k$a;->a:[B

    .line 68
    .line 69
    invoke-static {p0, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 70
    .line 71
    .line 72
    return-object v1
.end method

.method public final d()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lxg/k;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lxg/k;->a:Ljava/io/File;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final e(JLjava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lxg/k;->a:Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lxg/k;->b:Lxg/i;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    :try_start_0
    new-instance v1, Lxg/i;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lxg/i;-><init>(Ljava/io/File;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lxg/k;->b:Lxg/i;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    :cond_0
    :goto_0
    const-string v0, " "

    .line 19
    .line 20
    const-string v1, "..."

    .line 21
    .line 22
    iget-object v2, p0, Lxg/k;->b:Lxg/i;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_1
    if-nez p3, :cond_2

    .line 28
    .line 29
    const-string p3, "null"

    .line 30
    .line 31
    :cond_2
    :try_start_1
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/16 v3, 0x4000

    .line 36
    .line 37
    if-le v2, v3, :cond_3

    .line 38
    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    sub-int/2addr v1, v3

    .line 49
    invoke-virtual {p3, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    :cond_3
    const-string v1, "\r"

    .line 61
    .line 62
    invoke-virtual {p3, v1, v0}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    const-string v1, "\n"

    .line 67
    .line 68
    invoke-virtual {p3, v1, v0}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 73
    .line 74
    const-string v1, "%d %s%n"

    .line 75
    .line 76
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    filled-new-array {p1, p3}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    sget-object p2, Lxg/k;->c:Ljava/nio/charset/Charset;

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iget-object p2, p0, Lxg/k;->b:Lxg/i;

    .line 95
    .line 96
    invoke-virtual {p2, p1}, Lxg/i;->a([B)V

    .line 97
    .line 98
    .line 99
    :goto_1
    iget-object p1, p0, Lxg/k;->b:Lxg/i;

    .line 100
    .line 101
    invoke-virtual {p1}, Lxg/i;->h()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_4

    .line 106
    .line 107
    iget-object p1, p0, Lxg/k;->b:Lxg/i;

    .line 108
    .line 109
    invoke-virtual {p1}, Lxg/i;->n()I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    const/high16 p2, 0x10000

    .line 114
    .line 115
    if-le p1, p2, :cond_4

    .line 116
    .line 117
    iget-object p1, p0, Lxg/k;->b:Lxg/i;

    .line 118
    .line 119
    invoke-virtual {p1}, Lxg/i;->k()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :catch_1
    :cond_4
    :goto_2
    return-void
.end method
