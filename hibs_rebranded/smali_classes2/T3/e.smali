.class public LT3/e;
.super LT3/s;
.source "SourceFile"


# instance fields
.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(LS3/f;LG3/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LT3/s;-><init>(LS3/f;LG3/d;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LT3/e;->c:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final D(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->S3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final E(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 2
    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, LT3/e;->c:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p2, p1, p3}, Lcom/fasterxml/jackson/core/i;->d4(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final F(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->W3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final G(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->i3()V

    .line 2
    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, LT3/e;->c:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p2, p1, p3}, Lcom/fasterxml/jackson/core/i;->d4(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LT3/e;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p2, p1, p3}, Lcom/fasterxml/jackson/core/i;->d4(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public J(LG3/d;)LT3/e;
    .locals 3

    .line 1
    iget-object v0, p0, LT3/s;->b:LG3/d;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LT3/e;

    .line 8
    .line 9
    iget-object v1, p0, LT3/s;->a:LS3/f;

    .line 10
    .line 11
    iget-object v2, p0, LT3/e;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v0, v1, p1, v2}, LT3/e;-><init>(LS3/f;LG3/d;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-object v0
.end method

.method public bridge synthetic b(LG3/d;)LS3/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LT3/e;->J(LG3/d;)LT3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT3/e;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lv3/F$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/F$a;->d:Lv3/F$a;

    .line 2
    .line 3
    return-object v0
.end method
