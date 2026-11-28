.class public LA7/b;
.super LA7/s;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x5
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA7/b$c;
    }
.end annotation


# static fields
.field public static h:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lr7/z;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ls7/e;

.field public g:Ls7/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 7
    .line 8
    const/16 v1, 0xc8

    .line 9
    .line 10
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "OK"

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 20
    .line 21
    const/16 v1, 0xca

    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Accepted"

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 33
    .line 34
    const/16 v1, 0xce

    .line 35
    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "Partial Content"

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 46
    .line 47
    const/16 v1, 0x65

    .line 48
    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v2, "Switching Protocols"

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 59
    .line 60
    const/16 v1, 0x12d

    .line 61
    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-string v2, "Moved Permanently"

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 72
    .line 73
    const/16 v1, 0x12e

    .line 74
    .line 75
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    const-string v2, "Found"

    .line 80
    .line 81
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 85
    .line 86
    const/16 v1, 0x130

    .line 87
    .line 88
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const-string v2, "Not Modified"

    .line 93
    .line 94
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 98
    .line 99
    const/16 v1, 0x190

    .line 100
    .line 101
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-string v2, "Bad Request"

    .line 106
    .line 107
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 111
    .line 112
    const/16 v1, 0x194

    .line 113
    .line 114
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const-string v2, "Not Found"

    .line 119
    .line 120
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 124
    .line 125
    const/16 v1, 0x1f4

    .line 126
    .line 127
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    const-string v2, "Internal Server Error"

    .line 132
    .line 133
    invoke-virtual {v0, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LA7/s;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LA7/b;->e:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, LA7/b$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LA7/b$a;-><init>(LA7/b;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LA7/b;->f:Ls7/e;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic B(LA7/b;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA7/b;->O(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static E(I)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LA7/b;->h:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/String;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const-string p0, "Unknown"

    .line 16
    .line 17
    :cond_0
    return-object p0
.end method


# virtual methods
.method public C()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b;->g:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()Ls7/e;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b;->f:Ls7/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public F(LA7/c;LA7/e;)Z
    .locals 0

    .line 1
    invoke-interface {p2}, LA7/e;->getHttpVersion()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p2, p1}, Lv7/E;->d(Ljava/lang/String;Lv7/B;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public G(LA7/e;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, LA7/e;->code()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x65

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public H(I)Lr7/z;
    .locals 1

    .line 1
    invoke-static {}, Lr7/y;->E()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, LA7/b;->I(Lr7/y;I)Lr7/z;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public I(Lr7/y;I)Lr7/z;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LA7/b;->f:Ls7/e;

    .line 3
    .line 4
    invoke-virtual {p1, v0, p2, v1}, Lr7/y;->U(Ljava/net/InetAddress;ILs7/e;)Lr7/z;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public J(ILjavax/net/ssl/SSLContext;)V
    .locals 2

    .line 1
    invoke-static {}, Lr7/y;->E()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LA7/b$b;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, LA7/b$b;-><init>(LA7/b;ILjavax/net/ssl/SSLContext;)V

    .line 8
    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-virtual {v0, p2, p1, v1}, Lr7/y;->U(Ljava/net/InetAddress;ILs7/e;)Lr7/z;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public K(LA7/v;LA7/c;LA7/e;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p1, p2, p3}, LA7/v;->a(LA7/c;LA7/e;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception p1

    .line 8
    const-string p2, "AsyncHttpServer"

    .line 9
    .line 10
    const-string v0, "request callback raised uncaught exception. Catching versus crashing process"

    .line 11
    .line 12
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x1f4

    .line 16
    .line 17
    invoke-interface {p3, p1}, LA7/e;->code(I)LA7/e;

    .line 18
    .line 19
    .line 20
    invoke-interface {p3}, LA7/e;->end()V

    .line 21
    .line 22
    .line 23
    :cond_0
    :goto_0
    return-void
.end method

.method public L(LA7/c;LA7/e;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public M(LA7/c;LA7/e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public N(Lv7/B;)Lw7/a;
    .locals 2

    .line 1
    new-instance v0, LA7/A;

    .line 2
    .line 3
    const-string v1, "Content-Type"

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, LA7/A;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final O(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b;->g:Ls7/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public P(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/b;->g:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public Q()V
    .locals 2

    .line 1
    iget-object v0, p0, LA7/b;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lr7/z;

    .line 20
    .line 21
    invoke-interface {v1}, Lr7/z;->stop()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method
