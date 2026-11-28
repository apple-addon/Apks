.class public LX3/o;
.super LY3/a;
.source "SourceFile"

# interfaces
.implements LW3/j;


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/a<",
        "[",
        "Ljava/lang/String;",
        ">;",
        "LW3/j;"
    }
.end annotation


# static fields
.field public static final f:LG3/j;

.field public static final g:LX3/o;


# instance fields
.field public final e:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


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
    const-class v1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LZ3/n;->l0(Ljava/lang/Class;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LX3/o;->f:LG3/j;

    .line 12
    .line 13
    new-instance v0, LX3/o;

    .line 14
    .line 15
    invoke-direct {v0}, LX3/o;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, LX3/o;->g:LX3/o;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, [Ljava/lang/String;

    invoke-direct {p0, v0}, LY3/a;-><init>(Ljava/lang/Class;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LX3/o;->e:LG3/o;

    return-void
.end method

.method public constructor <init>(LX3/o;LG3/d;LG3/o;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/o;",
            "LG3/d;",
            "LG3/o<",
            "*>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2, p4}, LY3/a;-><init>(LY3/a;LG3/d;Ljava/lang/Boolean;)V

    .line 4
    iput-object p3, p0, LX3/o;->e:LG3/o;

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
    iget-object v0, p0, LX3/o;->e:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()LG3/j;
    .locals 1

    .line 1
    sget-object v0, LX3/o;->f:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic D(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LX3/o;->I([Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public G(LG3/d;Ljava/lang/Boolean;)LG3/o;
    .locals 2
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
    new-instance v0, LX3/o;

    .line 2
    .line 3
    iget-object v1, p0, LX3/o;->e:LG3/o;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1, p2}, LX3/o;-><init>(LX3/o;LG3/d;LG3/o;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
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
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX3/o;->M([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public I([Ljava/lang/String;)Z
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

.method public K(LG3/E;[Ljava/lang/String;)Z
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

.method public final L([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 3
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
    if-ne v0, v1, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget-object v1, LG3/D;->u:LG3/D;

    .line 10
    .line 11
    invoke-virtual {p3, v1}, LG3/E;->y0(LG3/D;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 18
    .line 19
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    if-ne v1, v2, :cond_2

    .line 22
    .line 23
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LX3/o;->M([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    invoke-virtual {p2, p1, v0}, Lcom/fasterxml/jackson/core/i;->V3(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, p2, p3}, LX3/o;->M([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public M([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    iget-object v1, p0, LX3/o;->e:LG3/o;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, p3, v1}, LX3/o;->N([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    const/4 p3, 0x0

    .line 14
    :goto_0
    if-ge p3, v0, :cond_3

    .line 15
    .line 16
    aget-object v1, p1, p3

    .line 17
    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    invoke-virtual {p2, v1}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_1
    add-int/lit8 p3, p3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_3
    return-void
.end method

.method public final N([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Lcom/fasterxml/jackson/core/i;",
            "LG3/E;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p3, p2}, LG3/E;->S(Lcom/fasterxml/jackson/core/i;)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p4, v2, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 14
    .line 15
    .line 16
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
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
    const-string p2, "string"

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
    move-result-object p1

    .line 20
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
    sget-object v0, LQ3/d;->a:LQ3/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, LY3/M;->r(LQ3/g;LG3/j;LQ3/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 4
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
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1, v2}, LG3/b;->j(LO3/a;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, v2, v1}, LG3/E;->J0(LO3/a;Ljava/lang/Object;)LG3/o;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v1, v0

    .line 26
    :goto_0
    const-class v2, [Ljava/lang/String;

    .line 27
    .line 28
    sget-object v3, Lv3/n$a;->f:Lv3/n$a;

    .line 29
    .line 30
    invoke-virtual {p0, p1, p2, v2, v3}, LY3/M;->l(LG3/E;LG3/d;Ljava/lang/Class;Lv3/n$a;)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    iget-object v1, p0, LX3/o;->e:LG3/o;

    .line 37
    .line 38
    :cond_1
    invoke-virtual {p0, p1, p2, v1}, LY3/M;->j(LG3/E;LG3/d;LG3/o;)LG3/o;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    const-class v1, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, v1, p2}, LG3/E;->i0(Ljava/lang/Class;LG3/d;)LG3/o;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    invoke-virtual {p0, v1}, LY3/M;->p(LG3/o;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    move-object v0, v1

    .line 58
    :goto_1
    iget-object p1, p0, LX3/o;->e:LG3/o;

    .line 59
    .line 60
    if-ne v0, p1, :cond_4

    .line 61
    .line 62
    iget-object p1, p0, LY3/a;->d:Ljava/lang/Boolean;

    .line 63
    .line 64
    if-ne v2, p1, :cond_4

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    new-instance p1, LX3/o;

    .line 68
    .line 69
    invoke-direct {p1, p0, p2, v0, v2}, LX3/o;-><init>(LX3/o;LG3/d;LG3/o;Ljava/lang/Boolean;)V

    .line 70
    .line 71
    .line 72
    return-object p1
.end method

.method public bridge synthetic isEmpty(LG3/E;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p2, [Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LX3/o;->K(LG3/E;[Ljava/lang/String;)Z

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
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX3/o;->L([Ljava/lang/String;Lcom/fasterxml/jackson/core/i;LG3/E;)V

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
