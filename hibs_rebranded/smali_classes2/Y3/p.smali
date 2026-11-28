.class public LY3/p;
.super LY3/L;
.source "SourceFile"

# interfaces
.implements LW3/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/L<",
        "Ljava/net/InetAddress;",
        ">;",
        "LW3/j;"
    }
.end annotation


# instance fields
.field public final c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LY3/p;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .line 3
    const-class v0, Ljava/net/InetAddress;

    invoke-direct {p0, v0}, LY3/L;-><init>(Ljava/lang/Class;)V

    .line 4
    iput-boolean p1, p0, LY3/p;->c:Z

    return-void
.end method


# virtual methods
.method public A(Ljava/net/InetAddress;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-class v0, Ljava/net/InetAddress;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    invoke-virtual {p4, p1, v0, v1}, LS3/h;->h(Ljava/lang/Object;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p4, p2, v0}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, p1, p2, p3}, LY3/p;->z(Ljava/net/InetAddress;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p4, p2, v0}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, LY3/M;->m(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/n$d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lv3/n$d;->m()Lv3/n$c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lv3/n$c;->a()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    sget-object p2, Lv3/n$c;->d:Lv3/n$c;

    .line 22
    .line 23
    if-ne p1, p2, :cond_1

    .line 24
    .line 25
    :cond_0
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    :goto_0
    iget-boolean p2, p0, LY3/p;->c:Z

    .line 29
    .line 30
    if-eq p1, p2, :cond_2

    .line 31
    .line 32
    new-instance p2, LY3/p;

    .line 33
    .line 34
    invoke-direct {p2, p1}, LY3/p;-><init>(Z)V

    .line 35
    .line 36
    .line 37
    return-object p2

    .line 38
    :cond_2
    return-object p0
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/net/InetAddress;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LY3/p;->z(Ljava/net/InetAddress;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/net/InetAddress;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LY3/p;->A(Ljava/net/InetAddress;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(Ljava/net/InetAddress;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean p3, p0, LY3/p;->c:Z

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Ljava/net/InetAddress;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/16 p3, 0x2f

    .line 19
    .line 20
    invoke-virtual {p1, p3}, Ljava/lang/String;->indexOf(I)I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-ltz p3, :cond_2

    .line 25
    .line 26
    if-nez p3, :cond_1

    .line 27
    .line 28
    const/4 p3, 0x1

    .line 29
    invoke-virtual {p1, p3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p1, v0, p3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :cond_2
    :goto_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
