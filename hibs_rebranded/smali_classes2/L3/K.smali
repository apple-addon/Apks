.class public LL3/K;
.super LL3/E;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LL3/E<",
        "La4/B;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, La4/B;

    .line 2
    .line 3
    invoke-direct {p0, v0}, LL3/E;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/K;->n0(Lcom/fasterxml/jackson/core/l;LG3/g;)La4/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m0(Lcom/fasterxml/jackson/core/l;)La4/B;
    .locals 1

    .line 1
    new-instance v0, La4/B;

    .line 2
    .line 3
    invoke-direct {v0, p1}, La4/B;-><init>(Lcom/fasterxml/jackson/core/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public n0(Lcom/fasterxml/jackson/core/l;LG3/g;)La4/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LL3/K;->m0(Lcom/fasterxml/jackson/core/l;)La4/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, La4/B;->y4(Lcom/fasterxml/jackson/core/l;LG3/g;)La4/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
