.class public final enum LF8/c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LF8/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:LF8/c;

.field public static final enum e:LF8/c;

.field public static final enum f:LF8/c;

.field public static final enum g:LF8/c;

.field public static final enum h:LF8/c;

.field public static final enum i:LF8/c;

.field public static final j:I = 0xbb8

.field public static final k:I = 0x1

.field public static final synthetic l:[LF8/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lb8/b;

.field public final c:Lb8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v6, LF8/c;

    .line 2
    .line 3
    sget-object v4, Lb8/b;->f:Lb8/b;

    .line 4
    .line 5
    sget-object v13, Lb8/b;->k:Lb8/b;

    .line 6
    .line 7
    const-string v1, "WINREG"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "winreg"

    .line 11
    .line 12
    move-object v0, v6

    .line 13
    move-object v5, v13

    .line 14
    invoke-direct/range {v0 .. v5}, LF8/c;-><init>(Ljava/lang/String;ILjava/lang/String;Lb8/b;Lb8/b;)V

    .line 15
    .line 16
    .line 17
    sput-object v6, LF8/c;->d:LF8/c;

    .line 18
    .line 19
    new-instance v0, LF8/c;

    .line 20
    .line 21
    sget-object v1, Lb8/b;->g:Lb8/b;

    .line 22
    .line 23
    const-string v8, "SRVSVC"

    .line 24
    .line 25
    const/4 v9, 0x1

    .line 26
    const-string v10, "srvsvc"

    .line 27
    .line 28
    move-object v7, v0

    .line 29
    move-object v11, v1

    .line 30
    move-object v12, v13

    .line 31
    invoke-direct/range {v7 .. v12}, LF8/c;-><init>(Ljava/lang/String;ILjava/lang/String;Lb8/b;Lb8/b;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LF8/c;->e:LF8/c;

    .line 35
    .line 36
    new-instance v2, LF8/c;

    .line 37
    .line 38
    const-string v10, "lsarpc"

    .line 39
    .line 40
    sget-object v11, Lb8/b;->h:Lb8/b;

    .line 41
    .line 42
    const-string v8, "LSASVC"

    .line 43
    .line 44
    const/4 v9, 0x2

    .line 45
    move-object v7, v2

    .line 46
    invoke-direct/range {v7 .. v12}, LF8/c;-><init>(Ljava/lang/String;ILjava/lang/String;Lb8/b;Lb8/b;)V

    .line 47
    .line 48
    .line 49
    sput-object v2, LF8/c;->f:LF8/c;

    .line 50
    .line 51
    new-instance v3, LF8/c;

    .line 52
    .line 53
    const-string v10, "samr"

    .line 54
    .line 55
    sget-object v11, Lb8/b;->i:Lb8/b;

    .line 56
    .line 57
    const-string v8, "SAMSVC"

    .line 58
    .line 59
    const/4 v9, 0x3

    .line 60
    move-object v7, v3

    .line 61
    invoke-direct/range {v7 .. v12}, LF8/c;-><init>(Ljava/lang/String;ILjava/lang/String;Lb8/b;Lb8/b;)V

    .line 62
    .line 63
    .line 64
    sput-object v3, LF8/c;->g:LF8/c;

    .line 65
    .line 66
    new-instance v4, LF8/c;

    .line 67
    .line 68
    const/4 v9, 0x4

    .line 69
    const-string v10, "browser"

    .line 70
    .line 71
    const-string v8, "BROWSER_SRVSVC"

    .line 72
    .line 73
    move-object v7, v4

    .line 74
    move-object v11, v1

    .line 75
    invoke-direct/range {v7 .. v12}, LF8/c;-><init>(Ljava/lang/String;ILjava/lang/String;Lb8/b;Lb8/b;)V

    .line 76
    .line 77
    .line 78
    sput-object v4, LF8/c;->h:LF8/c;

    .line 79
    .line 80
    new-instance v1, LF8/c;

    .line 81
    .line 82
    const-string v10, "svcctl"

    .line 83
    .line 84
    sget-object v11, Lb8/b;->j:Lb8/b;

    .line 85
    .line 86
    const-string v8, "SVCCTL"

    .line 87
    .line 88
    const/4 v9, 0x5

    .line 89
    move-object v7, v1

    .line 90
    invoke-direct/range {v7 .. v12}, LF8/c;-><init>(Ljava/lang/String;ILjava/lang/String;Lb8/b;Lb8/b;)V

    .line 91
    .line 92
    .line 93
    sput-object v1, LF8/c;->i:LF8/c;

    .line 94
    .line 95
    const/4 v5, 0x6

    .line 96
    new-array v5, v5, [LF8/c;

    .line 97
    .line 98
    const/4 v7, 0x0

    .line 99
    aput-object v6, v5, v7

    .line 100
    .line 101
    const/4 v6, 0x1

    .line 102
    aput-object v0, v5, v6

    .line 103
    .line 104
    const/4 v0, 0x2

    .line 105
    aput-object v2, v5, v0

    .line 106
    .line 107
    const/4 v0, 0x3

    .line 108
    aput-object v3, v5, v0

    .line 109
    .line 110
    const/4 v0, 0x4

    .line 111
    aput-object v4, v5, v0

    .line 112
    .line 113
    const/4 v0, 0x5

    .line 114
    aput-object v1, v5, v0

    .line 115
    .line 116
    sput-object v5, LF8/c;->l:[LF8/c;

    .line 117
    .line 118
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Lb8/b;Lb8/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lb8/b;",
            "Lb8/b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LF8/c;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, LF8/c;->b:Lb8/b;

    .line 7
    .line 8
    iput-object p5, p0, LF8/c;->c:Lb8/b;

    .line 9
    .line 10
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LF8/c;
    .locals 1

    .line 1
    const-class v0, LF8/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF8/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LF8/c;
    .locals 1

    .line 1
    sget-object v0, LF8/c;->l:[LF8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [LF8/c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LF8/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a(Lcom/hierynomus/smbj/session/Session;)LF8/a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "IPC$"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/hierynomus/smbj/session/Session;->connectShare(Ljava/lang/String;)Lcom/hierynomus/smbj/share/Share;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lcom/hierynomus/smbj/share/PipeShare;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lcom/hierynomus/smbj/share/PipeShare;

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, LF8/c;->b(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/smbj/share/PipeShare;)LI8/a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, LF8/b;

    .line 18
    .line 19
    invoke-direct {v0, p1}, LF8/b;-><init>(LI8/a;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LF8/c;->b:Lb8/b;

    .line 23
    .line 24
    iget-object v1, p0, LF8/c;->c:Lb8/b;

    .line 25
    .line 26
    invoke-virtual {v0, p1, v1}, LF8/a;->b(Lb8/b;Lb8/b;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    new-instance p1, Lcom/hierynomus/protocol/transport/TransportException;

    .line 31
    .line 32
    iget-object v0, p0, LF8/c;->a:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    new-array v1, v1, [Ljava/lang/Object;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    aput-object v0, v1, v2

    .line 39
    .line 40
    const-string v0, "%s not a named pipe."

    .line 41
    .line 42
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {p1, v0}, Lcom/hierynomus/protocol/transport/TransportException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public final b(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/smbj/share/PipeShare;)LI8/a;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    :goto_0
    const/4 v2, 0x1

    .line 8
    if-ge v1, v2, :cond_1

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p0, p1, p2}, LF8/c;->c(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/smbj/share/PipeShare;)LI8/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch LH8/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception v3

    .line 16
    invoke-interface {v0, v3}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    sget-object v4, LF8/c$a;->a:[I

    .line 20
    .line 21
    invoke-virtual {v3}, LH8/a;->b()Lcom/hierynomus/mserref/NtStatus;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    aget v3, v4, v3

    .line 30
    .line 31
    if-ne v3, v2, :cond_0

    .line 32
    .line 33
    const-wide/16 v2, 0xbb8

    .line 34
    .line 35
    :try_start_1
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 36
    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_1
    move-exception p1

    .line 42
    new-instance p2, Ljava/io/InterruptedIOException;

    .line 43
    .line 44
    invoke-direct {p2}, Ljava/io/InterruptedIOException;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    throw p2

    .line 51
    :cond_0
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, LH8/a;

    .line 56
    .line 57
    throw p1

    .line 58
    :cond_1
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_2

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, LH8/a;

    .line 69
    .line 70
    throw p1

    .line 71
    :cond_2
    new-instance p1, Lcom/hierynomus/smbj/common/SMBException;

    .line 72
    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v1, "Unknown error when opening pipe: "

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Lcom/hierynomus/smbj/share/Share;->getSmbPath()Lcom/hierynomus/smbj/common/SmbPath;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2}, Lcom/hierynomus/smbj/common/SmbPath;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-direct {p1, p2}, Lcom/hierynomus/smbj/common/SMBException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1
.end method

.method public final c(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/smbj/share/PipeShare;)LI8/a;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LI8/a;

    .line 2
    .line 3
    iget-object v1, p0, LF8/c;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2, v1}, LI8/a;-><init>(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/smbj/share/PipeShare;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
