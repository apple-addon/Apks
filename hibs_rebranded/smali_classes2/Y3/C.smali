.class public LY3/C;
.super LY3/M;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/M<",
        "LG3/n;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:LY3/C;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY3/C;

    .line 2
    .line 3
    invoke-direct {v0}, LY3/C;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY3/C;->c:LY3/C;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, LG3/n;

    .line 2
    .line 3
    invoke-direct {p0, v0}, LY3/M;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A(LG3/n;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2, p3}, LG3/n;->j(Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final B(LG3/n;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2, p3, p4}, LG3/n;->n(Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->m(LG3/j;)LQ3/a;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p2, LG3/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LY3/C;->z(LG3/E;LG3/n;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LG3/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LY3/C;->A(LG3/n;Lcom/fasterxml/jackson/core/i;LG3/E;)V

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
    check-cast p1, LG3/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LY3/C;->B(LG3/n;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(LG3/E;LG3/n;)Z
    .locals 1

    .line 1
    instance-of v0, p2, LG3/n$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, LG3/n$a;

    .line 6
    .line 7
    invoke-virtual {p2, p1}, LG3/n$a;->Q(LG3/E;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method
