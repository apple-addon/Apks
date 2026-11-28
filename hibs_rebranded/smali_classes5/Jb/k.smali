.class public LJb/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:I = -0x8a

.field public static final d:I = 0xf

.field public static final e:I = 0x10

.field public static final f:I = 0x17

.field public static final g:I = 0x11

.field public static final h:I = 0x12


# instance fields
.field public a:I

.field public b:[B


# direct methods
.method public constructor <init>([B)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    new-instance v0, LJb/f;

    .line 5
    .line 6
    new-instance v1, Ljava/io/DataInputStream;

    .line 7
    .line 8
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 9
    .line 10
    invoke-direct {v2, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v1}, LJb/f;-><init>(Ljava/io/InputStream;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, LJb/f;->i()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, LJb/k;->a:I

    .line 24
    .line 25
    const/16 v1, -0x8a

    .line 26
    .line 27
    const/16 v2, 0x10

    .line 28
    .line 29
    if-eq p1, v1, :cond_1

    .line 30
    .line 31
    const/16 v1, 0xf

    .line 32
    .line 33
    if-eq p1, v1, :cond_0

    .line 34
    .line 35
    if-eq p1, v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, LJb/f;->b()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    new-array p1, p1, [B

    .line 42
    .line 43
    iput-object p1, p0, LJb/k;->b:[B

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const/16 p1, 0xc

    .line 49
    .line 50
    new-array p1, p1, [B

    .line 51
    .line 52
    iput-object p1, p0, LJb/k;->b:[B

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-array p1, v2, [B

    .line 56
    .line 57
    iput-object p1, p0, LJb/k;->b:[B

    .line 58
    .line 59
    :goto_0
    iget-object p1, p0, LJb/k;->b:[B

    .line 60
    .line 61
    invoke-virtual {v0, p1}, LJb/f;->f([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :goto_1
    new-instance v0, LJb/b;

    .line 66
    .line 67
    const-string v1, "Malformed PAC signature"

    .line 68
    .line 69
    invoke-direct {v0, v1, p1}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v0
.end method


# virtual methods
.method public a()[B
    .locals 1

    .line 1
    iget-object v0, p0, LJb/k;->b:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LJb/k;->a:I

    .line 2
    .line 3
    return v0
.end method
