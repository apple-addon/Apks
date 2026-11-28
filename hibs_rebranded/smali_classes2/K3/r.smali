.class public LK3/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/s;
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/y;

.field public final b:LG3/j;


# direct methods
.method public constructor <init>(LG3/y;LG3/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/r;->a:LG3/y;

    .line 5
    .line 6
    iput-object p2, p0, LK3/r;->b:LG3/j;

    .line 7
    .line 8
    return-void
.end method

.method public static a(LG3/d;)LK3/r;
    .locals 2

    .line 1
    new-instance v0, LK3/r;

    .line 2
    .line 3
    invoke-interface {p0}, LG3/d;->c()LG3/y;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {p0}, LG3/d;->getType()LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, v1, p0}, LK3/r;-><init>(LG3/y;LG3/j;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static b(LG3/j;)LK3/r;
    .locals 2

    .line 1
    new-instance v0, LK3/r;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0}, LK3/r;-><init>(LG3/y;LG3/j;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public getNullAccessPattern()La4/a;
    .locals 1

    .line 1
    sget-object v0, La4/a;->c:La4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNullValue(LG3/g;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/r;->a:LG3/y;

    .line 2
    .line 3
    iget-object v1, p0, LK3/r;->b:LG3/j;

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, LM3/d;->E(LG3/g;LG3/y;LG3/j;)LM3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    throw p1
.end method
