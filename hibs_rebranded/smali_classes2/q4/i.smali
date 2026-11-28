.class public Lq4/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb9/t;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lb9/t$a;)Lb9/A;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lb9/y;->f()Lb9/z;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    const-string v1, "Content-Encoding"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lb9/y;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0}, Lb9/y;->n()Lb9/y$b;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "gzip"

    .line 25
    .line 26
    invoke-virtual {v2, v1, v3}, Lb9/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lb9/y$b;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0}, Lb9/y;->m()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0}, Lb9/y;->f()Lb9/z;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0, v0}, Lq4/i;->c(Lb9/z;)Lb9/z;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0, v0}, Lq4/i;->b(Lb9/z;)Lb9/z;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v1, v2, v0}, Lb9/y$b;->o(Ljava/lang/String;Lb9/z;)Lb9/y$b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lb9/y$b;->g()Lb9/y;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_1
    :goto_0
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1
.end method

.method public final b(Lb9/z;)Lb9/z;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lokio/Buffer;

    .line 2
    .line 3
    invoke-direct {v0}, Lokio/Buffer;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lb9/z;->writeTo(Lokio/BufferedSink;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lq4/i$a;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1, v0}, Lq4/i$a;-><init>(Lq4/i;Lb9/z;Lokio/Buffer;)V

    .line 12
    .line 13
    .line 14
    return-object v1
.end method

.method public final c(Lb9/z;)Lb9/z;
    .locals 1

    .line 1
    new-instance v0, Lq4/i$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lq4/i$b;-><init>(Lq4/i;Lb9/z;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
