.class public LVb/i;
.super Ljava/net/Socket;
.source "SourceFile"


# static fields
.field public static final d:I = 0x8b

.field public static final e:I = 0x200

.field public static final f:I = 0x1388

.field public static g:LYb/f;


# instance fields
.field public a:LVb/g;

.field public b:LVb/b;

.field public c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LVb/i;->g:LYb/f;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/net/Socket;-><init>()V

    return-void
.end method

.method public constructor <init>(LVb/g;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v1}, LVb/i;-><init>(LVb/g;ILjava/net/InetAddress;I)V

    return-void
.end method

.method public constructor <init>(LVb/g;ILjava/net/InetAddress;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    const/4 v2, 0x0

    move-object v0, p0

    move-object v1, p1

    move v3, p2

    move-object v4, p3

    move v5, p4

    .line 4
    invoke-direct/range {v0 .. v5}, LVb/i;-><init>(LVb/g;Ljava/lang/String;ILjava/net/InetAddress;I)V

    return-void
.end method

.method public constructor <init>(LVb/g;Ljava/lang/String;ILjava/net/InetAddress;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p1}, LVb/g;->t()Ljava/net/InetAddress;

    move-result-object v0

    if-nez p3, :cond_0

    const/16 p3, 0x8b

    :cond_0
    invoke-direct {p0, v0, p3, p4, p5}, Ljava/net/Socket;-><init>(Ljava/net/InetAddress;ILjava/net/InetAddress;I)V

    .line 7
    iput-object p1, p0, LVb/i;->a:LVb/g;

    if-nez p2, :cond_1

    .line 8
    iget-object p1, p1, LVb/g;->a:LVb/b;

    iput-object p1, p0, LVb/i;->b:LVb/b;

    goto :goto_0

    .line 9
    :cond_1
    new-instance p1, LVb/b;

    const/16 p3, 0x20

    const/4 p4, 0x0

    invoke-direct {p1, p2, p3, p4}, LVb/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    iput-object p1, p0, LVb/i;->b:LVb/b;

    .line 10
    :goto_0
    const-string p1, "jcifs.netbios.soTimeout"

    const/16 p2, 0x1388

    invoke-static {p1, p2}, LPb/a;->f(Ljava/lang/String;I)I

    move-result p1

    iput p1, p0, LVb/i;->c:I

    .line 11
    invoke-virtual {p0}, LVb/i;->c()V

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x200

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    :try_start_0
    invoke-super {p0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-super {p0}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, LVb/l;

    .line 14
    .line 15
    iget-object v4, p0, LVb/i;->b:LVb/b;

    .line 16
    .line 17
    sget-object v5, LVb/g;->D:LVb/g;

    .line 18
    .line 19
    iget-object v5, v5, LVb/g;->a:LVb/b;

    .line 20
    .line 21
    invoke-direct {v3, v4, v5}, LVb/l;-><init>(LVb/b;LVb/b;)V

    .line 22
    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-virtual {v3, v0, v4}, LVb/n;->m([BI)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-virtual {v2, v0, v4, v3}, Ljava/io/OutputStream;->write([BII)V

    .line 30
    .line 31
    .line 32
    iget v2, p0, LVb/i;->c:I

    .line 33
    .line 34
    invoke-virtual {p0, v2}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 35
    .line 36
    .line 37
    invoke-static {v1, v0, v4}, LVb/n;->e(Ljava/io/InputStream;[BI)I

    .line 38
    .line 39
    .line 40
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    const/4 v2, -0x1

    .line 42
    const/4 v3, 0x2

    .line 43
    if-eq v0, v2, :cond_3

    .line 44
    .line 45
    const/16 v2, 0x82

    .line 46
    .line 47
    if-eq v0, v2, :cond_1

    .line 48
    .line 49
    const/16 v2, 0x83

    .line 50
    .line 51
    if-eq v0, v2, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0}, LVb/i;->close()V

    .line 54
    .line 55
    .line 56
    new-instance v0, LVb/h;

    .line 57
    .line 58
    invoke-direct {v0, v3, v4}, LVb/h;-><init>(II)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_0
    invoke-virtual {v1}, Ljava/io/InputStream;->read()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    and-int/lit16 v0, v0, 0xff

    .line 67
    .line 68
    invoke-virtual {p0}, LVb/i;->close()V

    .line 69
    .line 70
    .line 71
    new-instance v1, LVb/h;

    .line 72
    .line 73
    invoke-direct {v1, v3, v0}, LVb/h;-><init>(II)V

    .line 74
    .line 75
    .line 76
    throw v1

    .line 77
    :cond_1
    sget v0, LYb/f;->b:I

    .line 78
    .line 79
    if-le v0, v3, :cond_2

    .line 80
    .line 81
    sget-object v0, LVb/i;->g:LYb/f;

    .line 82
    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v2, "session established ok with "

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-object v2, p0, LVb/i;->a:LVb/g;

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    return-void

    .line 106
    :cond_3
    new-instance v0, LVb/h;

    .line 107
    .line 108
    invoke-direct {v0, v3, v2}, LVb/h;-><init>(II)V

    .line 109
    .line 110
    .line 111
    throw v0

    .line 112
    :catch_0
    move-exception v0

    .line 113
    invoke-virtual {p0}, LVb/i;->close()V

    .line 114
    .line 115
    .line 116
    throw v0
.end method

.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget v0, LYb/f;->b:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-le v0, v1, :cond_0

    .line 5
    .line 6
    sget-object v0, LVb/i;->g:LYb/f;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "close: "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-super {p0}, Ljava/net/Socket;->close()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public e()LVb/g;
    .locals 1

    .line 1
    iget-object v0, p0, LVb/i;->a:LVb/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInputStream()Ljava/io/InputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LVb/o;

    .line 2
    .line 3
    invoke-super {p0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LVb/o;-><init>(Ljava/io/InputStream;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getLocalAddress()Ljava/net/InetAddress;
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/net/Socket;->getLocalAddress()Ljava/net/InetAddress;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getLocalPort()I
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/net/Socket;->getLocalPort()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LVb/p;

    .line 2
    .line 3
    invoke-super {p0}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LVb/p;-><init>(Ljava/io/OutputStream;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getPort()I
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/net/Socket;->getPort()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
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
    const-string v1, "NbtSocket[addr="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LVb/i;->a:LVb/g;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",port="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-super {p0}, Ljava/net/Socket;->getPort()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ",localport="

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-super {p0}, Ljava/net/Socket;->getLocalPort()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "]"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
