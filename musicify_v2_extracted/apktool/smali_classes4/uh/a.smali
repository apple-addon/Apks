.class public final Luh/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lth/n;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lth/n<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final b:Lod/p;


# instance fields
.field public final a:Lod/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lod/p;

    .line 2
    .line 3
    invoke-direct {v0}, Lod/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luh/a;->b:Lod/p;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "ObjectMapper cannot be null."

    .line 5
    .line 6
    sget-object v1, Luh/a;->b:Lod/p;

    .line 7
    .line 8
    invoke-static {v1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Luh/a;->a:Lod/p;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)[B
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)[B"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/i;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Luh/a;->a:Lod/p;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lnd/c;

    .line 7
    .line 8
    iget-object v1, p0, Lod/p;->a:Lod/o;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/d;->a()Lnd/a;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v0, v2}, Lnd/c;-><init>(Lnd/a;)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    sget-object v3, Lcom/fasterxml/jackson/core/c;->UTF8:Lcom/fasterxml/jackson/core/c;

    .line 19
    .line 20
    invoke-virtual {v1, v0, v3}, Lcom/fasterxml/jackson/core/d;->b(Lnd/c;Lcom/fasterxml/jackson/core/c;)Lkd/b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p0, v1, p1}, Lod/p;->a(Lkd/b;Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/i; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Lnd/c;->c()[B

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0}, Lnd/c;->reset()V

    .line 32
    .line 33
    .line 34
    iget-object p1, v0, Lnd/c;->a:Lnd/a;

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iget-object v1, v0, Lnd/c;->d:[B

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    iget-object p1, p1, Lnd/a;->a:[[B

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    aput-object v1, p1, v3

    .line 46
    .line 47
    iput-object v2, v0, Lnd/c;->d:[B

    .line 48
    .line 49
    :cond_0
    return-object p0

    .line 50
    :catch_0
    move-exception p0

    .line 51
    new-instance p1, Lod/i;

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p0}, LBd/g;->f(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-string v1, "Unexpected IOException (of type "

    .line 66
    .line 67
    const-string v3, "): "

    .line 68
    .line 69
    invoke-static {v1, v0, v3, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-direct {p1, v2, p0}, Lod/i;-><init>(Lcom/fasterxml/jackson/core/f;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :catch_1
    move-exception p0

    .line 78
    throw p0
.end method

.method public final serialize(Ljava/lang/Object;)[B
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)[B"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lth/m;
        }
    .end annotation

    .line 1
    const-string v0, "Object to serialize cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0, p1}, Luh/a;->a(Ljava/lang/Object;)[B

    .line 7
    .line 8
    .line 9
    move-result-object p0
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p0

    .line 12
    new-instance p1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v0, "Unable to serialize object: "

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/i;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Lth/m;

    .line 31
    .line 32
    invoke-direct {v0, p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method
