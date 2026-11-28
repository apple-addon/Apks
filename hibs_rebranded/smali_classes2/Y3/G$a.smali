.class public LY3/G$a;
.super LY3/a;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY3/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/a<",
        "[Z>;"
    }
.end annotation


# static fields
.field public static final e:LG3/j;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, LZ3/n;->d0()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LZ3/n;->l0(Ljava/lang/Class;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LY3/G$a;->e:LG3/j;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, [Z

    invoke-direct {p0, v0}, LY3/a;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LY3/G$a;LG3/d;Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, LY3/a;-><init>(LY3/a;LG3/d;Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public A()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public B()LG3/j;
    .locals 1

    .line 1
    sget-object v0, LY3/G$a;->e:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic D(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, [Z

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY3/G$a;->I([Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public G(LG3/d;Ljava/lang/Boolean;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            "Ljava/lang/Boolean;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, LY3/G$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LY3/G$a;-><init>(LY3/G$a;LG3/d;Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, [Z

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LY3/G$a;->M([ZLcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public I([Z)Z
    .locals 1

    .line 1
    array-length p1, p1

    .line 2
    const/4 v0, 0x1

    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    return v0
.end method

.method public K(LG3/E;[Z)Z
    .locals 0

    .line 1
    array-length p1, p2

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    return p1
.end method

.method public final L([ZLcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne v0, v1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p3}, LY3/a;->F(LG3/E;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, LY3/G$a;->M([ZLcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p2, p1, v0}, Lcom/fasterxml/jackson/core/i;->V3(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1, p2, p3}, LY3/G$a;->M([ZLcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public M([ZLcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length p3, p1

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    if-ge v0, p3, :cond_0

    .line 4
    .line 5
    aget-boolean v1, p1, v0

    .line 6
    .line 7
    invoke-virtual {p2, v1}, Lcom/fasterxml/jackson/core/i;->P2(Z)V

    .line 8
    .line 9
    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method public a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;
    .locals 1

    .line 1
    const-string p1, "array"

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-virtual {p0, p1, p2}, LY3/M;->h(Ljava/lang/String;Z)LV3/v;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string p2, "boolean"

    .line 9
    .line 10
    invoke-virtual {p0, p2}, LY3/M;->g(Ljava/lang/String;)LV3/v;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-string v0, "items"

    .line 15
    .line 16
    invoke-virtual {p1, v0, p2}, LV3/v;->q2(Ljava/lang/String;LG3/m;)LG3/m;

    .line 17
    .line 18
    .line 19
    return-object p1
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object v0, LQ3/d;->d:LQ3/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, LY3/M;->r(LQ3/g;LG3/j;LQ3/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p2, [Z

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LY3/G$a;->K(LG3/E;[Z)Z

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
    check-cast p1, [Z

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LY3/G$a;->L([ZLcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(LS3/h;)LW3/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/h;",
            ")",
            "LW3/i<",
            "*>;"
        }
    .end annotation

    .line 1
    return-object p0
.end method
