.class public final Ljk/c$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljk/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;


# instance fields
.field public final a:Ljk/u;

.field public final b:Ljk/t;

.field public final c:Ljava/lang/String;

.field public final d:Ljk/z;

.field public final e:I

.field public final f:Ljava/lang/String;

.field public final g:Ljk/t;

.field public final h:Ljk/s;

.field public final i:J

.field public final j:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 2
    .line 3
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string v0, "OkHttp-Sent-Millis"

    .line 9
    .line 10
    sput-object v0, Ljk/c$c;->k:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v0, "OkHttp-Received-Millis"

    .line 18
    .line 19
    sput-object v0, Ljk/c$c;->l:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Ljk/D;)V
    .locals 9

    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    iget-object v0, p1, Ljk/D;->a:Ljk/A;

    iget-object v1, v0, Ljk/A;->a:Ljk/u;

    .line 58
    iput-object v1, p0, Ljk/c$c;->a:Ljk/u;

    .line 59
    iget-object v1, p1, Ljk/D;->h:Ljk/D;

    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    iget-object v1, v1, Ljk/D;->a:Ljk/A;

    iget-object v1, v1, Ljk/A;->c:Ljk/t;

    .line 61
    iget-object v2, p1, Ljk/D;->f:Ljk/t;

    invoke-static {v2}, Ljk/c$b;->c(Ljk/t;)Ljava/util/Set;

    move-result-object v3

    .line 62
    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_0

    sget-object v1, Lkk/b;->b:Ljk/t;

    goto :goto_1

    .line 63
    :cond_0
    new-instance v4, Ljk/t$a;

    invoke-direct {v4}, Ljk/t$a;-><init>()V

    .line 64
    invoke-virtual {v1}, Ljk/t;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v5, :cond_2

    .line 65
    invoke-virtual {v1, v6}, Ljk/t;->e(I)Ljava/lang/String;

    move-result-object v7

    .line 66
    invoke-interface {v3, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    .line 67
    invoke-virtual {v1, v6}, Ljk/t;->q(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v7, v8}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 68
    :cond_2
    invoke-virtual {v4}, Ljk/t$a;->e()Ljk/t;

    move-result-object v1

    .line 69
    :goto_1
    iput-object v1, p0, Ljk/c$c;->b:Ljk/t;

    .line 70
    iget-object v0, v0, Ljk/A;->b:Ljava/lang/String;

    iput-object v0, p0, Ljk/c$c;->c:Ljava/lang/String;

    .line 71
    iget-object v0, p1, Ljk/D;->b:Ljk/z;

    iput-object v0, p0, Ljk/c$c;->d:Ljk/z;

    .line 72
    iget v0, p1, Ljk/D;->d:I

    iput v0, p0, Ljk/c$c;->e:I

    .line 73
    iget-object v0, p1, Ljk/D;->c:Ljava/lang/String;

    iput-object v0, p0, Ljk/c$c;->f:Ljava/lang/String;

    .line 74
    iput-object v2, p0, Ljk/c$c;->g:Ljk/t;

    .line 75
    iget-object v0, p1, Ljk/D;->e:Ljk/s;

    iput-object v0, p0, Ljk/c$c;->h:Ljk/s;

    .line 76
    iget-wide v0, p1, Ljk/D;->l:J

    iput-wide v0, p0, Ljk/c$c;->i:J

    .line 77
    iget-wide v0, p1, Ljk/D;->x:J

    iput-wide v0, p0, Ljk/c$c;->j:J

    return-void
.end method

.method public constructor <init>(Lwk/I;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "Cache corruption for "

    const-string v1, "rawSource"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    :try_start_0
    invoke-static {p1}, Lwk/v;->b(Lwk/I;)Lwk/C;

    move-result-object v1

    const-wide v2, 0x7fffffffffffffffL

    .line 3
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v5, 0x0

    .line 4
    :try_start_1
    new-instance v6, Ljk/u$a;

    invoke-direct {v6}, Ljk/u$a;-><init>()V

    invoke-virtual {v6, v5, v4}, Ljk/u$a;->d(Ljk/u;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljk/u$a;->b()Ljk/u;

    move-result-object v6
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-object v6, v5

    :goto_0
    if-eqz v6, :cond_7

    .line 5
    :try_start_2
    iput-object v6, p0, Ljk/c$c;->a:Ljk/u;

    .line 6
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v0

    .line 7
    iput-object v0, p0, Ljk/c$c;->c:Ljava/lang/String;

    .line 8
    new-instance v0, Ljk/t$a;

    invoke-direct {v0}, Ljk/t$a;-><init>()V

    .line 9
    invoke-static {v1}, Ljk/c$b;->b(Lwk/C;)I

    move-result v4

    const/4 v6, 0x0

    move v7, v6

    :goto_1
    if-ge v7, v4, :cond_0

    .line 10
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v8

    .line 11
    invoke-virtual {v0, v8}, Ljk/t$a;->b(Ljava/lang/String;)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :catchall_0
    move-exception p0

    goto/16 :goto_6

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljk/t$a;->e()Ljk/t;

    move-result-object v0

    iput-object v0, p0, Ljk/c$c;->b:Ljk/t;

    .line 13
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v0

    .line 14
    invoke-static {v0}, Lok/i$a;->a(Ljava/lang/String;)Lok/i;

    move-result-object v0

    .line 15
    iget-object v4, v0, Lok/i;->a:Ljk/z;

    iput-object v4, p0, Ljk/c$c;->d:Ljk/z;

    .line 16
    iget v4, v0, Lok/i;->b:I

    iput v4, p0, Ljk/c$c;->e:I

    .line 17
    iget-object v0, v0, Lok/i;->c:Ljava/lang/String;

    iput-object v0, p0, Ljk/c$c;->f:Ljava/lang/String;

    .line 18
    new-instance v0, Ljk/t$a;

    invoke-direct {v0}, Ljk/t$a;-><init>()V

    .line 19
    invoke-static {v1}, Ljk/c$b;->b(Lwk/C;)I

    move-result v4

    :goto_2
    if-ge v6, v4, :cond_1

    .line 20
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v7

    .line 21
    invoke-virtual {v0, v7}, Ljk/t$a;->b(Ljava/lang/String;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    .line 22
    :cond_1
    sget-object v4, Ljk/c$c;->k:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljk/t$a;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 23
    sget-object v7, Ljk/c$c;->l:Ljava/lang/String;

    invoke-virtual {v0, v7}, Ljk/t$a;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 24
    invoke-virtual {v0, v4}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 25
    invoke-virtual {v0, v7}, Ljk/t$a;->g(Ljava/lang/String;)V

    const-wide/16 v9, 0x0

    if-eqz v6, :cond_2

    .line 26
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    goto :goto_3

    :cond_2
    move-wide v6, v9

    :goto_3
    iput-wide v6, p0, Ljk/c$c;->i:J

    if-eqz v8, :cond_3

    .line 27
    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v9

    :cond_3
    iput-wide v9, p0, Ljk/c$c;->j:J

    .line 28
    invoke-virtual {v0}, Ljk/t$a;->e()Ljk/t;

    move-result-object v0

    iput-object v0, p0, Ljk/c$c;->g:Ljk/t;

    .line 29
    iget-object v0, p0, Ljk/c$c;->a:Ljk/u;

    iget-object v0, v0, Ljk/u;->a:Ljava/lang/String;

    .line 30
    const-string v4, "https"

    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 31
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v0

    .line 32
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-gtz v4, :cond_5

    .line 33
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v0

    .line 34
    sget-object v4, Ljk/i;->b:Ljk/i$b;

    invoke-virtual {v4, v0}, Ljk/i$b;->b(Ljava/lang/String;)Ljk/i;

    move-result-object v0

    .line 35
    invoke-static {v1}, Ljk/c$c;->a(Lwk/C;)Ljava/util/List;

    move-result-object v4

    .line 36
    invoke-static {v1}, Ljk/c$c;->a(Lwk/C;)Ljava/util/List;

    move-result-object v5

    .line 37
    invoke-virtual {v1}, Lwk/C;->a()Z

    move-result v6

    if-nez v6, :cond_4

    .line 38
    sget-object v6, Ljk/H;->Companion:Ljk/H$a;

    .line 39
    invoke-virtual {v1, v2, v3}, Lwk/C;->o(J)Ljava/lang/String;

    move-result-object v1

    .line 40
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Ljk/H$a;->a(Ljava/lang/String;)Ljk/H;

    move-result-object v1

    goto :goto_4

    .line 41
    :cond_4
    sget-object v1, Ljk/H;->SSL_3_0:Ljk/H;

    .line 42
    :goto_4
    const-string v2, "tlsVersion"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    invoke-static {v4}, Lkk/b;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    .line 44
    new-instance v3, Ljk/s;

    invoke-static {v5}, Lkk/b;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    new-instance v5, Ljk/r;

    invoke-direct {v5, v2}, Ljk/r;-><init>(Ljava/util/List;)V

    invoke-direct {v3, v1, v0, v4, v5}, Ljk/s;-><init>(Ljk/H;Ljk/i;Ljava/util/List;Loi/a;)V

    .line 45
    iput-object v3, p0, Ljk/c$c;->h:Ljk/s;

    goto :goto_5

    .line 46
    :cond_5
    new-instance p0, Ljava/io/IOException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "expected \"\" but was \""

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x22

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 47
    :cond_6
    iput-object v5, p0, Ljk/c$c;->h:Ljk/s;

    .line 48
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    return-void

    .line 50
    :cond_7
    :try_start_3
    new-instance p0, Ljava/io/IOException;

    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 51
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 52
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 53
    const-string v1, "cache corruption"

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x5

    invoke-static {v0, v1, p0}, Lsk/h;->g(ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 55
    :goto_6
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {p1, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static a(Lwk/C;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljk/c$b;->b(Lwk/C;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    :try_start_0
    const-string v1, "X.509"

    .line 12
    .line 13
    invoke-static {v1}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v0, :cond_2

    .line 24
    .line 25
    const-wide v4, 0x7fffffffffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v4, v5}, Lwk/C;->o(J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    new-instance v5, Lwk/f;

    .line 35
    .line 36
    invoke-direct {v5}, Lwk/f;-><init>()V

    .line 37
    .line 38
    .line 39
    sget-object v6, Lwk/i;->d:Lwk/i;

    .line 40
    .line 41
    invoke-static {v4}, Lwk/i$a;->a(Ljava/lang/String;)Lwk/i;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    invoke-virtual {v5, v4}, Lwk/f;->e0(Lwk/i;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, Lwk/f$a;

    .line 51
    .line 52
    invoke-direct {v4, v5}, Lwk/f$a;-><init>(Lwk/f;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v4}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 66
    .line 67
    const-string v0, "Corrupt certificate in cache entry"

    .line 68
    .line 69
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0
    :try_end_0
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    :cond_2
    return-object v2

    .line 74
    :catch_0
    move-exception p0

    .line 75
    new-instance v0, Ljava/io/IOException;

    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0
.end method

.method public static b(Lwk/B;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    invoke-virtual {p0, v0, v1}, Lwk/B;->Z(J)Lwk/g;

    .line 7
    .line 8
    .line 9
    const/16 v0, 0xa

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lwk/B;->k0(I)Lwk/g;

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/security/cert/Certificate;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v2, Lwk/i;->d:Lwk/i;

    .line 35
    .line 36
    const-string v2, "bytes"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v1}, Lwk/i$a;->d([B)Lwk/i;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lwk/i;->a()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p0, v1}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lwk/B;->k0(I)Lwk/g;
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    return-void

    .line 57
    :catch_0
    move-exception p0

    .line 58
    new-instance p1, Ljava/io/IOException;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1
.end method


# virtual methods
.method public final c(Llk/d$a;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljk/c$c;->a:Ljk/u;

    .line 2
    .line 3
    iget-object v1, p0, Ljk/c$c;->h:Ljk/s;

    .line 4
    .line 5
    iget-object v2, p0, Ljk/c$c;->g:Ljk/t;

    .line 6
    .line 7
    iget-object v3, p0, Ljk/c$c;->b:Ljk/t;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-virtual {p1, v4}, Llk/d$a;->d(I)Lwk/G;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :try_start_0
    iget-object v5, v0, Ljk/u;->i:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1, v5}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 21
    .line 22
    .line 23
    const/16 v5, 0xa

    .line 24
    .line 25
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 26
    .line 27
    .line 28
    iget-object v6, p0, Ljk/c$c;->c:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p1, v6}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljk/t;->size()I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    int-to-long v6, v6

    .line 41
    invoke-virtual {p1, v6, v7}, Lwk/B;->Z(J)Lwk/g;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljk/t;->size()I

    .line 48
    .line 49
    .line 50
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    move v7, v4

    .line 52
    :goto_0
    const-string v8, ": "

    .line 53
    .line 54
    if-ge v7, v6, :cond_0

    .line 55
    .line 56
    :try_start_1
    invoke-virtual {v3, v7}, Ljk/t;->e(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    invoke-virtual {p1, v9}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v8}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, v7}, Ljk/t;->q(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-interface {p1, v8}, Lwk/g;->P(Ljava/lang/String;)Lwk/g;

    .line 71
    .line 72
    .line 73
    invoke-interface {p1, v5}, Lwk/g;->k0(I)Lwk/g;

    .line 74
    .line 75
    .line 76
    add-int/lit8 v7, v7, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    move-exception p0

    .line 80
    goto/16 :goto_3

    .line 81
    .line 82
    :cond_0
    iget-object v3, p0, Ljk/c$c;->d:Ljk/z;

    .line 83
    .line 84
    iget v6, p0, Ljk/c$c;->e:I

    .line 85
    .line 86
    iget-object v7, p0, Ljk/c$c;->f:Ljava/lang/String;

    .line 87
    .line 88
    const-string v9, "protocol"

    .line 89
    .line 90
    invoke-static {v3, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const-string v9, "message"

    .line 94
    .line 95
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance v9, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    sget-object v10, Ljk/z;->HTTP_1_0:Ljk/z;

    .line 104
    .line 105
    if-ne v3, v10, :cond_1

    .line 106
    .line 107
    const-string v3, "HTTP/1.0"

    .line 108
    .line 109
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_1
    const-string v3, "HTTP/1.1"

    .line 114
    .line 115
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    :goto_1
    const/16 v3, 0x20

    .line 119
    .line 120
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    const-string v6, "StringBuilder().apply(builderAction).toString()"

    .line 137
    .line 138
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, v3}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Ljk/t;->size()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    add-int/lit8 v3, v3, 0x2

    .line 152
    .line 153
    int-to-long v6, v3

    .line 154
    invoke-virtual {p1, v6, v7}, Lwk/B;->Z(J)Lwk/g;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2}, Ljk/t;->size()I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    :goto_2
    if-ge v4, v3, :cond_2

    .line 165
    .line 166
    invoke-virtual {v2, v4}, Ljk/t;->e(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-virtual {p1, v6}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1, v8}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v2, v4}, Ljk/t;->q(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-interface {p1, v6}, Lwk/g;->P(Ljava/lang/String;)Lwk/g;

    .line 181
    .line 182
    .line 183
    invoke-interface {p1, v5}, Lwk/g;->k0(I)Lwk/g;

    .line 184
    .line 185
    .line 186
    add-int/lit8 v4, v4, 0x1

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_2
    sget-object v2, Ljk/c$c;->k:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {p1, v2}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1, v8}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 195
    .line 196
    .line 197
    iget-wide v2, p0, Ljk/c$c;->i:J

    .line 198
    .line 199
    invoke-interface {p1, v2, v3}, Lwk/g;->Z(J)Lwk/g;

    .line 200
    .line 201
    .line 202
    invoke-interface {p1, v5}, Lwk/g;->k0(I)Lwk/g;

    .line 203
    .line 204
    .line 205
    sget-object v2, Ljk/c$c;->l:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {p1, v2}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1, v8}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 211
    .line 212
    .line 213
    iget-wide v2, p0, Ljk/c$c;->j:J

    .line 214
    .line 215
    invoke-interface {p1, v2, v3}, Lwk/g;->Z(J)Lwk/g;

    .line 216
    .line 217
    .line 218
    invoke-interface {p1, v5}, Lwk/g;->k0(I)Lwk/g;

    .line 219
    .line 220
    .line 221
    iget-object p0, v0, Ljk/u;->a:Ljava/lang/String;

    .line 222
    .line 223
    const-string v0, "https"

    .line 224
    .line 225
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result p0

    .line 229
    if-eqz p0, :cond_3

    .line 230
    .line 231
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 232
    .line 233
    .line 234
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    iget-object p0, v1, Ljk/s;->b:Ljk/i;

    .line 238
    .line 239
    iget-object p0, p0, Ljk/i;->a:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {p1, p0}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1}, Ljk/s;->a()Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-static {p1, p0}, Ljk/c$c;->b(Lwk/B;Ljava/util/List;)V

    .line 252
    .line 253
    .line 254
    iget-object p0, v1, Ljk/s;->c:Ljava/util/List;

    .line 255
    .line 256
    invoke-static {p1, p0}, Ljk/c$c;->b(Lwk/B;Ljava/util/List;)V

    .line 257
    .line 258
    .line 259
    iget-object p0, v1, Ljk/s;->a:Ljk/H;

    .line 260
    .line 261
    invoke-virtual {p0}, Ljk/H;->a()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    invoke-virtual {p1, p0}, Lwk/B;->P(Ljava/lang/String;)Lwk/g;

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1, v5}, Lwk/B;->k0(I)Lwk/g;

    .line 269
    .line 270
    .line 271
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 272
    .line 273
    invoke-virtual {p1}, Lwk/B;->close()V

    .line 274
    .line 275
    .line 276
    return-void

    .line 277
    :goto_3
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 278
    :catchall_1
    move-exception v0

    .line 279
    invoke-static {p1, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 280
    .line 281
    .line 282
    throw v0
.end method
