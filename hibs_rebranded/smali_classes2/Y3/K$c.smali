.class public LY3/K$c;
.super LY3/M;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY3/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/M<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:La4/l;


# direct methods
.method public constructor <init>(Ljava/lang/Class;La4/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "La4/l;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LY3/M;-><init>(Ljava/lang/Class;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LY3/K$c;->c:La4/l;

    .line 6
    .line 7
    return-void
.end method

.method public static z(Ljava/lang/Class;La4/l;)LY3/K$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "La4/l;",
            ")",
            "LY3/K$c;"
        }
    .end annotation

    .line 1
    new-instance v0, LY3/K$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LY3/K$c;-><init>(Ljava/lang/Class;La4/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LG3/D;->p:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p3, v0}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    check-cast p1, Ljava/lang/Enum;

    .line 18
    .line 19
    sget-object v0, LG3/D;->r:LG3/D;

    .line 20
    .line 21
    invoke-virtual {p3, v0}, LG3/E;->y0(LG3/D;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object p3, p0, LY3/K$c;->c:La4/l;

    .line 40
    .line 41
    invoke-virtual {p3, p1}, La4/l;->g(Ljava/lang/Enum;)Lcom/fasterxml/jackson/core/u;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->l3(Lcom/fasterxml/jackson/core/u;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
