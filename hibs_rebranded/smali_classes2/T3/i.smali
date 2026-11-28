.class public LT3/i;
.super LT3/s;
.source "SourceFile"


# direct methods
.method public constructor <init>(LS3/f;LG3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LT3/s;-><init>(LS3/f;LG3/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, La4/h;->f0(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final E(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->f4(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public F(LG3/d;)LT3/i;
    .locals 2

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
    new-instance v0, LT3/i;

    .line 8
    .line 9
    iget-object v1, p0, LT3/s;->a:LS3/f;

    .line 10
    .line 11
    invoke-direct {v0, v1, p1}, LT3/i;-><init>(LS3/f;LG3/d;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public bridge synthetic b(LG3/d;)LS3/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LT3/i;->F(LG3/d;)LT3/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e()Lv3/F$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/F$a;->b:Lv3/F$a;

    .line 2
    .line 3
    return-object v0
.end method
