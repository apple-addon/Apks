.class public final Lcom/google/protobuf/p$s$c$a;
.super Lcom/google/protobuf/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$s$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/c<",
        "Lcom/google/protobuf/p$s$c;",
        ">;"
    }
.end annotation


# virtual methods
.method public final parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/protobuf/p$s$c;->e:Lcom/google/protobuf/p$s$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$c;->d()Lcom/google/protobuf/p$s$c$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$s$c$b;->e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/google/protobuf/K0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$c$b;->a()Lcom/google/protobuf/p$s$c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    new-instance p2, Lcom/google/protobuf/L;

    .line 17
    .line 18
    invoke-direct {p2, p1}, Lcom/google/protobuf/L;-><init>(Ljava/io/IOException;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$c$b;->a()Lcom/google/protobuf/p$s$c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iput-object p0, p2, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 26
    .line 27
    throw p2

    .line 28
    :catch_1
    move-exception p1

    .line 29
    invoke-virtual {p1}, Lcom/google/protobuf/K0;->a()Lcom/google/protobuf/L;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$c$b;->a()Lcom/google/protobuf/p$s$c;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 38
    .line 39
    throw p1

    .line 40
    :catch_2
    move-exception p1

    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/p$s$c$b;->a()Lcom/google/protobuf/p$s$c;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 46
    .line 47
    throw p1
.end method
