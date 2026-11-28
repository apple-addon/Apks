.class public LK3/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/j;

.field public final b:LG3/y;

.field public final c:Lv3/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lv3/L<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Lv3/N;

.field public final e:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LJ3/v;


# direct methods
.method public constructor <init>(LG3/j;LG3/y;Lv3/L;LG3/k;LJ3/v;Lv3/N;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/y;",
            "Lv3/L<",
            "*>;",
            "LG3/k<",
            "*>;",
            "LJ3/v;",
            "Lv3/N;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/s;->a:LG3/j;

    .line 5
    .line 6
    iput-object p2, p0, LK3/s;->b:LG3/y;

    .line 7
    .line 8
    iput-object p3, p0, LK3/s;->c:Lv3/L;

    .line 9
    .line 10
    iput-object p6, p0, LK3/s;->d:Lv3/N;

    .line 11
    .line 12
    iput-object p4, p0, LK3/s;->e:LG3/k;

    .line 13
    .line 14
    iput-object p5, p0, LK3/s;->f:LJ3/v;

    .line 15
    .line 16
    return-void
.end method

.method public static a(LG3/j;LG3/y;Lv3/L;LG3/k;LJ3/v;Lv3/N;)LK3/s;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/y;",
            "Lv3/L<",
            "*>;",
            "LG3/k<",
            "*>;",
            "LJ3/v;",
            "Lv3/N;",
            ")",
            "LK3/s;"
        }
    .end annotation

    .line 1
    new-instance v7, LK3/s;

    .line 2
    .line 3
    move-object v0, v7

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    move-object v6, p5

    .line 10
    invoke-direct/range {v0 .. v6}, LK3/s;-><init>(LG3/j;LG3/y;Lv3/L;LG3/k;LJ3/v;Lv3/N;)V

    .line 11
    .line 12
    .line 13
    return-object v7
.end method


# virtual methods
.method public b()LG3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/s;->e:LG3/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/s;->a:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public d(Ljava/lang/String;Lcom/fasterxml/jackson/core/l;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LK3/s;->c:Lv3/L;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lv3/L;->e(Ljava/lang/String;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK3/s;->c:Lv3/L;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv3/L;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/s;->e:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
