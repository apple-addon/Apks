.class public final LGb/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/s;


# static fields
.field public static final l:Ljava/lang/String; = "*\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000"

.field public static final m:Ljava/lang/String; = "\u0001\u0002__MSBROWSE__\u0002"

.field public static final n:Ljava/lang/String; = "*SMBSERVER     "

.field public static final o:I = 0x0

.field public static final p:I = 0x1

.field public static final q:I = 0x2

.field public static final r:I = 0x3

.field public static final s:[B


# instance fields
.field public a:LGb/b;

.field public b:I

.field public c:I

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:[B

.field public k:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, LGb/g;->s:[B

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>(LGb/b;IZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LGb/g;->a:LGb/b;

    .line 3
    iput p2, p0, LGb/g;->b:I

    .line 4
    iput-boolean p3, p0, LGb/g;->d:Z

    .line 5
    iput p4, p0, LGb/g;->c:I

    return-void
.end method

.method public constructor <init>(LGb/b;IZIZZZZ[B)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LGb/g;->a:LGb/b;

    .line 8
    iput p2, p0, LGb/g;->b:I

    .line 9
    iput-boolean p3, p0, LGb/g;->d:Z

    .line 10
    iput p4, p0, LGb/g;->c:I

    .line 11
    iput-boolean p5, p0, LGb/g;->e:Z

    .line 12
    iput-boolean p6, p0, LGb/g;->f:Z

    .line 13
    iput-boolean p7, p0, LGb/g;->g:Z

    .line 14
    iput-boolean p8, p0, LGb/g;->h:Z

    .line 15
    iput-object p9, p0, LGb/g;->j:[B

    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, LGb/g;->i:Z

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)Ldb/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/b;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-class v0, LGb/g;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public b()I
    .locals 1

    .line 1
    iget-object v0, p0, LGb/g;->a:LGb/b;

    .line 2
    .line 3
    iget v0, v0, LGb/b;->c:I

    .line 4
    .line 5
    return v0
.end method

.method public c(Ldb/d;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LGb/g;->k:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LGb/g;->a:LGb/b;

    .line 4
    .line 5
    iget-object v1, v1, LGb/b;->a:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, "*SMBSERVER     "

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iput-object v2, p0, LGb/g;->k:Ljava/lang/String;

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_4

    .line 20
    .line 21
    :try_start_0
    invoke-interface {p1}, Ldb/d;->g()Ldb/r;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1, p0}, Ldb/r;->m(Ldb/s;)[Ldb/s;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0}, LGb/g;->b()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/16 v2, 0x1d

    .line 34
    .line 35
    if-ne v0, v2, :cond_3

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_0
    array-length v2, p1

    .line 39
    if-ge v0, v2, :cond_2

    .line 40
    .line 41
    aget-object v2, p1, v0

    .line 42
    .line 43
    invoke-interface {v2}, Ldb/s;->b()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/16 v3, 0x20

    .line 48
    .line 49
    if-ne v2, v3, :cond_1

    .line 50
    .line 51
    aget-object p1, p1, v0

    .line 52
    .line 53
    invoke-interface {p1}, Ldb/b;->f()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return-object v1

    .line 62
    :cond_3
    iget-boolean p1, p0, LGb/g;->i:Z

    .line 63
    .line 64
    if-eqz p1, :cond_5

    .line 65
    .line 66
    iput-object v1, p0, LGb/g;->k:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {p0}, LGb/g;->f()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    return-object p1

    .line 73
    :catch_0
    iput-object v1, p0, LGb/g;->k:Ljava/lang/String;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    iput-object v1, p0, LGb/g;->k:Ljava/lang/String;

    .line 77
    .line 78
    :cond_5
    :goto_1
    iget-object p1, p0, LGb/g;->k:Ljava/lang/String;

    .line 79
    .line 80
    return-object p1
.end method

.method public d()Ljava/net/InetAddress;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LGb/g;->r()Ljava/net/InetAddress;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LGb/g;->b:I

    .line 7
    .line 8
    ushr-int/lit8 v1, v1, 0x18

    .line 9
    .line 10
    and-int/lit16 v1, v1, 0xff

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "."

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v2, p0, LGb/g;->b:I

    .line 21
    .line 22
    ushr-int/lit8 v2, v2, 0x10

    .line 23
    .line 24
    and-int/lit16 v2, v2, 0xff

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget v2, p0, LGb/g;->b:I

    .line 33
    .line 34
    ushr-int/lit8 v2, v2, 0x8

    .line 35
    .line 36
    and-int/lit16 v2, v2, 0xff

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget v1, p0, LGb/g;->b:I

    .line 45
    .line 46
    and-int/lit16 v1, v1, 0xff

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p1, LGb/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, LGb/g;

    .line 8
    .line 9
    iget p1, p1, LGb/g;->b:I

    .line 10
    .line 11
    iget v0, p0, LGb/g;->b:I

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/g;->a:LGb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LGb/b;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LGb/g;->e()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, LGb/g;->a:LGb/b;

    .line 15
    .line 16
    iget-object v0, v0, LGb/b;->a:Ljava/lang/String;

    .line 17
    .line 18
    return-object v0
.end method

.method public g(Ldb/d;)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/g;->p(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LGb/g;->j:[B

    .line 5
    .line 6
    return-object p1
.end method

.method public getName()Ldb/t;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/g;->a:LGb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, LGb/g;->a:LGb/b;

    .line 2
    .line 3
    iget-object v0, v0, LGb/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, LGb/g;->k:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const-string v2, "*SMBSERVER     "

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, LGb/g;->k:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iget-object v3, p0, LGb/g;->k:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const/4 v4, 0x0

    .line 33
    :goto_0
    if-ge v1, v0, :cond_3

    .line 34
    .line 35
    add-int/lit8 v5, v1, 0x1

    .line 36
    .line 37
    aget-char v6, v3, v1

    .line 38
    .line 39
    invoke-static {v6}, Ljava/lang/Character;->isDigit(C)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_3

    .line 44
    .line 45
    if-ne v5, v0, :cond_0

    .line 46
    .line 47
    const/4 v6, 0x3

    .line 48
    if-ne v4, v6, :cond_0

    .line 49
    .line 50
    iput-object v2, p0, LGb/g;->k:Ljava/lang/String;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    if-ge v5, v0, :cond_1

    .line 54
    .line 55
    aget-char v6, v3, v5

    .line 56
    .line 57
    const/16 v7, 0x2e

    .line 58
    .line 59
    if-ne v6, v7, :cond_1

    .line 60
    .line 61
    add-int/lit8 v4, v4, 0x1

    .line 62
    .line 63
    add-int/lit8 v1, v1, 0x2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move v1, v5

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    iget-object v0, p0, LGb/g;->a:LGb/b;

    .line 69
    .line 70
    iget v0, v0, LGb/b;->c:I

    .line 71
    .line 72
    packed-switch v0, :pswitch_data_0

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_0
    iput-object v2, p0, LGb/g;->k:Ljava/lang/String;

    .line 77
    .line 78
    :cond_3
    :goto_1
    iget-object v0, p0, LGb/g;->k:Ljava/lang/String;

    .line 79
    .line 80
    return-object v0

    .line 81
    :pswitch_data_0
    .packed-switch 0x1b
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, LGb/g;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public i(Ldb/d;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/g;->p(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LGb/g;->g:Z

    .line 5
    .line 6
    return p1
.end method

.method public j(Ldb/d;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/g;->p(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LGb/g;->e:Z

    .line 5
    .line 6
    return p1
.end method

.method public k(Ldb/d;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/g;->o(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iget p1, p0, LGb/g;->c:I

    .line 5
    .line 6
    return p1
.end method

.method public l(Ldb/d;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/g;->o(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LGb/g;->d:Z

    .line 5
    .line 6
    return p1
.end method

.method public m(Ldb/d;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/g;->p(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LGb/g;->h:Z

    .line 5
    .line 6
    return p1
.end method

.method public n(Ldb/d;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/g;->p(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LGb/g;->f:Z

    .line 5
    .line 6
    return p1
.end method

.method public o(Ldb/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LGb/g;->a:LGb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LGb/b;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Ldb/d;->g()Ldb/r;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1, p0}, Ldb/r;->d(Ldb/s;)[Ldb/s;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public p(Ldb/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LGb/g;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Ldb/d;->g()Ldb/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p0}, Ldb/r;->d(Ldb/s;)[Ldb/s;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public q()[B
    .locals 6

    .line 1
    iget v0, p0, LGb/g;->b:I

    .line 2
    .line 3
    ushr-int/lit8 v1, v0, 0x18

    .line 4
    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 6
    .line 7
    int-to-byte v1, v1

    .line 8
    ushr-int/lit8 v2, v0, 0x10

    .line 9
    .line 10
    and-int/lit16 v2, v2, 0xff

    .line 11
    .line 12
    int-to-byte v2, v2

    .line 13
    ushr-int/lit8 v3, v0, 0x8

    .line 14
    .line 15
    and-int/lit16 v3, v3, 0xff

    .line 16
    .line 17
    int-to-byte v3, v3

    .line 18
    and-int/lit16 v0, v0, 0xff

    .line 19
    .line 20
    int-to-byte v0, v0

    .line 21
    const/4 v4, 0x4

    .line 22
    new-array v4, v4, [B

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    aput-byte v1, v4, v5

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    aput-byte v2, v4, v1

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    aput-byte v3, v4, v1

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    aput-byte v0, v4, v1

    .line 35
    .line 36
    return-object v4
.end method

.method public r()Ljava/net/InetAddress;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LGb/g;->e()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LGb/g;->a:LGb/b;

    .line 7
    .line 8
    invoke-virtual {v1}, LGb/b;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "/"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, LGb/g;->e()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method
