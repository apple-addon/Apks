.class public abstract LT3/s;
.super LS3/h;
.source "SourceFile"


# instance fields
.field public final a:LS3/f;

.field public final b:LG3/d;


# direct methods
.method public constructor <init>(LS3/f;LG3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS3/h;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT3/s;->a:LS3/f;

    .line 5
    .line 6
    iput-object p2, p0, LT3/s;->b:LG3/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public B(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT3/s;->a:LS3/f;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LS3/f;->a(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LT3/s;->A(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public C(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LT3/s;->a:LS3/f;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LS3/f;->d(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LT3/s;->A(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object p2
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public d()LS3/f;
    .locals 1

    .line 1
    iget-object v0, p0, LT3/s;->a:LS3/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract e()Lv3/F$a;
.end method

.method public o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LT3/s;->z(LE3/c;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->g4(LE3/c;)LE3/c;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->h4(LE3/c;)LE3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z(LE3/c;)V
    .locals 2

    .line 1
    iget-object v0, p1, LE3/c;->c:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p1, LE3/c;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v1, p1, LE3/c;->b:Ljava/lang/Class;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LT3/s;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0, v0, v1}, LT3/s;->C(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    iput-object v0, p1, LE3/c;->c:Ljava/lang/Object;

    .line 21
    .line 22
    :cond_1
    return-void
.end method
