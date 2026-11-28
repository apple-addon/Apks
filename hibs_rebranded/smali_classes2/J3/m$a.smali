.class public final LJ3/m$a;
.super LJ3/m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>(LJ3/m$a;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, LJ3/m;-><init>(LJ3/m;)V

    return-void
.end method

.method public constructor <init>(LJ3/m$a;LG3/f;Lcom/fasterxml/jackson/core/l;LG3/i;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, LJ3/m;-><init>(LJ3/m;LG3/f;Lcom/fasterxml/jackson/core/l;LG3/i;)V

    return-void
.end method

.method public constructor <init>(LJ3/m$a;LJ3/p;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, LJ3/m;-><init>(LJ3/m;LJ3/p;)V

    return-void
.end method

.method public constructor <init>(LJ3/p;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LJ3/m;-><init>(LJ3/p;LJ3/o;)V

    return-void
.end method


# virtual methods
.method public r1()LJ3/m;
    .locals 2

    .line 1
    const-class v0, LJ3/m$a;

    .line 2
    .line 3
    const-string v1, "copy"

    .line 4
    .line 5
    invoke-static {v0, p0, v1}, La4/h;->t0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LJ3/m$a;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LJ3/m$a;-><init>(LJ3/m$a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public s1(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/i;)LJ3/m;
    .locals 1

    .line 1
    new-instance v0, LJ3/m$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LJ3/m$a;-><init>(LJ3/m$a;LG3/f;Lcom/fasterxml/jackson/core/l;LG3/i;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public v1(LJ3/p;)LJ3/m;
    .locals 1

    .line 1
    new-instance v0, LJ3/m$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ3/m$a;-><init>(LJ3/m$a;LJ3/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
